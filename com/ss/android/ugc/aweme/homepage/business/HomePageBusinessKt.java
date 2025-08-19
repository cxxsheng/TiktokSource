package com.ss.android.ugc.aweme.homepage.business;

import X.C1277010jE8;
import X.C818850VxY;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.homepage.business.HomeToastTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS203S1100000_27;

/* loaded from: classes21.dex */
public final class HomePageBusinessKt {
    public static final void LIZ() {
        if (NunkiOptAB.LIZ()) {
            AFLambdaS306S0000000_10 aFLambdaS306S0000000_10 = AFLambdaS306S0000000_10.get$arr$(214);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                C1277010jE8.LIZLLL(aFLambdaS306S0000000_10, new ALambdaS203S1100000_27("enable_ug_launcher_toast_degrade", (String) aFLambdaS306S0000000_10, 11));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            aFLambdaS306S0000000_10.invoke();
            return;
        }
        if (BizDegradeStrategy.LIZ("enable_ug_launcher_toast_degrade")) {
            return;
        }
        Lego lego = Lego.INSTANCE;
        if (lego.isColdBoot()) {
            Lego.TaskTransaction taskTransaction = lego.taskTransaction();
            taskTransaction.addTask((LegoTask) new HomeToastTask());
            taskTransaction.commit();
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0I4H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lego.TaskTransaction taskTransaction2 = Lego.INSTANCE.taskTransaction();
                taskTransaction2.addTask((LegoTask) new HomeToastTask());
                taskTransaction2.commit();
            }
        }, 1500);
    }
}
