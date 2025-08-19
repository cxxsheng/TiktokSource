package com.bytedance.android.xr.xrsdk_api.model;

import O.O;
import X.C1815420xEX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrParticipantFeature {
    public static final C1815420xEX Companion = new C1815420xEX();

    @SerializedName("callee_swap")
    public String calleeSwap;

    @SerializedName("camera_flip_switch")
    public String cameraFlipSwitch;

    @SerializedName("camera_off_switch")
    public String cameraOffSwitch;

    @SerializedName("effect_panel")
    public String effectPanel;

    @SerializedName("effect_play")
    public String effectPlay;

    @SerializedName("group_callee_pre_join")
    public String groupCalleePreJoin;

    @SerializedName("1v1_invite")
    public String invite;

    @SerializedName("makeup")
    public String makeupPanel;

    @SerializedName("support_set_mic_status")
    public String modifyMicStatus;

    @SerializedName("pre_join")
    public String preJoin;

    @SerializedName("rtv_feed")
    public String rtvFeed;

    @SerializedName("rtv_game")
    public String rtvGame;

    @SerializedName("show_avatar")
    public String showAvatar;

    @SerializedName("support_apply")
    public String supportApply;

    @SerializedName("support_live")
    public String supportLive;

    @SerializedName("support_rtm")
    public String supportRtm;

    @SerializedName("support_multi_speed")
    public String supportSpeed;

    public final XrParticipantFeature copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        return new XrParticipantFeature(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrParticipantFeature)) {
            return false;
        }
        XrParticipantFeature xrParticipantFeature = (XrParticipantFeature) obj;
        return Intrinsics.areEqual(this.cameraOffSwitch, xrParticipantFeature.cameraOffSwitch) && Intrinsics.areEqual(this.cameraFlipSwitch, xrParticipantFeature.cameraFlipSwitch) && Intrinsics.areEqual(this.effectPanel, xrParticipantFeature.effectPanel) && Intrinsics.areEqual(this.makeupPanel, xrParticipantFeature.makeupPanel) && Intrinsics.areEqual(this.effectPlay, xrParticipantFeature.effectPlay) && Intrinsics.areEqual(this.preJoin, xrParticipantFeature.preJoin) && Intrinsics.areEqual(this.invite, xrParticipantFeature.invite) && Intrinsics.areEqual(this.rtvFeed, xrParticipantFeature.rtvFeed) && Intrinsics.areEqual(this.rtvGame, xrParticipantFeature.rtvGame) && Intrinsics.areEqual(this.calleeSwap, xrParticipantFeature.calleeSwap) && Intrinsics.areEqual(this.groupCalleePreJoin, xrParticipantFeature.groupCalleePreJoin) && Intrinsics.areEqual(this.supportRtm, xrParticipantFeature.supportRtm) && Intrinsics.areEqual(this.showAvatar, xrParticipantFeature.showAvatar) && Intrinsics.areEqual(this.supportLive, xrParticipantFeature.supportLive) && Intrinsics.areEqual(this.supportApply, xrParticipantFeature.supportApply) && Intrinsics.areEqual(this.supportSpeed, xrParticipantFeature.supportSpeed) && Intrinsics.areEqual(this.modifyMicStatus, xrParticipantFeature.modifyMicStatus);
    }

    public int hashCode() {
        String str = this.cameraOffSwitch;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cameraFlipSwitch;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.effectPanel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.makeupPanel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.effectPlay;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.preJoin;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.invite;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.rtvFeed;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.rtvGame;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.calleeSwap;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.groupCalleePreJoin;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.supportRtm;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.showAvatar;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.supportLive;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.supportApply;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.supportSpeed;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.modifyMicStatus;
        return iHashCode16 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return O.C("XrParticipantFeature(cameraOffSwitch=", this.cameraOffSwitch, ", cameraFlipSwitch=", this.cameraFlipSwitch, ", effectPanel=", this.effectPanel, ", makeupPanel=", this.makeupPanel, ", effectPlay=", this.effectPlay, ", preJoin=", this.preJoin, ", invite=", this.invite, ", rtvFeed=", this.rtvFeed, ", rtvGame=", this.rtvGame, ", calleeSwap=", this.calleeSwap, ", groupCalleePreJoin=", this.groupCalleePreJoin, ", supportRtm=", this.supportRtm, ", showAvatar=", this.showAvatar, ", supportLive=", this.supportLive, ", supportApply=", this.supportApply, ", supportSpeed=", this.supportSpeed, ", modifyMicStatus=", this.modifyMicStatus, ')');
    }

    public final String getCalleeSwap() {
        return this.calleeSwap;
    }

    public final String getCameraFlipSwitch() {
        return this.cameraFlipSwitch;
    }

    public final String getCameraOffSwitch() {
        return this.cameraOffSwitch;
    }

    public final String getEffectPanel() {
        return this.effectPanel;
    }

    public final String getEffectPlay() {
        return this.effectPlay;
    }

    public final String getGroupCalleePreJoin() {
        return this.groupCalleePreJoin;
    }

    public final String getInvite() {
        return this.invite;
    }

    public final String getMakeupPanel() {
        return this.makeupPanel;
    }

    public final String getModifyMicStatus() {
        return this.modifyMicStatus;
    }

    public final String getPreJoin() {
        return this.preJoin;
    }

    public final String getRtvFeed() {
        return this.rtvFeed;
    }

    public final String getRtvGame() {
        return this.rtvGame;
    }

    public final String getShowAvatar() {
        return this.showAvatar;
    }

    public final String getSupportApply() {
        return this.supportApply;
    }

    public final String getSupportLive() {
        return this.supportLive;
    }

    public final String getSupportRtm() {
        return this.supportRtm;
    }

    public final String getSupportSpeed() {
        return this.supportSpeed;
    }

    public XrParticipantFeature() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCalleeSwap(String str) {
        this.calleeSwap = str;
    }

    public final void setCameraFlipSwitch(String str) {
        this.cameraFlipSwitch = str;
    }

    public final void setCameraOffSwitch(String str) {
        this.cameraOffSwitch = str;
    }

    public final void setEffectPanel(String str) {
        this.effectPanel = str;
    }

    public final void setEffectPlay(String str) {
        this.effectPlay = str;
    }

    public final void setGroupCalleePreJoin(String str) {
        this.groupCalleePreJoin = str;
    }

    public final void setInvite(String str) {
        this.invite = str;
    }

    public final void setMakeupPanel(String str) {
        this.makeupPanel = str;
    }

    public final void setModifyMicStatus(String str) {
        this.modifyMicStatus = str;
    }

    public final void setPreJoin(String str) {
        this.preJoin = str;
    }

    public final void setRtvFeed(String str) {
        this.rtvFeed = str;
    }

    public final void setRtvGame(String str) {
        this.rtvGame = str;
    }

    public final void setShowAvatar(String str) {
        this.showAvatar = str;
    }

    public final void setSupportApply(String str) {
        this.supportApply = str;
    }

    public final void setSupportLive(String str) {
        this.supportLive = str;
    }

    public final void setSupportRtm(String str) {
        this.supportRtm = str;
    }

    public final void setSupportSpeed(String str) {
        this.supportSpeed = str;
    }

    public final boolean hideItem(String str) {
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public XrParticipantFeature(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        this.cameraOffSwitch = str;
        this.cameraFlipSwitch = str2;
        this.effectPanel = str3;
        this.makeupPanel = str4;
        this.effectPlay = str5;
        this.preJoin = str6;
        this.invite = str7;
        this.rtvFeed = str8;
        this.rtvGame = str9;
        this.calleeSwap = str10;
        this.groupCalleePreJoin = str11;
        this.supportRtm = str12;
        this.showAvatar = str13;
        this.supportLive = str14;
        this.supportApply = str15;
        this.supportSpeed = str16;
        this.modifyMicStatus = str17;
    }
}
