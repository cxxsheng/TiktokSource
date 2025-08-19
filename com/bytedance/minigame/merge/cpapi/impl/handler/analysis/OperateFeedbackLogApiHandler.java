package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import X.AbstractC1801700wsP;
import X.C1801690wsO;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class OperateFeedbackLogApiHandler extends AbstractC1801700wsP {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateFeedbackLogApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1801700wsP
    public void handleApi(C1801690wsO paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.LIZIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -1354792126) {
            if (iHashCode == 3526536 && str.equals("send")) {
                if (paramParser.LIZLLL == null) {
                    callbackInvalidParam("logs");
                    return;
                }
                CpLogService cpLogService = (CpLogService) getContext().getService(CpLogService.class);
                JSONArray jSONArray = paramParser.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.logs");
                cpLogService.saveFeedbackLog(jSONArray, new ALambdaS972S0100000_35(this, 30));
                return;
            }
        } else if (str.equals("config")) {
            callbackOk();
            return;
        }
        callbackInvalidParam("type");
    }
}
