package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SearchLifeStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchLifeStruct> CREATOR = new C445510HSg(SearchLifeStruct.class);

    @SerializedName("brand_name")
    public String brandName;

    @SerializedName("is_life_live")
    public boolean ifLifeLive;

    @SerializedName("jump_params")
    public String jumpParams;

    @SerializedName("life_abs")
    public String lifeLiveABParams;

    @SerializedName("life_shelf_contain_delivery")
    public boolean lifeShelfContainDelivery;

    @SerializedName("official_cert_type")
    public String officialCertType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.ifLifeLive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.lifeLiveABParams);
        parcel.writeString(this.brandName);
        parcel.writeString(this.jumpParams);
        parcel.writeByte(this.lifeShelfContainDelivery ? (byte) 1 : (byte) 0);
        parcel.writeString(this.officialCertType);
    }

    public SearchLifeStruct() {
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final boolean getIfLifeLive() {
        return this.ifLifeLive;
    }

    public final String getJumpParams() {
        return this.jumpParams;
    }

    public final String getLifeLiveABParams() {
        return this.lifeLiveABParams;
    }

    public final boolean getLifeShelfContainDelivery() {
        return this.lifeShelfContainDelivery;
    }

    public final String getOfficialCertType() {
        return this.officialCertType;
    }

    public final void setBrandName(String str) {
        this.brandName = str;
    }

    public final void setIfLifeLive(boolean z) {
        this.ifLifeLive = z;
    }

    public final void setJumpParams(String str) {
        this.jumpParams = str;
    }

    public final void setLifeLiveABParams(String str) {
        this.lifeLiveABParams = str;
    }

    public final void setLifeShelfContainDelivery(boolean z) {
        this.lifeShelfContainDelivery = z;
    }

    public final void setOfficialCertType(String str) {
        this.officialCertType = str;
    }

    public SearchLifeStruct(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.ifLifeLive = z;
        this.lifeLiveABParams = parcel.readString();
        this.brandName = parcel.readString();
        this.jumpParams = parcel.readString();
        this.lifeShelfContainDelivery = parcel.readByte() != 0;
        this.officialCertType = parcel.readString();
    }
}
