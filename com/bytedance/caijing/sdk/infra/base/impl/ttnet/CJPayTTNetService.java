package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.retrofit.RequestVertifyInterceptor;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.retrofit.SsInterceptor;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class CJPayTTNetService {
    public static final Map<String, Retrofit> LIZ = new HashMap();
    public static final Client.Provider LIZIZ = new Client.Provider() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.CJPayTTNetService.1
        @Override // com.bytedance.retrofit2.client.Client.Provider
        public final Client get() {
            return new SsRetrofitClient();
        }
    };

    public static Retrofit LIZ(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(-1314058905);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    public static synchronized Retrofit LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, Retrofit> map = LIZ;
        Retrofit retrofit = (Retrofit) ((HashMap) map).get(str);
        if (retrofit != null) {
            return retrofit;
        }
        ArrayList arrayList = new ArrayList();
        List<Interceptor> list = CJPayTTNetInterceptorManager.LIZ;
        if (list != null) {
            arrayList.addAll(list);
        }
        Retrofit retrofitCreateRetrofit = RetrofitUtils.createRetrofit(str, arrayList, (Converter.Factory) null, (CallAdapter.Factory) null, LIZIZ);
        ((HashMap) map).put(str, retrofitCreateRetrofit);
        return retrofitCreateRetrofit;
    }

    public static synchronized Retrofit LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Interceptor> list = CJPayTTNetInterceptorManager.LIZ;
        if (list != null) {
            arrayList.addAll(list);
        }
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.setEndpoint(str);
        builder.client(LIZIZ);
        builder.httpExecutor(new SsHttpExecutor());
        builder.addConverterFactory(GsonConverterFactory.create());
        arrayList.add(0, new SsInterceptor());
        arrayList.add(new RequestVertifyInterceptor());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            builder.addInterceptor((Interceptor) it.next());
        }
        builder.callbackExecutor(new CallingThreadExecutor());
        return LIZ(builder);
    }

    public static synchronized <S> S LIZIZ(String str, Class<S> cls) {
        return (S) RetrofitUtils.createService(LIZJ(str), cls);
    }
}
