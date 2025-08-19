package com.bytedance.android.shopping.collect.repo;

import X.C356980DsL;
import X.C357370Dsy;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface CollectYataApi {
    public static final C357370Dsy LIZ = C357370Dsy.LIZ;

    @POST("aweme/v2/collects/yata/query")
    Observable<SsResponse<String>> getQuery(@Body C356980DsL c356980DsL);
}
