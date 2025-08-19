package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraFlash implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraFlash> CREATOR = new Creator();

    @SerializedName("torch_mode")
    public Boolean torchMode;

    public static final class Creator implements Parcelable.Creator<FeatureCameraFlash> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraFlash createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCameraFlash(boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraFlash[] newArray(int i) {
            return new FeatureCameraFlash[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.torchMode;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getTorchMode() {
        return this.torchMode;
    }

    public FeatureCameraFlash() {
        this(null);
    }

    public final void setTorchMode(Boolean bool) {
        this.torchMode = bool;
    }

    public FeatureCameraFlash(Boolean bool) {
        this.torchMode = bool;
    }
}
