package com.bytedance.android.livesdk.message.model;

import X.C2590709yo;
import X.C2593809zJ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IInitLinkmicContent;
import com.bytedance.android.live.base.model.message.IKtvEffectDegradeContent;
import com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage;
import com.bytedance.android.live.base.model.message.IPrepareDownloadSongMaterialsContent;
import com.bytedance.android.live.base.model.message.ISwitchAvatarActionContent;
import com.bytedance.android.live.base.model.message.ISwitchAvatarContent;
import com.bytedance.android.live.base.model.message.ISwitchAvatarVADModeContent;
import com.bytedance.android.live.base.model.message.ISwitchConcertVolumeContent;
import com.bytedance.android.live.base.model.message.ISwitchEarphoneMonitorContent;
import com.bytedance.android.live.base.model.message.ISwitchFullSongStatusContent;
import com.bytedance.android.live.base.model.message.ISwitchKtvModeContent;
import com.bytedance.android.live.base.model.message.ISwitchLyricStatusContent;
import com.bytedance.android.live.base.model.message.ISwitchSceneContent;
import com.bytedance.android.live.base.model.message.ISwitchSongVolumeContent;
import com.bytedance.android.live.base.model.message.ISwitchTuningEffectContent;
import com.bytedance.android.live.base.model.message.ISwitchUserStatusContent;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Pair;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicBigEventMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicBigEventMessage>, ILinkMicBigEventMessage {

    @SerializedName("init_linkmic_content")
    public InitLinkmicContent init_linkmic_content;

    @SerializedName("ktv_effect_degrade_content")
    public KtvEffectDegradeContent ktv_effect_degrade_content;
    public transient FlexModelDelegate<ILinkMicBigEventMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicBigEventMessage.class, this);

    @SerializedName("msg_type")
    public int msg_type;

    @SerializedName("prepare_download_song_materials_content")
    public PrepareDownloadSongMaterialsContent prepareDownloadSongMaterialsContent;

    @SerializedName("send_signal_content")
    public C2593809zJ sendSignalContent;

    @SerializedName("switch_concert_volume_content")
    public SwitchConcertVolumeContent switchConcertVolumeContent;

    @SerializedName("switch_avatar_action_content")
    public SwitchAvatarActionContent switch_avatar_action_content;

    @SerializedName("switch_avatar_content")
    public SwitchAvatarContent switch_avatar_content;

    @SerializedName("switch_avatar_vad_mode_content")
    public SwitchAvatarVADModeContent switch_avatar_vad_mode_content;

    @SerializedName("switch_earphone_monitor_content")
    public SwitchEarphoneMonitorContent switch_earphone_monitor_content;

    @SerializedName("switch_full_song_status_content")
    public SwitchFullSongStatusContent switch_full_song_status_content;

    @SerializedName("switch_ktv_mode_content")
    public SwitchKtvModeContent switch_ktv_mode_content;

    @SerializedName("switch_lyric_status_content")
    public SwitchLyricStatusContent switch_lyric_status_content;

    @SerializedName("switch_scene_content")
    public SwitchSceneContent switch_scene_content;

    @SerializedName("switch_song_volume_content")
    public SwitchSongVolumeContent switch_song_volume_content;

    @SerializedName("switch_tuning_effect_content")
    public SwitchTuningEffectContent switch_tuning_effect_content;

    @SerializedName("switch_user_status_content")
    public SwitchUserStatusContent switch_user_status_content;

    @SerializedName("turn_over_camera_content")
    public C2590709yo turnOverCameraContent;

    public static int targetModeTransScene(int i) {
        switch (i) {
        }
        return 8;
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class InitLinkmicContent extends FlexModelBase<IInitLinkmicContent> implements IInitLinkmicContent {

        @SerializedName("target_mode")
        public int target_mode;

        @Override // com.bytedance.android.live.base.model.message.IInitLinkmicContent
        public int getTargetMode() {
            return this.target_mode;
        }

        public InitLinkmicContent() {
            super(IInitLinkmicContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class KtvEffectDegradeContent extends FlexModelBase<IKtvEffectDegradeContent> implements IKtvEffectDegradeContent {

        @SerializedName("effect_types")
        public List<Long> effectTypes;

        @Override // com.bytedance.android.live.base.model.message.IKtvEffectDegradeContent
        public List<Long> getEffectTypes() {
            return this.effectTypes;
        }

        public KtvEffectDegradeContent() {
            super(IKtvEffectDegradeContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PrepareDownloadSongMaterialsContent extends FlexModelBase<IPrepareDownloadSongMaterialsContent> implements IPrepareDownloadSongMaterialsContent {

        @SerializedName("music_list")
        public List<KtvMusic> musicList;

        @Override // com.bytedance.android.live.base.model.message.IPrepareDownloadSongMaterialsContent
        public List<KtvMusic> getMusicList() {
            return this.musicList;
        }

        public PrepareDownloadSongMaterialsContent() {
            super(IPrepareDownloadSongMaterialsContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchAvatarActionContent extends FlexModelBase<ISwitchAvatarActionContent> implements ISwitchAvatarActionContent {

        @SerializedName("action_type")
        public int avatarActionType;

        @SerializedName("avatar_id")
        public long avatarId;

        @SerializedName("loop_action_index")
        public long loopActionIndex;

        @SerializedName("single_action_id")
        public long singleActionId;

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarActionContent
        public int getAvatarActionType() {
            return this.avatarActionType;
        }

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarActionContent
        public long getAvatarId() {
            return this.avatarId;
        }

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarActionContent
        public long getLoopActionIndex() {
            return this.loopActionIndex;
        }

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarActionContent
        public long getSingleActionId() {
            return this.singleActionId;
        }

        public SwitchAvatarActionContent() {
            super(ISwitchAvatarActionContent.class);
        }

        public enum AvatarActionType {
            UnknownType(0),
            ActionTypeSingle(1),
            ActionTypeLoop(2);

            public final int value;

            AvatarActionType(int i) {
                this.value = i;
            }
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchAvatarContent extends FlexModelBase<ISwitchAvatarContent> implements ISwitchAvatarContent {

        @SerializedName("AvatarID")
        public long avatarId;

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarContent
        public long getAvatarId() {
            return this.avatarId;
        }

        public SwitchAvatarContent() {
            super(ISwitchAvatarContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchAvatarVADModeContent extends FlexModelBase<ISwitchAvatarVADModeContent> implements ISwitchAvatarVADModeContent {

        @SerializedName("mode")
        public int avatarVADMode;

        @Override // com.bytedance.android.live.base.model.message.ISwitchAvatarVADModeContent
        public int getAvatarVADMode() {
            return this.avatarVADMode;
        }

        public SwitchAvatarVADModeContent() {
            super(ISwitchAvatarVADModeContent.class);
        }

        public enum AvatarVADMode {
            UnknownType(0),
            VADModeOn(1),
            VADModeOff(2);

            public final int value;

            AvatarVADMode(int i) {
                this.value = i;
            }
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchConcertVolumeContent extends FlexModelBase<ISwitchConcertVolumeContent> implements ISwitchConcertVolumeContent {

        @SerializedName("volume")
        public double volume;

        @Override // com.bytedance.android.live.base.model.message.ISwitchConcertVolumeContent
        public double getVolume() {
            return this.volume;
        }

        public SwitchConcertVolumeContent() {
            super(ISwitchConcertVolumeContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchEarphoneMonitorContent extends FlexModelBase<ISwitchEarphoneMonitorContent> implements ISwitchEarphoneMonitorContent {

        @SerializedName("to_status")
        public int to_status;

        @Override // com.bytedance.android.live.base.model.message.ISwitchEarphoneMonitorContent
        public int getTo_status() {
            return this.to_status;
        }

        public SwitchEarphoneMonitorContent() {
            super(ISwitchEarphoneMonitorContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchFullSongStatusContent extends FlexModelBase<ISwitchFullSongStatusContent> implements ISwitchFullSongStatusContent {

        @SerializedName("to_status")
        public int to_status;

        @Override // com.bytedance.android.live.base.model.message.ISwitchFullSongStatusContent
        public int getTo_status() {
            return this.to_status;
        }

        public SwitchFullSongStatusContent() {
            super(ISwitchFullSongStatusContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchKtvModeContent extends FlexModelBase<ISwitchKtvModeContent> implements ISwitchKtvModeContent {

        @SerializedName("ktv_mode")
        public int ktv_mode;

        @Override // com.bytedance.android.live.base.model.message.ISwitchKtvModeContent
        public int getKtv_mode() {
            return this.ktv_mode;
        }

        public SwitchKtvModeContent() {
            super(ISwitchKtvModeContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchLyricStatusContent extends FlexModelBase<ISwitchLyricStatusContent> implements ISwitchLyricStatusContent {

        @SerializedName("to_status")
        public int to_status;

        @Override // com.bytedance.android.live.base.model.message.ISwitchLyricStatusContent
        public int getTo_status() {
            return this.to_status;
        }

        public SwitchLyricStatusContent() {
            super(ISwitchLyricStatusContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchSceneContent extends FlexModelBase<ISwitchSceneContent> implements ISwitchSceneContent {

        @SerializedName("target_mode")
        public int target_mode;

        @Override // com.bytedance.android.live.base.model.message.ISwitchSceneContent
        public int getTargetMode() {
            return this.target_mode;
        }

        public SwitchSceneContent() {
            super(ISwitchSceneContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchSongVolumeContent extends FlexModelBase<ISwitchSongVolumeContent> implements ISwitchSongVolumeContent {

        @SerializedName("accompaniment_volume")
        public int accompaniment_volume;

        @SerializedName("chorus_singers_volume")
        public int chorus_singers_volume;

        @SerializedName("singer_volume")
        public int singer_volume;

        @Override // com.bytedance.android.live.base.model.message.ISwitchSongVolumeContent
        public int accompaniment_volume() {
            return this.accompaniment_volume;
        }

        @Override // com.bytedance.android.live.base.model.message.ISwitchSongVolumeContent
        public int chorus_singers_volume() {
            return this.chorus_singers_volume;
        }

        @Override // com.bytedance.android.live.base.model.message.ISwitchSongVolumeContent
        public int singer_volume() {
            return this.singer_volume;
        }

        public SwitchSongVolumeContent() {
            super(ISwitchSongVolumeContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchTuningEffectContent extends FlexModelBase<ISwitchTuningEffectContent> implements ISwitchTuningEffectContent {

        @SerializedName("to_effect_name")
        public String to_effect_name;

        @Override // com.bytedance.android.live.base.model.message.ISwitchTuningEffectContent
        public String getTo_effect_name() {
            return this.to_effect_name;
        }

        public SwitchTuningEffectContent() {
            super(ISwitchTuningEffectContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class SwitchUserStatusContent extends FlexModelBase<ISwitchUserStatusContent> implements ISwitchUserStatusContent {

        @SerializedName("type")
        public int userStatusType;

        @Override // com.bytedance.android.live.base.model.message.ISwitchUserStatusContent
        public int getUserStatusType() {
            return this.userStatusType;
        }

        public SwitchUserStatusContent() {
            super(ISwitchUserStatusContent.class);
        }

        public enum UserStatusType {
            UnknownType(0),
            Silence(1),
            UnSilence(2);

            public final int value;

            UserStatusType(int i) {
                this.value = i;
            }
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicBigEventMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public InitLinkmicContent getInit_linkmic_content() {
        return this.init_linkmic_content;
    }

    public KtvEffectDegradeContent getKtv_effect_degrade_content() {
        return this.ktv_effect_degrade_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public int getMsgType() {
        return this.msg_type;
    }

    public int getMsg_type() {
        return this.msg_type;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public IPrepareDownloadSongMaterialsContent getPrepareDownloadSongMaterialsContent() {
        return this.prepareDownloadSongMaterialsContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public C2593809zJ getSendSignalContent() {
        return this.sendSignalContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public ISwitchConcertVolumeContent getSwitchConcertVolumeContent() {
        return this.switchConcertVolumeContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchAvatarActionContent getSwitch_avatar_action_content() {
        return this.switch_avatar_action_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchAvatarContent getSwitch_avatar_content() {
        return this.switch_avatar_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchAvatarVADModeContent getSwitch_avatar_vad_mode_content() {
        return this.switch_avatar_vad_mode_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchEarphoneMonitorContent getSwitch_earphone_monitor_content() {
        return this.switch_earphone_monitor_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchFullSongStatusContent getSwitch_full_song_status_content() {
        return this.switch_full_song_status_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchKtvModeContent getSwitch_ktv_mode_content() {
        return this.switch_ktv_mode_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchLyricStatusContent getSwitch_lyric_status_content() {
        return this.switch_lyric_status_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchSceneContent getSwitch_scene_content() {
        return this.switch_scene_content;
    }

    public SwitchSongVolumeContent getSwitch_song_volume_content() {
        return this.switch_song_volume_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public SwitchTuningEffectContent getSwitch_tuning_effect_content() {
        return this.switch_tuning_effect_content;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage
    public ISwitchUserStatusContent getSwitch_user_status_content() {
        return this.switch_user_status_content;
    }

    public LinkMicBigEventMessage() {
        this.type = MessageType.LINK_MIC_BIG_EVENT;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBigEventMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBigEventMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }

    public static Pair<Integer, Integer> targetModeTransParam(int i) {
        int i2;
        int iTargetModeTransScene = targetModeTransScene(i);
        if (i != 3) {
            if (i != 16) {
                i2 = 0;
            } else {
                i2 = 7;
            }
        } else {
            i2 = 2;
        }
        return new Pair<>(Integer.valueOf(iTargetModeTransScene), Integer.valueOf(i2));
    }

    public enum BigEventSendSignalType {
        BigEventSendSignalTypeUnKnow(0),
        BigEventSendSignalTypeBackground(1),
        BigEventSendSignalTypeFrondend(2);

        public final int value;

        BigEventSendSignalType(int i) {
            this.value = i;
        }
    }

    public enum KtvMode {
        KTVMODE_NONE(0),
        KTVMODE_ANCHORKTV(1),
        KTVMODE_BGMKTV(2),
        KTVMODE_VIDEOKTV(3);

        public final int value;

        KtvMode(int i) {
            this.value = i;
        }
    }
}
