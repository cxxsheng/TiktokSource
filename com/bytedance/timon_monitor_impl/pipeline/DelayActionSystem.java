package com.bytedance.timon_monitor_impl.pipeline;

import X.C0ITE;
import X.C0ITF;
import android.os.Handler;
import android.os.Message;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class DelayActionSystem implements TimonSystem {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(297));

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "DelayActionSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        LIZ(timonEntity);
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        LIZ(timonEntity);
        return true;
    }

    public static void LIZ(TimonEntity timonEntity) {
        List<Function0<Unit>> list;
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C0ITE.class);
        if (!(c0itfLIZIZ instanceof C0ITE)) {
            c0itfLIZIZ = null;
        }
        C0ITE c0ite = (C0ITE) c0itfLIZIZ;
        if (c0ite == null || (list = c0ite.a) == null || list.isEmpty()) {
            return;
        }
        c0ite.a = null;
        Message messageObtain = Message.obtain();
        messageObtain.obj = list;
        ((Handler) LIZ.getValue()).sendMessage(messageObtain);
    }
}
