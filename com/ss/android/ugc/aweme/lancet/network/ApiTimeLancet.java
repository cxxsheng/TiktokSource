package com.ss.android.ugc.aweme.lancet.network;

import X.C1292560jdD;
import X.C1292570jdE;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class ApiTimeLancet {
    public SsResponse proceed(Request request) {
        RetrofitMetrics metrics = request.getMetrics();
        SsResponse ssResponse = (SsResponse) Origin.call();
        if (((Integer) This.getField("index")).intValue() == 0 && ssResponse.raw() != null && (ssResponse.raw().getExtraInfo() instanceof BaseHttpRequestInfo)) {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) ssResponse.raw().getExtraInfo();
            if (baseHttpRequestInfo.requestEnd > 0) {
                C1292570jdE.LIZ.getClass();
                C1292560jdD.LIZIZ(request, baseHttpRequestInfo, metrics);
            }
        }
        return ssResponse;
    }
}
