package com.ss.android.ugc.aweme.miniapp_impl.address;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.concurrent.ExecutionException;

/* loaded from: classes36.dex */
public final class AddressApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com");
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    public interface RealApi {
        @GET("https://aweme.snssdk.com/aweme/v1/microapp/address/list/")
        ListenableFuture<AddressListResponse> getAddressList(@Query("cursor") int i, @Query("count") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/city/list/")
        ListenableFuture<CityListResponse> getCityList();

        @POST("https://aweme.snssdk.com/aweme/v1/microapp/address/update/")
        ListenableFuture<BaseResponse> updateAddressInfo(@Query("id") long j, @Query("name") String str, @Query("telephone") String str2, @Query("code") int i, @Query("detail") String str3, @Query("status") int i2);
    }

    public static CityListResponse LIZ() {
        try {
            return ((RealApi) LIZ.create(RealApi.class)).getCityList().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.add.AddressApi", "getCityList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }

    public static BaseResponse LIZIZ(int i, long j, int i2, String str, String str2, String str3) {
        try {
            return ((RealApi) LIZ.create(RealApi.class)).updateAddressInfo(j, str, str2, i, str3, i2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.add.AddressApi", "updateAddressInfo", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }
}
