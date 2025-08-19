package com.minigame.merge.miniapp.debugv2.remote;

import X.ActivityC489520J1n;
import X.C0JGS;
import X.C473820IbJ;
import X.C474030Ibe;
import X.C474080Ibj;
import X.C496360JRv;
import X.InterfaceC473960IbX;
import X.InterfaceC474070Ibi;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.storage.transfer.MiniGameStorageTransferManager;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugAppData;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugNetwork;
import com.tt.miniapp.debug.remote.RemoteDebugStorage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS43S0300100_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameRemoteDebugManager extends RemoteDebugManager {
    public static final C474080Ibj Companion = new Object() { // from class: X.0Ibj
    };
    public final Lazy a;

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void connectToRenderView() {
        onRenderInspectReady(-1);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public RemoteDebugAppData getRemoteDebugAppData() {
        if (((Boolean) this.a.getValue()).booleanValue()) {
            return super.getRemoteDebugAppData();
        }
        BdpAppContext appContext = getAppContext();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new MiniGameRemoteDebugAppData(appContext, looper);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public RemoteDebugNetwork getRemoteDebugNetwork() {
        if (((Boolean) this.a.getValue()).booleanValue()) {
            return super.getRemoteDebugNetwork();
        }
        BdpAppContext appContext = getAppContext();
        Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new C474030Ibe(appContext, looper);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public RemoteDebugStorage getRemoteDebugStorage() {
        if (((Boolean) this.a.getValue()).booleanValue()) {
            return super.getRemoteDebugStorage();
        }
        final BdpAppContext appContext = getAppContext();
        final Looper looper = getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new RemoteDebugStorage(appContext, looper) { // from class: X.0Iqs
            @Override // com.tt.miniapp.debug.remote.RemoteDebugStorage
            public final JSONArray getStorageKeys() {
                return C1802650wtw.LIZ(getAppId());
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugStorage
            public final void clearStorage() {
                String appId = getAppId();
                MiniGameStorageTransferManager.LIZ(appId).clear();
                C1802650wtw.LIZIZ(appId).LIZ(appId);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugStorage
            public final String getStorageValue(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return C1802650wtw.LIZIZ(getAppId()).LJ(key);
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugStorage
            public final void removeStorageItem(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                C1802650wtw.LIZIZ(getAppId()).LJFF(key);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext, looper);
                Intrinsics.checkNotNullParameter(appContext, "context");
                Intrinsics.checkNotNullParameter(looper, "looper");
            }

            @Override // com.tt.miniapp.debug.remote.RemoteDebugStorage
            public final void setStorageItem(String key, String value, String dataType) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(dataType, "dataType");
                C1802650wtw.LIZIZ(getAppId()).LJI(key, value, dataType);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Ibh, X.0JGS] */
    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void notifyPerformanceEndTest() {
        if (!getMIsRemoteDebug() || !getMIsPerformanceTest()) {
            return;
        }
        final ?? r4 = new C0JGS() { // from class: X.0Ibh
            @Override // X.C0JGS
            public final void LIZ() {
                this.LIZ.sendEndTestToIde();
            }
        };
        if (!BlankScreenUtil.LIZLLL()) {
            BdpLogger.i("MicroGameRemoteDebugManager", "Not Enable Detect");
            flushPerformanceTestData(r4);
        } else {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager$detectBlankAndSendPerformance$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    ActivityC489520J1n activityC489520J1n;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Activity currentActivity = this.a.getAppContext().getCurrentActivity();
                    InterfaceC473960IbX interfaceC473960IbX = null;
                    if ((currentActivity instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) currentActivity) != null) {
                        obj = activityC489520J1n.c;
                    } else {
                        obj = null;
                    }
                    if (obj instanceof InterfaceC473960IbX) {
                        interfaceC473960IbX = (InterfaceC473960IbX) obj;
                    }
                    if (interfaceC473960IbX == null) {
                        BdpLogger.i("MicroGameRemoteDebugManager", "activityProxy is null");
                        this.a.flushPerformanceTestData(r4);
                        return;
                    }
                    Bitmap snapshot = interfaceC473960IbX.getSnapshot(true);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (snapshot == null) {
                        BdpLogger.i("MicroGameRemoteDebugManager", "snapshot is null");
                        this.a.flushPerformanceTestData(r4);
                    } else {
                        C473820IbJ c473820IbJ = new C473820IbJ(0);
                        c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
                        BlankScreenUtil.LIZIZ(this.a.getAppContext(), snapshot, jElapsedRealtime, c473820IbJ).certain(new ALambdaS43S0300100_11(c473820IbJ, this.a, jElapsedRealtime, r4, 1)).start();
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void sendEndTestToIde() {
        if (!getMIsRemoteDebug()) {
            return;
        }
        BdpLogger.i("MicroGameRemoteDebugManager", "sendEndTestToIde");
        getMHandler().post(new Runnable() { // from class: X.0Ib8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                MiniGameRemoteDebugManager miniGameRemoteDebugManager = this.a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("method", "end_test");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.rem.MiniGameRemoteDebugManager$sendEndTestToIde$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
                miniGameRemoteDebugManager.sendToIde(jSONObject);
            }
        });
        getMHandler().postDelayed(new Runnable() { // from class: X.0Ibg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.closeSocket();
            }
        }, 1000L);
    }

    public final void flushPerformanceTestData(C0JGS c0jgs) {
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).flushPerformanceTestData(c0jgs);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void openIfNeed(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.openIfNeed(callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameRemoteDebugManager(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 377));
    }

    public final void openIfNeed(InterfaceC474070Ibi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        openIfNeed(new ALambdaS536S0200000_11(this, callback, 77));
    }

    public final void reportMonitorRequestFail(String requestId, String errorText) throws JSONException {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        if (!getMIsRemoteDebug()) {
            return;
        }
        getMNetwork().loadingFailed(requestId, errorText);
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void sendToRenderView(int i, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!getMIsRemoteDebug()) {
            return;
        }
        BdpLogger.i("MicroGameRemoteDebugManager", "sendToRenderView", Integer.valueOf(i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data));
    }

    public final void startMonitorRequest(final String requestId, final Request request) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!getMIsRemoteDebug()) {
            return;
        }
        RemoteDebugNetwork mNetwork = getMNetwork();
        if (mNetwork instanceof C474030Ibe) {
            final C474030Ibe c474030Ibe = (C474030Ibe) mNetwork;
            c474030Ibe.getClass();
            c474030Ibe.LIZ.post(new Runnable() { // from class: X.1C4C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String utf8;
                    C474030Ibe c474030Ibe2 = c474030Ibe;
                    String str = requestId;
                    String string = request.url().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "request.url().toString()");
                    String strMethod = request.method();
                    Intrinsics.checkNotNullExpressionValue(strMethod, "request.method()");
                    C474030Ibe c474030Ibe3 = c474030Ibe;
                    Headers headers = request.headers();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers()");
                    c474030Ibe3.getClass();
                    JSONObject jSONObject = new JSONObject();
                    int size = headers.size();
                    for (int i = 0; i < size; i++) {
                        jSONObject.put(headers.name(i), headers.value(i));
                    }
                    RequestBody requestBodyBody = request.body();
                    if (requestBodyBody != null) {
                        c474030Ibe.getClass();
                        try {
                            Buffer buffer = new Buffer();
                            requestBodyBody.writeTo(buffer);
                            utf8 = buffer.readUtf8();
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.rem.min48", "reaasstr", "java/io/IOException", ProfileManager.VERSION);
                            BdpLogger.e("RemoteDebugNetwork", e);
                        } catch (OutOfMemoryError e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb2.rem.min48", "reaasstr", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                            BdpLogger.e("RemoteDebugNetwork", e2);
                        }
                    } else {
                        utf8 = null;
                    }
                    RemoteDebugNetwork.requestWillBeSent$default(c474030Ibe2, str, string, strMethod, jSONObject, utf8, ((GameTimeline) c474030Ibe.getAppContext().getService(GameTimeline.class)).getCurRouteId(), null, 64, null);
                }
            });
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void handleLocalFastDebugConnectFail(ErrorCode errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).startUpError(new ErrorCodeEvent(errorCode, errMsg, null, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a26));
        sb.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a77));
        ToastManager.Companion.getGlobalInstance().showToast(getAppContext().getApplicationContext(), StringBuilderCache.release(sb));
    }

    public final void endMonitorRequest(final String requestId, final Request request, final Response response, final long j) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!getMIsRemoteDebug()) {
            return;
        }
        RemoteDebugNetwork mNetwork = getMNetwork();
        if (mNetwork instanceof C474030Ibe) {
            final C474030Ibe c474030Ibe = (C474030Ibe) mNetwork;
            c474030Ibe.getClass();
            c474030Ibe.LIZ.post(new Runnable() { // from class: X.1C4B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String string;
                    String string2;
                    boolean z;
                    String strValueOf;
                    long jContentLength;
                    C474030Ibe c474030Ibe2 = c474030Ibe;
                    String str = requestId;
                    String string3 = request.url().toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "request.url().toString()");
                    int iCode = response.code();
                    String strMessage = response.message();
                    Intrinsics.checkNotNullExpressionValue(strMessage, "response.message()");
                    C474030Ibe c474030Ibe3 = c474030Ibe;
                    Headers headers = response.headers();
                    Intrinsics.checkNotNullExpressionValue(headers, "response.headers()");
                    c474030Ibe3.getClass();
                    JSONObject jSONObject = new JSONObject();
                    int size = headers.size();
                    for (int i = 0; i < size; i++) {
                        jSONObject.put(headers.name(i), headers.value(i));
                    }
                    C474030Ibe c474030Ibe4 = c474030Ibe;
                    Request request2 = request;
                    Response response2 = response;
                    c474030Ibe4.getClass();
                    String strHeader = request2.header("Connection");
                    C2228491C3w c2228491C3w = null;
                    if (strHeader != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) strHeader).toString();
                    } else {
                        string = null;
                    }
                    String strHeader2 = response2.header("Connection");
                    if (strHeader2 != null) {
                        string2 = StringsKt__StringsKt.trim((CharSequence) strHeader2).toString();
                    } else {
                        string2 = null;
                    }
                    if (!Intrinsics.areEqual("close", string) && !Intrinsics.areEqual("close", string2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    RemoteDebugNetwork.responseHeadersReceived$default(c474030Ibe2, str, string3, iCode, strMessage, jSONObject, z, response.headers().get("Content-Type"), Long.valueOf(j), ((GameTimeline) c474030Ibe.getAppContext().getService(GameTimeline.class)).getCurRouteId(), null, 512, null);
                    ResponseBody responseBodyBody = response.body();
                    long j2 = 0;
                    if (responseBodyBody != null) {
                        strValueOf = String.valueOf(responseBodyBody.contentType());
                        jContentLength = responseBodyBody.contentLength();
                        InputStream inputStreamByteStream = responseBodyBody.byteStream();
                        Intrinsics.checkNotNullExpressionValue(inputStreamByteStream, "body.byteStream()");
                        c2228491C3w = new C2228491C3w(strValueOf, jContentLength, inputStreamByteStream);
                    } else {
                        strValueOf = "";
                        jContentLength = 0;
                    }
                    C474030Ibe c474030Ibe5 = c474030Ibe;
                    String str2 = requestId;
                    c474030Ibe5.getClass();
                    if (c2228491C3w != null && c2228491C3w.b <= 2097152) {
                        try {
                            if (c474030Ibe5.isBase64Encode(strValueOf)) {
                                File responseBodyDir = c474030Ibe5.getResponseBodyDir();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(".base64");
                                IOUtils.writeBytesToFile(new File(responseBodyDir, StringBuilderCache.release(sb)).getAbsolutePath(), Base64.encode(c2228491C3w.LIZ(), 2));
                            } else {
                                File responseBodyDir2 = c474030Ibe5.getResponseBodyDir();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str2);
                                sb2.append(".txt");
                                String absolutePath = new File(responseBodyDir2, StringBuilderCache.release(sb2)).getAbsolutePath();
                                String str3 = c2228491C3w.i;
                                if (str3 != null) {
                                    Intrinsics.checkNotNull(str3);
                                } else {
                                    str3 = new String(c2228491C3w.LIZ(), Charsets.UTF_8);
                                    c2228491C3w.i = str3;
                                    Intrinsics.checkNotNull(str3);
                                }
                                IOUtils.writeStringToFile(absolutePath, str3, "utf-8");
                            }
                            j2 = c2228491C3w.g;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.rem.min48", "wrres1bo", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("RemoteDebugNetwork", "writeResponseBody", e);
                        }
                    }
                    c474030Ibe.dataReceived(requestId, jContentLength, j2);
                    c474030Ibe.loadingFinished(requestId);
                }
            });
        }
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugManager
    public void sendPerformanceData(String routeId, String event, long j, JSONObject jSONObject) throws JSONException {
        final JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getMIsRemoteDebug() || !getMIsPerformanceTest() || isClose()) {
            return;
        }
        try {
            jSONObject2 = new JSONObject();
            jSONObject2.put("route_id", routeId);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject2.put("points", jSONObject3);
            jSONObject3.put("point", event);
            jSONObject3.put("timestamp", j);
            jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.rem.min126", "buperd", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data: ");
        sb.append(jSONObject2);
        BdpLogger.i("MicroGameRemoteDebugManager", "sendPerformanceData", StringBuilderCache.release(sb));
        if (jSONObject2 != null) {
            getMHandler().post(new Runnable() { // from class: X.0Ib7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    MiniGameRemoteDebugManager miniGameRemoteDebugManager = this.a;
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONObject2;
                    try {
                        jSONObject4.put("method", "performance_data");
                        jSONObject4.put("params", jSONObject5);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb2.rem.MiniGameRemoteDebugManager$sendPerformanceData$1$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    miniGameRemoteDebugManager.sendToIde(jSONObject4);
                }
            });
        }
    }
}
