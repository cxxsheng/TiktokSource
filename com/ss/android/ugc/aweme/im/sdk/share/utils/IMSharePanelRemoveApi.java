package com.ss.android.ugc.aweme.im.sdk.share.utils;

import X.C2060507vU;
import com.ss.android.ugc.aweme.im.service.share.RemoveFromSharePanelResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public final class IMSharePanelRemoveApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(616));

    public interface RealApi {
        @POST("aweme/v1/im/spotlight/share_panel/recover")
        Object spotlightSharePanelRecover(@Body C2060507vU c2060507vU, Continuation<? super RemoveFromSharePanelResponse> continuation);

        @POST("aweme/v1/im/spotlight/share_panel/remove")
        Object spotlightSharePanelRemove(@Body C2060507vU c2060507vU, Continuation<? super RemoveFromSharePanelResponse> continuation);
    }
}
