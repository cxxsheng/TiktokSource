package com.ss.android.ugc.aweme.commerce.sdk.anchor.instant;

import X.C01X0;
import X.C1029630cn8;
import X.C407840FsB;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model.InstantAnchorStoreResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface InstantAnchorApi {
    public static final C1029630cn8 LIZ = C1029630cn8.LIZ;

    @POST("https://ecom.snssdk.com/ecom/video/query_anchor/")
    Observable<AnchorDetailResponse> fetchAnchorDetail(@Body C01X0 c01x0, @Query(Constants.EXTRA_KEY_APP_VERSION) String str);

    @POST("https://ecom.snssdk.com/ecom/video/query_anchor/")
    Observable<SsResponse<AnchorDetailResponse>> fetchAnchorDetailSsRsp(@Body C01X0 c01x0, @Query(Constants.EXTRA_KEY_APP_VERSION) String str);

    @POST("https://ecom.snssdk.com/v1/instant/lbs/find_store_list")
    Observable<InstantAnchorStoreResponse> fetchStoreList(@Body C407840FsB c407840FsB);

    @POST("https://ecom.snssdk.com/v1/instant/lbs/find_store_list")
    Observable<SsResponse<InstantAnchorStoreResponse>> fetchStoreListSsRsp(@Body C407840FsB c407840FsB);
}
