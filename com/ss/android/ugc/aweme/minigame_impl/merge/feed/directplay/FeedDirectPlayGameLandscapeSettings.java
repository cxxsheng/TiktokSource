package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class FeedDirectPlayGameLandscapeSettings {

    @SerializedName("larger_scale_ratio")
    public final boolean isLargerScaleRatio;

    @SerializedName("show_bg_color")
    public final boolean isShowBgColor;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isLargerScaleRatio), Boolean.valueOf(this.isShowBgColor)};
    }

    public final FeedDirectPlayGameLandscapeSettings copy(boolean z, boolean z2) {
        return new FeedDirectPlayGameLandscapeSettings(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedDirectPlayGameLandscapeSettings) {
            return CheckNpe.checkEqual(((FeedDirectPlayGameLandscapeSettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedDirectPlayGameLandscapeSettings:%s,%s", getObjects());
    }

    public final boolean isLargerScaleRatio() {
        return this.isLargerScaleRatio;
    }

    public final boolean isShowBgColor() {
        return this.isShowBgColor;
    }

    public FeedDirectPlayGameLandscapeSettings() {
        this(false, false);
    }

    public FeedDirectPlayGameLandscapeSettings(boolean z, boolean z2) {
        this.isLargerScaleRatio = z;
        this.isShowBgColor = z2;
    }
}
