package com.bytedance.android.xr.fusion.feedshare;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class FeedShareRoomABInfo implements Serializable {

    @SerializedName("voip_feed_share_add_chat")
    public Integer addChatEnable = 0;

    @SerializedName("voip_feed_share_modify_volume")
    public Integer modifyVolumeEnable = 0;

    @SerializedName("callee_swap")
    public Integer calleeSwapEnable = 0;

    @SerializedName("media_type")
    public Integer mediaType = 0;

    @SerializedName("support_photos")
    public Integer supportPhotos = 1;

    @SerializedName("support_long_video_tab")
    public Integer supportLongVideoTab = 0;

    @SerializedName("support_long_video_scroll")
    public Integer supportLongVideoScroll = 0;

    @SerializedName("support_long_video_detail_entrance")
    public Integer supportLongVideoDetailEntrance = 0;

    @SerializedName("support_pinch")
    public Integer supportPinch = 0;

    @SerializedName("support_speed")
    public Integer supportSpeed = 0;

    public final Integer getAddChatEnable() {
        return this.addChatEnable;
    }

    public final Integer getCalleeSwapEnable() {
        return this.calleeSwapEnable;
    }

    public final Integer getMediaType() {
        return this.mediaType;
    }

    public final Integer getModifyVolumeEnable() {
        return this.modifyVolumeEnable;
    }

    public final Integer getSupportLongVideoDetailEntrance() {
        return this.supportLongVideoDetailEntrance;
    }

    public final Integer getSupportLongVideoScroll() {
        return this.supportLongVideoScroll;
    }

    public final Integer getSupportLongVideoTab() {
        return this.supportLongVideoTab;
    }

    public final Integer getSupportPhotos() {
        return this.supportPhotos;
    }

    public final Integer getSupportPinch() {
        return this.supportPinch;
    }

    public final Integer getSupportSpeed() {
        return this.supportSpeed;
    }

    public final void setAddChatEnable(Integer num) {
        this.addChatEnable = num;
    }

    public final void setCalleeSwapEnable(Integer num) {
        this.calleeSwapEnable = num;
    }

    public final void setMediaType(Integer num) {
        this.mediaType = num;
    }

    public final void setModifyVolumeEnable(Integer num) {
        this.modifyVolumeEnable = num;
    }

    public final void setSupportLongVideoDetailEntrance(Integer num) {
        this.supportLongVideoDetailEntrance = num;
    }

    public final void setSupportLongVideoScroll(Integer num) {
        this.supportLongVideoScroll = num;
    }

    public final void setSupportLongVideoTab(Integer num) {
        this.supportLongVideoTab = num;
    }

    public final void setSupportPhotos(Integer num) {
        this.supportPhotos = num;
    }

    public final void setSupportPinch(Integer num) {
        this.supportPinch = num;
    }

    public final void setSupportSpeed(Integer num) {
        this.supportSpeed = num;
    }
}
