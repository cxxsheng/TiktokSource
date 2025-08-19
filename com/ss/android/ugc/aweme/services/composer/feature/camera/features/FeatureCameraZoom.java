package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraZoom implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraZoom> CREATOR = new Creator();

    @SerializedName("default_zoom")
    public Float defaultZoom;

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeatureCameraZoom> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraZoom createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureCameraZoom(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraZoom[] newArray(int i) {
            return new FeatureCameraZoom[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Float f = this.defaultZoom;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final Float getDefaultZoom() {
        return this.defaultZoom;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public FeatureCameraZoom() {
        this(null, null);
    }

    public final void setDefaultZoom(Float f) {
        this.defaultZoom = f;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeatureCameraZoom(EnableMode enableMode, Float f) {
        this.enable = enableMode;
        this.defaultZoom = f;
    }
}
