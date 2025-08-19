package com.tt.miniapp.debug;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PerformanceService extends ContextService<BdpAppContext> {
    public final PerfMonitor mPerfMonitor;
    public final LinkedHashMap<String, PerformanceTimingObj> mTimingObjMap;

    public void closeDebugMode() {
        this.mPerfMonitor.closeDebugMode();
    }

    public PerformanceEntity getLastPerformanceEntity() {
        return this.mPerfMonitor.getLastPerformanceLog();
    }

    public void openDebugMode() {
        this.mPerfMonitor.openDebugMode();
    }

    public void startPerformanceCollect() {
        this.mPerfMonitor.startMonitor();
    }

    public void stopPerformanceCollect() {
        this.mPerfMonitor.stopMonitor();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mPerfMonitor.release();
        this.mTimingObjMap.clear();
    }

    public void onAppInfoInited() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.runnable(new Runnable() { // from class: com.tt.miniapp.debug.PerformanceService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PerformanceService.this.startPerformanceCollect();
            }
        });
        builder.lifecycleOnlyDestroy(getAppContext());
        builder.start();
    }

    public JSONArray buildPerformanceTimingArray() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.mTimingObjMap) {
            Iterator<PerformanceTimingObj> it = this.mTimingObjMap.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJSON());
            }
        }
        return jSONArray;
    }

    public static class PerformanceTimingObj {
        public Long mEndTime;
        public final String mName;
        public String mPackageName;
        public Long mPackageSize;
        public long mStartTime;

        public JSONObject toJSON() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", this.mName);
                jSONObject.put("startTime", this.mStartTime);
                Long l = this.mEndTime;
                if (l != null) {
                    jSONObject.put("endTime", l);
                }
                if (!TextUtils.isEmpty(this.mPackageName)) {
                    jSONObject.put("packageName", this.mPackageName);
                }
                Long l2 = this.mPackageSize;
                if (l2 != null) {
                    jSONObject.put("packageSize", l2);
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.per57", "tjson", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("PerformanceService", e);
                return null;
            }
        }

        public PerformanceTimingObj setPackageName(String str) {
            this.mPackageName = str;
            return this;
        }

        public PerformanceTimingObj setStartTime(long j) {
            this.mStartTime = j;
            return this;
        }

        public PerformanceTimingObj(String str) {
            this.mName = str;
        }

        public PerformanceTimingObj setEndTime(long j) {
            this.mEndTime = Long.valueOf(j);
            return this;
        }

        public PerformanceTimingObj setPackageSize(long j) {
            this.mPackageSize = Long.valueOf(j);
            return this;
        }
    }

    public void addPerformanceMonitorListener(PerfMonitorListener perfMonitorListener) {
        this.mPerfMonitor.addMonitorListener(perfMonitorListener);
    }

    public void completePageRender(String str) {
        this.mPerfMonitor.completePageRender(str);
    }

    public boolean isHitPerformanceCollectSample(PerfMonitor.MonitorType monitorType) {
        return this.mPerfMonitor.enableCollect(monitorType);
    }

    public void recordDialogShow(PerfDataPacker.DialogShowEntity dialogShowEntity) {
        this.mPerfMonitor.recordDialogShow(dialogShowEntity);
    }

    public void removePerformanceMonitorListener(PerfMonitorListener perfMonitorListener) {
        this.mPerfMonitor.removeMonitorListener(perfMonitorListener);
    }

    public void startPageRender(String str) {
        this.mPerfMonitor.startPageRender(str);
    }

    public void observeWebViewPerformance(WebView webView) {
        if (webView == null) {
            return;
        }
        this.mPerfMonitor.observeWebView(webView);
    }

    public void startLongTaskMonitor(View view) {
        if (view == null) {
            return;
        }
        this.mPerfMonitor.startLongTaskMonitor(view);
    }

    public PerformanceService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mPerfMonitor = new PerfMonitor(getAppContext());
        this.mTimingObjMap = new LinkedHashMap<>();
    }

    public PerformanceTimingObj getOrCreateTimingObj(String str) {
        PerformanceTimingObj performanceTimingObj;
        synchronized (this.mTimingObjMap) {
            performanceTimingObj = this.mTimingObjMap.get(str);
            if (performanceTimingObj == null) {
                performanceTimingObj = new PerformanceTimingObj(str);
                this.mTimingObjMap.put(str, performanceTimingObj);
            }
        }
        return performanceTimingObj;
    }

    public void stopMonitorFps(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PerformanceService", "stop monitor:", Integer.valueOf(i));
        }
        this.mPerfMonitor.stopMonitorFps();
    }

    public void onReceiveWebPerfEntity(WebView webView, JSONObject jSONObject) {
        this.mPerfMonitor.onReceiveWebPerfEntity(webView, jSONObject);
    }

    public void startMonitorFps(int i, PerfMonitor.MonitorScene monitorScene) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PerformanceService", "start monitor:", Integer.valueOf(i), "scene:", monitorScene);
        }
        this.mPerfMonitor.startMonitorFps(Integer.valueOf(i), monitorScene);
    }

    public void stopLongTaskMonitor(View view, long j) {
        if (view == null) {
            return;
        }
        String currentPagePath = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath == null) {
            currentPagePath = "";
        }
        this.mPerfMonitor.stopLongTaskMonitor(view, j, currentPagePath);
    }
}
