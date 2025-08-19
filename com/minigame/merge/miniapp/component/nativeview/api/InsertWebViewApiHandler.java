package com.minigame.merge.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertHTMLWebViewApiHandler;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InsertWebViewApiHandler extends AbsInsertHTMLWebViewApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertWebViewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertHTMLWebViewApiHandler
    public final void handleApi(AbsInsertHTMLWebViewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS285S0300000_11(this, paramParser, apiInvokeInfo, 28));
    }
}
