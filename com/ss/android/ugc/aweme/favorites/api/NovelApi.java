package com.ss.android.ugc.aweme.favorites.api;

import X.C10PS;
import com.ss.android.ugc.aweme.profile.model.NovelListCollectionResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface NovelApi {
    public static final C10PS LIZ = C10PS.LIZ;

    @GET("/aweme/v1/book/listcollection/")
    Observable<NovelListCollectionResponse> fetchNovelCollect(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("enter_from") String str3, @Query("parent_enter_from") String str4, @Query("need_knowledge") String str5, @Query("book_type") int i3);
}
