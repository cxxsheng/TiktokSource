package com.ss.android.ugc.aweme.closefriends.watermark;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface IWatermarkApi {
    @GET("/ever/v1/image/download/")
    Observable<ImageDownloadResponse> getImageDownloadUrl(@Query("major_image_uri") String str, @Query("minor_image_uri") String str2, @Query("user_id") String str3, @Query("direction") int i, @Query("aweme_id") String str4, @Query("self_save_water_mark") boolean z);
}
