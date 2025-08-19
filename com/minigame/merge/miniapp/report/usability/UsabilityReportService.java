package com.minigame.merge.miniapp.report.usability;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UsabilityReportService extends ContextService<BdpAppContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsabilityReportService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void collectAndReportMessages(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String curRouteId = ((GameTimeline) getAppContext().getService(GameTimeline.class)).getCurRouteId();
        if (curRouteId.length() > 0) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("type", type);
            jsonBuilder.put("routeId", curRouteId);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder().put(\"type\"…uteId).build().toString()");
            ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onFrontCollectPoint", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
