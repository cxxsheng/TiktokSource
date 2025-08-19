package com.ss.android.ugc.aweme.lab.api;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.lab.model.data.IdeaList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public final class DouLabApi {
    public static final IRetrofitService LIZ;
    public static final IOuterApi LIZIZ;
    public static final IInnerLabApi LIZJ;

    public interface IInnerLabApi {
        @GET("/api/creative/list")
        Call<IdeaList> getOuterLabList();

        @FormUrlEncoded
        @POST("/api/creative/grade")
        Call<BaseResponse> labGrade(@Field("idea_id") String str, @Field("score") float f);

        @FormUrlEncoded
        @POST("/api/creative/tracker/")
        Call<BaseResponse> tracker(@Field("idea_id") String str, @Field("user_id") String str2, @Field("event") String str3, @Field("extra_info") String str4);
    }

    public interface IOuterApi {
        @GET("/aweme/v1/lab/list/")
        Call<IdeaList> getOuterLabList();

        @GET("/aweme/v1/lab/switch/")
        Call<BaseResponse> labSwitch(@Query("idea_id") String str, @Query("switch") int i);
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin, "getService(...)");
        LIZ = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin;
        LIZIZ = (IOuterApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(Api.LIZIZ).create(IOuterApi.class);
        LIZJ = (IInnerLabApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit("https://aweme-lab.bytedance.com").create(IInnerLabApi.class);
    }
}
