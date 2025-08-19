package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network;

import X.C19885112kQ;
import com.bytedance.bdp.service.plug.network.ttnet.BdpTTNetRetrofitApi;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BdpAwemeRetrofitCall extends C19885112kQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpAwemeRetrofitCall(BdpHostRequest request) {
        super(request);
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.C19885112kQ
    public BdpTTNetRetrofitApi generateTTNetApi(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return (BdpTTNetRetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).needCommonParams(getRequest().getAddHostCommonParams()).needInterceptor(getRequest().getAddHostCommonParams()).build().create(BdpTTNetRetrofitApi.class);
    }
}
