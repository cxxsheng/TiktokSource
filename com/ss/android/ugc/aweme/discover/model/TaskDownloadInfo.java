package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes30.dex */
public final class TaskDownloadInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskDownloadInfo> CREATOR = new C445510HSg(TaskDownloadInfo.class);

    @SerializedName("android_download_url")
    public String android_download_url;

    @SerializedName("android_pkg_name")
    public String android_pkg_name;

    @SerializedName(Constants.APP_ID)
    public String app_id;

    @SerializedName("desc")
    public String desc;

    @SerializedName("developer_name")
    public String developer_name;

    @SerializedName("guide_text")
    public String guide_text;

    @SerializedName("icon")
    public String icon;

    @SerializedName("name")
    public String name;

    @SerializedName("permission_url")
    public String permission_url;

    @SerializedName("policy_url")
    public String policy_url;

    @SerializedName("show_picture")
    public List<String> show_picture;

    @SerializedName("size")
    public String size;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("version_name")
    public String version_name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.icon);
        parcel.writeStringList(this.tags);
        parcel.writeString(this.desc);
        parcel.writeString(this.android_download_url);
        parcel.writeString(this.android_pkg_name);
        parcel.writeString(this.version_name);
        parcel.writeString(this.size);
        parcel.writeString(this.developer_name);
        parcel.writeString(this.app_id);
        parcel.writeString(this.guide_text);
        parcel.writeStringList(this.show_picture);
        parcel.writeString(this.policy_url);
        parcel.writeString(this.permission_url);
    }

    public TaskDownloadInfo() {
    }

    public final String getAndroid_download_url() {
        return this.android_download_url;
    }

    public final String getAndroid_pkg_name() {
        return this.android_pkg_name;
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDeveloper_name() {
        return this.developer_name;
    }

    public final String getGuide_text() {
        return this.guide_text;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPermission_url() {
        return this.permission_url;
    }

    public final String getPolicy_url() {
        return this.policy_url;
    }

    public final List<String> getShow_picture() {
        return this.show_picture;
    }

    public final String getSize() {
        return this.size;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getVersion_name() {
        return this.version_name;
    }

    public final void setAndroid_download_url(String str) {
        this.android_download_url = str;
    }

    public final void setAndroid_pkg_name(String str) {
        this.android_pkg_name = str;
    }

    public final void setApp_id(String str) {
        this.app_id = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDeveloper_name(String str) {
        this.developer_name = str;
    }

    public final void setGuide_text(String str) {
        this.guide_text = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPermission_url(String str) {
        this.permission_url = str;
    }

    public final void setPolicy_url(String str) {
        this.policy_url = str;
    }

    public final void setShow_picture(List<String> list) {
        this.show_picture = list;
    }

    public final void setSize(String str) {
        this.size = str;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setVersion_name(String str) {
        this.version_name = str;
    }

    public TaskDownloadInfo(Parcel parcel) {
        this.name = parcel.readString();
        this.icon = parcel.readString();
        this.tags = parcel.createStringArrayList();
        this.desc = parcel.readString();
        this.android_download_url = parcel.readString();
        this.android_pkg_name = parcel.readString();
        this.version_name = parcel.readString();
        this.size = parcel.readString();
        this.developer_name = parcel.readString();
        this.app_id = parcel.readString();
        this.guide_text = parcel.readString();
        this.show_picture = parcel.createStringArrayList();
        this.policy_url = parcel.readString();
        this.permission_url = parcel.readString();
    }
}
