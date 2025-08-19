package com.ss.android.ugc.aweme.miniapp.ad;

import com.bytedance.android.ad.sdk.init.BDASdkRuntimeInitConfig;
import com.bytedance.android.ad.sdk.init.BDASdkRuntimeInitializer;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdHostMonitorDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdHostUIDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdLocalTestDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdLocationDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdMiniAppDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdNetworkDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdPermissionDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdRouterDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdTeenModeDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdThreadExecutorDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdUserDepend;
import com.ss.android.ugc.aweme.ad.runtime.depend.BDASdkAdWebViewDepend;
import com.tt.miniapp.util.ProcessUtils;

/* loaded from: classes50.dex */
public final class MiniAppBDASdkRuntimeInitHelper {
    public static final MiniAppBDASdkRuntimeInitHelper INSTANCE = new MiniAppBDASdkRuntimeInitHelper();

    public final void ensureInit() {
        BDASdkRuntimeInitializer bDASdkRuntimeInitializer = BDASdkRuntimeInitializer.INSTANCE;
        if (bDASdkRuntimeInitializer.getInitialized().get() || !ProcessUtils.isBdpProcess()) {
            return;
        }
        BDASdkRuntimeInitConfig bDASdkRuntimeInitConfig = new BDASdkRuntimeInitConfig(new MiniAppAdSdkAppContextDepend());
        bDASdkRuntimeInitConfig.setAdNetworkDepend(new BDASdkAdNetworkDepend());
        bDASdkRuntimeInitConfig.setAdEventDepend(new MiniAppAdSdkAdEventDepend());
        bDASdkRuntimeInitConfig.setAdTrackerDepend(new MiniAppAdSdkAdTrackerDepend());
        bDASdkRuntimeInitConfig.setAppLogDepend(new MiniAppAdSdkAppLogDepend());
        bDASdkRuntimeInitConfig.setAdLocationDepend(new BDASdkAdLocationDepend());
        bDASdkRuntimeInitConfig.setAdPermissionDepend(new BDASdkAdPermissionDepend());
        bDASdkRuntimeInitConfig.setAdThreadExecutorDepend(new BDASdkAdThreadExecutorDepend());
        bDASdkRuntimeInitConfig.setAdWebViewDepend(new BDASdkAdWebViewDepend());
        bDASdkRuntimeInitConfig.setAdRouterDepend(new BDASdkAdRouterDepend());
        bDASdkRuntimeInitConfig.setAdUserDepend(new BDASdkAdUserDepend());
        bDASdkRuntimeInitConfig.setAdHostMonitorDepend(new BDASdkAdHostMonitorDepend());
        bDASdkRuntimeInitConfig.setAdHostUIDepend(new BDASdkAdHostUIDepend());
        bDASdkRuntimeInitConfig.setAdMiniAppDepend(new BDASdkAdMiniAppDepend());
        bDASdkRuntimeInitConfig.setAdLocalTestDepend(new BDASdkAdLocalTestDepend());
        bDASdkRuntimeInitConfig.setAdTeenModeDepend(new BDASdkAdTeenModeDepend());
        bDASdkRuntimeInitializer.init(bDASdkRuntimeInitConfig);
    }
}
