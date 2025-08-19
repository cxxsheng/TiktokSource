package com.bytedance.ies.ugc.aweme.network.ext;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RetrofitFactoryExtKt {
    public static final IRetrofitFactory LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin, "getService(...)");
        return iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin;
    }

    public static final IRetrofit createRetrofit(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        IRetrofit iRetrofitCreate = LIZ().create(str);
        Intrinsics.checkNotNullExpressionValue(iRetrofitCreate, "create(...)");
        return iRetrofitCreate;
    }

    public static final IBuilder createRetrofitBuilder(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        IBuilder iBuilderCreateBuilder = LIZ().createBuilder(str);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        return iBuilderCreateBuilder;
    }
}
