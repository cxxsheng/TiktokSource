package com.ss.android.ecom.pigeon.depend.http;

import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes19.dex */
public interface IPigeonHttpDepend {
    boolean isNetConnected();

    @Deprecated(message = "内部不再使用，可不用实现", replaceWith = @ReplaceWith(expression = "onHttpRequestSync", imports = {}))
    void onHttpRequest(PigeonHttpRequest pigeonHttpRequest, IPigeonHttpCallback iPigeonHttpCallback);

    PigeonHttpResponse onHttpRequestSync(PigeonHttpRequest pigeonHttpRequest);
}
