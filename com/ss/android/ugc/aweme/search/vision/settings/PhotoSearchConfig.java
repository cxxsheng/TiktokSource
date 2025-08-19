package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public final class PhotoSearchConfig {

    @SerializedName("image_opt_forbid_entrance")
    public List<String> imageOptForbidEntrance;

    @SerializedName("image_remake_config")
    public PhotoSearchImageRemakeConfig imageRemakeConfig;

    @SerializedName("show_toast_config_list")
    public List<PhotoSearchShowToastConfig> showToastConfigList;

    @SerializedName("v2700_opt_ab_channel_list_config")
    public V2700FullConfig v2700UiOptConfig = new V2700FullConfig();

    @SerializedName("enable_back_to_top")
    public int enableBackToTop = 1;

    @SerializedName("opt_parse_client_extra")
    public int optClientExtraParser = 1;

    public final int getEnableBackToTop() {
        return this.enableBackToTop;
    }

    public final List<String> getImageOptForbidEntrance() {
        return this.imageOptForbidEntrance;
    }

    public final PhotoSearchImageRemakeConfig getImageRemakeConfig() {
        return this.imageRemakeConfig;
    }

    public final int getOptClientExtraParser() {
        return this.optClientExtraParser;
    }

    public final List<PhotoSearchShowToastConfig> getShowToastConfigList() {
        return this.showToastConfigList;
    }

    public final V2700FullConfig getV2700UiOptConfig() {
        return this.v2700UiOptConfig;
    }

    public final void setEnableBackToTop(int i) {
        this.enableBackToTop = i;
    }

    public final void setImageOptForbidEntrance(List<String> list) {
        this.imageOptForbidEntrance = list;
    }

    public final void setImageRemakeConfig(PhotoSearchImageRemakeConfig photoSearchImageRemakeConfig) {
        this.imageRemakeConfig = photoSearchImageRemakeConfig;
    }

    public final void setOptClientExtraParser(int i) {
        this.optClientExtraParser = i;
    }

    public final void setShowToastConfigList(List<PhotoSearchShowToastConfig> list) {
        this.showToastConfigList = list;
    }

    public final void setV2700UiOptConfig(V2700FullConfig v2700FullConfig) {
        this.v2700UiOptConfig = v2700FullConfig;
    }
}
