package com.ss.android.ugc.aweme.im.incentive_chat.impl.task;

import X.C021I;
import X.C1FZR;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import retrofit2.http.Body;

/* loaded from: classes47.dex */
public interface TaskApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<TaskApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(353));
    }

    @POST("/polaris/task/mget_task_view")
    Observable<C1FZR> getTaskView(@Body C021I c021i);
}
