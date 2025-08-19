package com.bytedance.android.livesdk.revenue.service.largefont;

import X.AbstractC1487150oh4;
import X.InterfaceC1487170oh6;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class RevLargeFontService extends AbstractC1487150oh4<IHostContext> implements InterfaceC1487170oh6 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public RevLargeFontService() {
        super(AFLambdaS328S0000000_30.get$arr$(452));
    }

    @Override // X.InterfaceC1487170oh6
    public final boolean isLargeFontMode() {
        HostLargeFontParam hostLargeFontModeParams;
        IHostContext iHostContextLJIIIZ = LJIIIZ();
        if (iHostContextLJIIIZ != null && (hostLargeFontModeParams = iHostContextLJIIIZ.getHostLargeFontModeParams()) != null) {
            return hostLargeFontModeParams.isLargeFontMode();
        }
        return false;
    }
}
