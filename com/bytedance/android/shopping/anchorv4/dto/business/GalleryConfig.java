package com.bytedance.android.shopping.anchorv4.dto.business;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class GalleryConfig implements Serializable {

    @SerializedName("enable_screen_shot")
    public final boolean enableScreenShot;

    @SerializedName("screen_shot_hide_video")
    public final boolean screenShotHideVideo;

    @SerializedName("visibility")
    public final Map<String, GallerySliceVisibilityConfig> visibility;

    public final boolean getEnableScreenShot() {
        return this.enableScreenShot;
    }

    public final boolean getScreenShotHideVideo() {
        return this.screenShotHideVideo;
    }

    public final Map<String, GallerySliceVisibilityConfig> getVisibility() {
        return this.visibility;
    }

    public GalleryConfig() {
        this(null, false, false);
    }

    public GalleryConfig(Map<String, GallerySliceVisibilityConfig> map, boolean z, boolean z2) {
        this.visibility = map;
        this.enableScreenShot = z;
        this.screenShotHideVideo = z2;
    }
}
