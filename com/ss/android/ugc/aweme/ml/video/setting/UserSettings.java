package com.ss.android.ugc.aweme.ml.video.setting;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UserSettings {
    public static final Api LIZ = (Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml_video_setting_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
