package com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal;

import X.C1730050v0q;
import X.C1754270vdu;
import X.C1854230yF8;
import X.C20433714qi;
import X.InterfaceC2247141Cqb;
import Y.ACallableS65S0300000_36;
import Y.AContinuationS316S0200000_36;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UserActiveStatusReporter implements InterfaceC2247141Cqb {
    public C1854230yF8 a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 707));

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
        LIZLLL();
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        LIZ(UserActiveReportScene.FRONT);
    }

    public final UserActiveStatusReporter$heartbeatHandler$2$1 LIZJ() {
        return (UserActiveStatusReporter$heartbeatHandler$2$1) this.b.getValue();
    }

    public UserActiveStatusReporter() {
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
    }

    public final void LIZLLL() {
        if (QmiHandler.hasMessages2(LIZJ(), 1)) {
            QmiHandler.removeMessages2(LIZJ(), 1);
        }
    }

    public final void LIZ(final UserActiveReportScene userActiveReportScene) {
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAndReportUserActive scene=");
        sb.append(userActiveReportScene.getValue());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1854230yF8 c1854230yF8 = this.a;
        if (c1854230yF8 != null && c1854230yF8.LIZJ()) {
            LIZIZ(userActiveReportScene, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter$checkAndReportUserActive$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    if (userActiveReportScene == UserActiveReportScene.LOGIN) {
                        return 1;
                    }
                    return 0;
                }
            });
        }
    }

    public final void LJ(boolean z) {
        long jMax;
        if (QmiHandler.hasMessages2(LIZJ(), 1)) {
            return;
        }
        C1854230yF8 c1854230yF8 = this.a;
        if (c1854230yF8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
            c1854230yF8 = null;
        }
        if (!c1854230yF8.LIZJ()) {
            return;
        }
        if (z) {
            LIZJ().sendEmptyMessage(1);
            jMax = 0;
        } else {
            C1854230yF8 c1854230yF82 = this.a;
            if (c1854230yF82 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
                c1854230yF82 = null;
            }
            jMax = Math.max(c1854230yF82.LIZJ.LJI() * 1000, 60000L);
            LIZJ().sendEmptyMessageDelayed(1, jMax);
        }
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerNextReportInternal rightNow=");
        sb.append(z);
        sb.append(", config=");
        C1854230yF8 c1854230yF83 = this.a;
        if (c1854230yF83 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
            c1854230yF83 = null;
        }
        sb.append(c1854230yF83);
        sb.append(", heartbeatDelay=");
        sb.append(jMax);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LIZIZ(UserActiveReportScene userActiveReportScene, BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
        long jLongValue;
        boolean zIsAppBackground = PlatformAbility.LIZIZ.getApplication().isAppBackground();
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRealReportInternal scene=");
        sb.append(userActiveReportScene.getValue());
        sb.append(", background=");
        sb.append(zIsAppBackground);
        sb.append(", config=");
        C1854230yF8 c1854230yF8 = this.a;
        C1854230yF8 c1854230yF82 = null;
        if (c1854230yF8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
            c1854230yF8 = null;
        }
        sb.append(c1854230yF8);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1854230yF8 c1854230yF83 = this.a;
        if (c1854230yF83 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
            c1854230yF83 = null;
        }
        if (c1854230yF83.LIZJ() && !zIsAppBackground) {
            if (userActiveReportScene == UserActiveReportScene.HEARTBEAT || userActiveReportScene == UserActiveReportScene.FRONT) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = jCurrentTimeMillis + jLongValue;
                C1854230yF8 c1854230yF84 = this.a;
                if (c1854230yF84 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
                } else {
                    c1854230yF82 = c1854230yF84;
                }
                long jMax = Math.max(c1854230yF82.LIZJ.LJI() * 1000, 60000L);
                if (j - UserActiveStatusManager.LJIIL < jMax) {
                    if (QmiHandler.hasMessages2(LIZJ(), 1)) {
                        QmiHandler.removeMessages2(LIZJ(), 1);
                    }
                    long j2 = jMax - (j - UserActiveStatusManager.LJIIL);
                    LIZJ().sendEmptyMessageDelayed(1, j2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doRealReportInternal delay,delayMillis = ");
                    sb2.append(j2);
                    IMLog.i("UserActiveStatusReport", StringBuilderCache.release(sb2));
                    return;
                }
            }
            Task.call(new ACallableS65S0300000_36(bDNetworkTagContextProviderAdapter, this, userActiveReportScene, 2), ImThreadManager.LIZ()).continueWith(new AContinuationS316S0200000_36(this, userActiveReportScene, 3), Task.UI_THREAD_EXECUTOR);
        }
    }
}
