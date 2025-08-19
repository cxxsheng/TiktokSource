package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class InfringementReportRemindInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<InfringementReportRemindInfo> CREATOR = new C445510HSg(InfringementReportRemindInfo.class);

    @SerializedName("detail_link")
    public String detailLink;

    @SerializedName("remind_text")
    public String remindText;

    @SerializedName("show_day_limit")
    public int showDayLimit;

    @SerializedName("show_detail_count_limit")
    public int showDetailCountLimit;

    @SerializedName("unique_id")
    public String uniqueId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.remindText);
        parcel.writeString(this.detailLink);
        parcel.writeInt(this.showDayLimit);
        parcel.writeInt(this.showDetailCountLimit);
        parcel.writeString(this.uniqueId);
    }

    public InfringementReportRemindInfo() {
    }

    public String getDetailLink() {
        return this.detailLink;
    }

    public String getRemindText() {
        return this.remindText;
    }

    public int getShowDayLimit() {
        return this.showDayLimit;
    }

    public int getShowDetailCountLimit() {
        return this.showDetailCountLimit;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public void setDetailLink(String str) {
        this.detailLink = str;
    }

    public void setRemindText(String str) {
        this.remindText = str;
    }

    public void setShowDayLimit(int i) {
        this.showDayLimit = i;
    }

    public void setShowDetailCountLimit(int i) {
        this.showDetailCountLimit = i;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public InfringementReportRemindInfo(Parcel parcel) {
        this.remindText = parcel.readString();
        this.detailLink = parcel.readString();
        this.showDayLimit = parcel.readInt();
        this.showDetailCountLimit = parcel.readInt();
        this.uniqueId = parcel.readString();
    }
}
