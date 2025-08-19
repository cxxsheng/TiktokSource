package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner;

import X.C1677390tdu;
import X.C1677410tdw;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes28.dex */
public interface FeedDirectPlayInnerApi {
    public static final C1677390tdu LIZ = C1677390tdu.LIZ;

    @GET("/mgplatform/api/apps/feed/internal_flow")
    Observable<C1677410tdw> getInnerDirectPlayData(@Query("aweme_id_list") String str, @Query("gid") Long l, @Query("token") String str2, @Query("expire_time") Long l2);
}
