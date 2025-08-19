package com.ss.android.ugc.aweme.c2page.impl.dislike.model;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class C2RecDislikeApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/dislike/dimension/update")
        Object cancelDislikeItem(@FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Object dislikeItem(@FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);
    }

    public static Object LIZ(FeedDislikeParam feedDislikeParam, Continuation continuation) {
        if (feedDislikeParam.LJ) {
            RealApi realApi = LIZ;
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.put("room_id", feedDislikeParam.LJFF);
            concurrentHashMap.put("enter_method", "double_cover");
            concurrentHashMap.put("enter_from_merge", feedDislikeParam.LJII);
            return realApi.cancelDislikeItem(concurrentHashMap, continuation);
        }
        return LIZ.cancelDislikeItem(feedDislikeParam.LIZLLL, continuation);
    }
}
