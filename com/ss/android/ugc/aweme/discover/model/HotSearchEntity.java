package com.ss.android.ugc.aweme.discover.model;

import X.C404380Fmb;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class HotSearchEntity implements Serializable, Parcelable {
    public static final long serialVersionUID = 1;

    @SerializedName("billboard_schema")
    public String billboardSchema;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("active_time")
    public String lastUpdateTime;

    @SerializedName("word_list")
    public List<HotSearchItem> list;

    @SerializedName("recommend_list")
    public List<HotSearchItem> recommendList;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("trending_desc")
    public String trendingDesc;

    @SerializedName("trending_list")
    public List<HotSearchItem> trendingList;
    public static final Parcelable.Creator<HotSearchEntity> CREATOR = new C445510HSg(HotSearchEntity.class);
    public static final ProtoAdapter<HotSearchEntity> ADAPTER = new ProtobufHotSearchDataFeedCellStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.list);
        parcel.writeString(this.lastUpdateTime);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeString(this.billboardSchema);
        parcel.writeTypedList(this.trendingList);
        parcel.writeString(this.trendingDesc);
        parcel.writeTypedList(this.recommendList);
        parcel.writeString(this.cityCode);
    }

    public HotSearchEntity() {
    }

    public String getBillboardSchema() {
        return this.billboardSchema;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public List<HotSearchItem> getList() {
        return this.list;
    }

    public List<HotSearchItem> getRecommendList() {
        return this.recommendList;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public String getTrendingDesc() {
        return this.trendingDesc;
    }

    public List<HotSearchItem> getTrendingList() {
        return this.trendingList;
    }

    public boolean isValid() {
        if (!C404380Fmb.LIZLLL(this.list) && !TextUtils.isEmpty(this.lastUpdateTime)) {
            return true;
        }
        return false;
    }

    public void setBillboardSchema(String str) {
        this.billboardSchema = str;
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public void setLastUpdateTime(String str) {
        this.lastUpdateTime = str;
    }

    public void setList(List<HotSearchItem> list) {
        this.list = list;
    }

    public void setRecommendList(List<HotSearchItem> list) {
        this.recommendList = list;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setTrendingDesc(String str) {
        this.trendingDesc = str;
    }

    public void setTrendingList(List<HotSearchItem> list) {
        this.trendingList = list;
    }

    public HotSearchEntity(Parcel parcel) {
        Parcelable.Creator<HotSearchItem> creator = HotSearchItem.CREATOR;
        this.list = parcel.createTypedArrayList(creator);
        this.lastUpdateTime = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.billboardSchema = parcel.readString();
        this.trendingList = parcel.createTypedArrayList(creator);
        this.trendingDesc = parcel.readString();
        this.recommendList = parcel.createTypedArrayList(creator);
        this.cityCode = parcel.readString();
    }
}
