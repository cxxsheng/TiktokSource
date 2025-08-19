package com.ss.android.ugc.aweme.discover;

import X.C2016507oO;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface IStarListApi {
    @POST("/web/api/medium/star/challenge/billboard/collect/")
    Observable<Object> report(@Body C2016507oO c2016507oO);
}
