package com.ss.android.ugc.aweme.lvideo.theater.entry_guide;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.lvideo.theater.model.EntryGuideInfoResp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public final class LVTEntryGuideApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(730));

    public interface Api {
        @GET("/aweme/v1/long/video/theater/card")
        Object refreshEntryGuideInfo(@Query("UserId") String str, Continuation<? super EntryGuideInfoResp> continuation);
    }
}
