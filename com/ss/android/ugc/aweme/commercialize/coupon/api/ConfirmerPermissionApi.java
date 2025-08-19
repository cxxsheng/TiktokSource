package com.ss.android.ugc.aweme.commercialize.coupon.api;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public final class ConfirmerPermissionApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v2/saiyan/coupon/confirmer/permission/")
        Task<ConfirmerPermission> getConfirmerPermission();
    }

    public static Task LIZ() {
        return LIZ.getConfirmerPermission();
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
