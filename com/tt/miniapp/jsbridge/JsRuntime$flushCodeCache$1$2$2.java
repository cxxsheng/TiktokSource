package com.tt.miniapp.jsbridge;

import com.he.jsbinding.JsEngine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsRuntime$flushCodeCache$1$2$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JsRuntime this$0;

    public JsRuntime$flushCodeCache$1$2$2(JsRuntime jsRuntime) {
        this.this$0 = jsRuntime;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JsEngine mJsEngine = this.this$0.getMJsEngine();
        Intrinsics.checkNotNull(mJsEngine);
        mJsEngine.flushCodeCache(true);
    }
}
