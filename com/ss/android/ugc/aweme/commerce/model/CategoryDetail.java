package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class CategoryDetail implements Serializable, Parcelable {
    public static final Parcelable.Creator<CategoryDetail> CREATOR = new C445510HSg(CategoryDetail.class);

    @SerializedName("first_c_name")
    public final String firstCName;

    @SerializedName("first_cid")
    public final Long firstCid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.firstCid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.firstCid.longValue());
        }
        parcel.writeString(this.firstCName);
    }

    public CategoryDetail() {
    }

    public final String getFirstCName() {
        return this.firstCName;
    }

    public final Long getFirstCid() {
        return this.firstCid;
    }

    public CategoryDetail(Parcel parcel) {
        Long lValueOf;
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.firstCid = lValueOf;
        this.firstCName = parcel.readString();
    }
}
