package com.tt.miniapp.jsbridge;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsThread extends TransmitThread {
    public CallbackRunnable _d_p;
    public final JsThreadCallback setupCallback;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_tt_miniapp_jsbridge_JsThread_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public void com_tt_miniapp_jsbridge_JsThread_fork_by_async_run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        try {
            UnisusIniter.LIZIZ();
            JsEngine jsEngine = new JsEngine();
            this.setupCallback.setup(jsEngine);
            Looper.loop();
            this.setupCallback.cleanup();
            jsEngine.dispose();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jst", "com_tt_miniapp_jsbridge_JsThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
            this.setupCallback.createJsEngineFailed(e);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.j.jst", "com_tt_miniapp_jsbridge_JsThread_fork_by_async_run", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            this.setupCallback.createJsEngineFailed(e2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsThread(String name, JsThreadCallback setupCallback) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
        this.setupCallback = setupCallback;
    }
}
