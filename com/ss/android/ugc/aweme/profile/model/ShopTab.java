package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class ShopTab implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShopTab> CREATOR = new C445510HSg(ShopTab.class);

    @SerializedName("shop_schema")
    public String shopSchema;

    @SerializedName("show_shop_tab")
    public boolean showShopTab;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showShopTab ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shopSchema);
    }

    public ShopTab() {
    }

    public ShopTab(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showShopTab = z;
        this.shopSchema = parcel.readString();
    }
}
