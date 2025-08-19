package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api;

import X.C1078990e4k;
import X.C368400EPr;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes31.dex */
public interface PrivateChatManagementApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PrivateChatManagementApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(603));
    }

    @POST("im/keyword_reply/delete")
    Observable<BaseResponse> deleteKeyWordReplyInfo(@Body C368400EPr c368400EPr);

    @GET("im/keyword_reply/get")
    Observable<KeyWordReplyListResponse> getKeyWordReplyList();

    @GET("im/message/management/config")
    Observable<PrivateChatManagementConfigResponse> getPrivateManagementConfig();

    @POST("im/keyword_reply/save")
    Observable<BaseResponse> saveKeyWordReplyInfo(@Body C1078990e4k c1078990e4k);
}
