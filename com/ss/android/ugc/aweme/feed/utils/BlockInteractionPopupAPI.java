package com.ss.android.ugc.aweme.feed.utils;

import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public interface BlockInteractionPopupAPI {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<BlockInteractionPopupAPI> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(150));
    }

    @POST("/aweme/v3/light/account/disposal/popup/event/")
    Object reportClientShow(Continuation<? super BaseResponse> continuation);
}
