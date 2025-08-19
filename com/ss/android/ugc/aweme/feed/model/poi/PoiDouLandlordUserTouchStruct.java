package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class PoiDouLandlordUserTouchStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiDouLandlordUserTouchStruct> CREATOR = new C445510HSg(PoiDouLandlordUserTouchStruct.class);

    @SerializedName("landlord_detail_url")
    public String landlordDetailUrl;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("user_icon")
    public UrlModel userIcon;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.landlordDetailUrl);
        parcel.writeParcelable(this.userIcon, i);
        parcel.writeString(this.poiName);
    }

    public PoiDouLandlordUserTouchStruct() {
    }

    public String getLandlordDetailUrl() {
        return this.landlordDetailUrl;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public UrlModel getUserIcon() {
        return this.userIcon;
    }

    public void setLandlordDetailUrl(String str) {
        this.landlordDetailUrl = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public void setUserIcon(UrlModel urlModel) {
        this.userIcon = urlModel;
    }

    public PoiDouLandlordUserTouchStruct(Parcel parcel) {
        this.landlordDetailUrl = parcel.readString();
        this.userIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.poiName = parcel.readString();
    }
}
