package com.ss.android.ugc.aweme.duet.model;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public interface DuetAwemeApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/duet/aweme/")
    ListenableFuture<DuetAwemeList> queryDuetAwemeList(@Query("aweme_id") String str, @Query("enter_from") String str2, @Query("count") int i, @Query("cursor") int i2);

    @GET("/aweme/v1/duet/detail/")
    ListenableFuture<DuetDetailResponse> queryDuetDetail(@Query("aweme_id") String str, @Query("enter_from") String str2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final DuetDetailResponse queryDuetDetail(@Query("aweme_id") String str, @Query("enter_from") String str2) {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(DuetAwemeApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ListenableFuture<DuetDetailResponse> listenableFutureQueryDuetDetail = ((DuetAwemeApi) objCreate).queryDuetDetail(str, str2);
            if (listenableFutureQueryDuetDetail != null) {
                return listenableFutureQueryDuetDetail.get();
            }
            return null;
        }
    }
}
