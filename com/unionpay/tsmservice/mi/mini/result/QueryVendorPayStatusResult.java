package com.unionpay.tsmservice.mi.mini.result;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.unionpay.tsmservice.mi.mini.result.QueryVendorPayStatusResult;

/* loaded from: classes49.dex */
public class QueryVendorPayStatusResult extends BaseResult {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.1IUL
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new QueryVendorPayStatusResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new QueryVendorPayStatusResult(parcel);
        }
    };
    public final Bundle a;

    public QueryVendorPayStatusResult() {
    }

    public QueryVendorPayStatusResult(Parcel parcel) {
        this.a = parcel.readBundle();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }
}
