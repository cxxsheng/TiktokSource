package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityRecordABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoQualityRecordABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityRecordABTestParams> CREATOR = new Parcelable.Creator<VideoQualityRecordABTestParams>() { // from class: X.0eXp
        @Override // android.os.Parcelable.Creator
        public final VideoQualityRecordABTestParams[] newArray(int i) {
            return new VideoQualityRecordABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityRecordABTestParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoQualityRecordABTestParams(parcel.readString(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("abtest_hw_bitrate")
    public float abtestHwBitrate;

    @SerializedName("abtest_hw_profile")
    public int abtestHwProfile;

    @SerializedName("abtest_sw_quality")
    public int abtestSwQuality;

    @SerializedName("abtest_video_resolution")
    public String abtestVideoResolution;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.abtestVideoResolution);
        dest.writeFloat(this.abtestHwBitrate);
        dest.writeInt(this.abtestHwProfile);
        dest.writeInt(this.abtestSwQuality);
    }

    public final float getAbtestHwBitrate() {
        return this.abtestHwBitrate;
    }

    public final int getAbtestHwProfile() {
        return this.abtestHwProfile;
    }

    public final int getAbtestSwQuality() {
        return this.abtestSwQuality;
    }

    public final String getAbtestVideoResolution() {
        return this.abtestVideoResolution;
    }

    public VideoQualityRecordABTestParams() {
        this(null, -1.0f, -1, -1);
    }

    public final void setAbtestHwBitrate(float f) {
        this.abtestHwBitrate = f;
    }

    public final void setAbtestHwProfile(int i) {
        this.abtestHwProfile = i;
    }

    public final void setAbtestSwQuality(int i) {
        this.abtestSwQuality = i;
    }

    public final void setAbtestVideoResolution(String str) {
        this.abtestVideoResolution = str;
    }

    public VideoQualityRecordABTestParams(String str, float f, int i, int i2) {
        this.abtestVideoResolution = str;
        this.abtestHwBitrate = f;
        this.abtestHwProfile = i;
        this.abtestSwQuality = i2;
    }
}
