package com.ss.android.ugc.aweme.download;

import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes.dex */
public interface XDownloadApi {
    @GET("/api/channel_version")
    Observable<XApkInfoModel> getApkInfoByChannel(@Query("channel_name") String str);
}
