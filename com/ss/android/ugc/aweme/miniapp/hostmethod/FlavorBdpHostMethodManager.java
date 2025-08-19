package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes30.dex */
public final class FlavorBdpHostMethodManager {
    public static final FlavorBdpHostMethodManager INSTANCE = new FlavorBdpHostMethodManager();

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public final void registerHostMethod() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            INSTANCE.getClass();
            BdpHostMethodManager.getInstance().registerHostMethod(new LiveOpenApiMethod());
            BdpHostMethodManager.getInstance().registerHostMethod(new OpenExplainCardSettingDialogMethod());
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
