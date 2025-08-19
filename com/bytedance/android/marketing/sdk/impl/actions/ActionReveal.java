package com.bytedance.android.marketing.sdk.impl.actions;

import X.AbstractC2339191Gag;
import X.C2339241Gal;
import X.InterfaceC618620O8b;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ActionReveal extends AbstractC2339191Gag {
    @Override // X.AbstractC2339191Gag
    public final String LIZ() {
        return "ecom.marketing.reveal";
    }

    @Override // X.AbstractC2339191Gag
    public final void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LIZJ(map, callback);
        if (map != null) {
            IECHostALogService iECHostALogService = C2339241Gal.LIZ;
            String str = this.LIZ;
            String str2 = this.LIZIZ;
            String str3 = this.LIZJ;
            long j = this.LJFF;
            C2339241Gal.LIZLLL("[REVEAL]");
            C2339241Gal.LIZJ(j, str, str2, str3);
            new MarketingServiceImplV2();
            MarketingServiceImplV2.LJIIIIZZ(this.LIZJ, this.LIZ, this.LIZIZ, true, new ALambdaS898S0100000_14(callback, 232));
        }
    }
}
