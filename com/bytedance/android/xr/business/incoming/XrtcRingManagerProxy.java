package com.bytedance.android.xr.business.incoming;

import X.C1817500xHt;
import com.bytedance.android.xr.business.incoming.RtcRingingStatusManager;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcRingManagerProxy {
    public static final Lazy<XrtcRingManagerProxy> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS334S0000000_36.get$arr$(88));
    public final ConcurrentHashMap<String, SingleRingManager> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, MultiRingManager> LIZIZ = new ConcurrentHashMap<>();

    public final String LIZ(String str) {
        MultiRingManager multiRingManager;
        if (str == null || (multiRingManager = this.LIZIZ.get(str)) == null) {
            return null;
        }
        String str2 = multiRingManager.LJIJJLI;
        if (str2 == null) {
            String str3 = C1817500xHt.LIZ;
            String strLIZIZ = C1817500xHt.LIZIZ("app_top_banner", XrEnvImpl.LIZ.detectCurrentScene(ActivityStack.getValidTopActivity()));
            multiRingManager.LJIJJLI = strLIZIZ;
            return strLIZIZ;
        }
        return str2;
    }

    public final void LIZIZ(String str, boolean z, RtcRingingStatusManager.Status status) {
        RtcRingingStatusManager rtcRingingStatusManager;
        RtcRingingStatusManager rtcRingingStatusManager2;
        Intrinsics.checkNotNullParameter(status, "status");
        if (z) {
            SingleRingManager singleRingManager = this.LIZ.get(str);
            if (singleRingManager != null && (rtcRingingStatusManager2 = singleRingManager.LJIIIIZZ) != null) {
                rtcRingingStatusManager2.LIZ(status);
                return;
            }
            return;
        }
        MultiRingManager multiRingManager = this.LIZIZ.get(str);
        if (multiRingManager == null || (rtcRingingStatusManager = multiRingManager.LJIIIIZZ) == null) {
            return;
        }
        rtcRingingStatusManager.LIZ(status);
    }
}
