package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorUnifyTrimCrop implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorUnifyTrimCrop> CREATOR = new Creator();

    @SerializedName("add_only_photo")
    public Boolean addOnlyPhoto;

    @SerializedName("can_add_resources")
    public Boolean canAddResources;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("only_show_free_crop")
    public Boolean onlyShowFreeCrop;

    @SerializedName("support_flip")
    public Boolean supportFlip;

    @SerializedName("support_rotate")
    public Boolean supportRotate;

    public static final class Creator implements Parcelable.Creator<FeatureEditorUnifyTrimCrop> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorUnifyTrimCrop createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf5 = null;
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
            return new FeatureEditorUnifyTrimCrop(enableModeValueOf, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorUnifyTrimCrop[] newArray(int i) {
            return new FeatureEditorUnifyTrimCrop[i];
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
        Boolean bool = this.addOnlyPhoto;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.supportFlip;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.supportRotate;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.canAddResources;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.onlyShowFreeCrop;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAddOnlyPhoto() {
        return this.addOnlyPhoto;
    }

    public final Boolean getCanAddResources() {
        return this.canAddResources;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getOnlyShowFreeCrop() {
        return this.onlyShowFreeCrop;
    }

    public final Boolean getSupportFlip() {
        return this.supportFlip;
    }

    public final Boolean getSupportRotate() {
        return this.supportRotate;
    }

    public FeatureEditorUnifyTrimCrop() {
        this(null, null, null, null, null, null);
    }

    public final void setAddOnlyPhoto(Boolean bool) {
        this.addOnlyPhoto = bool;
    }

    public final void setCanAddResources(Boolean bool) {
        this.canAddResources = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setOnlyShowFreeCrop(Boolean bool) {
        this.onlyShowFreeCrop = bool;
    }

    public final void setSupportFlip(Boolean bool) {
        this.supportFlip = bool;
    }

    public final void setSupportRotate(Boolean bool) {
        this.supportRotate = bool;
    }

    public FeatureEditorUnifyTrimCrop(EnableMode enableMode, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.enable = enableMode;
        this.addOnlyPhoto = bool;
        this.supportFlip = bool2;
        this.supportRotate = bool3;
        this.canAddResources = bool4;
        this.onlyShowFreeCrop = bool5;
    }
}
