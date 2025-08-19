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
public class ResponseHeader implements IMessageEntity, ResponseErrorCode {

    @Packed
    public String api_name;

    @Packed
    public String app_id = "";

    @Packed
    public int error_code;

    @Packed
    public String error_reason;
    public Parcelable parcelable;

    @Packed
    public String pkg_name;

    @Packed
    public String resolution;

    @Packed
    public String session_id;

    @Packed
    public String srv_name;

    @Packed
    public int status_code;

    @Packed
    public String transaction_id;

    public String getApiName() {
        return this.api_name;
    }

    public String getAppID() {
        return this.app_id;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getErrorCode() {
        return this.error_code;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getErrorReason() {
        return this.error_reason;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getPkgName() {
        return this.pkg_name;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getResolution() {
        return this.resolution;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public String getSrvName() {
        return this.srv_name;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getStatusCode() {
        return this.status_code;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getTransactionId() {
        return this.transaction_id;
    }

    public ResponseHeader() {
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public boolean hasResolution() {
        if (this.parcelable != null) {
            return true;
        }
        return false;
    }

    public boolean isSuccess() {
        if (this.status_code == 0) {
            return true;
        }
        return false;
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
            jSONObject.put("status_code", this.status_code);
            jSONObject.put("error_code", this.error_code);
            jSONObject.put("error_reason", this.error_reason);
            jSONObject.put("srv_name", this.srv_name);
            jSONObject.put("api_name", this.api_name);
            jSONObject.put(Constants.APP_ID, this.app_id);
            jSONObject.put("pkg_name", this.pkg_name);
            if (!TextUtils.isEmpty(this.session_id)) {
                jSONObject.put("session_id", this.session_id);
            }
            jSONObject.put("transaction_id", this.transaction_id);
            jSONObject.put("resolution", this.resolution);
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("ResponseHeader", StringBuilderCache.release(sb));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_code:");
        sb.append(this.status_code);
        sb.append(", error_code:");
        sb.append(this.error_code);
        sb.append(", api_name:");
        sb.append(this.api_name);
        sb.append(", app_id:");
        sb.append(this.app_id);
        sb.append(", pkg_name:");
        sb.append(this.pkg_name);
        sb.append(", session_id:*, transaction_id:");
        sb.append(this.transaction_id);
        sb.append(", resolution:");
        sb.append(this.resolution);
        return StringBuilderCache.release(sb);
    }

    public void setApiName(String str) {
        this.api_name = str;
    }

    public void setAppID(String str) {
        this.app_id = str;
    }

    public void setErrorCode(int i) {
        this.error_code = i;
    }

    public void setErrorReason(String str) {
        this.error_reason = str;
    }

    public void setParcelable(Parcelable parcelable) {
        this.parcelable = parcelable;
    }

    public void setPkgName(String str) {
        this.pkg_name = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setSessionId(String str) {
        this.session_id = str;
    }

    public void setSrvName(String str) {
        this.srv_name = str;
    }

    public void setStatusCode(int i) {
        this.status_code = i;
    }

    public void setTransactionId(String str) {
        this.transaction_id = str;
    }

    public boolean fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.status_code = JsonUtil.getIntValue(jSONObject, "status_code");
            this.error_code = JsonUtil.getIntValue(jSONObject, "error_code");
            this.error_reason = JsonUtil.getStringValue(jSONObject, "error_reason");
            this.srv_name = JsonUtil.getStringValue(jSONObject, "srv_name");
            this.api_name = JsonUtil.getStringValue(jSONObject, "api_name");
            this.app_id = JsonUtil.getStringValue(jSONObject, Constants.APP_ID);
            this.pkg_name = JsonUtil.getStringValue(jSONObject, "pkg_name");
            this.session_id = JsonUtil.getStringValue(jSONObject, "session_id");
            this.transaction_id = JsonUtil.getStringValue(jSONObject, "transaction_id");
            this.resolution = JsonUtil.getStringValue(jSONObject, "resolution");
            return true;
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("ResponseHeader", StringBuilderCache.release(sb));
            return false;
        }
    }

    public ResponseHeader(int i, int i2, String str) {
        this.status_code = i;
        this.error_code = i2;
        this.error_reason = str;
    }
}
