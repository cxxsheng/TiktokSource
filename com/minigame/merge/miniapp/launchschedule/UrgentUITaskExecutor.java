package com.minigame.merge.miniapp.launchschedule;

import X.C0J9U;
import X.C484670Iso;
import X.C486780IwD;
import X.C496530JSm;
import X.C496540JSn;
import X.RunnableC496520JSl;
import android.text.TextUtils;
import android.util.Printer;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UrgentUITaskExecutor extends ContextService<C484670Iso> {
    public static final C496540JSn Companion = new Object() { // from class: X.0JSn
    };
    public final Lazy a;
    public final RunnableC496520JSl b;
    public final C496530JSm c;
    public long d;
    public final Queue<Runnable> mUrgentUIQueue;

    public final void onAppCreated() {
        CopyOnWriteArrayList<Printer> copyOnWriteArrayList = C486780IwD.LIZ;
        C496530JSm printer = this.c;
        Intrinsics.checkNotNullParameter(printer, "printer");
        C486780IwD.LIZ.add(printer);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        CopyOnWriteArrayList<Printer> copyOnWriteArrayList = C486780IwD.LIZ;
        C496530JSm printer = this.c;
        Intrinsics.checkNotNullParameter(printer, "printer");
        C486780IwD.LIZ.remove(printer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0JSm] */
    public UrgentUITaskExecutor(C484670Iso mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(345));
        this.mUrgentUIQueue = new ConcurrentLinkedDeque();
        this.b = new RunnableC496520JSl(this);
        this.c = new Printer() { // from class: X.0JSm
            @Override // android.util.Printer
            public final void println(String str) {
                this.LIZ.checkExecuteUrgentTasks(null);
            }
        };
    }

    public final void runUrgentUITask(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mUrgentUIQueue.add(runnable);
        if (C0J9U.LIZ()) {
            this.b.run();
        } else {
            BdpPool.cancelRunnable(this.b);
            C0J9U.LJ(this.b);
        }
    }

    public final void checkExecuteUrgentTasks(String str) {
        if (!((Boolean) this.a.getValue()).booleanValue()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AppBrandLogger.d("UrgentUITaskExecutor", str, Long.valueOf(jCurrentTimeMillis - this.d), Integer.valueOf(this.mUrgentUIQueue.size()));
            this.d = jCurrentTimeMillis;
        }
        if (C0J9U.LIZ()) {
            this.b.run();
        } else {
            BdpPool.cancelRunnable(this.b);
            C0J9U.LJ(this.b);
        }
    }
}
