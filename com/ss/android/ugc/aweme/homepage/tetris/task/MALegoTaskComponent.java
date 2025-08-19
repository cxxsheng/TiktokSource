package com.ss.android.ugc.aweme.homepage.tetris.task;

import X.C039G;
import X.C0O4K;
import X.C1020550cYU;
import X.C1268950j18;
import X.RunnableC1241450iIm;
import Y.ACallableS406S0100000_19;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.lego.AccountHighPriorityTask;
import com.ss.android.ugc.aweme.experiment.AnrLegoLockOptExperiment;
import com.ss.android.ugc.aweme.experiment.LegoTaskAddOptExperiment;
import com.ss.android.ugc.aweme.experiment.ToolPreLoadBeauty;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.requesttask.idle.ReportActivityStatusTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.video.bright.BrightAdjustTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MALegoTaskComponent extends BaseComponent<ViewModel> {
    public static final C1268950j18 a;
    public static volatile Lego.Transaction b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static final /* synthetic */ Collection e;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MALegoTaskComponent";
    }

    static {
        ArrayList arrayList = new ArrayList(3);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
        a = new C1268950j18();
        c = true;
        d = true;
    }

    public static void LLFZ(int i, IExternalService iExternalService) {
        LegoTask legoTaskInitTask;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" IExternalService.onPostLoaded success");
        ALog.i("MALegoTaskComponent", StringBuilderCache.release(sb));
        Lego.Transaction transaction = Lego.INSTANCE.transaction("MainToolPreload");
        LegoTask legoTaskInitTask2 = iExternalService.initService().initTask(10);
        if (legoTaskInitTask2 != null) {
            transaction.add(legoTaskInitTask2);
        }
        LegoTask legoTaskInitTask3 = iExternalService.initService().initTask(25);
        if (legoTaskInitTask3 != null) {
            transaction.add(legoTaskInitTask3);
        }
        LegoTask legoTaskInitTask4 = iExternalService.initService().initTask(13);
        if (legoTaskInitTask4 != null) {
            transaction.add(legoTaskInitTask4);
        }
        LegoTask legoTaskInitTask5 = iExternalService.initService().initTask(14);
        if (legoTaskInitTask5 != null) {
            transaction.add(legoTaskInitTask5);
        }
        transaction.add(iExternalService.initService().mainCleanEffectsTask());
        LegoTask legoTaskInitTask6 = iExternalService.initService().initTask(19);
        if (legoTaskInitTask6 != null) {
            transaction.add(legoTaskInitTask6);
        }
        LegoTask legoTaskInitTask7 = iExternalService.initService().initTask(16);
        if (legoTaskInitTask7 != null) {
            transaction.add(legoTaskInitTask7);
        }
        if (((Number) ToolPreLoadBeauty.LIZ.getValue()).intValue() == 1 && (legoTaskInitTask = iExternalService.initService().initTask(20)) != null) {
            transaction.add(legoTaskInitTask);
        }
        LegoTask legoTaskInitTask8 = iExternalService.initService().initTask(23);
        if (legoTaskInitTask8 != null) {
            transaction.add(legoTaskInitTask8);
        }
        LegoTask legoTaskInitTask9 = iExternalService.initService().initTask(5);
        if (legoTaskInitTask9 != null) {
            transaction.add(legoTaskInitTask9);
        }
        LegoTask legoTaskInitTask10 = iExternalService.initService().initTask(8);
        if (legoTaskInitTask10 != null) {
            transaction.add(legoTaskInitTask10);
        }
        LegoTask legoTaskInitTask11 = iExternalService.initService().initTask(24);
        if (legoTaskInitTask11 != null) {
            transaction.add(legoTaskInitTask11);
        }
        transaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, final Bundle bundle, C039G c039g, boolean z) {
        Lego.Transaction transactionLIZ;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (((Boolean) AnrLegoLockOptExperiment.LIZ.getValue()).booleanValue()) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction("MainOnCreateBeforeSuper");
                AccountProxyService.accountLegoTaskService().getClass();
                transaction.add((LegoTask) new AccountHighPriorityTask());
                transaction.commit();
                Task.callInBackground(new Callable() { // from class: X.0iCk
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Lego.Transaction transactionLIZ2;
                        C1268950j18 c1268950j18 = MALegoTaskComponent.a;
                        c1268950j18.getClass();
                        boolean z2 = !MALegoTaskComponent.c;
                        synchronized (c1268950j18) {
                            transactionLIZ2 = C1268950j18.LIZ(z2);
                        }
                        transactionLIZ2.commit();
                        MALegoTaskComponent.c = false;
                        MALegoTaskComponent.b = null;
                        return Unit.INSTANCE;
                    }
                });
            } else {
                C1268950j18 c1268950j18 = a;
                boolean z2 = !c;
                synchronized (c1268950j18) {
                    transactionLIZ = C1268950j18.LIZ(z2);
                }
                transactionLIZ.commit();
                c = false;
                b = null;
            }
            Runnable runnable = new Runnable() { // from class: X.0ihY
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
                @Override // java.lang.Runnable
                public final void run() {
                    Lego.Transaction transaction2 = Lego.INSTANCE.transaction("MainOnCreateBeforeSuper2");
                    transaction2.add((LegoTask) new ReportActivityStatusTask(bundle));
                    MALegoTaskComponent mALegoTaskComponent = this;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        transaction2.add(C2401111IsM.LIZIZ.LJJL(mALegoTaskComponent.getActivity()));
                        transaction2.commit();
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            };
            if (((Boolean) LegoTaskAddOptExperiment.LIZIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS406S0100000_19(runnable, 36));
            } else {
                runnable.run();
            }
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 155);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("lego_task_component", aLambdaS858S0100000_27, true);
            AFLambdaS325S0000000_27 block = AFLambdaS325S0000000_27.get$arr$(942);
            Intrinsics.checkNotNullParameter(block, "block");
            if (!TetrisExecutor.LJIILIIL) {
                block.invoke();
                return;
            }
            List list = (List) TetrisExecutor.LJFF.getValue();
            boolean z3 = TetrisExecutor.LJIIL;
            RunnableC1241450iIm runnableC1241450iIm = new RunnableC1241450iIm("lego_task_component", block);
            if (!z3) {
                runnableC1241450iIm.run();
                return;
            } else {
                list.add(runnableC1241450iIm);
                return;
            }
        }
        if (i == 102) {
            C1020550cYU.LIZ(1);
            if (d) {
                Lego.INSTANCE.commit(new BrightAdjustTask());
            }
            d = false;
        }
    }
}
