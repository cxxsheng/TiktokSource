package com.ss.android.ugc.aweme.goldbooster.preload;

import X.C1139710feg;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface PreloadRequest {
    @GET
    Observable<C1139710feg<Object>> getRequestDetail(@Url String str);
}
