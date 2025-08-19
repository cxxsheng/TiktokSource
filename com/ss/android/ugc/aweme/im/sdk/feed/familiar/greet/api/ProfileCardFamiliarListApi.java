package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface ProfileCardFamiliarListApi {
    @GET("/aweme/v1/familiar/profile/card/list/")
    Observable<ImFamiliarUserList> getFamiliarList(@Header("x-tt-request-tag") String str, @Query("count") int i, @Query("cursor") int i2, @Query("recommend_type") Integer num, @Query("rec_impr_users") String str2, @Query("hotsoon_filtered_count") int i3, @Query("address_book_access") int i4, @Query("hotsoon_has_more") int i5, @Query("order_by") int i6, @Query("only_total") boolean z, @Query("need_all_friend") boolean z2, @Query("source") Integer num2);
}
