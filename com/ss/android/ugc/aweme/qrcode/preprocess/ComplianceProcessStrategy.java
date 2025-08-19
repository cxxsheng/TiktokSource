package com.ss.android.ugc.aweme.qrcode.preprocess;

import X.AbstractC2360531HLs;
import X.C20714915uy;
import X.C2077007y9;
import X.C2360451HLk;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ComplianceProcessStrategy extends AbstractC2360531HLs {
    public final String LIZ = "ComplianceProcessStrategy";

    @Override // X.C1HM1
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2360531HLs
    public final void LIZIZ(C20714915uy data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.parentalService().isParentalQRCode(data.LIZ)) {
            C2360451HLk.LIZIZ.getClass();
            C2360451HLk.LJ.LIZJ("Compliance检查不满足");
            C2077007y9.LIZ(0L, AFLambdaS300S0000000_4.get$arr$(851));
            data.LJFF = true;
            data.LJ = "ComplianceProcessStrategy";
        }
    }
}
