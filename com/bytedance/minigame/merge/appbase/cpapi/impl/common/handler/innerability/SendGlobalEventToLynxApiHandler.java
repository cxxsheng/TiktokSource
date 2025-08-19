package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability;

import X.C1C10;
import X.C1C11;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SendGlobalEventToLynxApiHandler extends C1C11 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendGlobalEventToLynxApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C1C11
    public void handleApi(C1C10 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!(paramParser.LIZJ instanceof JSONObject)) {
            callbackInternalError("param 'data' type error");
            return;
        }
        BdpPool.postIOQuickly(new ALambdaS572S0200000_47(this, paramParser, 22));
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        String str = paramParser.LIZIZ;
        JSONObject jSONObject = (JSONObject) paramParser.LIZJ;
        Boolean bool = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.inMainProcess");
        bdpAwemeService.sendPageEvent(str, jSONObject, bool.booleanValue());
        callbackOk();
    }
}
