package com.ss.android.ugc.aweme.freeflowcard.data;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public final class FreeflowNoticeApi {
    public static final IRetrofitService LIZ;
    public static final NoticeApi LIZIZ;

    public interface NoticeApi {
        @GET("/aweme/v1/notice/send/")
        ListenableFuture<BaseResponse> sendNotice(@Query("oid") String str);
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin, "getService(...)");
        LIZ = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin;
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(Api.LIZIZ).create(NoticeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (NoticeApi) objCreate;
    }
}
