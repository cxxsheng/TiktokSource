package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "后续不再扩展字段，逐步使用RTM代替")
/* loaded from: classes31.dex */
public final class VoipFeedShareSEIModel {

    @SerializedName("from_uid")
    public Long from_uid;

    @SerializedName("identifier")
    public final String identifier;

    @SerializedName("index")
    public final Long index;

    @SerializedName("is_active")
    public Integer is_active;

    @SerializedName("monitor_info")
    public String monitor_info;

    @SerializedName("need_report")
    public Integer need_report;

    @SerializedName("payload")
    public String payload;

    @SerializedName("room_feature")
    public Integer room_feature;

    @SerializedName("sharing_id")
    public Long sharing_id;

    @SerializedName("version")
    public Integer version;

    public final VoipFeedShareSEIModel copy(String str, Long l, Long l2, Integer num, Integer num2, Integer num3, Integer num4, Long l3, String str2, String str3) {
        return new VoipFeedShareSEIModel(str, l, l2, num, num2, num3, num4, l3, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoipFeedShareSEIModel)) {
            return false;
        }
        VoipFeedShareSEIModel voipFeedShareSEIModel = (VoipFeedShareSEIModel) obj;
        return Intrinsics.areEqual(this.payload, voipFeedShareSEIModel.payload) && Intrinsics.areEqual(this.from_uid, voipFeedShareSEIModel.from_uid) && Intrinsics.areEqual(this.sharing_id, voipFeedShareSEIModel.sharing_id) && Intrinsics.areEqual(this.version, voipFeedShareSEIModel.version) && Intrinsics.areEqual(this.is_active, voipFeedShareSEIModel.is_active) && Intrinsics.areEqual(this.room_feature, voipFeedShareSEIModel.room_feature) && Intrinsics.areEqual(this.need_report, voipFeedShareSEIModel.need_report) && Intrinsics.areEqual(this.index, voipFeedShareSEIModel.index) && Intrinsics.areEqual(this.identifier, voipFeedShareSEIModel.identifier) && Intrinsics.areEqual(this.monitor_info, voipFeedShareSEIModel.monitor_info);
    }

    public int hashCode() {
        String str = this.payload;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.from_uid;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.sharing_id;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.version;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.is_active;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.room_feature;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.need_report;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l3 = this.index;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.identifier;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monitor_info;
        return iHashCode9 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipFeedShareSEIModel(payload=");
        sb.append(this.payload);
        sb.append(", from_uid=");
        sb.append(this.from_uid);
        sb.append(", sharing_id=");
        sb.append(this.sharing_id);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", is_active=");
        sb.append(this.is_active);
        sb.append(", room_feature=");
        sb.append(this.room_feature);
        sb.append(", need_report=");
        sb.append(this.need_report);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", identifier=");
        sb.append(this.identifier);
        sb.append(", monitor_info=");
        sb.append(this.monitor_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getFrom_uid() {
        return this.from_uid;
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

    public final Integer getNeed_report() {
        return this.need_report;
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

    public VoipFeedShareSEIModel() {
        this("", -1L, -1L, -1, 1, 0, 0, null, null, null);
    }

    public final void setFrom_uid(Long l) {
        this.from_uid = l;
    }

    public final void setMonitor_info(String str) {
        this.monitor_info = str;
    }

    public final void setNeed_report(Integer num) {
        this.need_report = num;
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

    public VoipFeedShareSEIModel(String str, Long l, Long l2, Integer num, Integer num2, Integer num3, Integer num4, Long l3, String str2, String str3) {
        this.payload = str;
        this.from_uid = l;
        this.sharing_id = l2;
        this.version = num;
        this.is_active = num2;
        this.room_feature = num3;
        this.need_report = num4;
        this.index = l3;
        this.identifier = str2;
        this.monitor_info = str3;
    }
}
