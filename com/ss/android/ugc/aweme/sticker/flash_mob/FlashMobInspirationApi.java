package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes10.dex */
public interface FlashMobInspirationApi {
    @GET("/aweme/v1/flashmob/recommend/")
    Observable<InspirationResponse> getInspirationList(@Query("shoot_way") String str);
}
