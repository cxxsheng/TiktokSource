package com.tt.miniapp.monitor;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTWebviewPerformanceTiming implements IBdpTTWebPerformanceTimingListener {
    public BdpAppContext mAppContext;
    public IBdpTTWebViewExtension mExtension;

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onBodyParsing() {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onCustomTagNotify(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onFirstImagePaint() {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onFirstMeaningfulPaint() {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onIframeLoaded(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onImageTimelineInfo(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onJSError(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onNetFinish() {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onReceivedResponse(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onReceivedSpecialEvent(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onScrollingSmoothnessInfo(String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onDOMContentLoaded() {
        timelineReport("ttwebview_dom_content_loaded");
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onFirstContentfulPaint() {
        if (this.mAppContext == null) {
            return;
        }
        timelineReport("ttwebview_first_contentful_paint");
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener
    public void onFirstScreenPaint() {
        if (this.mAppContext == null) {
            return;
        }
        timelineReport("ttwebview_first_screen_paint");
        ((LaunchScheduler) this.mAppContext.getService(LaunchScheduler.class)).onFirstScreenPaint(0L);
    }

    public void bindAppContext(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public TTWebviewPerformanceTiming(IBdpTTWebViewExtension iBdpTTWebViewExtension) {
        this.mExtension = iBdpTTWebViewExtension;
    }

    private void timelineReport(String str) {
        if (this.mAppContext == null) {
            return;
        }
        final long loadingStatusCode = this.mExtension.getLoadingStatusCode();
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#timelineReport name=");
            sb.append(str);
            sb.append(" status_code=");
            sb.append(loadingStatusCode);
            BdpLogger.d("TTWebviewPerformanceTiming", StringBuilderCache.release(sb));
        }
        ((MpTimeLineReporterService) this.mAppContext.getService(MpTimeLineReporterService.class)).addPoint(str, new Callable<JSONObject>() { // from class: com.tt.miniapp.monitor.TTWebviewPerformanceTiming.1
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("status_code", Long.valueOf(loadingStatusCode));
                return extraBuilder.build();
            }
        });
    }
}
