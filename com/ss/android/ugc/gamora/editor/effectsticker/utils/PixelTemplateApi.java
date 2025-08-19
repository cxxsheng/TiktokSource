package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryRecommendResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateHistoryData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes32.dex */
public interface PixelTemplateApi {
    @POST("/templates/panel/v2")
    Observable<GenericTemplatePanelResp> requestPanel(@Body TemplateRequestModel templateRequestModel);

    @POST("/templates/category/v2")
    Observable<GenericTemplatePanelResp> requestPanelV2(@Body TemplateRequestModel templateRequestModel);

    @GET("aweme/v1/template/history/cover/")
    Observable<GenericTemplateHistoryData> requestTemplateHistoryList(@Query("sdk_version") String str, @Query("access_key") String str2, @Query("template_tools_version") int i, @Query("cover_template_type") int i2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3);

    @POST("/templates/categories/v2")
    Observable<GenericTemplateCategoryResp> requestTemplateList(@Body TemplateRequestModel templateRequestModel);

    @FormUrlEncoded
    @POST("/aweme/v1/template/recommend/cover/")
    Observable<GenericTemplateCategoryRecommendResp> requestTemplateRecommendList(@Field("cover_template_type") int i, @Field("category_id") int i2, @Field("sdk_version") String str, @Field("access_key") String str2, @Field("panel_key") String str3, @Field("cover") String str4);
}
