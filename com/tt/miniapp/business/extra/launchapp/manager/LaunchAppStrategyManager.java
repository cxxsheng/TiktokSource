package com.tt.miniapp.business.extra.launchapp.manager;

import X.C1809170x4S;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppConstant$ActionWhenNotInstall;
import com.tt.miniapp.business.extra.launchapp.strategy.BaseStrategy;
import com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy;
import com.tt.miniapp.business.extra.launchapp.strategy.LaunchOrJumpMarketStrategy;
import com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy;
import com.tt.miniapp.util.ToolUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LaunchAppStrategyManager {
    public static final Companion Companion = new Companion();
    public final BdpAppContext baseAppContext;

    public static final class Companion {
    }

    public interface ResultCallback {
        void onResult(ResultType resultType, String str);
    }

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
        SYSTEM_AUTH_DENY,
        NATIVE_ERROR
    }

    public LaunchAppStrategyManager(BdpAppContext baseAppContext) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        this.baseAppContext = baseAppContext;
    }

    private final BaseStrategy getStrategyByInstallStatus(C1809170x4S c1809170x4S) {
        int appInstallStateCompat = ToolUtils.getAppInstallStateCompat(this.baseAppContext.getApplicationContext(), c1809170x4S.LIZ, c1809170x4S.LJII);
        if (appInstallStateCompat != 1) {
            if (appInstallStateCompat != 2) {
                if (appInstallStateCompat != 3) {
                    DebugUtil.logOrThrow("LaunchAppStrategyManager", "get install status error");
                    return new LaunchAppStrategy(this.baseAppContext, c1809170x4S, false);
                }
                if (c1809170x4S.LIZLLL == LaunchAppConstant$ActionWhenNotInstall.JUMP_MARKET) {
                    return new LaunchOrJumpMarketStrategy(this.baseAppContext, c1809170x4S, false);
                }
                LaunchAppStrategy launchAppStrategy = new LaunchAppStrategy(this.baseAppContext, c1809170x4S, false);
                launchAppStrategy.combine(new ObtainAppStrategy(launchAppStrategy.getAppContext(), c1809170x4S, false));
                return launchAppStrategy;
            }
            if (c1809170x4S.LIZLLL == LaunchAppConstant$ActionWhenNotInstall.DOWNLOAD) {
                return new ObtainAppStrategy(this.baseAppContext, c1809170x4S, false);
            }
            return new LaunchOrJumpMarketStrategy(this.baseAppContext, c1809170x4S, false);
        }
        if (c1809170x4S.LIZLLL == LaunchAppConstant$ActionWhenNotInstall.JUMP_MARKET) {
            return new LaunchOrJumpMarketStrategy(this.baseAppContext, c1809170x4S, true);
        }
        return new LaunchAppStrategy(this.baseAppContext, c1809170x4S, true);
    }

    public final void launchApp(C1809170x4S param, ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        getStrategyByInstallStatus(param).action(resultCallback);
    }
}
