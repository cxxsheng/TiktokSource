package com.ss.android.ugc.aweme.loginterceptor;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.LogInterceptorABData;
import com.ss.android.ugc.aweme.experiment.LogInterceptorInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("performance_log_opt")
/* loaded from: classes21.dex */
public final class PerformanceLogOpt extends AbstractConfigContainer {
    public static final PerformanceLogOpt LIZJ = new PerformanceLogOpt();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1295));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1294));
    public static final String LJFF = "performance_log_enable";
    public static final String LJI = "performance_log_map";

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final String LIZJ() {
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final String LIZLLL() {
        return LJI;
    }

    @Override // X.InterfaceC320020CZp
    public final Map<String, LogInterceptorInfo> LIZ() {
        return (Map) LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final LogInterceptorABData LIZIZ() {
        return (LogInterceptorABData) LJ.getValue();
    }
}
