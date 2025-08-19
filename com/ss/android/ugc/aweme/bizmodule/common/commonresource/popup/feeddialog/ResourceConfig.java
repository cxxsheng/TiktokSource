package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C994910bt8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ResourceConfig {
    public static final C994910bt8 Companion = new Object() { // from class: X.0bt8
    };

    @SerializedName("btm_codes")
    public final List<String> btmCodes;

    @SerializedName("enable")
    public final Integer enable;

    @SerializedName("lynx_bg_image_opt_config")
    public final String lynxBgImageOptConfig;

    @SerializedName("preload_mode")
    public final Integer preloadMode;

    @SerializedName("schema_config")
    public final List<SchemaConfig> schemaConfigs;

    @SerializedName("url_parse_mode")
    public final Integer urlParseMode;

    public final ResourceConfig copy(Integer num, List<SchemaConfig> list, List<String> list2, Integer num2, Integer num3, String str) {
        return new ResourceConfig(num, list, list2, num2, num3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceConfig)) {
            return false;
        }
        ResourceConfig resourceConfig = (ResourceConfig) obj;
        return Intrinsics.areEqual(this.enable, resourceConfig.enable) && Intrinsics.areEqual(this.schemaConfigs, resourceConfig.schemaConfigs) && Intrinsics.areEqual(this.btmCodes, resourceConfig.btmCodes) && Intrinsics.areEqual(this.preloadMode, resourceConfig.preloadMode) && Intrinsics.areEqual(this.urlParseMode, resourceConfig.urlParseMode) && Intrinsics.areEqual(this.lynxBgImageOptConfig, resourceConfig.lynxBgImageOptConfig);
    }

    public int hashCode() {
        Integer num = this.enable;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<SchemaConfig> list = this.schemaConfigs;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.btmCodes;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.preloadMode;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.urlParseMode;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.lynxBgImageOptConfig;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceConfig(enable=");
        sb.append(this.enable);
        sb.append(", schemaConfigs=");
        sb.append(this.schemaConfigs);
        sb.append(", btmCodes=");
        sb.append(this.btmCodes);
        sb.append(", preloadMode=");
        sb.append(this.preloadMode);
        sb.append(", urlParseMode=");
        sb.append(this.urlParseMode);
        sb.append(", lynxBgImageOptConfig=");
        sb.append(this.lynxBgImageOptConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBtmCodes() {
        return this.btmCodes;
    }

    public final Integer getEnable() {
        return this.enable;
    }

    public final String getLynxBgImageOptConfig() {
        return this.lynxBgImageOptConfig;
    }

    public final Integer getPreloadMode() {
        return this.preloadMode;
    }

    public final List<SchemaConfig> getSchemaConfigs() {
        return this.schemaConfigs;
    }

    public final Integer getUrlParseMode() {
        return this.urlParseMode;
    }

    public ResourceConfig() {
        this(0, null, null, null, null, null);
    }

    public ResourceConfig(Integer num, List<SchemaConfig> list, List<String> list2, Integer num2, Integer num3, String str) {
        this.enable = num;
        this.schemaConfigs = list;
        this.btmCodes = list2;
        this.preloadMode = num2;
        this.urlParseMode = num3;
        this.lynxBgImageOptConfig = str;
    }
}
