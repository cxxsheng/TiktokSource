package com.ss.android.ugc.aweme.tools.external.ma;

import X.C1277010jE8;
import X.C2248641Ct1;
import X.C818850VxY;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;

/* loaded from: classes40.dex */
public final class MAToolsGroup extends BaseComponentGroup<Object> {
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    public final String LIZLLL() {
        return "MAToolsGroup";
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
    public final void LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZ(new MAPublishComponent());
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(this, 430);
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            C1277010jE8.LIZLLL(aLambdaS832S0100000_1, new ALambdaS209S1100000_33("camera_component", aLambdaS832S0100000_1, 33));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            aLambdaS832S0100000_1.invoke();
        }
        LIZ(new MARecordSceneComponent());
        C2248641Ct1.LIZIZ(new ALambdaS875S0100000_44(this, 547));
    }
}
