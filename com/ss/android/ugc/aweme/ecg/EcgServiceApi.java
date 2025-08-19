package com.ss.android.ugc.aweme.ecg;

import X.C01XE;
import X.C1118060f5l;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface EcgServiceApi {
    @POST("/ecg/slardar/fetch")
    Observable<C01XE<Boolean>> triggerSlardarFetechTask(@Body C1118060f5l c1118060f5l);
}
