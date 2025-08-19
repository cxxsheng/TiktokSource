package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import X.AbstractC2300791Euw;
import X.C2300801Eux;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class SendRealtimeLogApiHandler extends AbstractC2300791Euw {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendRealtimeLogApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2300791Euw
    public void handleApi(C2300801Eux paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (paramParser.LIZ == null) {
            callbackInvalidParam("logs");
            return;
        }
        CpLogService cpLogService = (CpLogService) getContext().getService(CpLogService.class);
        JSONArray jSONArray = paramParser.LIZ;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.logs");
        cpLogService.sendRealtimeLog(jSONArray, new ALambdaS986S0100000_50(this, 6));
    }
}
