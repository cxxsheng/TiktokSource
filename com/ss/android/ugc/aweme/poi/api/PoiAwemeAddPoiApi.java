package com.ss.android.ugc.aweme.poi.api;

import X.C103I;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeAddPoiResp;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes38.dex */
public interface PoiAwemeAddPoiApi {
    public static final C103I LIZ = C103I.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/poi/item_patch_poi/publish/")
    Observable<PoiAwemeAddPoiResp> awemeAddPoi(@Field("aweme_id") String str, @Field("poi_id") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/poi/item_patch_poi/publish/")
    Observable<PoiAwemeAddPoiResp> awemeAddPoi(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/poi/item_patch_poi/cancel/")
    Observable<BaseResponse> cancelAddPoi(@Field("aweme_id") String str);

    @GET("/aweme/v1/life/video_api/event/ack/")
    Observable<BaseResponse> poiEventAck(@QueryMap Map<String, Object> map);
}
