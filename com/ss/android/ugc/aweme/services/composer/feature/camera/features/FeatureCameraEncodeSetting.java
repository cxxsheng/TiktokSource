package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraEncodeSetting implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraEncodeSetting> CREATOR = new Creator();

    @SerializedName("config_record_bitrate")
    public Float configRecordBitrate;

    @SerializedName("config_resolution")
    public OutputResolution configResolution;

    public static final class Creator implements Parcelable.Creator<FeatureCameraEncodeSetting> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEncodeSetting createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureCameraEncodeSetting(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? OutputResolution.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEncodeSetting[] newArray(int i) {
            return new FeatureCameraEncodeSetting[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Float f = this.configRecordBitrate;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        OutputResolution outputResolution = this.configResolution;
        if (outputResolution == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(outputResolution.name());
        }
    }

    public final Float getConfigRecordBitrate() {
        return this.configRecordBitrate;
    }

    public final OutputResolution getConfigResolution() {
        return this.configResolution;
    }

    public FeatureCameraEncodeSetting() {
        this(null, null);
    }

    public final void setConfigRecordBitrate(Float f) {
        this.configRecordBitrate = f;
    }

    public final void setConfigResolution(OutputResolution outputResolution) {
        this.configResolution = outputResolution;
    }

    public FeatureCameraEncodeSetting(Float f, OutputResolution outputResolution) {
        this.configRecordBitrate = f;
        this.configResolution = outputResolution;
    }
}
