package com.ss.android.ugc.aweme.music.api;

import X.C1336450km0;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.music.model.MusicDetailInterestResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface MusicInterestApi {
    public static final C1336450km0 LIZ = C1336450km0.LIZ;

    @GET("/aweme/v1/music/related_tools/")
    Observable<MusicDetailInterestResponse> getMusicDetailInterestData(@Query("need_sticker") boolean z, @Query("sticker_scene") int i, @Query("need_flash_mob") boolean z2, @Query("need_template") boolean z3, @Query("music_id") String str, @Query("match_type") int i2, @Query("cut_same_sdk_version") String str2, @Query("effect_sdk_version") String str3, @Query("city_code") String str4, @Query("need_nle_filter") boolean z4, @Query("resize_width") int i3, @Query("resize_height") int i4, @Query("template_scene") int i5, @Query("original_material") String str5);
}
