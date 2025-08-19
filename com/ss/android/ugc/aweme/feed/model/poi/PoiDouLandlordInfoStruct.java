package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public class PoiDouLandlordInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiDouLandlordInfoStruct> CREATOR = new C445510HSg(PoiDouLandlordInfoStruct.class);

    @SerializedName("dou_plus_ab_param")
    public int douPlusAbParam;

    @SerializedName("is_landlord")
    public int isLandlord;

    @SerializedName("landlord_item_bottom_title")
    public String landlordBottomTitle;

    @SerializedName("landlord_detail_url")
    public String landlordDetailUrl;

    @SerializedName("landlord_item_bottom_icon_list")
    public List<UrlModel> landlordItemBottomIconList;

    @SerializedName("landlord_tag_title")
    public String landlordTagTitle;

    @SerializedName("landlord_user_icon")
    public UrlModel landlordUserIcon;

    @SerializedName("user_touch_info")
    public PoiDouLandlordUserTouchStruct userTouchStruct;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isLandlord);
        parcel.writeString(this.landlordDetailUrl);
        parcel.writeString(this.landlordTagTitle);
        parcel.writeString(this.landlordBottomTitle);
        parcel.writeInt(this.douPlusAbParam);
        parcel.writeTypedList(this.landlordItemBottomIconList);
        parcel.writeParcelable(this.landlordUserIcon, i);
        parcel.writeParcelable(this.userTouchStruct, i);
    }

    public PoiDouLandlordInfoStruct() {
    }

    public int getDouPlusAbParam() {
        return this.douPlusAbParam;
    }

    public int getIsLandlord() {
        return this.isLandlord;
    }

    public String getLandlordBottomTitle() {
        return this.landlordBottomTitle;
    }

    public String getLandlordDetailUrl() {
        return this.landlordDetailUrl;
    }

    public List<UrlModel> getLandlordItemBottomIconList() {
        return this.landlordItemBottomIconList;
    }

    public String getLandlordTagTitle() {
        return this.landlordTagTitle;
    }

    public UrlModel getLandlordUserIcon() {
        return this.landlordUserIcon;
    }

    public PoiDouLandlordUserTouchStruct getUserTouchStruct() {
        return this.userTouchStruct;
    }

    public boolean isOpenDouPlusAward() {
        int i = this.douPlusAbParam;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public void setDouPlusAbParam(int i) {
        this.douPlusAbParam = i;
    }

    public void setIsLandlord(int i) {
        this.isLandlord = i;
    }

    public void setLandlordBottomTitle(String str) {
        this.landlordBottomTitle = str;
    }

    public void setLandlordDetailUrl(String str) {
        this.landlordDetailUrl = str;
    }

    public void setLandlordItemBottomIconList(List<UrlModel> list) {
        this.landlordItemBottomIconList = list;
    }

    public void setLandlordTagTitle(String str) {
        this.landlordTagTitle = str;
    }

    public void setLandlordUserIcon(UrlModel urlModel) {
        this.landlordUserIcon = urlModel;
    }

    public void setUserTouchStruct(PoiDouLandlordUserTouchStruct poiDouLandlordUserTouchStruct) {
        this.userTouchStruct = poiDouLandlordUserTouchStruct;
    }

    public PoiDouLandlordInfoStruct(Parcel parcel) {
        this.isLandlord = parcel.readInt();
        this.landlordDetailUrl = parcel.readString();
        this.landlordTagTitle = parcel.readString();
        this.landlordBottomTitle = parcel.readString();
        this.douPlusAbParam = parcel.readInt();
        this.landlordItemBottomIconList = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.landlordUserIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.userTouchStruct = (PoiDouLandlordUserTouchStruct) parcel.readParcelable(PoiDouLandlordUserTouchStruct.class.getClassLoader());
    }
}
