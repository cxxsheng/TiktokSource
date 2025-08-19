package com.ss.android.ugc.aweme.commercialize.applink;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes53.dex */
public interface WeChatApi {
    @Headers({"Content-Type:application/json"})
    @POST
    Observable<String> getWeChatInfo(@Url String str, @Body RequestBody requestBody);
}
