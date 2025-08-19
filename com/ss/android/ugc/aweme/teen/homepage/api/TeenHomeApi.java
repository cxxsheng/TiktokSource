package com.ss.android.ugc.aweme.teen.homepage.api;

import X.C1314940kDJ;
import com.bytedance.retrofit2.http.GET;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.teen.homepage.model.TeenContentPreferWeightStateResponse;
import com.ss.android.ugc.aweme.teen.homepage.model.TeenInterestChannelListResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes22.dex */
public interface TeenHomeApi {
    public static final Companion LIZ = Companion.LIZJ;

    @GET("/aweme/v1/minor/parent/manage/prefer/get/")
    Observable<TeenContentPreferWeightStateResponse> getContentPreferWeightState();

    @GET("/aweme/v1/minor/ky_teen/interest/channel/list/")
    Deferred<TeenInterestChannelListResponse> interestChannelList();

    public static final class Companion implements TeenHomeApi {
        public static final /* synthetic */ Companion LIZJ = new Companion();
        public final /* synthetic */ TeenHomeApi LIZIZ;

        @Override // com.ss.android.ugc.aweme.teen.homepage.api.TeenHomeApi
        @GET("/aweme/v1/minor/parent/manage/prefer/get/")
        public Observable<TeenContentPreferWeightStateResponse> getContentPreferWeightState() {
            return this.LIZIZ.getContentPreferWeightState();
        }

        @Override // com.ss.android.ugc.aweme.teen.homepage.api.TeenHomeApi
        @GET("/aweme/v1/minor/ky_teen/interest/channel/list/")
        public Deferred<TeenInterestChannelListResponse> interestChannelList() {
            return this.LIZIZ.interestChannelList();
        }

        public Companion() {
            C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
            String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
            this.LIZIZ = (TeenHomeApi) c1314940kDJ.create(API_URL_PREFIX_SI).create(TeenHomeApi.class);
        }
    }
}
