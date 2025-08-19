package com.ss.android.ugc.aweme.closefriends.preopen;

import X.C1404240mXL;
import X.InterfaceC1404990mYY;
import bytekn.foundation.logger.Log;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MPOPreOpenCameraTask implements InterfaceC1404990mYY {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(336));

    @Override // X.InterfaceC1404990mYY
    public final void LIZ(MomentFeedPageParam params) {
        INowPerformanceService nowPerformanceService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowPerformanceService = iCloseFriendsExternalService.getNowPerformanceService()) != null) {
            nowPerformanceService.preOpenCamera();
        }
    }

    @Override // X.InterfaceC1404990mYY
    public final boolean LIZIZ(MomentFeedPageParam params) {
        boolean z;
        INowPerformanceService nowPerformanceService;
        INowCameraComponentService nowComponentService;
        INowAbService nowAbService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowAbService = iCloseFriendsExternalService.getNowAbService()) != null && nowAbService.nowPreOpenCameraEnable()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as nowPreOpenCameraEnable");
            return false;
        }
        ICloseFriendsExternalService iCloseFriendsExternalService2 = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService2 != null && (nowPerformanceService = iCloseFriendsExternalService2.getNowPerformanceService()) != null && nowPerformanceService.canOpenCameraBaseCondition()) {
            ICloseFriendsExternalService iCloseFriendsExternalService3 = (ICloseFriendsExternalService) this.LIZ.getValue();
            if (iCloseFriendsExternalService3 != null && (nowComponentService = iCloseFriendsExternalService3.getNowComponentService()) != null && nowComponentService.LIZIZ()) {
                if (!CloseUtils.LJFF(params.getEnterType())) {
                    Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as isLandingCameraFloor");
                    return false;
                }
                if (!(!Intrinsics.areEqual(Boolean.valueOf(params.getLandingToNotesTab()), Boolean.TRUE))) {
                    Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as isLandingCameraTab");
                    return false;
                }
                if (C1404240mXL.LIZ()) {
                    Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as needShowRebuild");
                    return false;
                }
                Log.INSTANCE.d("MPOPreOpenCameraTask", "success pass check condition");
                return true;
            }
            Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as hasSystemCameraPermission");
            return false;
        }
        Log.INSTANCE.d("MPOPreOpenCameraTask", "not meet condition as canOpenCameraBaseCondition");
        return false;
    }
}
