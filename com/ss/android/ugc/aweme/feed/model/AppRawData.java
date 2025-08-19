package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppRawData implements Serializable, Parcelable {
    public static final Parcelable.Creator<AppRawData> CREATOR = new C445510HSg(AppRawData.class);

    @SerializedName("download_mode")
    public final int downloadMode;

    @SerializedName("download_url")
    public final String downloadUrl;

    @SerializedName("event_tag")
    public final String eventTag;

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_ad")
    public final int isAd;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("name")
    public final String name;

    @SerializedName("pkg_name")
    public final String pkgName;

    @SerializedName("quick_app_url")
    public final String quickAppUrl;

    public final AppRawData copy(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, int i2) {
        return new AppRawData(str, str2, str3, str4, str5, str6, i, str7, str8, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppRawData)) {
            return false;
        }
        AppRawData appRawData = (AppRawData) obj;
        return Intrinsics.areEqual(this.id, appRawData.id) && Intrinsics.areEqual(this.name, appRawData.name) && Intrinsics.areEqual(this.pkgName, appRawData.pkgName) && Intrinsics.areEqual(this.downloadUrl, appRawData.downloadUrl) && Intrinsics.areEqual(this.eventTag, appRawData.eventTag) && Intrinsics.areEqual(this.groupId, appRawData.groupId) && this.isAd == appRawData.isAd && Intrinsics.areEqual(this.logExtra, appRawData.logExtra) && Intrinsics.areEqual(this.quickAppUrl, appRawData.quickAppUrl) && this.downloadMode == appRawData.downloadMode;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pkgName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.downloadUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.eventTag;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupId;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.isAd) * 31;
        String str7 = this.logExtra;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.quickAppUrl;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.downloadMode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppRawData(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", pkgName=");
        sb.append(this.pkgName);
        sb.append(", downloadUrl=");
        sb.append(this.downloadUrl);
        sb.append(", eventTag=");
        sb.append(this.eventTag);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", isAd=");
        sb.append(this.isAd);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", quickAppUrl=");
        sb.append(this.quickAppUrl);
        sb.append(", downloadMode=");
        sb.append(this.downloadMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.pkgName);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.eventTag);
        parcel.writeString(this.groupId);
        parcel.writeInt(this.isAd);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.quickAppUrl);
        parcel.writeInt(this.downloadMode);
    }

    public final int getDownloadMode() {
        return this.downloadMode;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getEventTag() {
        return this.eventTag;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final String getQuickAppUrl() {
        return this.quickAppUrl;
    }

    public final int isAd() {
        return this.isAd;
    }

    public AppRawData() {
        this(null, null, null, null, null, null, 0, null, null, 0);
    }

    public AppRawData(Parcel parcel) {
        this(null, null, null, null, null, null, 0, null, null, 0);
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.pkgName = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.eventTag = parcel.readString();
        this.groupId = parcel.readString();
        this.isAd = parcel.readInt();
        this.logExtra = parcel.readString();
        this.quickAppUrl = parcel.readString();
        this.downloadMode = parcel.readInt();
    }

    public AppRawData(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, int i2) {
        this.id = str;
        this.name = str2;
        this.pkgName = str3;
        this.downloadUrl = str4;
        this.eventTag = str5;
        this.groupId = str6;
        this.isAd = i;
        this.logExtra = str7;
        this.quickAppUrl = str8;
        this.downloadMode = i2;
    }
}
