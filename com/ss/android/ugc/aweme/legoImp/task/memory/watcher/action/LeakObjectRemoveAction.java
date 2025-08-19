package com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action;

import X.C2219501Bn7;
import X.InterfaceC20272114Ds;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.jato.memory.HeapReferenceCutter;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LeakObjectRemoveAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class LeakObjectRemoveAction implements InterfaceC20272114Ds {
    public static final LeakObjectRemoveAction LIZ = new LeakObjectRemoveAction();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(102));
    public static C2219501Bn7 LIZJ;

    static {
        new ArrayList();
    }

    @Override // X.InterfaceC20272114Ds
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = LeakObjectRemoveAB.LIZIZ;
        C2219501Bn7 c2219501Bn7 = (C2219501Bn7) lazy.getValue();
        if (c2219501Bn7 != null && c2219501Bn7.LJ()) {
            LIZJ = (C2219501Bn7) lazy.getValue();
        }
        if (LIZJ != null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
            ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1Bn6
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    LeakObjectRemoveAction leakObjectRemoveAction = LeakObjectRemoveAction.LIZ;
                    C2219501Bn7 c2219501Bn72 = LeakObjectRemoveAction.LIZJ;
                    if (c2219501Bn72 != null) {
                        List<String> listLIZLLL = c2219501Bn72.LIZLLL();
                        if (listLIZLLL != null && !listLIZLLL.contains(activity.getClass().getName())) {
                            return;
                        }
                        Lazy lazy2 = LeakObjectRemoveAction.LIZIZ;
                        synchronized (lazy2.getValue()) {
                            ((WeakHashMap) lazy2.getValue()).put(activity, Long.valueOf(SystemClock.uptimeMillis()));
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20272114Ds
    public final void LJLJLLL(long j, long j2) {
        C2219501Bn7 c2219501Bn7 = LIZJ;
        if (c2219501Bn7 != null && c2219501Bn7.LIZIZ() >= j && j2 >= c2219501Bn7.LIZJ()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ArrayList arrayList = new ArrayList();
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c2219501Bn7.LIZ(), 60000L);
            Lazy lazy = LIZIZ;
            synchronized (lazy.getValue()) {
                Iterator it = ((WeakHashMap) lazy.getValue()).entrySet().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    if (entry.getKey() != null) {
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        if (jUptimeMillis - ((Number) value).longValue() > jCoerceAtLeast) {
                            Object key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            arrayList.add(key);
                            it.remove();
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                HeapReferenceCutter.cutReference(arrayList.toArray(new Object[0]));
            }
        }
    }
}
