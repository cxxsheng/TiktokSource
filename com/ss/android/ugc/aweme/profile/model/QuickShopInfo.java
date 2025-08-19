package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class QuickShopInfo implements Serializable, Parcelable {

    @SerializedName("quick_shop_name")
    public String quickShopName;

    @SerializedName("quick_shop_url")
    public String quickShopUrl;

    @SerializedName("second_floor_info")
    public QuickShopSecondFloorInfo secondFloorInfo;

    @SerializedName("with_text_entry")
    public boolean withTextEntry;
    public static final Parcelable.Creator<QuickShopInfo> CREATOR = new C445510HSg(QuickShopInfo.class);
    public static final ProtoAdapter<QuickShopInfo> ADAPTER = new ProtobufQuickShopStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.quickShopUrl);
        parcel.writeString(this.quickShopName);
        parcel.writeByte(this.withTextEntry ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.secondFloorInfo, i);
    }

    public QuickShopInfo() {
    }

    public String getQuickShopName() {
        return this.quickShopName;
    }

    public String getQuickShopUrl() {
        return this.quickShopUrl;
    }

    public QuickShopSecondFloorInfo getSecondFloorInfo() {
        return this.secondFloorInfo;
    }

    public boolean isWithTextEntry() {
        return this.withTextEntry;
    }

    public void setQuickShopName(String str) {
        this.quickShopName = str;
    }

    public void setQuickShopUrl(String str) {
        this.quickShopUrl = str;
    }

    public void setSecondFloorInfo(QuickShopSecondFloorInfo quickShopSecondFloorInfo) {
        this.secondFloorInfo = quickShopSecondFloorInfo;
    }

    public void setWithTextEntry(boolean z) {
        this.withTextEntry = z;
    }

    public QuickShopInfo(Parcel parcel) {
        boolean z;
        this.quickShopUrl = parcel.readString();
        this.quickShopName = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.withTextEntry = z;
        this.secondFloorInfo = (QuickShopSecondFloorInfo) parcel.readParcelable(QuickShopSecondFloorInfo.class.getClassLoader());
    }
}
