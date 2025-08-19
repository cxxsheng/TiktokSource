package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public class CommerceInfo implements Serializable, Parcelable {

    @SerializedName("challenge_list")
    public List<Challenge> challengeList;

    @SerializedName("head_image_list")
    public List<UrlModel> headImageList;

    @SerializedName("head_image_url")
    public UrlModel headImageUrl;

    @SerializedName("offline_info_list")
    public List<OfflineInfo> offlineInfoList;

    @SerializedName("quick_shop_name")
    public String quickShopName;

    @SerializedName("quick_shop_url")
    public String quickShopUrl;

    @SerializedName("site_id")
    public String siteId;

    @SerializedName("smart_phone")
    public SmartPhone smartPhone;

    @SerializedName("task_list")
    public List<CommerceTask> taskList;
    public static final Parcelable.Creator<CommerceInfo> CREATOR = new C445510HSg(CommerceInfo.class);
    public static final ProtoAdapter<CommerceInfo> ADAPTER = new ProtobufCommerceInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.headImageUrl, i);
        parcel.writeTypedList(this.offlineInfoList);
        parcel.writeTypedList(this.challengeList);
        parcel.writeString(this.quickShopUrl);
        parcel.writeString(this.quickShopName);
        parcel.writeString(this.siteId);
        parcel.writeParcelable(this.smartPhone, i);
        parcel.writeTypedList(this.headImageList);
        parcel.writeTypedList(this.taskList);
    }

    public CommerceInfo() {
    }

    public List<Challenge> getChallengeList() {
        return this.challengeList;
    }

    public List<UrlModel> getHeadImageList() {
        return this.headImageList;
    }

    public UrlModel getHeadImageUrl() {
        return this.headImageUrl;
    }

    public List<OfflineInfo> getOfflineInfoList() {
        return this.offlineInfoList;
    }

    public String getQuickShopName() {
        return this.quickShopName;
    }

    public String getQuickShopUrl() {
        return this.quickShopUrl;
    }

    public String getSiteId() {
        return this.siteId;
    }

    public SmartPhone getSmartPhone() {
        return this.smartPhone;
    }

    public List<CommerceTask> getTaskList() {
        return this.taskList;
    }

    public void setHeadImageList(List<UrlModel> list) {
        this.headImageList = list;
    }

    public void setHeadImageUrl(UrlModel urlModel) {
        this.headImageUrl = urlModel;
    }

    public void setOfflineInfoList(List<OfflineInfo> list) {
        this.offlineInfoList = list;
    }

    public void setSmartPhone(SmartPhone smartPhone) {
        this.smartPhone = smartPhone;
    }

    public CommerceInfo(Parcel parcel) {
        this.headImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.offlineInfoList = parcel.createTypedArrayList(OfflineInfo.CREATOR);
        this.challengeList = parcel.createTypedArrayList(Challenge.CREATOR);
        this.quickShopUrl = parcel.readString();
        this.quickShopName = parcel.readString();
        this.siteId = parcel.readString();
        this.smartPhone = (SmartPhone) parcel.readParcelable(SmartPhone.class.getClassLoader());
        this.headImageList = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.taskList = parcel.createTypedArrayList(CommerceTask.CREATOR);
    }
}
