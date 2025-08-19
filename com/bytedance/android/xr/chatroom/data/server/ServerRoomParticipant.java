package com.bytedance.android.xr.chatroom.data.server;

import X.C1393170mFU;
import X.C1815420xEX;
import X.C1816860xGr;
import X.C1822360xPj;
import X.InterfaceC1814580xDB;
import com.bytedance.android.xr.chatroom.ChatRoomRole;
import com.bytedance.android.xr.xrsdk_api.model.MicState;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ServerRoomParticipant implements InterfaceC1814580xDB {
    public static final C1816860xGr Companion = new Object() { // from class: X.0xGr
    };

    @SerializedName("ext")
    public Map<String, String> extras;
    public boolean fromVoip;

    @SerializedName("role")
    public Integer role;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public Long userId;

    @SerializedName("status")
    public int status = VoipStatus.VOIP_STATUS_NOT_USED.getValue();

    @SerializedName("p_type")
    public int p_type = ParticipantType.USER.getValue();

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final boolean getFromVoip() {
        return this.fromVoip;
    }

    public final int getP_type() {
        return this.p_type;
    }

    public final Integer getRole() {
        return this.role;
    }

    public Integer getRoleType() {
        return this.role;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Long getUserId() {
        return this.userId;
    }

    @Override // X.InterfaceC1814580xDB
    public String getUserSecUid() {
        return this.secUid;
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getPType() {
        return Integer.valueOf(this.p_type);
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getParticipantType() {
        return Integer.valueOf(this.p_type);
    }

    @Override // X.InterfaceC1814580xDB
    public Integer getUserStatus() {
        return Integer.valueOf(this.status);
    }

    public String getExternalUserFeedShareWindowStatus() {
        Map<String, String> map = this.extras;
        if (map != null) {
            return map.get("p:share_small_window");
        }
        return null;
    }

    @Override // X.InterfaceC1814580xDB
    public long getUserImUid() {
        Long l = this.userId;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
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
        return Intrinsics.areEqual(cameraOff(), ProfileManager.VERSION);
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

    public boolean isRinging() {
        if (this.status == VoipStatus.RINGING.getValue()) {
            return true;
        }
        return false;
    }

    private final String cameraOff() {
        String str;
        Map<String, String> map = this.extras;
        if (map == null || (str = map.get("camera_off")) == null) {
            return ProfileManager.VERSION;
        }
        return str;
    }

    @Override // X.InterfaceC1814580xDB
    public String getVoipSessionId() {
        String str;
        Map<String, String> map = this.extras;
        if (map == null || (str = map.get("voip.rtc_session_id")) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isHost() {
        Integer num = this.role;
        int value = ChatRoomRole.OWNER.getVALUE();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    private final MicState getMicStatus() {
        String str;
        Map<String, String> map = this.extras;
        if (map != null) {
            str = map.get("p:mic_status");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return MicState.OPEN;
        }
        if (Intrinsics.areEqual(str, "0")) {
            return MicState.CLOSE;
        }
        return MicState.OPEN;
    }

    @Override // X.InterfaceC1814580xDB
    public XrParticipantFeature getEnableConfigMap() {
        String str = null;
        if (this.fromVoip) {
            C1815420xEX c1815420xEX = XrParticipantFeature.Companion;
            Map<String, String> map = this.extras;
            if (map != null) {
                str = map.get("voip:participant_features");
            }
            c1815420xEX.getClass();
            return C1815420xEX.LIZ(str);
        }
        C1815420xEX c1815420xEX2 = XrParticipantFeature.Companion;
        Map<String, String> map2 = this.extras;
        if (map2 != null) {
            str = map2.get("chat_room:features");
        }
        c1815420xEX2.getClass();
        return C1815420xEX.LIZ(str);
    }

    public Integer getExternalPEventType() {
        int iLJIIJJI;
        String str;
        if (this.p_type == ParticipantType.SYSTEM.getValue()) {
            Map<String, String> map = this.extras;
            if (map != null && (str = map.get("e:p_event_type")) != null) {
                iLJIIJJI = C1393170mFU.LJIIJJI(str);
            } else {
                iLJIIJJI = 0;
            }
            return Integer.valueOf(iLJIIJJI);
        }
        return null;
    }

    @Override // X.InterfaceC1814580xDB
    public XrExternalUserInfo getExternalUserDisPlayInfo() {
        String str;
        String str2;
        Map<String, String> map = this.extras;
        if (map != null) {
            str = map.get("e:p_avatar");
        } else {
            str = null;
        }
        if (this.p_type != ParticipantType.SYSTEM.getValue()) {
            return null;
        }
        Map<String, String> map2 = this.extras;
        if (map2 != null) {
            str2 = map2.get("e:p_nickname");
        } else {
            str2 = null;
        }
        if (str == null && str2 == null) {
            return null;
        }
        return new XrExternalUserInfo(str, str2);
    }

    public Integer getExternalUserStage() {
        int iLJIIJJI;
        String str;
        if (this.p_type == ParticipantType.SYSTEM.getValue()) {
            Map<String, String> map = this.extras;
            if (map != null && (str = map.get("e:p_stage")) != null) {
                iLJIIJJI = C1393170mFU.LJIIJJI(str);
            } else {
                iLJIIJJI = 0;
            }
            return Integer.valueOf(iLJIIJJI);
        }
        return null;
    }

    public Music getRingToneMusic() {
        String str;
        try {
            Gson gson = new Gson();
            Map<String, String> map = this.extras;
            if (map == null || (str = map.get("voip.ringtone_info")) == null) {
                str = "";
            }
            return (Music) GsonProtectorUtils.fromJson(gson, str, Music.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ch.dat.ser4.ServerRoomParticipant", "getRingToneMusic", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1814580xDB
    public boolean isRecording() {
        Map<String, String> map;
        String str;
        if (!this.fromVoip || (map = this.extras) == null || (str = map.get("voip:is_recording")) == null || Integer.parseInt(str) != RecordState.IS_RECORDING.getState()) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerRoomParticipant{userId=");
        sb.append(this.userId);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", role=");
        sb.append(this.role);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(", isCameraOff=");
        sb.append(isCameraOff());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setExtras(Map<String, String> map) {
        this.extras = map;
    }

    public final void setFromVoip(boolean z) {
        this.fromVoip = z;
    }

    public final void setP_type(int i) {
        this.p_type = i;
    }

    public final void setRole(Integer num) {
        this.role = num;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public void updateCameraOff(boolean z) {
        C1822360xPj.LJIIIIZZ(new ALambdaS147S0110000_36(this, z, 6), null);
    }
}
