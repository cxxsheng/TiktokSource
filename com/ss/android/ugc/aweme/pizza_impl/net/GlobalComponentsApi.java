package com.ss.android.ugc.aweme.pizza_impl.net;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class GlobalComponentsApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @GET("/aweme/homepage/component/")
        Deferred<String> getGlobalComponentsAsync(@Header("x-tt-request-tag") String str, @Query("interface_version") String str2, @Query("domain_data_hash") String str3, @Query("optimize_link_enable") int i);
    }
}
