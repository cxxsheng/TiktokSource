package com.tt.miniapp.debug.remote;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.network.ResourceTypeHelper;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class RemoteDebugNetwork {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Looper looper;
    public final Handler mHandler;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    private final long stethoNow() {
        return SystemClock.elapsedRealtime();
    }

    public final void cleanUp() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.cleanUp.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IOUtils.clearDir(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(RemoteDebugNetwork.this.getAppContext().getApplicationContext()), "bdp/remote/response"));
                BdpLogger.i("RemoteDebugNetwork", "Cleaned up temporary network files.");
            }
        });
    }

    public final File getResponseBodyDir() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.appContext.getApplicationContext()), "bdp/remote/response");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final void enable(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        final JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.enable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int iOptInt2;
                int iOptInt3;
                int iOptInt4;
                try {
                    JSONObject jSONObject = jSONObjectOptJSONObject;
                    if (jSONObject != null) {
                        iOptInt2 = jSONObject.optInt("maxTotalBufferSize");
                    } else {
                        iOptInt2 = 0;
                    }
                    JSONObject jSONObject2 = jSONObjectOptJSONObject;
                    if (jSONObject2 != null) {
                        iOptInt3 = jSONObject2.optInt("maxResourceBufferSize");
                    } else {
                        iOptInt3 = 0;
                    }
                    JSONObject jSONObject3 = jSONObjectOptJSONObject;
                    if (jSONObject3 != null) {
                        iOptInt4 = jSONObject3.optInt("maxPostDataSize");
                    } else {
                        iOptInt4 = 0;
                    }
                    BdpLogger.i("RemoteDebugNetwork", "enable", Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4));
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("id", iOptInt);
                    jSONObject4.put("result", new JSONObject());
                    ((RemoteDebugManager) this.getAppContext().getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugNetwork$enable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("RemoteDebugNetwork", e);
                }
            }
        });
    }

    public final boolean isBase64Encode(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (ResourceTypeHelper.determineResourceType(contentType) == ResourceTypeHelper.ResourceType.IMAGE) {
            return true;
        }
        return false;
    }

    public final String readAsString(BdpRequestBody bdpRequestBody) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) bdpRequestBody.length());
            bdpRequestBody.writeTo(byteArrayOutputStream);
            return byteArrayOutputStream.toString(Charsets.UTF_8.name());
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "reaasstr", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugNetwork", e);
            return null;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.deb.rem.rem4", "reaasstr", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugNetwork", e2);
            return null;
        }
    }

    public final void loadingFinished(String requestId) throws JSONException {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "Network.loadingFinished");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestId", requestId);
            jSONObject2.put("timestamp", stethoNow() / 1000.0d);
            jSONObject.put("params", jSONObject2);
            ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "loafin2", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugNetwork", e);
        }
    }

    public final Pair<Boolean, String> readResponseBody(String str) {
        File responseBodyDir = getResponseBodyDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".base64");
        File file = new File(responseBodyDir, StringBuilderCache.release(sb));
        if (file.exists()) {
            return new Pair<>(Boolean.TRUE, IOUtils.readString(file.getAbsolutePath(), "utf-8"));
        }
        File responseBodyDir2 = getResponseBodyDir();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(".txt");
        File file2 = new File(responseBodyDir2, StringBuilderCache.release(sb2));
        if (file2.exists()) {
            return new Pair<>(Boolean.FALSE, IOUtils.readString(file2.getAbsolutePath(), "utf-8"));
        }
        return null;
    }

    public final void getResponseBody(final int i, final JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final int iOptInt = data.optInt("id");
        final JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.getResponseBody.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                try {
                    JSONObject jSONObject = jSONObjectOptJSONObject;
                    if (jSONObject == null || (strOptString = jSONObject.optString("requestId")) == null) {
                        strOptString = "";
                    }
                    Pair<Boolean, String> responseBody = this.readResponseBody(strOptString);
                    if (responseBody != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", iOptInt);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("body", responseBody.getSecond());
                        jSONObject3.put("base64Encoded", responseBody.getFirst().booleanValue());
                        jSONObject2.put("result", jSONObject3);
                        ((RemoteDebugManager) this.getAppContext().getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject2);
                        return;
                    }
                    ((RemoteDebugManager) this.getAppContext().getService(RemoteDebugManager.class)).sendToRenderView(i, data);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugNetwork$getResponseBody$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("RemoteDebugNetwork", e);
                }
            }
        });
    }

    public RemoteDebugNetwork(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RemoteDebugNetwork_<init>_mHandler");
        this.mHandler = transmitHandler;
        cleanUp();
    }

    public final boolean isReuseConnection(BdpNetHeaders bdpNetHeaders, BdpNetHeaders bdpNetHeaders2) {
        String string = StringsKt__StringsKt.trim((CharSequence) bdpNetHeaders.getHeaderString("Connection")).toString();
        String string2 = StringsKt__StringsKt.trim((CharSequence) bdpNetHeaders2.getHeaderString("Connection")).toString();
        if (!Intrinsics.areEqual("close", string) && !Intrinsics.areEqual("close", string2)) {
            return true;
        }
        return false;
    }

    public final void loadingFailed(String requestId, String errorText) throws JSONException {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "Network.loadingFailed");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestId", requestId);
            jSONObject2.put("timestamp", stethoNow() / 1000.0d);
            jSONObject2.put("errorText", errorText);
            jSONObject2.put("type", "Other");
            jSONObject.put("params", jSONObject2);
            ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "loafai", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugNetwork", e);
        }
    }

    public final long writeResponseBody(String str, BdpResponseBody bdpResponseBody) {
        if (bdpResponseBody != null && bdpResponseBody.contentLength() <= 2097152) {
            try {
                if (isBase64Encode(bdpResponseBody.contentType())) {
                    File responseBodyDir = getResponseBodyDir();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".base64");
                    IOUtils.writeBytesToFile(new File(responseBodyDir, StringBuilderCache.release(sb)).getAbsolutePath(), Base64.encode(bdpResponseBody.bytes(), 2));
                } else {
                    File responseBodyDir2 = getResponseBodyDir();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(".txt");
                    IOUtils.writeStringToFile(new File(responseBodyDir2, StringBuilderCache.release(sb2)).getAbsolutePath(), bdpResponseBody.stringBody(), "utf-8");
                }
                return bdpResponseBody.readLength();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "wrres1bo", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugNetwork", "writeResponseBody", e);
            }
        }
        return 0L;
    }

    public final void startMonitorRequest(final String requestId, final BdpDownloadRequest request, final String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.startMonitorRequest.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork remoteDebugNetwork = RemoteDebugNetwork.this;
                String str2 = requestId;
                String url = request.getUrl();
                String asString = null;
                JSONObject json = request.getHeaders().toJson(false);
                BdpRequestBody body = request.getBody();
                if (body != null) {
                    asString = RemoteDebugNetwork.this.readAsString(body);
                }
                remoteDebugNetwork.requestWillBeSent(str2, url, FetchV3Method.METHOD_GET, json, asString, str, "downloadFile");
            }
        });
    }

    public final void startMonitorRequest(final String requestId, final BdpUploadRequest request, final String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.startMonitorRequest.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork.requestWillBeSent$default(RemoteDebugNetwork.this, requestId, request.getUrl(), request.getMethod(), request.getHeaders().toJson(false), null, str, null, 64, null);
            }
        });
    }

    public final void dataReceived(String str, long j, long j2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "Network.dataReceived");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestId", str);
            jSONObject2.put("timestamp", stethoNow() / 1000.0d);
            jSONObject2.put("dataLength", j);
            jSONObject2.put("encodedDataLength", j2);
            jSONObject.put("params", jSONObject2);
            ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "drec3", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugNetwork", e);
        }
    }

    public final void startMonitorRequest(final String requestId, final BdpNetRequest request, final String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.startMonitorRequest.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork remoteDebugNetwork = RemoteDebugNetwork.this;
                String str2 = requestId;
                String url = request.getUrl();
                String method = request.getMethod();
                String asString = null;
                JSONObject json = request.getHeaders().toJson(false);
                BdpRequestBody requestBody = request.getRequestBody();
                if (requestBody != null) {
                    asString = RemoteDebugNetwork.this.readAsString(requestBody);
                }
                remoteDebugNetwork.requestWillBeSent(str2, url, method, json, asString, str, "request");
            }
        });
    }

    public final long writeResponseBody(String str, String str2, File file) {
        if (file != null && file.length() <= 2097152) {
            try {
                if (isBase64Encode(str2)) {
                    File responseBodyDir = getResponseBodyDir();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".base64");
                    IOUtils.writeBytesToFile(new File(responseBodyDir, StringBuilderCache.release(sb)).getAbsolutePath(), Base64.encode(IOUtils.readBytes(file.getAbsolutePath()), 2));
                } else {
                    File responseBodyDir2 = getResponseBodyDir();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(".txt");
                    IOUtils.writeStringToFile(new File(responseBodyDir2, StringBuilderCache.release(sb2)).getAbsolutePath(), IOUtils.readString(file.getAbsolutePath(), "utf-8"), "utf-8");
                }
                return file.length();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "wrres1bo", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugNetwork", "writeResponseBody", e);
            }
        }
        return 0L;
    }

    public final void endMonitorRequest(final String requestId, final BdpUploadRequest request, final BdpNetResponse response, final Long l, final String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.endMonitorRequest.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork.responseHeadersReceived$default(RemoteDebugNetwork.this, requestId, request.getUrl(), response.getCode(), response.getMessage(), response.getHeaders().toJson(false), RemoteDebugNetwork.this.isReuseConnection(request.getHeaders(), response.getHeaders()), response.contentType(), l, str, null, 512, null);
                if (response.getThrowable() != null) {
                    RemoteDebugNetwork.this.loadingFailed(requestId, "request failed");
                    return;
                }
                RemoteDebugNetwork.this.dataReceived(requestId, response.contentLength(), RemoteDebugNetwork.this.writeResponseBody(requestId, response.getBody()));
                RemoteDebugNetwork.this.loadingFinished(requestId);
            }
        });
    }

    public final void endMonitorRequest(final String requestId, final BdpDownloadRequest request, final BdpDownloadResponse response, final File file, final Long l, final String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.endMonitorRequest.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork.this.responseHeadersReceived(requestId, request.getUrl(), response.getCode(), response.getMessage(), response.getHeaders().toJson(false), RemoteDebugNetwork.this.isReuseConnection(request.getHeaders(), response.getHeaders()), response.getContentType(), l, str, "downloadFile");
                if (response.getThrowable() != null) {
                    RemoteDebugNetwork.this.loadingFailed(requestId, "request failed");
                    return;
                }
                RemoteDebugNetwork.this.dataReceived(requestId, response.getContentLength(), RemoteDebugNetwork.this.writeResponseBody(requestId, response.getContentType(), file));
                RemoteDebugNetwork.this.loadingFinished(requestId);
            }
        });
    }

    public final void endMonitorRequest(final String requestId, final BdpNetRequest request, final BdpNetResponse response, final Long l, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteDebugNetwork.endMonitorRequest.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RemoteDebugNetwork.this.responseHeadersReceived(requestId, request.getUrl(), response.getCode(), response.getMessage(), response.getHeaders().toJson(false), RemoteDebugNetwork.this.isReuseConnection(request.getHeaders(), response.getHeaders()), response.contentType(), l, str, str2);
                if (response.getThrowable() != null) {
                    RemoteDebugNetwork.this.loadingFailed(requestId, "request failed");
                    return;
                }
                RemoteDebugNetwork.this.dataReceived(requestId, response.contentLength(), RemoteDebugNetwork.this.writeResponseBody(requestId, response.getBody()));
                RemoteDebugNetwork.this.loadingFinished(requestId);
            }
        });
    }

    public final void requestWillBeSent(String requestId, String url, String method, JSONObject headers, String str, String str2, String str3) throws JSONException {
        int length;
        JSONException e;
        String str4 = str;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (str4 == null) {
            length = 0;
        } else {
            try {
                length = str4.length();
            } catch (JSONException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "rewilbesen6", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugNetwork", e);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", "Network.requestWillBeSent");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("requestId", requestId);
        if (str3 != null) {
            jSONObject2.put("request_type", str3);
        }
        jSONObject2.put("route_id", str2);
        jSONObject2.put("frameId", ProfileManager.VERSION);
        jSONObject2.put("loaderId", ProfileManager.VERSION);
        jSONObject2.put("documentURL", url);
        try {
            jSONObject2.put("timestamp", stethoNow() / 1000.0d);
            jSONObject2.put("unix_time", System.currentTimeMillis());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("url", url);
            jSONObject3.put("method", method);
            jSONObject3.put("headers", headers);
            if (length >= 2097152) {
                str4 = "";
            }
            jSONObject3.put("postData", str4);
            jSONObject2.put("request", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", "script");
            jSONObject2.put("initiator", jSONObject4);
            jSONObject2.put("type", "DOCUMENT");
            jSONObject2.put("redirectResponse", (Object) null);
            jSONObject.put("params", jSONObject2);
            try {
                ((RemoteDebugManager) this.appContext.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
            } catch (JSONException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem4", "rewilbesen6", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("RemoteDebugNetwork", e);
            }
        } catch (JSONException e4) {
            e = e4;
        }
    }

    public static /* synthetic */ void requestWillBeSent$default(RemoteDebugNetwork remoteDebugNetwork, String str, String str2, String str3, JSONObject jSONObject, String str4, String str5, String str6, int i, Object obj) throws JSONException {
        String str7 = str5;
        if (obj == null) {
            String str8 = null;
            if ((i & 32) != 0) {
                str7 = null;
            }
            if ((i & 64) == 0) {
                str8 = str6;
            }
            remoteDebugNetwork.requestWillBeSent(str, str2, str3, jSONObject, str4, str7, str8);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestWillBeSent");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void responseHeadersReceived(java.lang.String r16, java.lang.String r17, int r18, java.lang.String r19, org.json.JSONObject r20, boolean r21, java.lang.String r22, java.lang.Long r23, java.lang.String r24, java.lang.String r25) throws org.json.JSONException {
        /*
            r15 = this;
            java.lang.String r2 = "requestId"
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.String r0 = "requestUrl"
            r14 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "responseMessage"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "responseHeaders"
            r11 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r10 = 1
            java.lang.String r9 = "1"
            r8 = 0
            if (r22 == 0) goto L2d
            int r0 = r22.length()     // Catch: org.json.JSONException -> Ld1
            if (r0 == 0) goto L2d
            java.lang.String r7 = com.tt.miniapp.debug.network.ResourceTypeHelper.stripContentExtras(r22)     // Catch: org.json.JSONException -> Ld1
            goto L2f
        L2d:
            java.lang.String r7 = "application/octet-stream"
        L2f:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld1
            r6.<init>()     // Catch: org.json.JSONException -> Ld1
            java.lang.String r1 = "method"
            java.lang.String r0 = "Network.responseReceived"
            r6.put(r1, r0)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r5 = "params"
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld1
            r4.<init>()     // Catch: org.json.JSONException -> Ld1
            r4.put(r2, r3)     // Catch: org.json.JSONException -> Ld1
            r1 = r25
            if (r1 == 0) goto L4e
            java.lang.String r0 = "request_type"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> Ld1
        L4e:
            java.lang.String r0 = "route_id"
            r1 = r24
            r4.put(r0, r1)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "frameId"
            r4.put(r0, r9)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "loaderId"
            r4.put(r0, r9)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r13 = "timestamp"
            long r2 = r15.stethoNow()     // Catch: org.json.JSONException -> Ld1
            double r0 = (double) r2     // Catch: org.json.JSONException -> Ld1
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 / r2
            r4.put(r13, r0)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r2 = "unix_time"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> Ld1
            r4.put(r2, r0)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r2 = "response"
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld1
            r1.<init>()     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "url"
            r1.put(r0, r14)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "status"
            r3 = r18
            r1.put(r0, r3)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "statusText"
            r1.put(r0, r12)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "headers"
            r1.put(r0, r11)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "mimeType"
            r1.put(r0, r7)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "connectionReused"
            r3 = r21
            r1.put(r0, r3)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "connectionId"
            r1.put(r0, r8)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "fromDiskCache"
            r1.put(r0, r8)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r0 = "duration"
            r3 = r23
            r1.put(r0, r3)     // Catch: org.json.JSONException -> Ld1
            r4.put(r2, r1)     // Catch: org.json.JSONException -> Ld1
            java.lang.String r1 = "type"
            com.tt.miniapp.debug.network.ResourceTypeHelper$ResourceType r0 = com.tt.miniapp.debug.network.ResourceTypeHelper.determineResourceType(r22)     // Catch: org.json.JSONException -> Ld1
            r4.put(r1, r0)     // Catch: org.json.JSONException -> Ld1
            r6.put(r5, r4)     // Catch: org.json.JSONException -> Ld1
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r15.appContext     // Catch: org.json.JSONException -> Lcf
            java.lang.Class<com.tt.miniapp.debug.remote.RemoteDebugManager> r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)     // Catch: org.json.JSONException -> Lcf
            com.tt.miniapp.debug.remote.RemoteDebugManager r0 = (com.tt.miniapp.debug.remote.RemoteDebugManager) r0     // Catch: org.json.JSONException -> Lcf
            r0.sendToWebViewDevTool(r6)     // Catch: org.json.JSONException -> Lcf
            return
        Lcf:
            r3 = move-exception
            goto Ld2
        Ld1:
            r3 = move-exception
        Ld2:
            java.lang.String r2 = "res1hea4rec3"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "c.tt.m.deb.rem.rem4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r9)
            java.lang.Object[] r1 = new java.lang.Object[r10]
            r1[r8] = r3
            java.lang.String r0 = "RemoteDebugNetwork"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.remote.RemoteDebugNetwork.responseHeadersReceived(java.lang.String, java.lang.String, int, java.lang.String, org.json.JSONObject, boolean, java.lang.String, java.lang.Long, java.lang.String, java.lang.String):void");
    }

    public static /* synthetic */ void responseHeadersReceived$default(RemoteDebugNetwork remoteDebugNetwork, String str, String str2, int i, String str3, JSONObject jSONObject, boolean z, String str4, Long l, String str5, String str6, int i2, Object obj) throws JSONException {
        String str7 = str5;
        Long l2 = l;
        if (obj == null) {
            String str8 = null;
            if ((i2 & 128) != 0) {
                l2 = null;
            }
            if ((i2 & 256) != 0) {
                str7 = null;
            }
            if ((i2 & 512) == 0) {
                str8 = str6;
            }
            remoteDebugNetwork.responseHeadersReceived(str, str2, i, str3, jSONObject, z, str4, l2, str7, str8);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: responseHeadersReceived");
    }
}
