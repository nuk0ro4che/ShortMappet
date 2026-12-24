package mchorse.mappet.utils;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mchorse.mappet.api.scripts.user.sounds.IScriptManagedSound;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Common-side gateway to client-only scripting helpers.
 *
 * Dedicated servers do not have Minecraft client classes (Screen, MinecraftClient,
 * ClientPlayerEntity, ...). Referencing those classes from common script wrappers
 * such as ScriptPlayer makes the JVM verify and load them even when the code path
 * is never executed, which crashes a dedicated server with RuntimeDistCleaner /
 * NoClassDefFoundError. All client-only calls are therefore resolved lazily through
 * this bridge and only when the environment really is CLIENT.
 */
public final class ClientBridge {
    private static final boolean CLIENT = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    private static final String IMPL = "mchorse.mappet.client.ClientScriptBridgeImpl";
    private static final Map<String, Method> METHODS = new ConcurrentHashMap<>();
    private static Class<?> implClass;
    private static boolean implLookupFailed;

    private ClientBridge() {
    }

    private static Class<?> implClass() {
        if (!CLIENT) {
            return null;
        }
        if (implClass == null && !implLookupFailed) {
            try {
                implClass = Class.forName(IMPL);
            } catch (Throwable error) {
                implLookupFailed = true;
            }
        }
        return implClass;
    }

    private static Method method(String name, Class<?>[] types) {
        Class<?> type = implClass();
        if (type == null) {
            return null;
        }

        StringBuilder key = new StringBuilder(name);
        for (Class<?> parameter : types) {
            key.append('/').append(parameter.getName());
        }

        String cacheKey = key.toString();
        Method cached = METHODS.get(cacheKey);
        if (cached != null) {
            return cached;
        }

        try {
            Method method = type.getMethod(name, types);
            method.setAccessible(true);
            METHODS.put(cacheKey, method);
            return method;
        } catch (Throwable error) {
            METHODS.put(cacheKey, MISSING);
            return null;
        }
    }

    private static final Method MISSING;

    static {
        try {
            MISSING = ClientBridge.class.getDeclaredMethod("missingMarker");
        } catch (NoSuchMethodException error) {
            throw new ExceptionInInitializerError(error);
        }
    }

    private static void missingMarker() {
    }

    private static Object call(String name, Class<?>[] types, Object... args) {
        if (!CLIENT) {
            return null;
        }

        Method method = method(name, types);
        if (method == null || method == MISSING) {
            return null;
        }

        try {
            return method.invoke(null, args);
        } catch (Throwable error) {
            return null;
        }
    }

    private static boolean callBoolean(String name, Class<?>[] types, Object... args) {
        Object result = call(name, types, args);
        return result instanceof Boolean && (Boolean) result;
    }

    private static final Class<?>[] NONE = new Class<?>[0];
    private static final Class<?>[] BOOL = new Class<?>[]{boolean.class};
    private static final Class<?>[] STR_BOOL = new Class<?>[]{String.class, boolean.class};
    private static final Class<?>[] STR = new Class<?>[]{String.class};
    private static final Class<?>[] OBJ = new Class<?>[]{Object.class};
    private static final Class<?>[] OBJ_STR = new Class<?>[]{Object.class, String.class};
    private static final Class<?>[] OBJ_INT = new Class<?>[]{Object.class, int.class};
    private static final Class<?>[] OBJ_OBJ = new Class<?>[]{Object.class, Object.class};
    private static final Class<?>[] OBJ_INT_INT_INT = new Class<?>[]{Object.class, int.class, int.class, int.class};
    private static final Class<?>[] OBJ_D_D_D_F = new Class<?>[]{Object.class, String.class, String.class, double.class, double.class, double.class, float.class};
    private static final Class<?>[] SOUND_STOP = new Class<?>[]{Object.class, Object.class};
    private static final Class<?>[] HUD_CHANGE = new Class<?>[]{String.class, int.class, Object.class};
    private static final Class<?>[] HUD_LIGHT = new Class<?>[]{String.class, boolean.class, float.class};
    private static final Class<?>[] SETTING = new Class<?>[]{String.class, double.class};
    private static final Class<?>[] WM_RENDER = new Class<?>[]{Object.class, Object.class, Object.class, float.class};
    private static final Class<?>[] WM_UPDATE = new Class<?>[]{Object.class};

    public static boolean isClientPlayer(Object entity) {
        return callBoolean("isClientPlayer", OBJ, entity);
    }

    public static void setJumpDisabled(boolean disabled) {
        call("setJumpDisabled", BOOL, disabled);
    }

    public static void setSprintDisabled(boolean disabled) {
        call("setSprintDisabled", BOOL, disabled);
    }

    public static void setWalkDisabled(boolean disabled) {
        call("setWalkDisabled", BOOL, disabled);
    }

    public static void setBindLocked(String bind, boolean disabled) {
        call("setBindLocked", STR_BOOL, bind, disabled);
    }

    public static boolean isJumpDisabled() {
        return callBoolean("isJumpDisabled", NONE);
    }

    public static boolean isSprintDisabled() {
        return callBoolean("isSprintDisabled", NONE);
    }

    public static boolean isWalkDisabled() {
        return callBoolean("isWalkDisabled", NONE);
    }

    public static boolean isBindLocked(String bind) {
        return callBoolean("isBindLocked", STR, bind);
    }

    public static void setSprintHungerDisabled(boolean disabled) {
        call("setSprintHungerDisabled", BOOL, disabled);
    }

    public static boolean isSprintHungerDisabled() {
        return callBoolean("isSprintHungerDisabled", NONE);
    }

    public static String getClientGameMode(Object entity) {
        Object result = call("getClientGameMode", OBJ, entity);
        return result instanceof String ? (String) result : "survival";
    }

    public static void sendChatMessage(Object entity, Object component) {
        call("sendChatMessage", OBJ_OBJ, entity, component);
    }

    public static void addOrReplaceWorldMorph(Object morph) {
        call("addOrReplaceWorldMorph", OBJ, morph);
    }

    public static void removeWorldMorph(String id) {
        call("removeWorldMorph", STR, id);
    }

    public static void sendTitleDurations(Object entity, int fadeIn, int idle, int fadeOut) {
        call("sendTitleDurations", OBJ_INT_INT_INT, entity, fadeIn, idle, fadeOut);
    }

    public static void sendTitle(Object entity, Object component) {
        call("sendTitle", OBJ_OBJ, entity, component);
    }

    public static void sendSubtitle(Object entity, Object component) {
        call("sendSubtitle", OBJ_OBJ, entity, component);
    }

    public static void sendActionBar(Object entity, Object component) {
        call("sendActionBar", OBJ_OBJ, entity, component);
    }

    public static void playSound(Object packet) {
        call("playSound", OBJ, packet);
    }

    public static IScriptManagedSound playManagedSound(Object packet, String specialId, String soundName, double x, double y, double z, float volume) {
        Object result = call("playManagedSound", OBJ_D_D_D_F, packet, specialId, soundName, x, y, z, volume);
        return result instanceof IScriptManagedSound ? (IScriptManagedSound) result : null;
    }

    public static IScriptManagedSound getManagedSound(String specialId) {
        Object result = call("getManagedSound", STR, specialId);
        return result instanceof IScriptManagedSound ? (IScriptManagedSound) result : null;
    }

    public static void stopSound(Object id, Object category) {
        call("stopSound", SOUND_STOP, id, category);
    }

    public static void setClipboard(String text) {
        call("setClipboard", STR, text);
    }

    public static String getClipboard() {
        Object result = call("getClipboard", NONE);
        return result instanceof String ? (String) result : "";
    }

    public static void applyMousePosition(Object packet) {
        call("applyMousePosition", OBJ, packet);
    }

    public static void sendClientAction(Object entity, int action) {
        call("sendClientAction", OBJ_INT, entity, action);
    }

    public static boolean setupHUD(Object entity, String id) {
        return callBoolean("setupHUD", OBJ_STR, entity, id);
    }

    public static void changeHUDMorph(String id, int index, Object tag) {
        call("changeHUDMorph", HUD_CHANGE, id, index, tag);
    }

    public static boolean setHUDWorldLighting(String id, boolean enabled, float intensity) {
        return callBoolean("setHUDWorldLighting", HUD_LIGHT, id, enabled, intensity);
    }

    public static void closeHUD(String id) {
        call("closeHUD", STR, id);
    }

    public static void closeAllHUD() {
        call("closeAllHUD", NONE);
    }

    public static Object getDisplayedHUDsTag(Object entity) {
        return call("getDisplayedHUDsTag", OBJ, entity);
    }

    public static Object getGlobalDisplayedHUDsTag(Object entity) {
        return call("getGlobalDisplayedHUDsTag", OBJ, entity);
    }

    public static void applyClientSetting(String setting, double value) {
        call("applyClientSetting", SETTING, setting, value);
    }

    public static double getLocalMouseSensitivity() {
        Object result = call("getLocalMouseSensitivity", NONE);
        return result instanceof Number ? ((Number) result).doubleValue() : 0.5D;
    }

    public static void applyKeyBinding(Object packet) {
        call("applyKeyBinding", OBJ, packet);
    }

    public static String getClientKeyBinding(String id) {
        Object result = call("getClientKeyBinding", STR, id);
        return result instanceof String ? (String) result : "";
    }

    public static void applyCameraShake(Object packet) {
        call("applyCameraShake", OBJ, packet);
    }

    public static void addClientExecutable(Object executable) {
        call("addClientExecutable", OBJ, executable);
    }

    public static boolean removeClientExecutable(String taskId) {
        return callBoolean("removeClientExecutable", STR, taskId);
    }

    public static void worldMorphRender(Object morph, Object matrices, Object consumers, float tickDelta) {
        call("worldMorphRender", WM_RENDER, morph, matrices, consumers, tickDelta);
    }

    public static boolean worldMorphUpdate(Object morph) {
        return callBoolean("worldMorphUpdate", WM_UPDATE, morph);
    }
}
