package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityImportABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityImportABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityImportABTestParams> CREATOR = new Parcelable.Creator<VideoQualityImportABTestParams>() { // from class: X.0zy6
        @Override // android.os.Parcelable.Creator
        public final VideoQualityImportABTestParams[] newArray(int i) {
            return new VideoQualityImportABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityImportABTestParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoQualityImportABTestParams(parcel.readString());
        }
    };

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
    }

    public final String getAbtestVideoResolution() {
        return this.abtestVideoResolution;
    }

    public VideoQualityImportABTestParams() {
        this(null);
    }

    public final void setAbtestVideoResolution(String str) {
        this.abtestVideoResolution = str;
    }

    public VideoQualityImportABTestParams(String str) {
        this.abtestVideoResolution = str;
    }
}
