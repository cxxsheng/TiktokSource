package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C1IEQ;
import android.app.Application;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.launcher.config.InitQuotaTaskHelper;
import com.ss.android.ugc.quota.IBDNetworkTagConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BDNetworkTagConfigImpl implements IBDNetworkTagConfig {
    public static BDNetworkTagConfigImpl LIZIZ() {
        return new BDNetworkTagConfigImpl();
    }

    @Override // com.ss.android.ugc.quota.IBDNetworkTagConfig
    public final C1IEQ LIZ() {
        return new C1IEQ() { // from class: X.02gP
            @Override // X.C1IEQ
            public final void LIZJ() {
            }

            @Override // X.C1IEQ
            public final boolean LIZIZ() {
                Boolean boolIsFirstInstallAndFirstLaunch = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch();
                Intrinsics.checkNotNullExpressionValue(boolIsFirstInstallAndFirstLaunch, "isFirstInstallAndFirstLaunch(...)");
                return boolIsFirstInstallAndFirstLaunch.booleanValue();
            }

            @Override // X.C1IEQ
            public final boolean enable() {
                if (ABManager.getInstance().getBooleanValue(true, "enable_request_tag", 31744, true)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1IEQ
            public final void LIZ(int i) {
                InitQuotaTaskHelper.LIZ.compareAndSet(false, true);
                InitQuotaTaskHelper.LIZ(i);
            }
        };
    }

    @Override // com.ss.android.ugc.quota.IBDNetworkTagConfig
    public final Application getApplication() {
        return ApplicationHolder.getApplication();
    }
}
