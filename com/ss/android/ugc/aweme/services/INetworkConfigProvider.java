package com.ss.android.ugc.aweme.services;

import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface INetworkConfigProvider {
    public static final Companion Companion = Companion.$$INSTANCE;

    List<Interceptor> getBusinessInterceptors();

    NetworkPartnerGroup injectBusinessPartners(NetworkPartnerGroup networkPartnerGroup);

    NetworkPartnerGroup injectCommonParamPartners(NetworkPartnerGroup networkPartnerGroup);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Lazy<INetworkConfigProvider> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(737));

        public final INetworkConfigProvider getINSTANCE() {
            INetworkConfigProvider value = INSTANCE$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
