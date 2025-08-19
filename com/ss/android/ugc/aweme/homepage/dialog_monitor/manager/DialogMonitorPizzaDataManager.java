package com.ss.android.ugc.aweme.homepage.dialog_monitor.manager;

import X.C112J;
import X.C855970XbE;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DialogMonitorPizzaDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(444));

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static View LIZ(View view) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    View view2 = view;
                    while (viewGroup != null) {
                        ViewParent parent2 = viewGroup.getParent();
                        if (parent2 instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) parent2;
                        } else {
                            viewGroup2 = null;
                        }
                        view2 = viewGroup;
                        viewGroup = viewGroup2;
                    }
                    return view2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.man.dia49", "gdec2v", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return view;
    }

    public static void LIZJ(C112J context, String triggerId, String taskId, String componentId, String loc, Map commonMob, Map extraMob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(loc, "loc");
        Intrinsics.checkNotNullParameter(commonMob, "commonMob");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        if (!DialogMonitorHelper.INSTANCE.enableMonitor()) {
            return;
        }
        C855970XbE c855970XbE = new C855970XbE(taskId, new PizzaPopViewComponentData(triggerId, componentId, loc, SystemClock.elapsedRealtime(), commonMob, extraMob));
        LifecycleOwner lifecycleOwner = context.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pizza_dialog_monitor_");
        sb.append(taskId);
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{StringBuilderCache.release(sb)}, new ALambdaS851S0100000_20(c855970XbE, 447));
    }
}
