package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchCommodityTagInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchCommodityTagInfo> CREATOR = new C445510HSg(SearchCommodityTagInfo.class);

    @SerializedName("height")
    public long height;

    @SerializedName("icon")
    public String icon;

    @SerializedName("id")
    public long id;

    @SerializedName("text")
    public String labelName;

    @SerializedName("type")
    public long type;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public long width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.icon);
        parcel.writeString(this.labelName);
        parcel.writeLong(this.type);
        parcel.writeLong(this.id);
        parcel.writeLong(this.width);
        parcel.writeLong(this.height);
        parcel.writeStringList(this.urlList);
    }

    public SearchCommodityTagInfo() {
    }

    public long getHeight() {
        return this.height;
    }

    public String getIcon() {
        return this.icon;
    }

    public long getId() {
        return this.id;
    }

    public String getLabelName() {
        return this.labelName;
    }

    public long getType() {
        return this.type;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public long getWidth() {
        return this.width;
    }

    public void setHeight(long j) {
        this.height = j;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLabelName(String str) {
        this.labelName = str;
    }

    public void setType(long j) {
        this.type = j;
    }

    public void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public void setWidth(long j) {
        this.width = j;
    }

    public SearchCommodityTagInfo(Parcel parcel) {
        this.icon = parcel.readString();
        this.labelName = parcel.readString();
        this.type = parcel.readLong();
        this.id = parcel.readLong();
        this.width = parcel.readLong();
        this.height = parcel.readLong();
        this.urlList = parcel.createStringArrayList();
    }
}
