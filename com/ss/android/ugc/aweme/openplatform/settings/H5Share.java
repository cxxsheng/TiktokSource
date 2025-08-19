package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class H5Share {

    @SerializedName("dialog_custom_back_text")
    public final String dialogCustomBackText;

    @SerializedName("h5_dialog_show")
    public final int h5DialogShow;

    @SerializedName("max_image_count")
    public final int maxImageCount;

    @SerializedName("max_image_file_size_m")
    public final int maxImageFileSizeM;

    @SerializedName("max_video_count")
    public final int maxVideoCount;

    @SerializedName("max_video_file_size_m")
    public final int maxVideoFileSizeM;

    @SerializedName("progress_loading_size")
    public final int progressLoadingSize;

    public final String getDialogCustomBackText() {
        return this.dialogCustomBackText;
    }

    public final int getH5DialogShow() {
        return this.h5DialogShow;
    }

    public final int getMaxImageCount() {
        return this.maxImageCount;
    }

    public final int getMaxImageFileSizeM() {
        return this.maxImageFileSizeM;
    }

    public final int getMaxVideoCount() {
        return this.maxVideoCount;
    }

    public final int getMaxVideoFileSizeM() {
        return this.maxVideoFileSizeM;
    }

    public final int getProgressLoadingSize() {
        return this.progressLoadingSize;
    }

    public H5Share() {
        this(10, 30, 1, 20, 300, 1, "返回活动页");
    }

    public H5Share(int i, int i2, int i3, int i4, int i5, int i6, String str) {
        this.progressLoadingSize = i;
        this.maxImageCount = i2;
        this.maxVideoCount = i3;
        this.maxImageFileSizeM = i4;
        this.maxVideoFileSizeM = i5;
        this.h5DialogShow = i6;
        this.dialogCustomBackText = str;
    }
}
