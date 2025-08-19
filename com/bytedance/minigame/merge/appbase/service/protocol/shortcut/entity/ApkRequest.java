package com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;

/* loaded from: classes3.dex */
public class ApkRequest {
    public String mAppId;
    public String mDownloadUrl;
    public String mPackageName;
    public int mRequestCaller;
    public String mVersionName;
    public int mVersionCode = -1;
    public String mHostAid = HostAppInfoUtil.getHostInfo().getAppId();

    public String getAppId() {
        return this.mAppId;
    }

    public String getDownloadUrl() {
        return this.mDownloadUrl;
    }

    public String getHostAid() {
        return this.mHostAid;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public int getRequestCaller() {
        return this.mRequestCaller;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public void setDownloadUrl(String str) {
        this.mDownloadUrl = str;
    }

    public void setVersionCode(int i) {
        this.mVersionCode = i;
    }

    public void setVersionName(String str) {
        this.mVersionName = str;
    }

    public static String generateApplicationId(String str) {
        return String.format("com.bytedance.%s.miniapk", str);
    }

    public void copy(ApkRequest apkRequest) {
        if (apkRequest == null) {
            return;
        }
        this.mVersionCode = apkRequest.mVersionCode;
        this.mDownloadUrl = apkRequest.mDownloadUrl;
        this.mVersionName = apkRequest.mVersionName;
    }

    public String toGetVersionUrlString(String str) {
        if (!TextUtils.isEmpty(this.mAppId) && !TextUtils.isEmpty(this.mHostAid) && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?app_id=");
            sb.append(this.mAppId);
            sb.append("&host_id=");
            sb.append(this.mHostAid);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public String toGetLinkUrlString(String str) {
        if (!TextUtils.isEmpty(this.mAppId) && !TextUtils.isEmpty(this.mHostAid) && !TextUtils.isEmpty(this.mVersionName) && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?host_id=");
            sb.append(this.mHostAid);
            sb.append("&app_id=");
            sb.append(this.mAppId);
            sb.append("&version=");
            sb.append(this.mVersionName);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public ApkRequest(String str, int i) {
        this.mAppId = str;
        this.mRequestCaller = i;
        this.mPackageName = generateApplicationId(this.mAppId);
    }
}
