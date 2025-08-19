package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchShopWindowControlInfo implements Serializable {

    @SerializedName("card_protocol_type")
    public CardProtocolTypeInfo cardProtocolTypeInfo;

    @SerializedName("slot_type")
    public String cardSlotType;

    @SerializedName("has_lynx_long_press_ability")
    public boolean hasLynxLongPressAbility;

    @SerializedName("jump_destination")
    public String jumpDestination;

    @SerializedName("out_play_type")
    public String outPlayType;

    @SerializedName("replay_video_start_time")
    public String replayVideoPlayStartTime = "";

    @SerializedName("shield_user_line")
    public Integer shieldUserLine;

    public final CardProtocolTypeInfo getCardProtocolTypeInfo() {
        return this.cardProtocolTypeInfo;
    }

    public final String getCardSlotType() {
        return this.cardSlotType;
    }

    public final boolean getHasLynxLongPressAbility() {
        return this.hasLynxLongPressAbility;
    }

    public final String getJumpDestination() {
        return this.jumpDestination;
    }

    public final String getOutPlayType() {
        return this.outPlayType;
    }

    public final String getReplayVideoPlayStartTime() {
        return this.replayVideoPlayStartTime;
    }

    public final Integer getShieldUserLine() {
        return this.shieldUserLine;
    }

    public final void setCardProtocolTypeInfo(CardProtocolTypeInfo cardProtocolTypeInfo) {
        this.cardProtocolTypeInfo = cardProtocolTypeInfo;
    }

    public final void setCardSlotType(String str) {
        this.cardSlotType = str;
    }

    public final void setHasLynxLongPressAbility(boolean z) {
        this.hasLynxLongPressAbility = z;
    }

    public final void setJumpDestination(String str) {
        this.jumpDestination = str;
    }

    public final void setOutPlayType(String str) {
        this.outPlayType = str;
    }

    public final void setReplayVideoPlayStartTime(String str) {
        this.replayVideoPlayStartTime = str;
    }

    public final void setShieldUserLine(Integer num) {
        this.shieldUserLine = num;
    }
}
