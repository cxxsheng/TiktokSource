package com.ss.android.ugc.aweme.miniapp.entrance;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes30.dex */
public final class MiniAppPlugin extends MiniAppPluginController {
    public static final MiniAppPlugin INSTANCE = new MiniAppPlugin();

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController
    public final String LIZIZ() {
        return "MiniAppPlugin";
    }

    public MiniAppPlugin() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController
    public final String LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "com.ss.android.ugc.aweme.miniapp";
        }
        return (String) callScope.getCallResult().value;
    }
}
