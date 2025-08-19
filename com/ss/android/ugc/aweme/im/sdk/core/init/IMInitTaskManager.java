package com.ss.android.ugc.aweme.im.sdk.core.init;

import X.C1754270vdu;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes29.dex */
public final class IMInitTaskManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public static void LIZ() {
        IMLog2.LJIIJ(IMModuleTag.INIT, "start delayFetchIMConfig", null);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            PlatformAbility.LIZIZ.getLegacy().LJIJI();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        IMResourceManager.LIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.core.init.IMInitTaskManager$fetchIMConfig$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, false, null, true);
        C1754270vdu.LIZIZ().fetchConfig();
    }
}
