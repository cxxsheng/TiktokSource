package com.ss.android.ugc.aweme.payment.popup;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface PlayletPopupApi {

    public static final class PlayletPopupRequest {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(795));
    }

    @GET("/aweme/v1/series/theme/config/")
    Object fetchThemeConfig(@Query("config_key") String str, Continuation<? super ThemeConfigResponse> continuation);
}
