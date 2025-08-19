package com.bytedance.android.sif.sec;

import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ttnet.utils.RetrofitUtils;
import kotlin.jvm.internal.AFLambdaS486S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SccConfigProvider {
    public static HybridSecureConfig LIZ() {
        HybridSecureConfig.Builder builder = new HybridSecureConfig.Builder();
        builder.createDenyView(AFLambdaS486S0000000_28.get$arr$(0));
        builder.createNoticeView(AFLambdaS486S0000000_28.get$arr$(1));
        builder.networkDepend(new INetworkDepend() { // from class: X.0pfu
            @Override // com.bytedance.ies.bullet.base.depend.INetworkDepend
            public final <T> T create(String baseUrl, Class<T> api) {
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(api, "api");
                return (T) RetrofitUtils.createSsService(baseUrl, api);
            }
        });
        SccConfig.Builder builder2 = new SccConfig.Builder();
        builder2.enableScc(true);
        builder.sccConfig(builder2.build());
        return builder.build();
    }
}
