package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class FeatureEditorBrush implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorBrush> CREATOR = new Creator();

    @SerializedName("default_color")
    public Integer defaultColor;

    @SerializedName("disable_arrow")
    public Boolean disableArrow;

    @SerializedName("disable_high_light")
    public Boolean disableHighLight;

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeatureEditorBrush> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorBrush createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorBrush(enableModeValueOf, numValueOf, boolValueOf, boolValueOf2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorBrush[] newArray(int i) {
            return new FeatureEditorBrush[i];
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
        Integer num = this.defaultColor;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.disableArrow;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableHighLight;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Integer getDefaultColor() {
        return this.defaultColor;
    }

    public final Boolean getDisableArrow() {
        return this.disableArrow;
    }

    public final Boolean getDisableHighLight() {
        return this.disableHighLight;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public FeatureEditorBrush() {
        this(null, null, null, null);
    }

    public final void setDefaultColor(Integer num) {
        this.defaultColor = num;
    }

    public final void setDisableArrow(Boolean bool) {
        this.disableArrow = bool;
    }

    public final void setDisableHighLight(Boolean bool) {
        this.disableHighLight = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeatureEditorBrush(EnableMode enableMode, Integer num, Boolean bool, Boolean bool2) {
        this.enable = enableMode;
        this.defaultColor = num;
        this.disableArrow = bool;
        this.disableHighLight = bool2;
    }
}
