package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ParticipantExt {

    @SerializedName("e:p_avatar")
    public final String avatar;

    @SerializedName("p:mic_status")
    public final String micState;

    @SerializedName("e:p_nickname")
    public final String nickName;

    @SerializedName("e:p_event_type")
    public final String pEventType;

    @SerializedName("voip.ringtone_info")
    public final String ringToneMusicStr;

    @SerializedName("p:share_small_window")
    public final String shareSmallWindow;

    @SerializedName("e:p_stage")
    public final String stage;

    @SerializedName("voip.rtc_session_id")
    public final String voipSessionId;

    public final ParticipantExt copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new ParticipantExt(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParticipantExt)) {
            return false;
        }
        ParticipantExt participantExt = (ParticipantExt) obj;
        return Intrinsics.areEqual(this.avatar, participantExt.avatar) && Intrinsics.areEqual(this.nickName, participantExt.nickName) && Intrinsics.areEqual(this.stage, participantExt.stage) && Intrinsics.areEqual(this.pEventType, participantExt.pEventType) && Intrinsics.areEqual(this.shareSmallWindow, participantExt.shareSmallWindow) && Intrinsics.areEqual(this.ringToneMusicStr, participantExt.ringToneMusicStr) && Intrinsics.areEqual(this.micState, participantExt.micState) && Intrinsics.areEqual(this.voipSessionId, participantExt.voipSessionId);
    }

    public int hashCode() {
        String str = this.avatar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pEventType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shareSmallWindow;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ringToneMusicStr;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.micState;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.voipSessionId;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParticipantExt(avatar=");
        sb.append(this.avatar);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", stage=");
        sb.append(this.stage);
        sb.append(", pEventType=");
        sb.append(this.pEventType);
        sb.append(", shareSmallWindow=");
        sb.append(this.shareSmallWindow);
        sb.append(", ringToneMusicStr=");
        sb.append(this.ringToneMusicStr);
        sb.append(", micState=");
        sb.append(this.micState);
        sb.append(", voipSessionId=");
        sb.append(this.voipSessionId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getMicState() {
        return this.micState;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getPEventType() {
        return this.pEventType;
    }

    public final String getRingToneMusicStr() {
        return this.ringToneMusicStr;
    }

    public final String getShareSmallWindow() {
        return this.shareSmallWindow;
    }

    public final String getStage() {
        return this.stage;
    }

    public final String getVoipSessionId() {
        return this.voipSessionId;
    }

    public ParticipantExt() {
        this(null, null, null, null, null, null, null, null);
    }

    public ParticipantExt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.avatar = str;
        this.nickName = str2;
        this.stage = str3;
        this.pEventType = str4;
        this.shareSmallWindow = str5;
        this.ringToneMusicStr = str6;
        this.micState = str7;
        this.voipSessionId = str8;
    }
}
