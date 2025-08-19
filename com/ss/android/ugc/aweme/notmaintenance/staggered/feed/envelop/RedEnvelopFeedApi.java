package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop;

import X.C411650FyK;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public final class RedEnvelopFeedApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ, C411650FyK.LIZ()).create(RetrofitApi.class);

    public interface RetrofitApi {
        @GET("aweme/v1/activity/ugc/red_packet/feed/")
        ListenableFuture<RedEnvelopeResponse> fetchCollectionList(@QueryMap Map<String, String> map);
    }
}
