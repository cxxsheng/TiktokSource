package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DownloadInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DownloadInfo> CREATOR = new C445510HSg(DownloadInfo.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("continue_title")
    public final String continueTitle;

    @SerializedName("install_title")
    public final String installTitle;

    @SerializedName("open_app_title")
    public final String openAppTitle;

    @SerializedName("restart_title")
    public final String restartTitle;

    @SerializedName("start_title")
    public final String startTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final DownloadInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new DownloadInfo(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadInfo)) {
            return false;
        }
        DownloadInfo downloadInfo = (DownloadInfo) obj;
        return Intrinsics.areEqual(this.title, downloadInfo.title) && Intrinsics.areEqual(this.startTitle, downloadInfo.startTitle) && Intrinsics.areEqual(this.continueTitle, downloadInfo.continueTitle) && Intrinsics.areEqual(this.restartTitle, downloadInfo.restartTitle) && Intrinsics.areEqual(this.installTitle, downloadInfo.installTitle) && Intrinsics.areEqual(this.openAppTitle, downloadInfo.openAppTitle) && Intrinsics.areEqual(this.backgroundColor, downloadInfo.backgroundColor);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.continueTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.restartTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.installTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.openAppTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.backgroundColor;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo(title=");
        sb.append(this.title);
        sb.append(", startTitle=");
        sb.append(this.startTitle);
        sb.append(", continueTitle=");
        sb.append(this.continueTitle);
        sb.append(", restartTitle=");
        sb.append(this.restartTitle);
        sb.append(", installTitle=");
        sb.append(this.installTitle);
        sb.append(", openAppTitle=");
        sb.append(this.openAppTitle);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.startTitle);
        parcel.writeString(this.continueTitle);
        parcel.writeString(this.restartTitle);
        parcel.writeString(this.installTitle);
        parcel.writeString(this.openAppTitle);
        parcel.writeString(this.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getContinueTitle() {
        return this.continueTitle;
    }

    public final String getInstallTitle() {
        return this.installTitle;
    }

    public final String getOpenAppTitle() {
        return this.openAppTitle;
    }

    public final String getRestartTitle() {
        return this.restartTitle;
    }

    public final String getStartTitle() {
        return this.startTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public DownloadInfo() {
        this(null, null, null, null, null, null, null);
    }

    public DownloadInfo(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        this.title = parcel.readString();
        this.startTitle = parcel.readString();
        this.continueTitle = parcel.readString();
        this.restartTitle = parcel.readString();
        this.installTitle = parcel.readString();
        this.openAppTitle = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public DownloadInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.title = str;
        this.startTitle = str2;
        this.continueTitle = str3;
        this.restartTitle = str4;
        this.installTitle = str5;
        this.openAppTitle = str6;
        this.backgroundColor = str7;
    }
}
