package com.ss.android.ugc.aweme.setting;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public interface PublishPermissionApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class DefaultImpls {
    }

    @GET("aweme/v1/dontshare/list/")
    Observable<ExcludeUserResponse> getExcludeUserList(@Query("is_digest") int i, @Query("aweme_id") String str);

    /* loaded from: classes45.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final PublishPermissionApi create() {
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PublishPermissionApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (PublishPermissionApi) objCreate;
        }
    }
}
