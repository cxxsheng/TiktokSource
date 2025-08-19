package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import X.C087Y;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public final class CommentApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/ug/lite/excitation_ad/comment/detail")
        Observable<C087Y> getCommentDetail(@Query("aggr_income_id") String str);
    }
}
