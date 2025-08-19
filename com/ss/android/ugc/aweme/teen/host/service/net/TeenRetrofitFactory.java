package com.ss.android.ugc.aweme.teen.host.service.net;

import X.C1315090kDY;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRetrofitFactory implements IRetrofitFactory {
    public static final TeenRetrofitFactory INSTANCE = new TeenRetrofitFactory();

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public IRetrofit create(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IRetrofit iRetrofitBuild = createBuilder(baseUrl).build();
        Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "build(...)");
        return iRetrofitBuild;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public IBuilder createBuilder(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IBuilder iBuilderAddInterceptors = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).addInterceptors(C1315090kDY.LIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderAddInterceptors, "addInterceptors(...)");
        return iBuilderAddInterceptors;
    }
}
