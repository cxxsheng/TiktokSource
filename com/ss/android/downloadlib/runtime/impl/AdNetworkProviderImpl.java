package com.ss.android.downloadlib.runtime.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.INetworkApi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.download.api.common.DefaultNetApi;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IDownloadFileCallback;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdNetworkProviderImpl implements IAdNetworkProvider {
    public static final Companion Companion = new Companion();
    public Boolean enableOptExecuteMethod;
    public final boolean enableRuntime;

    public static final class Companion {
    }

    public AdNetworkProviderImpl(boolean z, Boolean bool) {
        this.enableRuntime = z;
        this.enableOptExecuteMethod = bool;
    }

    private final Triple<Map<String, String>, String, IAdCommonApi> triple(String str, IAdNetworkDepend iAdNetworkDepend) {
        String str2;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = parseUrl(str, linkedHashMap);
        Object objLIZIZ = null;
        if (url != null) {
            str2 = (String) url.first;
            obj = url.second;
        } else {
            str2 = null;
            obj = null;
        }
        if (str2 != null) {
            objLIZIZ = iAdNetworkDepend.LIZIZ(IAdCommonApi.class, str2);
        }
        return new Triple<>(linkedHashMap, obj, objLIZIZ);
    }

    private final String appendQueryParams(String str, Map<String, ? extends Object> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
                return string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.ru.im.AdNetworkProviderImpl", "apqp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return str;
    }

    private final Pair<String, String> parseUrl(String str, Map<String, String> map) {
        String encodedQuery;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Uri uri = Uri.parse(str);
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String scheme = uri.getScheme();
            String host = uri.getHost();
            int port = uri.getPort();
            if (host != null) {
                if (scheme != null) {
                    sb.append(scheme);
                    sb.append("://");
                }
                sb.append(host);
                if (port > 0) {
                    sb.append(':');
                    sb.append(port);
                }
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "buffer.toString()");
            String encodedPath = uri.getEncodedPath();
            if (map != null && (encodedQuery = uri.getEncodedQuery()) != null) {
                Object[] array = StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array != null) {
                    for (String str2 : (String[]) array) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                        if (iIndexOf$default >= 0) {
                            if (str2 != null) {
                                String strSubstring = str2.substring(0, iIndexOf$default);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                                String strSubstring2 = str2.substring(iIndexOf$default + 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                                map.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        } else {
                            map.put(URLDecoder.decode(str2, "UTF-8"), "");
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            return new Pair<>(string, encodedPath);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ru.im.AdNetworkProviderImpl", "paur", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdNetworkProvider
    public void downloadFile(String str, Map<String, String> map, IDownloadFileCallback iDownloadFileCallback) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "downloadFile", "采用Runtime的能力,实现下载文件的能力");
            downloadFileByRuntime(str, map, iDownloadFileCallback);
        } else {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "downloadFile", "未采用Runtime的能力,所以不支持下载文件的能力");
        }
    }

    private final void downloadFileByRuntime(String str, Map<String, String> map, IDownloadFileCallback iDownloadFileCallback) {
        Call<TypedInput> callDownloadFile;
        SsResponse<TypedInput> ssResponseExecute;
        InputStream inputStreamIn;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null) {
            iDownloadFileCallback.onDownloadFileError(new Throwable("未初始化runtime-impl network"));
            return;
        }
        Triple<Map<String, String>, String, IAdCommonApi> triple = triple(appendQueryParams(str, map), iAdNetworkDepend);
        Map<String, String> first = triple.getFirst();
        String second = triple.getSecond();
        IAdCommonApi third = triple.getThird();
        if (third != null && (callDownloadFile = third.downloadFile(second, first, null, true)) != null && (ssResponseExecute = callDownloadFile.execute()) != null && ssResponseExecute.isSuccessful()) {
            TypedInput typedInputBody = ssResponseExecute.body();
            if (typedInputBody != null && (inputStreamIn = typedInputBody.in()) != null) {
                iDownloadFileCallback.onDownloadFileResponse(inputStreamIn);
                return;
            } else {
                iDownloadFileCallback.onDownloadFileError(new Throwable("response body stream is null"));
                return;
            }
        }
        iDownloadFileCallback.onDownloadFileError(new Throwable("network error"));
    }

    @Override // com.ss.android.download.api.runtime.IAdNetworkProvider
    public void postForm(String str, Map<String, String> map, Map<String, String> map2, IHttpCallback iHttpCallback) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postForm", "采用Runtime的能力,实现表单提交的能力");
            postFormByRuntime(str, map, map2, iHttpCallback);
        } else {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postForm", "未采用Runtime能力,所以不支持表单提交的能力");
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdNetworkProvider
    public void postJson(String str, Map<String, String> map, JSONObject jSONObject, IHttpCallback iHttpCallback) throws JSONException {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postJson", "采用Runtime的能力,实现Json提交的能力");
            postJsonByRuntime(str, map, jSONObject, iHttpCallback);
        } else {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postJson", "未采用Runtime的能力,所以不支持Json提交的能力");
        }
    }

    @Override // com.ss.android.download.api.config.DownloadNetworkFactory
    public void execute(String str, String str2, Map<String, Object> map, IHttpCallback iHttpCallback) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "execute", "采用Runtime的能力,发送网络请求");
            executeByRuntime(str, str2, map, iHttpCallback);
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "execute", "未开启Runtime能力,使用初始化注入的能力发送网络请求");
        DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
        if (downloadNetworkFactory == null) {
            return;
        }
        downloadNetworkFactory.execute(str, str2, map, iHttpCallback);
    }

    private final void postFormByRuntime(String str, Map<String, String> map, Map<String, String> map2, IHttpCallback iHttpCallback) {
        Call<String> callDoPostForm;
        SsResponse<String> ssResponseExecute;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null) {
            iHttpCallback.onError(new Throwable("未初始化runtime-impl network"));
            return;
        }
        Triple<Map<String, String>, String, IAdCommonApi> triple = triple(appendQueryParams(str, map2), iAdNetworkDepend);
        Map<String, String> first = triple.getFirst();
        String second = triple.getSecond();
        IAdCommonApi third = triple.getThird();
        if (third != null && (callDoPostForm = third.doPostForm(second, map, first, null, true)) != null && (ssResponseExecute = callDoPostForm.execute()) != null && ssResponseExecute.isSuccessful()) {
            if (!TextUtils.isEmpty(ssResponseExecute.body())) {
                iHttpCallback.onResponse(ssResponseExecute.body());
                return;
            } else {
                iHttpCallback.onError(new Throwable("response is empty"));
                return;
            }
        }
        iHttpCallback.onError(new Throwable("network error"));
    }

    private final void postJsonByRuntime(String str, Map<String, String> map, JSONObject jSONObject, IHttpCallback iHttpCallback) throws JSONException {
        Call<String> callDoPostJson;
        SsResponse<String> ssResponseExecute;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null) {
            if (iHttpCallback != null) {
                iHttpCallback.onError(new Throwable("未初始化runtime-impl network"));
                return;
            }
            return;
        }
        Triple<Map<String, String>, String, IAdCommonApi> triple = triple(appendQueryParams(str, map), iAdNetworkDepend);
        Map<String, String> first = triple.getFirst();
        String second = triple.getSecond();
        IAdCommonApi third = triple.getThird();
        JsonObject jsonObject = new JsonObject();
        try {
            JsonElement jsonElement = new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(extraJson.toString())");
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            Intrinsics.checkExpressionValueIsNotNull(asJsonObject, "JsonParser().parse(extra….toString()).asJsonObject");
            jsonObject = asJsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ru.im.AdNetworkProviderImpl", "postJsonByRuntime", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, false, e, "转化json格式错误,无法传递参数");
        }
        if (third != null && (callDoPostJson = third.doPostJson(second, jsonObject, first, null, true)) != null && (ssResponseExecute = callDoPostJson.execute()) != null && ssResponseExecute.isSuccessful()) {
            if (!TextUtils.isEmpty(ssResponseExecute.body())) {
                iHttpCallback.onResponse(ssResponseExecute.body());
                return;
            } else {
                iHttpCallback.onError(new Throwable("response is empty"));
                return;
            }
        }
        iHttpCallback.onError(new Throwable("network error"));
    }

    private final void executeByRuntime(String str, String str2, Map<String, Object> map, final IHttpCallback iHttpCallback) {
        Map<String, String> map2;
        Call<String> callDoGet;
        SsResponse<String> ssResponseExecute;
        String str3;
        String str4;
        INetworkApi iNetworkApi;
        Call<String> callDoPost;
        SsResponse<String> ssResponseExecute2;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null) {
            iHttpCallback.onError(new Throwable("未初始化runtime-impl network"));
            return;
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 70454) {
                if (iHashCode == 2461856 && str.equals("POST")) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Pair<String, String> url = parseUrl(str2, linkedHashMap);
                        if (url != null) {
                            str3 = (String) url.first;
                            str4 = (String) url.second;
                        } else {
                            str3 = null;
                            str4 = null;
                        }
                        if (str3 == null) {
                            iNetworkApi = null;
                        } else {
                            iNetworkApi = (INetworkApi) iAdNetworkDepend.LIZIZ(INetworkApi.class, str3);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (map != null && (!map.isEmpty())) {
                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
                            }
                        }
                        if (iNetworkApi != null && (callDoPost = iNetworkApi.doPost(40960, str4, linkedHashMap, linkedHashMap2, null, null)) != null && (ssResponseExecute2 = callDoPost.execute()) != null && ssResponseExecute2.isSuccessful()) {
                            if (!TextUtils.isEmpty(ssResponseExecute2.body())) {
                                iHttpCallback.onResponse(ssResponseExecute2.body());
                                return;
                            } else {
                                iHttpCallback.onError(new Throwable("response is empty"));
                                return;
                            }
                        }
                        iHttpCallback.onError(new Throwable("network error"));
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.ru.im.AdNetworkProviderImpl", "executeByRuntime", "java/lang/Exception", ProfileManager.VERSION);
                        iHttpCallback.onError(new Throwable("network error"));
                        GlobalInfo.getTTMonitor().monitorException(e, "post request error");
                        return;
                    }
                }
            } else if (str.equals("GET")) {
                if (str2 == null) {
                    TTDownloaderLogger.INSTANCE.innerLogE("AdNetworkProviderImpl", "executeByRuntime", "发送get请求时,请求地址为空,不能执行后续逻辑");
                    return;
                }
                if (Intrinsics.areEqual(this.enableOptExecuteMethod, Boolean.TRUE)) {
                    Triple<Map<String, String>, String, IAdCommonApi> triple = triple(appendQueryParams(str2, map), iAdNetworkDepend);
                    Map<String, String> first = triple.getFirst();
                    String second = triple.getSecond();
                    IAdCommonApi third = triple.getThird();
                    if (third != null && (callDoGet = third.doGet(second, first, null, true)) != null && (ssResponseExecute = callDoGet.execute()) != null && ssResponseExecute.isSuccessful()) {
                        if (!TextUtils.isEmpty(ssResponseExecute.body())) {
                            iHttpCallback.onResponse(ssResponseExecute.body());
                            return;
                        } else {
                            iHttpCallback.onError(new Throwable("response is empty"));
                            return;
                        }
                    }
                    iHttpCallback.onError(new Throwable("network error"));
                    return;
                }
                if (map != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                        String key = entry2.getKey();
                        Object value = entry2.getValue();
                        if (!(value instanceof String)) {
                            value = null;
                        }
                        kotlin.Pair pair = TuplesKt.to(key, value);
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    map2 = MapsKt__MapsKt.toMap(arrayList);
                } else {
                    map2 = null;
                }
                iAdNetworkDepend.LIZ().doGet(str2, map2, null, true).enqueue(new Callback<String>() { // from class: com.ss.android.downloadlib.runtime.impl.AdNetworkProviderImpl.executeByRuntime.1
                    @Override // com.bytedance.retrofit2.Callback
                    public void onFailure(Call<String> call, Throwable th) {
                        iHttpCallback.onError(new Throwable("network error"));
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        if (ssResponse.isSuccessful() && !TextUtils.isEmpty(ssResponse.body())) {
                            iHttpCallback.onResponse(ssResponse.body());
                        } else {
                            iHttpCallback.onError(new Throwable("response is empty"));
                        }
                    }
                });
                return;
            }
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdNetworkProviderImpl", "executeByRuntime", "暂时不处理其余的网络请求");
    }

    @Override // com.ss.android.download.api.config.DownloadNetworkFactory
    public void postBody(String str, byte[] bArr, String str2, int i, IHttpCallback iHttpCallback) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postBody", "采用Runtime的能力, 进行postBody网络请求");
            postBodyByRuntime(str, bArr, str2, i, iHttpCallback);
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdNetworkProviderImpl", "postBody", "未开启Runtime能力,使用初始化注入的能力进行postBody网络请求");
        DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
        if (downloadNetworkFactory == null) {
            return;
        }
        downloadNetworkFactory.postBody(str, bArr, str2, i, iHttpCallback);
    }

    private final void postBodyByRuntime(String str, byte[] bArr, String str2, int i, final IHttpCallback iHttpCallback) {
        DefaultNetApi defaultNetApi;
        Call callDoPostBody$default;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        if (iAdNetworkDepend == null) {
            iHttpCallback.onError(new Throwable("未初始化runtime-impl network"));
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = parseUrl(str, linkedHashMap);
        if (url != null) {
            String str3 = (String) url.first;
            String str4 = (String) url.second;
            if (str3 != null && (defaultNetApi = (DefaultNetApi) iAdNetworkDepend.LIZIZ(DefaultNetApi.class, str3)) != null && (callDoPostBody$default = DefaultNetApi.DefaultImpls.doPostBody$default(defaultNetApi, str4, new TypedByteArray(str2, bArr, new String[0]), linkedHashMap, null, false, 24, null)) != null) {
                callDoPostBody$default.enqueue(new Callback<String>() { // from class: com.ss.android.downloadlib.runtime.impl.AdNetworkProviderImpl.postBodyByRuntime.1
                    @Override // com.bytedance.retrofit2.Callback
                    public void onFailure(Call<String> call, Throwable th) {
                        iHttpCallback.onError(th);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        iHttpCallback.onResponse(ssResponse.body());
                    }
                });
            }
        }
    }
}
