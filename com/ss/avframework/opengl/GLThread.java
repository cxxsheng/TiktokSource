package com.ss.avframework.opengl;

import O.O;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;

/* loaded from: classes8.dex */
public class GLThread extends SafeHandlerThread {
    public CallbackRunnable _d_p;

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_ss_avframework_opengl_GLThread_fork_by_async_onLooperPrepared();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public void com_ss_avframework_opengl_GLThread_fork_by_async_onLooperPrepared() throws InterruptedException {
        GLThreadManager gLThreadManager = GLThreadManager.get();
        if (gLThreadManager != null) {
            gLThreadManager.addRef();
        }
        if (GlUtil.nativeAttachThreadToOpenGl()) {
            AVLog.ioi("GLThread", O.C("gl thread(", getName(), ") is attached to opengl ..."));
            return;
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ope44.glt", "com_ss_avframework_opengl_GLThread_fork_by_async_onLooperPrepared", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        throw new AndroidRuntimeException("OpenGl thread created failed.");
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        GLTracer.traceStack();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gl thread(");
        sb.append(getName());
        sb.append(") is runing ...");
        AVLog.ioi("GLThread", StringBuilderCache.release(sb));
        super.run();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("gl thread(");
        sb2.append(getName());
        sb2.append(") is exit ...");
        AVLog.ioi("GLThread", StringBuilderCache.release(sb2));
        GlUtil.nativeDetachThreadToOpenGl();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("gl thread(");
        sb3.append(getName());
        sb3.append(") is exit done");
        AVLog.ioi("GLThread", StringBuilderCache.release(sb3));
        GLThreadManager gLThreadManager = GLThreadManager.get();
        if (gLThreadManager != null) {
            gLThreadManager.decrementRef();
        }
        GLTracer.removeTraceStack();
    }

    public GLThread(String str) {
        super(str);
    }
}
