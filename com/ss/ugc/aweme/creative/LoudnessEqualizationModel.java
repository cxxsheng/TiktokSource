package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.LoudnessEqualizationModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class LoudnessEqualizationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LoudnessEqualizationModel> CREATOR = new Parcelable.Creator<LoudnessEqualizationModel>() { // from class: X.0RWf
        @Override // android.os.Parcelable.Creator
        public final LoudnessEqualizationModel[] newArray(int i) {
            return new LoudnessEqualizationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LoudnessEqualizationModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LoudnessEqualizationModel(parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
        }
    };

    @SerializedName("source_lufs")
    public double sourceLufs;

    @SerializedName("source_peak")
    public double sourcePeak;

    @SerializedName("target_lufs")
    public double targetLufs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.sourceLufs);
        dest.writeDouble(this.sourcePeak);
        dest.writeDouble(this.targetLufs);
    }

    public final double getSourceLufs() {
        return this.sourceLufs;
    }

    public final double getSourcePeak() {
        return this.sourcePeak;
    }

    public final double getTargetLufs() {
        return this.targetLufs;
    }

    public LoudnessEqualizationModel() {
        this(0.0d, 0.0d, 0.0d);
    }

    public final void setSourceLufs(double d) {
        this.sourceLufs = d;
    }

    public final void setSourcePeak(double d) {
        this.sourcePeak = d;
    }

    public final void setTargetLufs(double d) {
        this.targetLufs = d;
    }

    public LoudnessEqualizationModel(double d, double d2, double d3) {
        this.sourceLufs = d;
        this.sourcePeak = d2;
        this.targetLufs = d3;
    }
}
