package com.ss.android.ugc.aweme.images;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageQualityInfo implements Serializable {

    @SerializedName("imageEditInfo")
    public ImageEditInfo imageEditInfo;

    @SerializedName("imageOriginInfo")
    public ImageOriginInfo imageOriginInfo;

    @SerializedName("imagePublishInfo")
    public ImagePublishInfo imagePublishInfo;

    public final ImageQualityInfo copy(ImageOriginInfo imageOriginInfo, ImageEditInfo imageEditInfo, ImagePublishInfo imagePublishInfo) {
        return new ImageQualityInfo(imageOriginInfo, imageEditInfo, imagePublishInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageQualityInfo)) {
            return false;
        }
        ImageQualityInfo imageQualityInfo = (ImageQualityInfo) obj;
        return Intrinsics.areEqual(this.imageOriginInfo, imageQualityInfo.imageOriginInfo) && Intrinsics.areEqual(this.imageEditInfo, imageQualityInfo.imageEditInfo) && Intrinsics.areEqual(this.imagePublishInfo, imageQualityInfo.imagePublishInfo);
    }

    public int hashCode() {
        ImageOriginInfo imageOriginInfo = this.imageOriginInfo;
        int iHashCode = (imageOriginInfo == null ? 0 : imageOriginInfo.hashCode()) * 31;
        ImageEditInfo imageEditInfo = this.imageEditInfo;
        int iHashCode2 = (iHashCode + (imageEditInfo == null ? 0 : imageEditInfo.hashCode())) * 31;
        ImagePublishInfo imagePublishInfo = this.imagePublishInfo;
        return iHashCode2 + (imagePublishInfo != null ? imagePublishInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageQualityInfo(imageOriginInfo=");
        sb.append(this.imageOriginInfo);
        sb.append(", imageEditInfo=");
        sb.append(this.imageEditInfo);
        sb.append(", imagePublishInfo=");
        sb.append(this.imagePublishInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageEditInfo getImageEditInfo() {
        return this.imageEditInfo;
    }

    public final ImageOriginInfo getImageOriginInfo() {
        return this.imageOriginInfo;
    }

    public final ImagePublishInfo getImagePublishInfo() {
        return this.imagePublishInfo;
    }

    public ImageQualityInfo() {
        this(null, null, null);
    }

    public final void setImageEditInfo(ImageEditInfo imageEditInfo) {
        this.imageEditInfo = imageEditInfo;
    }

    public final void setImageOriginInfo(ImageOriginInfo imageOriginInfo) {
        this.imageOriginInfo = imageOriginInfo;
    }

    public final void setImagePublishInfo(ImagePublishInfo imagePublishInfo) {
        this.imagePublishInfo = imagePublishInfo;
    }

    public ImageQualityInfo(ImageOriginInfo imageOriginInfo, ImageEditInfo imageEditInfo, ImagePublishInfo imagePublishInfo) {
        this.imageOriginInfo = imageOriginInfo;
        this.imageEditInfo = imageEditInfo;
        this.imagePublishInfo = imagePublishInfo;
    }
}
