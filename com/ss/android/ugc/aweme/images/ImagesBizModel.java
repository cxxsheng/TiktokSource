package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class ImagesBizModel implements Serializable {

    @SerializedName("custom_layout")
    public String customLayout;

    @SerializedName("disable_add_images")
    public boolean disableAddImages;

    @SerializedName("dynamic_layout")
    public String dynamicLayout;

    @SerializedName("from_canvas_transfer")
    public boolean fromCanvasTransfer;

    @SerializedName("need_expand_video_size")
    public boolean needExpandVideoSize;

    public final String getCustomLayout() {
        return this.customLayout;
    }

    public final boolean getDisableAddImages() {
        return this.disableAddImages;
    }

    public final String getDynamicLayout() {
        return this.dynamicLayout;
    }

    public final boolean getFromCanvasTransfer() {
        return this.fromCanvasTransfer;
    }

    public final boolean getNeedExpandVideoSize() {
        return this.needExpandVideoSize;
    }

    public final void setCustomLayout(String str) {
        this.customLayout = str;
    }

    public final void setDisableAddImages(boolean z) {
        this.disableAddImages = z;
    }

    public final void setDynamicLayout(String str) {
        this.dynamicLayout = str;
    }

    public final void setFromCanvasTransfer(boolean z) {
        this.fromCanvasTransfer = z;
    }

    public final void setNeedExpandVideoSize(boolean z) {
        this.needExpandVideoSize = z;
    }
}
