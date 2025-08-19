package com.ss.android.ugc.aweme.profile.api;

import Y.AContinuationS668S0100000_19;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes13.dex */
public final class NewUserApiManager {
    public static final NewUserApi LIZ = (NewUserApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(NewUserApi.class);

    public interface NewUserApi {
        @GET("/aweme/v2/new/recommend/user/count/")
        Task<NewUserCount> getNewUserCount(@Header("x-tt-request-tag") String str, @Query("source") int i);
    }

    public static void LIZ(MutableLiveData mutableLiveData, ProfileServiceImpl.AnonymousClass1 anonymousClass1, int i) {
        LIZ.getNewUserCount((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(anonymousClass1).second, i).continueWith(new AContinuationS668S0100000_19(mutableLiveData, 32), Task.UI_THREAD_EXECUTOR);
    }
}
