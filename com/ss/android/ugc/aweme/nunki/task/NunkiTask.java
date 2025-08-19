package com.ss.android.ugc.aweme.nunki.task;

import X.AnonymousClass1342;
import X.C199997136y;
import X.C816430Vte;
import X.C818850VxY;
import X.InterfaceC20162813o7;
import X.InterfaceC20170413pL;
import android.content.Context;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.ab.SmartPerfLevelConfig;
import com.ss.android.ugc.aweme.nunki.DelaySpreadExp;
import com.ss.android.ugc.aweme.nunki.NunkiConfigAB;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiTask implements LegoTask {
    public final WorkType a;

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
        return this.a;
    }

    public NunkiTask(WorkType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.13pD, X.13pL, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        SmartPerfLevelConfig smartPerfLevelConfigLIZ = AnonymousClass1342.LIZ();
        if (smartPerfLevelConfigLIZ != null && !smartPerfLevelConfigLIZ.getDisable()) {
            C199997136y.LIZJ(context);
        }
        Nunki nunki = C818850VxY.LIZ;
        nunki.LIZIZ().init();
        if (NunkiOptAB.LIZ() && C816430Vte.LIZ) {
            ?? r1 = new InterfaceC20170413pL() { // from class: X.13pD
                @Override // X.InterfaceC20170413pL
                public final void debug() {
                }

                @Override // X.InterfaceC20170413pL
                public final InterfaceC2371191HlC LIZ() {
                    return new InterfaceC2371191HlC() { // from class: X.1CYM
                        @Override // X.InterfaceC2371191HlC
                        public final long LIZ() {
                            return DelaySpreadExp.LIZ().LJFF();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final boolean LIZIZ() {
                            return DelaySpreadExp.LIZ().LIZJ();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final int LIZJ() {
                            return DelaySpreadExp.LIZ().LIZIZ();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final long LIZLLL() {
                            return DelaySpreadExp.LIZ().LJII();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final long LJ() {
                            return DelaySpreadExp.LIZ().LJIIIIZZ();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final long LJFF() {
                            return DelaySpreadExp.LIZ().LIZ();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final long LJI() {
                            return DelaySpreadExp.LIZ().LJ();
                        }

                        @Override // X.InterfaceC2371191HlC
                        public final long LJII() {
                            return DelaySpreadExp.LIZ().LIZLLL();
                        }
                    };
                }

                @Override // X.InterfaceC20170413pL
                public final InterfaceC20169513pC LIZJ() {
                    return new InterfaceC20169513pC() { // from class: X.13pA
                        @Override // X.InterfaceC20169513pC
                        public final C969470bE6 getFeature(String featureKey) {
                            Intrinsics.checkNotNullParameter(featureKey, "featureKey");
                            Object objLJFF = C595102Dq.LIZ().LJFF(featureKey, null);
                            if (objLJFF != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("find nunki feature:");
                                sb.append(objLJFF);
                                NunkiLog.LIZ(StringBuilderCache.release(sb));
                                return new C969470bE6(featureKey, objLJFF.toString(), true);
                            }
                            NunkiLog.LIZ("can't find nunki feature!");
                            return null;
                        }
                    };
                }

                @Override // X.InterfaceC20170413pL
                public final InterfaceC20170313pK LIZLLL() {
                    return new InterfaceC20170313pK() { // from class: X.13pc
                        @Override // X.InterfaceC20170313pK
                        public final C969560bEF LIZ(String key, String infoKey) {
                            NunkiStrategyParam nunkiStrategyParamLIZ;
                            com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyParam nunkiStrategyParamLIZ2;
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(infoKey, "infoKey");
                            if (C818850VxY.LIZ.LIZ().LIZIZ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NunkiV2 NunkiStrategyFiller.getNunkiStrategy(");
                                sb.append(key);
                                sb.append("),infoKey=");
                                sb.append(infoKey);
                                sb.append("_v2");
                                NunkiLog.LIZ(StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(infoKey);
                                sb2.append("_v2");
                                String infoKey2 = StringBuilderCache.release(sb2);
                                Intrinsics.checkNotNullParameter(infoKey2, "infoKey");
                                InterfaceC20172213pd interfaceC20172213pd = (InterfaceC20172213pd) ((LinkedHashMap) C20172813pj.LIZ).get(infoKey2);
                                if (interfaceC20172213pd != null && (nunkiStrategyParamLIZ2 = interfaceC20172213pd.LIZ()) != null && nunkiStrategyParamLIZ2.getConditions() != null) {
                                    if (Intrinsics.areEqual(key, infoKey)) {
                                        return new C969560bEF(key, C20171113pS.LIZ(nunkiStrategyParamLIZ2.getConditions()), C20171113pS.LIZIZ(nunkiStrategyParamLIZ2.getConditions()));
                                    }
                                    List<String> strategies = nunkiStrategyParamLIZ2.getStrategies();
                                    if (strategies != null && strategies.contains(key)) {
                                        return new C969560bEF(key, C20171113pS.LIZ(nunkiStrategyParamLIZ2.getConditions()), C20171113pS.LIZIZ(nunkiStrategyParamLIZ2.getConditions()));
                                    }
                                }
                                return new C969560bEF(key, null, "0");
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NunkiV1 NunkiStrategyFiller.getNunkiStrategy(");
                            sb3.append(key);
                            sb3.append("),infoKey=");
                            sb3.append(infoKey);
                            NunkiLog.LIZ(StringBuilderCache.release(sb3));
                            InterfaceC20172313pe interfaceC20172313pe = (InterfaceC20172313pe) ((LinkedHashMap) C2388221IUf.LIZ).get(infoKey);
                            if (interfaceC20172313pe != null && (nunkiStrategyParamLIZ = interfaceC20172313pe.LIZ()) != null) {
                                if (Intrinsics.areEqual(key, infoKey)) {
                                    return new C969560bEF(key, nunkiStrategyParamLIZ.getConditions(), String.valueOf(nunkiStrategyParamLIZ.getConditionsID()));
                                }
                                List<String> strategies2 = nunkiStrategyParamLIZ.getStrategies();
                                if (strategies2 != null && strategies2.contains(key)) {
                                    return new C969560bEF(key, nunkiStrategyParamLIZ.getConditions(), String.valueOf(nunkiStrategyParamLIZ.getConditionsID()));
                                }
                            }
                            return new C969560bEF(key, null, "0");
                        }
                    };
                }

                @Override // X.InterfaceC20170413pL
                public final InterfaceC20170513pM getLogger() {
                    return new InterfaceC20170513pM() { // from class: X.13pE
                        @Override // X.InterfaceC20170513pM
                        public final void d(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // X.InterfaceC20170513pM
                        public final void e(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                    };
                }

                @Override // X.InterfaceC20170413pL
                public final boolean LIZIZ() {
                    return ((Boolean) NunkiConfigAB.LIZ.getValue()).booleanValue();
                }

                public final boolean LJ() {
                    if (NunkiOptAB.LIZ() && C816430Vte.LIZ) {
                        return true;
                    }
                    return false;
                }
            };
            nunki.getClass();
            if (!nunki.LJII) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                nunki.LJII = true;
                nunki.LIZ = r1;
                Intrinsics.checkNotNull(r1);
                nunki.LJIIIIZZ = r1.LJ();
                NunkiLog.LIZ("Nunki init start!");
                ((InterfaceC20162813o7) nunki.LIZJ.getValue()).init();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Nunki init end! cost:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                NunkiLog.LIZ(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        nunki.LJIIIIZZ = false;
    }
}
