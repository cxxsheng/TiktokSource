package com.ss.android.ugc.aweme.images;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageEditInfo implements Serializable {

    @SerializedName("display_color_space")
    public final String displayColorSpace;

    @SerializedName("display_depth")
    public final String displayDepth;

    @SerializedName("display_format")
    public final String displayFormat;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("resize_decode_type")
    public final String resizeDecodeType;

    @SerializedName("resize_format")
    public final String resizeFormat;

    @SerializedName("resize_height")
    public final int resizeHeight;

    @SerializedName("resize_mode")
    public final String resizeMode;

    @SerializedName("resize_width")
    public final int resizeWidth;

    public final ImageEditInfo copy(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new ImageEditInfo(str, i, i2, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageEditInfo)) {
            return false;
        }
        ImageEditInfo imageEditInfo = (ImageEditInfo) obj;
        return Intrinsics.areEqual(this.path, imageEditInfo.path) && this.resizeWidth == imageEditInfo.resizeWidth && this.resizeHeight == imageEditInfo.resizeHeight && Intrinsics.areEqual(this.resizeFormat, imageEditInfo.resizeFormat) && Intrinsics.areEqual(this.resizeDecodeType, imageEditInfo.resizeDecodeType) && Intrinsics.areEqual(this.resizeMode, imageEditInfo.resizeMode) && Intrinsics.areEqual(this.displayColorSpace, imageEditInfo.displayColorSpace) && Intrinsics.areEqual(this.displayFormat, imageEditInfo.displayFormat) && Intrinsics.areEqual(this.displayDepth, imageEditInfo.displayDepth);
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.resizeWidth) * 31) + this.resizeHeight) * 31;
        String str2 = this.resizeFormat;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resizeDecodeType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resizeMode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.displayColorSpace;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayFormat;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.displayDepth;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageEditInfo(path=");
        sb.append(this.path);
        sb.append(", resizeWidth=");
        sb.append(this.resizeWidth);
        sb.append(", resizeHeight=");
        sb.append(this.resizeHeight);
        sb.append(", resizeFormat=");
        sb.append(this.resizeFormat);
        sb.append(", resizeDecodeType=");
        sb.append(this.resizeDecodeType);
        sb.append(", resizeMode=");
        sb.append(this.resizeMode);
        sb.append(", displayColorSpace=");
        sb.append(this.displayColorSpace);
        sb.append(", displayFormat=");
        sb.append(this.displayFormat);
        sb.append(", displayDepth=");
        sb.append(this.displayDepth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDisplayColorSpace() {
        return this.displayColorSpace;
    }

    public final String getDisplayDepth() {
        return this.displayDepth;
    }

    public final String getDisplayFormat() {
        return this.displayFormat;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getResizeDecodeType() {
        return this.resizeDecodeType;
    }

    public final String getResizeFormat() {
        return this.resizeFormat;
    }

    public final int getResizeHeight() {
        return this.resizeHeight;
    }

    public final String getResizeMode() {
        return this.resizeMode;
    }

    public final int getResizeWidth() {
        return this.resizeWidth;
    }

    public ImageEditInfo() {
        this(null, 0, 0, null, null, null, null, null, null);
    }

    public ImageEditInfo(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.path = str;
        this.resizeWidth = i;
        this.resizeHeight = i2;
        this.resizeFormat = str2;
        this.resizeDecodeType = str3;
        this.resizeMode = str4;
        this.displayColorSpace = str5;
        this.displayFormat = str6;
        this.displayDepth = str7;
    }
}
