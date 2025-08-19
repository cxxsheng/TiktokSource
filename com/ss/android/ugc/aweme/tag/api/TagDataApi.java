package com.ss.android.ugc.aweme.tag.api;

import X.C2318551FiU;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class TagDataApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(176));

    public interface Api {
        @GET("https://ecom.snssdk.com/ecom/video/tag_list/product")
        Observable<C2318551FiU> getProductTagList(@Query("query_word") String str, @Query("recommend_strategy") String str2, @Query("need_personal_recommend") int i, @Query("count") int i2, @Query("teen_mode") int i3, @Query("current_frame_uri") String str3);
    }
}
