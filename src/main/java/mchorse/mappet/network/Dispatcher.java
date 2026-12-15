package mchorse.mappet.network;

import mchorse.mappet.network.client.blocks.ClientHandlerEditConditionModel;
import mchorse.mappet.network.client.blocks.ClientHandlerEditEmitter;
import mchorse.mappet.network.client.blocks.ClientHandlerEditRegion;
import mchorse.mappet.network.client.blocks.ClientHandlerEditTrigger;
import mchorse.mappet.network.client.content.ClientHandlerContentData;
import mchorse.mappet.network.client.content.ClientHandlerContentNames;
import mchorse.mappet.network.client.content.ClientHandlerServerSettings;
import mchorse.mappet.network.client.content.ClientHandlerClientSettings;
import mchorse.mappet.network.client.content.ClientHandlerStates;
import mchorse.mappet.network.client.crafting.ClientHandlerCraft;
import mchorse.mappet.network.client.crafting.ClientHandlerCraftingTable;
import mchorse.mappet.network.client.dialogue.ClientHandlerDialogueFragment;
import mchorse.mappet.network.client.events.ClientHandlerEventPlayerHotkeys;
import mchorse.mappet.network.client.events.ClientHandlerPlayerJournal;
import mchorse.mappet.network.client.factions.ClientHandlerFactions;
import mchorse.mappet.network.client.huds.ClientHandlerHUDMorph;
import mchorse.mappet.network.client.huds.ClientHandlerHUDScene;
import mchorse.mappet.network.client.items.ClientHandlerScriptedItemInfo;
import mchorse.mappet.network.client.logs.ClientHandlerLogs;
import mchorse.mappet.network.client.npc.ClientHandlerNpcList;
import mchorse.mappet.network.client.npc.ClientHandlerNpcState;
import mchorse.mappet.network.client.npc.ClientHandlerNpcStateChange;
import mchorse.mappet.network.client.quests.ClientHandlerQuest;
import mchorse.mappet.network.client.quests.ClientHandlerQuests;
import mchorse.mappet.network.client.scripts.ClientHandlerCameraShake;
import mchorse.mappet.network.client.scripts.ClientHandlerClientSetting;
import mchorse.mappet.network.client.scripts.ClientHandlerCancelDeath;
import mchorse.mappet.network.client.scripts.ClientHandlerClientScriptExecute;
import mchorse.mappet.network.client.scripts.ClientHandlerMouseSensitivity;
import mchorse.mappet.network.client.scripts.ClientHandlerMousePosition;
import mchorse.mappet.network.client.scripts.ClientHandlerMovementLock;
import mchorse.mappet.network.client.scripts.ClientHandlerSprintHunger;
import mchorse.mappet.network.client.scripts.ClientHandlerBlockBreakSpeed;
import mchorse.mappet.network.client.scripts.ClientHandlerClipboard;
import mchorse.mappet.network.client.scripts.ClientHandlerEntityRotations;
import mchorse.mappet.network.client.scripts.ClientHandlerVisionZone;
import mchorse.mappet.network.client.scripts.ClientHandlerEntityTransition;
import mchorse.mappet.network.client.scripts.ClientHandlerHudVisibility;
import mchorse.mappet.network.client.scripts.ClientHandlerHudPosition;
import mchorse.mappet.network.client.scripts.ClientHandlerHudScale;
import mchorse.mappet.network.client.scripts.ClientHandlerHandState;
import mchorse.mappet.network.client.scripts.ClientHandlerHandMorphAnimation;
import mchorse.mappet.network.client.scripts.ClientHandlerKeyBinding;
import mchorse.mappet.network.client.scripts.ClientHandlerOpenWeb;
import mchorse.mappet.network.client.scripts.ClientHandlerPlayerAction;
import mchorse.mappet.network.client.scripts.ClientHandlerPlayModelAnimation;
import mchorse.mappet.network.client.scripts.ClientHandlerRepl;
import mchorse.mappet.network.client.scripts.ClientHandlerScriptSearchResults;
import mchorse.mappet.network.client.scripts.ClientHandlerScriptDiagnosticCode;
import mchorse.mappet.network.client.scripts.ClientHandlerScriptStamp;
import mchorse.mappet.network.client.scripts.ClientHandlerClientScriptFlags;
import mchorse.mappet.network.client.scripts.ClientHandlerShader;
import mchorse.mappet.network.client.scripts.ClientHandlerSound;
import mchorse.mappet.network.client.scripts.ClientHandlerManagedSound;
import mchorse.mappet.network.client.scripts.ClientHandlerWorldMorph;
import mchorse.mappet.network.client.scripts.ClientHandlerVoicechatMute;
import mchorse.mappet.network.client.scripts.ClientHandlerVirtualWorldLight;
import mchorse.mappet.network.client.ui.ClientHandlerCloseUI;
import mchorse.mappet.network.client.ui.ClientHandlerUI;
import mchorse.mappet.network.client.ui.ClientHandlerUIData;
import mchorse.mappet.network.client.utils.ClientHandlerChangedBoundingBox;
import mchorse.mappet.network.common.blocks.PacketEditConditionModel;
import mchorse.mappet.network.common.blocks.PacketEditEmitter;
import mchorse.mappet.network.common.blocks.PacketEditRegion;
import mchorse.mappet.network.common.blocks.PacketEditTrigger;
import mchorse.mappet.network.common.content.PacketContentData;
import mchorse.mappet.network.common.content.PacketContentExit;
import mchorse.mappet.network.common.content.PacketContentFolder;
import mchorse.mappet.network.common.content.PacketContentNames;
import mchorse.mappet.network.common.content.PacketContentRequestData;
import mchorse.mappet.network.common.content.PacketContentRequestNames;
import mchorse.mappet.network.common.content.PacketRequestServerSettings;
import mchorse.mappet.network.common.content.PacketRequestStates;
import mchorse.mappet.network.common.content.PacketGlobalMigrate;
import mchorse.mappet.network.common.content.PacketServerSettings;
import mchorse.mappet.network.common.content.PacketClientSettings;
import mchorse.mappet.network.common.content.PacketStates;
import mchorse.mappet.network.common.crafting.PacketCraft;
import mchorse.mappet.network.common.crafting.PacketCraftingTable;
import mchorse.mappet.network.common.dialogue.PacketDialogueFragment;
import mchorse.mappet.network.common.dialogue.PacketFinishDialogue;
import mchorse.mappet.network.common.dialogue.PacketPickReply;
import mchorse.mappet.network.common.events.PacketEventHotkey;
import mchorse.mappet.network.common.events.PacketEventHotkeys;
import mchorse.mappet.network.common.events.PacketPlayerJournal;
import mchorse.mappet.network.common.factions.PacketFactions;
import mchorse.mappet.network.common.factions.PacketRequestFactions;
import mchorse.mappet.network.common.huds.PacketHUDMorph;
import mchorse.mappet.network.common.huds.PacketHUDScene;
import mchorse.mappet.network.common.items.PacketScriptedItemInfo;
import mchorse.mappet.network.common.logs.PacketLogs;
import mchorse.mappet.network.common.logs.PacketRequestLogs;
import mchorse.mappet.network.common.npc.PacketNpcJump;
import mchorse.mappet.network.common.npc.PacketNpcList;
import mchorse.mappet.network.common.npc.PacketNpcState;
import mchorse.mappet.network.common.npc.PacketNpcStateChange;
import mchorse.mappet.network.common.npc.PacketNpcTool;
import mchorse.mappet.network.common.quests.PacketQuest;
import mchorse.mappet.network.common.quests.PacketQuestAction;
import mchorse.mappet.network.common.quests.PacketQuestVisibility;
import mchorse.mappet.network.common.quests.PacketQuests;
import mchorse.mappet.network.common.scripts.PacketCameraShake;
import mchorse.mappet.network.common.scripts.PacketClick;
import mchorse.mappet.network.common.scripts.PacketClientSetting;
import mchorse.mappet.network.common.scripts.PacketClientScriptExecute;
import mchorse.mappet.network.common.scripts.PacketMouseSensitivity;
import mchorse.mappet.network.common.scripts.PacketMousePosition;
import mchorse.mappet.network.common.scripts.PacketCancelDeath;
import mchorse.mappet.network.common.scripts.PacketMovementLock;
import mchorse.mappet.network.common.scripts.PacketSprintHunger;
import mchorse.mappet.network.common.scripts.PacketBlockBreakSpeed;
import mchorse.mappet.network.common.scripts.PacketClipboard;
import mchorse.mappet.network.common.scripts.PacketEntityRotations;
import mchorse.mappet.network.common.scripts.PacketVisionZone;
import mchorse.mappet.network.common.scripts.PacketEntityTransition;
import mchorse.mappet.network.common.scripts.PacketHudVisibility;
import mchorse.mappet.network.common.scripts.PacketHudPosition;
import mchorse.mappet.network.common.scripts.PacketHudScale;
import mchorse.mappet.network.common.scripts.PacketHandState;
import mchorse.mappet.network.common.scripts.PacketHandMorphAnimation;
import mchorse.mappet.network.common.scripts.PacketKeyBinding;
import mchorse.mappet.network.common.scripts.PacketOpenWeb;
import mchorse.mappet.network.common.scripts.PacketPlayerAction;
import mchorse.mappet.network.common.scripts.PacketPlayModelAnimation;
import mchorse.mappet.network.common.scripts.PacketRepl;
import mchorse.mappet.network.common.scripts.PacketRequestScriptSearch;
import mchorse.mappet.network.common.scripts.PacketRequestScriptDiagnostic;
import mchorse.mappet.network.common.scripts.PacketRequestScriptStamp;
import mchorse.mappet.network.common.scripts.PacketClientScriptFlags;
import mchorse.mappet.network.common.scripts.PacketRequestClientScriptFlags;
import mchorse.mappet.network.common.scripts.PacketScriptDiagnosticCode;
import mchorse.mappet.network.common.scripts.PacketScriptStamp;
import mchorse.mappet.network.common.scripts.PacketScriptSearchResults;
import mchorse.mappet.network.common.scripts.PacketShader;
import mchorse.mappet.network.common.scripts.PacketSound;
import mchorse.mappet.network.common.scripts.PacketManagedSound;
import mchorse.mappet.network.common.scripts.PacketWorldMorph;
import mchorse.mappet.network.common.scripts.PacketVoicechatMute;
import mchorse.mappet.network.common.scripts.PacketVirtualWorldLight;
import mchorse.mappet.network.common.ui.PacketCloseUI;
import mchorse.mappet.network.common.ui.PacketUI;
import mchorse.mappet.network.common.ui.PacketUIData;
import mchorse.mappet.network.common.ui.PacketUIPreview;
import mchorse.mappet.network.common.utils.PacketChangedBoundingBox;
import mchorse.mappet.network.server.blocks.ServerHandlerEditConditionModel;
import mchorse.mappet.network.server.blocks.ServerHandlerEditEmitter;
import mchorse.mappet.network.server.blocks.ServerHandlerEditRegion;
import mchorse.mappet.network.server.blocks.ServerHandlerEditTrigger;
import mchorse.mappet.network.server.content.ServerHandlerContentData;
import mchorse.mappet.network.server.content.ServerHandlerContentExit;
import mchorse.mappet.network.server.content.ServerHandlerContentFolder;
import mchorse.mappet.network.server.content.ServerHandlerContentRequestData;
import mchorse.mappet.network.server.content.ServerHandlerContentRequestNames;
import mchorse.mappet.network.server.content.ServerHandlerRequestServerSettings;
import mchorse.mappet.network.server.content.ServerHandlerRequestStates;
import mchorse.mappet.network.server.content.ServerHandlerGlobalMigrate;
import mchorse.mappet.network.server.content.ServerHandlerServerSettings;
import mchorse.mappet.network.server.content.ServerHandlerClientSettings;
import mchorse.mappet.network.server.content.ServerHandlerStates;
import mchorse.mappet.network.server.crafting.ServerHandlerCraft;
import mchorse.mappet.network.server.crafting.ServerHandlerCraftingTable;
import mchorse.mappet.network.server.dialogue.ServerHandlerFinishDialogue;
import mchorse.mappet.network.server.dialogue.ServerHandlerPickReply;
import mchorse.mappet.network.server.events.ServerHandlerEventHotkey;
import mchorse.mappet.network.server.events.ServerHandlerPlayerJournal;
import mchorse.mappet.network.server.factions.ServerHandlerRequestFactions;
import mchorse.mappet.network.server.items.ServerHandlerScriptedItemInfo;
import mchorse.mappet.network.server.logs.ServerHandlerLogs;
import mchorse.mappet.network.server.npc.ServerHandlerNpcJump;
import mchorse.mappet.network.server.npc.ServerHandlerNpcList;
import mchorse.mappet.network.server.npc.ServerHandlerNpcState;
import mchorse.mappet.network.server.npc.ServerHandlerNpcTool;
import mchorse.mappet.network.server.quests.ServerHandlerQuestAction;
import mchorse.mappet.network.server.quests.ServerHandlerQuestVisibility;
import mchorse.mappet.network.server.scripts.ServerHandlerClick;
import mchorse.mappet.network.server.scripts.ServerHandlerClipboard;
import mchorse.mappet.network.server.scripts.ServerHandlerKeyBinding;
import mchorse.mappet.network.server.scripts.ServerHandlerMouseSensitivity;
import mchorse.mappet.network.server.scripts.ServerHandlerManagedSound;
import mchorse.mappet.network.server.scripts.ServerHandlerRepl;
import mchorse.mappet.network.server.scripts.ServerHandlerRequestScriptSearch;
import mchorse.mappet.network.server.scripts.ServerHandlerRequestScriptDiagnostic;
import mchorse.mappet.network.server.scripts.ServerHandlerRequestScriptStamp;
import mchorse.mappet.network.server.scripts.ServerHandlerRequestClientScriptFlags;
import mchorse.mappet.network.server.ui.ServerHandlerUI;
import mchorse.mappet.network.server.ui.ServerHandlerUIData;
import mchorse.mappet.network.server.ui.ServerHandlerUIPreview;
import mchorse.mclib.network.AbstractDispatcher;
import mchorse.mclib.network.IMessage;
import mchorse.mclib.network.Side;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1297;
import net.minecraft.class_3222;

public class Dispatcher {
   public static final AbstractDispatcher DISPATCHER = new AbstractDispatcher("mappet") {
      public void register() {
         boolean client = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
         if (client) {
            this.register(PacketCraftingTable.class, ClientHandlerCraftingTable.class, Side.CLIENT);
         }

         this.register(PacketCraftingTable.class, ServerHandlerCraftingTable.class, Side.SERVER);
         if (client) {
            this.register(PacketCraft.class, ClientHandlerCraft.class, Side.CLIENT);
         }

         this.register(PacketCraft.class, ServerHandlerCraft.class, Side.SERVER);
         if (client) {
            this.register(PacketDialogueFragment.class, ClientHandlerDialogueFragment.class, Side.CLIENT);
         }
         else {
            this.register(PacketDialogueFragment.class, "mchorse.mappet.network.client.dialogue.ClientHandlerDialogueFragment", Side.CLIENT);
         }

         this.register(PacketPickReply.class, ServerHandlerPickReply.class, Side.SERVER);
         this.register(PacketFinishDialogue.class, ServerHandlerFinishDialogue.class, Side.SERVER);
         if (client) {
            this.register(PacketEditEmitter.class, ClientHandlerEditEmitter.class, Side.CLIENT);
         }

         this.register(PacketEditEmitter.class, ServerHandlerEditEmitter.class, Side.SERVER);
         if (client) {
            this.register(PacketEditTrigger.class, ClientHandlerEditTrigger.class, Side.CLIENT);
         }

         this.register(PacketEditTrigger.class, ServerHandlerEditTrigger.class, Side.SERVER);
         if (client) {
            this.register(PacketEditRegion.class, ClientHandlerEditRegion.class, Side.CLIENT);
         }

         this.register(PacketEditRegion.class, ServerHandlerEditRegion.class, Side.SERVER);
         if (client) {
            this.register(PacketEditConditionModel.class, ClientHandlerEditConditionModel.class, Side.CLIENT);
         }

         this.register(PacketEditConditionModel.class, ServerHandlerEditConditionModel.class, Side.SERVER);
         if (client) {
            this.register(PacketScriptedItemInfo.class, ClientHandlerScriptedItemInfo.class, Side.CLIENT);
         }

         this.register(PacketScriptedItemInfo.class, ServerHandlerScriptedItemInfo.class, Side.SERVER);
         this.register(PacketContentRequestNames.class, ServerHandlerContentRequestNames.class, Side.SERVER);
         this.register(PacketContentRequestData.class, ServerHandlerContentRequestData.class, Side.SERVER);
         if (client) {
            this.register(PacketContentData.class, ClientHandlerContentData.class, Side.CLIENT);
         }

         this.register(PacketContentData.class, ServerHandlerContentData.class, Side.SERVER);
         this.register(PacketContentFolder.class, ServerHandlerContentFolder.class, Side.SERVER);
         if (client) {
            this.register(PacketContentNames.class, ClientHandlerContentNames.class, Side.CLIENT);
         }
         else {
            this.register(PacketContentNames.class, "mchorse.mappet.network.client.content.ClientHandlerContentNames", Side.CLIENT);
         }

         this.register(PacketContentExit.class, ServerHandlerContentExit.class, Side.SERVER);
         if (client) {
            this.register(PacketServerSettings.class, ClientHandlerServerSettings.class, Side.CLIENT);
         }

         this.register(PacketServerSettings.class, ServerHandlerServerSettings.class, Side.SERVER);
         this.register(PacketGlobalMigrate.class, ServerHandlerGlobalMigrate.class, Side.SERVER);
         if (client) {
            this.register(PacketClientSettings.class, ClientHandlerClientSettings.class, Side.CLIENT);
         }

         this.register(PacketClientSettings.class, ServerHandlerClientSettings.class, Side.SERVER);
         this.register(PacketRequestServerSettings.class, ServerHandlerRequestServerSettings.class, Side.SERVER);
         if (client) {
            this.register(PacketStates.class, ClientHandlerStates.class, Side.CLIENT);
         }

         this.register(PacketStates.class, ServerHandlerStates.class, Side.SERVER);
         this.register(PacketRequestStates.class, ServerHandlerRequestStates.class, Side.SERVER);
         if (client) {
            this.register(PacketNpcStateChange.class, ClientHandlerNpcStateChange.class, Side.CLIENT);
         }
         else {
            this.register(PacketNpcStateChange.class, "mchorse.mappet.network.client.npc.ClientHandlerNpcStateChange", Side.CLIENT);
         }

         if (client) {
            this.register(PacketNpcState.class, ClientHandlerNpcState.class, Side.CLIENT);
         }

         this.register(PacketNpcState.class, ServerHandlerNpcState.class, Side.SERVER);
         if (client) {
            this.register(PacketNpcList.class, ClientHandlerNpcList.class, Side.CLIENT);
         }

         this.register(PacketNpcList.class, ServerHandlerNpcList.class, Side.SERVER);
         this.register(PacketNpcTool.class, ServerHandlerNpcTool.class, Side.SERVER);
         this.register(PacketNpcJump.class, ServerHandlerNpcJump.class, Side.SERVER);
         if (client) {
            this.register(PacketQuest.class, ClientHandlerQuest.class, Side.CLIENT);
         }
         else {
            this.register(PacketQuest.class, "mchorse.mappet.network.client.quests.ClientHandlerQuest", Side.CLIENT);
         }

         if (client) {
            this.register(PacketQuests.class, ClientHandlerQuests.class, Side.CLIENT);
         }
         else {
            this.register(PacketQuests.class, "mchorse.mappet.network.client.quests.ClientHandlerQuests", Side.CLIENT);
         }

         this.register(PacketQuestAction.class, ServerHandlerQuestAction.class, Side.SERVER);
         this.register(PacketQuestVisibility.class, ServerHandlerQuestVisibility.class, Side.SERVER);
         if (client) {
            this.register(PacketFactions.class, ClientHandlerFactions.class, Side.CLIENT);
         }
         else {
            this.register(PacketFactions.class, "mchorse.mappet.network.client.factions.ClientHandlerFactions", Side.CLIENT);
         }

         this.register(PacketRequestFactions.class, ServerHandlerRequestFactions.class, Side.SERVER);
         if (client) {
            this.register(PacketEventHotkeys.class, ClientHandlerEventPlayerHotkeys.class, Side.CLIENT);
         }
         else {
            this.register(PacketEventHotkeys.class, "mchorse.mappet.network.client.events.ClientHandlerEventPlayerHotkeys", Side.CLIENT);
         }

         this.register(PacketEventHotkey.class, ServerHandlerEventHotkey.class, Side.SERVER);
         if (client) {
            this.register(PacketPlayerJournal.class, ClientHandlerPlayerJournal.class, Side.CLIENT);
         }

         this.register(PacketPlayerJournal.class, ServerHandlerPlayerJournal.class, Side.SERVER);
         if (client) {
            this.register(PacketCameraShake.class, ClientHandlerCameraShake.class, Side.CLIENT);
            this.register(PacketEntityRotations.class, ClientHandlerEntityRotations.class, Side.CLIENT);
            this.register(PacketVisionZone.class, ClientHandlerVisionZone.class, Side.CLIENT);
            this.register(PacketEntityTransition.class, ClientHandlerEntityTransition.class, Side.CLIENT);
            this.register(PacketHudVisibility.class, ClientHandlerHudVisibility.class, Side.CLIENT);
            this.register(PacketHudPosition.class, ClientHandlerHudPosition.class, Side.CLIENT);
            this.register(PacketHudScale.class, ClientHandlerHudScale.class, Side.CLIENT);
            this.register(PacketHandState.class, ClientHandlerHandState.class, Side.CLIENT);
            this.register(PacketHandMorphAnimation.class, ClientHandlerHandMorphAnimation.class, Side.CLIENT);
            this.register(PacketScriptSearchResults.class, ClientHandlerScriptSearchResults.class, Side.CLIENT);
            this.register(PacketScriptDiagnosticCode.class, ClientHandlerScriptDiagnosticCode.class, Side.CLIENT);
            this.register(PacketScriptStamp.class, ClientHandlerScriptStamp.class, Side.CLIENT);
            this.register(PacketClientScriptFlags.class, ClientHandlerClientScriptFlags.class, Side.CLIENT);
            this.register(PacketClipboard.class, ClientHandlerClipboard.class, Side.CLIENT);
            this.register(PacketClientSetting.class, ClientHandlerClientSetting.class, Side.CLIENT);
            this.register(PacketClientScriptExecute.class, ClientHandlerClientScriptExecute.class, Side.CLIENT);
            this.register(PacketMouseSensitivity.class, ClientHandlerMouseSensitivity.class, Side.CLIENT);
            this.register(PacketMousePosition.class, ClientHandlerMousePosition.class, Side.CLIENT);
            this.register(PacketCancelDeath.class, ClientHandlerCancelDeath.class, Side.CLIENT);
            this.register(PacketMovementLock.class, ClientHandlerMovementLock.class, Side.CLIENT);
            this.register(PacketSprintHunger.class, ClientHandlerSprintHunger.class, Side.CLIENT);
            this.register(PacketBlockBreakSpeed.class, ClientHandlerBlockBreakSpeed.class, Side.CLIENT);
            this.register(PacketKeyBinding.class, ClientHandlerKeyBinding.class, Side.CLIENT);
            this.register(PacketOpenWeb.class, ClientHandlerOpenWeb.class, Side.CLIENT);
            this.register(PacketPlayerAction.class, ClientHandlerPlayerAction.class, Side.CLIENT);
            this.register(PacketPlayModelAnimation.class, ClientHandlerPlayModelAnimation.class, Side.CLIENT);
            this.register(PacketVoicechatMute.class, ClientHandlerVoicechatMute.class, Side.CLIENT);
         }
         else {
            this.register(PacketCameraShake.class, "mchorse.mappet.network.client.scripts.ClientHandlerCameraShake", Side.CLIENT);
            this.register(PacketEntityRotations.class, "mchorse.mappet.network.client.scripts.ClientHandlerEntityRotations", Side.CLIENT);
            this.register(PacketVisionZone.class, "mchorse.mappet.network.client.scripts.ClientHandlerVisionZone", Side.CLIENT);
            this.register(PacketEntityTransition.class, "mchorse.mappet.network.client.scripts.ClientHandlerEntityTransition", Side.CLIENT);
            this.register(PacketHudVisibility.class, "mchorse.mappet.network.client.scripts.ClientHandlerHudVisibility", Side.CLIENT);
            this.register(PacketHudPosition.class, "mchorse.mappet.network.client.scripts.ClientHandlerHudPosition", Side.CLIENT);
            this.register(PacketHudScale.class, "mchorse.mappet.network.client.scripts.ClientHandlerHudScale", Side.CLIENT);
            this.register(PacketHandState.class, "mchorse.mappet.network.client.scripts.ClientHandlerHandState", Side.CLIENT);
            this.register(PacketHandMorphAnimation.class, "mchorse.mappet.network.client.scripts.ClientHandlerHandMorphAnimation", Side.CLIENT);
            this.register(PacketScriptSearchResults.class, "mchorse.mappet.network.client.scripts.ClientHandlerScriptSearchResults", Side.CLIENT);
            this.register(PacketScriptDiagnosticCode.class, "mchorse.mappet.network.client.scripts.ClientHandlerScriptDiagnosticCode", Side.CLIENT);
            this.register(PacketScriptStamp.class, "mchorse.mappet.network.client.scripts.ClientHandlerScriptStamp", Side.CLIENT);
            this.register(PacketClientScriptFlags.class, "mchorse.mappet.network.client.scripts.ClientHandlerClientScriptFlags", Side.CLIENT);
            this.register(PacketClientSetting.class, "mchorse.mappet.network.client.scripts.ClientHandlerClientSetting", Side.CLIENT);
            this.register(PacketClientScriptExecute.class, "mchorse.mappet.network.client.scripts.ClientHandlerClientScriptExecute", Side.CLIENT);
            this.register(PacketMousePosition.class, "mchorse.mappet.network.client.scripts.ClientHandlerMousePosition", Side.CLIENT);
            this.register(PacketCancelDeath.class, "mchorse.mappet.network.client.scripts.ClientHandlerCancelDeath", Side.CLIENT);
            this.register(PacketMovementLock.class, "mchorse.mappet.network.client.scripts.ClientHandlerMovementLock", Side.CLIENT);
            this.register(PacketSprintHunger.class, "mchorse.mappet.network.client.scripts.ClientHandlerSprintHunger", Side.CLIENT);
            this.register(PacketBlockBreakSpeed.class, "mchorse.mappet.network.client.scripts.ClientHandlerBlockBreakSpeed", Side.CLIENT);
            this.register(PacketOpenWeb.class, "mchorse.mappet.network.client.scripts.ClientHandlerOpenWeb", Side.CLIENT);
            this.register(PacketPlayerAction.class, "mchorse.mappet.network.client.scripts.ClientHandlerPlayerAction", Side.CLIENT);
            this.register(PacketPlayModelAnimation.class, "mchorse.mappet.network.client.scripts.ClientHandlerPlayModelAnimation", Side.CLIENT);
            this.register(PacketVoicechatMute.class, "mchorse.mappet.network.client.scripts.ClientHandlerVoicechatMute", Side.CLIENT);
         }

         this.register(PacketClipboard.class, ServerHandlerClipboard.class, Side.SERVER);
         this.register(PacketRequestScriptSearch.class, ServerHandlerRequestScriptSearch.class, Side.SERVER);
         this.register(PacketRequestScriptDiagnostic.class, ServerHandlerRequestScriptDiagnostic.class, Side.SERVER);
         this.register(PacketRequestScriptStamp.class, ServerHandlerRequestScriptStamp.class, Side.SERVER);
         this.register(PacketRequestClientScriptFlags.class, ServerHandlerRequestClientScriptFlags.class, Side.SERVER);
         this.register(PacketMouseSensitivity.class, ServerHandlerMouseSensitivity.class, Side.SERVER);
         this.register(PacketKeyBinding.class, ServerHandlerKeyBinding.class, Side.SERVER);

         this.register(PacketClick.class, ServerHandlerClick.class, Side.SERVER);
         if (client) {
            this.register(PacketRepl.class, ClientHandlerRepl.class, Side.CLIENT);
         }

         this.register(PacketRepl.class, ServerHandlerRepl.class, Side.SERVER);
         if (client) {
            this.register(PacketSound.class, ClientHandlerSound.class, Side.CLIENT);
         }
         else {
            this.register(PacketSound.class, "mchorse.mappet.network.client.scripts.ClientHandlerSound", Side.CLIENT);
         }
         if (client) {
            this.register(PacketManagedSound.class, ClientHandlerManagedSound.class, Side.CLIENT);
         }

         this.register(PacketManagedSound.class, ServerHandlerManagedSound.class, Side.SERVER);

         if (client) {
            this.register(PacketWorldMorph.class, ClientHandlerWorldMorph.class, Side.CLIENT);
         }
         else {
            this.register(PacketWorldMorph.class, "mchorse.mappet.network.client.scripts.ClientHandlerWorldMorph", Side.CLIENT);
         }
         if (client) {
            this.register(PacketShader.class, ClientHandlerShader.class, Side.CLIENT);
         }
         else {
            this.register(PacketShader.class, "mchorse.mappet.network.client.scripts.ClientHandlerShader", Side.CLIENT);
         }

         if (client) {
            this.register(PacketHUDScene.class, ClientHandlerHUDScene.class, Side.CLIENT);
         }
         else {
            this.register(PacketHUDScene.class, "mchorse.mappet.network.client.huds.ClientHandlerHUDScene", Side.CLIENT);
         }

         if (client) {
            this.register(PacketHUDMorph.class, ClientHandlerHUDMorph.class, Side.CLIENT);
         }
         else {
            this.register(PacketHUDMorph.class, "mchorse.mappet.network.client.huds.ClientHandlerHUDMorph", Side.CLIENT);
         }

         if (client) {
            this.register(PacketUI.class, ClientHandlerUI.class, Side.CLIENT);
         }

         this.register(PacketUI.class, ServerHandlerUI.class, Side.SERVER);
         if (client) {
            this.register(PacketUIData.class, ClientHandlerUIData.class, Side.CLIENT);
         }

         this.register(PacketUIData.class, ServerHandlerUIData.class, Side.SERVER);
         this.register(PacketUIPreview.class, ServerHandlerUIPreview.class, Side.SERVER);
         if (client) {
            this.register(PacketCloseUI.class, ClientHandlerCloseUI.class, Side.CLIENT);
         }
         else {
            this.register(PacketCloseUI.class, "mchorse.mappet.network.client.ui.ClientHandlerCloseUI", Side.CLIENT);
         }

         this.register(PacketRequestLogs.class, ServerHandlerLogs.class, Side.SERVER);
         if (client) {
            this.register(PacketLogs.class, ClientHandlerLogs.class, Side.CLIENT);
         }
         else {
            this.register(PacketLogs.class, "mchorse.mappet.network.client.logs.ClientHandlerLogs", Side.CLIENT);
         }

         if (client) {
            this.register(PacketChangedBoundingBox.class, ClientHandlerChangedBoundingBox.class, Side.CLIENT);
         }
         else {
            this.register(PacketChangedBoundingBox.class, "mchorse.mappet.network.client.utils.ClientHandlerChangedBoundingBox", Side.CLIENT);
         }
         if (client) {
            this.register(PacketVirtualWorldLight.class, ClientHandlerVirtualWorldLight.class, Side.CLIENT);
         }
         else {
            this.register(PacketVirtualWorldLight.class, "mchorse.mappet.network.client.scripts.ClientHandlerVirtualWorldLight", Side.CLIENT);
         }

      }
   };
   private static boolean registered;

   public static void sendToTracked(class_1297 entity, IMessage message) {
      DISPATCHER.sendToTracked(entity, message);
   }

   public static void sendTo(IMessage message, class_3222 player) {
      DISPATCHER.sendTo(message, player);
   }

   public static void sendToServer(IMessage message) {
      DISPATCHER.sendToServer(message);
   }

   public static synchronized void register() {
      if (!registered) {
         registered = true;
         DISPATCHER.register();
      }

   }
}
