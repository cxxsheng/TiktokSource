package com.lynx.animax.util;

import X.C1783390wOs;
import X.InterfaceC1783400wOt;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes30.dex */
public class AnimaX {
    public static volatile AnimaX LJFF;
    public volatile boolean LIZ;
    public InterfaceC1783400wOt LIZIZ;
    public Context LIZJ;
    public volatile boolean LIZLLL;
    public final CountDownLatch LJ = new CountDownLatch(1);

    private native void nativeMarkMainThread();

    private native void nativeRegisterLogger(long j);

    public static AnimaX LIZJ() {
        if (LJFF == null) {
            synchronized (AnimaX.class) {
                if (LJFF == null) {
                    LJFF = new AnimaX();
                }
            }
        }
        return LJFF;
    }

    public final void LJ() {
        if (this.LIZLLL) {
            return;
        }
        nativeMarkMainThread();
        this.LIZLLL = true;
        this.LJ.countDown();
        AnimaXLog.LIZIZ("AnimaX", "Main thread marked.");
    }

    public static long LIZ() {
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("getALogSimpleWriteFuncAddr", new Class[0]), null, new Object[0])).longValue();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No ALog found in the host [ ");
            sb.append(e.getMessage());
            sb.append(" ]");
            AnimaXLog.LIZ("AnimaX", StringBuilderCache.release(sb));
            return 0L;
        }
    }

    public final boolean LIZLLL() {
        try {
            InterfaceC1783400wOt interfaceC1783400wOt = this.LIZIZ;
            if (interfaceC1783400wOt != null) {
                ((C1783390wOs) interfaceC1783400wOt).LIZ.loadLibrary("animax");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Native library load ");
                sb.append("animax");
                sb.append(" success with native library loader");
                AnimaXLog.LIZIZ("AnimaX", StringBuilderCache.release(sb));
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("animax");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Native library load ");
            sb2.append("animax");
            sb2.append(" success with System.loadLibrary");
            AnimaXLog.LIZIZ("AnimaX", StringBuilderCache.release(sb2));
            return true;
        } catch (UnsatisfiedLinkError e) {
            if (this.LIZIZ == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Native library load ");
                sb3.append("animax");
                sb3.append(" from system with error message ");
                sb3.append(e.getMessage());
                AnimaXLog.LIZ("AnimaX", StringBuilderCache.release(sb3));
                return false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Native Library load from ");
            sb4.append(this.LIZIZ.getClass().getName());
            sb4.append(" with error message ");
            sb4.append(e.getMessage());
            AnimaXLog.LIZ("AnimaX", StringBuilderCache.release(sb4));
            return false;
        }
    }

    public final void LIZIZ(C1783390wOs c1783390wOs) {
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    this.LIZIZ = c1783390wOs;
                    if (!LIZLLL()) {
                        AnimaXLog.LIZ("AnimaX", "AnimaX failed to load libanimax.so");
                    } else {
                        nativeRegisterLogger(LIZ());
                        this.LIZ = true;
                    }
                }
            }
        }
        if (!this.LIZLLL && this.LIZ && !this.LIZLLL) {
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                LJ();
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AnimaX_postMarkMainThread");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0wOr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            });
        }
    }
}
