package com.bytedance.android.shopping.store.hybrid.api;

import X.C0NSB;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import java.util.Map;

/* loaded from: classes7.dex */
public interface ECStoreHybridTabApi {
    public static final C0NSB LIZ = C0NSB.LIZ;

    @GET("{api_path}")
    Call<String> getInitialDataRaw(@Path(encode = false, value = "api_path") String str, @Query("sec_shop_id") String str2, @Query("tab_type") int i, @Query("pass_through_api") String str3, @Query("local_decoration_channels") String str4, @Query("client_experiment_list") String str5, @QueryMap Map<String, String> map);
}
