package com.bytedance.bdp.app.interactgame.biz.jsruntime;

import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractJsRuntimeService extends JsRuntimeService {
    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public Chain<JsRuntime> loadJsRuntime() {
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        if (getHasInit() && !getAppContext().isDestroyed()) {
            throw new IllegalStateException("interact js runtime not init");
        }
        return Chain.Companion.create().map(new ALambdaS948S0100000_11(this, 41));
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        JsRuntime v;
        super.onDestroy();
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null && (v = value.getV()) != null) {
            Chain<Throwable> chainDestroySonicApp = ((SonicRenderService) getAppContext().getService(SonicRenderService.class)).destroySonicApp();
            chainDestroySonicApp.trace("#InteractGame-JsRuntime release");
            chainDestroySonicApp.map(new ALambdaS948S0100000_11(v, 42)).start();
            return;
        }
        logInfo(getTAG(), "#InteractGame-JsRuntime destroy jsc is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractJsRuntimeService(InteractGameContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
