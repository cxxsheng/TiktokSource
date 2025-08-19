package com.ss.android.ugc.aweme.enterprise.profile;

import X.C407530Frg;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class EnterpriseAppInfoApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v1/saiyan/app/pkg/info/")
        Task<C407530Frg> getAppPackageInfo(@Query("sec_to_uid") String str, @Query("url") String str2);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
