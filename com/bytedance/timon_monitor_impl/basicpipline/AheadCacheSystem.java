package com.bytedance.timon_monitor_impl.basicpipline;

import X.C0ITF;
import X.C1246420iQn;
import X.C471510IUg;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* loaded from: classes21.dex */
public final class AheadCacheSystem implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "AheadCache";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return false;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246420iQn.class);
        if (!(c0itfLIZIZ instanceof C1246420iQn)) {
            c0itfLIZIZ = null;
        }
        C1246420iQn c1246420iQn = (C1246420iQn) c0itfLIZIZ;
        if (c1246420iQn != null) {
            CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = C471510IUg.LIZ;
            ALambdaS552S0200000_27 aLambdaS552S0200000_27 = new ALambdaS552S0200000_27(c1246420iQn, timonEntity, 22);
            if (TMEnv.LJIILL) {
                aLambdaS552S0200000_27.invoke();
                return true;
            }
            CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList2 = C471510IUg.LIZIZ;
            if (copyOnWriteArrayList2.size() >= 40) {
                return true;
            }
            copyOnWriteArrayList2.add(aLambdaS552S0200000_27);
            return true;
        }
        return false;
    }
}
