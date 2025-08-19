package com.bytedance.pia.core.worker.network;

import X.C0WAT;
import X.C1G1A;
import X.C1GBK;
import X.InterfaceC1526160phz;
import X.InterfaceC410580Fwb;
import android.net.Uri;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.worker.network.WorkerDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.vmsdk.net.INetCallback;
import com.bytedance.vmsdk.net.IReleasable;
import com.bytedance.vmsdk.net.Request;
import com.bytedance.vmsdk.net.Response;
import com.bytedance.vmsdk.worker.IWorkerDelegate;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class WorkerDelegate implements IWorkerDelegate {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC410580Fwb LIZJ;
    public final C1G1A LIZLLL;

    public static String LIZ(List list) {
        Object next;
        String value;
        String lowerCase;
        Iterator it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            String name = ((Header) next).getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = name.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } while (!Intrinsics.areEqual(lowerCase, "content-type"));
        Header header = (Header) next;
        if (header == null || (value = header.getValue()) == null) {
            return "application/json";
        }
        return value;
    }

    @Override // com.bytedance.vmsdk.worker.IWorkerDelegate
    public final String fetchWithUrlSync(final String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = C0WAT.LIZ(this.LIZLLL.LIZ(new InterfaceC1526160phz() { // from class: X.1G15
                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ Map getOptions() {
                    return null;
                }

                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ Map getRequestHeaders() {
                    return null;
                }

                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ boolean isForMainFrame() {
                    return false;
                }

                @Override // X.InterfaceC1526160phz
                public final Uri getUrl() {
                    return Uri.parse(str);
                }
            }, LoadFrom.Auto));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.n.WorkerDelegate", "fetchWithUrlSync", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.vmsdk.worker.IWorkerDelegate
    public final IReleasable loadAsync(Request request, final INetCallback<Response> iNetCallback, final INetCallback<Throwable> iNetCallback2) {
        String url;
        Object objCreateFailure;
        JSONObject jSONObject;
        RequestBody requestBodyCreate;
        final Call<TypedInput> callDeleteStreamRequest;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("Begin to fetch (URL: ");
        if (request != null) {
            url = request.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        sb.append(')');
        C1GBK.LJI(6, StringBuilderCache.release(sb), null);
        if (request != null && iNetCallback != null) {
            if (iNetCallback2 != null) {
                String strRemove = request.getHeaders().remove("pia-fetch-params");
                if (strRemove != null) {
                    try {
                        objCreateFailure = new JSONObject(strRemove);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.n.WorkerDelegate", "loas", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    jSONObject = (JSONObject) objCreateFailure;
                } else {
                    jSONObject = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append("Read fetch parameter (Params: ");
                sb2.append(jSONObject);
                sb2.append(')');
                C1GBK.LJI(6, StringBuilderCache.release(sb2), null);
                boolean zOptBoolean = false;
                if (jSONObject != null) {
                    zOptBoolean = jSONObject.optBoolean("needCommonParams", false);
                }
                if (!request.getHeaders().containsKey("User-Agent")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.LIZ);
                    sb3.append("Append 'User-Agent' for fetch (URL: ");
                    sb3.append(request.getUrl());
                    sb3.append(')');
                    C1GBK.LJI(6, StringBuilderCache.release(sb3), null);
                    request.getHeaders().put("User-Agent", this.LIZIZ);
                }
                Uri uri = Uri.parse(request.getUrl());
                if (uri != null && uri.getHost() != null && uri.getScheme() != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(uri.getScheme());
                    sb4.append("://");
                    sb4.append(uri.getHost());
                    sb4.append("/");
                    String strRelease = StringBuilderCache.release(sb4);
                    if (strRelease != null) {
                        IWorkerRetrofitApi iWorkerRetrofitApi = (IWorkerRetrofitApi) this.LIZJ.create(strRelease, IWorkerRetrofitApi.class);
                        Map<String, String> headers = request.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                        ArrayList arrayList = new ArrayList(headers.size());
                        for (Map.Entry<String, String> entry : headers.entrySet()) {
                            arrayList.add(new Header(entry.getKey(), entry.getValue()));
                        }
                        List<Header> list = CollectionsKt___CollectionsKt.toList(arrayList);
                        MediaType mediaType = MediaType.parse(LIZ(list));
                        InputStream body = request.getBody();
                        if (body != null) {
                            requestBodyCreate = RequestBody.create(mediaType, ByteStreamsKt.readBytes(body));
                        } else {
                            requestBodyCreate = null;
                        }
                        String method = request.getMethod();
                        Intrinsics.checkNotNullExpressionValue(method, "request.method");
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = method.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        switch (lowerCase.hashCode()) {
                            case -1335458389:
                                if (lowerCase.equals("delete")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.deleteStreamRequest(zOptBoolean, uri.toString(), list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.deleteStreamRequest(… uri.toString(), headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case -1249474914:
                                if (lowerCase.equals("options")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.optionsStreamRequest(zOptBoolean, uri.toString(), list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.optionsStreamRequest… uri.toString(), headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case 102230:
                                if (lowerCase.equals(FetchV3Method.METHOD_GET)) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.getStreamRequest(zOptBoolean, uri.toString(), list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.getStreamRequest(nee… uri.toString(), headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case 111375:
                                if (lowerCase.equals("put")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.putStreamRequest(zOptBoolean, uri.toString(), requestBodyCreate, list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.putStreamRequest(nee…oString(), body, headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case 3198432:
                                if (lowerCase.equals("head")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.headStreamRequest(zOptBoolean, uri.toString(), list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.headStreamRequest(ne… uri.toString(), headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case 3446944:
                                if (lowerCase.equals("post")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.postStreamRequest(zOptBoolean, uri.toString(), requestBodyCreate, list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.postStreamRequest(ne…oString(), body, headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            case 106438728:
                                if (lowerCase.equals("patch")) {
                                    callDeleteStreamRequest = iWorkerRetrofitApi.patchStreamRequest(zOptBoolean, uri.toString(), requestBodyCreate, list);
                                    Intrinsics.checkNotNullExpressionValue(callDeleteStreamRequest, "api.patchStreamRequest(n…oString(), body, headers)");
                                    break;
                                }
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                            default:
                                C1GBK.LIZLLL(6, this.LIZ + "Fetch failed (Reason: Invalid method!)", null);
                                iNetCallback2.execute(new Error("Invalid method!"));
                                return null;
                        }
                        callDeleteStreamRequest.enqueue(new ExpandCallback<TypedInput>() { // from class: X.0jdf
                            @Override // com.bytedance.retrofit2.ExpandCallback
                            public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                            }

                            @Override // com.bytedance.retrofit2.Callback
                            public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                            }

                            @Override // com.bytedance.retrofit2.Callback
                            public final void onFailure(Call<TypedInput> call, Throwable th2) {
                                String message;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(this.a.LIZ);
                                sb5.append("Fetch failed (Reason: ");
                                if (th2 != null) {
                                    message = th2.getMessage();
                                } else {
                                    message = null;
                                }
                                sb5.append(message);
                                sb5.append(')');
                                C1GBK.LIZLLL(6, StringBuilderCache.release(sb5), null);
                                iNetCallback2.execute(th2);
                            }

                            @Override // com.bytedance.retrofit2.ExpandCallback
                            public final void onAsyncResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                                String strRelease2;
                                if (ssResponse == null) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(this.a.LIZ);
                                    sb5.append("Fetch failed (Reason: Invalid response!)");
                                    C1GBK.LIZLLL(6, StringBuilderCache.release(sb5), null);
                                    iNetCallback2.execute(new Error("Invalid response!"));
                                    return;
                                }
                                String url2 = ssResponse.raw().getUrl();
                                int status = ssResponse.raw().getStatus();
                                List<Header> headers2 = ssResponse.raw().getHeaders();
                                Intrinsics.checkNotNullExpressionValue(headers2, "response.raw().headers");
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers2, 10)), 16));
                                for (Header header : headers2) {
                                    Pair pair = new Pair(header.getName(), header.getValue());
                                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                }
                                WorkerDelegate workerDelegate = this.a;
                                List<Header> listHeaders = ssResponse.headers();
                                Intrinsics.checkNotNullExpressionValue(listHeaders, "response.headers()");
                                workerDelegate.getClass();
                                MediaType mediaType2 = MediaType.parse(WorkerDelegate.LIZ(listHeaders));
                                if (mediaType2 != null) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(mediaType2.type());
                                    sb6.append('/');
                                    sb6.append(mediaType2.subtype());
                                    strRelease2 = StringBuilderCache.release(sb6);
                                } else {
                                    strRelease2 = null;
                                }
                                InputStream inputStreamIn = ssResponse.raw().getBody().in();
                                if (strRelease2 == null) {
                                    strRelease2 = "application/json";
                                }
                                Response response = new Response(url2, status, linkedHashMap, inputStreamIn, strRelease2);
                                C1GBK.LJI(6, this.a.LIZ + "Fetch successfully (URL: " + url2 + ')', null);
                                iNetCallback.execute(response);
                            }
                        });
                        return new IReleasable() { // from class: X.1G14
                            @Override // com.bytedance.vmsdk.net.IReleasable
                            public final void release() {
                                callDeleteStreamRequest.cancel();
                            }
                        };
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LIZ);
                sb5.append("Fetch failed (Reason: Invalid url!)");
                C1GBK.LIZLLL(6, StringBuilderCache.release(sb5), null);
                iNetCallback2.execute(new Error("Invalid url!"));
                return null;
            }
        } else if (iNetCallback2 != null) {
            iNetCallback2.execute(new NullPointerException());
        }
        return null;
    }

    public WorkerDelegate(String logTag, String userAgent, InterfaceC410580Fwb retrofit, C1G1A resourceLoader) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        this.LIZ = logTag;
        this.LIZIZ = userAgent;
        this.LIZJ = retrofit;
        this.LIZLLL = resourceLoader;
    }
}
