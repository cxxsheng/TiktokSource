package com.bytedance.ies.ugc.aweme.slides.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes28.dex */
public final class SlidesClipsApi {
    public static final SlidesClipsApi LIZ = new SlidesClipsApi();
    public static final RealApi LIZIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/v1/aweme/clips/")
        Observable<SlidesClipsResponse> getClips(@QueryMap SlidesClipsParam slidesClipsParam);
    }

    public final Observable<SlidesClipsResponse> getClips(@QueryMap SlidesClipsParam slidesClipsParam) {
        return LIZIZ.getClips(slidesClipsParam);
    }
}
