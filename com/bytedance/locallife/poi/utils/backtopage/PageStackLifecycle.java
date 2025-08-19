package com.bytedance.locallife.poi.utils.backtopage;

import X.C028N;
import X.C1334450kim;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoCommonDialogFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.bean.BackToPoiParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PageStackLifecycle implements Application.ActivityLifecycleCallbacks {
    public static final ConcurrentHashMap<String, Class<?>> f = new ConcurrentHashMap<>();
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(30));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(130));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(131));
    public final Lazy d;
    public final Lazy e;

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

    public final LinkedList<C1334450kim> LIZ() {
        return (LinkedList) this.a.getValue();
    }

    public PageStackLifecycle() {
        List<String> listLIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(29));
        this.d = lazy;
        List<BackToPoiParam> list = (List) lazy.getValue();
        if (list != null) {
            for (BackToPoiParam backToPoiParam : list) {
                String strLIZIZ = (backToPoiParam == null || (strLIZIZ = backToPoiParam.LIZIZ()) == null) ? "" : strLIZIZ;
                if (C028N.LIZ(strLIZIZ) && backToPoiParam != null && (listLIZ = backToPoiParam.LIZ()) != null) {
                    for (String str : listLIZ) {
                        if (C028N.LIZ(str)) {
                            ((List) this.b.getValue()).add(str);
                            ((HashMap) this.c.getValue()).put(str, strLIZIZ);
                        }
                    }
                }
            }
        }
        ConcurrentHashMap<String, Class<?>> concurrentHashMap = f;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        for (Map.Entry<String, Class<?>> entry : concurrentHashMap.entrySet()) {
            HashMap map = (HashMap) this.c.getValue();
            String name = entry.getValue().getName();
            Intrinsics.checkNotNullExpressionValue(name, "entry.value.name");
            map.put(name, entry.getKey());
            arrayList.add(Unit.INSTANCE);
        }
        HashMap map2 = (HashMap) this.c.getValue();
        String name2 = DitoCommonDialogFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "DitoCommonDialogFragment::class.java.name");
        map2.put(name2, "poi_detail");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 31));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (LIZ()) {
            LIZ().remove(new C1334450kim(this, activity, null));
        }
        if (((List) this.b.getValue()).contains(activity.getClass().getName()) && (activity instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.e.getValue());
        }
    }

    public final void LIZIZ(String str) {
        WeakReference<Activity> weakReference;
        try {
            List<C1334450kim> listReversed = CollectionsKt___CollectionsKt.reversed(LIZ());
            C1334450kim c1334450kim = null;
            for (C1334450kim c1334450kim2 : listReversed) {
                String str2 = c1334450kim2.LIZJ;
                if (str2 != null && C028N.LIZ(str2) && (weakReference = c1334450kim2.LIZ) != null && weakReference.get() != null && Intrinsics.areEqual(str, c1334450kim2.LIZJ)) {
                    c1334450kim = c1334450kim2;
                }
            }
            if (c1334450kim == null) {
                Activity currentActivity = HostServiceUtilsKt.LJJII().getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.finish();
                    return;
                }
                return;
            }
            for (C1334450kim c1334450kim3 : listReversed) {
                if (!Intrinsics.areEqual(c1334450kim, c1334450kim3)) {
                    c1334450kim3.LIZ();
                    synchronized (LIZ()) {
                        LIZ().remove(c1334450kim3);
                    }
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.ut.bac21.pag14", "gobacpagcletop", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZIZ(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (LIZ()) {
            C1334450kim c1334450kim = new C1334450kim(this, activity, null);
            LIZ().remove(c1334450kim);
            LIZ().add(c1334450kim);
        }
        if (((List) this.b.getValue()).contains(activity.getClass().getName()) && (activity instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.e.getValue(), false);
        }
    }
}
