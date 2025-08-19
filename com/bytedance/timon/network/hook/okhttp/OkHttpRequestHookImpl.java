package com.bytedance.timon.network.hook.okhttp;

import X.AbstractC1242970iLE;
import X.C1255930ig8;
import android.net.Uri;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.TimonNetworkDropException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;

/* loaded from: classes21.dex */
public final class OkHttpRequestHookImpl extends AbstractC1242970iLE {
    public HashMap<String, ArrayList<String>> LIZ;
    public HashMap<String, ArrayList<String>> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public final Request LJI;

    @Override // X.InterfaceC1243020iLJ
    public final void LIZIZ() {
        this.LJFF = true;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "okhttp";
    }

    @Override // X.InterfaceC1095720eVj
    public final String LIZ() {
        return this.LJI.method();
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZLLL() throws TimonNetworkDropException {
        throw new TimonNetworkDropException();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        return this.LJI.url().host();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        return this.LJI.url().encodedPath();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        return this.LJI.url().scheme();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        return this.LJI.url().toString();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if ((!((HashMap) this.LIZJ.getValue()).isEmpty()) || (!((HashMap) this.LIZLLL.getValue()).isEmpty()) || (!((HashSet) this.LJ.getValue()).isEmpty()) || this.LJFF) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        MediaType mediaTypeContentType;
        RequestBody requestBodyBody = this.LJI.body();
        if (requestBodyBody != null) {
            mediaTypeContentType = requestBodyBody.contentType();
        } else {
            mediaTypeContentType = null;
        }
        if (!C1255930ig8.LIZ(mediaTypeContentType)) {
            return null;
        }
        Buffer buffer = new Buffer();
        try {
            RequestBody requestBodyBody2 = this.LJI.newBuilder().build().body();
            if (requestBodyBody2 != null) {
                requestBodyBody2.writeTo(buffer);
            }
            String utf8 = buffer.readUtf8();
            CloseableKt.closeFinally(buffer, null);
            return utf8;
        } finally {
            th = th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        Map<String, List<String>> multimap;
        HashMap<String, ArrayList<String>> map = this.LIZIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            Headers headers = this.LJI.headers();
            if (headers != null && (multimap = headers.toMultimap()) != null) {
                for (Map.Entry<String, List<String>> entry : multimap.entrySet()) {
                    String key = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "header.key");
                    String str = key;
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    if (str != null) {
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        ArrayList arrayList = (ArrayList) map3.get(lowerCase);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List<String> value = entry.getValue();
                        if (value != null) {
                            Iterator<T> it = value.iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next());
                            }
                        }
                        map3.put(lowerCase, arrayList);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
            }
            this.LIZIZ = map3;
            map2 = map3;
        }
        return map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1095720eVj
    public final Map<String, List<String>> getQueries() {
        HashMap<String, ArrayList<String>> map = this.LIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            Uri uri = Uri.parse(getUrl());
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkExpressionValueIsNotNull(queryParameterNames, "uri.queryParameterNames");
            for (String name : queryParameterNames) {
                ArrayList arrayList = (ArrayList) map3.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<String> queryParameters = uri.getQueryParameters(name);
                Intrinsics.checkExpressionValueIsNotNull(queryParameters, "uri.getQueryParameters(name)");
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                map3.put(name, arrayList);
            }
            this.LIZ = map3;
            map2 = map3;
        }
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.Request LJI() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.hook.okhttp.OkHttpRequestHookImpl.LJI():okhttp3.Request");
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZJ(Map<String, String> map) {
        ((HashMap) this.LIZJ.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJ(Map<String, String> map) {
        ((HashMap) this.LIZLLL.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJFF(Set<String> set) {
        ((AbstractCollection) this.LJ.getValue()).addAll(set);
    }

    public OkHttpRequestHookImpl(Request request, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LJI = request;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(137));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(136));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(46));
    }
}
