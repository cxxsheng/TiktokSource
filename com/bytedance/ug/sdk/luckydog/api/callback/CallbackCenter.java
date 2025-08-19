package com.bytedance.ug.sdk.luckydog.api.callback;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.CallbackCenter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class CallbackCenter {
    public static final Object LIZ = new Object();
    public static final ConcurrentHashMap<Type, ConcurrentHashMap<Callback, Object>> LIZIZ = new ConcurrentHashMap<>();
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CallbackCenter_<clinit>_MAIN_HANDLER");
        LIZJ = transmitHandler;
    }

    public static <EVENT> void register(Callback<EVENT> callback) {
        LIZIZ(null, callback);
    }

    public static <Event> void LIZ(final Event event) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZJ.post(new Runnable() { // from class: X.0IEQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CallbackCenter.LIZ(event);
                }
            });
            return;
        }
        ConcurrentHashMap<Callback, Object> concurrentHashMap = LIZIZ.get(event.getClass());
        if (concurrentHashMap != null) {
            for (Callback callback : concurrentHashMap.keySet()) {
                if (callback != null) {
                    callback.onCall(event);
                }
            }
        }
    }

    public static <EVENT> void LIZIZ(final LifecycleOwner lifecycleOwner, final Callback<EVENT> callback) {
        if (callback == null) {
            return;
        }
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZJ.post(new Runnable() { // from class: X.0IEP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CallbackCenter.LIZIZ(lifecycleOwner, callback);
                }
            });
            return;
        }
        try {
            final Type type = ((ParameterizedType) callback.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
            ConcurrentHashMap<Type, ConcurrentHashMap<Callback, Object>> concurrentHashMap = LIZIZ;
            final ConcurrentHashMap<Callback, Object> concurrentHashMap2 = concurrentHashMap.get(type);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap.put(type, concurrentHashMap2);
            }
            concurrentHashMap2.put(callback, LIZ);
            if (lifecycleOwner != null) {
                lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0IEO
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public void onDestroy() {
                        concurrentHashMap2.remove(callback);
                        if (concurrentHashMap2.isEmpty()) {
                            CallbackCenter.LIZIZ.remove(type);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.cal1.CallbackCenter", "reg", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
