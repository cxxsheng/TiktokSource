package com.bytedance.android.ug.legacy.userdialog;

import X.C1110100esv;
import X.C1110110esw;
import X.C842503Au;
import Y.AConsumerS89S0100000_1;
import com.bytedance.android.ug.legacy.api.IUserPopupStrategyService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UserPopupStrategyImpl implements IUserPopupStrategyService {
    public static volatile UserPopupStrategyImpl LIZ;

    public static UserPopupStrategyImpl LIZJ() {
        if (LIZ == null) {
            synchronized (UserPopupStrategyImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserPopupStrategyImpl();
                }
            }
        }
        return LIZ;
    }

    public static IUserPopupStrategyService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserPopupStrategyService.class, false);
        if (serviceFromMap != null) {
            return (IUserPopupStrategyService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.bytedance.android.ug.legacy.api.IUserPopupStrategyService
    public final void init() {
        int i = C842503Au.LIZ;
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(AFLambdaS383S0000000_25.get$arr$(198), 41));
        RouteMonitor.LJJJJLL().LJJJJL(C1110100esv.a);
    }

    @Override // com.bytedance.android.ug.legacy.api.IUserPopupStrategyService
    public final boolean LIZ(String popupStrategyId) {
        Intrinsics.checkNotNullParameter(popupStrategyId, "popupStrategyId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needMutePopupForNewUser() called with: popupStrategyId = ");
        sb.append(popupStrategyId);
        CrashlyticsWrapper.log(4, "UserPopupStrategyImpl", StringBuilderCache.release(sb));
        return C1110110esw.LIZ(popupStrategyId);
    }
}
