package com.ss.android.ugc.aweme.tools.cutsamemv.data;

import X.C086M;
import X.C2318461FiL;
import X.C423120Gbj;
import X.C423130Gbk;
import X.C433260Gs5;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.tools.cutsamemv.generic.GenericTemplateCategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.generic.GenericTemplatePanelResp;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface MvApi {
    @POST("aweme/v1/ulike/add/counter/")
    Observable<C423120Gbj> addLvCounter(@Query("template_id") long j);

    @POST("/aweme/v1/ulike/collect/template/")
    Observable<C423120Gbj> collectTemplate(@Query("template_id") long j, @Query("template_type") int i, @Query("operate_type") int i2);

    @GET("/aweme/v1/ulike/merged/template/detail/")
    Observable<C086M> getMergedMvDetail(@Query("templates") String str, @Query("cut_same_sdk_version") String str2, @Query("city_code") String str3, @Query("template_source") int i, @Query("effect_sdk_version") String str4, @Query("simply_result") boolean z, @Query("need_nle_filter") boolean z2, @Query("feature_bits") String str5);

    @GET("https://safe.usergrowth.com.cn/safe")
    Observable<C433260Gs5> getVideoCutComplianceInfoObservable(@Query("ChannelName") String str);

    @GET("/aweme/v1/ulike/category/list/")
    Observable<Object> requestCategoryList(@Query("cut_same_sdk_version") String str, @Query("city_code") String str2);

    @GET("/aweme/v1/ulike/merged/template/list/")
    Observable<Object> requestChooseTemplateList(@Query("category_id") int i, @Query("effect_sdk_version") String str, @Query("cut_same_sdk_version") String str2, @Query("cursor") int i2, @Query("count") int i3, @Query("city_code") String str3, @Query("sorted_position") int i4, @Query("need_nle_filter") boolean z, @Query("hot_template_reco_source") Integer num, @Query("hot_template_reco_refer") String str4, @Query("outside_video_cut_app_version") String str5, @Query("feature_bits") String str6);

    @GET("/aweme/v1/ulike/merged/collection/list/")
    Observable<C423130Gbk> requestMergedCollectionTemplateList(@Query("cut_same_sdk_version") String str, @Query("outside_video_cut_app_version") String str2, @Query("cursor") int i, @Query("long_cursor") long j, @Query("count") int i2, @Query("city_code") String str3, @Query("effect_sdk_version") String str4, @Query("need_nle_filter") boolean z, @QueryMap Map<String, Object> map, @Query("feature_bits") String str5);

    @GET("/aweme/v1/ulike/merged/template/list/")
    Observable<Object> requestMergedTemplateList(@Query("category_id") int i, @Query("effect_sdk_version") String str, @Query("cut_same_sdk_version") String str2, @Query("cursor") int i2, @Query("count") int i3, @Query("city_code") String str3, @Query("sorted_position") int i4, @Query("need_nle_filter") boolean z, @Query("feature_bits") String str4);

    @POST("/templates/panel/v2")
    Observable<GenericTemplatePanelResp> requestPanel(@Body C2318461FiL c2318461FiL);

    @POST("/templates/categories/v2")
    Observable<GenericTemplateCategoryResp> requestTemplateList(@Body C2318461FiL c2318461FiL);
}
