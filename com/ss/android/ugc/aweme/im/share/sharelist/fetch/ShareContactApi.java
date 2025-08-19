package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import X.C799902xe;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public interface ShareContactApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ShareContactApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(773));
    }

    @POST("/aweme/v1/im/growth/share/list")
    Object getRelationList(@Body C799902xe c799902xe, Continuation<? super GetShareListResponse> continuation);
}
