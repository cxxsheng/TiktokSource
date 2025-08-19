package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ReportPageTimeLineHandler extends C0JQ4 {
    public int mPageId;

    @Override // X.C0JQ4
    public String act() {
        BdpPool.executeQuickly(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ReportPageTimeLineHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ReportPageTimeLineHandler.this.doAct();
            }
        });
        return "";
    }

    public void doAct() {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(this.mArgs).optJSONArray("points");
            if (jSONArrayOptJSONArray != null) {
                ((PageTimeline) getAppContext().getService(PageTimeline.class)).feRouteEvent(this.mRender.getRouteId(), jSONArrayOptJSONArray);
            }
            callbackOk();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rep82", "doact1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("PageTimeLineHandler", e);
            invokeHandler(buildNativeException(e));
        }
    }

    public ReportPageTimeLineHandler(int i) {
        this.mPageId = i;
    }
}
