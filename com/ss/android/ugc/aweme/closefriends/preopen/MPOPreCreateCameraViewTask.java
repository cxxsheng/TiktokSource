package com.ss.android.ugc.aweme.closefriends.preopen;

import X.InterfaceC1404990mYY;
import Y.ACallableS438S0100000_52;
import bolts.Task;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MPOPreCreateCameraViewTask implements InterfaceC1404990mYY {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(334));

    @Override // X.InterfaceC1404990mYY
    public final void LIZ(MomentFeedPageParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task.callInBackground(new ACallableS438S0100000_52(this, 2));
    }

    @Override // X.InterfaceC1404990mYY
    public final boolean LIZIZ(MomentFeedPageParam params) {
        INowAbService nowAbService;
        Intrinsics.checkNotNullParameter(params, "params");
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) this.LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowAbService = iCloseFriendsExternalService.getNowAbService()) != null && nowAbService.nowPreCreateViewEnable()) {
            return true;
        }
        return false;
    }
}
