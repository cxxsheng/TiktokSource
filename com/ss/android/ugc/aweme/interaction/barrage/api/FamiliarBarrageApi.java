package com.ss.android.ugc.aweme.interaction.barrage.api;

import X.C1384200m11;
import com.ss.android.ugc.aweme.interaction.api.barrage.widget.model.FamiliarBarrageResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public interface FamiliarBarrageApi {
    public static final C1384200m11 LIZ = C1384200m11.LIZ;

    @GET("/aweme/v1/bullet/screen/")
    Observable<FamiliarBarrageResponse> fetchBarrageList(@Query("aweme_id") String str, @Query("address_book_access") Integer num, @Query("gps_access") Integer num2, @Query("forward_page_type") Integer num3, @Query("ad_creative_id") Long l, @Query("item_type") int i, @Query("need_favorite") boolean z, @Query("need_viewer") boolean z2, @Query("need_coin") boolean z3, @Query("need_gold_like") boolean z4, @Query("source") int i2, @Query("favorite_list_visible_to_author") boolean z5);
}
