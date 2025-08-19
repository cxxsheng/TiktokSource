package com.ss.android.ugc.aweme.images;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageSyntheticData implements Serializable {

    @SerializedName("imageHeight")
    public final float imageHeight;

    @SerializedName("imageWidth")
    public final float imageWidth;

    @SerializedName("syntheticPath")
    public final String syntheticPath;

    @SerializedName("synthetic_scene")
    public int syntheticScene;

    @SerializedName("uiHeight")
    public final float uiHeight;

    @SerializedName("uiWidth")
    public final float uiWidth;

    public final ImageSyntheticData copy(String str, float f, float f2, float f3, float f4, int i) {
        return new ImageSyntheticData(str, f, f2, f3, f4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageSyntheticData)) {
            return false;
        }
        ImageSyntheticData imageSyntheticData = (ImageSyntheticData) obj;
        return Intrinsics.areEqual(this.syntheticPath, imageSyntheticData.syntheticPath) && Float.compare(this.uiWidth, imageSyntheticData.uiWidth) == 0 && Float.compare(this.uiHeight, imageSyntheticData.uiHeight) == 0 && Float.compare(this.imageWidth, imageSyntheticData.imageWidth) == 0 && Float.compare(this.imageHeight, imageSyntheticData.imageHeight) == 0 && this.syntheticScene == imageSyntheticData.syntheticScene;
    }

    public int hashCode() {
        String str = this.syntheticPath;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.uiWidth)) * 31) + Float.floatToIntBits(this.uiHeight)) * 31) + Float.floatToIntBits(this.imageWidth)) * 31) + Float.floatToIntBits(this.imageHeight)) * 31) + this.syntheticScene;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageSyntheticData(syntheticPath=");
        sb.append(this.syntheticPath);
        sb.append(", uiWidth=");
        sb.append(this.uiWidth);
        sb.append(", uiHeight=");
        sb.append(this.uiHeight);
        sb.append(", imageWidth=");
        sb.append(this.imageWidth);
        sb.append(", imageHeight=");
        sb.append(this.imageHeight);
        sb.append(", syntheticScene=");
        sb.append(this.syntheticScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getImageHeight() {
        return this.imageHeight;
    }

    public final float getImageWidth() {
        return this.imageWidth;
    }

    public final String getSyntheticPath() {
        return this.syntheticPath;
    }

    public final int getSyntheticScene() {
        return this.syntheticScene;
    }

    public final float getUiHeight() {
        return this.uiHeight;
    }

    public final float getUiWidth() {
        return this.uiWidth;
    }

    public ImageSyntheticData() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, -1);
    }

    public final void setSyntheticScene(int i) {
        this.syntheticScene = i;
    }

    public ImageSyntheticData(String str, float f, float f2, float f3, float f4, int i) {
        this.syntheticPath = str;
        this.uiWidth = f;
        this.uiHeight = f2;
        this.imageWidth = f3;
        this.imageHeight = f4;
        this.syntheticScene = i;
    }
}
