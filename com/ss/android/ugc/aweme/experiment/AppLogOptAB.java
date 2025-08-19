package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer;
import com.ss.android.ugc.aweme.utils.AppLogOptHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("app_log_opt_interceptor_v2")
/* loaded from: classes21.dex */
public final class AppLogOptAB extends AbstractConfigContainer {
    public static final AppLogOptAB LIZJ = new AppLogOptAB();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(602));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(601));
    public static final String LJFF = "app_log_interceptor_enable";
    public static final String LJI = "app_log_interceptor_map";

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final String LIZJ() {
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final String LIZLLL() {
        return LJI;
    }

    public static boolean LJI() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC320020CZp
    public final Map<String, LogInterceptorInfo> LIZ() {
        Lazy lazy = AppLogOptHelper.LIZ;
        return (Map) AppLogOptHelper.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.loginterceptor.AbstractConfigContainer
    public final LogInterceptorABData LIZIZ() {
        return (LogInterceptorABData) LJ.getValue();
    }
}
