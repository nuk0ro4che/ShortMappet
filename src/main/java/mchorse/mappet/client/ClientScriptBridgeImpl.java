package mchorse.mappet.client;

import java.util.Map;
import mchorse.mappet.Mappet;
import mchorse.mappet.api.huds.HUDMorph;
import mchorse.mappet.api.huds.HUDScene;
import mchorse.mappet.api.utils.IExecutable;
import mchorse.mappet.api.scripts.code.sounds.ScriptClientManagedSound;
import mchorse.mappet.api.scripts.user.sounds.IScriptManagedSound;
import mchorse.mappet.client.morphs.WorldMorph;
import mchorse.mappet.client.morphs.WorldMorphClient;
import mchorse.mappet.client.sounds.ClientManagedSoundManager;
import mchorse.mappet.network.client.scripts.ClientHandlerCameraShake;
import mchorse.mappet.network.client.scripts.ClientHandlerClientSetting;
import mchorse.mappet.network.client.scripts.ClientHandlerClipboard;
import mchorse.mappet.network.client.scripts.ClientHandlerKeyBinding;
import mchorse.mappet.network.client.scripts.ClientHandlerMousePosition;
import mchorse.mappet.network.client.scripts.ClientHandlerMouseSensitivity;
import mchorse.mappet.network.client.scripts.ClientHandlerSound;
import mchorse.mappet.network.common.scripts.PacketManagedSound;
import mchorse.mappet.network.common.scripts.PacketSound;
import mchorse.metamorph.api.MorphManager;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_429;
import net.minecraft.class_640;
import net.minecraft.class_746;

/**
 * Client-only implementation behind {@link mchorse.mappet.utils.ClientBridge}.
 * This class is only loaded when the game is running with a client environment.
 */
public final class ClientScriptBridgeImpl {
    private ClientScriptBridgeImpl() {
    }

    public static boolean isClientPlayer(Object entity) {
        return entity instanceof class_746;
    }

    public static void setJumpDisabled(boolean disabled) {
        ClientMovementLockState.setJumpDisabled(disabled);
    }

    public static void setSprintDisabled(boolean disabled) {
        ClientMovementLockState.setSprintDisabled(disabled);
    }

    public static void setWalkDisabled(boolean disabled) {
        ClientMovementLockState.setWalkDisabled(disabled);
    }

    public static void setBindLocked(String bind, boolean disabled) {
        ClientMovementLockState.setBindLocked(bind, disabled);
    }

    public static boolean isJumpDisabled() {
        return ClientMovementLockState.isJumpDisabled();
    }

    public static boolean isSprintDisabled() {
        return ClientMovementLockState.isSprintDisabled();
    }

    public static boolean isWalkDisabled() {
        return ClientMovementLockState.isWalkDisabled();
    }

    public static boolean isBindLocked(String bind) {
        return bind != null && ClientMovementLockState.isBindLocked(bind);
    }

    public static void setSprintHungerDisabled(boolean disabled) {
        ClientSprintHungerState.setDisabled(disabled);
    }

    public static boolean isSprintHungerDisabled() {
        return ClientSprintHungerState.isDisabled();
    }

    public static String getClientGameMode(Object entity) {
        if (entity instanceof class_746) {
            class_310 client = class_310.method_1551();
            if (client != null && client.method_1562() != null) {
                class_640 entry = client.method_1562().method_2871(((class_746) entity).method_5667());
                if (entry != null && entry.method_2958() != null) {
                    return entry.method_2958().method_8381();
                }
            }
        }

        return "survival";
    }

    public static void sendChatMessage(Object entity, Object component) {
        if (entity instanceof class_746 && component instanceof class_2561) {
            ((class_746) entity).method_7353((class_2561) component, false);
        }
    }

    public static void addOrReplaceWorldMorph(Object morph) {
        if (morph instanceof WorldMorph) {
            RenderingHandler.addOrReplaceWorldMorph((WorldMorph) morph);
        }
    }

    public static void removeWorldMorph(String id) {
        RenderingHandler.removeWorldMorph(id);
    }

    public static void sendTitleDurations(Object entity, int fadeIn, int idle, int fadeOut) {
        if (entity instanceof class_746) {
            class_310 client = class_310.method_1551();
            if (client != null && client.field_1705 != null) {
                client.field_1705.method_34001(fadeIn, idle, fadeOut);
            }
        }
    }

    public static void sendTitle(Object entity, Object component) {
        if (entity instanceof class_746 && component instanceof class_2561) {
            class_310 client = class_310.method_1551();
            if (client != null && client.field_1705 != null) {
                client.field_1705.method_34004((class_2561) component);
            }
        }
    }

    public static void sendSubtitle(Object entity, Object component) {
        if (entity instanceof class_746 && component instanceof class_2561) {
            class_310 client = class_310.method_1551();
            if (client != null && client.field_1705 != null) {
                client.field_1705.method_34002((class_2561) component);
            }
        }
    }

    public static void sendActionBar(Object entity, Object component) {
        if (entity instanceof class_746 && component instanceof class_2561) {
            class_310 client = class_310.method_1551();
            if (client != null && client.field_1705 != null) {
                client.field_1705.method_1758((class_2561) component, false);
            }
        }
    }

    public static void playSound(Object packet) {
        if (packet instanceof PacketSound) {
            ClientHandlerSound.handle((PacketSound) packet);
        }
    }

    public static IScriptManagedSound playManagedSound(Object packet, String specialId, String soundName, double x, double y, double z, float volume) {
        if (!(packet instanceof PacketManagedSound)) {
            return null;
        }

        ClientManagedSoundManager.handle((PacketManagedSound) packet);
        return new ScriptClientManagedSound(specialId, soundName, x, y, z, volume);
    }

    public static IScriptManagedSound getManagedSound(String specialId) {
        return new ScriptClientManagedSound(
                specialId,
                ClientManagedSoundManager.getName(specialId),
                ClientManagedSoundManager.getX(specialId),
                ClientManagedSoundManager.getY(specialId),
                ClientManagedSoundManager.getZ(specialId),
                ClientManagedSoundManager.getVolume(specialId));
    }

    public static void stopSound(Object id, Object category) {
        class_310 client = class_310.method_1551();
        if (client != null) {
            client.method_1483().method_4875(
                    id instanceof class_2960 ? (class_2960) id : null,
                    category instanceof class_3419 ? (class_3419) category : null);
        }
    }

    public static void setClipboard(String text) {
        ClientHandlerClipboard.set(text);
    }

    public static String getClipboard() {
        return ClientHandlerClipboard.get();
    }

    public static void applyMousePosition(Object packet) {
        if (packet instanceof mchorse.mappet.network.common.scripts.PacketMousePosition) {
            ClientHandlerMousePosition.apply((mchorse.mappet.network.common.scripts.PacketMousePosition) packet);
        }
    }

    public static void sendClientAction(Object entity, int action) {
        if (!(entity instanceof class_746)) {
            return;
        }

        class_310 client = class_310.method_1551();
        if (client == null) {
            return;
        }

        if (action == mchorse.mappet.network.common.scripts.PacketPlayerAction.QUIT_MINECRAFT) {
            client.method_1574();
        } else if (action == mchorse.mappet.network.common.scripts.PacketPlayerAction.QUIT_WORLD) {
            client.method_1490();
        } else if (action == mchorse.mappet.network.common.scripts.PacketPlayerAction.OPEN_SETTINGS) {
            client.method_1507(new class_429(client.field_1755, client.field_1690));
        }
    }

    public static boolean setupHUD(Object entity, String id) {
        if (!(entity instanceof class_746)) {
            return false;
        }

        HUDScene scene = RenderingHandler.stage.scenes.get(id);
        if (scene == null && Mappet.huds != null) {
            scene = (HUDScene) Mappet.huds.load(id);
            if (scene != null) {
                RenderingHandler.stage.scenes.put(id, scene);
            }
        }
        return scene != null;
    }

    public static void changeHUDMorph(String id, int index, Object tag) {
        HUDScene scene = RenderingHandler.stage.scenes.get(id);
        if (scene != null && tag instanceof class_2487 && index >= 0 && index < scene.morphs.size()) {
            HUDMorph hudMorph = (HUDMorph) scene.morphs.get(index);
            hudMorph.morph.set(MorphManager.INSTANCE.morphFromNBT((class_2487) tag));
        }
    }

    public static boolean setHUDWorldLighting(String id, boolean enabled, float intensity) {
        HUDScene scene = RenderingHandler.stage.scenes.get(id);
        if (scene == null) {
            return false;
        }

        scene.worldLighting = enabled;
        scene.worldLightingIntensity = Math.max(0.0F, Math.min(4.0F, intensity));
        return true;
    }

    public static void closeHUD(String id) {
        if (id == null || id.isEmpty()) {
            RenderingHandler.stage.scenes.clear();
        } else {
            RenderingHandler.stage.scenes.remove(id);
        }
    }

    public static void closeAllHUD() {
        RenderingHandler.stage.scenes.clear();
    }

    public static Object getDisplayedHUDsTag(Object entity) {
        class_2487 tag = new class_2487();
        for (Map.Entry<String, HUDScene> entry : RenderingHandler.stage.scenes.entrySet()) {
            class_2499 sceneList = new class_2499();
            sceneList.add(entry.getValue().serializeNBT());
            tag.method_10566(entry.getKey(), sceneList);
        }
        return tag;
    }

    public static Object getGlobalDisplayedHUDsTag(Object entity) {
        class_2487 tag = new class_2487();
        for (Map.Entry<String, HUDScene> entry : RenderingHandler.stage.scenes.entrySet()) {
            if (entry.getValue().global) {
                class_2499 sceneList = new class_2499();
                sceneList.add(entry.getValue().serializeNBT());
                tag.method_10566(entry.getKey(), sceneList);
            }
        }
        return tag;
    }

    public static void applyClientSetting(String setting, double value) {
        ClientHandlerClientSetting.apply(setting, value);
    }

    public static void applyKeyBinding(Object packet) {
        if (packet instanceof mchorse.mappet.network.common.scripts.PacketKeyBinding) {
            ClientHandlerKeyBinding.apply((mchorse.mappet.network.common.scripts.PacketKeyBinding) packet);
        }
    }

    public static String getClientKeyBinding(String id) {
        return ClientHandlerKeyBinding.getBindingKey(id);
    }

    public static double getLocalMouseSensitivity() {
        return ClientHandlerMouseSensitivity.getLocalSensitivity();
    }

    public static void applyCameraShake(Object packet) {
        if (packet instanceof mchorse.mappet.network.common.scripts.PacketCameraShake) {
            ClientHandlerCameraShake.apply((mchorse.mappet.network.common.scripts.PacketCameraShake) packet);
        }
    }

    public static void addClientExecutable(Object executable) {
        if (executable instanceof IExecutable) {
            ClientEventHandler.instance().addExecutable((IExecutable) executable);
        }
    }

    public static boolean removeClientExecutable(String taskId) {
        return ClientEventHandler.instance().removeExecutable(taskId);
    }

    public static void worldMorphRender(Object morph, Object matrices, Object consumers, float tickDelta) {
        if (morph instanceof WorldMorph) {
            WorldMorphClient.render((WorldMorph) morph, matrices, consumers, tickDelta);
        }
    }

    public static boolean worldMorphUpdate(Object morph) {
        return !(morph instanceof WorldMorph) || WorldMorphClient.update((WorldMorph) morph);
    }
}
