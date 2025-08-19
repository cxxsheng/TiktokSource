package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class FollowerDetail implements Serializable, Parcelable {

    @SerializedName("app_name")
    public String appName;

    @SerializedName("apple_id")
    public String appleId;

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("fans_count")
    public int fansCount;

    @SerializedName("icon")
    public String icon;

    @SerializedName("name")
    public String name;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName;
    public static final Parcelable.Creator<FollowerDetail> CREATOR = new C445510HSg(FollowerDetail.class);
    public static final ProtoAdapter<FollowerDetail> ADAPTER = new ProtobufFollowersDetailV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.icon);
        parcel.writeInt(this.fansCount);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.appleId);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.packageName);
        parcel.writeString(this.appName);
    }

    public FollowerDetail() {
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppleId() {
        return this.appleId;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public int getFansCount() {
        return this.fansCount;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getName() {
        return this.name;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppleId(String str) {
        this.appleId = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFansCount(int i) {
        this.fansCount = i;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public FollowerDetail(Parcel parcel) {
        this.name = parcel.readString();
        this.icon = parcel.readString();
        this.fansCount = parcel.readInt();
        this.openUrl = parcel.readString();
        this.appleId = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.packageName = parcel.readString();
        this.appName = parcel.readString();
    }
}
