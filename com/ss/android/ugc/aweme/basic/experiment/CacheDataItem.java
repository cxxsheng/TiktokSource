package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CacheDataItem {

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("config_id")
    public final Integer configID;

    @SerializedName("data")
    public final String data;

    @SerializedName("expect_schema_param")
    public final List<String> expectSchemaParam;

    @SerializedName("expiration_time")
    public final Long expirationTime;

    @SerializedName("schema")
    public final String schema;

    public final CacheDataItem copy(Integer num, Integer num2, List<String> list, String str, String str2, Long l) {
        return new CacheDataItem(num, num2, list, str, str2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheDataItem)) {
            return false;
        }
        CacheDataItem cacheDataItem = (CacheDataItem) obj;
        return Intrinsics.areEqual(this.configID, cacheDataItem.configID) && Intrinsics.areEqual(this.cardType, cacheDataItem.cardType) && Intrinsics.areEqual(this.expectSchemaParam, cacheDataItem.expectSchemaParam) && Intrinsics.areEqual(this.schema, cacheDataItem.schema) && Intrinsics.areEqual(this.data, cacheDataItem.data) && Intrinsics.areEqual(this.expirationTime, cacheDataItem.expirationTime);
    }

    public int hashCode() {
        Integer num = this.configID;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.cardType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.expectSchemaParam;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.schema;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.expirationTime;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheDataItem(configID=");
        sb.append(this.configID);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", expectSchemaParam=");
        sb.append(this.expectSchemaParam);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", expirationTime=");
        sb.append(this.expirationTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final Integer getConfigID() {
        return this.configID;
    }

    public final String getData() {
        return this.data;
    }

    public final List<String> getExpectSchemaParam() {
        return this.expectSchemaParam;
    }

    public final Long getExpirationTime() {
        return this.expirationTime;
    }

    public final String getSchema() {
        return this.schema;
    }

    public CacheDataItem() {
        this(null, null, null, null, null, null);
    }

    public CacheDataItem(Integer num, Integer num2, List<String> list, String str, String str2, Long l) {
        this.configID = num;
        this.cardType = num2;
        this.expectSchemaParam = list;
        this.schema = str;
        this.data = str2;
        this.expirationTime = l;
    }
}
