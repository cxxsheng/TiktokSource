package com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard;

import X.C925340a4v;
import X.C925370a4y;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface ECLivePreviewRoomApi {
    public static final C925370a4y LIZ = C925370a4y.LIZ;

    @FormUrlEncoded
    @POST("/instant/api/live_preview_list_product")
    Observable<C925340a4v> livePreviewListProduct(@Field("room_id") Long l, @Field("shop_id") String str, @Field("ec_address_data") String str2, @Field("pitaya_upload_info") String str3);
}
