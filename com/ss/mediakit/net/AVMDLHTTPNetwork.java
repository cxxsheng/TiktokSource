package com.ss.mediakit.net;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.net.AVMDLNetClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    public static final MediaType JSON = MediaType.parse("application/json");
    public static OkHttpClient mClient;
    public Call mCall;

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void cancel() {
        Call call = this.mCall;
        if (call != null && !call.isCanceled()) {
            this.mCall.cancel();
        }
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builderNewBuilder.connectTimeout(10L, timeUnit);
                builderNewBuilder.writeTimeout(10L, timeUnit);
                builderNewBuilder.readTimeout(10L, timeUnit);
                mClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
            }
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                builder.header(str2, map.get(str2));
            }
        }
        Call callNewCall = mClient.newCall(builder.build());
        this.mCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                JSONObject jSONObject;
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        try {
                            jSONObject = new JSONObject(responseBodyBody.string());
                            e = null;
                            if (!response.isSuccessful()) {
                                e = new Exception("http fail");
                                response.code();
                            }
                        } catch (Throwable th) {
                            if (responseBodyBody != null) {
                                try {
                                    responseBodyBody.close();
                                    throw th;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        jSONObject = null;
                    }
                    if (responseBodyBody != null) {
                        try {
                            responseBodyBody.close();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.mediakit.ne.AVMDLHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (e == null) {
                        completionListener.onCompletion(jSONObject, null);
                    } else {
                        completionListener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        });
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builderNewBuilder.connectTimeout(10L, timeUnit);
                builderNewBuilder.writeTimeout(10L, timeUnit);
                builderNewBuilder.readTimeout(10L, timeUnit);
                mClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
            }
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                builder.addHeader(str2, map.get(str2));
            }
        }
        if (i == 1) {
            builder.post(RequestBody.create(JSON, String.valueOf(jSONObject)));
        }
        Call callNewCall = mClient.newCall(builder.build());
        this.mCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                String string;
                JSONObject jSONObject2;
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        try {
                            jSONObject2 = new JSONObject(responseBodyBody.string());
                            string = null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.AVMDLHTTPNetwork$2", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            string = e.toString();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            jSONObject2 = null;
                        }
                        if (!response.isSuccessful()) {
                            string = response.message();
                            response.code();
                        }
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.mediakit.ne.AVMDLHTTPNetwork$2", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (string == null) {
                            completionListener.onCompletion(jSONObject2, null);
                        } else {
                            completionListener.onCompletion(jSONObject2, new Error(0, null, null, string));
                        }
                    } catch (Throwable th) {
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                                throw th;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.mediakit.ne.AVMDLHTTPNetwork$2", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        });
    }
}
