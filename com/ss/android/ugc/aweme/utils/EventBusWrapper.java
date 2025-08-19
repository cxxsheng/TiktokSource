package com.ss.android.ugc.aweme.utils;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusException;

/* loaded from: classes17.dex */
public class EventBusWrapper {
    public static /* synthetic */ void lambda$register$0(EventBusException eventBusException) {
        throw eventBusException;
    }

    public static void cancelEventDelivery(Object obj) {
        EventBus.getDefault().cancelEventDelivery(obj);
    }

    public static void post(Object obj) {
        EventBus.getDefault().post(obj);
    }

    public static void postSticky(Object obj) {
        EventBus.getDefault().postSticky(obj);
    }

    public static <T> void removeAllStickyEvent(Class<T> cls) {
        EventBus.getDefault().removeStickyEvent((Class) cls);
    }

    public static void removeStickyEvent(Object obj) {
        EventBus.getDefault().removeStickyEvent(obj);
    }

    public static <T> T getStickyEvent(Class<T> cls) {
        return (T) EventBus.getDefault().getStickyEvent(cls);
    }

    public static boolean isRegistered(Object obj) {
        return EventBus.getDefault().isRegistered(obj);
    }

    public static void unregister(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }

    public static void postUseMainThread(final Object obj) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            EventBus.getDefault().post(obj);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EventBusWrapper_postUseMainThread");
        transmitHandler.post(new Runnable() { // from class: X.0Rm3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBus.getDefault().post(obj);
            }
        });
    }

    public static void register(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            try {
                EventBus.getDefault().register(obj);
            } catch (EventBusException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.EventBusWrapper", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register error:");
                sb.append(e);
                CrashlyticsWrapper.log(6, "EventBus", StringBuilderCache.release(sb));
            }
        }
    }

    public static void safeRegisterOnCreate(final Object obj, final LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(obj, lifecycleOwner) { // from class: X.05bj
            public final LifecycleOwner a;
            public final Object b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public void onCreate() {
                EventBusWrapper.register(this.b);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                EventBusWrapper.unregister(this.b);
                this.a.getLifecycle().removeObserver(this);
            }

            {
                this.a = lifecycleOwner;
                this.b = obj;
            }
        });
    }
}
