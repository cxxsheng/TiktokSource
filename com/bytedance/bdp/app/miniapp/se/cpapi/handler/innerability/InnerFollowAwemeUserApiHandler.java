package com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability;

import X.AbstractC1803130wui;
import X.C1803140wuj;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.AwemeUserRequester;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class InnerFollowAwemeUserApiHandler extends AbstractC1803130wui {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerFollowAwemeUserApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1803130wui
    public final void LIZ(C1803140wuj paramParser, ApiInvokeInfo apiInvokeInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isSupportAwemeAuthAbility()) {
            callbackFeatureNotSupport();
            return;
        }
        String str3 = paramParser.LIZIZ;
        if ((str3 == null || StringsKt__StringsKt.isBlank(str3)) && (((str = paramParser.LIZJ) == null || StringsKt__StringsKt.isBlank(str)) && ((str2 = paramParser.LIZLLL) == null || StringsKt__StringsKt.isBlank(str2)))) {
            callbackData(AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "awemeId"));
            return;
        }
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new AwemeUserRequester(context).LIZIZ(paramParser.LIZLLL, paramParser.LIZIZ, paramParser.LIZJ, new ALambdaS508S0200000_35(paramParser, this, 14), new ALambdaS866S0100000_35(this, 104), new ALambdaS919S0100000_35(this, 97));
    }
}
