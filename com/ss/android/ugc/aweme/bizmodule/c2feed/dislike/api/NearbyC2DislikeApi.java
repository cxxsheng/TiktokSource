package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class NearbyC2DislikeApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Observable<BaseResponse> dislikeItem(@FieldMap Map<String, String> map);
    }
}
