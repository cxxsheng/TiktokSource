package com.ss.android.ugc.aweme.miniapp.ad;

import X.InterfaceC1791490wbw;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1 implements InterfaceC1791490wbw {
    public final /* synthetic */ String LIZ = "https://ad.zijieapi.com";

    public final <T> T LIZ(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(this.LIZ).create(service);
    }
}
