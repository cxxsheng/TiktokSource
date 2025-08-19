package com.ss.android.ugc.aweme.legoImp.task.block;

import X.C1261570ipE;
import X.C1G8Y;
import X.C1G8Z;
import X.C1I1P;
import X.C1I1Q;
import X.C1I1T;
import X.InterfaceC1268560j0V;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.block.service.IBlockCheckService;
import com.ss.android.ugc.aweme.exit.ExitReasonServiceImpl;
import com.ss.android.ugc.aweme.exit.service.IExitReasonService;
import com.ss.android.ugc.aweme.experiment.BlockReliefTaskOptAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class BlockCheckTask implements LegoTask {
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
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        if (((Boolean) BlockReliefTaskOptAB.LIZ.getValue()).booleanValue()) {
            return WorkType.BACKGROUND;
        }
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        IExitReasonService iExitReasonServiceLIZIZ;
        if (BlockCheckGlobalAB.LIZ().LJII() > 0) {
            IBlockCheckService iBlockCheckServiceLJI = BlockCheckServiceImpl.LJI();
            C1I1Q c1i1q = new C1I1Q();
            c1i1q.LIZ = 1;
            c1i1q.LIZIZ = BlockCheckGlobalAB.LIZ().LJI();
            c1i1q.LIZJ = BlockCheckGlobalAB.LIZ().LIZIZ();
            c1i1q.LIZLLL = BlockCheckGlobalAB.LIZ().LJIIIZ();
            c1i1q.LJ = BlockCheckGlobalAB.LIZ().LJIIIIZZ();
            c1i1q.LJFF = BlockCheckGlobalAB.LIZ().LJ();
            c1i1q.LJI = BlockCheckGlobalAB.LIZ().LJFF();
            c1i1q.LJII = BlockCheckGlobalAB.LIZ().LIZLLL();
            c1i1q.LJIIIIZZ = BlockCheckGlobalAB.LIZ().LIZJ();
            c1i1q.LJIIIZ = BlockCheckGlobalAB.LIZ().LIZ();
            iBlockCheckServiceLJI.LJFF(new C1I1P(c1i1q));
            if (C1261570ipE.LIZIZ()) {
                BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.0it5
                    @Override // X.InterfaceC1268560j0V
                    public final void LJJIL(C1263970it6 c1263970it6) throws JSONException {
                        this.a.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("check_type", c1263970it6.LIZ);
                            jSONObject.put("magic", c1263970it6.LIZIZ);
                            jSONObject.put("time_stamp_ms", c1263970it6.LIZJ);
                            jSONObject.put("block_duration_ms", c1263970it6.LJFF);
                            jSONObject.put("block_ratio", c1263970it6.LJI);
                            jSONObject.put("java_used_rate", c1263970it6.LJII);
                            jSONObject.put("strategies", c1263970it6.LJIIIIZZ);
                            C1261570ipE.LJFF(C1282220jMX.LJJJIL, System.currentTimeMillis(), jSONObject, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.blo.BlockCheckTask", "reportBlockEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        if (Jarvis.LIZIZ()) {
            BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.0io7
                @Override // X.InterfaceC1268560j0V
                public final void LJJIL(C1263970it6 c1263970it6) {
                    C1259250ilU.i.LIZ();
                }
            });
        }
        if (BlockCheckBootAB.LIZ().LIZIZ()) {
            IBlockCheckService iBlockCheckServiceLJI2 = BlockCheckServiceImpl.LJI();
            C1I1Q c1i1q2 = new C1I1Q();
            c1i1q2.LIZ = 2;
            c1i1q2.LIZIZ = BlockCheckBootAB.LIZ().LJII();
            c1i1q2.LIZJ = BlockCheckBootAB.LIZ().LIZJ();
            c1i1q2.LIZLLL = BlockCheckBootAB.LIZ().LJIIIZ();
            c1i1q2.LJ = BlockCheckBootAB.LIZ().LJIIIIZZ();
            c1i1q2.LJFF = BlockCheckBootAB.LIZ().LJFF();
            c1i1q2.LJI = BlockCheckBootAB.LIZ().LJI();
            c1i1q2.LJII = BlockCheckBootAB.LIZ().LJ();
            c1i1q2.LJIIIIZZ = BlockCheckBootAB.LIZ().LIZLLL();
            c1i1q2.LJIIIZ = BlockCheckBootAB.LIZ().LIZ();
            iBlockCheckServiceLJI2.LJFF(new C1I1P(c1i1q2));
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckTask.2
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
                public final String key() {
                    return "BootBlockCheck";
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
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    BlockCheckServiceImpl.LJI().LIZIZ();
                }
            });
            transaction.commit();
        }
        Lazy lazy = ExitReasonAB.LIZIZ;
        if (((C1I1T) lazy.getValue()).LIZIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IExitReasonService.class, false);
            if (serviceFromMap != null) {
                iExitReasonServiceLIZIZ = (IExitReasonService) serviceFromMap;
            } else {
                iExitReasonServiceLIZIZ = ExitReasonServiceImpl.LIZIZ();
            }
            C1G8Z c1g8z = new C1G8Z();
            c1g8z.LIZ = ((C1I1T) lazy.getValue()).LJ();
            c1g8z.LIZIZ = ((C1I1T) lazy.getValue()).LIZ();
            c1g8z.LIZJ = ((C1I1T) lazy.getValue()).LIZLLL();
            c1g8z.LIZLLL = ((C1I1T) lazy.getValue()).LIZJ();
            iExitReasonServiceLIZIZ.LIZ(context, new C1G8Y(c1g8z));
        }
    }
}
