package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class CommerceSetting implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceSetting> CREATOR = new C445510HSg(CommerceSetting.class);

    @SerializedName("commerce_name")
    public String commerceName;

    @SerializedName("commerce_text_list")
    public List<String> commerceTextList;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("head_url")
    public String headUrl;

    @SerializedName("num")
    public int num;

    @SerializedName("start_time")
    public long startTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.commerceName);
        parcel.writeStringList(this.commerceTextList);
        parcel.writeInt(this.num);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.headUrl);
    }

    public final String getCommerceName() {
        return this.commerceName;
    }

    public final List<String> getCommerceTextList() {
        return this.commerceTextList;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final int getNum() {
        return this.num;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public CommerceSetting() {
        this.num = 3;
    }

    public final void setCommerceName(String str) {
        this.commerceName = str;
    }

    public final void setCommerceTextList(List<String> list) {
        this.commerceTextList = list;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setHeadUrl(String str) {
        this.headUrl = str;
    }

    public final void setNum(int i) {
        this.num = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public CommerceSetting(Parcel parcel) {
        this.num = 3;
        this.commerceName = parcel.readString();
        this.commerceTextList = parcel.createStringArrayList();
        this.num = parcel.readInt();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.headUrl = parcel.readString();
    }
}
