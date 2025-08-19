package com.ss.android.ugc.aweme.im.utils;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public interface IIMNoticeClickSpanApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IIMNoticeClickSpanApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(349));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/im/service_event_api/click_notice")
    Observable<BaseResponse> notifyNoticeClickToServer(@Field("im_req_param") String str, @Field("biz_req_param") String str2);
}
