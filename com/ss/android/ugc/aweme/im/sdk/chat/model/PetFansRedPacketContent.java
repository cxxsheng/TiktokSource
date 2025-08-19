package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes29.dex */
public final class PetFansRedPacketContent extends BaseContent {

    @SerializedName("is_denge_redpacket")
    public String isDengeRedpacket;

    @SerializedName("order_no")
    public String redPacketOrderNo;

    @SerializedName("room_owner_id")
    public String roomOwnerId;

    @SerializedName("room_owner_sec_id")
    public String roomOwnerSecId;

    @SerializedName("room_schema")
    public String roomSchema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("video_author_id")
    public String videoAuthorUid;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_schema")
    public String videoSchema;

    public final String getPushDetail() {
        return "[抖音红包]宠粉红包";
    }

    public final String getRedPacketOrderNo() {
        return this.redPacketOrderNo;
    }

    public final String getRoomOwnerId() {
        return this.roomOwnerId;
    }

    public final String getRoomOwnerSecId() {
        return this.roomOwnerSecId;
    }

    public final String getRoomSchema() {
        return this.roomSchema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoAuthorUid() {
        return this.videoAuthorUid;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoSchema() {
        return this.videoSchema;
    }

    public final String isDengeRedpacket() {
        return this.isDengeRedpacket;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[宠粉红包]");
        sb.append(this.title);
        return StringBuilderCache.release(sb);
    }

    public final void setDengeRedpacket(String str) {
        this.isDengeRedpacket = str;
    }

    public final void setRedPacketOrderNo(String str) {
        this.redPacketOrderNo = str;
    }

    public final void setRoomOwnerId(String str) {
        this.roomOwnerId = str;
    }

    public final void setRoomOwnerSecId(String str) {
        this.roomOwnerSecId = str;
    }

    public final void setRoomSchema(String str) {
        this.roomSchema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoAuthorUid(String str) {
        this.videoAuthorUid = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoSchema(String str) {
        this.videoSchema = str;
    }
}
