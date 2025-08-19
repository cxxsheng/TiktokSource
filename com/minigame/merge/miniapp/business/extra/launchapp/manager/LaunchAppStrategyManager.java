package com.minigame.merge.miniapp.business.extra.launchapp.manager;

import X.C484670Iso;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchAppStrategyManager {
    public final BdpAppContext LIZ;

    /* loaded from: classes30.dex */
    public enum ResultType {
        LAUNCH_OK,
        LAUNCH_FAIL,
        USER_CANCEL,
        NEED_UPDATE,
        NOT_INSTALL,
        DOWNLOAD_OK,
        DOWNLOAD_FAIL,
        INSTALL_FINISH,
        EXCEPTION_OCCURRED,
        SYSTEM_AUTH_DENY
    }

    public LaunchAppStrategyManager(C484670Iso baseAppContext) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        this.LIZ = baseAppContext;
    }
}
