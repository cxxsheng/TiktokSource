package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginJSBHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayDYPayMethod extends IXPayBaseMethod {
    public final String h = "ttcjpay.dypay";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        String url;
        IPluginJSBHelper jSBHelper;
        IJSBMethod xjsb;
        IBulletHelper iBulletHelperLIZIZ;
        CallContext callContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Unit unit = null;
        try {
            try {
                iBulletHelperLIZIZ = LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa1", "gcur1pagur", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (iBulletHelperLIZIZ == null || (url = iBulletHelperLIZIZ.getCurPageUrl()) == null) {
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (callContext = (CallContext) contextProviderFactory.provideInstance(CallContext.class)) != null) {
                    url = callContext.getUrl();
                    if (url == null) {
                        url = "";
                    }
                } else {
                    url = "";
                }
            }
            JSONObject jSONObjectPut = params.put("cur_page_url", url);
            PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
            if (plugInContainerService != null && (jSBHelper = plugInContainerService.getJSBHelper()) != null && (xjsb = jSBHelper.getXJSB(this.h)) != null) {
                Intrinsics.checkNotNull(jSONObjectPut);
                xjsb.handle(context, jSONObjectPut, LIZJ(callback, false));
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa1", "calnat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
