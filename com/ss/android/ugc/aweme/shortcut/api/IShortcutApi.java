package com.ss.android.ugc.aweme.shortcut.api;

import com.bytedance.retrofit2.http.Header;
import io.reactivex.Maybe;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IShortcutApi {
    @GET("/luckycat/aweme/v1/wallet/shortcut_profit_detail")
    Maybe<Object> shortcutProfitDetail(@Header("x-tt-request-tag") String str, @Query("client_local_cache") String str2);
}
