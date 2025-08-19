package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class AdLabelPosition implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdLabelPosition> CREATOR = new C445510HSg(AdLabelPosition.class);

    @SerializedName("single")
    public SingleColumnLabelPosition single;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.single, i);
    }

    public AdLabelPosition() {
    }

    public final SingleColumnLabelPosition getSingle() {
        return this.single;
    }

    public final void setSingle(SingleColumnLabelPosition singleColumnLabelPosition) {
        this.single = singleColumnLabelPosition;
    }

    public AdLabelPosition(Parcel parcel) {
        this.single = (SingleColumnLabelPosition) parcel.readParcelable(SingleColumnLabelPosition.class.getClassLoader());
    }
}
