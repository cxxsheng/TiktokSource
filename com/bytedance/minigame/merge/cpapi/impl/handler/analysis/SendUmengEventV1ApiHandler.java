package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSendUmengEventV1ApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SendUmengEventV1ApiHandler extends AbsSendUmengEventV1ApiHandler {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendUmengEventV1ApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "SendUmengEventV1ApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSendUmengEventV1ApiHandler
    public void handleApi(AbsSendUmengEventV1ApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        EventReportService eventReportService = (EventReportService) getContext().getService(EventReportService.class);
        Long l = paramParser.value;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.value");
        long jLongValue = l.longValue();
        Long l2 = paramParser.ext_value;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.ext_value");
        long jLongValue2 = l2.longValue();
        JSONObject jSONObject = paramParser.ext_json;
        BdpLogger.d(this.TAG, "tag", paramParser.tag, "label", paramParser.label, "value", Long.valueOf(jLongValue), "ext_value", Long.valueOf(jLongValue2), "ext_json", jSONObject);
        String str = paramParser.tag;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.tag");
        String str2 = paramParser.label;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.label");
        eventReportService.sendLogV1("umeng", str, str2, jLongValue, jLongValue2, jSONObject);
        callbackOk();
    }
}
