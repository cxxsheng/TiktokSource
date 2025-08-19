package com.bytedance.ies.ugc.classroom_host_impl.foundation.network;

import X.C1892260zET;
import X.C1902650zVE;
import com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall;
import com.bytedance.classroom.hostapi.dependency.network.HttpResponse;
import com.bytedance.classroom.hostapi.dependency.network.NameValuePair;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ClassroomHostNetwork implements IHostNetwork {
    public static final C1902650zVE Companion = new Object() { // from class: X.0zVE
    };
    public static final String HOST_API_URL;
    public final IClassroomApi apiService;

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork
    public String domain() {
        return "https://api.xuelangapp.com";
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork
    public Gson gson() {
        GsonProvider gsonProvider = GsonProvider.CC.get();
        if (gsonProvider != null) {
            return gsonProvider.getGson();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zVE] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        HOST_API_URL = StringBuilderCache.release(sb);
    }

    public ClassroomHostNetwork() {
        String baseUrl = HOST_API_URL;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.apiService = (IClassroomApi) RetrofitFactoryExtKt.LIZ().create(baseUrl).create(IClassroomApi.class);
    }

    private final Map<String, String> convertNameValuePairToMap(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (NameValuePair nameValuePair : list) {
                map.put(nameValuePair.getName(), nameValuePair.getValue());
            }
            return map;
        }
        return map;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork
    public ClassroomHttpCall<HttpResponse> get(String url, List<NameValuePair> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new C1892260zET(this.apiService.get(url, convertNameValuePairToMap(headers)));
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork
    public ClassroomHttpCall<HttpResponse> post(String url, List<NameValuePair> headers, String str, byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        return new C1892260zET(this.apiService.post(url, new TypedByteArray(str, body, new String[0]), convertNameValuePairToMap(headers)));
    }
}
