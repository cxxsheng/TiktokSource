package com.ss.android.ugc.aweme.newdetail.component.feed.coi.feedback;

import X.AnonymousClass1669;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class CoiFeedbackModel {
    public static final /* synthetic */ int LIZ = 0;

    public interface PoiCoiFeedbackApi {
        public static final AnonymousClass1669 LIZ = AnonymousClass1669.LIZ;

        @POST("/aweme/v1/poi_api/poi_coi_feedback/")
        Observable<BaseResponse> sendFeedbackInfo(@Query("timestamp") long j, @Query("feedback_info") String str);
    }
}
