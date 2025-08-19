package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes31.dex */
public interface SelfFansBatchOperationApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SelfFansBatchOperationApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(537));
    }

    @GET("im/group/batch/manage/info")
    Observable<BatchInfoResponse> batchInfo();

    @FormUrlEncoded
    @POST("im/group/batch/manage/settings/set")
    Observable<BatchSetResultResponse> batchSet(@Field("group_id_list") String str, @Field("update_value_type") int i, @Field("update_value") String str2);
}
