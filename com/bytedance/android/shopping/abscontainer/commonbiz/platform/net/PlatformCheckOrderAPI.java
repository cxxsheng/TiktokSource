package com.bytedance.android.shopping.abscontainer.commonbiz.platform.net;

import X.C355750DqM;
import X.C356030Dqo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes53.dex */
public interface PlatformCheckOrderAPI {
    public static final C356030Dqo LIZ = C356030Dqo.LIZ;

    @FormUrlEncoded
    @POST
    Object checkPayStatus(@Url String str, @FieldMap Map<String, String> map, @QueryMap Map<String, Object> map2, Continuation<? super SsResponse<C355750DqM>> continuation);
}
