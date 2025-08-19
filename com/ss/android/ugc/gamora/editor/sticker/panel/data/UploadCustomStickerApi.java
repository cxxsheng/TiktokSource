package com.ss.android.ugc.gamora.editor.sticker.panel.data;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.sticker.CustomStickerListResponse;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public interface UploadCustomStickerApi {
    @FormUrlEncoded
    @POST("/aweme/v1/creation/sticker/customized/delete/")
    Observable<BaseNetResponse> deleteCustomSticker(@Field("sticker_id") String str);

    @GET("/aweme/v1/creation/sticker/category/")
    Observable<BaseNetResponse> getCategory();

    @GET("/aweme/v1/creation/sticker/customized/list/")
    Observable<CustomStickerListResponse> getCustomStickerList();

    @POST("/aweme/v1/creation/sticker/customized/create/")
    Observable<UploadStickerResponse> uploadCustomSticker(@Query("uri") String str, @Query("width") int i, @Query("height") int i2);
}
