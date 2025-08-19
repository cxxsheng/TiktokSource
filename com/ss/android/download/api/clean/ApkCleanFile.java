package com.ss.android.download.api.clean;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class ApkCleanFile extends CleanFolder {
    public ApkInfo mApkInfo;

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile
    public String getClassifyType() {
        return "apk_clean_file";
    }

    public ApkInfo getApkInfo() {
        return this.mApkInfo;
    }

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public JSONObject toJson() {
        return super.toJson();
    }

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.BaseCleanItem
    public String getName() {
        ApkInfo apkInfo = this.mApkInfo;
        if (apkInfo != null && !TextUtils.isEmpty(apkInfo.getAppName())) {
            return this.mApkInfo.getAppName();
        }
        return super.getName();
    }

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile, com.ss.android.download.api.clean.BaseCleanItem, com.ss.android.download.api.clean.IJsonable
    public void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
    }

    public void setApkInfo(ApkInfo apkInfo) {
        this.mApkInfo = apkInfo;
    }
}
