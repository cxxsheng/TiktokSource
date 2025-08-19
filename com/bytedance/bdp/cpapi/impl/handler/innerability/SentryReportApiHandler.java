package com.bytedance.bdp.cpapi.impl.handler.innerability;

import X.C1C17;
import X.C1C18;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SentryReportApiHandler extends C1C18 {
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryReportApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "SentryReportApiHandler";
        this.LIZJ = "bdp_openId";
    }

    @Override // X.C1C18
    public final void LIZ(C1C17 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((LaunchTaskOptService) this.LIZ.getService(LaunchTaskOptService.class)).delayTask("sentryReport", new ALambdaS572S0200000_47(this, paramParser, 16));
        callbackOk();
    }
}
