package com.ss.android.ugc.aweme.ml.video.channel.dislike.network;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class MLChannelDislikeApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/dislike/dimension/update")
        Object cancelDislikeItem(@FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Object dislikeItem(@FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);
    }
}
