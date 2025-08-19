package com.ss.android.ugc.aweme.lancet;

import O.O;
import X.C1899780zQb;
import X.C1899940zQr;
import X.C1901600zTX;
import X.C2337151GTu;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AndroidxEnforceMainThreadAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes32.dex */
public class LifecycleRegistryLancet {
    public static final boolean isDebuggable;
    public static Object lock = new Object();

    public void popParentState() {
        synchronized (lock) {
            Origin.callVoid();
        }
    }

    static {
        boolean z;
        if ((ApplicationHolder.getApplication().getApplicationInfo().flags & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        isDebuggable = z;
    }

    public Lifecycle.State calculateTargetState(LifecycleObserver lifecycleObserver) {
        Lifecycle.State state;
        synchronized (lock) {
            state = (Lifecycle.State) Origin.call();
        }
        return state;
    }

    public void pushParentState(Lifecycle.State state) {
        synchronized (lock) {
            Origin.callVoid();
        }
    }

    public static void clearLifecycle(C1899780zQb<?, ?> c1899780zQb) {
        if (C1901600zTX.LJ() && C1901600zTX.LIZIZ()) {
            C1899940zQr.LIZ.LIZJ(c1899780zQb);
        }
    }

    public static void reportToUserDefineException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" used not in main thread");
        CrashlyticsWrapper.log("LifecycleRegistryLancet", Log.getStackTraceString(new Exception(StringBuilderCache.release(sb))));
    }

    public void moveToState(Lifecycle.State state) {
        Origin.callVoid();
        if (state == Lifecycle.State.DESTROYED) {
            clearLifecycle((C1899780zQb) This.getField("mObserverMap"));
        }
    }

    public static void reportException(String str) {
        try {
            Ensure.ensureNotReachHere(new Exception(O.C("methodName:", str)), "enforceMainThreadIfNeeded");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lif63", "rexc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void addObserver(LifecycleObserver lifecycleObserver) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != Looper.myLooper()) {
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            QmiHandler.setName2(transmitHandler, "LifecycleRegistryLancet_addObserver_mainHandler");
            LifeCycleHookUtils.doAddObserver(transmitHandler, (Lifecycle) This.get(), lifecycleObserver);
            return;
        }
        Origin.callVoid();
    }

    public void ensureExecReady(boolean z) {
        if (This.getField("mHost") != null) {
            Origin.callVoid();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment { +");
        sb.append(This.getField("mParent"));
        sb.append("+ } host has been destroyed");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void enforceMainThreadIfNeeded(String str) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && ((Boolean) AndroidxEnforceMainThreadAB.LIZ.getValue()).booleanValue()) {
            if ("local_test".equals(AppContextManager.INSTANCE.getChannel()) && isDebuggable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Method ");
                sb.append(str);
                sb.append(" must be called on the main thread");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            reportException(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Method ");
            sb2.append(str);
            sb2.append(" must be called on the main thread");
            C2337151GTu.LIZ(Log.getStackTraceString(new Throwable(StringBuilderCache.release(sb2))));
        }
    }
}
