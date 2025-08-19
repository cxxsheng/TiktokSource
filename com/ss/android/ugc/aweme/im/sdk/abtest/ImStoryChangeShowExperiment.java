package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1723450uqC;
import X.C1748690vUu;
import X.C1754140vdh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_exchange_image")
/* loaded from: classes29.dex */
public final class ImStoryChangeShowExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(588));

    public static boolean LIZ(String str, int i) {
        String strLJIJ = null;
        if ((i & 1) != 0) {
            str = null;
        }
        Lazy lazy = LIZ;
        if (Intrinsics.areEqual(lazy.getValue(), ProfileManager.VERSION) || Intrinsics.areEqual(lazy.getValue(), "2")) {
            if (C1748690vUu.LIZ(str)) {
                strLJIJ = ConversationExtKt.LJIJ(C1723450uqC.LIZ().LJII(str));
            }
            if (!Intrinsics.areEqual(C1754140vdh.LIZ("exchange_image_reverse_receiver", strLJIJ), Boolean.TRUE)) {
                return true;
            }
            IMLog.i("other in exchange reverse");
        }
        return false;
    }
}
