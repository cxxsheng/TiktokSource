package com.ss.android.ugc.aweme.homepage.dialog_monitor.manager;

import X.C855930XbA;
import X.RunnableC833440Wfz;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes14.dex */
public final class DialogMonitorDataManager {
    public static boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(439));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(438));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(410));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(440));

    public static long LIZIZ() {
        return ((Number) LIZJ.getValue()).longValue();
    }

    public static ConcurrentHashMap LJ() {
        return (ConcurrentHashMap) LIZ.getValue();
    }

    public static boolean LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (LIZJ(view) != null) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(C855930XbA dialogMonitorData) {
        Intrinsics.checkNotNullParameter(dialogMonitorData, "dialogMonitorData");
        ThreadUtilsKt.runOnMainThread(new ALambdaS851S0100000_20(dialogMonitorData, 446));
    }

    public static void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Iterator it = LJ().entrySet().iterator();
        while (it.hasNext()) {
            block.invoke(((Map.Entry) it.next()).getValue());
        }
    }

    public static C855930XbA LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iIdentityHashCode = System.identityHashCode(view);
        for (Map.Entry entry : LJ().entrySet()) {
            if (((C855930XbA) entry.getValue()).LIZ == iIdentityHashCode) {
                return (C855930XbA) entry.getValue();
            }
        }
        return null;
    }

    public static C855930XbA LIZLLL(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        for (Map.Entry entry : LJ().entrySet()) {
            if (Intrinsics.areEqual(((C855930XbA) entry.getValue()).LIZIZ, taskId)) {
                return (C855930XbA) entry.getValue();
            }
        }
        return null;
    }

    public static List LJFF(String excludeKey) {
        WeakReference<LifecycleOwner> weakReference;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Intrinsics.checkNotNullParameter(excludeKey, "excludeKey");
        ConcurrentHashMap concurrentHashMapLJ = LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMapLJ.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), excludeKey) && (weakReference = ((C855930XbA) entry.getValue()).LJIILJJIL) != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((C855930XbA) ((Map.Entry) it.next()).getValue()).LIZIZ());
        }
        return arrayList;
    }

    public static void LJII(final C855930XbA dialogMonitorData, LifecycleOwner lifecycleOwner) {
        String str;
        C855930XbA c855930XbALIZLLL;
        Intrinsics.checkNotNullParameter(dialogMonitorData, "dialogMonitorData");
        if (dialogMonitorData.LIZLLL != null && (str = dialogMonitorData.LIZIZ) != null && (c855930XbALIZLLL = LIZLLL(str)) != null) {
            LJIIIIZZ(c855930XbALIZLLL);
        }
        LJ().put(String.valueOf(dialogMonitorData.LIZ), dialogMonitorData);
        if (lifecycleOwner != null) {
            ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0Wg3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Lazy lazy = DialogMonitorDataManager.LIZ;
                    DialogMonitorDataManager.LJIIIIZZ(dialogMonitorData);
                }
            };
            lifecycleOwner.getLifecycle().addObserver(byteXGenericLifecycleObserver);
            dialogMonitorData.LJIILJJIL = new WeakReference<>(lifecycleOwner);
            dialogMonitorData.LJIILL = new WeakReference<>(byteXGenericLifecycleObserver);
        }
        if (!LIZIZ && LIZIZ() > 0) {
            LIZIZ = true;
            ((Handler) LIZLLL.getValue()).postDelayed((RunnableC833440Wfz) LJ.getValue(), LIZIZ());
        }
    }
}
