package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net;

import X.C01LI;
import X.C01XB;
import X.C1026670ciM;
import X.C1047010dFA;
import X.C368360EPn;
import X.C959470axy;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface ECVideoMallApi {
    public static final C1047010dFA LIZ = C1047010dFA.LIZ;

    @POST("/ecom/video/comment/type/")
    Observable<String> requestCommentType(@Body C368360EPn c368360EPn);

    @GET("/ecom/video/guide_mall_tab/")
    Observable<C01XB> requestGuideMallTabInfo(@Query("product_id") String str, @Query("biz_type") int i);

    @POST("/ecom/video/query_jump_tab/")
    Observable<C1026670ciM> requestJumpTab(@Body C959470axy c959470axy);

    @GET("/ecom/video/product_categorys/")
    Observable<C01LI> requestProductCategorys(@Query("product_ids") String str, @Header("x-tt-request-tag") String str2);
}
