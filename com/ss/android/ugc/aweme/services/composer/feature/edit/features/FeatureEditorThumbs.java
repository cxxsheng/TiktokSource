package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorThumbs implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorThumbs> CREATOR = new Creator();

    @SerializedName("addOnlyPhoto")
    public boolean addOnlyPhoto;

    @SerializedName("disableAddBtn")
    public boolean disableAddBtn;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enableDragFold")
    public boolean enableDragFold;

    @SerializedName("isFold")
    public boolean isFold;

    public static final class Creator implements Parcelable.Creator<FeatureEditorThumbs> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorThumbs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureEditorThumbs(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorThumbs[] newArray(int i) {
            return new FeatureEditorThumbs[i];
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
        dest.writeInt(this.isFold ? 1 : 0);
        dest.writeInt(this.disableAddBtn ? 1 : 0);
        dest.writeInt(this.enableDragFold ? 1 : 0);
        dest.writeInt(this.addOnlyPhoto ? 1 : 0);
    }

    public final boolean getAddOnlyPhoto() {
        return this.addOnlyPhoto;
    }

    public final boolean getDisableAddBtn() {
        return this.disableAddBtn;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final boolean getEnableDragFold() {
        return this.enableDragFold;
    }

    public final boolean isFold() {
        return this.isFold;
    }

    public FeatureEditorThumbs() {
        this(null, true, false, true, false);
    }

    public final void setAddOnlyPhoto(boolean z) {
        this.addOnlyPhoto = z;
    }

    public final void setDisableAddBtn(boolean z) {
        this.disableAddBtn = z;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableDragFold(boolean z) {
        this.enableDragFold = z;
    }

    public final void setFold(boolean z) {
        this.isFold = z;
    }

    public FeatureEditorThumbs(EnableMode enableMode, boolean z, boolean z2, boolean z3, boolean z4) {
        this.enable = enableMode;
        this.isFold = z;
        this.disableAddBtn = z2;
        this.enableDragFold = z3;
        this.addOnlyPhoto = z4;
    }
}
