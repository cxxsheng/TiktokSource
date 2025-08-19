package com.tt.miniapp.webbridge.sync;

import X.AbstractC2300651Eui;
import X.C2300661Euj;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.component.webcomponent.WebComponentService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SetInputKeyboardConfigApiHandler extends AbstractC2300651Eui {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetInputKeyboardConfigApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2300651Eui
    public void handleApi(C2300661Euj paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((WebComponentService) getContext().getService(WebComponentService.class)).updateWebComponentConfig(paramParser.LIZ, paramParser.LIZIZ, paramParser.LIZJ, paramParser.LIZLLL, paramParser.LJ);
        callbackOk();
    }
}
