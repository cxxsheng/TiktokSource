package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ugc.aweme.creative.AspectRatioData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AspectRatioData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AspectRatioData> CREATOR = new Parcelable.Creator<AspectRatioData>() { // from class: X.0RCp
        @Override // android.os.Parcelable.Creator
        public final AspectRatioData[] newArray(int i) {
            return new AspectRatioData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AspectRatioData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AspectRatioData(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("aspect_ratio_first_segment_ratio_tag")
    public int aspectRatioFirstSegmentRatioTag;

    @SerializedName("aspect_ratio_preview_height")
    public int aspectRatioPreviewHeight;

    @SerializedName("aspect_ratio_preview_width")
    public int aspectRatioPreviewWidth;

    @SerializedName("aspect_ratio_ratio_tag")
    public int aspectRatioRatioTag;

    @SerializedName("aspect_ratio_render_height")
    public int aspectRatioRenderHeight;

    @SerializedName("aspect_ratio_render_width")
    public int aspectRatioRenderWidth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.aspectRatioRatioTag);
        dest.writeInt(this.aspectRatioPreviewWidth);
        dest.writeInt(this.aspectRatioPreviewHeight);
        dest.writeInt(this.aspectRatioRenderWidth);
        dest.writeInt(this.aspectRatioRenderHeight);
        dest.writeInt(this.aspectRatioFirstSegmentRatioTag);
    }

    public final int getAspectRatioFirstSegmentRatioTag() {
        return this.aspectRatioFirstSegmentRatioTag;
    }

    public final int getAspectRatioPreviewHeight() {
        return this.aspectRatioPreviewHeight;
    }

    public final int getAspectRatioPreviewWidth() {
        return this.aspectRatioPreviewWidth;
    }

    public final int getAspectRatioRatioTag() {
        return this.aspectRatioRatioTag;
    }

    public final int getAspectRatioRenderHeight() {
        return this.aspectRatioRenderHeight;
    }

    public final int getAspectRatioRenderWidth() {
        return this.aspectRatioRenderWidth;
    }

    public AspectRatioData() {
        this(0, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, -1);
    }

    public final void setAspectRatioFirstSegmentRatioTag(int i) {
        this.aspectRatioFirstSegmentRatioTag = i;
    }

    public final void setAspectRatioPreviewHeight(int i) {
        this.aspectRatioPreviewHeight = i;
    }

    public final void setAspectRatioPreviewWidth(int i) {
        this.aspectRatioPreviewWidth = i;
    }

    public final void setAspectRatioRatioTag(int i) {
        this.aspectRatioRatioTag = i;
    }

    public final void setAspectRatioRenderHeight(int i) {
        this.aspectRatioRenderHeight = i;
    }

    public final void setAspectRatioRenderWidth(int i) {
        this.aspectRatioRenderWidth = i;
    }

    public AspectRatioData(int i, int i2, int i3, int i4, int i5, int i6) {
        this.aspectRatioRatioTag = i;
        this.aspectRatioPreviewWidth = i2;
        this.aspectRatioPreviewHeight = i3;
        this.aspectRatioRenderWidth = i4;
        this.aspectRatioRenderHeight = i5;
        this.aspectRatioFirstSegmentRatioTag = i6;
    }
}
