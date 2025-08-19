package com.ss.android.ugc.aweme.closefriends.preopen;

import X.InterfaceC1404990mYY;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MPOPreInitVESDKTask implements InterfaceC1404990mYY {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(335));

    @Override // X.InterfaceC1404990mYY
    public final void LIZ(MomentFeedPageParam params) {
        INowPerformanceService nowPerformanceService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowPerformanceService = iCloseFriendsExternalService.getNowPerformanceService()) != null) {
            nowPerformanceService.initVESDK();
        }
    }

    @Override // X.InterfaceC1404990mYY
    public final boolean LIZIZ(MomentFeedPageParam params) {
        INowAbService nowAbService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowAbService = iCloseFriendsExternalService.getNowAbService()) != null && nowAbService.nowPreInitVESDKEnable()) {
            return true;
        }
        return false;
    }
}
