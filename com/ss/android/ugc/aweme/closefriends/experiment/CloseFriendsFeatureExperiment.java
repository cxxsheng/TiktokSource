package com.ss.android.ugc.aweme.closefriends.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("close_friends_feature_enable")
/* loaded from: classes33.dex */
public final class CloseFriendsFeatureExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(137));

    public static boolean LIZ() {
        if (IMFlavorServiceImpl.LIZLLL().LJI() && ABManager.getInstance().getBooleanValue(true, "close_friends_feature_enable", 31744, true) && !MomentService.INSTANCE.LJIIIIZZ()) {
            return true;
        }
        return false;
    }
}
