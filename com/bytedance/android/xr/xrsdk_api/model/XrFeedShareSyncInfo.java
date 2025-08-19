package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFeedShareSyncInfo {

    @SerializedName("cmd")
    public final Integer cmd;

    @SerializedName("from_uid")
    public Long from_uid;

    @SerializedName("guest_sliding_off")
    public final Integer guestSlidingOff;

    @SerializedName("host_sliding_off")
    public final Integer hostSlidingOff;

    @SerializedName("identifier")
    public final String identifier;

    @SerializedName("index")
    public final Long index;

    @SerializedName("is_active")
    public Integer is_active;

    @SerializedName("monitor_info")
    public String monitor_info;

    @SerializedName("payload")
    public String payload;

    @SerializedName("room_feature")
    public Integer room_feature;

    @SerializedName("sharing_id")
    public Long sharing_id;

    @SerializedName("version")
    public Integer version;

    public final Integer getCmd() {
        return this.cmd;
    }

    public final Long getFrom_uid() {
        return this.from_uid;
    }

    public final Integer getGuestSlidingOff() {
        return this.guestSlidingOff;
    }

    public final Integer getHostSlidingOff() {
        return this.hostSlidingOff;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Long getIndex() {
        return this.index;
    }

    public final String getMonitor_info() {
        return this.monitor_info;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final Integer getRoom_feature() {
        return this.room_feature;
    }

    public final Long getSharing_id() {
        return this.sharing_id;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final Integer is_active() {
        return this.is_active;
    }

    public XrFeedShareSyncInfo() {
        this("", -1L, -1L, -1, 1, 0, null, null, null, null, null, null);
    }

    public final void setFrom_uid(Long l) {
        this.from_uid = l;
    }

    public final void setMonitor_info(String str) {
        this.monitor_info = str;
    }

    public final void setPayload(String str) {
        this.payload = str;
    }

    public final void setRoom_feature(Integer num) {
        this.room_feature = num;
    }

    public final void setSharing_id(Long l) {
        this.sharing_id = l;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }

    public final void set_active(Integer num) {
        this.is_active = num;
    }

    public final XrFeedShareSyncInfo transSEIModel2FeedModel(XrFeedShareSyncInfo seiModel) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        return new XrFeedShareSyncInfo(seiModel.payload, seiModel.from_uid, seiModel.sharing_id, seiModel.version, seiModel.is_active, seiModel.room_feature, seiModel.index, seiModel.identifier, seiModel.monitor_info, null, null, seiModel.cmd);
    }

    public XrFeedShareSyncInfo(String str, Long l, Long l2, Integer num, Integer num2, Integer num3, Long l3, String str2, String str3, Integer num4, Integer num5, Integer num6) {
        this.payload = str;
        this.from_uid = l;
        this.sharing_id = l2;
        this.version = num;
        this.is_active = num2;
        this.room_feature = num3;
        this.index = l3;
        this.identifier = str2;
        this.monitor_info = str3;
        this.hostSlidingOff = num4;
        this.guestSlidingOff = num5;
        this.cmd = num6;
    }
}
