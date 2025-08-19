package com.ss.android.ugc.aweme.profile.tab2.fav_tab;

import X.C084B;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface FavAwemeRepo {
    @GET("/aweme/v1/aweme/cancel/item/digg/multi/")
    Object cancelFavorite(@Query("aweme_ids") String str, @Query("item_type_map") String str2, Continuation<? super C084B> continuation);
}
