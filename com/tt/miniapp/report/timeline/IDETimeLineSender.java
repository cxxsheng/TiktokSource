package com.tt.miniapp.report.timeline;

import X.C0JCQ;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.IJsRuntimeProfiler;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class IDETimeLineSender implements Handler.Callback {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public volatile Boolean isEnableTrace;
    public final Looper looper;
    public final AtomicInteger mGroupIndex;
    public Handler mHandler;
    public volatile boolean mIsEndCollectJSCProfileData;
    public volatile boolean mIsEndCollectPoints;
    public volatile boolean mIsEndCollectWebViewTraceData;
    public JSONArray mPageTimelinePoints;
    public volatile int mRenderViewId;
    public HashMap<String, Integer> mRouteIdAndRenderViewMap;
    public volatile int mSocketStatus;
    public final LinkedList<MpPoint> mStashPointList;
    public final LinkedList<String> mStashRawList;
    public int mTimelineType;
    public int mTraceMode;
    public Boolean mTraceOptClose;
    public int mTraceVersion;
    public String mUniqueId;
    public String mUrl;
    public WebSocket mWebSocket;
    public volatile long mWebViewTracingStartTime;

    public static final class Companion {
    }

    private final void sendToJSC(String str) {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_tt_miniapp_report_timeline_IDETimeLineSender_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final int getTraceMode() {
        return this.mTraceMode;
    }

    private final boolean isReadySend() {
        if (this.mSocketStatus != 2 && this.mSocketStatus != 3) {
            return false;
        }
        return true;
    }

    private final void sendProfilerStopToJSC() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.sendProfilerStopToJSC.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IJsRuntimeProfiler profiler;
                JsRuntime orNull = ((JsRuntimeService) IDETimeLineSender.this.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
                if (orNull != null && (profiler = orNull.getProfiler()) != null) {
                    profiler.stopProfile();
                }
            }
        });
    }

    private final void sendTracingEndToWebView() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.sendTracingEndToWebView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebViewManager.IRender render;
                BaseWebView webView;
                C0JCQ mWebViewProfiler;
                if (IDETimeLineSender.this.mRenderViewId != -1 && (render = ((WebViewManager) IDETimeLineSender.this.getAppContext().getService(WebViewManager.class)).getRender(IDETimeLineSender.this.mRenderViewId)) != null && (webView = render.getWebView()) != null && (webView instanceof NestWebView) && (mWebViewProfiler = ((NestWebView) webView).getMWebViewProfiler()) != null) {
                    mWebViewProfiler.LIZLLL("{\"id\":995, \"method\":\"Tracing.end\", \"params\":{}}");
                }
            }
        });
    }

    public void flush() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.flush.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IDETimeLineSender.this.triggerFlushRaw();
                IDETimeLineSender.this.triggerFlushPoints();
            }
        });
    }

    public final boolean isThreshold() {
        if (this.mStashPointList.size() >= 25) {
            return true;
        }
        return false;
    }

    public final void release() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.release.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IDETimeLineSender.this.mStashRawList.clear();
                IDETimeLineSender.this.mStashPointList.clear();
                IDETimeLineSender.this.mPageTimelinePoints = new JSONArray();
                IDETimeLineSender.this.mRouteIdAndRenderViewMap.clear();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("IDETimeLineReporter", "clear");
                }
            }
        });
    }

    public final void setWebViewStartTracing() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.setWebViewStartTracing.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IDETimeLineSender.this.mWebViewTracingStartTime = System.currentTimeMillis();
            }
        });
    }

    public final void endCollectJSCProfileData() {
        if (this.mIsEndCollectJSCProfileData) {
            return;
        }
        this.mIsEndCollectJSCProfileData = true;
        if (this.mIsEndCollectPoints && this.mIsEndCollectWebViewTraceData && this.mIsEndCollectJSCProfileData) {
            this.mHandler.obtainMessage(7).sendToTarget();
        }
    }

    public void endCollectPoints() {
        if (this.mIsEndCollectPoints) {
            return;
        }
        this.mIsEndCollectPoints = true;
        if (this.mIsEndCollectPoints && this.mIsEndCollectWebViewTraceData && this.mIsEndCollectJSCProfileData) {
            this.mHandler.obtainMessage(7).sendToTarget();
        }
    }

    public final void endCollectWebViewTraceData() {
        if (this.mIsEndCollectWebViewTraceData) {
            return;
        }
        this.mIsEndCollectWebViewTraceData = true;
        if (this.mIsEndCollectPoints && this.mIsEndCollectWebViewTraceData && this.mIsEndCollectJSCProfileData) {
            this.mHandler.obtainMessage(7).sendToTarget();
        }
    }

    public final boolean isEnableRawTrace() {
        if (this.mSocketStatus == 4) {
            return false;
        }
        Boolean bool = this.isEnableTrace;
        if (bool != null) {
            return bool.booleanValue();
        }
        return isTraceEnableIfNull();
    }

    public final boolean isEnableTrace() {
        if (this.mSocketStatus != 3 && this.mSocketStatus != 4) {
            Boolean bool = this.isEnableTrace;
            if (bool != null) {
                return bool.booleanValue();
            }
            return isTraceEnableIfNull();
        }
        return false;
    }

    private final boolean isTraceEnableIfNull() {
        String strOptString;
        JSONObject inspect;
        if (isTraceOptClose()) {
            return true;
        }
        SchemaInfo schemeInfo = this.appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (inspect = schemeInfo.getInspect()) != null) {
            strOptString = inspect.optString("timeline_server_url");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            return true;
        }
        return false;
    }

    private final synchronized boolean isTraceOptClose() {
        boolean zBooleanValue;
        Boolean bool = this.mTraceOptClose;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (SettingsDAO.getInt(this.appContext.getApplicationContext(), 1, Settings.BDP_TIMELINE_CONFIG, Settings.BdpTimelineConfig.IDE_TRACE_SWITCH) == 0) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            this.mTraceOptClose = Boolean.valueOf(zBooleanValue);
        }
        return zBooleanValue;
    }

    public final void triggerFlushRaw() {
        if (!isReadySend()) {
            return;
        }
        Iterator<String> it = this.mStashRawList.iterator();
        while (it.hasNext()) {
            String p = it.next();
            Intrinsics.checkNotNullExpressionValue(p, "p");
            realSendData(p);
        }
        this.mStashRawList.clear();
    }

    private final void connect() {
        if (this.mSocketStatus == 2 || this.mSocketStatus == 1 || TextUtils.isEmpty(this.mUrl)) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("connect socket ");
            sb.append(this.mUrl);
            BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb));
        }
        OkHttpClient debugClient = NetBus.getDebugClient();
        Request.Builder builder = new Request.Builder();
        builder.url(this.mUrl);
        debugClient.newWebSocket(builder.build(), new WebSocketListener() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.connect.1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("IDETimeLineReporter", "open:", response);
                }
                Message messageObtainMessage = IDETimeLineSender.this.mHandler.obtainMessage(1, webSocket);
                if (messageObtainMessage != null) {
                    messageObtainMessage.sendToTarget();
                }
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Message messageObtainMessage;
                Message messageObtainMessage2;
                JSONObject jSONObjectOptJSONObject;
                Message messageObtainMessage3;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                JSONObject jSONObject = new JSONObject(text);
                String strOptString = jSONObject.optString("method");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jo.optString(\"method\")");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("message ");
                    sb2.append(strOptString);
                    BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb2));
                }
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 12663228) {
                    if (iHashCode != 1698621513) {
                        if (iHashCode == 2081060713 && strOptString.equals("CDPMessage.sendMessage") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("target");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "params.optString(\"target\")");
                            if (Intrinsics.areEqual("jsc", strOptString2)) {
                                Message messageObtainMessage4 = IDETimeLineSender.this.mHandler.obtainMessage(8, jSONObjectOptJSONObject);
                                if (messageObtainMessage4 != null) {
                                    messageObtainMessage4.sendToTarget();
                                    return;
                                }
                                return;
                            }
                            if (!Intrinsics.areEqual("webview", strOptString2) || (messageObtainMessage3 = IDETimeLineSender.this.mHandler.obtainMessage(9, jSONObjectOptJSONObject)) == null) {
                                return;
                            }
                            messageObtainMessage3.sendToTarget();
                            return;
                        }
                        return;
                    }
                    if (!strOptString.equals("Timeline.disconnect") || (messageObtainMessage2 = IDETimeLineSender.this.mHandler.obtainMessage(4)) == null) {
                        return;
                    }
                    messageObtainMessage2.sendToTarget();
                    return;
                }
                if (!strOptString.equals("Timeline.connected") || (messageObtainMessage = IDETimeLineSender.this.mHandler.obtainMessage(2)) == null) {
                    return;
                }
                messageObtainMessage.sendToTarget();
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t2, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t2, "t");
                BdpLogger.e("IDETimeLineReporter", "failure:", t2, response);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onClosed ");
                    sb2.append(reason);
                    BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb2));
                }
                IDETimeLineSender.this.mWebSocket = null;
            }
        });
    }

    public final void triggerFlushPoints() throws JSONException {
        if (!isReadySend() || this.mStashPointList.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<MpPoint> it = this.mStashPointList.iterator();
        while (it.hasNext()) {
            MpPoint next = it.next();
            if ((next.type & this.mTimelineType) > 0) {
                jSONArray.put(next.toJSON());
            } else if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("IDETimeLineReporter", "#triggerFlushPoints dropPoint", next.toJSON());
            }
        }
        this.mStashPointList.clear();
        realSendData(jSONArray);
        this.mPageTimelinePoints = new JSONArray();
    }

    public final void setRenderViewId(int i) {
        this.mRenderViewId = i;
    }

    private final void realSendData(JSONArray jSONArray) throws JSONException {
        sendToIDE("Timeline.send", packData(jSONArray));
    }

    public void addPoint(final MpPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.addPoint.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#addPoint isEnableTrace=");
                    sb.append(IDETimeLineSender.this.isEnableTrace());
                    sb.append(" point=");
                    sb.append(point.toJSON());
                    BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb));
                }
                if (IDETimeLineSender.this.isEnableTrace()) {
                    IDETimeLineSender.this.mStashPointList.add(point);
                    if (IDETimeLineSender.this.isThreshold()) {
                        IDETimeLineSender.this.triggerFlushPoints();
                    }
                }
            }
        });
    }

    public final boolean isJSCEnableProfile(int i) {
        if (isEnableTrace() && i == this.mTraceVersion) {
            return true;
        }
        return false;
    }

    public void sendPointsDirectly(final String points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.sendPointsDirectly.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (IDETimeLineSender.this.isEnableRawTrace()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("IDETimeLineReporter", "MSG_ADD_RAW_AND_FLUSH");
                    }
                    IDETimeLineSender.this.mStashRawList.add(points);
                    IDETimeLineSender.this.triggerFlushRaw();
                }
            }
        });
    }

    public void updateAppInfo(final IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.updateAppInfo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                IDETimeLineSender iDETimeLineSender = IDETimeLineSender.this;
                iDETimeLineSender.mTimelineType = 1;
                iDETimeLineSender.onAppInfoInited(appInfo);
            }
        });
    }

    public final void collectJSCProfilerData(final JSONObject[] dataSlices) {
        Intrinsics.checkNotNullParameter(dataSlices, "dataSlices");
        BdpLogger.i("IDETimeLineReporter", "collectJSCProfilerData");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.collectJSCProfilerData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject[] jSONObjectArr = dataSlices;
                IDETimeLineSender iDETimeLineSender = this;
                for (JSONObject jSONObject : jSONObjectArr) {
                    iDETimeLineSender.sendToIDE("JSCTracing.dataCollected", jSONObject);
                }
                this.sendToIDE("JSCTracing.tracingComplete", new JSONObject());
                this.endCollectJSCProfileData();
            }
        });
    }

    public final void collectWebViewTraceData(final JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BdpLogger.i("IDETimeLineReporter", "collectWebViewTraceData");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.collectWebViewTraceData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String pagePath;
                AppbrandSinglePage page;
                if (IDETimeLineSender.this.mRenderViewId == -1) {
                    return;
                }
                WebViewManager.IRender render = ((WebViewManager) IDETimeLineSender.this.getAppContext().getService(WebViewManager.class)).getRender(IDETimeLineSender.this.mRenderViewId);
                if (render != null && (page = render.getPage()) != null) {
                    pagePath = page.getPagePath();
                } else {
                    pagePath = null;
                }
                try {
                    JSONArray jSONArrayOptJSONArray = data.optJSONObject("params").optJSONArray("value");
                    if (jSONArrayOptJSONArray == null) {
                        return;
                    }
                    IDETimeLineSender iDETimeLineSender = IDETimeLineSender.this;
                    JSONObject jSONObject = new JSONObject();
                    IDETimeLineSender iDETimeLineSender2 = IDETimeLineSender.this;
                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pagePath);
                    jSONObject.put("startUTCTime", iDETimeLineSender2.mWebViewTracingStartTime);
                    jSONObject.put("value", jSONArrayOptJSONArray);
                    iDETimeLineSender.sendToIDE("WVTracing.dataCollected", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.IDETimeLineSender$collectWebViewTraceData$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("IDETimeLineReporter", e);
                }
            }
        });
    }

    public final void collectWebViewTraceDataCompleted(final JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BdpLogger.i("IDETimeLineReporter", "collectWebViewTraceDataCompleted");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.collectWebViewTraceDataCompleted.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String pagePath;
                AppbrandSinglePage page;
                if (IDETimeLineSender.this.mRenderViewId == -1) {
                    return;
                }
                WebViewManager.IRender render = ((WebViewManager) IDETimeLineSender.this.getAppContext().getService(WebViewManager.class)).getRender(IDETimeLineSender.this.mRenderViewId);
                if (render != null && (page = render.getPage()) != null) {
                    pagePath = page.getPagePath();
                } else {
                    pagePath = null;
                }
                IDETimeLineSender iDETimeLineSender = IDETimeLineSender.this;
                JSONObject jSONObject = new JSONObject();
                IDETimeLineSender iDETimeLineSender2 = IDETimeLineSender.this;
                JSONObject jSONObject2 = data;
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pagePath);
                jSONObject.put("startUTCTime", iDETimeLineSender2.mWebViewTracingStartTime);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
                boolean zOptBoolean = true;
                if (jSONObjectOptJSONObject != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("dataLossOccurred", true);
                }
                jSONObject.put("dataLossOccurred", zOptBoolean);
                iDETimeLineSender.sendToIDE("WVTracing.tracingComplete", jSONObject);
                IDETimeLineSender.this.endCollectWebViewTraceData();
            }
        });
    }

    public final boolean isWebViewEnableTrace(int i) {
        if (isEnableTrace() && i == this.mTraceVersion && this.mRenderViewId == -1) {
            return true;
        }
        return false;
    }

    private final void realSendData(String str) {
        try {
            realSendData(new JSONArray(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.ide", "rea1send", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("IDETimeLineReporter", "#realSendData (catch error)", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009f A[PHI: r3
      0x009f: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:17:0x0033, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAppInfoInited(com.bytedance.bdp.appbase.core.IAppInfo r5) throws java.lang.NumberFormatException {
        /*
            r4 = this;
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r5.getSchemeInfo()
            java.lang.String r2 = "timeline_server_url"
            if (r0 == 0) goto L14
            org.json.JSONObject r0 = r0.getInspect()
            if (r0 == 0) goto L14
            java.lang.String r3 = r0.optString(r2)
            if (r3 != 0) goto L9f
        L14:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.debug()
            r3 = 0
            if (r0 != 0) goto L21
            boolean r0 = com.tt.miniapp.util.ChannelUtil.isLocalTest()
            if (r0 == 0) goto L35
        L21:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r5.getSchemeInfo()
            if (r1 == 0) goto L35
            java.lang.String r0 = "extra_info"
            org.json.JSONObject r0 = r1.getJsonObjectCustomField(r0)
            if (r0 == 0) goto L35
            java.lang.String r3 = r0.optString(r2)
            if (r3 != 0) goto L9f
        L35:
            java.lang.String r0 = ""
        L37:
            r4.mUrl = r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r0.getSchemeInfo()
            r2 = 0
            if (r1 == 0) goto L9d
            java.lang.String r0 = "trace_version"
            java.lang.String r0 = r1.getCustomField(r0)
            if (r0 == 0) goto L9d
            int r0 = java.lang.Integer.parseInt(r0)
        L52:
            r4.mTraceVersion = r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r0.getSchemeInfo()
            if (r1 == 0) goto L9b
            java.lang.String r0 = "trace_mode"
            java.lang.String r0 = r1.getCustomField(r0)
            if (r0 == 0) goto L9b
            int r0 = java.lang.Integer.parseInt(r0)
        L6c:
            r4.mTraceMode = r0
            int r0 = r4.mTraceVersion
            r1 = 1
            if (r0 >= r1) goto L99
            r0 = 1
        L74:
            r4.mIsEndCollectWebViewTraceData = r0
            int r0 = r4.mTraceVersion
            if (r0 >= r1) goto L97
            r0 = 1
        L7b:
            r4.mIsEndCollectJSCProfileData = r0
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r4.isEnableTrace = r0
            if (r1 == 0) goto La1
            android.os.Handler r0 = r4.mHandler
            android.os.Message r0 = r0.obtainMessage(r2)
            if (r0 == 0) goto L96
            r0.sendToTarget()
        L96:
            return
        L97:
            r0 = 0
            goto L7b
        L99:
            r0 = 0
            goto L74
        L9b:
            r0 = 0
            goto L6c
        L9d:
            r0 = 0
            goto L52
        L9f:
            r0 = r3
            goto L37
        La1:
            r4.release()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.report.timeline.IDETimeLineSender.onAppInfoInited(com.bytedance.bdp.appbase.core.IAppInfo):void");
    }

    private final JSONObject packData(JSONArray jSONArray) throws JSONException {
        Application applicationContext = this.appContext.getApplicationContext();
        IAppInfo appInfo = this.appContext.getAppInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unique_id", this.mUniqueId);
            jSONObject.put("points", jSONArray);
            jSONObject.put("page_timeline_points", this.mPageTimelinePoints);
            jSONObject.put("mp_id", appInfo.getAppId());
            jSONObject.put("mp_name", appInfo.getAppName());
            jSONObject.put("index", this.mGroupIndex.getAndIncrement());
            jSONObject.put("param_for_special", "micro_app");
            jSONObject.put("lib_version", ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).getBaseBundleVerString());
            jSONObject.put("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
            jSONObject.put("launch_from", appInfo.getLaunchFrom());
            jSONObject.put(Constants.APP_ID, BdpAppInfoUtil.getInstance().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, BdpAppInfoUtil.getInstance().getVersionCode());
            jSONObject.put("version_code", BdpAppInfoUtil.getInstance().getUpdateVersionCode());
            jSONObject.put("channel", BdpAppInfoUtil.getInstance().getChannel());
            jSONObject.put("user_id", ((HostInfoService) this.appContext.getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId());
            jSONObject.put("device_id", BdpAppInfoUtil.getInstance().getDeviceId(appInfo.getAppId()));
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("os_type", "Android");
            jSONObject.put("os_version", DevicesUtil.getSystem());
            jSONObject.put("access", NetUtil.getNewNetType(applicationContext));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ti.ide", "pac1d", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("IDETimeLineReporter", "", e);
            return jSONObject;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean com_tt_miniapp_report_timeline_IDETimeLineSender_fork_by_async_handleMessage(Message msg) throws JSONException {
        AppbrandSinglePage currentPage;
        BaseRenderView renderView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        switch (msg.what) {
            case 0:
                connect();
                return false;
            case 1:
                if (this.mSocketStatus == 4 || this.mSocketStatus == 0) {
                    this.mSocketStatus = 1;
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type okhttp3.WebSocket");
                    this.mWebSocket = (WebSocket) obj;
                    sendToIDE("Timeline.connect", null);
                    QmiHandler.removeMessages2(this.mHandler, 3);
                    this.mHandler.sendEmptyMessageDelayed(3, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    return false;
                }
                return false;
            case 2:
                if (this.mSocketStatus != 2) {
                    this.mSocketStatus = 2;
                    QmiHandler.removeMessages2(this.mHandler, 3);
                    flush();
                    return false;
                }
                return false;
            case 3:
                if (this.mSocketStatus == 1) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("IDETimeLineReporter", "MSG_CONNECTING_TIMEOUT");
                    }
                    sendToIDE("Timeline.connect", null);
                    QmiHandler.removeMessages2(this.mHandler, 3);
                    this.mHandler.sendEmptyMessageDelayed(3, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    return false;
                }
                return false;
            case 4:
                QmiHandler.removeMessages2(this.mHandler, 5);
                this.mSocketStatus = 3;
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (renderView = currentPage.getRenderView()) != null) {
                    ((WebViewManager) this.appContext.getService(WebViewManager.class)).publish(renderView.getRenderViewId(), "collect_timeline_points", (String) null);
                    flush();
                    this.mHandler.sendEmptyMessageDelayed(5, 2000L);
                }
                sendTracingEndToWebView();
                sendProfilerStopToJSC();
                return false;
            case 5:
                if (this.mSocketStatus == 3) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("IDETimeLineReporter", "MSG_WAIT_END_COLLECTED_TIMEOUT");
                    }
                    flush();
                    this.mHandler.sendEmptyMessage(6);
                    return false;
                }
                return false;
            case 6:
                this.mSocketStatus = 4;
                sendToIDE("Timeline.disconnected", null);
                WebSocket webSocket = this.mWebSocket;
                if (webSocket != null) {
                    webSocket.close(3999, "client disconnect");
                }
                this.mWebSocket = null;
                return false;
            case 7:
                QmiHandler.removeMessages2(this.mHandler, 5);
                flush();
                if (this.mSocketStatus == 3) {
                    this.mHandler.sendEmptyMessage(6);
                    return false;
                }
                return false;
            case 8:
                Object obj2 = msg.obj;
                if (obj2 != null) {
                    sendToJSC(obj2.toString());
                    return false;
                }
                return false;
            case 9:
                Object obj3 = msg.obj;
                if (obj3 != null) {
                    JSONObject jSONObject = (JSONObject) obj3;
                    String strOptString = jSONObject.optString("data");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"data\")");
                    String strOptString2 = jSONObject.optString("routeId");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "params.optString(\"routeId\")");
                    sendToWebView(strOptString, strOptString2);
                    return false;
                }
                return false;
            default:
                return false;
        }
    }

    public final void bindRenderViewIdAndRouteId(int i, String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.mRouteIdAndRenderViewMap.put(routeId, Integer.valueOf(i));
    }

    public final void addPageTimelinePoints(final String routeId, final JSONArray points) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(points, "points");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.addPageTimelinePoints.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IDETimeLineSender.this.mPageTimelinePoints.put(new JSONObject().put(routeId, points));
            }
        });
    }

    private final void sendToWebView(final String str, final String str2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendToWebView ");
            sb.append(str);
            BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb));
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.sendToWebView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseWebView webView;
                C0JCQ mWebViewProfiler;
                if (IDETimeLineSender.this.mRouteIdAndRenderViewMap.containsKey(str2)) {
                    Integer num = IDETimeLineSender.this.mRouteIdAndRenderViewMap.get(str2);
                    Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = num.intValue();
                    IDETimeLineSender iDETimeLineSender = IDETimeLineSender.this;
                    int i = iDETimeLineSender.mTraceMode;
                    if (i == 0) {
                        if (iDETimeLineSender.mRenderViewId == -1 || iIntValue != IDETimeLineSender.this.mRenderViewId) {
                            return;
                        }
                    } else if (i != 1) {
                        return;
                    }
                    WebViewManager.IRender render = ((WebViewManager) IDETimeLineSender.this.getAppContext().getService(WebViewManager.class)).getRender(iIntValue);
                    if (render != null && (webView = render.getWebView()) != null) {
                        String str3 = str;
                        if ((webView instanceof NestWebView) && (mWebViewProfiler = ((NestWebView) webView).getMWebViewProfiler()) != null) {
                            mWebViewProfiler.LIZLLL(str3);
                        }
                    }
                }
            }
        });
    }

    public final void onReceiveWebViewMessage(final JSONObject jo, final String routeId) {
        Intrinsics.checkNotNullParameter(jo, "jo");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveWebViewMessage ");
            sb.append(jo);
            BdpLogger.d("IDETimeLineReporter", StringBuilderCache.release(sb));
        }
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.IDETimeLineSender.onReceiveWebViewMessage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IDETimeLineSender iDETimeLineSender = IDETimeLineSender.this;
                JSONObject jSONObject = new JSONObject();
                String str = routeId;
                JSONObject jSONObject2 = jo;
                jSONObject.put("from", "webview");
                jSONObject.put("routeId", str);
                jSONObject.put("data", jSONObject2);
                iDETimeLineSender.sendToIDE("CDPMessage.receiveResponse", jSONObject);
            }
        });
    }

    public IDETimeLineSender(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        this.mUrl = "";
        BdpHandler bdpHandler = new BdpHandler(looper, this);
        QmiHandler.setName2(bdpHandler, "IDETimeLineSender_<init>");
        this.mHandler = bdpHandler;
        this.mStashRawList = new LinkedList<>();
        this.mStashPointList = new LinkedList<>();
        this.mGroupIndex = new AtomicInteger(0);
        this.mUniqueId = appContext.getUniqueId();
        this.mTimelineType = ViewCompat.MEASURED_SIZE_MASK;
        this.mPageTimelinePoints = new JSONArray();
        this.mWebViewTracingStartTime = System.currentTimeMillis();
        this.mRenderViewId = -1;
        this.mRouteIdAndRenderViewMap = new HashMap<>();
        this.mIsEndCollectWebViewTraceData = true;
        this.mIsEndCollectJSCProfileData = true;
    }

    public final void sendToIDE(String str, JSONObject jSONObject) throws JSONException {
        QmiHandler.removeMessages2(this.mHandler, 5);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "";
        }
        jSONObject3.put("data", obj);
        jSONObject2.put("method", str);
        jSONObject2.put("params", jSONObject3);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("IDETimeLineReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        WebSocket webSocket = this.mWebSocket;
        if (webSocket != null) {
            webSocket.send(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        this.mHandler.sendEmptyMessageDelayed(5, 2000L);
    }
}
