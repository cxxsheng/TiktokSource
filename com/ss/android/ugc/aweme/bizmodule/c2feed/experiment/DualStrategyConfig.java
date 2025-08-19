package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DualStrategyConfig {

    @SerializedName("append_queries")
    public final SchemaQueryValue[] appendQuerys;

    @SerializedName("card_opt_strategy")
    public final Integer optStrategy;

    @SerializedName("schema_list")
    public final String[] schemaList;

    public final DualStrategyConfig copy(Integer num, String[] strArr, SchemaQueryValue[] schemaQueryValueArr) {
        return new DualStrategyConfig(num, strArr, schemaQueryValueArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualStrategyConfig)) {
            return false;
        }
        DualStrategyConfig dualStrategyConfig = (DualStrategyConfig) obj;
        return Intrinsics.areEqual(this.optStrategy, dualStrategyConfig.optStrategy) && Intrinsics.areEqual(this.schemaList, dualStrategyConfig.schemaList) && Intrinsics.areEqual(this.appendQuerys, dualStrategyConfig.appendQuerys);
    }

    public int hashCode() {
        Integer num = this.optStrategy;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String[] strArr = this.schemaList;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        SchemaQueryValue[] schemaQueryValueArr = this.appendQuerys;
        return iHashCode2 + (schemaQueryValueArr != null ? Arrays.hashCode(schemaQueryValueArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DualStrategyConfig(optStrategy=");
        sb.append(this.optStrategy);
        sb.append(", schemaList=");
        sb.append(Arrays.toString(this.schemaList));
        sb.append(", appendQuerys=");
        sb.append(Arrays.toString(this.appendQuerys));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SchemaQueryValue[] getAppendQuerys() {
        return this.appendQuerys;
    }

    public final Integer getOptStrategy() {
        return this.optStrategy;
    }

    public final String[] getSchemaList() {
        return this.schemaList;
    }

    public DualStrategyConfig() {
        this(0, null, null);
    }

    public DualStrategyConfig(Integer num, String[] strArr, SchemaQueryValue[] schemaQueryValueArr) {
        this.optStrategy = num;
        this.schemaList = strArr;
        this.appendQuerys = schemaQueryValueArr;
    }
}
