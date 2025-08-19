package com.ss.android.ugc.aweme.video.feedback;

import X.C373130EdI;
import X.C373160EdL;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import okhttp3.MultipartBody;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

/* loaded from: classes30.dex */
public interface FeedbackApi {
    @FormUrlEncoded
    @POST("/feedback/2/post_message/")
    Observable<C373160EdL> submit(@Field("aid") int i, @Field("device_id") String str, @Field("iid") String str2, @Field("app_name") String str3, @Field("appkey") String str4, @Field("channel") String str5, @Field("fb_source_biz_id") String str6, @Field("qr_id") String str7, @Field(MiPushMessage.KEY_CONTENT) String str8, @Field("multi_image") int i2, @Field("image_list") String str9);

    @POST("/feedback/image/v1/upload/")
    @Multipart
    Observable<C373130EdI> uploadImage(@Query("aid") int i, @Query("device_id") String str, @Query("iid") String str2, @Query("app_name") String str3, @Query("appkey") String str4, @Query("channel") String str5, @Part MultipartBody.Part part);
}
