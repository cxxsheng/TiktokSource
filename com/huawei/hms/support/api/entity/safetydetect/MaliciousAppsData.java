package com.huawei.hms.support.api.entity.safetydetect;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class MaliciousAppsData {
    public int apkCategory;
    public String apkPackageName;
    public String apkSha256;

    public MaliciousAppsData(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.apkPackageName = jSONObject.optString("apkPackageName");
        this.apkCategory = jSONObject.optInt("apkCategory");
        this.apkSha256 = jSONObject.optString("apkSha256");
    }

    public int getApkCategory() {
        return this.apkCategory;
    }

    public String getApkPackageName() {
        return this.apkPackageName;
    }

    public String getApkSha256() {
        return this.apkSha256;
    }

    public void setApkCategory(int i) {
        this.apkCategory = i;
    }

    public void setApkPackageName(String str) {
        this.apkPackageName = str;
    }

    public void setApkSha256(String str) {
        this.apkSha256 = str;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaliciousAppsData{apkPackageName='");
        sb.append(this.apkPackageName);
        sb.append('\'');
        sb.append(", apkCategory=");
        sb.append(this.apkCategory);
        sb.append(", apkSha256='");
        sb.append(this.apkSha256);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
