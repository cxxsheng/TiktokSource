package com.ss.android.ugc.aweme.mute.mutebusiness.manager;

import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class MuteFunctionSwitchManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(328));

    public static boolean LIZ() {
        String curUserId;
        IAccountUserService iAccountUserService = (IAccountUserService) LIZ.getValue();
        if (iAccountUserService == null || (curUserId = iAccountUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        if (MuteStoreUtils.LIZIZ(curUserId) == 1) {
            return true;
        }
        return false;
    }
}
