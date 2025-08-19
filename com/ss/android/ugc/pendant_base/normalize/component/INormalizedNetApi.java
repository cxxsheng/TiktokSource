package com.ss.android.ugc.pendant_base.normalize.component;

import X.C1132990fTq;
import X.C1139710feg;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes19.dex */
public interface INormalizedNetApi {
    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Observable<C1139710feg<C1132990fTq>> doPost(@Url String str, @Body RequestBody requestBody);
}
