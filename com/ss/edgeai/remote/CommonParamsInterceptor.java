package com.ss.edgeai.remote;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.common.applog.NetUtil;
import com.ss.edgeai.EdgeAiRegistry;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public class CommonParamsInterceptor implements Interceptor {
    public final Context context;
    public final EdgeAiRegistry registry;

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) {
        com.bytedance.retrofit2.client.Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        HashMap map = new HashMap();
        NetUtil.putCommonParams(map, false);
        map.put("device_id", this.registry.getDeviceId());
        map.put(Constants.EXTRA_KEY_APP_VERSION, this.registry.getAppVersion());
        map.put("app_name", this.registry.getAppName());
        map.put("aid", String.valueOf(this.registry.getAid()));
        map.put("device_platform", "android");
        map.put("device_type", Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put("sdk_version", "1.1.1");
        map.put("net_status", NetworkUtils.getNetworkAccessType(this.context));
        HttpUrl.Builder builderNewBuilder2 = HttpUrl.parse(request.getUrl()).newBuilder();
        for (Map.Entry entry : map.entrySet()) {
            builderNewBuilder2.addQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        builderNewBuilder.url(builderNewBuilder2.build().toString());
        return chain.proceed(builderNewBuilder.build());
    }

    public CommonParamsInterceptor(Context context, EdgeAiRegistry edgeAiRegistry) {
        this.context = context;
        this.registry = edgeAiRegistry;
    }
}
