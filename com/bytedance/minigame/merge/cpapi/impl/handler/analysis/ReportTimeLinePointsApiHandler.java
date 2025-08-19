package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportTimelinePointsApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReportTimeLinePointsApiHandler extends AbsReportTimelinePointsApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportTimeLinePointsApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportTimelinePointsApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportTimelinePointsApiHandler.ParamParser r11, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r12) {
        /*
            r10 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r10.getContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService> r0 = com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService r3 = (com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService) r3
            java.lang.String r2 = r11.points
            java.lang.String r0 = "paramParser.points"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Integer r0 = r11.is_collect
            if (r0 == 0) goto L34
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L34
        L28:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L36
            if (r1 != 0) goto L3b
            r10.callbackPointsIsInvalid()
            return
        L34:
            r1 = 0
            goto L28
        L36:
            r3.sendPointsDirectly(r2)
            if (r1 == 0) goto L3e
        L3b:
            r3.sendJsEndCollectPoints()
        L3e:
            java.lang.String r4 = "verify_time"
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = android.os.SystemClock.elapsedRealtime()
            r9 = 0
            r3.addPoint(r4, r5, r7, r9)
            r10.callbackOk()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportTimeLinePointsApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportTimelinePointsApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
