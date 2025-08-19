package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlinx.coroutines.Deferred;

/* loaded from: classes11.dex */
public interface FlashMobEffectBindApi {
    @GET("/aweme/v1/flashmob/bind/")
    Deferred<FlashMobEffectBindResponse> getFlashMobEffectBindInfoAsync(@Query("source_type") int i, @Query("dst_type_list") String str, @Query("source_id") String str2, @Query("need_source_data") boolean z, @Query("need_dst_data") boolean z2, @Query("effect_sdk_version") String str3);
}
