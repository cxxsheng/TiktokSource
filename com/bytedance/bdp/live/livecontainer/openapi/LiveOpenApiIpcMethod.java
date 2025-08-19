package com.bytedance.bdp.live.livecontainer.openapi;

import X.C1095390eVC;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LiveOpenApiIpcMethod extends BdpIpcHostMethod {
    public LiveOpenApiIpcMethod() {
        super("live_open_api");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
    public BdpHostMethodResult callSync(JSONObject jSONObject) {
        BdpHostMethodResult bdpHostMethodResultCallSync = super.callSync(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(bdpHostMethodResultCallSync, "super.callSync(params)");
        return bdpHostMethodResultCallSync;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
    public void callAsync(JSONObject jSONObject, BdpHostMethodCallback bdpHostMethodCallback) {
        String strOptString = jSONObject.optString("appId", null);
        if (strOptString == null) {
            bdpHostMethodCallback.onResponse(buildFail("appId must not null"));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到小程序方法调用消息 appId: ");
        sb.append(strOptString);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        HostMethodManager.INSTANCE.processMethodCall(strOptString, jSONObject, bdpHostMethodCallback);
    }
}
