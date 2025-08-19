package com.bytedance.timon_monitor_impl.basicpipline;

import O.O;
import X.C1246170iQO;
import X.C1246440iQp;
import X.C1246470iQs;
import android.os.SystemClock;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_impl.basicpipline.RuleEngineHardCodeSystem;
import com.bytedance.timonbase.pipeline.TimonBasicModeCenter;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ApiBasicModePipeline extends TimonPipeline {
    public static final ApiBasicModePipeline INSTANCE;

    public static final class AsyncReportPipeline extends TimonPipeline {
        public AsyncReportPipeline() {
            super("AsyncReportPipeline");
        }

        @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
        public final boolean postInvoke(TimonEntity timonEntity) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, timonEntity, 23));
            return true;
        }

        @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
        public final boolean preInvoke(TimonEntity timonEntity) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, timonEntity, 24));
            return true;
        }
    }

    public ApiBasicModePipeline() {
        super("ApiBasicModePipeline");
    }

    static {
        ApiBasicModePipeline apiBasicModePipeline = new ApiBasicModePipeline();
        INSTANCE = apiBasicModePipeline;
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, new TimonSystem() { // from class: X.0iOZ
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "BasicFastPass";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                return TimonBasicModeCenter.LJI;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                if (SystemClock.elapsedRealtime() % TimonBasicModeCenter.LIZLLL == 0) {
                    return true;
                }
                return false;
            }
        }, (String) null, false, (Function0) null, 14, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, (TimonSystem) new BasicSkipFilterSystem(), "BasicFastPass", false, (Function0) null, 12, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, new TimonSystem() { // from class: X.0iRS
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "RuleParamsBuilder";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                timonEntity.LIZ(C1246420iQn.class, LIZ(timonEntity, true));
                return true;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                if (c0itfLIZLLL != null) {
                    C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246420iQn.class);
                    String strC = null;
                    if (!(c0itfLIZIZ instanceof C1246420iQn)) {
                        c0itfLIZIZ = null;
                    }
                    C1246420iQn c1246420iQnLIZ = (C1246420iQn) c0itfLIZIZ;
                    if (c1246420iQnLIZ == null) {
                        c1246420iQnLIZ = LIZ(timonEntity, false);
                    }
                    Lazy lazy = RuleEngineHardCodeSystem.LIZ;
                    timonEntity.LIZ(C1246420iQn.class, C1246420iQn.LIZIZ(c1246420iQnLIZ, (String) RuleEngineHardCodeSystem.LIZ.getValue()));
                    String str = c1246130iQK.c;
                    if (str != null) {
                        new StringBuilder();
                        String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1, str.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        strC = O.C(strSubstring, "_", c1246130iQK.d, "_Detected");
                    }
                    Throwable th = new Throwable("SensitiveApiException");
                    String strC2 = O.C("PnS-", c1246420iQnLIZ.c);
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                    String name = threadCurrentThread.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
                    if (strC == null) {
                        strC = "";
                    }
                    timonEntity.LIZ(C1246450iQq.class, new C1246450iQq(th, strC2, name, null, null, strC, null, null, null, 952));
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:104:0x0192  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:110:0x01b0  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x01ce  */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0156  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C1246420iQn LIZ(com.bytedance.timon.pipeline.TimonEntity r16, boolean r17) {
                /*
                    Method dump skipped, instructions count: 678
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1246830iRS.LIZ(com.bytedance.timon.pipeline.TimonEntity, boolean):X.0iQn");
            }
        }, "BasicSkipFilterSystem", false, (Function0) null, 12, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, (TimonSystem) new AheadCacheSystem(), "BasicSkipFilterSystem", false, (Function0) AFLambdaS325S0000000_27.get$arr$(346), 4, (Object) null);
        RuleEngineHardCodeSystem ruleEngineHardCodeSystem = RuleEngineHardCodeSystem.LIZLLL;
        TimonSystem.InvokeType invokeType = TimonSystem.InvokeType.PRE_INVOKE;
        TimonSystem timonSystemLIZ = C1246170iQO.LIZ(ruleEngineHardCodeSystem, invokeType);
        TimonSystem.InvokeType invokeType2 = TimonSystem.InvokeType.POST_INVOKE;
        TimonSystem timonSystemLIZ2 = C1246170iQO.LIZ(ruleEngineHardCodeSystem, invokeType2);
        AsyncReportPipeline asyncReportPipeline = new AsyncReportPipeline();
        TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, timonSystemLIZ2, (String) null, false, (Function0) null, 14, (Object) null);
        C1246440iQp c1246440iQp = C1246440iQp.LIZ;
        TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, (TimonSystem) c1246440iQp, timonSystemLIZ2.name(), false, (Function0) null, 12, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, (TimonSystem) new C1246470iQs(), timonSystemLIZ2.name(), false, (Function0) null, 12, (Object) null);
        AsyncReportPipeline asyncReportPipeline2 = new AsyncReportPipeline();
        TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline2, (TimonSystem) c1246440iQp, (String) null, false, (Function0) null, 14, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline2, (TimonSystem) new C1246470iQs(), (String) null, false, (Function0) null, 14, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, CollectionsKt__CollectionsKt.listOf((Object[]) new TimonSystem[]{timonSystemLIZ, C1246170iQO.LIZ(asyncReportPipeline, invokeType2)}), "BasicSkipFilterSystem", false, (Function0) AFLambdaS325S0000000_27.get$arr$(347), 4, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) apiBasicModePipeline, C1246170iQO.LIZ(asyncReportPipeline2, invokeType), timonSystemLIZ.name(), false, (Function0) null, 12, (Object) null);
        apiBasicModePipeline.markInitialed();
    }

    @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
    public boolean postInvoke(TimonEntity timonEntity) {
        if (!getInitialed().get()) {
            return false;
        }
        traverseSystem("pipeline_root", new ALambdaS904S0100000_20(timonEntity, 95));
        return false;
    }

    @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
    public boolean preInvoke(TimonEntity timonEntity) {
        if (!getInitialed().get()) {
            return false;
        }
        traverseSystem("pipeline_root", new ALambdaS904S0100000_20(timonEntity, 96));
        return false;
    }
}
