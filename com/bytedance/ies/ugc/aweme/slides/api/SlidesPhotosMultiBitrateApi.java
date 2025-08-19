package com.bytedance.ies.ugc.aweme.slides.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesPhotosMultiBitrateParam;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.familiar.feed.slides.model.SlidesPhotosMultiBitrateResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes12.dex */
public final class SlidesPhotosMultiBitrateApi {
    public static final SlidesPhotosMultiBitrateApi LIZ = new SlidesPhotosMultiBitrateApi();
    public static final RealApi LIZIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/v1/images/load_more/")
        Observable<SlidesPhotosMultiBitrateResponse> getPhotosMultiBitrateList(@QueryMap SlidesPhotosMultiBitrateParam slidesPhotosMultiBitrateParam);
    }

    public final Observable<SlidesPhotosMultiBitrateResponse> getPhotosMultiBitrateList(@QueryMap SlidesPhotosMultiBitrateParam slidesPhotosMultiBitrateParam) {
        return LIZIZ.getPhotosMultiBitrateList(slidesPhotosMultiBitrateParam);
    }
}
