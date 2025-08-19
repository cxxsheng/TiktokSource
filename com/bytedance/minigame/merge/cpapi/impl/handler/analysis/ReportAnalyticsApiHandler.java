package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAnalyticsApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ReportAnalyticsApiHandler extends AbsReportAnalyticsApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportAnalyticsApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAnalyticsApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAnalyticsApiHandler.ParamParser r10, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r11) {
        /*
            r9 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r2 = r10.event
            java.lang.String r0 = "paramParser.event"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.length()
            r1 = 85
            if (r0 < r1) goto L20
            java.lang.String r0 = "event"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r9.buildParamExceedLengthLimit(r0, r1)
            return r0
        L20:
            org.json.JSONObject r7 = r10.value
            java.lang.String r0 = "paramParser.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
            java.lang.String r0 = "value.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            r1 = 294912(0x48000, float:4.1326E-40)
            if (r0 < r1) goto L42
            java.lang.String r0 = "value"
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = r9.buildParamExceedLengthLimit(r0, r1)
            return r0
        L42:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.bdp.appbase.core.IAppInfo r8 = r1.getAppInfo()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.getContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.event.EventReportService> r0 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.class
            com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.event.EventReportService r4 = (com.bytedance.bdp.appbase.service.protocol.event.EventReportService) r4
            boolean r0 = r8.isInnerApp()
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L8f
            java.lang.Integer r0 = r10.type
            if (r0 == 0) goto L7b
            int r0 = r0.intValue()
            if (r0 != r3) goto L7b
            com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r0 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
            r0.<init>(r2, r7, r3)
            r4.logEvent(r0, r5)
        L75:
            r0 = 0
            com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData r0 = com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler.buildOkResult$default(r9, r0, r3, r0)
            return r0
        L7b:
            java.lang.Integer r0 = r10.type
            if (r0 == 0) goto L8f
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L8f
            com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r0 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
            r0.<init>(r2, r7, r3)
            r4.logEvent(r0, r3)
            goto L75
        L8f:
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r6 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
            r6.<init>(r7)
            java.lang.String r1 = "mp_id"
            java.lang.String r0 = r8.getAppId()
            r6.put(r1, r0)
            java.lang.String r1 = "mp_name"
            java.lang.String r0 = r8.getAppName()
            r6.put(r1, r0)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "micro_game"
            r6.put(r1, r0)
            java.lang.String r0 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.CP_EVENT_KEY_NAME
            r6.put(r0, r2)
            java.lang.String r1 = "app_id"
            java.lang.Integer r0 = r10.appId
            r6.put(r1, r0)
            java.lang.String r1 = "app_name"
            java.lang.String r0 = r10.appName
            r6.put(r1, r0)
            java.lang.String r1 = "app_version"
            java.lang.String r0 = r10.appVersion
            r6.put(r1, r0)
            com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent r2 = new com.bytedance.bdp.appbase.service.protocol.event.EventReportService$ReportEvent
            java.lang.String r1 = com.bytedance.bdp.appbase.service.protocol.event.EventReportService.EVENT_MP_CP_EVENT_LOG
            org.json.JSONObject r0 = r6.toJson()
            r2.<init>(r1, r0, r3)
            r4.logEvent(r2, r5)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAnalyticsApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAnalyticsApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }
}
