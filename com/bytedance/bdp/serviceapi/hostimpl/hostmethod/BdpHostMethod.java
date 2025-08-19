package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class BdpHostMethod {
    public String mMethodName;

    public String getMethodName() {
        return this.mMethodName;
    }

    public BdpHostMethodResult buildOk() {
        return BdpHostMethodResult.Builder.createOk().build();
    }

    public BdpHostMethodResult buildOverrideCallAsync() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMethodName());
        sb.append(" can not called by callHostMethod, must override callAsync()");
        return buildFail(StringBuilderCache.release(sb));
    }

    public BdpHostMethodResult buildOverrideCallSync() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMethodName());
        sb.append(" can not called by callHostMethodSync, must override callSync()");
        return buildFail(StringBuilderCache.release(sb));
    }

    public BdpHostMethod(String str) {
        this.mMethodName = str;
    }

    public BdpHostMethodResult callSync(BdpHostMethodParams bdpHostMethodParams) {
        return buildOverrideCallSync();
    }

    public BdpHostMethodResult buildFail(String str) {
        return BdpHostMethodResult.Builder.createFail(str).build();
    }

    public BdpHostMethodResult buildOk(JSONObject jSONObject) {
        return BdpHostMethodResult.Builder.createOk(jSONObject).build();
    }

    public void callAsync(BdpHostMethodParams bdpHostMethodParams, BdpHostMethodCallback bdpHostMethodCallback) {
        bdpHostMethodCallback.onResponse(buildOverrideCallAsync());
    }

    public BdpHostMethodResult buildFail(String str, JSONObject jSONObject) {
        return BdpHostMethodResult.Builder.createFail(str, jSONObject).build();
    }
}
