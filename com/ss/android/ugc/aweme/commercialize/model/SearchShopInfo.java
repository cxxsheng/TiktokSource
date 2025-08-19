package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SearchShopInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchShopInfo> CREATOR = new C445510HSg(SearchShopInfo.class);

    @SerializedName("schema")
    public final String schema;

    @SerializedName("shop_name")
    public String shopName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.shopName);
        parcel.writeString(this.schema);
    }

    public SearchShopInfo() {
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public SearchShopInfo(Parcel parcel) {
        this.shopName = parcel.readString();
        this.schema = parcel.readString();
    }
}
