package com.bytedance.android.shopping.feed.repository.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface IAnchorRedPacketApi {
    @FormUrlEncoded
    @POST("/ecom/video/anchor/redpacket/")
    Observable<Object> getVideoAnchorRedPacket(@Field("item_id") String str, @Field("product_id") String str2, @Field("author_id") String str3, @Field("enter_from") String str4, @Field("action_type") String str5, @Field("tag_text") String str6);
}
