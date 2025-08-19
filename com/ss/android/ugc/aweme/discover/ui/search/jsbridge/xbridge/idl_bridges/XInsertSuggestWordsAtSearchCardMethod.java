package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC893790Yv8;
import X.C1166420gLl;
import X.InterfaceC893040Ytv;
import X.InterfaceC893800Yv9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class XInsertSuggestWordsAtSearchCardMethod extends AbstractC893790Yv8 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 748));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
        InterfaceC893800Yv9 params = (InterfaceC893800Yv9) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            InterfaceC893040Ytv interfaceC893040Ytv = (InterfaceC893040Ytv) this.d.getValue();
            if (interfaceC893040Ytv != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, params.getScene());
                jSONObject.put("logExtra", params.getLogExtra());
                jSONObject.put("requestExtra", params.getRequestExtra());
                interfaceC893040Ytv.LJIL(XInsertSuggestWordsAtSearchCardMethod.class, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xin1", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "InsertSuggestWordsAtSearchCardMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
        }
    }
}
