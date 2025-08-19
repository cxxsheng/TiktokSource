package com.bytedance.bdlocation.utils.background;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.utils.CollectionUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public final class ActivityLifecycleUtil implements GenericLifecycleObserver {
    public static List<ActivityNotification> sNotifications = new ArrayList();

    public interface ActivityNotification {
        void onAppBackgroundNotify(boolean z);
    }

    public ActivityLifecycleUtil() {
    }

    public static void init() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityLifecycleUtil_init");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.bdlocation.utils.background.ActivityLifecycleUtil.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ProcessLifecycleOwner.get().getLifecycle().addObserver(new ActivityLifecycleUtil());
            }
        });
    }

    public static void register(ActivityNotification activityNotification) {
        synchronized (ActivityLifecycleUtil.class) {
            sNotifications.add(activityNotification);
        }
    }

    public static void unregister(ActivityNotification activityNotification) {
        synchronized (ActivityNotification.class) {
            sNotifications.remove(activityNotification);
        }
    }

    public static void notifySwitch(boolean z) {
        synchronized (ActivityLifecycleUtil.class) {
            if (!CollectionUtil.isEmpty(sNotifications)) {
                Iterator<ActivityNotification> it = sNotifications.iterator();
                while (it.hasNext()) {
                    it.next().onAppBackgroundNotify(z);
                }
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged: event =");
        sb.append(event);
        Logger.d("onStateChanged", StringBuilderCache.release(sb));
        if (event == Lifecycle.Event.ON_START) {
            Logger.i("LifecycleObserver onAppForeground");
            notifySwitch(false);
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            Logger.i("LifecycleObserver onAppBackground");
            notifySwitch(true);
        }
    }
}
