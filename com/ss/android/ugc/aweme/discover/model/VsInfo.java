package com.ss.android.ugc.aweme.discover.model;

import android.graphics.Bitmap;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class VsInfo implements Serializable {
    public transient Bitmap a;

    @SerializedName("video_info")
    public Aweme aweme;
    public transient Bitmap b;

    @SerializedName("vs_data")
    public VsData vsData;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Bitmap getCoverBitmap() {
        return this.a;
    }

    public final Bitmap getCoverBlurredBitmap() {
        return this.b;
    }

    public final VsData getVsData() {
        return this.vsData;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setCoverBitmap(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final void setCoverBlurredBitmap(Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setVsData(VsData vsData) {
        this.vsData = vsData;
    }
}
