package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class DownloadComponent implements Serializable, Parcelable {
    public static final Parcelable.Creator<DownloadComponent> CREATOR = new C445510HSg(DownloadComponent.class);

    @SerializedName("link_text")
    public String linkText;

    @SerializedName("android_page_url")
    public String pageUrl;

    @SerializedName("anchor_page_info")
    public TaskDownloadInfo taskDownloadInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.taskDownloadInfo, i);
        parcel.writeString(this.pageUrl);
        parcel.writeString(this.linkText);
    }

    public DownloadComponent() {
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final TaskDownloadInfo getTaskDownloadInfo() {
        return this.taskDownloadInfo;
    }

    public final void setLinkText(String str) {
        this.linkText = str;
    }

    public final void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public final void setTaskDownloadInfo(TaskDownloadInfo taskDownloadInfo) {
        this.taskDownloadInfo = taskDownloadInfo;
    }

    public DownloadComponent(Parcel parcel) {
        this.taskDownloadInfo = (TaskDownloadInfo) parcel.readParcelable(TaskDownloadInfo.class.getClassLoader());
        this.pageUrl = parcel.readString();
        this.linkText = parcel.readString();
    }
}
