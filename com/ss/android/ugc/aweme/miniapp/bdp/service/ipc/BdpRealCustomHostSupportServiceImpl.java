package com.ss.android.ugc.aweme.miniapp.bdp.service.ipc;

import android.os.Bundle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpRealCustomHostSupportServiceImpl extends BdpCustomHostSupportServiceImpl {
    public final BdpCustomHostSupportServiceImpl c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.DouyinBdpHostSupportServiceImpl] */
    public BdpRealCustomHostSupportServiceImpl() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new DouyinBdpHostSupportServiceImpl();
        }
        this.c = (BdpCustomHostSupportServiceImpl) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void sendAuthorLiveCastingPageChanged(String str, String str2) {
        this.c.sendAuthorLiveCastingPageChanged(str, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastMenuItemClick(String str, String str2, boolean z) {
        this.c.logLiveCastMenuItemClick(str, str2, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastMenuItemShow(String str, String str2, boolean z) {
        this.c.logLiveCastMenuItemShow(str, str2, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastDialogAction(String str, String action, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.c.logLiveCastDialogAction(str, action, z, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void notifyLifecycle(String str, String str2, String str3, int i, Bundle extraParam) {
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        this.c.notifyLifecycle(str, str2, str3, i, extraParam);
    }
}
