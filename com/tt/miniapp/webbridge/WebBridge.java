package com.tt.miniapp.webbridge;

import O.O;
import X.C0JQ4;
import X.C488940Izh;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.event.ApiInvokeDurMetric;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import com.tt.miniapp.event.ApiInvokeInfoService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.jsbridge.SApiRuntime;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.msg.MiniAppApiInvokeParam;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.webbridge.async.InsertFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.RemoveFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.UpdateFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.livereservation.InsertLiveReservationHandler;
import com.tt.miniapp.webbridge.async.livereservation.RemoveLiveReservationHandler;
import com.tt.miniapp.webbridge.async.livereservation.UpdateLiveReservationHandler;
import com.tt.miniapp.webbridge.sync.GetRealFilePathWebViewHandler;
import com.tt.miniapp.webbridge.sync.LoadScriptAsyncHandler;
import com.tt.miniapp.webbridge.sync.PostErrorsHandler;
import com.tt.miniapp.webbridge.sync.RemoveTextAreaHandler;
import com.tt.miniapp.webbridge.sync.ReportPageTimeLineHandler;
import com.tt.miniapp.webbridge.sync.ReportTimeLineHandler;
import com.tt.miniapp.webbridge.sync.ShowToastHandler;
import com.tt.miniapp.webbridge.sync.SnapShotRenderReadyHandler;
import com.tt.miniapp.webbridge.sync.SystemLogHandler;
import com.tt.miniapp.webbridge.sync.UpdateTextAreaHandler;
import com.tt.miniapp.webbridge.sync.WebDisableScrollBounceHandler;
import com.tt.miniapp.webbridge.sync.WebInsertTextAreaHandler;
import com.tt.miniapp.webbridge.sync.ad.InsertAdContainerHandler;
import com.tt.miniapp.webbridge.sync.ad.InsertDrawAdHandler;
import com.tt.miniapp.webbridge.sync.ad.InsertFlowAdHandler;
import com.tt.miniapp.webbridge.sync.ad.RemoveAdContainerHandler;
import com.tt.miniapp.webbridge.sync.ad.RemoveDrawAdHandler;
import com.tt.miniapp.webbridge.sync.ad.RemoveFlowAdHandler;
import com.tt.miniapp.webbridge.sync.ad.UpdateAdContainerHandler;
import com.tt.miniapp.webbridge.sync.ad.UpdateDrawAdHandler;
import com.tt.miniapp.webbridge.sync.ad.UpdateFlowAdHandler;
import com.tt.miniapp.webbridge.sync.canvas.InsertCanvasHandler;
import com.tt.miniapp.webbridge.sync.canvas.RemoveCanvasHandler;
import com.tt.miniapp.webbridge.sync.canvas.UpdateCanvasHandler;
import com.tt.miniapp.webbridge.sync.input.InsertInputHandler;
import com.tt.miniapp.webbridge.sync.input.RemoveInputHandler;
import com.tt.miniapp.webbridge.sync.input.UpdateInputHandler;
import com.tt.miniapp.webbridge.sync.lynxView.InsertLynxViewHandler;
import com.tt.miniapp.webbridge.sync.lynxView.OperateLynxViewHandler;
import com.tt.miniapp.webbridge.sync.lynxView.RemoveLynxViewHandler;
import com.tt.miniapp.webbridge.sync.lynxView.UpdateLynxViewHandler;
import com.tt.miniapp.webbridge.sync.picker.ShowDatePickerViewHandler;
import com.tt.miniapp.webbridge.sync.picker.ShowMultiPickerViewHandler;
import com.tt.miniapp.webbridge.sync.picker.ShowPickerViewHandler;
import com.tt.miniapp.webbridge.sync.picker.UpdateMultiPickerViewHandler;
import com.tt.miniapp.webbridge.sync.video.H5RequestFullScreenHandler;
import com.tt.miniapphost.util.JsonBuilder;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WebBridge implements IWebBridge {
    public final String TAG;
    public final BaseWebView baseWebView;
    public IApiRuntime mApiRuntime;
    public BdpAppContext mAppContext;
    public final IAsyncApiHandleScheduler mAsyncApiHandleExecutor;
    public DocumentReadyCallback mDocReadyCallback;
    public WebViewManager.IRender mRender;
    public final SApiRuntime mSApiRuntime;
    public final IApiRuntimeBase mSendDataToWebRuntime;
    public final int webId;
    public final String webViewIdStr;

    public interface DocumentReadyCallback {
        void onReady(String str);
    }

    public final void setDocumentReadyCallback(DocumentReadyCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mDocReadyCallback = callback;
    }

    public WebBridge(BaseWebView baseWebView) {
        Intrinsics.checkNotNullParameter(baseWebView, "baseWebView");
        this.baseWebView = baseWebView;
        this.TAG = "WebBridge";
        int i = baseWebView.webviewId;
        this.webId = i;
        this.mSApiRuntime = new SApiRuntime(JscType.Tma.INSTANCE);
        this.mSendDataToWebRuntime = new IApiRuntimeBase() { // from class: com.tt.miniapp.webbridge.WebBridge$mSendDataToWebRuntime$1
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public String getType() {
                return "WEB_BRIDGE";
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public int getRuntimeId() {
                return this.this$0.webId;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public ApiInvokeResult handleApiInvoke(ApiInvokeInfo invokeApiInfo) {
                Intrinsics.checkNotNullParameter(invokeApiInfo, "invokeApiInfo");
                WebBridge webBridge = this.this$0;
                BdpAppContext bdpAppContext = webBridge.mAppContext;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#handleApiInvoke apiName=");
                sb.append(invokeApiInfo.getApiName());
                webBridge.logInfo(bdpAppContext, StringBuilderCache.release(sb));
                this.this$0.sendDataToWeb(invokeApiInfo.getApiName(), invokeApiInfo.getJsonParams().toString());
                return ApiInvokeResult.ASYNC_HANDLE;
            }
        };
        this.mAsyncApiHandleExecutor = new IAsyncApiHandleScheduler() { // from class: com.tt.miniapp.webbridge.WebBridge$mAsyncApiHandleExecutor$1
            public final GroupConfig mSingleGroup = BdpTask.Companion.produceGroup(1);

            /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION, REMOVE] */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity r5, java.lang.Runnable r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "apiInfoEntity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "asyncApiHandleRunnable"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder r2 = new com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder
                    r2.<init>()
                    java.lang.String r3 = r5.getScheduler()
                    int r1 = r3.hashCode()
                    r0 = -902265784(0xffffffffca388448, float:-3023122.0)
                    if (r1 == r0) goto L4c
                    r0 = 3343801(0x3305b9, float:4.685663E-39)
                    if (r1 == r0) goto L40
                    r0 = 3446812(0x34981c, float:4.830012E-39)
                    if (r1 != r0) goto L5a
                    java.lang.String r0 = "pool"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L5a
                    r2.onOWN()
                L31:
                    com.bytedance.bdp.appbase.base.bdptask.BdpTask$Priority r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.Priority.HIGH
                    r2.priority(r0)
                    r2.runnable(r6)
                    r2.nonCancel()
                    r2.start()
                    return
                L40:
                    java.lang.String r0 = "main"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L5a
                    r2.onMain()
                    goto L31
                L4c:
                    java.lang.String r0 = "single"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L5a
                    com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.mSingleGroup
                    r2.group(r0)
                    goto L31
                L5a:
                    r2.onOWN()
                    goto L31
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.WebBridge$mAsyncApiHandleExecutor$1.scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity, java.lang.Runnable):void");
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webId:");
        sb.append(i);
        this.webViewIdStr = StringBuilderCache.release(sb);
    }

    public final class WebBridgeAsyncApiCallbackExecutor implements IAsyncApiCallbackExecutor {
        public final String event;
        public final long invokeTime;
        public final int mCallbackId;
        public final /* synthetic */ WebBridge this$0;
        public final BaseWebView webView;

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
        public void executeCallback(ApiCallbackData apiCallbackData) {
            Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.this$0.TAG, "#executeCallback ApiService async callback:", apiCallbackData.toString());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.invokeHandler(");
            sb.append(this.mCallbackId);
            sb.append(',');
            sb.append(apiCallbackData);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.this$0.mAppContext, this.event, true, "webview", this.invokeTime, apiCallbackData.getBackFgTs(), apiCallbackData.getCallbackDataJson());
            if (BdpApiOptAb.isHitNoCallbackOpt(apiCallbackData.getApiName())) {
                return;
            }
            BaseWebView baseWebView = this.webView;
            if (baseWebView instanceof NestWebView) {
                baseWebView.evaluateJavascript(strRelease, null);
            } else {
                BdpPool.runOnMain(new ALambdaS187S1100000_11(this, strRelease, 42));
            }
        }

        public WebBridgeAsyncApiCallbackExecutor(WebBridge webBridge, String event, BaseWebView webView, int i, long j) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(webView, "webView");
            this.this$0 = webBridge;
            this.event = event;
            this.webView = webView;
            this.mCallbackId = i;
            this.invokeTime = j;
        }
    }

    private final String apiOfflinePreCheck(String str) {
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            return null;
        }
        String strLIZ = C488940Izh.LIZ(bdpAppContext, str);
        if (Intrinsics.areEqual(strLIZ, BuiltinFetcher.BUILTIN_DIR)) {
            return ApiCallbackData.Builder.Companion.createFail(str, "feature is not supported in app", 0).build().toString();
        }
        if (!Intrinsics.areEqual(strLIZ, "warning_offline")) {
            return null;
        }
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api going offline:");
        sb.append(str);
        BdpLogger.w(str2, StringBuilderCache.release(sb));
        return null;
    }

    @JavascriptInterface
    public final void onDocumentReady(String obj) {
        String strRelease;
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webviewId:");
            sb.append(this.webId);
            sb.append(" WebBridge_onDocumentReady");
            BdpLogger.d(str, StringBuilderCache.release(sb), obj);
        }
        if (this.mDocReadyCallback == null) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDocumentReady:");
            sb2.append(obj);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        builder.trace(strRelease);
        builder.onOWN();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.nonCancel();
        builder.runnable(new ALambdaS187S1100000_11(this, obj, 43));
        builder.start();
    }

    private final LinkedList<TracePoint> getPreTraceList(String str, String str2) {
        JSONObject jSONObject;
        PageRouteParams routeParams;
        if (str2 == null || !TextUtils.equals(str, "reportTimeline")) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.WebBridge", "getPreTraceList", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        if (jSONObject == null || (routeParams = this.baseWebView.getRouteParams()) == null) {
            return null;
        }
        new StringBuilder();
        return ReportTimeLineHandler.popTraceList(str, jSONObject, O.C(routeParams.getPath(), "-frame.js"));
    }

    public final void logError(BdpAppContext bdpAppContext, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (bdpAppContext == null) {
            BdpLogger.e(this.TAG, this.webViewIdStr, msg);
        } else {
            bdpAppContext.getLog().e(this.TAG, msg, this.webViewIdStr);
        }
    }

    public final void logInfo(BdpAppContext bdpAppContext, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (bdpAppContext == null) {
            BdpLogger.i(this.TAG, this.webViewIdStr, msg);
        } else {
            bdpAppContext.getLog().i(this.TAG, msg, this.webViewIdStr);
        }
    }

    public final void bindAppContext(BdpAppContext appContext, WebViewManager.IRender iRender) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(iRender, "iRender");
        if (this.mAppContext == null) {
            if (this.webId == iRender.getWebViewId()) {
                this.mAppContext = appContext;
                this.mRender = iRender;
                this.mApiRuntime = ((CpApiService) appContext.getService(CpApiService.class)).getApiRuntime();
                this.mSApiRuntime.bindAppContext(appContext);
                appContext.getService(ApiInvokeInfoService.class);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render webId:");
            sb.append(iRender.getWebViewId());
            sb.append(" must be same as webId:");
            sb.append(this.webId);
            sb.append(" .");
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new Exception("has bound appContext");
    }

    public final void sendDataToWeb(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttJSBridge.subscribeHandler('");
        sb.append(str);
        sb.append("',");
        sb.append(str2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        BaseWebView baseWebView = this.baseWebView;
        String path = null;
        if (baseWebView instanceof NestWebView) {
            baseWebView.evaluateJavascript(strRelease, null);
        } else {
            BdpPool.runOnMain(new ALambdaS187S1100000_11(this, strRelease, 44));
        }
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        BdpAppContext bdpAppContext = this.mAppContext;
        Lazy<String> lazyLazyOf = LazyKt__LazyKt.lazyOf(str2);
        PageRouteParams routeParams = this.baseWebView.getRouteParams();
        if (routeParams != null) {
            path = routeParams.getPath();
        }
        bdpBulletService.transmitNative2TmaEvent(bdpAppContext, str, lazyLazyOf, false, path);
    }

    @Override // com.tt.miniapp.webbridge.IWebBridge
    @JavascriptInterface
    public void publish(final String str, final String str2, String str3) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "#publish event", str, "param", str2);
        }
        final BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            logError(bdpAppContext, "#publish (return: appContext has not bind)");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebBridge publish event:");
        sb.append(str);
        BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.webbridge.WebBridge.publish.1
            @Override // java.util.concurrent.Callable
            public final Void call() {
                JsRuntimeService jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class);
                String str4 = str;
                Intrinsics.checkNotNull(str4);
                jsRuntimeService.sendMsgToJsCore(str4, str2, this.baseWebView.webviewId);
                return null;
            }
        });
    }

    @Override // com.tt.miniapp.webbridge.IWebBridge
    @JavascriptInterface
    public String invoke(final String str, final String str2, final int i) throws JSONException {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "#invoke event", str, "param", str2);
        }
        if (str == null) {
            logError(this.mAppContext, "#invoke (return: event == null)");
            return ApiCallbackData.Builder.Companion.createFail("", "api is not exist", 0).build().toString();
        }
        if (str2 == null) {
            logError(this.mAppContext, "#invoke (return: param == null)");
            return ApiCallbackData.Builder.Companion.createFail(str, "api param is null", 0).build().toString();
        }
        String strApiOfflinePreCheck = apiOfflinePreCheck(str);
        if (strApiOfflinePreCheck == null) {
            if (BdpTrace.ENABLE) {
                LinkedList<TracePoint> preTraceList = getPreTraceList(str, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WebBridge invoke event:");
                sb.append(str);
                return (String) BdpPool.directRun(StringBuilderCache.release(sb), preTraceList, new Callable() { // from class: com.tt.miniapp.webbridge.WebBridge.invoke.1
                    @Override // java.util.concurrent.Callable
                    public final String call() {
                        return WebBridge.this.doInvoke(str, str2, i);
                    }
                });
            }
            String strDoInvoke = doInvoke(str, str2, i);
            if (strDoInvoke == null) {
                return "";
            }
            return strDoInvoke;
        }
        return strApiOfflinePreCheck;
    }

    public final String doInvoke(String str, final String str2, int i) throws JSONException {
        C0JQ4 c0jq4Invoke;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNanoTime = System.nanoTime();
        BdpAppContext bdpAppContext = this.mAppContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#doInvoke event=");
        sb.append(str);
        sb.append(" cbId=");
        sb.append(i);
        logInfo(bdpAppContext, StringBuilderCache.release(sb));
        if (TextUtils.equals(str, "insertTextArea")) {
            c0jq4Invoke = new WebInsertTextAreaHandler();
        } else if (TextUtils.equals(str, "removeTextArea")) {
            c0jq4Invoke = new RemoveTextAreaHandler();
        } else if (TextUtils.equals(str, "updateTextArea")) {
            c0jq4Invoke = new UpdateTextAreaHandler();
        } else if (TextUtils.equals(str, "showPickerView")) {
            c0jq4Invoke = new ShowPickerViewHandler();
        } else if (TextUtils.equals(str, "showDatePickerView")) {
            c0jq4Invoke = new ShowDatePickerViewHandler();
        } else if (TextUtils.equals(str, "showMultiPickerView")) {
            c0jq4Invoke = new ShowMultiPickerViewHandler();
        } else if (TextUtils.equals(str, "updateMultiPickerView")) {
            c0jq4Invoke = new UpdateMultiPickerViewHandler();
        } else if (TextUtils.equals(str, "protocolPathToAbsPath")) {
            c0jq4Invoke = new GetRealFilePathWebViewHandler();
        } else if (TextUtils.equals(str, "disableScrollBounce")) {
            c0jq4Invoke = new WebDisableScrollBounceHandler();
        } else if (TextUtils.equals(str, "systemLog")) {
            c0jq4Invoke = new SystemLogHandler();
        } else if (TextUtils.equals(str, "insertAdContainer")) {
            c0jq4Invoke = new InsertAdContainerHandler();
        } else if (TextUtils.equals(str, "updateAdContainer")) {
            c0jq4Invoke = new UpdateAdContainerHandler();
        } else if (TextUtils.equals(str, "removeAdContainer")) {
            c0jq4Invoke = new RemoveAdContainerHandler();
        } else if (TextUtils.equals(str, "reportTimeline")) {
            c0jq4Invoke = new ReportTimeLineHandler();
        } else if (TextUtils.equals(str, "reportPageTimeline")) {
            c0jq4Invoke = new ReportPageTimeLineHandler(this.webId);
        } else if (TextUtils.equals(str, "videoRequestFullScreen")) {
            c0jq4Invoke = new H5RequestFullScreenHandler(false);
        } else if (TextUtils.equals(str, "livePlayerRequestFullScreen")) {
            c0jq4Invoke = new H5RequestFullScreenHandler(true);
        } else if (TextUtils.equals(str, "postErrors")) {
            c0jq4Invoke = new PostErrorsHandler();
        } else if (TextUtils.equals(str, "snapshotReady")) {
            c0jq4Invoke = new SnapShotRenderReadyHandler();
        } else if (TextUtils.equals(str, "showToast")) {
            c0jq4Invoke = new ShowToastHandler();
        } else if (TextUtils.equals(str, "insertCanvas")) {
            c0jq4Invoke = new InsertCanvasHandler();
        } else if (TextUtils.equals(str, "updateCanvas")) {
            c0jq4Invoke = new UpdateCanvasHandler();
        } else if (TextUtils.equals(str, "removeCanvas")) {
            c0jq4Invoke = new RemoveCanvasHandler();
        } else if (TextUtils.equals(str, "updateInput")) {
            c0jq4Invoke = new UpdateInputHandler();
        } else if (TextUtils.equals(str, "insertInput")) {
            c0jq4Invoke = new InsertInputHandler();
        } else if (TextUtils.equals(str, "removeInput")) {
            c0jq4Invoke = new RemoveInputHandler();
        } else if (TextUtils.equals(str, "loadScriptAsync")) {
            c0jq4Invoke = new LoadScriptAsyncHandler();
        } else if (TextUtils.equals(str, "insertFollowAwemeUserCard")) {
            c0jq4Invoke = new InsertFollowAwemeUserHandler();
        } else if (TextUtils.equals(str, "updateFollowAwemeUserCard")) {
            c0jq4Invoke = new UpdateFollowAwemeUserHandler();
        } else if (TextUtils.equals(str, "removeFollowAwemeUserCard")) {
            c0jq4Invoke = new RemoveFollowAwemeUserHandler();
        } else if (TextUtils.equals(str, "insertAwemeLiveBook")) {
            c0jq4Invoke = new InsertLiveReservationHandler();
        } else if (TextUtils.equals(str, "updateAwemeLiveBook")) {
            c0jq4Invoke = new UpdateLiveReservationHandler();
        } else if (TextUtils.equals(str, "removeAwemeLiveBook")) {
            c0jq4Invoke = new RemoveLiveReservationHandler();
        } else if (TextUtils.equals(str, "insertDrawAd")) {
            c0jq4Invoke = new InsertDrawAdHandler();
        } else if (TextUtils.equals(str, "updateDrawAd")) {
            c0jq4Invoke = new UpdateDrawAdHandler();
        } else if (TextUtils.equals(str, "removeDrawAd")) {
            c0jq4Invoke = new RemoveDrawAdHandler();
        } else if (TextUtils.equals(str, "insertFlowAd")) {
            c0jq4Invoke = new InsertFlowAdHandler();
        } else if (TextUtils.equals(str, "updateFlowAd")) {
            c0jq4Invoke = new UpdateFlowAdHandler();
        } else if (TextUtils.equals(str, "removeFlowAd")) {
            c0jq4Invoke = new RemoveFlowAdHandler();
        } else if (TextUtils.equals(str, "insertLynxView")) {
            c0jq4Invoke = new InsertLynxViewHandler();
        } else if (TextUtils.equals(str, "removeLynxView")) {
            c0jq4Invoke = new RemoveLynxViewHandler();
        } else if (TextUtils.equals(str, "operateLynxView")) {
            c0jq4Invoke = new OperateLynxViewHandler();
        } else if (TextUtils.equals(str, "updateLynxView")) {
            c0jq4Invoke = new UpdateLynxViewHandler();
        } else {
            c0jq4Invoke = WebBridgeFlavor.invoke(str);
        }
        BdpAppContext bdpAppContext2 = this.mAppContext;
        WebViewManager.IRender iRender = this.mRender;
        if (c0jq4Invoke != null) {
            if (bdpAppContext2 != null && iRender != null) {
                String strApply = c0jq4Invoke.apply(bdpAppContext2, str, iRender, str2, i, jCurrentTimeMillis);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "#invoke result=", strApply);
                }
                if (!TextUtils.isEmpty(strApply)) {
                    ApiInvokeEventHelper apiInvokeEventHelper = ApiInvokeEventHelper.INSTANCE;
                    JSONObject jSONObjectBuild = new JsonBuilder(strApply).build();
                    Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "JsonBuilder(result).build()");
                    apiInvokeEventHelper.mpApiInvoke(bdpAppContext2, str, false, "webview", jCurrentTimeMillis, 0L, jSONObjectBuild);
                }
                return strApply;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#invoke (return: appContext has not bind) event=");
            sb2.append(str);
            logError(bdpAppContext2, StringBuilderCache.release(sb2));
            return ApiCallbackData.Builder.Companion.createFail(str, "unbound app context", 0).build().toString();
        }
        MiniAppApiInvokeParam miniAppApiInvokeParam = new MiniAppApiInvokeParam((Callable<JSONObject>) new Callable() { // from class: com.tt.miniapp.webbridge.WebBridge$doInvoke$apiInvokeParam$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() throws JSONException {
                String str3;
                String str4;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("webViewId", this.baseWebView.webviewId);
                    PageRouteParams routeParams = this.baseWebView.getRouteParams();
                    String str5 = "";
                    if (routeParams == null || (str3 = routeParams.routeId) == null) {
                        str3 = "";
                    }
                    jSONObject.put("routeId", str3);
                    PageRouteParams routeParams2 = this.baseWebView.getRouteParams();
                    if (routeParams2 != null && (str4 = routeParams2.url) != null) {
                        str5 = str4;
                    }
                    jSONObject.put("pageUrl", str5);
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.WebBridge$doInvoke$apiInvokeParam$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        });
        long jNanoTime2 = System.nanoTime();
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.mSendDataToWebRuntime, str, miniAppApiInvokeParam);
        builderCreate.asyncApiConfig(this.mAsyncApiHandleExecutor, new WebBridgeAsyncApiCallbackExecutor(this, str, this.baseWebView, i, jCurrentTimeMillis));
        ApiInvokeInfo apiInvokeInfoBuild = builderCreate.build();
        ApiInvokeResult apiInvokeResultHandleApiInvoke = this.mSApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
        if (!apiInvokeResultHandleApiInvoke.isHandle()) {
            IApiRuntime iApiRuntime = this.mApiRuntime;
            if (bdpAppContext2 != null && iApiRuntime != null) {
                apiInvokeResultHandleApiInvoke = iApiRuntime.handleApiInvoke(apiInvokeInfoBuild);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#invoke (return: appContext has not bind) event=");
                sb3.append(str);
                logError(bdpAppContext2, StringBuilderCache.release(sb3));
                return ApiCallbackData.Builder.Companion.createFail(str, "unbound app context", 0).build().toString();
            }
        }
        if (apiInvokeResultHandleApiInvoke.isHandle()) {
            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
            if (syncApiCallbackData == null) {
                long jNanoTime3 = System.nanoTime();
                if (bdpAppContext2 != null) {
                    ApiInvokeDurMetric apiInvokeDurMetric = ApiInvokeDurMetric.INSTANCE;
                    AtomicLong webAsyncApiParseParamDur = apiInvokeDurMetric.getWebAsyncApiParseParamDur(bdpAppContext2);
                    if (webAsyncApiParseParamDur != null) {
                        webAsyncApiParseParamDur.getAndAdd(jNanoTime2 - jNanoTime);
                    }
                    AtomicLong webAsyncApiHandleDur = apiInvokeDurMetric.getWebAsyncApiHandleDur(bdpAppContext2);
                    if (webAsyncApiHandleDur != null) {
                        webAsyncApiHandleDur.getAndAdd(jNanoTime3 - jNanoTime2);
                    }
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "#invoke ApiService handle asyncEvent:", str);
                }
                return CharacterUtils.empty();
            }
            String string = syncApiCallbackData.toString();
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.TAG, "#invoke ApiService handle syncEvent:", str, "result:", string);
            }
            ApiInvokeEventHelper apiInvokeEventHelper2 = ApiInvokeEventHelper.INSTANCE;
            BdpAppContext bdpAppContext3 = this.mAppContext;
            boolean zIsAsync = apiInvokeInfoBuild.isAsync();
            long backFgTs = apiInvokeInfoBuild.getBackFgTs();
            JSONObject jSONObjectBuild2 = new JsonBuilder(string).build();
            Intrinsics.checkNotNullExpressionValue(jSONObjectBuild2, "JsonBuilder(resultString).build()");
            apiInvokeEventHelper2.mpApiInvoke(bdpAppContext3, str, zIsAsync, "webview", jCurrentTimeMillis, backFgTs, jSONObjectBuild2);
            return string;
        }
        return ApiCallbackData.Builder.Companion.createFail(str, "api is not exist", 0).build().toString();
    }
}
