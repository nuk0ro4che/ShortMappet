package mchorse.mappet.client.morphs;

import mchorse.mclib.utils.DummyEntity;
import mchorse.mclib.utils.Interpolations;
import mchorse.metamorph.client.render.MorphRenderPipeline;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1944;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_4587;
import net.minecraft.class_4597;

/**
 * Client-only rendering/updating logic for {@link WorldMorph}. Kept separate so
 * loading WorldMorph on a dedicated server never pulls in client render classes.
 */
public final class WorldMorphClient {
    private WorldMorphClient() {
    }

    public static void render(WorldMorph morph, Object matricesObj, Object consumersObj, float tickDelta) {
        if (!(matricesObj instanceof class_4587) || !(consumersObj instanceof class_4597)) {
            return;
        }

        class_4587 matrices = (class_4587) matricesObj;
        class_4597 consumers = (class_4597) consumersObj;
        class_1297 camera = class_310.method_1551().method_1560();
        class_1309 dummy = getDummy(morph);
        if (camera != null && dummy != null && morph.morph != null) {
            dummy.field_6283 = 0.0F;
            double rx = Interpolations.lerp(dummy.field_6014, dummy.method_23317(), (double) tickDelta) - Interpolations.lerp(camera.field_6014, camera.method_23317(), (double) tickDelta);
            double ry = Interpolations.lerp(dummy.field_6036, dummy.method_23318(), (double) tickDelta) - Interpolations.lerp(camera.field_6036, camera.method_23318(), (double) tickDelta);
            double rz = Interpolations.lerp(dummy.field_5969, dummy.method_23321(), (double) tickDelta) - Interpolations.lerp(camera.field_5969, camera.method_23321(), (double) tickDelta);
            matrices.method_22903();
            matrices.method_22904(rx, ry, rz);
            double distance = Math.sqrt(rx * rx + ry * ry + rz * rz);
            if (morph.scale) {
                float scale = (float) Math.max(1.0D, distance / 12.0D);
                matrices.method_22905(scale, scale, scale);
            }
            morph.morph.getSettings().shadowOption = 0;
            morph.morph.getSettings().hasShadowOption = true;
            MorphRenderPipeline.drawEntity(morph.morph, dummy, matrices, consumers, 15728880, tickDelta);
            matrices.method_22909();
        }
    }

    public static boolean update(WorldMorph morph) {
        class_1309 dummy = getDummy(morph);
        if (dummy != null && morph.morph != null) {
            morph.morph.update(dummy);
            ++dummy.field_6012;
            return dummy.field_6012 > morph.expiration;
        }
        return true;
    }

    private static class_1309 getDummy(WorldMorph morph) {
        class_310 mc = class_310.method_1551();
        if (mc.field_1687 == null) {
            return null;
        }

        if (morph.dummy == null) {
            morph.dummy = new DummyEntity(class_1299.field_6097, mc.field_1687);
        }

        morph.dummy.method_5728(false);
        morph.dummy.method_5796(false);
        morph.dummy.method_18380(class_4050.field_18076);
        class_1297 attached = getEntity(morph);
        double px = attached == null ? morph.x : attached.method_23317() + morph.x;
        double py = attached == null ? morph.y : attached.method_23318() + morph.y;
        if (attached != null) {
            if (attached.method_5715() && morph.hasAttachedY) {
                py = morph.lastAttachedY + morph.y;
            } else if (!attached.method_5715()) {
                morph.lastAttachedY = attached.method_23318();
                morph.hasAttachedY = true;
            }
        }
        double pz = attached == null ? morph.z : attached.method_23321() + morph.z;
        morph.dummy.method_5814(px, py, pz);
        morph.dummy.field_6014 = px;
        morph.dummy.field_6036 = py;
        morph.dummy.field_5969 = pz;
        float currentYaw = morph.yaw + (attached != null && morph.rotate ? attached.method_36454() : 0.0F);
        float currentPitch = morph.pitch + (attached != null && morph.rotate ? attached.method_36455() : 0.0F);
        morph.dummy.method_36456(currentYaw);
        morph.dummy.method_36457(currentPitch);
        morph.dummy.field_5982 = morph.yaw + (attached != null && morph.rotate ? attached.field_5982 : 0.0F);
        morph.dummy.field_6004 = morph.pitch + (attached != null && morph.rotate ? attached.field_6004 : 0.0F);
        if (attached instanceof class_1309) {
            class_1309 living = (class_1309) attached;
            if (morph.rotate) {
                morph.dummy.method_5847(living.method_5791() + morph.yaw);
                morph.dummy.field_6259 = living.field_6259 + morph.yaw;
                morph.dummy.field_6283 = living.field_6283 + morph.yaw;
                morph.dummy.field_6220 = living.field_6220 + morph.yaw;
                return morph.dummy;
            }
        }

        morph.dummy.method_5847(currentYaw);
        morph.dummy.field_6259 = morph.dummy.field_5982;
        morph.dummy.field_6283 = currentYaw;
        morph.dummy.field_6220 = morph.dummy.field_5982;
        return morph.dummy;
    }

    private static class_1297 getEntity(WorldMorph morph) {
        if (morph.entityId >= 0 && morph.entity == null && class_310.method_1551().field_1687 != null) {
            morph.entity = class_310.method_1551().field_1687.method_8469(morph.entityId);
        }
        return morph.entity;
    }
}
