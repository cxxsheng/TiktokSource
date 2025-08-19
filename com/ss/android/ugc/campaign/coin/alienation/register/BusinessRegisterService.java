package com.ss.android.ugc.campaign.coin.alienation.register;

import X.C1023403sb;
import X.InterfaceC1033303uC;
import com.ss.android.ugc.campaign.api.coin.alienation.IBusinessOwnerService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class BusinessRegisterService implements IBusinessOwnerService {
    public static volatile BusinessRegisterService LIZ;

    public static BusinessRegisterService LIZ() {
        if (LIZ == null) {
            synchronized (BusinessRegisterService.class) {
                if (LIZ == null) {
                    LIZ = new BusinessRegisterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IBusinessOwnerService
    public final ArrayList<InterfaceC1033303uC> ownerRegisterList() {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        ArrayList<InterfaceC1033303uC> arrayList = C1023403sb.LIZ;
        return C1023403sb.LIZ;
    }
}
