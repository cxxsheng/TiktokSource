package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorQuickSave implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorQuickSave> CREATOR = new Creator();

    @SerializedName("disable_new_share")
    public Boolean disableNewShare;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("is_social_camera")
    public Boolean isSocialCamera;

    public static final class Creator implements Parcelable.Creator<FeatureEditorQuickSave> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorQuickSave createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorQuickSave(enableModeValueOf, boolValueOf, boolValueOf2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorQuickSave[] newArray(int i) {
            return new FeatureEditorQuickSave[i];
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
        Boolean bool = this.disableNewShare;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isSocialCamera;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getDisableNewShare() {
        return this.disableNewShare;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean isSocialCamera() {
        return this.isSocialCamera;
    }

    public FeatureEditorQuickSave() {
        this(null, null, null);
    }

    public final void setDisableNewShare(Boolean bool) {
        this.disableNewShare = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setSocialCamera(Boolean bool) {
        this.isSocialCamera = bool;
    }

    public FeatureEditorQuickSave(EnableMode enableMode, Boolean bool, Boolean bool2) {
        this.enable = enableMode;
        this.disableNewShare = bool;
        this.isSocialCamera = bool2;
    }
}
