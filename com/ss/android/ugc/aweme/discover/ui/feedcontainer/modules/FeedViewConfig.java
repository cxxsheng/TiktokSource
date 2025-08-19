package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class FeedViewConfig implements Serializable {

    @SerializedName("container_background_color")
    public ContainerBackgroundColor containerBackgroundColor;

    @SerializedName("disable_footer")
    public Boolean disableFooter;

    @SerializedName("need_load_more_check")
    public final boolean needLoadMoreCheck;

    @SerializedName("set_clip_to_padding")
    public boolean setClipToPadding;

    @SerializedName("update_padding_when_layout_info_empty")
    public boolean updatePaddingWhenLayoutInfoEmpty;

    @SerializedName("use_external_netowrk")
    public Boolean useExternalNetwork;

    @SerializedName("use_native_load_more_empty")
    public final boolean useNativeLoadMoreEmpty;

    public final ContainerBackgroundColor getContainerBackgroundColor() {
        return this.containerBackgroundColor;
    }

    public final Boolean getDisableFooter() {
        return this.disableFooter;
    }

    public final boolean getNeedLoadMoreCheck() {
        return this.needLoadMoreCheck;
    }

    public final boolean getSetClipToPadding() {
        return this.setClipToPadding;
    }

    public final boolean getUpdatePaddingWhenLayoutInfoEmpty() {
        return this.updatePaddingWhenLayoutInfoEmpty;
    }

    public final Boolean getUseExternalNetwork() {
        return this.useExternalNetwork;
    }

    public final boolean getUseNativeLoadMoreEmpty() {
        return this.useNativeLoadMoreEmpty;
    }

    public FeedViewConfig() {
        Boolean bool = Boolean.FALSE;
        this.disableFooter = bool;
        this.useExternalNetwork = bool;
        this.useNativeLoadMoreEmpty = true;
    }

    public final void setContainerBackgroundColor(ContainerBackgroundColor containerBackgroundColor) {
        this.containerBackgroundColor = containerBackgroundColor;
    }

    public final void setDisableFooter(Boolean bool) {
        this.disableFooter = bool;
    }

    public final void setSetClipToPadding(boolean z) {
        this.setClipToPadding = z;
    }

    public final void setUpdatePaddingWhenLayoutInfoEmpty(boolean z) {
        this.updatePaddingWhenLayoutInfoEmpty = z;
    }

    public final void setUseExternalNetwork(Boolean bool) {
        this.useExternalNetwork = bool;
    }
}
