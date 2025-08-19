package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class RedPacket implements Serializable {

    @SerializedName("author_avatar_url")
    public String authorAvatarUrl;

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("end_apply_time")
    public long endApplyTime;
    public long localEndApplyTime;
    public long localScatterTime;
    public long localServerNativeTimeOffset;
    public long localStartApplyTime;
    public long localStartApplyTimeForCountDown = Long.MIN_VALUE;
    public long lynxScatterTime;

    @SerializedName("max_amount")
    public long maxAmount;

    @SerializedName("pendant_background_url")
    public String pendantBackgroundUrl;

    @SerializedName("preheat_time")
    public long preHeatTime;

    @SerializedName("redpack_activity_id")
    public String redPacketActivityId;

    @SerializedName("redpack_activity_name")
    public String redPacketActivityName;

    @SerializedName("redpack_type")
    public Integer redPacketType;

    @SerializedName("redpack_after_background_url")
    public String redpackAfterBackgroundUrl;

    @SerializedName("redpack_after_belt_url")
    public String redpackAfterBeltUrl;

    @SerializedName("redpack_front_background_url")
    public String redpackFrontBackgroundUrl;

    @SerializedName("redpack_label")
    public String redpackLabel;

    @SerializedName("scatter_time")
    public long scatterTime;

    @SerializedName("schema")
    public String schema;

    @SerializedName("server_time")
    public Long serverTime;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("start_apply_time")
    public long startApplyTime;

    @SerializedName("total_amount")
    public long totalAmount;

    public final String getAuthorAvatarUrl() {
        return this.authorAvatarUrl;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final long getEndApplyTime() {
        return this.endApplyTime;
    }

    public final long getLocalEndApplyTime() {
        return this.localEndApplyTime;
    }

    public final long getLocalScatterTime() {
        return this.localScatterTime;
    }

    public final long getLocalServerNativeTimeOffset() {
        return this.localServerNativeTimeOffset;
    }

    public final long getLocalStartApplyTime() {
        return this.localStartApplyTime;
    }

    public final long getLocalStartApplyTimeForCountDown() {
        return this.localStartApplyTimeForCountDown;
    }

    public final long getLynxScatterTime() {
        return this.lynxScatterTime;
    }

    public final long getMaxAmount() {
        return this.maxAmount;
    }

    public final String getPendantBackgroundUrl() {
        return this.pendantBackgroundUrl;
    }

    public final long getPreHeatTime() {
        return this.preHeatTime;
    }

    public final String getRedPacketActivityId() {
        return this.redPacketActivityId;
    }

    public final String getRedPacketActivityName() {
        return this.redPacketActivityName;
    }

    public final Integer getRedPacketType() {
        return this.redPacketType;
    }

    public final String getRedpackAfterBackgroundUrl() {
        return this.redpackAfterBackgroundUrl;
    }

    public final String getRedpackAfterBeltUrl() {
        return this.redpackAfterBeltUrl;
    }

    public final String getRedpackFrontBackgroundUrl() {
        return this.redpackFrontBackgroundUrl;
    }

    public final String getRedpackLabel() {
        return this.redpackLabel;
    }

    public final long getScatterTime() {
        return this.scatterTime;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final long getStartApplyTime() {
        return this.startApplyTime;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final void setAuthorAvatarUrl(String str) {
        this.authorAvatarUrl = str;
    }

    public final void setAuthorName(String str) {
        this.authorName = str;
    }

    public final void setEndApplyTime(long j) {
        this.endApplyTime = j;
    }

    public final void setLocalEndApplyTime(long j) {
        this.localEndApplyTime = j;
    }

    public final void setLocalScatterTime(long j) {
        this.localScatterTime = j;
    }

    public final void setLocalServerNativeTimeOffset(long j) {
        this.localServerNativeTimeOffset = j;
    }

    public final void setLocalStartApplyTime(long j) {
        this.localStartApplyTime = j;
    }

    public final void setLocalStartApplyTimeForCountDown(long j) {
        this.localStartApplyTimeForCountDown = j;
    }

    public final void setLynxScatterTime(long j) {
        this.lynxScatterTime = j;
    }

    public final void setMaxAmount(long j) {
        this.maxAmount = j;
    }

    public final void setPendantBackgroundUrl(String str) {
        this.pendantBackgroundUrl = str;
    }

    public final void setPreHeatTime(long j) {
        this.preHeatTime = j;
    }

    public final void setRedPacketActivityId(String str) {
        this.redPacketActivityId = str;
    }

    public final void setRedPacketActivityName(String str) {
        this.redPacketActivityName = str;
    }

    public final void setRedPacketType(Integer num) {
        this.redPacketType = num;
    }

    public final void setRedpackAfterBackgroundUrl(String str) {
        this.redpackAfterBackgroundUrl = str;
    }

    public final void setRedpackAfterBeltUrl(String str) {
        this.redpackAfterBeltUrl = str;
    }

    public final void setRedpackFrontBackgroundUrl(String str) {
        this.redpackFrontBackgroundUrl = str;
    }

    public final void setRedpackLabel(String str) {
        this.redpackLabel = str;
    }

    public final void setScatterTime(long j) {
        this.scatterTime = j;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setServerTime(Long l) {
        this.serverTime = l;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setStartApplyTime(long j) {
        this.startApplyTime = j;
    }

    public final void setTotalAmount(long j) {
        this.totalAmount = j;
    }
}
