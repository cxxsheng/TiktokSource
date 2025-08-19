package com.ss.android.ugc.aweme.playable.ad3dvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AlphaVideoOrientationConfig implements Serializable {

    @SerializedName("h")
    public final int actualHeight;

    @SerializedName("w")
    public final int actualWidth;

    @SerializedName("align")
    public final int align;

    @SerializedName("aFrame")
    public final List<Integer> alphaFrame;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("rgbFrame")
    public final List<Integer> rgbFrame;

    @SerializedName("f")
    public final int totalFrame;

    @SerializedName("v")
    public final int version;

    @SerializedName("videoH")
    public final int videoHeight;

    @SerializedName("videoW")
    public final int videoWidth;

    public final AlphaVideoOrientationConfig copy(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<Integer> list, List<Integer> list2) {
        return new AlphaVideoOrientationConfig(str, i, i2, i3, i4, i5, i6, i7, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlphaVideoOrientationConfig)) {
            return false;
        }
        AlphaVideoOrientationConfig alphaVideoOrientationConfig = (AlphaVideoOrientationConfig) obj;
        return Intrinsics.areEqual(this.path, alphaVideoOrientationConfig.path) && this.align == alphaVideoOrientationConfig.align && this.version == alphaVideoOrientationConfig.version && this.totalFrame == alphaVideoOrientationConfig.totalFrame && this.actualWidth == alphaVideoOrientationConfig.actualWidth && this.actualHeight == alphaVideoOrientationConfig.actualHeight && this.videoWidth == alphaVideoOrientationConfig.videoWidth && this.videoHeight == alphaVideoOrientationConfig.videoHeight && Intrinsics.areEqual(this.alphaFrame, alphaVideoOrientationConfig.alphaFrame) && Intrinsics.areEqual(this.rgbFrame, alphaVideoOrientationConfig.rgbFrame);
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.align) * 31) + this.version) * 31) + this.totalFrame) * 31) + this.actualWidth) * 31) + this.actualHeight) * 31) + this.videoWidth) * 31) + this.videoHeight) * 31;
        List<Integer> list = this.alphaFrame;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.rgbFrame;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaVideoOrientationConfig(path=");
        sb.append(this.path);
        sb.append(", align=");
        sb.append(this.align);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", totalFrame=");
        sb.append(this.totalFrame);
        sb.append(", actualWidth=");
        sb.append(this.actualWidth);
        sb.append(", actualHeight=");
        sb.append(this.actualHeight);
        sb.append(", videoWidth=");
        sb.append(this.videoWidth);
        sb.append(", videoHeight=");
        sb.append(this.videoHeight);
        sb.append(", alphaFrame=");
        sb.append(this.alphaFrame);
        sb.append(", rgbFrame=");
        sb.append(this.rgbFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActualHeight() {
        return this.actualHeight;
    }

    public final int getActualWidth() {
        return this.actualWidth;
    }

    public final int getAlign() {
        return this.align;
    }

    public final List<Integer> getAlphaFrame() {
        return this.alphaFrame;
    }

    public final String getPath() {
        return this.path;
    }

    public final List<Integer> getRgbFrame() {
        return this.rgbFrame;
    }

    public final int getTotalFrame() {
        return this.totalFrame;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public AlphaVideoOrientationConfig() {
        this(null, 0, 0, 0, 0, 0, 0, 0, null, null);
    }

    public AlphaVideoOrientationConfig(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<Integer> list, List<Integer> list2) {
        this.path = str;
        this.align = i;
        this.version = i2;
        this.totalFrame = i3;
        this.actualWidth = i4;
        this.actualHeight = i5;
        this.videoWidth = i6;
        this.videoHeight = i7;
        this.alphaFrame = list;
        this.rgbFrame = list2;
    }
}
