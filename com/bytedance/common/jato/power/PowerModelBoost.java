package com.bytedance.common.jato.power;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.ActivityThreadCompat;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.power.PowerModelBoost;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PowerModelBoost {
    public static Object sActivityThread;
    public static Field sField;
    public static Handler sHandler;

    /* renamed from: com.bytedance.common.jato.power.PowerModelBoost$1, reason: invalid class name */
    public class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            PowerModelBoost.sHandler.post(new Runnable() { // from class: X.0IHr
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, IllegalArgumentException {
                    PowerModelBoost.setNewActivitiesNull();
                }
            });
        }
    }

    public static final class NotifyArrayList extends ArrayList {
        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            return false;
        }

        public NotifyArrayList() {
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return super.size();
        }

        public /* synthetic */ NotifyArrayList(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static void setNewActivitiesNull() throws IllegalAccessException, IllegalArgumentException {
        Field field;
        Object obj = sActivityThread;
        if (obj != null && (field = sField) != null) {
            try {
                field.set(obj, null);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.pow.PowerModelBoost", "setNewActivitiesNull", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
    }

    public static boolean initNewActivitys(Application application) {
        try {
            return initNewActivitysInner(application);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.pow.PowerModelBoost", "initNewActivitys", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean initNewActivitysInner(Application application) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ActivityThread activityThreadCurrentActivityThread = ActivityThreadCompat.currentActivityThread();
        if (activityThreadCurrentActivityThread == null) {
            return false;
        }
        sActivityThread = activityThreadCurrentActivityThread;
        Field declaredField = ActivityThread.class.getDeclaredField("mNewActivities");
        declaredField.setAccessible(true);
        sField = declaredField;
        if (declaredField.getType() == ArrayList.class) {
            declaredField.set(activityThreadCurrentActivityThread, new NotifyArrayList(null));
            return true;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PowerModelBoost_initNewActivitysInner_sHandler");
        sHandler = transmitHandler;
        application.registerActivityLifecycleCallbacks(new AnonymousClass1());
        return true;
    }
}
