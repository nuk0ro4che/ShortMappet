package mchorse.mappet.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;

/**
 * Client-side mirror of a block placement performed on the integrated server.
 *
 * <p>This has to live in a client-only class: {@code net.minecraft.client.Minecraft} doesn't
 * exist on a dedicated server, and referencing it from a mixin that gets applied to a common
 * class (like {@code BlockItem}) makes Mixin fail with a {@code ClassMetadataNotFoundException}
 * while transforming the local variable table.</p>
 */
@Environment(EnvType.CLIENT)
public final class ClientBlockPlaceSync {
   private ClientBlockPlaceSync() {}

   public static void sync(class_1937 world, class_2338 pos, class_2680 state, class_2338 priorPos) {
      class_310 client = class_310.method_1551();
      class_638 cworld = client == null ? null : client.field_1687;

      if (cworld == null || cworld == world) {
         return;
      }

      cworld.method_8652(pos, state, 3);

      if (client.field_1769 != null) {
         client.field_1769.method_18145(pos.method_10263(), pos.method_10264(), pos.method_10260());
      }

      if (priorPos != null && !priorPos.equals(pos)) {
         cworld.method_8652(priorPos, class_2246.field_10124.method_9564(), 3);

         if (client.field_1769 != null) {
            client.field_1769.method_18145(priorPos.method_10263(), priorPos.method_10264(), priorPos.method_10260());
         }
      }
   }
}
