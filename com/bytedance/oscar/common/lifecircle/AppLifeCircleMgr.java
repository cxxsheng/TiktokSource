package com.bytedance.oscar.common.lifecircle;

import X.C0G0J;
import X.C0WSS;
import X.C633702Sm;
import X.C823970WDw;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.common.view.panel.FloatPanel;
import com.bytedance.oscar.common.view.panel.PanelView;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class AppLifeCircleMgr implements Application.ActivityLifecycleCallbacks {
    public static final /* synthetic */ KProperty[] a;
    public static final Lazy b;
    public static final Lazy c;
    public static boolean d;
    public static final Map<Activity, C823970WDw> e;
    public static Activity f;
    public static final AppLifeCircleMgr g;

    public static List LIZ() {
        Lazy lazy = c;
        KProperty[] kPropertyArr = a;
        return (List) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppLifeCircleMgr.class), "filterActivities", "getFilterActivities()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppLifeCircleMgr.class), "mLifeListeners", "getMLifeListeners()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl2);
        a = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        g = new AppLifeCircleMgr();
        b = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(108));
        c = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(109));
        e = new LinkedHashMap();
    }

    public static Activity getTopActivity() {
        Activity activity = f;
        if (activity != null) {
            return activity;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            for (Object obj : ((Map) C633702Sm.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, C633702Sm.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "currentActivityThread", new Object[0]), "mActivities")).values()) {
                if (obj != null) {
                    Class<?> cls = obj.getClass();
                    if (!((Boolean) C633702Sm.LIZ(cls, obj, "paused")).booleanValue()) {
                        return (Activity) C633702Sm.LIZ(cls, obj, "activity");
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "gcuac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static void LIZIZ(C0WSS c0wss) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZIZ.getImmediate(), null, new AppLifeCircleMgr$register$1(c0wss, null), 2, null);
    }

    public static void LIZJ(C0WSS c0wss) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZIZ.getImmediate(), null, new AppLifeCircleMgr$unRegister$1(c0wss, null), 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        try {
            e.remove(activity);
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityDestroyed(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        try {
            C823970WDw c823970WDw = (C823970WDw) ((LinkedHashMap) e).get(activity);
            if (c823970WDw != null) {
                c823970WDw.LIZIZ = false;
            }
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityPaused(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityPaused", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            FloatPanel.LIZLLL.getClass();
            Lazy lazy = FloatPanel.LIZIZ;
            KProperty[] kPropertyArr = FloatPanel.LIZ;
            ((PanelView) lazy.getValue()).removeFromWindow();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityPaused", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            f = activity;
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityStarted(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            if (f == activity) {
                f = null;
            }
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityStopped(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityStopped", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "onActivityStopped", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        try {
            f = activity;
            C823970WDw c823970WDw = (C823970WDw) ((LinkedHashMap) e).get(activity);
            if (c823970WDw != null) {
                c823970WDw.LIZIZ = true;
            }
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityResumed(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            FloatPanel.LIZLLL.getClass();
            Lazy lazy = FloatPanel.LIZIZ;
            KProperty[] kPropertyArr = FloatPanel.LIZ;
            if (!((PanelView) lazy.getValue()).isAddedToWindow()) {
                ((PanelView) lazy.getValue()).addToWindow();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Map<Activity, C823970WDw> map = e;
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            map.put(activity, new C823970WDw(window));
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivityCreated(activity, bundle);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                g.getClass();
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((C0WSS) it.next()).onActivitySaveInstanceState(activity, bundle);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacsains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.lifecircle.AppLifeCircleMgr", "oacsains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("AppLifeCircleMgr", th2, "", new Object[0]);
        }
    }
}
