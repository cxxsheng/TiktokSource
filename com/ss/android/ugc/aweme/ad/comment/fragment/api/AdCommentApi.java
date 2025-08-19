package com.ss.android.ugc.aweme.ad.comment.fragment.api;

import X.C1066130dk0;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.AppAdCommentModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.DiggResultModel;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes18.dex */
public interface AdCommentApi {
    public static final C1066130dk0 LIZ = C1066130dk0.LIZ;

    @GET("https://ad.zijieapi.com/api/ad/v1/convert/feedback/list/")
    Observable<AppAdCommentModel> getCommentList(@Query("creative_id") Long l, @Query("page_no") int i, @Query("page_size") int i2, @Query("feedback_tag") String str, @Query("pinned_ids") Long l2, @Query("show_ad_info") Boolean bool, @Query("is_soft_ad") Boolean bool2, @Query("item_id") String str2);

    @POST("https://ad.zijieapi.com/api/ad/v1/convert/feedback/digg/")
    Observable<DiggResultModel> praiseComment(@Body RequestBody requestBody);
}
