package com.tt.miniapp.annie;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JscCoreService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AnnieMessengingService extends ContextService<BdpAppContext> {
    public final BdpAppContext context;

    public final BdpAppContext getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieMessengingService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void publishPageEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("eventName", eventName);
            jSONObject.putOpt("params", params);
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendOnPageEvent(jSONObject);
            ((com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService) BdpManager.getInst().getService(com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(getAppContext(), "onPageEvent", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ann.ann53", "pubpage", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
