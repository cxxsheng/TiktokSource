package com.bytedance.liko.leakdetector.strategy.miniupload.hprofile;

import X.C1275320jBP;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes21.dex */
public interface UploadOOMHprofApi {
    public static final C1275320jBP LIZ = C1275320jBP.LIZ;

    @GET("/monitor/collect/c/memory_upload_check")
    Observable<Object> isNeedUploadOOMHprof(@Query("aid") int i, @Query("os") String str, @Query("env") String str2);
}
