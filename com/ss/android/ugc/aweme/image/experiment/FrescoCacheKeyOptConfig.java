package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes32.dex */
public final class FrescoCacheKeyOptConfig {

    @SerializedName("cache_key_only_path")
    public Boolean cacheKeyOnlyPath;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("ignore_caller_context")
    public Boolean ignoreCallerContext;

    @SerializedName("ignore_http_scheme")
    public Boolean ignoreHttpScheme;

    @SerializedName("ignore_resize_option")
    public Boolean ignoreResizeOption;

    @SerializedName("ignore_rotation_option")
    public Boolean ignoreRotationOptions;

    @SerializedName("ignore_suffix")
    public Boolean ignoreSuffix;

    @SerializedName("opt_bitmap_cache_key")
    public Boolean optBitmapCacheKey;

    @SerializedName("use_uri_without_host")
    public List<String> useUriWithoutHost;

    public final Boolean getCacheKeyOnlyPath() {
        return this.cacheKeyOnlyPath;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getIgnoreCallerContext() {
        return this.ignoreCallerContext;
    }

    public final Boolean getIgnoreHttpScheme() {
        return this.ignoreHttpScheme;
    }

    public final Boolean getIgnoreResizeOption() {
        return this.ignoreResizeOption;
    }

    public final Boolean getIgnoreRotationOptions() {
        return this.ignoreRotationOptions;
    }

    public final Boolean getIgnoreSuffix() {
        return this.ignoreSuffix;
    }

    public final Boolean getOptBitmapCacheKey() {
        return this.optBitmapCacheKey;
    }

    public final List<String> getUseUriWithoutHost() {
        return this.useUriWithoutHost;
    }

    public FrescoCacheKeyOptConfig() {
        Boolean bool = Boolean.FALSE;
        this.enable = bool;
        this.ignoreResizeOption = bool;
        this.ignoreRotationOptions = bool;
        this.ignoreCallerContext = bool;
        this.ignoreHttpScheme = bool;
        this.ignoreSuffix = bool;
        this.cacheKeyOnlyPath = bool;
        this.optBitmapCacheKey = bool;
        this.useUriWithoutHost = new ArrayList();
    }

    public final void setCacheKeyOnlyPath(Boolean bool) {
        this.cacheKeyOnlyPath = bool;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setIgnoreCallerContext(Boolean bool) {
        this.ignoreCallerContext = bool;
    }

    public final void setIgnoreHttpScheme(Boolean bool) {
        this.ignoreHttpScheme = bool;
    }

    public final void setIgnoreResizeOption(Boolean bool) {
        this.ignoreResizeOption = bool;
    }

    public final void setIgnoreRotationOptions(Boolean bool) {
        this.ignoreRotationOptions = bool;
    }

    public final void setIgnoreSuffix(Boolean bool) {
        this.ignoreSuffix = bool;
    }

    public final void setOptBitmapCacheKey(Boolean bool) {
        this.optBitmapCacheKey = bool;
    }

    public final void setUseUriWithoutHost(List<String> list) {
        this.useUriWithoutHost = list;
    }
}
