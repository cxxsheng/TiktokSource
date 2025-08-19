package com.bytedance.android.shopping.feed.repository.api;

import X.C0DDY;
import X.C339720DDj;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes53.dex */
public interface FeedbackPanelApi {
    public static final C339720DDj LIZ = C339720DDj.LIZ;

    @FormUrlEncoded
    @POST("/ecom/video/feedback_board/")
    Observable<C0DDY> getFeedbackBoard(@Field("view") String str);

    @FormUrlEncoded
    @POST("/aweme/v2/governance/feedback/")
    Observable<Unit> postGovernanceFeedback(@Field("type") String str, @Field("reason_id") String str2, @Field("promotion_id") String str3, @Field("enter_from") String str4);
}
