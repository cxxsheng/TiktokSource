package com.bytedance.timon_monitor_impl.fuse;

import X.C0ITF;
import X.C1243720iMR;
import X.C1245210iOq;
import X.C1246130iQK;
import X.C1246500iQv;
import X.C471510IUg;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.scene.ScenesDetector;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS117S0201000_27;
import kotlin.jvm.internal.ALambdaS171S0101000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RunningProcessFuseSystem implements TimonSystem {
    public static final Map<Integer, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(10000001, "importanceReasonComponent"), TuplesKt.to(10000002, "importanceReasonPid"));

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ClarkeTechSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        boolean zLJI;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            int iLIZ = ((C1246130iQK) c0itfLIZLLL).LIZ();
            if (ScenesDetector.LIZLLL == null) {
                zLJI = false;
            } else {
                zLJI = ScenesDetector.LJI();
            }
            if (zLJI || !TMEnv.LJIJJLI) {
                return true;
            }
            Map<Integer, String> map = LIZ;
            if (map.keySet().contains(Integer.valueOf(iLIZ))) {
                Throwable th = new Throwable("在隐私弹窗前不可使用");
                CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = C471510IUg.LIZ;
                C471510IUg.LIZ(new ALambdaS171S0101000_27(iLIZ, th, 0));
                C1243720iMR.LIZJ("ProcessUtils", Intrinsics.stringPlus(map.get(Integer.valueOf(iLIZ)), "在隐私弹窗前不可使用"));
            }
            if (iLIZ == 10000003) {
                Throwable th2 = new Throwable("importance 隐私弹窗前使用");
                CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList2 = C471510IUg.LIZ;
                C471510IUg.LIZ(new ALambdaS171S0101000_27(iLIZ, th2, 1));
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        boolean zLJI;
        if (ScenesDetector.LIZLLL == null) {
            zLJI = false;
        } else {
            zLJI = ScenesDetector.LJI();
        }
        if (zLJI) {
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            int iLIZ = ((C1246130iQK) c0itfLIZLLL).LIZ();
            if (iLIZ != 101303 || !TMEnv.LJIJJLI) {
                return true;
            }
            Pair pairLIZIZ = C1246500iQv.LIZIZ();
            boolean zBooleanValue = ((Boolean) pairLIZIZ.getFirst()).booleanValue();
            List list = (List) pairLIZIZ.getSecond();
            if (!zBooleanValue) {
                return true;
            }
            if (ScenesDetector.LIZLLL == null) {
                Throwable th = new Throwable("未注册隐私政策同意状态自动替换");
                CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = C471510IUg.LIZ;
                C471510IUg.LIZ(new ALambdaS117S0201000_27(iLIZ, th, list, 2));
                C1243720iMR.LIZJ("ProcessUtils", "未注册隐私政策同意状态自动替换");
            }
            timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(list, true, true));
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
