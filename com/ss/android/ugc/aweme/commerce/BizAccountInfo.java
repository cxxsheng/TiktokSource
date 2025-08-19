package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class BizAccountInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BizAccountInfo> CREATOR = new C445510HSg(BizAccountInfo.class);

    @SerializedName("android_download_app_link")
    public String androidDownloadAppLink;

    @SerializedName("ios_download_app_link")
    public String iosDownloadAppLink;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.androidDownloadAppLink);
        parcel.writeString(this.iosDownloadAppLink);
    }

    public BizAccountInfo() {
    }

    public String getAndroidDownloadAppLink() {
        return this.androidDownloadAppLink;
    }

    public String getIosDownloadAppLink() {
        return this.iosDownloadAppLink;
    }

    public String getDownloadAppLinkToShowInEditProfile() {
        if (!TextUtils.isEmpty(this.androidDownloadAppLink)) {
            return this.androidDownloadAppLink;
        }
        return this.iosDownloadAppLink;
    }

    public void setAndroidDownloadAppLink(String str) {
        this.androidDownloadAppLink = str;
    }

    public void setIosDownloadAppLink(String str) {
        this.iosDownloadAppLink = str;
    }

    public BizAccountInfo(Parcel parcel) {
        this.androidDownloadAppLink = parcel.readString();
        this.iosDownloadAppLink = parcel.readString();
    }
}
