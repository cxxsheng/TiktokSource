package com.bytedance.qss.common.foreground;

import X.C0G0I;
import X.C0WT3;
import X.C827710WSg;
import X.C856870Xcg;
import X.InterfaceC827880WSx;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.qss.common.launch.LaunchTimeProvider;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.threads.DispatchType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class AppForegroundMgr implements InterfaceC827880WSx {
    public static boolean c;
    public static long d;
    public static final AppForegroundMgr e = new AppForegroundMgr();
    public static final Lazy a = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(135));
    public static final Lazy b = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(134));

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static void LIZIZ(C0WT3 c0wt3) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C827710WSg.LIZ(DispatchType.IMMEDIATE), null, new AppForegroundMgr$unRegister$1(c0wt3, null), 2, null);
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
            LIZJ(System.currentTimeMillis(), simpleName, true);
        } catch (Throwable unused) {
        }
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
            LIZJ(System.currentTimeMillis(), simpleName, false);
        } catch (Throwable unused) {
        }
    }

    public static void LIZ(String str, C0WT3 c0wt3) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C827710WSg.LIZ(DispatchType.IMMEDIATE), null, new AppForegroundMgr$register$1(str, c0wt3, null), 2, null);
    }

    public static void LIZJ(long j, String str, boolean z) {
        if (z) {
            if (((List) b.getValue()).isEmpty()) {
                if (j - d >= 1800000) {
                    LaunchTimeProvider.Companion.getClass();
                    if (!LaunchTimeProvider.IS_LAUNCHING) {
                        LLog.LIZ("AppForegroundMgr", "back return to foreground, start a new session", new Object[0]);
                        C856870Xcg.LIZ();
                    }
                }
                Iterator it = ((Set) a.getValue()).iterator();
                while (it.hasNext()) {
                    try {
                        ((C0WT3) it.next()).LIZJ(str);
                    } catch (Throwable unused) {
                    }
                }
            }
            ((List) b.getValue()).add(str);
            return;
        }
        Lazy lazy = b;
        ((List) lazy.getValue()).remove(str);
        if (((List) lazy.getValue()).isEmpty()) {
            for (C0WT3 c0wt3 : (Set) a.getValue()) {
                d = j;
                try {
                    c0wt3.LIZLLL(str);
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
