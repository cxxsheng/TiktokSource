package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class FlashMobRecListNetworkApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(165));

    public interface Api {
        @GET("/aweme/v1/flashmob/shoot/recommend/")
        Observable<FlashMobRecListResponse> fetchFlashMobRecList(@Query("recommend_type") int i, @Query("frame_uri") String str, @Query("creation_id") String str2, @Query("query") String str3, @Query("template_id") String str4, @Query("music_id") String str5, @Query("effect_id") String str6, @Query("ulike_style_id") String str7);
    }
}
