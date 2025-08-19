package com.ss.android.ugc.aweme.feed.ecom.store.instant;

import X.C320120CZz;
import X.C930020aCT;
import X.C930050aCW;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface InstantStoreApi {
    public static final C930020aCT LIZ = C930020aCT.LIZ;

    @POST("https://ecom.snssdk.com/instant/api/video/get_store_address_by_video")
    Observable<C320120CZz> fetchStoreSchema(@Body C930050aCW c930050aCW);
}
