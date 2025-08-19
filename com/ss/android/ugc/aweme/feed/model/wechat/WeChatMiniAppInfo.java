package com.ss.android.ugc.aweme.feed.model.wechat;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WeChatMiniAppInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<WeChatMiniAppInfo> CREATOR = new C445510HSg(WeChatMiniAppInfo.class);

    @SerializedName("adv_id")
    public final String advId;
    public long cid;
    public String groupId;
    public String logExtra;
    public String pageUrl;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("site_id")
    public final String siteId;
    public String splashWeChatUrl;
    public String tag;

    @SerializedName("username")
    public String userName;

    @SerializedName("wc_miniapp_sdk")
    public final String wcMiniAppSdkUrl;

    @SerializedName("wc_open_method")
    public int wcOpenMethod;

    @SerializedName("wc_skip_type")
    public final int wcSkipType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.advId);
        parcel.writeString(this.wcMiniAppSdkUrl);
        parcel.writeInt(this.wcSkipType);
        parcel.writeString(this.siteId);
        parcel.writeString(this.userName);
        parcel.writeString(this.path);
        parcel.writeInt(this.wcOpenMethod);
        parcel.writeLong(this.cid);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.pageUrl);
        parcel.writeString(this.groupId);
        parcel.writeString(this.tag);
        parcel.writeString(this.splashWeChatUrl);
    }

    public final String getAdvId() {
        return this.advId;
    }

    public final long getCid() {
        return this.cid;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final String getSplashWeChatUrl() {
        return this.splashWeChatUrl;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getWcMiniAppSdkUrl() {
        return this.wcMiniAppSdkUrl;
    }

    public final int getWcOpenMethod() {
        return this.wcOpenMethod;
    }

    public final int getWcSkipType() {
        return this.wcSkipType;
    }

    public WeChatMiniAppInfo() {
        this.tag = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("advId:");
        sb.append(this.advId);
        sb.append(",wcMiniAppSdkUrl:");
        sb.append(this.wcMiniAppSdkUrl);
        sb.append(",siteId:");
        sb.append(this.siteId);
        sb.append(",path:");
        sb.append(this.path);
        sb.append(",wcOpenMethod:");
        sb.append(this.wcOpenMethod);
        return StringBuilderCache.release(sb);
    }

    public final void setCid(long j) {
        this.cid = j;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setSplashWeChatUrl(String str) {
        this.splashWeChatUrl = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setWcOpenMethod(int i) {
        this.wcOpenMethod = i;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public WeChatMiniAppInfo(Parcel parcel) {
        this.tag = "";
        this.advId = parcel.readString();
        this.wcMiniAppSdkUrl = parcel.readString();
        this.wcSkipType = parcel.readInt();
        this.siteId = parcel.readString();
        this.userName = parcel.readString();
        this.path = parcel.readString();
        this.wcOpenMethod = parcel.readInt();
        this.cid = parcel.readLong();
        this.logExtra = parcel.readString();
        this.pageUrl = parcel.readString();
        this.groupId = parcel.readString();
        this.tag = parcel.readString();
        this.splashWeChatUrl = parcel.readString();
    }
}
