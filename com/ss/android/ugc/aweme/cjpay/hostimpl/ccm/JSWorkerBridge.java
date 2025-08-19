package com.ss.android.ugc.aweme.cjpay.hostimpl.ccm;

import android.content.Context;
import com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridge;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class JSWorkerBridge extends JSModule implements IJavaScriptBridge {
    public IJavaScriptBridge callback;
    public final Object param;

    public final Object getParam() {
        return this.param;
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridgeCallback
    @JSMethod
    public void callbackResult(int i, String str) {
        this.callback.callbackResult(i, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSWorkerBridge(Context context, Object param) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridge");
        this.callback = (IJavaScriptBridge) param;
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridge
    @JSMethod
    public String invoke(String method, String param) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        return this.callback.invoke(method, param);
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridgeCallback
    @JSMethod
    public void callbackError(int i, int i2, String str) {
        this.callback.callbackError(i, i2, str);
    }
}
