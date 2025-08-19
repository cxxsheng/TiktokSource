package com.bytedance.bdp.appbase.network;

import X.C1C44;
import X.C1C46;
import X.C1C4D;
import X.C2228511C3y;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadModule;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.network.mime.FormUrlEncodedRequestBody;
import com.bytedance.bdp.appbase.network.mime.JsonRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.network.request.BdpRequestModule;
import com.bytedance.bdp.appbase.network.upload.BdpUploadCallback;
import com.bytedance.bdp.appbase.network.upload.BdpUploadModule;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.appbase.network.wrapper.BdpHostCallWrapper;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpNetworkManager {
    public static final Companion Companion = new Companion();
    public static volatile BdpNetworkManager INSTANCE;
    public static Double deviceScore;
    public static Function0<Double> lazyDeviceScore;
    public final Context baseContext;

    @JvmStatic
    public static final Double getDeviceScore() {
        return Companion.getDeviceScore();
    }

    public static final Function0<Double> getLazyDeviceScore() {
        return Companion.getLazyDeviceScore();
    }

    @JvmStatic
    public static final void setDeviceScore(JSONObject jSONObject) {
        Companion.setDeviceScore(jSONObject);
    }

    public static final void setLazyDeviceScore(Function0<Double> function0) {
        Companion.setLazyDeviceScore(function0);
    }

    @JvmStatic
    public static final BdpNetworkManager with(Context context) {
        return Companion.with(context);
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getDeviceScore$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getLazyDeviceScore$annotations() {
        }

        public final Function0<Double> getLazyDeviceScore() {
            return BdpNetworkManager.lazyDeviceScore;
        }

        @JvmStatic
        public final Double getDeviceScore() {
            Double d = BdpNetworkManager.deviceScore;
            if (d != null) {
                return Double.valueOf(d.doubleValue());
            }
            Function0<Double> lazyDeviceScore = getLazyDeviceScore();
            if (lazyDeviceScore != null) {
                BdpNetworkManager.deviceScore = lazyDeviceScore.invoke();
                BdpNetworkManager.Companion.setLazyDeviceScore(null);
            }
            return BdpNetworkManager.deviceScore;
        }

        public final void setLazyDeviceScore(Function0<Double> function0) {
            BdpNetworkManager.lazyDeviceScore = function0;
        }

        @JvmStatic
        public final void setDeviceScore(JSONObject jSONObject) {
            Double dValueOf;
            if (jSONObject != null) {
                dValueOf = Double.valueOf(jSONObject.optDouble("overall"));
            } else {
                dValueOf = null;
            }
            BdpNetworkManager.deviceScore = dValueOf;
        }

        @JvmStatic
        public final BdpNetworkManager with(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            BdpNetworkManager bdpNetworkManager = BdpNetworkManager.INSTANCE;
            if (bdpNetworkManager == null) {
                synchronized (this) {
                    bdpNetworkManager = BdpNetworkManager.INSTANCE;
                    if (bdpNetworkManager == null) {
                        bdpNetworkManager = new BdpNetworkManager(context);
                        BdpNetworkManager.INSTANCE = bdpNetworkManager;
                    }
                }
            }
            return bdpNetworkManager;
        }
    }

    public final void config(JSONObject jSONObject) {
        BdpOkClient.config(jSONObject);
    }

    public BdpNetworkManager(Context context) {
        this.baseContext = context.getApplicationContext();
    }

    public final void clean(String cacheId) {
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        BdpRequestModule.LIZ(baseContext, cacheId);
    }

    public final IBdpNetCall newCall(BdpNetRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        if (request.getRequestLibType() == BdpRequestType.OK) {
            return new C1C4D(baseContext, request);
        }
        return new BdpHostCallWrapper(baseContext, request);
    }

    public final void cancelDownload(int i) {
        IBdpNetCall iBdpNetCall;
        C1C46 c1c46 = BdpDownloadModule.LIZ.get(Integer.valueOf(i));
        if (c1c46 != null) {
            BdpLogger.i("BdpDownloadTask", "cancel");
            if ((c1c46.LJ.compareAndSet(1, 4) || c1c46.LJ.compareAndSet(2, 4)) && (iBdpNetCall = c1c46.LJFF) != null) {
                iBdpNetCall.cancel();
            }
        }
    }

    public final void cancelRequest(int i) {
        IBdpNetCall iBdpNetCall;
        C1C44 c1c44 = BdpRequestModule.LIZ.get(Integer.valueOf(i));
        if (c1c44 != null) {
            BdpLogger.i("BdpRequestTask", "cancel");
            if ((c1c44.LJ.compareAndSet(1, 4) || c1c44.LJ.compareAndSet(2, 4)) && (iBdpNetCall = c1c44.LJFF) != null) {
                iBdpNetCall.cancel();
            }
        }
    }

    public final void cancelUpload(int i) {
        IBdpNetCall iBdpNetCall;
        C2228511C3y c2228511C3y = BdpUploadModule.LIZ.get(Integer.valueOf(i));
        if (c2228511C3y != null) {
            if ((c2228511C3y.LJFF.compareAndSet(1, 4) || c2228511C3y.LJFF.compareAndSet(2, 4)) && (iBdpNetCall = c2228511C3y.LJI) != null) {
                iBdpNetCall.cancel();
            }
        }
    }

    public final BdpNetResponse executeUpload(BdpUploadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        int iGenerateRequestId = BdpRequestHelper.INSTANCE.generateRequestId();
        C2228511C3y c2228511C3y = new C2228511C3y(iGenerateRequestId, baseContext, request, null);
        Integer numValueOf = Integer.valueOf(iGenerateRequestId);
        ConcurrentHashMap<Integer, C2228511C3y> concurrentHashMap = BdpUploadModule.LIZ;
        concurrentHashMap.put(numValueOf, c2228511C3y);
        try {
            BdpNetResponse bdpNetResponseLIZ = c2228511C3y.LIZ();
            concurrentHashMap.remove(Integer.valueOf(iGenerateRequestId));
            return bdpNetResponseLIZ;
        } catch (Throwable th) {
            BdpUploadModule.LIZ.remove(Integer.valueOf(iGenerateRequestId));
            throw th;
        }
    }

    public final int queueDownload(BdpDownloadRequest request, BdpDownloadCallback bdpDownloadCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        return BdpDownloadModule.LIZ(baseContext, request, bdpDownloadCallback);
    }

    public final int queueUpload(BdpUploadRequest request, BdpUploadCallback bdpUploadCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        return BdpUploadModule.LIZ(baseContext, request, bdpUploadCallback);
    }

    public final BdpDownloadResponse executeDownload(BdpDownloadRequest request, BdpDownloadCallback bdpDownloadCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        int iGenerateRequestId = BdpRequestHelper.INSTANCE.generateRequestId();
        C1C46 c1c46 = new C1C46(iGenerateRequestId, baseContext, request, bdpDownloadCallback);
        Integer numValueOf = Integer.valueOf(iGenerateRequestId);
        ConcurrentHashMap<Integer, C1C46> concurrentHashMap = BdpDownloadModule.LIZ;
        concurrentHashMap.put(numValueOf, c1c46);
        try {
            BdpDownloadResponse bdpDownloadResponseLIZIZ = c1c46.LIZIZ();
            concurrentHashMap.remove(Integer.valueOf(iGenerateRequestId));
            return bdpDownloadResponseLIZIZ;
        } catch (Throwable th) {
            BdpDownloadModule.LIZ.remove(Integer.valueOf(iGenerateRequestId));
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0wdf] */
    public final int queueRequest(BdpNetRequest request, BdpRequestCallback bdpRequestCallback) {
        BdpRequestCallback bdpRequestCallback2;
        Intrinsics.checkNotNullParameter(request, "request");
        Context baseContext = this.baseContext;
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        final int iGenerateRequestId = BdpRequestHelper.INSTANCE.generateRequestId();
        final C1C44 c1c44 = new C1C44(iGenerateRequestId, baseContext, request, bdpRequestCallback);
        BdpRequestModule.LIZ.put(Integer.valueOf(iGenerateRequestId), c1c44);
        final ?? r2 = new Runnable() { // from class: X.0wdf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpRequestModule.LIZ.remove(Integer.valueOf(iGenerateRequestId));
            }
        };
        BdpRequestCallback bdpRequestCallback3 = c1c44.LIZLLL;
        if (bdpRequestCallback3 != null) {
            bdpRequestCallback3.onStart(c1c44.LIZ);
        }
        if (!c1c44.LJ.compareAndSet(1, 2)) {
            BdpLogger.i("BdpRequestTask", "failed", -201, "task is finished", c1c44.LJ);
            if (c1c44.LJ.compareAndSet(2, 3)) {
                BdpNetResponse bdpNetResponse = new BdpNetResponse(-201, "task is finished", c1c44.LIZJ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, new Exception("task is finished"), c1c44.LIZJ.getRequestLibType(), new BdpNetworkMetric(), MapsKt__MapsKt.emptyMap());
                BdpRequestCallback bdpRequestCallback4 = c1c44.LIZLLL;
                if (bdpRequestCallback4 != null) {
                    bdpRequestCallback4.onFinish(c1c44.LIZ, c1c44.LIZJ, bdpNetResponse);
                }
            } else if (c1c44.LJ.get() == 4 && (bdpRequestCallback2 = c1c44.LIZLLL) != null) {
                bdpRequestCallback2.onCancel(c1c44.LIZ, c1c44.LIZJ);
            }
            r2.run();
            return iGenerateRequestId;
        }
        IBdpNetCall iBdpNetCallNewCall = Companion.with(c1c44.LIZIZ).newCall(c1c44.LIZJ);
        c1c44.LJFF = iBdpNetCallNewCall;
        iBdpNetCallNewCall.enqueue(new BdpNetCallback() { // from class: X.1C43
            @Override // com.bytedance.bdp.appbase.network.BdpNetCallback
            public final void onResponse(BdpNetResponse bdpNetResponse2) {
                BdpRequestCallback bdpRequestCallback5;
                Intrinsics.checkNotNullParameter(bdpNetResponse2, "bdpNetResponse");
                C1C44 c1c442 = c1c44;
                c1c442.getClass();
                BdpLogger.i("BdpRequestTask", "success", bdpNetResponse2, c1c442.LJ);
                if (c1c442.LJ.compareAndSet(2, 3)) {
                    BdpRequestCallback bdpRequestCallback6 = c1c442.LIZLLL;
                    if (bdpRequestCallback6 != null) {
                        bdpRequestCallback6.onFinish(c1c442.LIZ, c1c442.LIZJ, bdpNetResponse2);
                    }
                } else if (c1c442.LJ.get() == 4 && (bdpRequestCallback5 = c1c442.LIZLLL) != null) {
                    bdpRequestCallback5.onCancel(c1c442.LIZ, c1c442.LIZJ);
                }
                r2.run();
            }
        });
        return iGenerateRequestId;
    }

    public final BdpNetResponse get(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.get();
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(jsonRequestBody);
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse get(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.setHeaders(headers);
        builder.get();
        return newCall(builder.build()).execute();
    }

    public final int get(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, BdpRequestCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.get();
        return queueRequest(builder.build(), callback);
    }

    public final BdpNetResponse get(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> headers, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.connectTimeOut(j);
        builder.readTimeOut(j);
        builder.writeTimeOut(j);
        builder.setHeaders(headers);
        builder.get();
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse head(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> map, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.head();
        if (map != null) {
            builder.setHeaders(map);
        }
        builder.connectTimeOut(j);
        builder.readTimeOut(j);
        builder.writeTimeOut(j);
        return newCall(builder.build()).execute();
    }

    public final int postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data, BdpRequestCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(jsonRequestBody);
        return queueRequest(builder.build(), callback);
    }

    public final int get(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> headers, BdpRequestCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.setHeaders(headers);
        builder.get();
        return queueRequest(builder.build(), callback);
    }

    public final BdpNetResponse postUrlEncode(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> headers, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        FormUrlEncodedRequestBody formUrlEncodedRequestBody = new FormUrlEncodedRequestBody();
        if (map != null) {
            formUrlEncodedRequestBody.LIZ(map);
        }
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(formUrlEncodedRequestBody);
        builder.setHeaders(headers);
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(jsonRequestBody);
        builder.withRequestEncrypt(z);
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(headers, "headers");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(jsonRequestBody);
        builder.setHeaders(headers);
        return newCall(builder.build()).execute();
    }

    public final int postUrlEncode(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, Map<String, String> headers, Map<String, String> map, BdpRequestCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FormUrlEncodedRequestBody formUrlEncodedRequestBody = new FormUrlEncodedRequestBody();
        if (map != null) {
            formUrlEncodedRequestBody.LIZ(map);
        }
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(formUrlEncodedRequestBody);
        builder.setHeaders(headers);
        return queueRequest(builder.build(), callback);
    }

    public final BdpNetResponse getWithCache(BdpAppContext bdpAppContext, BdpRequestType requestLibType, String url, Map<String, String> map, BdpFromSource fromSource, boolean z) {
        IAppInfo appInfo;
        String appId;
        Intrinsics.checkNotNullParameter(requestLibType, "requestLibType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.get();
        builder.requestLibType(requestLibType);
        builder.LJJ = Boolean.valueOf(z);
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
            builder.cacheControl(appId);
        }
        if (map != null) {
            builder.setHeaders(map);
        }
        return newCall(builder.build()).execute();
    }

    public final BdpNetResponse postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data, Map<String, String> headers, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(headers, "headers");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.connectTimeOut(j);
        builder.readTimeOut(j);
        builder.writeTimeOut(j);
        builder.post(jsonRequestBody);
        builder.setHeaders(headers);
        return newCall(builder.build()).execute();
    }

    public final int postJson(BdpAppContext bdpAppContext, String url, BdpFromSource fromSource, JSONObject data, Map<String, String> headers, BdpRequestCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonRequestBody jsonRequestBody = new JsonRequestBody(data);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, url, fromSource);
        builder.post(jsonRequestBody);
        builder.setHeaders(headers);
        return queueRequest(builder.build(), callback);
    }
}
