package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SecondaryInformationLabelStyleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SecondaryInformationLabelStyleStruct> CREATOR = new C445510HSg(SecondaryInformationLabelStyleStruct.class);
    public static final Companion Companion = new Companion();

    @SerializedName("label_corner_style")
    public final int labelCornerStyle;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.labelCornerStyle);
    }

    public SecondaryInformationLabelStyleStruct() {
    }

    public final int getLabelCornerStyle() {
        return this.labelCornerStyle;
    }

    public SecondaryInformationLabelStyleStruct(Parcel parcel) {
        this.labelCornerStyle = parcel.readInt();
    }
}
