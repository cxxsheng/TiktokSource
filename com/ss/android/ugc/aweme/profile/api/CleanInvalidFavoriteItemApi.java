package com.ss.android.ugc.aweme.profile.api;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class CleanInvalidFavoriteItemApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RetrofitApi.class);

    public interface RetrofitApi {
        @FormUrlEncoded
        @POST("/aweme/v1/clear/favorite/tab/")
        Task<BaseResponse> clearInvalidFavoriteItem(@Field("invalid_item_id_list") String str);
    }

    public static Task<BaseResponse> LIZ(List<String> list) {
        return LIZ.clearInvalidFavoriteItem(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
    }
}
