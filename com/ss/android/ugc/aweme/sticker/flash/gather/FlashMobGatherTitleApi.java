package com.ss.android.ugc.aweme.sticker.flash.gather;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlinx.coroutines.Deferred;

/* loaded from: classes45.dex */
public interface FlashMobGatherTitleApi {
    @GET("/aweme/v1/flashmob/same/")
    Observable<FlashMobGatherTitleResponse> getSameFlashMobInfoStruct(@Query("text") String str, @Query("flash_mob_id") String str2);

    @GET("/aweme/v1/flashmob/same/")
    Deferred<FlashMobGatherTitleResponse> getSameFlashMobInfoStructAsync(@Query("text") String str, @Query("flash_mob_id") String str2, @Query("need_bind_sticker") boolean z, @Query("effect_sdk_version") String str3);
}
