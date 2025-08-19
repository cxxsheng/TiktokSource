package com.bytedance.common.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MethodCallRecord extends BaseJson {
    public String args;
    public String id;
    public List listArgs;
    public String methodName;
    public String originProcessSuffix;
    public String targetProcessSuffix;

    public String getArgs() {
        return this.args;
    }

    public String getId() {
        return this.id;
    }

    public List getListArgs() {
        return this.listArgs;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public String getOriginProcessSuffix() {
        return this.originProcessSuffix;
    }

    public String getTargetProcessSuffix() {
        return this.targetProcessSuffix;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MethodCallRecord{originProcessSuffix='");
        sb.append(this.originProcessSuffix);
        sb.append('\'');
        sb.append(", targetProcessSuffix='");
        sb.append(this.targetProcessSuffix);
        sb.append('\'');
        sb.append(", methodName='");
        sb.append(this.methodName);
        sb.append('\'');
        sb.append(", args='");
        sb.append(this.args);
        sb.append('\'');
        sb.append(", id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MethodCallRecord setArgs(String str) {
        this.args = str;
        return this;
    }

    public MethodCallRecord setId(String str) {
        this.id = str;
        return this;
    }

    public MethodCallRecord setListArgs(List list) {
        this.listArgs = list;
        return this;
    }

    public MethodCallRecord setMethodName(String str) {
        this.methodName = str;
        return this;
    }

    public MethodCallRecord setOriginProcessSuffix(String str) {
        this.originProcessSuffix = str;
        return this;
    }

    public MethodCallRecord setTargetProcessSuffix(String str) {
        this.targetProcessSuffix = str;
        return this;
    }

    public MethodCallRecord(String str, String str2, String str3, List list) throws JSONException {
        this.originProcessSuffix = str;
        this.targetProcessSuffix = str2;
        this.methodName = str3;
        this.listArgs = list;
        if (list == null) {
            this.args = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            add(jSONObject, StringBuilderCache.release(sb), list.get(i).toString());
        }
        this.args = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public MethodCallRecord(String str, String str2, String str3, String str4, String str5) {
        this.originProcessSuffix = str;
        this.targetProcessSuffix = str2;
        this.methodName = str3;
        this.args = str4;
        this.id = str5;
        if (!TextUtils.isEmpty(str4)) {
            try {
                JSONObject jSONObject = new JSONObject(str4);
                int length = jSONObject.length();
                this.listArgs = new ArrayList();
                for (int i = 0; i < length; i++) {
                    this.listArgs.add(JSONObjectProtectorUtils.getString(jSONObject, i + ""));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.mo.MethodCallRecord", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
