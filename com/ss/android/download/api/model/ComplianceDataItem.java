package com.ss.android.download.api.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ComplianceDataItem {
    public String mBizType;
    public String mComplianceDataString;
    public int mDownloadUniform;
    public String mPackageName;
    public JSONObject mTypeJson = new JSONObject();
    public int mAppStorePermit = 0;
    public int mMarketOnlineStatus = 15;
    public String KEY_BIZ_TYPE = "biz_type";
    public String KEY_APPSTORE_PERMIT = "appstore_permit";
    public String KEY_DOWNLOAD_UNIFORM = "download_uniform";
    public String KEY_PACKAGE_NAME = Constants.PACKAGE_NAME;
    public String KEY_MARKET_ONLINE_STATUS = "market_online_status";

    public int getAppStorePermit() {
        return this.mAppStorePermit;
    }

    public String getBizType() {
        return this.mBizType;
    }

    public String getComplianceDataString() {
        return this.mComplianceDataString;
    }

    public int getDownloadUniform() {
        return this.mDownloadUniform;
    }

    public int getMarketOnlineStatus() {
        return this.mMarketOnlineStatus;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public JSONObject getTypeJson() {
        return this.mTypeJson;
    }

    public void setAppStorePermit(int i) {
        this.mAppStorePermit = i;
    }

    public void setMarketOnlineStatus(int i) {
        this.mMarketOnlineStatus = i;
    }

    public static ComplianceDataItem getComplianceDataItem(String str) {
        return new ComplianceDataItem(str);
    }

    public ComplianceDataItem(String str) {
        this.mComplianceDataString = str;
        parseComplianceData(str);
    }

    public void parseComplianceData(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(this.KEY_BIZ_TYPE);
            this.mBizType = strOptString;
            if (!TextUtils.isEmpty(strOptString) && jSONObject.optJSONObject(this.mBizType) != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.mBizType);
                this.mTypeJson = jSONObjectOptJSONObject;
                this.mAppStorePermit = jSONObjectOptJSONObject.optInt(this.KEY_APPSTORE_PERMIT, 0);
                this.mDownloadUniform = this.mTypeJson.optInt(this.KEY_DOWNLOAD_UNIFORM, 0);
                this.mPackageName = this.mTypeJson.optString(this.KEY_PACKAGE_NAME);
                this.mMarketOnlineStatus = this.mTypeJson.optInt(this.KEY_MARKET_ONLINE_STATUS, 15);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.mo.ComplianceDataItem", "parseComplianceData", "org/json/JSONException", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(false, false, e, "parseComplianceData");
        }
    }
}
