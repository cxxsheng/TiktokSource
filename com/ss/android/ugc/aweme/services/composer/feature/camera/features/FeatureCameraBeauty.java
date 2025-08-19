package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraBeauty implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraBeauty> CREATOR = new Creator();

    @SerializedName("adjust_value")
    public Float adjustValue;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("force_composer_new_source")
    public Boolean forceComposerNewSource;

    @SerializedName("panel")
    public String panel;

    public static final class Creator implements Parcelable.Creator<FeatureCameraBeauty> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraBeauty createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCameraBeauty(enableModeValueOf, string, boolValueOf, parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraBeauty[] newArray(int i) {
            return new FeatureCameraBeauty[i];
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
        Boolean bool = this.forceComposerNewSource;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Float f = this.adjustValue;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final Float getAdjustValue() {
        return this.adjustValue;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getForceComposerNewSource() {
        return this.forceComposerNewSource;
    }

    public final String getPanel() {
        return this.panel;
    }

    public FeatureCameraBeauty() {
        this(null, null, null, null);
    }

    public final void setAdjustValue(Float f) {
        this.adjustValue = f;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setForceComposerNewSource(Boolean bool) {
        this.forceComposerNewSource = bool;
    }

    public final void setPanel(String str) {
        this.panel = str;
    }

    public FeatureCameraBeauty(EnableMode enableMode, String str, Boolean bool, Float f) {
        this.enable = enableMode;
        this.panel = str;
        this.forceComposerNewSource = bool;
        this.adjustValue = f;
    }
}
