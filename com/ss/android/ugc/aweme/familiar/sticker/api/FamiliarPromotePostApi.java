package com.ss.android.ugc.aweme.familiar.sticker.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public interface FamiliarPromotePostApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FamiliarPromotePostApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(291));
    }

    @GET("/aweme/v1/promote/post/")
    Observable<PostPromoteResponse> getRecommendStickerCardPostStruct(@Query("promote_type") int i, @Query("effect_sdk_version") String str, @Query("count") int i2);
}
