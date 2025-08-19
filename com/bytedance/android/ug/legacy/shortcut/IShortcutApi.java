package com.bytedance.android.ug.legacy.shortcut;

import X.C21027085m;
import com.bytedance.retrofit2.http.Header;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IShortcutApi {
    @GET("/luckycat/aweme/v1/wallet/shortcut_profit_detail")
    Object shortcutProfitDetail(@Header("x-tt-request-tag") String str, @Query("client_local_cache") String str2, Continuation<? super C21027085m> continuation);
}
