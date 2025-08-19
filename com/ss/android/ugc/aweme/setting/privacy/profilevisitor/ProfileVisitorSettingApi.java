package com.ss.android.ugc.aweme.setting.privacy.profilevisitor;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class ProfileVisitorSettingApi {
    public static final Api LIZ = (Api) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setSetting(@Field("field") String str, @Field("value") int i);
    }
}
