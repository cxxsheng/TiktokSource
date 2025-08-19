package com.ss.android.ugc.aweme.ad.feed.detail;

import X.C14TQ;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface FeedDetailAdApi {
    @FormUrlEncoded
    @POST("/api/ad/v1/slot/")
    Observable<C14TQ> getAds(@Field("ad_from") String str, @Field("sec_author_id") String str2, @Field("direction") int i, @Field("front_items") String str3, @Field("slots") String str4, @Field(MiPushMessage.KEY_EXTRA) JSONObject jSONObject);

    @FormUrlEncoded
    @POST("/api/ad/v1/slot/")
    Observable<C14TQ> requestAds(@Field("rit") String str, @Field("direction") int i, @Field("front_items") String str2, @Field("slots") String str3, @Field("sec_author_id") String str4);
}
