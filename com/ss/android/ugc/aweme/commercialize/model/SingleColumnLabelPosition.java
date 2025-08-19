package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class SingleColumnLabelPosition implements Serializable, Parcelable {
    public static final Parcelable.Creator<SingleColumnLabelPosition> CREATOR = new C445510HSg(SingleColumnLabelPosition.class);

    @SerializedName("outflow")
    public Integer outflow;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.outflow == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.outflow.intValue());
        }
    }

    public SingleColumnLabelPosition() {
    }

    public final Integer getOutflow() {
        return this.outflow;
    }

    public final void setOutflow(Integer num) {
        this.outflow = num;
    }

    public SingleColumnLabelPosition(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.outflow = numValueOf;
    }
}
