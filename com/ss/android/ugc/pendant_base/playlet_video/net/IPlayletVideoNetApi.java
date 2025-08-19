package com.ss.android.ugc.pendant_base.playlet_video.net;

import X.C943420aY5;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface IPlayletVideoNetApi {
    @GET
    Observable<C943420aY5> doReadTaskGet(@Url String str, @Query("enter_from") String str2, @Query("inspire_type") Integer num);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Observable<C943420aY5> doReadTaskPost(@Url String str, @Body RequestBody requestBody);
}
