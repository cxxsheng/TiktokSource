package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraRatio implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraRatio> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("force_toolbar_in_visible")
    public Boolean forceToolbarInVisible;

    @SerializedName("initial_ratio")
    public Integer initialRatio;

    @SerializedName("no_zoom")
    public Boolean noZoom;

    @SerializedName("ratio_preview_radius")
    public Float ratioPreviewRadius;

    @SerializedName("remember_last")
    public Boolean rememberLast;

    @SerializedName("support_1_to_1")
    public Boolean support1to1;

    @SerializedName("use_target_ratio")
    public Boolean userTargetRatio;

    public static final class Creator implements Parcelable.Creator<FeatureCameraRatio> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraRatio createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf5 = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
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
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCameraRatio(numValueOf, enableModeValueOf, boolValueOf, boolValueOf2, fValueOf, boolValueOf3, boolValueOf4, boolValueOf5);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraRatio[] newArray(int i) {
            return new FeatureCameraRatio[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.initialRatio;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Boolean bool = this.support1to1;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.noZoom;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Float f = this.ratioPreviewRadius;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Boolean bool3 = this.rememberLast;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.userTargetRatio;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.forceToolbarInVisible;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getForceToolbarInVisible() {
        return this.forceToolbarInVisible;
    }

    public final Integer getInitialRatio() {
        return this.initialRatio;
    }

    public final Boolean getNoZoom() {
        return this.noZoom;
    }

    public final Float getRatioPreviewRadius() {
        return this.ratioPreviewRadius;
    }

    public final Boolean getRememberLast() {
        return this.rememberLast;
    }

    public final Boolean getSupport1to1() {
        return this.support1to1;
    }

    public final Boolean getUserTargetRatio() {
        return this.userTargetRatio;
    }

    public FeatureCameraRatio() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setForceToolbarInVisible(Boolean bool) {
        this.forceToolbarInVisible = bool;
    }

    public final void setInitialRatio(Integer num) {
        this.initialRatio = num;
    }

    public final void setNoZoom(Boolean bool) {
        this.noZoom = bool;
    }

    public final void setRatioPreviewRadius(Float f) {
        this.ratioPreviewRadius = f;
    }

    public final void setRememberLast(Boolean bool) {
        this.rememberLast = bool;
    }

    public final void setSupport1to1(Boolean bool) {
        this.support1to1 = bool;
    }

    public final void setUserTargetRatio(Boolean bool) {
        this.userTargetRatio = bool;
    }

    public FeatureCameraRatio(Integer num, EnableMode enableMode, Boolean bool, Boolean bool2, Float f, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.initialRatio = num;
        this.enable = enableMode;
        this.support1to1 = bool;
        this.noZoom = bool2;
        this.ratioPreviewRadius = f;
        this.rememberLast = bool3;
        this.userTargetRatio = bool4;
        this.forceToolbarInVisible = bool5;
    }
}
