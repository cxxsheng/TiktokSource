package com.ss.android.ugc.aweme.images;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImagePublishInfo implements Serializable {

    @SerializedName("encode_api")
    public String encodeApi;

    @SerializedName("encode_color_format")
    public String encodeColorFormat;

    @SerializedName("encode_color_space")
    public String encodeColorSpace;

    @SerializedName("encode_depth")
    public String encodeDepth;

    @SerializedName("encode_quality")
    public int encodeQuality;

    @SerializedName("encode_quality_ori")
    public int encodeQualityOri;

    @SerializedName("encode_type")
    public String encodeType;

    @SerializedName("file_size")
    public long fileSize;

    @SerializedName("height")
    public int height;

    @SerializedName("isreencode")
    public int isreencode;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("width")
    public int width;

    public final ImagePublishInfo copy(String str, int i, int i2, long j, String str2, String str3, String str4, String str5, String str6, int i3, int i4, int i5) {
        return new ImagePublishInfo(str, i, i2, j, str2, str3, str4, str5, str6, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImagePublishInfo)) {
            return false;
        }
        ImagePublishInfo imagePublishInfo = (ImagePublishInfo) obj;
        return Intrinsics.areEqual(this.path, imagePublishInfo.path) && this.width == imagePublishInfo.width && this.height == imagePublishInfo.height && this.fileSize == imagePublishInfo.fileSize && Intrinsics.areEqual(this.encodeType, imagePublishInfo.encodeType) && Intrinsics.areEqual(this.encodeDepth, imagePublishInfo.encodeDepth) && Intrinsics.areEqual(this.encodeColorFormat, imagePublishInfo.encodeColorFormat) && Intrinsics.areEqual(this.encodeColorSpace, imagePublishInfo.encodeColorSpace) && Intrinsics.areEqual(this.encodeApi, imagePublishInfo.encodeApi) && this.isreencode == imagePublishInfo.isreencode && this.encodeQuality == imagePublishInfo.encodeQuality && this.encodeQualityOri == imagePublishInfo.encodeQualityOri;
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height) * 31;
        long j = this.fileSize;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.encodeType;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.encodeDepth;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.encodeColorFormat;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.encodeColorSpace;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.encodeApi;
        return ((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.isreencode) * 31) + this.encodeQuality) * 31) + this.encodeQualityOri;
    }

    public String toString() {
        return O.C("ImagePublishInfo(path=", this.path, ", width=", Integer.valueOf(this.width), ", height=", Integer.valueOf(this.height), ", fileSize=", Long.valueOf(this.fileSize), ", encodeType=", this.encodeType, ", encodeDepth=", this.encodeDepth, ", encodeColorFormat=", this.encodeColorFormat, ", encodeColorSpace=", this.encodeColorSpace, ", encodeApi=", this.encodeApi, ", isreencode=", Integer.valueOf(this.isreencode), ", encodeQuality=", Integer.valueOf(this.encodeQuality), ", encodeQualityOri=", Integer.valueOf(this.encodeQualityOri), ')');
    }

    public final String getEncodeApi() {
        return this.encodeApi;
    }

    public final String getEncodeColorFormat() {
        return this.encodeColorFormat;
    }

    public final String getEncodeColorSpace() {
        return this.encodeColorSpace;
    }

    public final String getEncodeDepth() {
        return this.encodeDepth;
    }

    public final int getEncodeQuality() {
        return this.encodeQuality;
    }

    public final int getEncodeQualityOri() {
        return this.encodeQualityOri;
    }

    public final String getEncodeType() {
        return this.encodeType;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getIsreencode() {
        return this.isreencode;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getWidth() {
        return this.width;
    }

    public ImagePublishInfo() {
        this(null, 0, 0, 0L, null, null, null, null, null, 1, 0, 0);
    }

    public final void setEncodeApi(String str) {
        this.encodeApi = str;
    }

    public final void setEncodeColorFormat(String str) {
        this.encodeColorFormat = str;
    }

    public final void setEncodeColorSpace(String str) {
        this.encodeColorSpace = str;
    }

    public final void setEncodeDepth(String str) {
        this.encodeDepth = str;
    }

    public final void setEncodeQuality(int i) {
        this.encodeQuality = i;
    }

    public final void setEncodeQualityOri(int i) {
        this.encodeQualityOri = i;
    }

    public final void setEncodeType(String str) {
        this.encodeType = str;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setIsreencode(int i) {
        this.isreencode = i;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public ImagePublishInfo(String str, int i, int i2, long j, String str2, String str3, String str4, String str5, String str6, int i3, int i4, int i5) {
        this.path = str;
        this.width = i;
        this.height = i2;
        this.fileSize = j;
        this.encodeType = str2;
        this.encodeDepth = str3;
        this.encodeColorFormat = str4;
        this.encodeColorSpace = str5;
        this.encodeApi = str6;
        this.isreencode = i3;
        this.encodeQuality = i4;
        this.encodeQualityOri = i5;
    }
}
