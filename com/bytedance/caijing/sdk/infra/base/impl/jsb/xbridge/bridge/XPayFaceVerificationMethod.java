package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginJSBHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayFaceVerificationMethod extends IXPayBaseMethod {
    public final String h = "ttcjpay.faceVerification";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, final IXPayBaseMethod.AnonymousClass2 callback) {
        IPluginJSBHelper jSBHelper;
        IJSBMethod xjsb;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
        if (plugInContainerService != null && (jSBHelper = plugInContainerService.getJSBHelper()) != null && (xjsb = jSBHelper.getXJSB(this.h)) != null) {
            xjsb.handle(context, params, new IJSBCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFaceVerificationMethod$callNative$1
                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                public final void onStart(IJSBMethod iJSBMethod) {
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                public final void onSuccess(JSONObject result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    HashMap map = new HashMap();
                    map.put("data", result);
                    callback.success(map);
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                public final void onFailed(String errorMsg, JSONObject result) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    Intrinsics.checkNotNullParameter(result, "result");
                    HashMap map = new HashMap();
                    map.put("data", result);
                    callback.fail(map);
                }
            });
        }
    }
}
