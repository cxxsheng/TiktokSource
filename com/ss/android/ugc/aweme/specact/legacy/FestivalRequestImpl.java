package com.ss.android.ugc.aweme.specact.legacy;

import X.C1107600eot;
import X.C1108820eqr;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FestivalRequestImpl implements IFestivalRequest {
    public static volatile FestivalRequestImpl LIZ;

    public static FestivalRequestImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (FestivalRequestImpl.class) {
                if (LIZ == null) {
                    LIZ = new FestivalRequestImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest
    public final void LIZ() {
    }

    public static IFestivalRequest LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFestivalRequest.class, false);
        if (serviceFromMap != null) {
            return (IFestivalRequest) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest
    public final void onActivitySettingSucceed(KproActivityResponse response) {
        C1108820eqr c1108820eqrLJJLIIIJLJLI;
        C1107600eot c1107600eotLIZLLL;
        Intrinsics.checkNotNullParameter(response, "response");
        KproActivityResponse currentActivityResponse = KproPopupRequestManager.LIZ().getCurrentActivityResponse();
        if (currentActivityResponse == null || (c1108820eqrLJJLIIIJLJLI = currentActivityResponse.LJJLIIIJLJLI()) == null || (c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI.LIZLLL()) == null || !Intrinsics.areEqual(c1107600eotLIZLLL.LJIJJLI(), Boolean.TRUE)) {
            KproPopupRequestManager.LIZ().onActivitySettingSucceed(response);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest
    public final void LIZIZ(String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
        KproPopupRequestManager.LIZ().doAwemeSettingRequest(z, null, false, z2, true, diversionChannel, diversionType, crossToken, taskType, gdLabel, diversionChannelType, null, z3, false);
    }
}
