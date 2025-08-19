package com.bytedance.qss.common.lifecircle;

import X.C0G0I;
import X.C827890WSy;
import X.InterfaceC827880WSx;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.threads.QssDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class AppLifeCircleMgr implements Application.ActivityLifecycleCallbacks {
    public static boolean c;
    public static Activity e;
    public static final AppLifeCircleMgr f = new AppLifeCircleMgr();
    public static final Lazy a = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(136));
    public static final Lazy b = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(137));
    public static final Map<Activity, C827890WSy> d = new LinkedHashMap();

    public static List LIZ() {
        return (List) b.getValue();
    }

    public static void LIZIZ(InterfaceC827880WSx interfaceC827880WSx) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, QssDispatcher.LIZ.getImmediate(), null, new AppLifeCircleMgr$register$1(interfaceC827880WSx, null), 2, null);
    }

    public static void LIZJ(InterfaceC827880WSx interfaceC827880WSx) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, QssDispatcher.LIZ.getImmediate(), null, new AppLifeCircleMgr$unRegister$1(interfaceC827880WSx, null), 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        try {
            d.remove(activity);
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityDestroyed(activity);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityPaused(activity);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        try {
            e = activity;
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityResumed(activity);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            e = activity;
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityStarted(activity);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            if (e == activity) {
                e = null;
            }
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityStopped(activity);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivitySaveInstanceState(activity, bundle);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Map<Activity, C827890WSy> map = d;
            Intrinsics.checkExpressionValueIsNotNull(activity.getWindow(), "activity.window");
            map.put(activity, new Object() { // from class: X.0WSy
            });
            ArrayList arrayList = new ArrayList();
            synchronized (LIZ()) {
                arrayList.addAll(LIZ());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC827880WSx) it.next()).onActivityCreated(activity, bundle);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            LLog.LJ.getClass();
            LLog.LIZLLL("AppLifeCircleMgr", th, "", new Object[0]);
        }
    }
}
