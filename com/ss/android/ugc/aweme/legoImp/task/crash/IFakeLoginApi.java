package com.ss.android.ugc.aweme.legoImp.task.crash;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface IFakeLoginApi {
    @GET("/faas/services/ttj7lr/invoke/virtualNumber")
    Observable<Object> queryFakePhoneNumber();
}
