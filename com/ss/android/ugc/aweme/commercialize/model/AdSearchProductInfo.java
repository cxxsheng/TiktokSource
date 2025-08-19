package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class AdSearchProductInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdSearchProductInfo> CREATOR = new C445510HSg(AdSearchProductInfo.class);

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @SerializedName("mp_url")
    public String microAppUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("source")
    public String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeString(this.title);
        parcel.writeString(this.source);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webTitle);
        parcel.writeString(this.microAppUrl);
    }

    public AdSearchProductInfo() {
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getMicroAppUrl() {
        return this.microAppUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public final void setMicroAppUrl(String str) {
        this.microAppUrl = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public AdSearchProductInfo(Parcel parcel) {
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.source = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.webTitle = parcel.readString();
        this.microAppUrl = parcel.readString();
    }
}
