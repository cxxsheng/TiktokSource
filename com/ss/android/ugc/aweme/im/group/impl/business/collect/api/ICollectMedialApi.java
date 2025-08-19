package com.ss.android.ugc.aweme.im.group.impl.business.collect.api;

import X.C0LV4;
import X.C0LVG;
import X.C548020LUn;
import X.C556880Llz;
import X.C556910Lm2;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public interface ICollectMedialApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ICollectMedialApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(277));
    }

    @POST("im/collect_file/add")
    Object collectMedia(@Body C556910Lm2 c556910Lm2, Continuation<? super C548020LUn> continuation);

    @GET("im/collect_file/get")
    Object getCollectFileList(@Query("conv_short_id") long j, @Query("cursor") long j2, @Query("limit") long j3, Continuation<? super C0LVG> continuation);

    @POST("im/collect_file/delete")
    Object unCollectMedia(@Body C556880Llz c556880Llz, Continuation<? super C0LV4> continuation);
}
