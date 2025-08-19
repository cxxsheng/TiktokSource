package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("app_log_interceptor_v1")
/* loaded from: classes17.dex */
public final class AppLogInterceptorV1AB {

    @Group(isDefault = true, value = "default")
    public static final AppLogInterceptorV1Config LIZ = new AppLogInterceptorV1Config(false, false, SetsKt__SetsKt.emptySet());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(97));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(455));

    public static boolean LIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = LIZJ;
        if (!((AppLogInterceptorV1Config) lazy.getValue()).getEnable()) {
            return false;
        }
        if (!((AppLogInterceptorV1Config) lazy.getValue()).getDisableWhiteSet() && ((Set) LIZIZ.getValue()).contains(event)) {
            return false;
        }
        return true;
    }
}
