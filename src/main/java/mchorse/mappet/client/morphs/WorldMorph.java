package mchorse.mappet.client.morphs;

import io.netty.buffer.ByteBuf;
import java.nio.charset.StandardCharsets;
import mchorse.mclib.network.IMessage;
import mchorse.mclib.utils.DummyEntity;
import mchorse.metamorph.api.MorphUtils;
import mchorse.metamorph.api.morphs.AbstractMorph;
import mchorse.mappet.utils.ClientBridge;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_2540;

public class WorldMorph implements IMessage {
   public AbstractMorph morph;
   public double x;
   public double y;
   public double z;
   public float yaw;
   public float pitch;
   public class_1297 entity;
   public int expiration;
   public boolean rotate;
   public String id = "";
   public boolean seeThrough;
   public boolean scale;
   public boolean remove;
   int entityId = -1;
   DummyEntity dummy;
   double lastAttachedY;
   boolean hasAttachedY;

   @Environment(EnvType.CLIENT)
   public void render(Object matrices, Object consumers, float tickDelta) {
      ClientBridge.worldMorphRender(this, matrices, consumers, tickDelta);
   }

   public double distanceTo(class_1297 target) {
      if (target == null) {
         return Double.MAX_VALUE;
      }
      double px = this.entity == null ? this.x : this.entity.method_23317() + this.x;
      double py = this.entity == null ? this.y : this.entity.method_23318() + this.y;
      double pz = this.entity == null ? this.z : this.entity.method_23321() + this.z;
      double dx = target.method_23317() - px;
      double dy = target.method_23318() - py;
      double dz = target.method_23321() - pz;
      return Math.sqrt(dx * dx + dy * dy + dz * dz);
   }

   @Environment(EnvType.CLIENT)
   public boolean update() {
      return ClientBridge.worldMorphUpdate(this);
   }

   public void fromBytes(ByteBuf buf) {
      this.morph = MorphUtils.morphFromBuf(new class_2540(buf));
      this.x = buf.readDouble();
      this.y = buf.readDouble();
      this.z = buf.readDouble();
      this.yaw = buf.readFloat();
      this.pitch = buf.readFloat();
      this.expiration = buf.readInt();
      this.rotate = buf.readBoolean();
      this.entityId = buf.readInt();
      int idLength = buf.readInt();
      byte[] idBytes = new byte[idLength];
      buf.readBytes(idBytes);
      this.id = new String(idBytes, StandardCharsets.UTF_8);
      this.seeThrough = buf.readBoolean();
      this.scale = buf.readBoolean();
      this.remove = buf.readBoolean();
   }

   public void toBytes(ByteBuf buf) {
      MorphUtils.morphToBuf(new class_2540(buf), this.morph);
      buf.writeDouble(this.x);
      buf.writeDouble(this.y);
      buf.writeDouble(this.z);
      buf.writeFloat(this.yaw);
      buf.writeFloat(this.pitch);
      buf.writeInt(this.expiration);
      buf.writeBoolean(this.rotate);
      buf.writeInt(this.entity == null ? -1 : this.entity.method_5628());
      byte[] idBytes = (this.id == null ? "" : this.id).getBytes(StandardCharsets.UTF_8);
      buf.writeInt(idBytes.length);
      buf.writeBytes(idBytes);
      buf.writeBoolean(this.seeThrough);
      buf.writeBoolean(this.scale);
      buf.writeBoolean(this.remove);
   }
}
