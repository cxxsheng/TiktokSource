package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1180380giH;
import X.C1301920jsJ;
import X.C1301940jsL;
import X.C1303200juN;
import X.C1303230juQ;
import X.C20302414Pj;
import X.InterfaceC831300WcX;
import X.LayoutInflaterFactory2C1303150juI;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.ViewModel;
import com.bytedance.aweme.fluent.inflater.FluentCleanFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.FrameLayoutOpt;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import com.ss.android.ugc.aweme.experiment.X2CInflaterLeakFix;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.mainprocess.FluentTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;

/* loaded from: classes22.dex */
public final class MAViewFactoryComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAViewFactoryComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1301940jsL c1301940jsL = new C1301940jsL();
            if (MeasureOnceOpt.LIZ() == 3 || MeasureOnceOpt.LIZ() == 4) {
                c1301940jsL.LIZ(new C1303230juQ());
            }
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new FluentTask());
            transaction.commit();
            C20302414Pj.LIZ("main_activity_boot");
            if (C20302414Pj.LIZJ) {
                c1301940jsL.LIZIZ(new FluentCleanFactory());
            }
            c1301940jsL.LIZIZ(new C1303200juN(getActivity()));
            try {
                LayoutInflater.from(getActivity()).setFactory2(new LayoutInflaterFactory2C1303150juI(new C1301920jsJ(c1301940jsL)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tet.opt.mai5.mav", "besup2oc", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("MAViewFactoryComponent", "setFactory fail", th);
            }
            MeasureOnceFrameLayout.setOptimizeConfig(new InterfaceC831300WcX() { // from class: X.0juO
                @Override // X.InterfaceC831300WcX
                public final boolean enableOptimize() {
                    Lazy lazy = FrameLayoutOpt.LIZ;
                    if (((Number) FrameLayoutOpt.LIZ.getValue()).intValue() == 1) {
                        return true;
                    }
                    return false;
                }
            });
            Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
            transaction2.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MAViewFactoryComponent$initAsyncInflaterConfig$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BACKGROUND;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    C1180380giH.d = X2CInflaterLeakFix.LIZ();
                }
            });
            transaction2.commit();
        }
    }
}
