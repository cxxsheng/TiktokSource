package com.bytedance.locallife.aweme.groupon.basic.cacheability;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CacheData {

    @SerializedName("bundle")
    public final String bundle;

    @SerializedName("channel")
    public final String channel;

    @SerializedName("check_params")
    public final List<String> checkParams;

    @SerializedName("raw_data")
    public final String rawData;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("visit_time")
    public final Long visitTime;

    public final CacheData copy(String str, String str2, String str3, List<String> list, String str4, Long l) {
        return new CacheData(str, str2, str3, list, str4, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheData)) {
            return false;
        }
        CacheData cacheData = (CacheData) obj;
        return Intrinsics.areEqual(this.channel, cacheData.channel) && Intrinsics.areEqual(this.bundle, cacheData.bundle) && Intrinsics.areEqual(this.schema, cacheData.schema) && Intrinsics.areEqual(this.checkParams, cacheData.checkParams) && Intrinsics.areEqual(this.rawData, cacheData.rawData) && Intrinsics.areEqual(this.visitTime, cacheData.visitTime);
    }

    public int hashCode() {
        String str = this.channel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bundle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.checkParams;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.rawData;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.visitTime;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheData(channel=");
        sb.append(this.channel);
        sb.append(", bundle=");
        sb.append(this.bundle);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", checkParams=");
        sb.append(this.checkParams);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(", visitTime=");
        sb.append(this.visitTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final List<String> getCheckParams() {
        return this.checkParams;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Long getVisitTime() {
        return this.visitTime;
    }

    public CacheData() {
        this(null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    public CacheData(String str, String str2, String str3, List<String> list, String str4, Long l) {
        this.channel = str;
        this.bundle = str2;
        this.schema = str3;
        this.checkParams = list;
        this.rawData = str4;
        this.visitTime = l;
    }
}
