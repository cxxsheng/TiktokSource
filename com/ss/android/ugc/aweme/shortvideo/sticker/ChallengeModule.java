package com.ss.android.ugc.aweme.shortvideo.sticker;

import X.C0U4R;
import com.GlobalProxyLancet;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class ChallengeModule {
    public final ChallengeDetailApi LIZ = (ChallengeDetailApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ChallengeDetailApi.class);

    public interface ChallengeDetailApi {
        @GET("/aweme/v1/challenge/detail/")
        ListenableFuture<ChallengeDetail> fetchChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);

        @GET("/aweme/v1/commerce/challenge/detail/")
        ListenableFuture<ChallengeDetail> fetchCommerceChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);
    }

    public final void LIZ(String str, final C0U4R c0u4r) {
        FutureCallback<ChallengeDetail> futureCallback = new FutureCallback<ChallengeDetail>() { // from class: X.0L3x
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(ChallengeDetail challengeDetail) {
                c0u4r.accept(challengeDetail);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                c0u4r.accept(null);
            }
        };
        if (!CommerceChallengeServiceImpl.LJJ().LJIIJ(str) && !CommerceChallengeServiceImpl.LJJ().LJIIJ(null)) {
            Futures.addCallback(this.LIZ.fetchChallengeDetail(str, null, 0, 0), futureCallback, MainThreadExecutor.INSTANCE);
        } else {
            Futures.addCallback(this.LIZ.fetchCommerceChallengeDetail(str, null, 0, 0), futureCallback, MainThreadExecutor.INSTANCE);
        }
    }
}
