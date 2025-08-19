package com.bytedance.android.shopping.anchorv4.floatwidget.replay.api;

import X.C336570D1g;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface PlaybackEntryApi {
    public static final C336570D1g LIZ = C336570D1g.LIZ;

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/promotion/commentary/v2/")
    Observable<PlaybackVideoDataResponse> getPromotionCommentaryResponseNewV2(@Field("promotion_id") String str, @Field("room_id") String str2, @Field("author_id") String str3, @Field("source_page") String str4, @Field("entrance_info") String str5, @Field("enter_scene") String str6, @Field("fragment_id") String str7, @Field("is_highlight") Integer num);
}
