package com.ss.android.ugc.aweme.im.format.base.network;

import X.C12MJ;
import X.C12MK;
import X.C12ML;
import X.C12MS;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FormatResponseInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws IllegalAccessException, IllegalArgumentException, CustomApiServerException {
        String logId;
        String str;
        if (chain == null) {
            return null;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        Intrinsics.checkNotNull(ssResponseProceed);
        Object objBody = ssResponseProceed.body();
        List<Header> listHeaders = ssResponseProceed.raw().headers("X-Tt-Logid");
        if (listHeaders != null && listHeaders.size() > 0) {
            logId = listHeaders.get(0).getValue();
            Intrinsics.checkNotNull(logId);
        } else {
            logId = "";
        }
        boolean z = objBody instanceof C12MS;
        if (z) {
            str = "fail";
        } else {
            str = "success";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path:");
        sb.append(request.getPath());
        sb.append(' ');
        sb.append(str);
        sb.append("! logid: ");
        sb.append(logId);
        IMLog.i("FormatResponseInterceptor", StringBuilderCache.release(sb));
        String url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (z) {
            C12MS c12ms = (C12MS) objBody;
            if (c12ms.getStatusCode() != 0) {
                c12ms.getError().setUrl(url);
            }
            int statusCode = c12ms.getStatusCode();
            RequestError error = c12ms.getError();
            String json = GsonProtectorUtils.toJson(new Gson(), c12ms.LIZ());
            if (error == null) {
                error = new RequestError();
            }
            CustomApiServerException customApiServerException = new CustomApiServerException(statusCode, error.getUrl(), logId);
            customApiServerException.setErrorMsg(error.getMessage());
            customApiServerException.setPrompt(error.getPrompts());
            customApiServerException.setExtra(json);
            throw customApiServerException;
        }
        if (objBody instanceof ExtraResponse) {
            if (objBody instanceof C12MJ) {
                objBody.getClass();
                Intrinsics.checkNotNullParameter(logId, "logId");
                ((Field) FormatSimpleResponseKt.LIZ.getValue()).set(objBody, logId);
            } else {
                if (objBody instanceof C12ML) {
                    objBody.getClass();
                    Intrinsics.checkNotNullParameter(logId, "logId");
                    ((Field) FormatSimpleResponseKt.LIZ.getValue()).set(objBody, logId);
                    return ssResponseProceed;
                }
                if (objBody instanceof C12MK) {
                    objBody.getClass();
                    Intrinsics.checkNotNullParameter(logId, "logId");
                    ((Field) FormatSimpleResponseKt.LIZ.getValue()).set(objBody, logId);
                    return ssResponseProceed;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unknown type of ExtraResponse ");
                sb2.append(objBody.getClass().getCanonicalName());
                IMLog.e("FormatResponseInterceptor", StringBuilderCache.release(sb2));
                return ssResponseProceed;
            }
        }
        return ssResponseProceed;
    }
}
