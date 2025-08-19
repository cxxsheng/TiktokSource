package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RequestHeader implements IMessageEntity {

    @Packed
    public int apiLevel;

    @Packed
    public String api_name;

    @Packed
    public int kitSdkVersion;
    public Parcelable parcelable;

    @Packed
    public String pkg_name;

    @Packed
    public String session_id;

    @Packed
    public String srv_name;

    @Packed
    public String transaction_id;

    @Packed
    public String app_id = "";

    @Packed
    public String version = "4.0";

    @Packed
    public int sdk_version = 60400302;

    public int getApiLevel() {
        return this.apiLevel;
    }

    public String getApiName() {
        return this.api_name;
    }

    public String getAppID() {
        return this.app_id;
    }

    public int getKitSdkVersion() {
        return this.kitSdkVersion;
    }

    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getPkgName() {
        return this.pkg_name;
    }

    public int getSdkVersion() {
        return this.sdk_version;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public String getSrvName() {
        return this.srv_name;
    }

    public String getTransactionId() {
        return this.transaction_id;
    }

    public String getVersion() {
        return this.version;
    }

    public String getActualAppID() {
        if (TextUtils.isEmpty(this.app_id)) {
            return "";
        }
        String[] strArrSplit = this.app_id.split("\\|");
        if (strArrSplit.length == 0) {
            return "";
        }
        if (strArrSplit.length == 1) {
            return strArrSplit[0];
        }
        return strArrSplit[1];
    }

    public String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.version);
            jSONObject.put("srv_name", this.srv_name);
            jSONObject.put("api_name", this.api_name);
            jSONObject.put(Constants.APP_ID, this.app_id);
            jSONObject.put("pkg_name", this.pkg_name);
            jSONObject.put("sdk_version", this.sdk_version);
            jSONObject.put("kitSdkVersion", this.kitSdkVersion);
            jSONObject.put("apiLevel", this.apiLevel);
            if (!TextUtils.isEmpty(this.session_id)) {
                jSONObject.put("session_id", this.session_id);
            }
            jSONObject.put("transaction_id", this.transaction_id);
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("RequestHeader", StringBuilderCache.release(sb));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api_name:");
        sb.append(this.api_name);
        sb.append(", app_id:");
        sb.append(this.app_id);
        sb.append(", pkg_name:");
        sb.append(this.pkg_name);
        sb.append(", sdk_version:");
        sb.append(this.sdk_version);
        sb.append(", session_id:*, transaction_id:");
        sb.append(this.transaction_id);
        sb.append(", kitSdkVersion:");
        sb.append(this.kitSdkVersion);
        sb.append(", apiLevel:");
        sb.append(this.apiLevel);
        return StringBuilderCache.release(sb);
    }

    public void setApiLevel(int i) {
        this.apiLevel = i;
    }

    public void setApiName(String str) {
        this.api_name = str;
    }

    public void setAppID(String str) {
        this.app_id = str;
    }

    public void setKitSdkVersion(int i) {
        this.kitSdkVersion = i;
    }

    public void setParcelable(Parcelable parcelable) {
        this.parcelable = parcelable;
    }

    public void setPkgName(String str) {
        this.pkg_name = str;
    }

    public void setSdkVersion(int i) {
        this.sdk_version = i;
    }

    public void setSessionId(String str) {
        this.session_id = str;
    }

    public void setSrvName(String str) {
        this.srv_name = str;
    }

    public void setTransactionId(String str) {
        this.transaction_id = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public boolean fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.version = JsonUtil.getStringValue(jSONObject, "version");
            this.srv_name = JsonUtil.getStringValue(jSONObject, "srv_name");
            this.api_name = JsonUtil.getStringValue(jSONObject, "api_name");
            this.app_id = JsonUtil.getStringValue(jSONObject, Constants.APP_ID);
            this.pkg_name = JsonUtil.getStringValue(jSONObject, "pkg_name");
            this.sdk_version = JsonUtil.getIntValue(jSONObject, "sdk_version");
            this.kitSdkVersion = JsonUtil.getIntValue(jSONObject, "kitSdkVersion");
            this.apiLevel = JsonUtil.getIntValue(jSONObject, "apiLevel");
            this.session_id = JsonUtil.getStringValue(jSONObject, "session_id");
            this.transaction_id = JsonUtil.getStringValue(jSONObject, "transaction_id");
            return true;
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("RequestHeader", StringBuilderCache.release(sb));
            return false;
        }
    }
}
