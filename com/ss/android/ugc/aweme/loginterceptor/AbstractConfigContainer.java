package com.ss.android.ugc.aweme.loginterceptor;

import X.InterfaceC320020CZp;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.LogInterceptorABData;
import com.ss.android.ugc.aweme.experiment.LogInterceptorInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public abstract class AbstractConfigContainer implements InterfaceC320020CZp {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1293));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 207));

    public abstract LogInterceptorABData LIZIZ();

    public abstract String LIZJ();

    public abstract String LIZLLL();

    public final Keva LJ() {
        return (Keva) this.LIZ.getValue();
    }

    public final void LJFF() {
        LogInterceptorABData logInterceptorABDataLIZIZ = LIZIZ();
        if (logInterceptorABDataLIZIZ == null) {
            LJ().storeBoolean(LIZJ(), false);
            LJ().storeString(LIZLLL(), "");
            return;
        }
        LJ().storeBoolean(LIZJ(), logInterceptorABDataLIZIZ.getEnable());
        List<LogInterceptorInfo> logInterceptorInfo = logInterceptorABDataLIZIZ.getLogInterceptorInfo();
        if (logInterceptorInfo != null && !logInterceptorInfo.isEmpty()) {
            LJ().storeString(LIZLLL(), GsonUtil.toJson(logInterceptorInfo));
        } else {
            LJ().storeString(LIZLLL(), "");
        }
    }
}
