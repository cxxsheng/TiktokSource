package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class BrandCooperationConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<BrandCooperationConfig> CREATOR = new C445510HSg(BrandCooperationConfig.class);

    @SerializedName("brand_video_play_seconds")
    public Integer brandVideoPlaySeconds;

    @SerializedName("video_frozen_seconds")
    public Integer videoFrozenSeconds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.brandVideoPlaySeconds == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.brandVideoPlaySeconds.intValue());
        }
        if (this.videoFrozenSeconds == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.videoFrozenSeconds.intValue());
        }
    }

    public BrandCooperationConfig() {
    }

    public final Integer getBrandVideoPlaySeconds() {
        Integer num = this.brandVideoPlaySeconds;
        if (num == null) {
            return 0;
        }
        return num;
    }

    public final Integer getVideoFrozenSeconds() {
        Integer num = this.videoFrozenSeconds;
        if (num == null) {
            return 0;
        }
        return num;
    }

    public final void setBrandVideoPlaySeconds(Integer num) {
        this.brandVideoPlaySeconds = num;
    }

    public final void setVideoFrozenSeconds(Integer num) {
        this.videoFrozenSeconds = num;
    }

    public BrandCooperationConfig(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.brandVideoPlaySeconds = null;
        } else {
            this.brandVideoPlaySeconds = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.videoFrozenSeconds = null;
        } else {
            this.videoFrozenSeconds = Integer.valueOf(parcel.readInt());
        }
    }
}
