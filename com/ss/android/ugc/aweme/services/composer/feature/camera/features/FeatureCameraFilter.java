package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraFilter implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraFilter> CREATOR = new Creator();

    @SerializedName("default_intensity")
    public Float defaultIntensity;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("panel")
    public String panel;

    @SerializedName("swipe_switch")
    public Boolean swipeSwitch;

    @SerializedName("swipe_to_none")
    public Boolean swipeToNone;

    public static final class Creator implements Parcelable.Creator<FeatureCameraFilter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraFilter createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCameraFilter(enableModeValueOf, string, boolValueOf, boolValueOf2, parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraFilter[] newArray(int i) {
            return new FeatureCameraFilter[i];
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
        dest.writeString(this.panel);
        Boolean bool = this.swipeSwitch;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.swipeToNone;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Float f = this.defaultIntensity;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final Float getDefaultIntensity() {
        return this.defaultIntensity;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final Boolean getSwipeSwitch() {
        return this.swipeSwitch;
    }

    public final Boolean getSwipeToNone() {
        return this.swipeToNone;
    }

    public FeatureCameraFilter() {
        this(null, null, null, null, null);
    }

    public final void setDefaultIntensity(Float f) {
        this.defaultIntensity = f;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setPanel(String str) {
        this.panel = str;
    }

    public final void setSwipeSwitch(Boolean bool) {
        this.swipeSwitch = bool;
    }

    public final void setSwipeToNone(Boolean bool) {
        this.swipeToNone = bool;
    }

    public FeatureCameraFilter(EnableMode enableMode, String str, Boolean bool, Boolean bool2, Float f) {
        this.enable = enableMode;
        this.panel = str;
        this.swipeSwitch = bool;
        this.swipeToNone = bool2;
        this.defaultIntensity = f;
    }
}
