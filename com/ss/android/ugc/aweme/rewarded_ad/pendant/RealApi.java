package com.ss.android.ugc.aweme.rewarded_ad.pendant;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface RealApi {
    @POST("/luckycat/aweme/v1/task/done/shopping_gold")
    Observable<String> getShoppingBonus(@Query("mode") String str, @Query("enter_from") String str2, @Query("session_id") String str3);
}
