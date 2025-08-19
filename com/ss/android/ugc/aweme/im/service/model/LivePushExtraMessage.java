package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public final class LivePushExtraMessage implements Serializable {

    @SerializedName("author_id")
    public long authorId;

    @SerializedName("distribute_id")
    public long distributeUserId;

    @SerializedName("is_paid_live")
    public int isPaidLive;

    @SerializedName("live_room_mode")
    public int liveRoomMode;

    @SerializedName("paid_live_type")
    public Integer paidLiveType;

    @SerializedName("room_data")
    public String roomData;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("watch_paidlive_status")
    public String watchPaidliveStatus;

    @SerializedName("anchor_type")
    public String anchorType = "";

    @SerializedName("log_id")
    public String logId = "";

    @SerializedName("push_source")
    public String pushSource = "";

    @SerializedName("privacy_status")
    public String privacyStatus = "";

    @SerializedName("function_type")
    public String functionType = "";

    @SerializedName("distribute_source")
    public String distributeSource = "";

    @SerializedName("avatar_style")
    public String avatarStyle = "";

    @SerializedName("ext_tag")
    public String extraTag = "";

    @SerializedName("ext_button_text")
    public String extraButtonText = "";

    @SerializedName("item_type")
    public String itemType = "";

    @SerializedName("event_type")
    public String eventType = "";

    @SerializedName("push_type")
    public String pushType = "";

    @Deprecated(message = "使用pushbody.ttpush_event_extra替代")
    public static /* synthetic */ void getEventType$annotations() {
    }

    @Deprecated(message = "使用pushbody.ttpush_event_extra替代")
    public static /* synthetic */ void getItemType$annotations() {
    }

    @Deprecated(message = "使用pushbody.ttpush_event_extra替代")
    public static /* synthetic */ void getPushType$annotations() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AVATAR_STYLE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AVATAR_STYLE[] $VALUES;
        public static final AVATAR_STYLE LIVE_AVATAR_PREMIERE_CIRCLE;
        public static final AVATAR_STYLE NONE;
        public static final AVATAR_STYLE ONLY_AVATAR;
        public static final AVATAR_STYLE PREVIEW_WITHOUT_LABEL;
        public static final AVATAR_STYLE PREVIEW_WITH_LABEL;
        public final String VALUE;

        public static EnumEntries<AVATAR_STYLE> getEntries() {
            return $ENTRIES;
        }

        public final String getVALUE() {
            return this.VALUE;
        }

        public static AVATAR_STYLE[] values() {
            return (AVATAR_STYLE[]) $VALUES.clone();
        }

        static {
            AVATAR_STYLE avatar_style = new AVATAR_STYLE("LIVE_AVATAR_PREMIERE_CIRCLE", 0, "live_premiere_circle");
            LIVE_AVATAR_PREMIERE_CIRCLE = avatar_style;
            AVATAR_STYLE avatar_style2 = new AVATAR_STYLE("ONLY_AVATAR", 1, "only_avatar");
            ONLY_AVATAR = avatar_style2;
            AVATAR_STYLE avatar_style3 = new AVATAR_STYLE("NONE", 2, "none");
            NONE = avatar_style3;
            AVATAR_STYLE avatar_style4 = new AVATAR_STYLE("PREVIEW_WITH_LABEL", 3, "preview_with_label");
            PREVIEW_WITH_LABEL = avatar_style4;
            AVATAR_STYLE avatar_style5 = new AVATAR_STYLE("PREVIEW_WITHOUT_LABEL", 4, "preview_without_label");
            PREVIEW_WITHOUT_LABEL = avatar_style5;
            AVATAR_STYLE[] avatar_styleArr = {avatar_style, avatar_style2, avatar_style3, avatar_style4, avatar_style5};
            $VALUES = avatar_styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(avatar_styleArr);
        }

        public static AVATAR_STYLE valueOf(String str) {
            return (AVATAR_STYLE) Enum.valueOf(AVATAR_STYLE.class, str);
        }

        public AVATAR_STYLE(String str, int i, String str2) {
            this.VALUE = str2;
        }
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final long getAuthorId() {
        return this.authorId;
    }

    public final String getAvatarStyle() {
        return this.avatarStyle;
    }

    public final String getDistributeSource() {
        return this.distributeSource;
    }

    public final long getDistributeUserId() {
        return this.distributeUserId;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getExtraButtonText() {
        return this.extraButtonText;
    }

    public final String getExtraTag() {
        return this.extraTag;
    }

    public final String getFunctionType() {
        return this.functionType;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final int getLiveRoomMode() {
        return this.liveRoomMode;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getPrivacyStatus() {
        return this.privacyStatus;
    }

    public final String getPushSource() {
        return this.pushSource;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getRoomData() {
        return this.roomData;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final String getWatchPaidliveStatus() {
        return this.watchPaidliveStatus;
    }

    public final int getIsPaidLive() {
        Integer num;
        if (this.isPaidLive == 1 || ((num = this.paidLiveType) != null && num.intValue() == 1)) {
            return 1;
        }
        return 0;
    }

    public final void setAnchorType(String str) {
        this.anchorType = str;
    }

    public final void setAuthorId(long j) {
        this.authorId = j;
    }

    public final void setAvatarStyle(String str) {
        this.avatarStyle = str;
    }

    public final void setDistributeSource(String str) {
        this.distributeSource = str;
    }

    public final void setDistributeUserId(long j) {
        this.distributeUserId = j;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setExtraButtonText(String str) {
        this.extraButtonText = str;
    }

    public final void setExtraTag(String str) {
        this.extraTag = str;
    }

    public final void setFunctionType(String str) {
        this.functionType = str;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setLiveRoomMode(int i) {
        this.liveRoomMode = i;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setPrivacyStatus(String str) {
        this.privacyStatus = str;
    }

    public final void setPushSource(String str) {
        this.pushSource = str;
    }

    public final void setPushType(String str) {
        this.pushType = str;
    }

    public final void setRoomData(String str) {
        this.roomData = str;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setWatchPaidliveStatus(String str) {
        this.watchPaidliveStatus = str;
    }
}
