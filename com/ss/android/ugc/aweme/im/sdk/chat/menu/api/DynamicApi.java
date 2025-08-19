package com.ss.android.ugc.aweme.im.sdk.chat.menu.api;

import X.C1723660uqX;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface DynamicApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("im/service/component/click")
    Observable<BaseResponse> clickDynamicItem(@Body C1723660uqX c1723660uqX);

    @GET("im/service/dynamic_component_info/get")
    ListenableFuture<DynamicComponentResponse> getDynamicInfo(@Query(Scene.SCENE_SERVICE) String str, @Query("req_components") String str2, @Query("req_ext") Map<String, String> map, @Query("conversation_type") Integer num, @Query("group_id") String str3, @Query("to_sec_user_id") String str4);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DynamicApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(614));

        public static DynamicApi LIZ() {
            DynamicApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
