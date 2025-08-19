package com.ss.android.ugc.aweme.im.format.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class FormatRoom implements Serializable {

    @SerializedName("avatar_alias_name")
    public final String avatarAliasName;

    @SerializedName("avatar_rtc_uid")
    public final String avatarRtcUid;

    @SerializedName("biz_room_id")
    public final String bizRoomId;

    @SerializedName("avatar_interactive_mode")
    public final int digitalManMode;

    @SerializedName("disable_avatar_switch_mode")
    public final boolean disableSwitchAvatarMode;

    @SerializedName("disable_avatar_switch_mode_reason")
    public final String disableSwitchAvatarModeReason;

    @SerializedName("discussion_topic")
    public final String discussionTopic;

    @SerializedName("domain_code")
    public final String domainCode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("format_info")
    public final FormatUser formatInfo;

    @SerializedName("is_assistant")
    public final boolean isAssistant;

    @SerializedName("is_send_topic_card")
    public boolean isSendTopic;

    @SerializedName("is_send_welcome")
    public boolean isSendWelcome;

    @SerializedName("live_core_info")
    public final String liveCoreInfo;

    @SerializedName("owner")
    public final Owner owner;

    @SerializedName("rtc_ext_info")
    public final String rtcExtInfo;

    @SerializedName("rtc_info")
    public final RtcInfo rtcInfo;

    @SerializedName("team_type")
    public final long teamType;

    @SerializedName("user_interactive_mode")
    public final int userMode;

    @SerializedName("compliance_text")
    public final String securityHint = "";

    @SerializedName("topic_card_style")
    public int topicCardStyle = 1;

    public static final class Extra implements Serializable {

        @SerializedName("block_format_post")
        public final String blockFormatPost;

        @SerializedName("enable_send_image")
        public final boolean enableOtherSendImage;

        @SerializedName("enable_send_video")
        public final boolean enableOtherSendVideo;

        @SerializedName("new_year_sfx_switch")
        public final String newYearSfxSwitch;

        @SerializedName("request_topic_card")
        public final String requestTopicCard;

        public final String getBlockFormatPost() {
            return this.blockFormatPost;
        }

        public final boolean getEnableOtherSendImage() {
            return this.enableOtherSendImage;
        }

        public final boolean getEnableOtherSendVideo() {
            return this.enableOtherSendVideo;
        }

        public final String getNewYearSfxSwitch() {
            return this.newYearSfxSwitch;
        }

        public final String getRequestTopicCard() {
            return this.requestTopicCard;
        }
    }

    public static final class FormatUser implements Serializable {

        @SerializedName("avatar_desc")
        public final String avatarDesc = "AI";

        @SerializedName("background_color")
        public final String backGroundColor;

        @SerializedName("digital_id")
        public final Long digitalId;

        @SerializedName("format_id")
        public final long formatId;

        @SerializedName("is_show")
        public final Boolean isShow;

        public final String getAvatarDesc() {
            return this.avatarDesc;
        }

        public final String getBackGroundColor() {
            return this.backGroundColor;
        }

        public final Long getDigitalId() {
            return this.digitalId;
        }

        public final long getFormatId() {
            return this.formatId;
        }

        public final Boolean isShow() {
            return this.isShow;
        }
    }

    /* loaded from: classes35.dex */
    public static final class RtcInfo implements Serializable {

        @SerializedName("rtc_app_id")
        public final String rtcAppId;

        @SerializedName("rtc_room_id")
        public final String rtcRoomId;

        @SerializedName("rtc_token")
        public final String rtcToken;

        @SerializedName("rtc_uid")
        public final String rtcUid;

        public final String getRtcAppId() {
            return this.rtcAppId;
        }

        public final String getRtcRoomId() {
            return this.rtcRoomId;
        }

        public final String getRtcToken() {
            return this.rtcToken;
        }

        public final String getRtcUid() {
            return this.rtcUid;
        }
    }

    public final String getAvatarAliasName() {
        return this.avatarAliasName;
    }

    public final String getAvatarRtcUid() {
        return this.avatarRtcUid;
    }

    public final String getBizRoomId() {
        return this.bizRoomId;
    }

    public final int getDigitalManMode() {
        return this.digitalManMode;
    }

    public final boolean getDisableSwitchAvatarMode() {
        return this.disableSwitchAvatarMode;
    }

    public final String getDisableSwitchAvatarModeReason() {
        return this.disableSwitchAvatarModeReason;
    }

    public final String getDiscussionTopic() {
        return this.discussionTopic;
    }

    public final String getDomainCode() {
        return this.domainCode;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final FormatUser getFormatInfo() {
        return this.formatInfo;
    }

    public final String getLiveCoreInfo() {
        return this.liveCoreInfo;
    }

    public final Owner getOwner() {
        return this.owner;
    }

    public final String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    public final RtcInfo getRtcInfo() {
        return this.rtcInfo;
    }

    public final String getSecurityHint() {
        return this.securityHint;
    }

    public final long getTeamType() {
        return this.teamType;
    }

    public final int getTopicCardStyle() {
        return this.topicCardStyle;
    }

    public final int getUserMode() {
        return this.userMode;
    }

    public final boolean isAssistant() {
        return this.isAssistant;
    }

    public final boolean isSendTopic() {
        return this.isSendTopic;
    }

    public final boolean isSendWelcome() {
        return this.isSendWelcome;
    }

    public final void setSendTopic(boolean z) {
        this.isSendTopic = z;
    }

    public final void setSendWelcome(boolean z) {
        this.isSendWelcome = z;
    }

    public final void setTopicCardStyle(int i) {
        this.topicCardStyle = i;
    }
}
