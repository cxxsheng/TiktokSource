package com.ss.android.ugc.aweme.setting;

import bolts.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.SettingsApiManager;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import java.util.concurrent.Callable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public class SettingsApiManager {

    public interface UserSettingsApi {
        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

        @GET("/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItemOld(@Query("field") String str, @Query("value") int i);
    }

    public static void setItem(final String str, final int i) {
        Task.callInBackground(new Callable() { // from class: X.0G1Q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SettingsApiManager.lambda$setItem$0(str, i);
            }
        });
    }

    public static /* synthetic */ Void lambda$setItem$0(String str, int i) {
        ((UserSettingsApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), UserSettingsApi.class, 1005, null)).setItem(str, i);
        return null;
    }
}
