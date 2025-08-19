package com.ss.android.ugc.aweme.commercialize.model;

import X.C193F;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class AdHintData implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdHintData> CREATOR = new C445510HSg(AdHintData.class);
    public static final C193F Companion = new Object() { // from class: X.193F
    };

    @SerializedName("ad_type")
    public int adType;

    @SerializedName("hint_icon_url")
    public String hintIconUrl;

    @SerializedName("hint_page_url")
    public String hintPageUrl;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("outflow_priority")
    public int outflowPriority;

    @SerializedName("sub_hint_icon_url")
    public String subHintIconUrl;

    @SerializedName("sub_hint_text")
    public String subHintText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.hintText);
        parcel.writeInt(this.adType);
        parcel.writeInt(this.outflowPriority);
        parcel.writeString(this.hintPageUrl);
        parcel.writeString(this.hintIconUrl);
        parcel.writeString(this.subHintIconUrl);
        parcel.writeString(this.subHintText);
    }

    public AdHintData() {
    }

    public final int getAdType() {
        return this.adType;
    }

    public final String getHintIconUrl() {
        return this.hintIconUrl;
    }

    public final String getHintPageUrl() {
        return this.hintPageUrl;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final int getOutflowPriority() {
        return this.outflowPriority;
    }

    public final String getSubHintIconUrl() {
        return this.subHintIconUrl;
    }

    public final String getSubHintText() {
        return this.subHintText;
    }

    public final void setAdType(int i) {
        this.adType = i;
    }

    public final void setHintIconUrl(String str) {
        this.hintIconUrl = str;
    }

    public final void setHintPageUrl(String str) {
        this.hintPageUrl = str;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setOutflowPriority(int i) {
        this.outflowPriority = i;
    }

    public final void setSubHintIconUrl(String str) {
        this.subHintIconUrl = str;
    }

    public final void setSubHintText(String str) {
        this.subHintText = str;
    }

    public AdHintData(Parcel parcel) {
        this.hintText = parcel.readString();
        this.adType = parcel.readInt();
        this.outflowPriority = parcel.readInt();
        this.hintPageUrl = parcel.readString();
        this.hintIconUrl = parcel.readString();
        this.subHintIconUrl = parcel.readString();
        this.subHintText = parcel.readString();
    }
}
