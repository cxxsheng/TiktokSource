package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C01O9;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes2.dex */
public interface AICreationQueueRequestApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<AICreationQueueRequestApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(508));
    }

    @FormUrlEncoded
    @POST("/media/api/pic/batch_cancel_task_v2")
    Observable<C01O9> cancelTask(@Field("req_key") String str, @Field("task_ids") String str2);
}
