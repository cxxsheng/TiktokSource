package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublishCover implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishCover> CREATOR = new Creator();

    @SerializedName("edit_cover")
    public EnableMode editCover;

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeaturePublishCover> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishCover createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublishCover(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishCover[] newArray(int i) {
            return new FeaturePublishCover[i];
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
        EnableMode enableMode2 = this.editCover;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
    }

    public final EnableMode getEditCover() {
        return this.editCover;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public FeaturePublishCover() {
        this(null, null);
    }

    public final void setEditCover(EnableMode enableMode) {
        this.editCover = enableMode;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeaturePublishCover(EnableMode enableMode, EnableMode enableMode2) {
        this.enable = enableMode;
        this.editCover = enableMode2;
    }
}
