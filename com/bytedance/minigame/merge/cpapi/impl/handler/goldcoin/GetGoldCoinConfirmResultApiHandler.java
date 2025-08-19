package com.bytedance.minigame.merge.cpapi.impl.handler.goldcoin;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetGoldCoinConfirmResultApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public final class GetGoldCoinConfirmResultApiHandler extends AbsGetGoldCoinConfirmResultApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGoldCoinConfirmResultApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetGoldCoinConfirmResultApiHandler
    public void handleApi(AbsGetGoldCoinConfirmResultApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        GoldCoinService goldCoinService = (GoldCoinService) getContext().getService(GoldCoinService.class);
        JSONArray jSONArray = paramParser.popBoxList;
        Long l = paramParser.goldCoinNum;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.goldCoinNum");
        goldCoinService.requestGoldCoinPayConfirmResult(jSONArray, l.longValue(), new GoldCoinDialogCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.goldcoin.GetGoldCoinConfirmResultApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback
            public void onComplete() {
                GetGoldCoinConfirmResultApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback
            public void onError(int i) {
                if (i != 0) {
                    if (i != 1) {
                        GetGoldCoinConfirmResultApiHandler.this.callbackUnknownError("getGoldCoinConfirmResult");
                        return;
                    } else {
                        GetGoldCoinConfirmResultApiHandler.this.callbackLastOperateNotComplete();
                        return;
                    }
                }
                GetGoldCoinConfirmResultApiHandler.this.callbackUserCancel();
            }
        });
    }
}
