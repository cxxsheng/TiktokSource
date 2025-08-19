package com.bytedance.bdp.app.interactgame.biz.api;

import X.AbstractC1796410wjs;
import X.C1796400wjr;
import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CreateLiveInteractButtonApiHandler extends AbstractC1796410wjs {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateLiveInteractButtonApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1796410wjs
    public final void LIZ(C1796400wjr paramParser, ApiInvokeInfo apiInvokeInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str3 = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.type");
        String upperCase = str3.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        LiveInteractButton.TYPE typeValueOf = LiveInteractButton.TYPE.valueOf(upperCase);
        if (typeValueOf == LiveInteractButton.TYPE.TEXT && ((str2 = paramParser.LIZJ) == null || str2.length() == 0)) {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "text"));
        } else if (typeValueOf == LiveInteractButton.TYPE.IMAGE && ((str = paramParser.LIZLLL) == null || str.length() == 0)) {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "image"));
        } else {
            BdpPool.runOnMain(new ALambdaS560S0200000_35(this, paramParser, 13));
        }
    }
}
