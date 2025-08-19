package com.ss.android.ugc.aweme.interaction.browserecord.model;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class BrowseRecodeAutoShowApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(313));

    public interface RealApi {
        @POST("/web/api/creator/item/label")
        ListenableFuture<BaseResponse> autoShow(@Body AutoShowRequest autoShowRequest);
    }
}
