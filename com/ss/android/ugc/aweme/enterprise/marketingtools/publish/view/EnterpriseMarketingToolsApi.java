package com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view;

import X.AnonymousClass0876;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EnterpriseMarketingToolsApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v1/saiyan/marketing/tools/check/")
        Task<AnonymousClass0876> fetchInfo();
    }

    public static Task LIZ() {
        return LIZ.fetchInfo();
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
