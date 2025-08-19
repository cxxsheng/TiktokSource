package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityEditABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityEditABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityEditABTestParams> CREATOR = new Parcelable.Creator<VideoQualityEditABTestParams>() { // from class: X.0zy5
        @Override // android.os.Parcelable.Creator
        public final VideoQualityEditABTestParams[] newArray(int i) {
            return new VideoQualityEditABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityEditABTestParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoQualityEditABTestParams(parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("abtest_benchmark_resolution")
    public String abtestBenchmarkResolution;

    @SerializedName("abtest_fps")
    public int abtestFps;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.abtestBenchmarkResolution);
        dest.writeInt(this.abtestFps);
    }

    public final String getAbtestBenchmarkResolution() {
        return this.abtestBenchmarkResolution;
    }

    public final int getAbtestFps() {
        return this.abtestFps;
    }

    public VideoQualityEditABTestParams() {
        this(null, -1);
    }

    public final void setAbtestBenchmarkResolution(String str) {
        this.abtestBenchmarkResolution = str;
    }

    public final void setAbtestFps(int i) {
        this.abtestFps = i;
    }

    public VideoQualityEditABTestParams(String str, int i) {
        this.abtestBenchmarkResolution = str;
        this.abtestFps = i;
    }
}
