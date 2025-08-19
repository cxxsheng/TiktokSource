package com.ss.android.ugc.aweme.services.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ModelThresholdConfig implements Parcelable {
    public static final Parcelable.Creator<ModelThresholdConfig> CREATOR = new Creator();

    @SerializedName("failure_threshold_for_image_clarity")
    public final float failureThresholdForImageClarity;

    @SerializedName("ideal_threshold_for_image_clarity")
    public final float idealThresholdForImageClarity;

    @SerializedName("threshold_for_recognition_as_flower")
    public final float thresholdForRecognitionAsFlower;

    public static final class Creator implements Parcelable.Creator<ModelThresholdConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelThresholdConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModelThresholdConfig(parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelThresholdConfig[] newArray(int i) {
            return new ModelThresholdConfig[i];
        }
    }

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.failureThresholdForImageClarity), Float.valueOf(this.idealThresholdForImageClarity), Float.valueOf(this.thresholdForRecognitionAsFlower)};
    }

    public final ModelThresholdConfig copy(float f, float f2, float f3) {
        return new ModelThresholdConfig(f, f2, f3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ModelThresholdConfig) {
            return CheckNpe.checkEqual(((ModelThresholdConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ModelThresholdConfig:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.failureThresholdForImageClarity);
        dest.writeFloat(this.idealThresholdForImageClarity);
        dest.writeFloat(this.thresholdForRecognitionAsFlower);
    }

    public final float getFailureThresholdForImageClarity() {
        return this.failureThresholdForImageClarity;
    }

    public final float getIdealThresholdForImageClarity() {
        return this.idealThresholdForImageClarity;
    }

    public final float getThresholdForRecognitionAsFlower() {
        return this.thresholdForRecognitionAsFlower;
    }

    public ModelThresholdConfig() {
        this(0.15f, 0.75f, 0.4f);
    }

    public ModelThresholdConfig(float f, float f2, float f3) {
        this.failureThresholdForImageClarity = f;
        this.idealThresholdForImageClarity = f2;
        this.thresholdForRecognitionAsFlower = f3;
    }
}
