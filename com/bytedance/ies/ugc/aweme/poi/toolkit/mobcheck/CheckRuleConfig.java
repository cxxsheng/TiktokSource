package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CheckRuleConfig extends VersionSection implements Serializable {

    @SerializedName("android_owner")
    public final String androidOwner;

    @SerializedName("error_msg")
    public final String errorMsg;

    @SerializedName("ios_owner")
    public final String iosOwner;

    @SerializedName("name")
    public final String name;

    @SerializedName("param_configs")
    public final List<ParamConfig> paramConfigs;

    public final CheckRuleConfig copy(String str, String str2, String str3, String str4, List<ParamConfig> list) {
        return new CheckRuleConfig(str, str2, str3, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckRuleConfig)) {
            return false;
        }
        CheckRuleConfig checkRuleConfig = (CheckRuleConfig) obj;
        return Intrinsics.areEqual(this.name, checkRuleConfig.name) && Intrinsics.areEqual(this.errorMsg, checkRuleConfig.errorMsg) && Intrinsics.areEqual(this.androidOwner, checkRuleConfig.androidOwner) && Intrinsics.areEqual(this.iosOwner, checkRuleConfig.iosOwner) && Intrinsics.areEqual(this.paramConfigs, checkRuleConfig.paramConfigs);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.androidOwner;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iosOwner;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<ParamConfig> list = this.paramConfigs;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckRuleConfig(name=");
        sb.append(this.name);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", androidOwner=");
        sb.append(this.androidOwner);
        sb.append(", iosOwner=");
        sb.append(this.iosOwner);
        sb.append(", paramConfigs=");
        sb.append(this.paramConfigs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAndroidOwner() {
        return this.androidOwner;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getIosOwner() {
        return this.iosOwner;
    }

    public final String getName() {
        return this.name;
    }

    public final List<ParamConfig> getParamConfigs() {
        return this.paramConfigs;
    }

    public CheckRuleConfig() {
        this(null, null, null, null, null);
    }

    public CheckRuleConfig(String str, String str2, String str3, String str4, List<ParamConfig> list) {
        this.name = str;
        this.errorMsg = str2;
        this.androidOwner = str3;
        this.iosOwner = str4;
        this.paramConfigs = list;
    }
}
