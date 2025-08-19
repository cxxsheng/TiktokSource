package com.ss.android.ugc.aweme.im.sdk.workbench;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailModel;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public interface WorkBenchApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/im/work/space/mark_del")
    Observable<BaseResponse> deleteWorkBenchConv(@Query("del_type") int i, @Query("source_type") int i2, @Query("tar_id") String str);

    @GET("/aweme/v1/im/work/space")
    Observable<WorkBenchModel> getWorkBench();

    @GET("/aweme/v1/im/work/space/detail")
    Observable<WorkBenchDetailModel> getWorkBenchDetail(@Query("space_type") int i, @Query("mission_source") int i2, @Query("mission_status") int i3, @Query("cursor") long j);

    @GET("/aweme/v1/im/work/space/mute")
    Observable<BaseResponse> muteWorkBench(@Query("card_type") int i, @Query("mute_status") int i2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<WorkBenchApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(732));

        public static WorkBenchApi LIZ() {
            return LIZIZ.getValue();
        }
    }
}
