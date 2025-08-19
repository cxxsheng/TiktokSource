package com.bytedance.bdturing.ttnet;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public class BdTuringInterceptor implements Interceptor {
    public static volatile BdTuringInterceptor b;
    public Map<String, String> a;

    public static BdTuringInterceptor LIZ() {
        if (b == null) {
            synchronized (BdTuringInterceptor.class) {
                if (b == null) {
                    b = new BdTuringInterceptor();
                }
            }
        }
        return b;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(request.getHeaders());
        if (this.a == null) {
            this.a = new HashMap();
        }
        if (TextUtils.isEmpty((CharSequence) ((HashMap) this.a).get("x-vc-bdturing-sdk-version"))) {
            ((HashMap) this.a).put("x-vc-bdturing-sdk-version", "4.0.2.cn");
        }
        Map<String, String> map = this.a;
        if (map != null) {
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                linkedList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.headers(linkedList);
        return chain.proceed(builderNewBuilder.build());
    }
}
