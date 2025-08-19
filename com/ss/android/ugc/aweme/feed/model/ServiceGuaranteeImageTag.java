package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class ServiceGuaranteeImageTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<ServiceGuaranteeImageTag> CREATOR = new C445510HSg(ServiceGuaranteeImageTag.class);

    @SerializedName("tag")
    public String tag;

    @SerializedName("url")
    public String url;

    public ServiceGuaranteeImageTag(Parcel parcel) {
        this.tag = parcel.readString();
        this.url = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tag);
        parcel.writeString(this.url);
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public ServiceGuaranteeImageTag(String str, String str2) {
        this.tag = str;
        this.url = str2;
    }
}
