package com.ss.android.ugc.aweme.poi.utils.backtopage;

import X.C041T;
import X.C1334410kii;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.bean.BackToPoiParam;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PageStackLifecycle implements Application.ActivityLifecycleCallbacks {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(458));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(812));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(813));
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

    public final LinkedList<C1334410kii> LIZ() {
        return (LinkedList) this.a.getValue();
    }

    public PageStackLifecycle() {
        List<String> listLIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(457));
        this.d = lazy;
        List<BackToPoiParam> list = (List) lazy.getValue();
        if (list != null) {
            for (BackToPoiParam backToPoiParam : list) {
                String strLIZIZ = (backToPoiParam == null || (strLIZIZ = backToPoiParam.LIZIZ()) == null) ? "" : strLIZIZ;
                if (C041T.LIZ(strLIZIZ) && backToPoiParam != null && (listLIZ = backToPoiParam.LIZ()) != null) {
                    for (String str : listLIZ) {
                        if (C041T.LIZ(str)) {
                            ((List) this.b.getValue()).add(str);
                            ((HashMap) this.c.getValue()).put(str, strLIZIZ);
                        }
                    }
                }
            }
        }
        ((HashMap) this.c.getValue()).put(GoodsDetailDialogFragment.class.getName(), "poi_goodsdetail");
        ((HashMap) this.c.getValue()).put(DitoCommonDialogFragment.class.getName(), "poi_detail");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 562));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (LIZ()) {
            LIZ().remove(new C1334410kii(this, activity, null));
        }
        if (((List) this.b.getValue()).contains(activity.getClass().getName()) && (activity instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.e.getValue());
        }
    }

    public final void LIZIZ(String str) {
        WeakReference<Activity> weakReference;
        try {
            List<C1334410kii> listReversed = CollectionsKt___CollectionsKt.reversed(LIZ());
            C1334410kii c1334410kii = null;
            for (C1334410kii c1334410kii2 : listReversed) {
                String str2 = c1334410kii2.LIZJ;
                if (str2 != null && C041T.LIZ(str2) && (weakReference = c1334410kii2.LIZ) != null && weakReference.get() != null && Intrinsics.areEqual(str, c1334410kii2.LIZJ)) {
                    c1334410kii = c1334410kii2;
                }
            }
            if (c1334410kii == null) {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    topActivity.finish();
                    return;
                }
                return;
            }
            for (C1334410kii c1334410kii3 : listReversed) {
                if (!Intrinsics.areEqual(c1334410kii, c1334410kii3)) {
                    c1334410kii3.LIZ();
                    synchronized (LIZ()) {
                        LIZ().remove(c1334410kii3);
                    }
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.bac21.pag14", "gobacpagcletop", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (LIZ()) {
            C1334410kii c1334410kii = new C1334410kii(this, activity, null);
            LIZ().remove(c1334410kii);
            LIZ().add(c1334410kii);
        }
        if (((List) this.b.getValue()).contains(activity.getClass().getName()) && (activity instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.e.getValue(), false);
        }
    }
}
