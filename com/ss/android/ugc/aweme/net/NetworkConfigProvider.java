package com.ss.android.ugc.aweme.net;

import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.services.INetworkConfigProvider;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkConfigProvider implements INetworkConfigProvider {
    public static volatile NetworkConfigProvider LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1308));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1307));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(379));

    public static NetworkConfigProvider LIZ() {
        if (LIZLLL == null) {
            synchronized (NetworkConfigProvider.class) {
                if (LIZLLL == null) {
                    LIZLLL = new NetworkConfigProvider();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.INetworkConfigProvider
    public final List<Interceptor> getBusinessInterceptors() {
        return (List) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.INetworkConfigProvider
    public final NetworkPartnerGroup injectBusinessPartners(NetworkPartnerGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        group.LIZIZ((NetworkPartnerGroup) this.LIZIZ.getValue());
        return group;
    }

    @Override // com.ss.android.ugc.aweme.services.INetworkConfigProvider
    public final NetworkPartnerGroup injectCommonParamPartners(NetworkPartnerGroup group) {
        Intrinsics.checkNotNullParameter(group, "group");
        group.LIZIZ((NetworkPartnerGroup) this.LIZ.getValue());
        return group;
    }
}
