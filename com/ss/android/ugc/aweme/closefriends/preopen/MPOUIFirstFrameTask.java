package com.ss.android.ugc.aweme.closefriends.preopen;

import X.C1404240mXL;
import X.InterfaceC1404990mYY;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MPOUIFirstFrameTask implements InterfaceC1404990mYY {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(337));

    @Override // X.InterfaceC1404990mYY
    public final void LIZ(MomentFeedPageParam params) {
        INowPerformanceService nowPerformanceService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowPerformanceService = iCloseFriendsExternalService.getNowPerformanceService()) != null) {
            nowPerformanceService.onEnterForUIFirstFrame(params.getEnterFrom());
        }
    }

    @Override // X.InterfaceC1404990mYY
    public final boolean LIZIZ(MomentFeedPageParam params) {
        INowPerformanceService nowPerformanceService;
        ICloseFriendsExternalService iCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService2 = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService2 != null && (nowPerformanceService = iCloseFriendsExternalService2.getNowPerformanceService()) != null && nowPerformanceService.canOpenCameraBaseCondition() && (iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue()) != null && (nowComponentService = iCloseFriendsExternalService.getNowComponentService()) != null && nowComponentService.LIZIZ() && CloseUtils.LJFF(params.getEnterType()) && !C1404240mXL.LIZ()) {
            return true;
        }
        return false;
    }
}
