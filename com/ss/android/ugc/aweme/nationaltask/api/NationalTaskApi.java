package com.ss.android.ugc.aweme.nationaltask.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class NationalTaskApi {
    public static volatile INationalTaskApi LIZ;

    public interface INationalTaskApi {
        @GET("/aweme/v1/commerce/national_task/detail/")
        ListenableFuture<NationalTask> getNationalTask(@Query("id") String str);
    }

    public static INationalTaskApi LIZ() {
        if (LIZ == null) {
            synchronized (NationalTaskApi.class) {
                if (LIZ == null) {
                    LIZ = (INationalTaskApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(INationalTaskApi.class);
                }
            }
        }
        return LIZ;
    }
}
