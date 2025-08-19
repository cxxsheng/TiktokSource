package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorVideoClip implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorVideoClip> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("support_rotate")
    public Boolean supportRotate;

    public static final class Creator implements Parcelable.Creator<FeatureEditorVideoClip> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorVideoClip createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorVideoClip(enableModeValueOf, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorVideoClip[] newArray(int i) {
            return new FeatureEditorVideoClip[i];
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
        Boolean bool = this.supportRotate;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getSupportRotate() {
        return this.supportRotate;
    }

    public FeatureEditorVideoClip() {
        this(null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setSupportRotate(Boolean bool) {
        this.supportRotate = bool;
    }

    public FeatureEditorVideoClip(EnableMode enableMode, Boolean bool) {
        this.enable = enableMode;
        this.supportRotate = bool;
    }
}
