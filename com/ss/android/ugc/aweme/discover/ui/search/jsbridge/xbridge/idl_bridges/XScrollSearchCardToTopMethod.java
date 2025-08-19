package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC893110Yu2;
import X.C1166420gLl;
import X.InterfaceC893040Ytv;
import X.InterfaceC893140Yu5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class XScrollSearchCardToTopMethod extends AbstractC893110Yu2 implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 751));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
        float fFloatValue;
        InterfaceC893140Yu5 params = (InterfaceC893140Yu5) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            InterfaceC893040Ytv interfaceC893040Ytv = (InterfaceC893040Ytv) this.d.getValue();
            if (interfaceC893040Ytv != null) {
                JSONObject jSONObject = new JSONObject();
                Number offset = params.getOffset();
                if (offset != null) {
                    fFloatValue = offset.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                jSONObject.put("offset", Float.valueOf(fFloatValue));
                jSONObject.put("animation", params.getAnimation());
                jSONObject.put("needCompletionCallback", params.getNeedCompletionCallback());
                jSONObject.put("callback", callback);
                interfaceC893040Ytv.LJIL(XScrollSearchCardToTopMethod.class, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xsc1", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "XScrollSearchCardToTopMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
