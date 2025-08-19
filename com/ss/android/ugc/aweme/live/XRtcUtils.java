package com.ss.android.ugc.aweme.live;

import X.C0WHL;
import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public final class XRtcUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(214));

    public static boolean LIZ() {
        String str;
        Lazy lazy = LIZ;
        ILiveHostOuterService iLiveHostOuterService = (ILiveHostOuterService) lazy.getValue();
        if (iLiveHostOuterService != null && iLiveHostOuterService.LJJLI()) {
            ILiveHostOuterService iLiveHostOuterService2 = (ILiveHostOuterService) lazy.getValue();
            if (iLiveHostOuterService2 != null && iLiveHostOuterService2.LIZLLL()) {
                str = "正在一起看，请稍后再试";
            } else {
                str = "通话中不能看直播";
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                new C0WHL(topActivity).LIZJ(0, str, 1000, 17);
            }
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        String str;
        Lazy lazy = LIZ;
        ILiveHostOuterService iLiveHostOuterService = (ILiveHostOuterService) lazy.getValue();
        if (iLiveHostOuterService != null && iLiveHostOuterService.LJJLI()) {
            ILiveHostOuterService iLiveHostOuterService2 = (ILiveHostOuterService) lazy.getValue();
            if (iLiveHostOuterService2 != null && iLiveHostOuterService2.LIZLLL()) {
                str = "正在一起看，请稍后再试";
            } else {
                str = "通话中不能看直播，请稍后再试";
            }
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                new C0WHL(validTopActivity).LIZJ(0, str, 1000, 17);
            }
            return true;
        }
        return false;
    }
}
