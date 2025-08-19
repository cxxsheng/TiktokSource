package com.ss.android.ugc.aweme.images;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class OriginalImageInfo implements Serializable {

    @SerializedName("filePath")
    public String filePath;

    @SerializedName("height")
    public final int height;

    @SerializedName("originFilePath")
    public String originFilePath;

    @SerializedName("originPath")
    public String originPath;

    @SerializedName("scale")
    public final float scale;

    @SerializedName("width")
    public final int width;

    public final OriginalImageInfo copy(String filePath, int i, int i2, float f, String originPath, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        return new OriginalImageInfo(filePath, i, i2, f, originPath, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginalImageInfo)) {
            return false;
        }
        OriginalImageInfo originalImageInfo = (OriginalImageInfo) obj;
        return Intrinsics.areEqual(this.filePath, originalImageInfo.filePath) && this.width == originalImageInfo.width && this.height == originalImageInfo.height && Float.compare(this.scale, originalImageInfo.scale) == 0 && Intrinsics.areEqual(this.originPath, originalImageInfo.originPath) && Intrinsics.areEqual(this.originFilePath, originalImageInfo.originFilePath);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.filePath.hashCode() * 31) + this.width) * 31) + this.height) * 31) + Float.floatToIntBits(this.scale)) * 31) + this.originPath.hashCode()) * 31;
        String str = this.originFilePath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalImageInfo(filePath=");
        sb.append(this.filePath);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", originPath=");
        sb.append(this.originPath);
        sb.append(", originFilePath=");
        sb.append(this.originFilePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getOriginFilePath() {
        return this.originFilePath;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String getOriginFilePathBeforeCheck() {
        String str = this.originFilePath;
        if (str == null || str.length() == 0) {
            this.originFilePath = this.filePath;
        }
        String str2 = this.originFilePath;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final void setOriginFilePath(String str) {
        this.originFilePath = str;
    }

    public final void setFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filePath = str;
    }

    public final void setOriginPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originPath = str;
    }

    public OriginalImageInfo(String filePath, int i, int i2, float f, String originPath, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        this.filePath = filePath;
        this.width = i;
        this.height = i2;
        this.scale = f;
        this.originPath = originPath;
        this.originFilePath = str;
    }
}
