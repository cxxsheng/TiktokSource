package com.bytedance.bmf_mods_lite.downloader.custom;

import X.C1034703uQ;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes32.dex */
public interface ICustomDavinciRequester {
    public static final a LIZ = a.LIZ;

    public static final class a {
        public static final /* synthetic */ a LIZ = new a();
    }

    @GET("/model/api/arithmetics/")
    Call<C1034703uQ> arithmetics(@Query("access_key") String str, @Query("required_model_list") String str2, @Query("device_type") String str3, @Query("aid") String str4, @Query(Constants.EXTRA_KEY_APP_VERSION) String str5, @Query("platform_sdk_version") String str6, @Query("device_id") String str7, @Query("sdk_version") String str8, @Query("status") int i, @Query("device_platform") String str9, @Query("busi_id") String str10);
}
