package com.bytedance.ies.ugc.aweme.cube.experiments;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes47.dex */
public final class CubeSetting {

    @SerializedName("codeCacheIDForCityFeed")
    public final String codeCacheIDForCityFeed;

    @SerializedName("cube_error_ignore_config_list")
    public final List<CubeErrorIgnoreConfig> cubeErrorIgnoreConfigList;

    @SerializedName("disable_cube_parse_schema_data")
    public final boolean disableCubeParseSchemaData;

    @SerializedName("disable_global_props_width_height")
    public final boolean disableGlobalPropsWidthHeight;

    @SerializedName("enable_multi_async_thread")
    public final boolean enableMultiAsyncThread;

    @SerializedName("custom_font_family")
    public final CubeFontFamily fontFamily;

    @SerializedName("tea_white_list")
    public final String[] teaWhiteList;

    @SerializedName("enableIpadAdapter")
    public final boolean enableIpadAdapter = true;

    @SerializedName("enableJsbReleaseOpt")
    public final boolean enableJsbReleaseOpt = true;

    @SerializedName("useNewBreakStrategy")
    public final boolean useNewBreakStrategy = true;

    @SerializedName("clear_useless_instance")
    public final boolean clearUselessInstance = true;

    @SerializedName("disable_poi_lynx_event_center")
    public final boolean disablePoiLynxEventCenter = true;

    @SerializedName("disable_parse_schema_data")
    public final boolean disableParseSchemaData = true;

    @SerializedName("cube_timing_version")
    public final String cubeTimingVersion = "V2";

    @SerializedName("cubeBid4Android")
    public final String cubeBid = "bid_poi";

    @SerializedName("new_lynx_check_file")
    public final boolean newLynxCheckFile = true;

    @SerializedName("async_lynx_check_file")
    public final boolean asyncLynxCheckFile = true;

    @SerializedName("disable_global_props_safe_area")
    public final boolean disableGlobalPropsSafeArea = true;

    @SerializedName("enableBizExpandNaComponent")
    public final boolean enableBizExpandNaComponent = true;

    public final boolean getAsyncLynxCheckFile() {
        return this.asyncLynxCheckFile;
    }

    public final boolean getClearUselessInstance() {
        return this.clearUselessInstance;
    }

    public final String getCodeCacheIDForCityFeed() {
        return this.codeCacheIDForCityFeed;
    }

    public final String getCubeBid() {
        return this.cubeBid;
    }

    public final List<CubeErrorIgnoreConfig> getCubeErrorIgnoreConfigList() {
        return this.cubeErrorIgnoreConfigList;
    }

    public final String getCubeTimingVersion() {
        return this.cubeTimingVersion;
    }

    public final boolean getDisableCubeParseSchemaData() {
        return this.disableCubeParseSchemaData;
    }

    public final boolean getDisableGlobalPropsSafeArea() {
        return this.disableGlobalPropsSafeArea;
    }

    public final boolean getDisableGlobalPropsWidthHeight() {
        return this.disableGlobalPropsWidthHeight;
    }

    public final boolean getDisableParseSchemaData() {
        return this.disableParseSchemaData;
    }

    public final boolean getDisablePoiLynxEventCenter() {
        return this.disablePoiLynxEventCenter;
    }

    public final boolean getEnableBizExpandNaComponent() {
        return this.enableBizExpandNaComponent;
    }

    public final boolean getEnableIpadAdapter() {
        return this.enableIpadAdapter;
    }

    public final boolean getEnableJsbReleaseOpt() {
        return this.enableJsbReleaseOpt;
    }

    public final boolean getEnableMultiAsyncThread() {
        return this.enableMultiAsyncThread;
    }

    public final CubeFontFamily getFontFamily() {
        return this.fontFamily;
    }

    public final boolean getNewLynxCheckFile() {
        return this.newLynxCheckFile;
    }

    public final String[] getTeaWhiteList() {
        return this.teaWhiteList;
    }

    public final boolean getUseNewBreakStrategy() {
        return this.useNewBreakStrategy;
    }
}
