package com.bytedance.android.xr.xrsdk_api.model;

import X.C1393170mFU;
import X.C1815420xEX;
import X.InterfaceC1302110jsc;
import X.InterfaceC1814580xDB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.music.model.Music;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Participant implements InterfaceC1814580xDB, InterfaceC1302110jsc, Serializable {
    public int camera_off;
    public String ext;
    public String features;
    public final long im_user_id;
    public final String is_host;
    public int is_recording;
    public int p_type;
    public final String sec_user_id;
    public int status;

    public final Participant copy(long j, int i, int i2, String is_host, int i3, String sec_user_id, String str, String str2, int i4) {
        Intrinsics.checkNotNullParameter(is_host, "is_host");
        Intrinsics.checkNotNullParameter(sec_user_id, "sec_user_id");
        return new Participant(j, i, i2, is_host, i3, sec_user_id, str, str2, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Participant)) {
            return false;
        }
        Participant participant = (Participant) obj;
        return this.im_user_id == participant.im_user_id && this.status == participant.status && this.is_recording == participant.is_recording && Intrinsics.areEqual(this.is_host, participant.is_host) && this.camera_off == participant.camera_off && Intrinsics.areEqual(this.sec_user_id, participant.sec_user_id) && Intrinsics.areEqual(this.features, participant.features) && Intrinsics.areEqual(this.ext, participant.ext) && this.p_type == participant.p_type;
    }

    public int hashCode() {
        long j = this.im_user_id;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.status) * 31) + this.is_recording) * 31) + this.is_host.hashCode()) * 31) + this.camera_off) * 31) + this.sec_user_id.hashCode()) * 31;
        String str = this.features;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ext;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.p_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Participant(im_user_id=");
        sb.append(this.im_user_id);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", is_recording=");
        sb.append(this.is_recording);
        sb.append(", is_host=");
        sb.append(this.is_host);
        sb.append(", camera_off=");
        sb.append(this.camera_off);
        sb.append(", sec_user_id=");
        sb.append(this.sec_user_id);
        sb.append(", features=");
        sb.append(this.features);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(", p_type=");
        sb.append(this.p_type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCamera_off() {
        return this.camera_off;
    }

    public final String getExt() {
        return this.ext;
    }

    public final String getFeatures() {
        return this.features;
    }

    public final long getIm_user_id() {
        return this.im_user_id;
    }

    public final int getP_type() {
        return this.p_type;
    }

    public final String getSec_user_id() {
        return this.sec_user_id;
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // X.InterfaceC1814580xDB
    public long getUserImUid() {
        return this.im_user_id;
    }

    @Override // X.InterfaceC1814580xDB
    public String getUserSecUid() {
        return this.sec_user_id;
    }

    public final String is_host() {
        return this.is_host;
    }

    public final int is_recording() {
        return this.is_recording;
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getPType() {
        return Integer.valueOf(this.p_type);
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getParticipantType() {
        return Integer.valueOf(this.p_type);
    }

    public Integer getRoleType() {
        return -1;
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getUserStatus() {
        return Integer.valueOf(this.status);
    }

    @Override // X.InterfaceC1814580xDB
    public XrParticipantFeature getEnableConfigMap() {
        C1815420xEX c1815420xEX = XrParticipantFeature.Companion;
        String str = this.features;
        c1815420xEX.getClass();
        return C1815420xEX.LIZ(str);
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isAccepted() {
        if (this.status == VoipStatus.ACCEPTED.getValue()) {
            return true;
        }
        return false;
    }

    public boolean isCalling() {
        if (this.status == VoipStatus.CALLING.getValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isCameraOff() {
        if (this.camera_off == CameraState.CLOSE.getState()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isHost() {
        return Intrinsics.areEqual(this.is_host, ProfileManager.VERSION);
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isMicOff() {
        if (getMicStatus() == MicState.CLOSE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isOnTheCall() {
        if (this.status == VoipStatus.ONTHECALL.getValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isRecording() {
        if (this.is_recording == RecordState.IS_RECORDING.getState()) {
            return true;
        }
        return false;
    }

    public boolean isRinging() {
        if (this.status == VoipStatus.RINGING.getValue()) {
            return true;
        }
        return false;
    }

    public Participant() {
        this(0L, 0, 0, "", 0, "", null, null, ParticipantType.USER.getValue());
    }

    private final MicState getMicStatus() {
        String micState = null;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            ParticipantExt participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
            if (participantExt != null) {
                micState = participantExt.getMicState();
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "gmic1sta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(micState, ProfileManager.VERSION)) {
            return MicState.OPEN;
        }
        if (Intrinsics.areEqual(micState, "0")) {
            return MicState.CLOSE;
        }
        return MicState.OPEN;
    }

    public Integer getExternalPEventType() {
        ParticipantExt participantExt;
        int iLJIIJJI;
        String pEventType;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "gext2pety", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            participantExt = null;
        }
        if (this.p_type != ParticipantType.SYSTEM.getValue()) {
            return null;
        }
        if (participantExt != null && (pEventType = participantExt.getPEventType()) != null) {
            iLJIIJJI = C1393170mFU.LJIIJJI(pEventType);
        } else {
            iLJIIJJI = 0;
        }
        return Integer.valueOf(iLJIIJJI);
    }

    @Override // X.InterfaceC1814580xDB
    public XrExternalUserInfo getExternalUserDisPlayInfo() {
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            ParticipantExt participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
            if (participantExt != null) {
                String avatar = participantExt.getAvatar();
                String nickName = participantExt.getNickName();
                if (avatar != null || nickName != null) {
                    return new XrExternalUserInfo(avatar, nickName);
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "gext2usdis10pli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        return null;
    }

    public String getExternalUserFeedShareWindowStatus() {
        ParticipantExt participantExt;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "gext2usfeshwista", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            participantExt = null;
        }
        if (participantExt == null) {
            return null;
        }
        return participantExt.getShareSmallWindow();
    }

    public Integer getExternalUserStage() {
        ParticipantExt participantExt;
        int iLJIIJJI;
        String stage;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "gext2ussta6", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            participantExt = null;
        }
        if (this.p_type != ParticipantType.SYSTEM.getValue()) {
            return null;
        }
        if (participantExt != null && (stage = participantExt.getStage()) != null) {
            iLJIIJJI = C1393170mFU.LJIIJJI(stage);
        } else {
            iLJIIJJI = 0;
        }
        return Integer.valueOf(iLJIIJJI);
    }

    public Music getRingToneMusic() {
        String ringToneMusicStr;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            ParticipantExt participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
            Gson gson2 = new Gson();
            if (participantExt == null) {
                ringToneMusicStr = null;
            } else {
                ringToneMusicStr = participantExt.getRingToneMusicStr();
            }
            return (Music) GsonProtectorUtils.fromJson(gson2, ringToneMusicStr, Music.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "getRingToneMusic", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1814580xDB
    public String getVoipSessionId() {
        String voipSessionId;
        try {
            Gson gson = new Gson();
            String str = this.ext;
            if (str == null) {
                str = "";
            }
            ParticipantExt participantExt = (ParticipantExt) GsonProtectorUtils.fromJson(gson, str, ParticipantExt.class);
            if (participantExt == null || (voipSessionId = participantExt.getVoipSessionId()) == null) {
                return "";
            }
            return voipSessionId;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.par8", "getVoipSessionId", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return "";
        }
    }

    public final void setCamera_off(int i) {
        this.camera_off = i;
    }

    public final void setExt(String str) {
        this.ext = str;
    }

    public final void setFeatures(String str) {
        this.features = str;
    }

    public final void setP_type(int i) {
        this.p_type = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void set_recording(int i) {
        this.is_recording = i;
    }

    public void updateCameraOff(boolean z) {
        this.camera_off = z ? 1 : 0;
    }

    public Participant(long j, int i, int i2, String is_host, int i3, String sec_user_id, String str, String str2, int i4) {
        Intrinsics.checkNotNullParameter(is_host, "is_host");
        Intrinsics.checkNotNullParameter(sec_user_id, "sec_user_id");
        this.im_user_id = j;
        this.status = i;
        this.is_recording = i2;
        this.is_host = is_host;
        this.camera_off = i3;
        this.sec_user_id = sec_user_id;
        this.features = str;
        this.ext = str2;
        this.p_type = i4;
    }
}
