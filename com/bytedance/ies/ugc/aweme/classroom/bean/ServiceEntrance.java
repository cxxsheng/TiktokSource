package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ServiceEntrance implements Serializable {

    @SerializedName("badge_number")
    public Integer badgeNumber;

    @SerializedName("badge_type")
    public final Integer badgeType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final ServiceEntranceExtra extra;
    public Integer iconResourceId;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("log_extra_map")
    public final Map<String, String> logExtra;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public final int schemaType;

    @SerializedName("service_type")
    public final String serviceType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ServiceEntrance copy(String str, Integer num, Integer num2, int i, String str2, String str3, String str4, ServiceEntranceExtra serviceEntranceExtra, Map<String, String> map) {
        return new ServiceEntrance(str, num, num2, i, str2, str3, str4, serviceEntranceExtra, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceEntrance)) {
            return false;
        }
        ServiceEntrance serviceEntrance = (ServiceEntrance) obj;
        return Intrinsics.areEqual(this.title, serviceEntrance.title) && Intrinsics.areEqual(this.badgeType, serviceEntrance.badgeType) && Intrinsics.areEqual(this.badgeNumber, serviceEntrance.badgeNumber) && this.schemaType == serviceEntrance.schemaType && Intrinsics.areEqual(this.schema, serviceEntrance.schema) && Intrinsics.areEqual(this.iconUrl, serviceEntrance.iconUrl) && Intrinsics.areEqual(this.serviceType, serviceEntrance.serviceType) && Intrinsics.areEqual(this.extra, serviceEntrance.extra) && Intrinsics.areEqual(this.logExtra, serviceEntrance.logExtra);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.badgeType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.badgeNumber;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.schemaType) * 31;
        String str2 = this.schema;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serviceType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ServiceEntranceExtra serviceEntranceExtra = this.extra;
        int iHashCode7 = (iHashCode6 + (serviceEntranceExtra == null ? 0 : serviceEntranceExtra.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceEntrance(title=");
        sb.append(this.title);
        sb.append(", badgeType=");
        sb.append(this.badgeType);
        sb.append(", badgeNumber=");
        sb.append(this.badgeNumber);
        sb.append(", schemaType=");
        sb.append(this.schemaType);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBadgeNumber() {
        return this.badgeNumber;
    }

    public final Integer getBadgeType() {
        return this.badgeType;
    }

    public final ServiceEntranceExtra getExtra() {
        return this.extra;
    }

    public final Integer getIconResourceId() {
        return this.iconResourceId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final String getTitle() {
        return this.title;
    }

    public ServiceEntrance() {
        this(null, null, null, SchemaType.AWEME.getType(), null, null, null, null, null);
    }

    public final void setBadgeNumber(Integer num) {
        this.badgeNumber = num;
    }

    public final void setIconResourceId(Integer num) {
        this.iconResourceId = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public ServiceEntrance(String str, Integer num, Integer num2, int i, String str2, String str3, String str4, ServiceEntranceExtra serviceEntranceExtra, Map<String, String> map) {
        this.title = str;
        this.badgeType = num;
        this.badgeNumber = num2;
        this.schemaType = i;
        this.schema = str2;
        this.iconUrl = str3;
        this.serviceType = str4;
        this.extra = serviceEntranceExtra;
        this.logExtra = map;
    }
}
