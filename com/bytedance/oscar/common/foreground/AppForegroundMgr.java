package com.bytedance.oscar.common.foreground;

import X.C0G0J;
import X.C0WSS;
import X.C0WST;
import X.C856890Xci;
import X.InterfaceC827660WSb;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.common.launch.LaunchTimeProvider;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class AppForegroundMgr implements C0WSS {
    public static final /* synthetic */ KProperty[] a;
    public static final Lazy b;
    public static final Lazy c;
    public static boolean d;
    public static long e;
    public static final AppForegroundMgr f;

    public static List LIZ() {
        Lazy lazy = c;
        KProperty[] kPropertyArr = a;
        return (List) lazy.getValue();
    }

    public static Set LIZIZ() {
        Lazy lazy = b;
        KProperty[] kPropertyArr = a;
        return (Set) lazy.getValue();
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppForegroundMgr.class), "listeners", "getListeners()Ljava/util/Set;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppForegroundMgr.class), "foregroundActivities", "getForegroundActivities()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl2);
        a = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        f = new AppForegroundMgr();
        b = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(107));
        c = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(106));
    }

    public static void LIZLLL(InterfaceC827660WSb interfaceC827660WSb) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(DispatchType.IMMEDIATE), null, new AppForegroundMgr$unRegister$1(interfaceC827660WSb, null), 2, null);
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
            LJFF(System.currentTimeMillis(), simpleName, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.foreground.AppForegroundMgr", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
            LJFF(System.currentTimeMillis(), simpleName, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.foreground.AppForegroundMgr", "onActivityStopped", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(String str, InterfaceC827660WSb interfaceC827660WSb) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(DispatchType.IMMEDIATE), null, new AppForegroundMgr$register$1(str, interfaceC827660WSb, null), 2, null);
    }

    public static void LJFF(long j, String str, boolean z) {
        if (z) {
            if (LIZ().isEmpty()) {
                if (j - e >= 1800000) {
                    LaunchTimeProvider.Companion.getClass();
                    if (!LaunchTimeProvider.IS_LAUNCHING) {
                        LLog.LIZIZ("AppForegroundMgr", "back return to foreground, start a new session", new Object[0]);
                        C856890Xci.LIZ();
                    }
                }
                Iterator it = LIZIZ().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC827660WSb) it.next()).LIZJ(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.com.foreground.AppForegroundMgr", "updateForegroundTracker", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            LIZ().add(str);
            return;
        }
        LIZ().remove(str);
        if (LIZ().isEmpty()) {
            for (InterfaceC827660WSb interfaceC827660WSb : LIZIZ()) {
                e = j;
                try {
                    interfaceC827660WSb.LIZLLL(str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.os.com.foreground.AppForegroundMgr", "updateForegroundTracker", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
