package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog;
import com.tt.miniapp.stability.IndicatorsManager;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SystemLogHandler extends C0JQ4 {
    private String actOpt() {
        final String str = this.mArgs;
        if (!TextUtils.isEmpty(str)) {
            BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0JPC
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$actOpt$0(str);
                }
            });
        }
        return CharacterUtils.empty();
    }

    @Override // X.C0JQ4
    public String act() {
        if (BdpApiOptAb.isApiCostOpt()) {
            return actOpt();
        }
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            String strOptString = jSONObject.optString("tag");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            handlePerformanceData(jSONObjectOptJSONObject);
            ((EventReportService) getAppContext().getService(EventReportService.class)).reportEvent(strOptString, jSONObjectOptJSONObject);
            IndicatorsManager.INSTANCE.handleVideoException(getAppContext(), strOptString, jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.sys26", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SystemLogHandler", Log.getStackTraceString(e));
        }
        return CharacterUtils.empty();
    }

    private void handlePerformanceData(final JSONObject jSONObject) {
        final String strOptString = jSONObject.optString("speed_value_type");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.webbridge.sync.SystemLogHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.equals(strOptString, "firstRenderTime")) {
                    ((MiniAppPerformanceDialog) SystemLogHandler.this.getAppContext().getService(MiniAppPerformanceDialog.class)).saveRenderTime(jSONObject.optLong("total_duration"));
                } else {
                    if (!TextUtils.equals(strOptString, "reRenderTime")) {
                        return;
                    }
                    ((MiniAppPerformanceDialog) SystemLogHandler.this.getAppContext().getService(MiniAppPerformanceDialog.class)).saveReRenderTime(jSONObject.optLong("total_duration"));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$actOpt$0(String str) {
        JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str);
        JSONObject jSONObjectOptJSONObject = jSONObjectSafeToJsonObj.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        BdpAppContext appContext = getAppContext();
        String strOptString = jSONObjectOptJSONObject.optString("speed_value_type");
        if ("firstRenderTime".equals(strOptString)) {
            ((MiniAppPerformanceDialog) appContext.getService(MiniAppPerformanceDialog.class)).saveRenderTime(jSONObjectOptJSONObject.optLong("total_duration"));
        } else if ("reRenderTime".equals(strOptString)) {
            ((MiniAppPerformanceDialog) appContext.getService(MiniAppPerformanceDialog.class)).saveReRenderTime(jSONObjectOptJSONObject.optLong("total_duration"));
        }
        String strOptString2 = jSONObjectSafeToJsonObj.optString("tag");
        ((EventReportService) appContext.getService(EventReportService.class)).reportEvent(strOptString2, jSONObjectOptJSONObject);
        IndicatorsManager.INSTANCE.handleVideoException(appContext, strOptString2, jSONObjectOptJSONObject);
    }
}
