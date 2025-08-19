package com.bytedance.observer;

import X.C1285860jSP;
import X.C1285900jST;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes21.dex */
public class ObserverWrapper extends C1285900jST implements Looper.Observer {
    public Looper.Observer mOriginObserver;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
        } else {
            throw new IllegalStateException("load class error");
        }
    }

    public Object messageDispatchStarting() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        if (C1285860jSP.LIZJ != null) {
            Looper.Observer observer = this.mOriginObserver;
            if (observer != null) {
                objInvoke = observer.messageDispatchStarting();
            } else {
                try {
                    objInvoke = C1285860jSP.LIZLLL.invoke(C1285860jSP.LIZJ, new Object[0]);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ob.ObserverWrapper", "messageDispatchStarting", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (InvocationTargetException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ob.ObserverWrapper", "messageDispatchStarting", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        } else {
            objInvoke = null;
        }
        if (C1285860jSP.LJI == ThreadMethodProxy.currentThread()) {
            messageDispatchStarting(">>>>> Dispatching to Handler (com.bytedance.apm.block.LooperObserverMonitor) {57c1969} com.bytedance.apm.block.LooperObserverMonitor@5caffee: 0");
        }
        return objInvoke;
    }

    @Override // X.C1285900jST
    public void setup(Object obj) {
        if (obj != null && (obj instanceof Looper.Observer)) {
            this.mOriginObserver = (Looper.Observer) obj;
        }
    }

    public void messageDispatched(Object obj, Message message) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (C1285860jSP.LIZJ != null) {
            Looper.Observer observer = this.mOriginObserver;
            if (observer != null) {
                observer.messageDispatched(obj, message);
            } else {
                try {
                    C1285860jSP.LJ.invoke(C1285860jSP.LIZJ, obj, message);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ob.ObserverWrapper", "messageDispatched", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (InvocationTargetException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ob.ObserverWrapper", "messageDispatched", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        if (C1285860jSP.LJI == ThreadMethodProxy.currentThread()) {
            messageDispatched("<<<<< Finished to Handler (com.bytedance.apm.block.LooperObserverMonitor) {57c1969} com.bytedance.apm.block.LooperObserverMonitor@5caffee", message);
        }
    }

    public void dispatchingThrewException(Object obj, Message message, Exception exc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (C1285860jSP.LIZJ != null) {
            Looper.Observer observer = this.mOriginObserver;
            if (observer != null) {
                observer.dispatchingThrewException(obj, message, exc);
                return;
            }
            try {
                C1285860jSP.LJFF.invoke(C1285860jSP.LIZJ, obj, message, exc);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ob.ObserverWrapper", "dispatchingThrewException", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ob.ObserverWrapper", "dispatchingThrewException", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
