package com.ss.android.ugc.aweme.homepage.dialog.manager;

import Y.AConsumerS107S0100000_20;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PizzaPopViewDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(424));

    public static Map LIZJ() {
        return (Map) LIZ.getValue();
    }

    static {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(146), 34));
    }

    public static void LJ() {
        for (Map.Entry entry : LIZJ().entrySet()) {
            if (((Boolean) LIZIZ((PizzaPopViewComponentData) entry.getValue()).getFirst()).booleanValue() && !((PizzaPopViewComponentData) entry.getValue()).LIZLLL) {
                LIZJ().remove(entry.getKey());
            }
        }
    }

    public static Pair LIZIZ(PizzaPopViewComponentData pizzaPopViewComponentData) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - pizzaPopViewComponentData.LJ;
        if (jElapsedRealtime > 30000) {
            z = true;
        } else {
            z = false;
        }
        return new Pair(Boolean.valueOf(z), Long.valueOf(jElapsedRealtime));
    }

    public static void LIZLLL(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        PizzaPopViewComponentData pizzaPopViewComponentData = (PizzaPopViewComponentData) LIZJ().get(taskId);
        if (pizzaPopViewComponentData != null) {
            pizzaPopViewComponentData.LIZLLL = false;
        }
    }

    public static void LIZ(String taskId, LifecycleOwner lifecycleOwner, PizzaPopViewComponentData data) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZJ().put(taskId, data);
        ThreadUtilsKt.runOnMainThread(new ALambdaS196S1100000_20(lifecycleOwner, taskId, 9));
    }
}
