package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class PlatformTrustPageInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlatformTrustPageInfo> CREATOR = new C445510HSg(PlatformTrustPageInfo.class);

    @SerializedName("landing_page_desc")
    public String landingPageDesc;

    @SerializedName("service_guarantee_image_tag")
    public ServiceGuaranteeImageTag serviceGuaranteeImageTag;

    @SerializedName("service_guarantee_url")
    public String serviceGuaranteeUrl;

    @SerializedName("type")
    public Integer type;

    public PlatformTrustPageInfo(Parcel parcel) {
        this.landingPageDesc = parcel.readString();
        this.serviceGuaranteeImageTag = (ServiceGuaranteeImageTag) parcel.readParcelable(ServiceGuaranteeImageTag.class.getClassLoader());
        this.serviceGuaranteeUrl = parcel.readString();
        this.type = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.landingPageDesc);
        parcel.writeParcelable(this.serviceGuaranteeImageTag, i);
        parcel.writeString(this.serviceGuaranteeUrl);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
    }

    public final String getLandingPageDesc() {
        return this.landingPageDesc;
    }

    public final ServiceGuaranteeImageTag getServiceGuaranteeImageTag() {
        return this.serviceGuaranteeImageTag;
    }

    public final String getServiceGuaranteeUrl() {
        return this.serviceGuaranteeUrl;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setLandingPageDesc(String str) {
        this.landingPageDesc = str;
    }

    public final void setServiceGuaranteeImageTag(ServiceGuaranteeImageTag serviceGuaranteeImageTag) {
        this.serviceGuaranteeImageTag = serviceGuaranteeImageTag;
    }

    public final void setServiceGuaranteeUrl(String str) {
        this.serviceGuaranteeUrl = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public PlatformTrustPageInfo(String str, ServiceGuaranteeImageTag serviceGuaranteeImageTag, String str2, Integer num) {
        this.landingPageDesc = str;
        this.serviceGuaranteeImageTag = serviceGuaranteeImageTag;
        this.serviceGuaranteeUrl = str2;
        this.type = num;
    }
}
