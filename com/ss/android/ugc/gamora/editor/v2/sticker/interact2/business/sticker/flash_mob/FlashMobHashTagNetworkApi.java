package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class FlashMobHashTagNetworkApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(394));

    public interface Api {
        @GET("/aweme/v1/flashmob/hashtag/")
        Observable<FlashMobHashTagResponse> fetchFlashMobHashTag(@Query("flash_mob_text") String str);
    }
}
