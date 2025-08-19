package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.model.PoiUploadImageResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class PoiUploadImageApi {
    public static final InterfaceC0341PoiUploadImageApi LIZ = (InterfaceC0341PoiUploadImageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(InterfaceC0341PoiUploadImageApi.class);

    /* renamed from: com.ss.android.ugc.aweme.poi.api.PoiUploadImageApi$PoiUploadImageApi, reason: collision with other inner class name */
    public interface InterfaceC0341PoiUploadImageApi {
        @FormUrlEncoded
        @POST("/aweme/v1/poi/upload/head/image/")
        Task<PoiUploadImageResponse> uploadPoiImgRequest(@Field("poi_id") String str, @Field("urilist") String str2, @Field("watermark") String str3, @Field("enter_from") String str4, @Field("enter_method") String str5, @Field("owner_grant_type") int i);
    }
}
