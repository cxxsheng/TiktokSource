package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api;

import X.C01YG;
import X.C412170FzA;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes17.dex */
public interface PoiCollectPollingApi {
    public static final C412170FzA LIZ = C412170FzA.LIZ;

    @GET("{api_path}")
    Observable<C01YG> requestCollectPolling(@Path(encode = true, value = "api_path") String str, @QueryMap Map<String, String> map);
}
