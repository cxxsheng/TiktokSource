package com.ss.android.ugc.aweme.legoImp.request.hprofile;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes23.dex */
public interface UploadOOMHprofApi {
    @GET("/monitor/collect/c/memory_upload_check")
    Observable<Object> isNeedUploadOOMHprof(@Query("aid") int i, @Query("os") String str);
}
