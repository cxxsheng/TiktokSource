package com.ss.android.ugc.aweme.discover.commodity.debug;

import android.content.Context;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class DRDebugRequestInterceptor implements Interceptor {
    public final long a = 600000;

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String url;
        LinkedTreeMap linkedTreeMap;
        String str;
        int iDoubleValue;
        ArrayList arrayList;
        BaseRequestContext baseRequestContext;
        Double d;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request element = chain.request();
        if (element == null || (url = element.getUrl()) == null) {
            url = "";
        }
        HttpUrl httpUrl = HttpUrl.parse(url);
        if (httpUrl != null) {
            Object storageItem = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext()).getStorageItem("ecom_search_bff_proxy", null, null);
            if (!(storageItem instanceof LinkedTreeMap) || (linkedTreeMap = (LinkedTreeMap) storageItem) == null) {
                linkedTreeMap = new LinkedTreeMap();
            }
            Object obj = linkedTreeMap.get("proxy_host");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            Object obj2 = linkedTreeMap.get("proxy_port");
            if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
                iDoubleValue = (int) d.doubleValue();
            } else {
                iDoubleValue = 6789;
            }
            Object obj3 = linkedTreeMap.get("proxy_routers");
            if (!(obj3 instanceof ArrayList) || (arrayList = (ArrayList) obj3) == null) {
                arrayList = new ArrayList();
            }
            if (!Intrinsics.areEqual(str, "") && arrayList.size() >= 1) {
                String strEncodedPath = httpUrl.encodedPath();
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (strEncodedPath.equals(next)) {
                        if (next != null) {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[搜索BFF调试中]，请求ip: ");
                            sb.append(str);
                            ToastUtil.showToast(applicationContext, StringBuilderCache.release(sb));
                            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                            builderNewBuilder.scheme("http");
                            builderNewBuilder.host(str);
                            builderNewBuilder.port(iDoubleValue);
                            HttpUrl httpUrlBuild = builderNewBuilder.build();
                            if (httpUrlBuild != null) {
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                Object extraInfo = element.getExtraInfo();
                                if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
                                    long j = this.a;
                                    baseRequestContext.protect_timeout = j;
                                    baseRequestContext.socket_connect_timeout = j;
                                    baseRequestContext.socket_read_timeout = j;
                                    baseRequestContext.socket_write_timeout = j;
                                }
                                Request.Builder builderNewBuilder2 = element.newBuilder();
                                builderNewBuilder2.url(httpUrlBuild.toString());
                                element = builderNewBuilder2.build();
                            }
                        }
                    }
                }
            }
        }
        SsResponse<?> ssResponseProceed = chain.proceed(element);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
