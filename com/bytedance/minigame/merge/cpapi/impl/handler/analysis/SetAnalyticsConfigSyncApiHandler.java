package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetAnalyticsConfigSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SetAnalyticsConfigSyncApiHandler extends AbsSetAnalyticsConfigSyncApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetAnalyticsConfigSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetAnalyticsConfigSyncApiHandler
    public ApiCallbackData handleApi(AbsSetAnalyticsConfigSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (paramParser.mp_user_id != null) {
            EventReportService eventReportService = (EventReportService) getContext().getService(EventReportService.class);
            String str = paramParser.mp_user_id;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.mp_user_id");
            eventReportService.addDeveloperReportCommonParams("mp_user_id", str);
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
