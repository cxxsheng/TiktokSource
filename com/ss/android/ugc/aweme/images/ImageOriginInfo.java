package com.ss.android.ugc.aweme.images;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageOriginInfo implements Serializable {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("source_bit_depth")
    public final String sourceBitDepth;

    @SerializedName("source_color_format")
    public final String sourceColorFormat;

    @SerializedName("source_color_space")
    public final String sourceColorSpace;

    @SerializedName("source_degree")
    public final int sourceDegree;

    @SerializedName("source_encode_type")
    public final String sourceEncodeType;

    @SerializedName("source_file_size")
    public final long sourceFileSize;

    @SerializedName("source_height")
    public final int sourceHeight;

    @SerializedName("source_width")
    public final int sourceWidth;

    public final ImageOriginInfo copy(String str, String str2, int i, int i2, String str3, long j, String str4, String str5, int i3) {
        return new ImageOriginInfo(str, str2, i, i2, str3, j, str4, str5, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageOriginInfo)) {
            return false;
        }
        ImageOriginInfo imageOriginInfo = (ImageOriginInfo) obj;
        return Intrinsics.areEqual(this.path, imageOriginInfo.path) && Intrinsics.areEqual(this.sourceBitDepth, imageOriginInfo.sourceBitDepth) && this.sourceWidth == imageOriginInfo.sourceWidth && this.sourceHeight == imageOriginInfo.sourceHeight && Intrinsics.areEqual(this.sourceEncodeType, imageOriginInfo.sourceEncodeType) && this.sourceFileSize == imageOriginInfo.sourceFileSize && Intrinsics.areEqual(this.sourceColorFormat, imageOriginInfo.sourceColorFormat) && Intrinsics.areEqual(this.sourceColorSpace, imageOriginInfo.sourceColorSpace) && this.sourceDegree == imageOriginInfo.sourceDegree;
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sourceBitDepth;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sourceWidth) * 31) + this.sourceHeight) * 31;
        String str3 = this.sourceEncodeType;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.sourceFileSize;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.sourceColorFormat;
        int iHashCode4 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourceColorSpace;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.sourceDegree;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageOriginInfo(path=");
        sb.append(this.path);
        sb.append(", sourceBitDepth=");
        sb.append(this.sourceBitDepth);
        sb.append(", sourceWidth=");
        sb.append(this.sourceWidth);
        sb.append(", sourceHeight=");
        sb.append(this.sourceHeight);
        sb.append(", sourceEncodeType=");
        sb.append(this.sourceEncodeType);
        sb.append(", sourceFileSize=");
        sb.append(this.sourceFileSize);
        sb.append(", sourceColorFormat=");
        sb.append(this.sourceColorFormat);
        sb.append(", sourceColorSpace=");
        sb.append(this.sourceColorSpace);
        sb.append(", sourceDegree=");
        sb.append(this.sourceDegree);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSourceBitDepth() {
        return this.sourceBitDepth;
    }

    public final String getSourceColorFormat() {
        return this.sourceColorFormat;
    }

    public final String getSourceColorSpace() {
        return this.sourceColorSpace;
    }

    public final int getSourceDegree() {
        return this.sourceDegree;
    }

    public final String getSourceEncodeType() {
        return this.sourceEncodeType;
    }

    public final long getSourceFileSize() {
        return this.sourceFileSize;
    }

    public final int getSourceHeight() {
        return this.sourceHeight;
    }

    public final int getSourceWidth() {
        return this.sourceWidth;
    }

    public ImageOriginInfo() {
        this(null, null, 0, 0, null, 0L, null, null, 0);
    }

    public ImageOriginInfo(String str, String str2, int i, int i2, String str3, long j, String str4, String str5, int i3) {
        this.path = str;
        this.sourceBitDepth = str2;
        this.sourceWidth = i;
        this.sourceHeight = i2;
        this.sourceEncodeType = str3;
        this.sourceFileSize = j;
        this.sourceColorFormat = str4;
        this.sourceColorSpace = str5;
        this.sourceDegree = i3;
    }
}
