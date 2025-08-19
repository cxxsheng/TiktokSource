package com.ss.android.ugc.aweme.commerce.sdk.image;

import X.C037Q;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.BuildersKt;

@ABKey("ec_image_multi_hosts_opt_config")
/* loaded from: classes45.dex */
public final class ECImageDynamicHostsOptConfigExperiment {
    public static volatile boolean LIZIZ;

    @Group("默认")
    public static final C037Q LIZ = new C037Q(0, 0, 0L, 0, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(235));

    public static Object LIZ(Continuation continuation) {
        if (!LIZIZ) {
            return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ECImageDynamicHostsOptConfigExperiment$value$5(null), continuation);
        }
        return LIZJ.getValue();
    }
}
