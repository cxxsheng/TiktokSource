package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.net;

import X.C585880Mrf;
import X.C588560Mvz;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ECMallNetInterceptor implements Interceptor {
    public final String a = "is_native_mall";
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(485));

    public final String LIZ(SsResponse ssResponse) {
        List<Header> listHeaders;
        Object next;
        if (ssResponse == null || (listHeaders = ssResponse.headers()) == null) {
            return null;
        }
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("x-tt-logid", ((Header) next).getName(), true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }

    public final String LIZIZ(SsResponse<?> ssResponse) {
        Object objBody = ssResponse.body();
        if (objBody instanceof ECApiData) {
            return ((ECApiData) objBody).getLogId();
        }
        if (objBody instanceof JSONObject) {
            return ((JSONObject) objBody).optString("x-tt-logid");
        }
        String strOptString = null;
        if (!(objBody instanceof String)) {
            return null;
        }
        try {
            strOptString = new JSONObject((String) objBody).optString("x-tt-logid");
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ne.ecm18", "glidbbo", "java/lang/Exception", ProfileManager.VERSION);
            return strOptString;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Type inference failed for: r2v29, types: [T, kotlin.Unit] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r26) throws com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, org.json.JSONException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.net.ECMallNetInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public final void LIZJ(long j, SsResponse ssResponse, Request request) throws JSONException {
        Integer numValueOf;
        String strOptString;
        int iCode = ssResponse.code();
        String path = request.getPath();
        String strLIZ = LIZ(ssResponse);
        if (strLIZ == null) {
            strLIZ = LIZIZ(ssResponse);
        }
        Object objBody = ssResponse.body();
        if (objBody instanceof CommerceBaseResponse) {
            CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) objBody;
            numValueOf = Integer.valueOf(commerceBaseResponse.getStatusCode());
            strOptString = commerceBaseResponse.getMessage();
        } else if (objBody instanceof ECApiData) {
            ECApiData eCApiData = (ECApiData) objBody;
            numValueOf = Integer.valueOf(eCApiData.statusCode);
            strOptString = eCApiData.statusMessage;
        } else if (objBody instanceof String) {
            JSONObject jSONObject = new JSONObject((String) objBody);
            numValueOf = Integer.valueOf(jSONObject.optInt("status_code"));
            strOptString = jSONObject.optString("status_message");
        } else if (objBody instanceof JSONObject) {
            JSONObject jSONObject2 = (JSONObject) objBody;
            numValueOf = Integer.valueOf(jSONObject2.optInt("st"));
            strOptString = jSONObject2.optString("msg");
        } else {
            numValueOf = null;
            strOptString = null;
        }
        MixedMallPreloadUtil.LIZ.getClass();
        C585880Mrf.LIZIZ(path, strOptString, j, MixedMallPreloadUtil.LJIIJJI, iCode, numValueOf, strLIZ);
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestResult:: netcode: ");
        sb.append(iCode);
        sb.append(", path: ");
        sb.append(path);
        sb.append(", st: ");
        sb.append(numValueOf);
        sb.append(", msg: ");
        sb.append(strOptString);
        sb.append(", duration: ");
        sb.append(j);
        sb.append(", logid: ");
        sb.append(strLIZ);
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
    }
}
