package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class SmartScenePerformanceConfig implements Parcelable {
    public static final Parcelable.Creator<SmartScenePerformanceConfig> CREATOR = new C445510HSg(SmartScenePerformanceConfig.class);

    @SerializedName("enable_performance")
    public boolean enablePerformance;

    @SerializedName("min_precision")
    public float minPrecision;

    @SerializedName("min_recall")
    public float minRecall;

    @SerializedName("min_samples")
    public float minSamples;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enablePerformance ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.minPrecision);
        parcel.writeFloat(this.minRecall);
        parcel.writeFloat(this.minSamples);
    }

    public final boolean getEnablePerformance() {
        return this.enablePerformance;
    }

    public final float getMinPrecision() {
        return this.minPrecision;
    }

    public final float getMinRecall() {
        return this.minRecall;
    }

    public final float getMinSamples() {
        return this.minSamples;
    }

    public SmartScenePerformanceConfig() {
        this.minSamples = 30.0f;
    }

    public String toString() {
        return super.toString();
    }

    public final void setEnablePerformance(boolean z) {
        this.enablePerformance = z;
    }

    public final void setMinPrecision(float f) {
        this.minPrecision = f;
    }

    public final void setMinRecall(float f) {
        this.minRecall = f;
    }

    public final void setMinSamples(float f) {
        this.minSamples = f;
    }

    public SmartScenePerformanceConfig(Parcel parcel) {
        boolean z;
        this.minSamples = 30.0f;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enablePerformance = z;
        this.minPrecision = parcel.readFloat();
        this.minRecall = parcel.readFloat();
        this.minSamples = parcel.readFloat();
    }
}
