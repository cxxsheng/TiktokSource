package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.monitor.DomReadyInfo;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.settings.data.MiniAppSettingsCache;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ReportTimeLineHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpPool.executeQuickly(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ReportTimeLineHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ReportTimeLineHandler.this.doAct();
            }
        });
        return "";
    }

    private boolean isFirstPage() {
        Object obj = this.mRender;
        if (obj instanceof NativeNestWebView) {
            return "appLaunch".equals(((NativeNestWebViewLoadBase) obj).getOpenType());
        }
        return false;
    }

    public void doAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            String strOptString = jSONObject.optString("phase");
            if ("DOMReady".equalsIgnoreCase(strOptString)) {
                long jOptLong = jSONObject.optLong("timestamp", -1L);
                if (BdpTrace.ENABLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Receive DOMReady offsetMs:");
                    sb.append(System.currentTimeMillis() - jOptLong);
                    BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
                }
                ((PageTimeline) getAppContext().getService(PageTimeline.class)).fp(this.mRender.getRouteId(), jOptLong, null);
                WebViewManager.IRender iRender = this.mRender;
                if (iRender instanceof NativeNestWebView) {
                    if (iRender.getPage() != null) {
                        AppbrandViewWindowBase host = this.mRender.getPage().getHost();
                        if (host != null) {
                            host.setPageIsOnDOMReady(true);
                        }
                        String pagePath = this.mRender.getPage().getPagePath();
                        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onDOMReady(pagePath);
                        ((PreloadManager) getAppContext().getService(PreloadManager.class)).prepareSubPagePreloadTask(this.mRender.getWebViewId(), this.mRender.getPage());
                        if (jOptLong > 0) {
                            LaunchScheduler launchScheduler = (LaunchScheduler) getAppContext().getService(LaunchScheduler.class);
                            if (pagePath == null) {
                                pagePath = "";
                            }
                            launchScheduler.setFirstPageDomReadyTimestamp(jOptLong, pagePath);
                        }
                    }
                    ((NativeNestWebView) this.mRender).onDOMReady(new DomReadyInfo(SystemClock.elapsedRealtime()));
                    ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).webViewDOMReady(((NativeNestWebView) this.mRender).getWebViewId(), ((NativeNestWebView) this.mRender).getPageUrl());
                }
                ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().removeLoadingViewByExp();
                if (BdpEnvVarUtils.isInjectOpt()) {
                    ((LaunchTaskOptService) getAppContext().getService(LaunchTaskOptService.class)).delayTask("releaseSettingsCache", new Function0<Unit>() { // from class: com.tt.miniapp.webbridge.sync.ReportTimeLineHandler.2
                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            MiniAppSettingsCache.release();
                            return null;
                        }
                    });
                }
                ((PreloadManager) getAppContext().getService(PreloadManager.class)).preloadCanvasEngine();
                callbackOk();
                return;
            }
            if ("snapshot_DOMReady".equalsIgnoreCase(strOptString)) {
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("Receive snapshot_DOMReady", null);
                }
                callbackOk();
                return;
            }
            if ("fcp".equalsIgnoreCase(strOptString)) {
                long jOptLong2 = jSONObject.optLong("timestamp");
                if (BdpTrace.ENABLE) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Receive fcp offsetMs:");
                    sb2.append(System.currentTimeMillis() - jOptLong2);
                    BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
                }
                ((PageTimeline) getAppContext().getService(PageTimeline.class)).fcp(this.mRender.getRouteId(), jOptLong2);
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onFirstContentfulPaint(jOptLong2 - System.currentTimeMillis(), isFirstPage());
                callbackOk();
                return;
            }
            if ("lcp".equalsIgnoreCase(strOptString)) {
                long jOptLong3 = jSONObject.optLong("timestamp");
                String strOptString2 = jSONObject.optString("triggerScene");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraParams");
                if (BdpTrace.ENABLE) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Receive lcp offsetMs:");
                    sb3.append(System.currentTimeMillis() - jOptLong3);
                    BdpTrace.appendTrace(StringBuilderCache.release(sb3), null);
                }
                ((PageTimeline) getAppContext().getService(PageTimeline.class)).lcp(this.mRender.getRouteId(), jOptLong3, strOptString2, jSONObjectOptJSONObject);
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onLargestContentfulPaint(jOptLong3, isFirstPage(), strOptString2, jSONObjectOptJSONObject);
                WebViewManager.IRender iRender2 = this.mRender;
                if (iRender2 instanceof NativeNestWebView) {
                    ((NativeNestWebView) iRender2).onLargestContentfulPaint(jOptLong3);
                }
                ((PreloadManager) getAppContext().getService(PreloadManager.class)).executeSubPagePreloadTask(this.mRender.getWebViewId());
                callbackOk();
                return;
            }
            if ("fid".equalsIgnoreCase(strOptString)) {
                long jOptLong4 = jSONObject.optLong("duration");
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("Receive fid", null);
                }
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onWebFirstInputDelay(jOptLong4, isFirstPage());
                callbackOk();
                return;
            }
            if ("tbt".equalsIgnoreCase(strOptString)) {
                long jOptLong5 = jSONObject.optLong("duration");
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("Receive tbt", null);
                }
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onWebTotalBlockTime(jOptLong5, isFirstPage());
                callbackOk();
                return;
            }
            if ("tti".equalsIgnoreCase(strOptString)) {
                long jOptLong6 = jSONObject.optLong("timestamp");
                if (BdpTrace.ENABLE) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Receive tti offsetMs:");
                    sb4.append(System.currentTimeMillis() - jOptLong6);
                    BdpTrace.appendTrace(StringBuilderCache.release(sb4), null);
                }
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).onWebTimeToInteractive(jOptLong6, isFirstPage());
                callbackOk();
                return;
            }
            callbackFail(ApiCallResultHelper.generateIllegalParamExtraInfo("phase"), 99, "D");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rep12", "doact1", "java/lang/Exception", ProfileManager.VERSION);
            getAppContext().getLog().e("ReportTimeLineHandler", "#onAct (catch error)", e);
            buildNativeException(e);
        }
    }

    public static LinkedList<TracePoint> popTraceList(String str, JSONObject jSONObject, String str2) {
        try {
            "DOMReady".equalsIgnoreCase(jSONObject.optString("phase"));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rep12", "popTraceList", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
