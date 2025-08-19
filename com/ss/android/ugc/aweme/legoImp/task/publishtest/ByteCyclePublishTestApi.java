package com.ss.android.ugc.aweme.legoImp.task.publishtest;

import X.C1259520ilv;
import X.C1275610jBs;
import bolts.Task;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes21.dex */
public final class ByteCyclePublishTestApi {
    public static volatile RetrofitApi LIZ;

    public interface RetrofitApi {
        @GET("/aweme/v2/get_precise_fuse_status/")
        Task<C1259520ilv> status(@Header("x-tt-request-tag") String str);
    }

    public static RetrofitApi LIZ() {
        if (LIZ == null) {
            synchronized (RetrofitApi.class) {
                if (LIZ == null) {
                    IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
                    C1275610jBs.LIZ.getClass();
                    LIZ = (RetrofitApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit("https://aweme.snssdk.com", C1275610jBs.LIZ()).create(RetrofitApi.class);
                }
            }
        }
        return LIZ;
    }
}
