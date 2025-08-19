package com.ss.android.ugc.aweme.relation.mate.operate;

import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.BatchAddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.RemoveMateResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface OperateMateApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<OperateMateApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(649));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/mate/commit/batch/")
    Object batchCommit(@Field("user_ids") String str, @Field("apply_message") String str2, @Field("from") int i, @Field("from_pre") int i2, @Field("channel_id") int i3, @Field("from_action") int i4, Continuation<? super BatchAddMateResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/mate/commit/")
    Object commit(@Field("user_id") String str, @Field("action_type") int i, @Field("apply_message") String str2, @Field("from") int i2, @Field("from_pre") int i3, @Field("channel_id") int i4, @Field("from_action") int i5, Continuation<? super AddMateResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/mate/delete/")
    Object delete(@Field("user_id") String str, Continuation<? super RemoveMateResponse> continuation);
}
