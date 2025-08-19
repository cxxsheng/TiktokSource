package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorAutoAnchor implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorAutoAnchor> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_to_publish")
    public EnableMode enableToPublish;

    public static final class Creator implements Parcelable.Creator<FeatureEditorAutoAnchor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorAutoAnchor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureEditorAutoAnchor(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorAutoAnchor[] newArray(int i) {
            return new FeatureEditorAutoAnchor[i];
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
        EnableMode enableMode2 = this.enableToPublish;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final EnableMode getEnableToPublish() {
        return this.enableToPublish;
    }

    public FeatureEditorAutoAnchor() {
        this(null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableToPublish(EnableMode enableMode) {
        this.enableToPublish = enableMode;
    }

    public FeatureEditorAutoAnchor(EnableMode enableMode, EnableMode enableMode2) {
        this.enable = enableMode;
        this.enableToPublish = enableMode2;
    }
}
