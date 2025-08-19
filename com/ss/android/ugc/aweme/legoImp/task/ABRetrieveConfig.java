package com.ss.android.ugc.aweme.legoImp.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ABRetrieveConfig {

    @SerializedName("ab_key")
    public final String abKey;

    @SerializedName("ab_params_length")
    public final int abParamsLength;

    @SerializedName("bool_list")
    public final List<String> boolConfig;

    @SerializedName("disable_invalid_update")
    public final boolean disableInvalidUpdate;

    @SerializedName("float_list")
    public final List<String> floatConfig;

    @SerializedName("int_list")
    public final List<String> intConfig;

    @SerializedName("long_list")
    public final List<String> longConfig;

    @SerializedName("string_list")
    public final List<String> stringConfig;

    public final ABRetrieveConfig copy(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String abKey, int i, boolean z) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return new ABRetrieveConfig(list, list2, list3, list4, list5, abKey, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ABRetrieveConfig)) {
            return false;
        }
        ABRetrieveConfig aBRetrieveConfig = (ABRetrieveConfig) obj;
        return Intrinsics.areEqual(this.boolConfig, aBRetrieveConfig.boolConfig) && Intrinsics.areEqual(this.intConfig, aBRetrieveConfig.intConfig) && Intrinsics.areEqual(this.longConfig, aBRetrieveConfig.longConfig) && Intrinsics.areEqual(this.floatConfig, aBRetrieveConfig.floatConfig) && Intrinsics.areEqual(this.stringConfig, aBRetrieveConfig.stringConfig) && Intrinsics.areEqual(this.abKey, aBRetrieveConfig.abKey) && this.abParamsLength == aBRetrieveConfig.abParamsLength && this.disableInvalidUpdate == aBRetrieveConfig.disableInvalidUpdate;
    }

    public int hashCode() {
        List<String> list = this.boolConfig;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.intConfig;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.longConfig;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.floatConfig;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.stringConfig;
        return ((((((iHashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31) + this.abKey.hashCode()) * 31) + this.abParamsLength) * 31) + (this.disableInvalidUpdate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABRetrieveConfig(boolConfig=");
        sb.append(this.boolConfig);
        sb.append(", intConfig=");
        sb.append(this.intConfig);
        sb.append(", longConfig=");
        sb.append(this.longConfig);
        sb.append(", floatConfig=");
        sb.append(this.floatConfig);
        sb.append(", stringConfig=");
        sb.append(this.stringConfig);
        sb.append(", abKey=");
        sb.append(this.abKey);
        sb.append(", abParamsLength=");
        sb.append(this.abParamsLength);
        sb.append(", disableInvalidUpdate=");
        sb.append(this.disableInvalidUpdate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAbKey() {
        return this.abKey;
    }

    public final int getAbParamsLength() {
        return this.abParamsLength;
    }

    public final List<String> getBoolConfig() {
        return this.boolConfig;
    }

    public final boolean getDisableInvalidUpdate() {
        return this.disableInvalidUpdate;
    }

    public final List<String> getFloatConfig() {
        return this.floatConfig;
    }

    public final List<String> getIntConfig() {
        return this.intConfig;
    }

    public final List<String> getLongConfig() {
        return this.longConfig;
    }

    public final List<String> getStringConfig() {
        return this.stringConfig;
    }

    public ABRetrieveConfig() {
        this(null, null, null, null, null, "player_ab_retrieve_config", 100, false);
    }

    public ABRetrieveConfig(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String abKey, int i, boolean z) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        this.boolConfig = list;
        this.intConfig = list2;
        this.longConfig = list3;
        this.floatConfig = list4;
        this.stringConfig = list5;
        this.abKey = abKey;
        this.abParamsLength = i;
        this.disableInvalidUpdate = z;
    }
}
