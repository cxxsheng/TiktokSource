package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class AdComponent implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdComponent> CREATOR = new C445510HSg(AdComponent.class);

    @SerializedName("ad_component_id")
    public String adComponentId;

    @SerializedName("ad_id")
    public String adId;

    @SerializedName("ad_page_id")
    public String adPageId;

    @SerializedName("advertiser_id")
    public String advertiserId;

    @SerializedName("click_id")
    public String clickId;

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.adPageId);
        parcel.writeString(this.adId);
        parcel.writeString(this.clickId);
        parcel.writeString(this.creativeId);
        parcel.writeString(this.advertiserId);
        parcel.writeString(this.adComponentId);
    }

    public AdComponent() {
    }

    public final String getAdComponentId() {
        return this.adComponentId;
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getAdPageId() {
        return this.adPageId;
    }

    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    public final String getClickId() {
        return this.clickId;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final int getType() {
        return this.type;
    }

    public final void setAdComponentId(String str) {
        this.adComponentId = str;
    }

    public final void setAdId(String str) {
        this.adId = str;
    }

    public final void setAdPageId(String str) {
        this.adPageId = str;
    }

    public final void setAdvertiserId(String str) {
        this.advertiserId = str;
    }

    public final void setClickId(String str) {
        this.clickId = str;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public AdComponent(Parcel parcel) {
        this.type = parcel.readInt();
        this.adPageId = parcel.readString();
        this.adId = parcel.readString();
        this.clickId = parcel.readString();
        this.creativeId = parcel.readString();
        this.advertiserId = parcel.readString();
        this.adComponentId = parcel.readString();
    }
}
