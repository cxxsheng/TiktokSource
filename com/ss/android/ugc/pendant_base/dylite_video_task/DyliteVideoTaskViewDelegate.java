package com.ss.android.ugc.pendant_base.dylite_video_task;

import X.C1103550eiM;
import X.C1103920eix;
import X.C1106340emr;
import X.C1106350ems;
import X.C1106490en6;
import X.C368901Oq;
import X.C779860Ubl;
import X.InterfaceC1102410egW;
import X.InterfaceC1104090ejE;
import X.InterfaceC784100Uib;
import Y.ACallableS120S0200000_25;
import Y.AConsumerS112S0100000_25;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteVideoTaskViewDelegate implements InterfaceC1104090ejE {
    public static final C1106350ems Companion = new Object() { // from class: X.0ems
    };
    public static InterfaceC1102410egW curTask;
    public static InterfaceC784100Uib curTaskListener;
    public long lastReportProgress;
    public Long pollingDurationMs;
    public C1106340emr taskProgressReporter;

    @Override // X.InterfaceC1104090ejE
    public void onEnterScene() {
    }

    @Override // X.InterfaceC1104090ejE
    public void onExitScene() {
    }

    @Override // X.InterfaceC1104090ejE
    public void onStart() {
    }

    @Override // X.InterfaceC1104090ejE
    public void onFinish() {
        C779860Ubl.LIZJ("DyliteVideoTaskView", "onFinish");
        Task.call(new Callable() { // from class: X.0emo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    InterfaceC1106330emq interfaceC1106330emq = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
                    if (interfaceC1106330emq != null) {
                        interfaceC1106330emq.LJFF();
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                LuckyBirdServiceImpl.LIZ().LJ();
                C1125980fIX.LIZ.LIZLLL();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1104090ejE
    public void onPause() {
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJII();
    }

    @Override // X.InterfaceC1104090ejE
    public void onTriggerDateUpdate(Object obj) {
        C779860Ubl.LIZJ("DyliteVideoTaskView", "onTriggerDateUpdate");
    }

    @Override // X.InterfaceC1104090ejE
    public void onCreate(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, task={data=");
        sb.append(task.LIZLLL());
        sb.append(", isFromCache=");
        sb.append(task.LIZJ());
        sb.append(", startTime=");
        sb.append(task.getStartTime());
        sb.append(", mTaskBean=");
        sb.append(task.LJII());
        sb.append('}');
        C779860Ubl.LIZJ("DyliteVideoTaskView", StringBuilderCache.release(sb));
        Task.call(new ACallableS120S0200000_25(this, task, 7), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1104090ejE
    public void onUpdateProgress(final long j, final long j2) {
        String strLIZJ;
        Observable<C368901Oq> observableSubscribeOn;
        C1103550eiM c1103550eiMLIZLLL;
        C1106490en6 c1106490en6LIZLLL;
        C1103920eix c1103920eixLJII;
        Task.call(new Callable() { // from class: X.0emp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    InterfaceC1106330emq interfaceC1106330emq = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
                    if (interfaceC1106330emq != null) {
                        interfaceC1106330emq.LJLI(j, j2);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                LuckyBirdServiceImpl.LIZ().LJ();
                C1125980fIX.LIZ.LJII(j, j2);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        long j3 = j2 - j;
        Long l = this.pollingDurationMs;
        if (l != null && l.longValue() > 0 && j3 - this.lastReportProgress >= l.longValue()) {
            C1106340emr c1106340emr = this.taskProgressReporter;
            if (c1106340emr != null) {
                InterfaceC1102410egW interfaceC1102410egW = curTask;
                Integer numLJFF = null;
                if (interfaceC1102410egW != null && (c1103920eixLJII = interfaceC1102410egW.LJII()) != null) {
                    strLIZJ = c1103920eixLJII.LIZJ();
                } else {
                    strLIZJ = null;
                }
                Long lValueOf = Long.valueOf(j / 1000);
                InterfaceC1102410egW interfaceC1102410egW2 = curTask;
                if (interfaceC1102410egW2 != null && (c1103550eiMLIZLLL = interfaceC1102410egW2.LIZLLL()) != null && (c1106490en6LIZLLL = c1103550eiMLIZLLL.LIZLLL()) != null) {
                    numLJFF = c1106490en6LIZLLL.LJFF();
                }
                IDyliteVideoTaskApi iDyliteVideoTaskApi = c1106340emr.LIZ;
                if (iDyliteVideoTaskApi != null) {
                    String str = c1106340emr.LIZIZ;
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("token", strLIZJ);
                    jsonObject.addProperty("left_time", lValueOf);
                    jsonObject.addProperty("stage", numLJFF);
                    Observable<C368901Oq> observableDyliteVideoTaskPolling = iDyliteVideoTaskApi.dyliteVideoTaskPolling(str, jsonObject);
                    if (observableDyliteVideoTaskPolling != null && (observableSubscribeOn = observableDyliteVideoTaskPolling.subscribeOn(Schedulers.io())) != null) {
                        observableSubscribeOn.subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(498), 152), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(658), 152));
                    }
                }
            }
            this.lastReportProgress = j3 - (j3 % l.longValue());
        }
    }
}
