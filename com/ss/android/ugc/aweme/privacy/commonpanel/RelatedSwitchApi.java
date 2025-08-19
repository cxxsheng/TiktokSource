package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1DA4;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Single;

/* loaded from: classes44.dex */
public interface RelatedSwitchApi {
    public static final C1DA4 LIZ = C1DA4.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/commit/item/settings/")
    Single<BaseResponse> setDisableRelated(@Field("aweme_id") String str, @Field("disable_relation_bar") int i);
}
