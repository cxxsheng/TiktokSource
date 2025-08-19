package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import com.android.ttcjpaysdk.base.network.ICJPayInterceptor;
import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpCallBack;
import com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpResponse;
import com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService;
import com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSHttpProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OKHttpServiceImpl implements OKHttpService {
    public static OKHttpResponse LIZ(Response response) {
        OKHttpResponse oKHttpResponse = new OKHttpResponse();
        if (response != null) {
            oKHttpResponse.setCode(response.code());
            oKHttpResponse.setMessage(response.message());
            oKHttpResponse.setHeaders(LIZIZ(response));
        }
        return oKHttpResponse;
    }

    public static Map LIZIZ(Response response) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers headers = response.headers();
        if (headers != null) {
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                String strName = headers.name(i);
                String strValue = headers.value(i);
                if (strName != null && strName.length() != 0) {
                    linkedHashMap.put(strName, strValue);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final void addInterceptor(String str, ICJPayInterceptor iCJPayInterceptor) {
        throw null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final void downloadFileOKHttp(String str, final OKHttpCallBack oKHttpCallBack) {
        OkHttpClient okHttpClient = CJPayHSHttpProvider.SingleTonHolder.LIZ.LIZ;
        if (okHttpClient != null) {
            try {
                Request.Builder builder = new Request.Builder();
                builder.url(str);
                okHttpClient.newCall(builder.build()).enqueue(new Callback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl.downloadFileOKHttp.1
                    @Override // okhttp3.Callback
                    public final void onFailure(Call call, IOException e) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(e, "e");
                        OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                        if (oKHttpCallBack2 != null) {
                            oKHttpCallBack2.onFailure();
                        }
                    }

                    @Override // okhttp3.Callback
                    public final void onResponse(Call call, Response response) {
                        InputStream inputStreamByteStream = null;
                        if (response != null && response.body() != null) {
                            OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                            if (oKHttpCallBack2 != null) {
                                this.getClass();
                                OKHttpResponse oKHttpResponse = new OKHttpResponse();
                                if (response != null) {
                                    ResponseBody responseBodyBody = response.body();
                                    if (responseBodyBody != null) {
                                        inputStreamByteStream = responseBodyBody.byteStream();
                                    }
                                    oKHttpResponse.setInputSteam(inputStreamByteStream);
                                    oKHttpResponse.setHeaders(OKHttpServiceImpl.LIZIZ(response));
                                }
                                oKHttpCallBack2.onResponse("", oKHttpResponse);
                                return;
                            }
                            return;
                        }
                        OKHttpCallBack oKHttpCallBack3 = oKHttpCallBack;
                        if (oKHttpCallBack3 == null) {
                            return;
                        }
                        oKHttpCallBack3.onFailure();
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ok.okh1", "dowfiokht", "java/lang/Exception", ProfileManager.VERSION);
                if (oKHttpCallBack != null) {
                    oKHttpCallBack.onFailure();
                    return;
                }
                return;
            }
        }
        if (oKHttpCallBack != null) {
            oKHttpCallBack.onFailure();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final ICJPayRequest getOKHttp(String str, Map<String, String> map, final OKHttpCallBack oKHttpCallBack) {
        CJPayHSINetCallback cJPayHSINetCallback = new CJPayHSINetCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl$getOKHttp$okHttpCallback$1
            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZ() {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    oKHttpCallBack2.onFailure();
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZIZ(String str2, Response response) {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    this.getClass();
                    oKHttpCallBack2.onResponse(str2, OKHttpServiceImpl.LIZ(response));
                }
            }
        };
        CJPayHSHttpService$RequestBuilder cJPayHSHttpService$RequestBuilder = new CJPayHSHttpService$RequestBuilder();
        cJPayHSHttpService$RequestBuilder.LIZIZ = cJPayHSINetCallback;
        cJPayHSHttpService$RequestBuilder.LIZ = str;
        cJPayHSHttpService$RequestBuilder.LJ = map;
        CJPayHSHttpRequest cJPayHSHttpRequest = new CJPayHSHttpRequest();
        cJPayHSHttpRequest.LIZIZ = cJPayHSHttpService$RequestBuilder.LIZ;
        cJPayHSHttpRequest.LJ = null;
        cJPayHSHttpRequest.LIZJ = cJPayHSHttpService$RequestBuilder.LIZIZ;
        cJPayHSHttpRequest.LIZLLL = cJPayHSHttpService$RequestBuilder.LJ;
        CJPayHSHttpProvider cJPayHSHttpProvider = CJPayHSHttpProvider.SingleTonHolder.LIZ;
        cJPayHSHttpProvider.getClass();
        Callback callback = cJPayHSHttpRequest.LIZJ;
        if (callback == null) {
            callback = cJPayHSHttpProvider.LIZIZ;
        }
        cJPayHSHttpProvider.LIZ.newCall(cJPayHSHttpRequest.LIZLLL()).enqueue(callback);
        return new CJPayOKHttpRequest();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final ICJPayRequest postFormOKHttp(String str, Map<String, String> map, Map<String, String> map2, final OKHttpCallBack oKHttpCallBack) {
        CJPayHSINetCallback cJPayHSINetCallback = new CJPayHSINetCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl$postFormOKHttp$okHttpCallback$1
            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZ() {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    oKHttpCallBack2.onFailure();
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZIZ(String str2, Response response) {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    this.getClass();
                    oKHttpCallBack2.onResponse(str2, OKHttpServiceImpl.LIZ(response));
                }
            }
        };
        CJPayHSHttpService$RequestBuilder cJPayHSHttpService$RequestBuilder = new CJPayHSHttpService$RequestBuilder();
        cJPayHSHttpService$RequestBuilder.LIZIZ = cJPayHSINetCallback;
        cJPayHSHttpService$RequestBuilder.LIZJ = map;
        cJPayHSHttpService$RequestBuilder.LIZ = str;
        cJPayHSHttpService$RequestBuilder.LJ = map2;
        cJPayHSHttpService$RequestBuilder.LIZ().LIZ(false);
        return new CJPayOKHttpRequest();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final ICJPayRequest postJsonOKHttp(String str, Map<String, String> map, JSONObject jSONObject, final OKHttpCallBack oKHttpCallBack) {
        CJPayHSINetCallback cJPayHSINetCallback = new CJPayHSINetCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl$postJsonOKHttp$okHttpCallback$2
            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZ() {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    oKHttpCallBack2.onFailure();
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZIZ(String str2, Response response) {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    this.getClass();
                    oKHttpCallBack2.onResponse(str2, OKHttpServiceImpl.LIZ(response));
                }
            }
        };
        try {
            CJPayHSHttpService$RequestBuilder cJPayHSHttpService$RequestBuilder = new CJPayHSHttpService$RequestBuilder();
            cJPayHSHttpService$RequestBuilder.LIZIZ = cJPayHSINetCallback;
            cJPayHSHttpService$RequestBuilder.LIZLLL = jSONObject;
            cJPayHSHttpService$RequestBuilder.LJ = map;
            cJPayHSHttpService$RequestBuilder.LIZ = str;
            cJPayHSHttpService$RequestBuilder.LIZ().LIZ(true);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ok.okh1", "pojokht", "org/json/JSONException", ProfileManager.VERSION);
            if (oKHttpCallBack != null) {
                oKHttpCallBack.onFailure();
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService
    public final ICJPayRequest postJsonOKHttp(String str, Map<String, String> map, String str2, final OKHttpCallBack oKHttpCallBack) {
        CJPayHSINetCallback cJPayHSINetCallback = new CJPayHSINetCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl$postJsonOKHttp$okHttpCallback$1
            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZ() {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    oKHttpCallBack2.onFailure();
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSINetCallback
            public final void LIZIZ(String str3, Response response) {
                OKHttpCallBack oKHttpCallBack2 = oKHttpCallBack;
                if (oKHttpCallBack2 != null) {
                    this.getClass();
                    oKHttpCallBack2.onResponse(str3, OKHttpServiceImpl.LIZ(response));
                }
            }
        };
        try {
            CJPayHSHttpService$RequestBuilder cJPayHSHttpService$RequestBuilder = new CJPayHSHttpService$RequestBuilder();
            cJPayHSHttpService$RequestBuilder.LIZIZ = cJPayHSINetCallback;
            cJPayHSHttpService$RequestBuilder.LIZLLL = new JSONObject(str2);
            cJPayHSHttpService$RequestBuilder.LJ = map;
            cJPayHSHttpService$RequestBuilder.LIZ = str;
            cJPayHSHttpService$RequestBuilder.LIZ().LIZ(true);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ok.okh1", "pojokht", "org/json/JSONException", ProfileManager.VERSION);
            if (oKHttpCallBack != null) {
                oKHttpCallBack.onFailure();
                return null;
            }
            return null;
        }
    }
}
