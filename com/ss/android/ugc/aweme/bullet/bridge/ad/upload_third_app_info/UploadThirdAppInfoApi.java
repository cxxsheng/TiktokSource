package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class UploadThirdAppInfoApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @POST("/web-api/v1/coldstart/")
        Deferred<UploadThirdAppInfoResponse> uploadThirdAppInfoAsync(@Body UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://playable.oceanengine.com").build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
