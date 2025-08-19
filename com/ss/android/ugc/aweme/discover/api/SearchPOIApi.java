package com.ss.android.ugc.aweme.discover.api;

import X.C0YWB;
import com.ss.android.ugc.aweme.discover.model.SearchPOIAwemeList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes15.dex */
public interface SearchPOIApi {
    public static final C0YWB LIZ = C0YWB.LIZ;

    @GET("/common/aladdin/openApi")
    Observable<SearchPOIAwemeList> getMixListAweme(@Query("alasrc") String str, @Query("keyword") String str2, @Query("group_id") String str3, @Query("count") long j, @Query("cursor") long j2);
}
