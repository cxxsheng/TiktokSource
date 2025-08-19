package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsbErrorData extends BaseNativeInfo {
    public String bridgeName;
    public String errorActivity;
    public int errorCode;
    public String errorMessage;
    public Map<String, ? extends Object> extra;
    public int isSync;
    public String protocol;

    public final String getBridgeName() {
        return this.bridgeName;
    }

    public final String getErrorActivity() {
        return this.errorActivity;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final int isSync() {
        return this.isSync;
    }

    public JsbErrorData() {
        super("jsbError");
    }

    @Override // com.bytedance.android.monitorV2.base.BaseNativeInfo
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsbErrorData(isSync=");
        sb.append(this.isSync);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMessage=");
        sb.append(this.errorMessage);
        sb.append(", bridgeName=");
        sb.append(this.bridgeName);
        sb.append(", errorActivity=");
        sb.append(this.errorActivity);
        sb.append(", protocol=");
        sb.append(this.protocol);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBridgeName(String str) {
        this.bridgeName = str;
    }

    public final void setErrorActivity(String str) {
        this.errorActivity = str;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setProtocol(String str) {
        this.protocol = str;
    }

    public final void setSync(int i) {
        this.isSync = i;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, "is_sync", this.isSync);
        JsonUtils.safePut(jsonObject, "error_code", this.errorCode);
        JsonUtils.safePut(jsonObject, PushMessageHelper.ERROR_MESSAGE, this.errorMessage);
        JsonUtils.safePut(jsonObject, "bridge_name", this.bridgeName);
        JsonUtils.safePut(jsonObject, "error_activity", this.errorActivity);
        JsonUtils.safePut(jsonObject, "protocol_version", this.protocol);
    }

    public JsbErrorData(int i, int i2, String str, String str2, String str3, String str4) {
        this();
        this.isSync = i;
        this.errorCode = i2;
        this.errorMessage = str;
        this.bridgeName = str2;
        this.errorActivity = str3;
        this.protocol = str4;
    }
}
