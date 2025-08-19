package com.ss.android.ugc.aweme.commerce.sdk.shortvideo;

import bolts.Task;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RealApi {
    @GET("/aweme/v2/shop/draft/")
    Task<CommerceBaseResponse> checkShopDraft(@Query("shop_draft_id") long j, @Query("source_type") int i);
}
