package com.ss.android.ugc.aweme.xbridge.utils;

import X.C1532360prz;
import X.C965530b7k;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.sync.IConfigSyncCallback;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeAuthRecoveryManager;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class AuthRecoveryManager {
    public static Integer LIZIZ;
    public static Long LJFF;
    public static Long LJI;
    public static final AuthRecoveryManager LIZ = new AuthRecoveryManager();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(366));
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    public static void LIZ() {
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            ConfigSyncRequestManager.INSTANCE.registerConfigSyncCallback(new IConfigSyncCallback() { // from class: X.0ps1
                @Override // com.bytedance.ies.abmock.sync.IConfigSyncCallback
                public final void onConfigSync() {
                    C1532360prz c1532360przLIZ = C965530b7k.LIZ();
                    if (c1532360przLIZ != null) {
                        AuthRecoveryManager.LIZ.getClass();
                        AuthRecoveryManager.LIZIZ(c1532360przLIZ, true);
                    }
                }
            });
            C1532360prz c1532360przLIZ = C965530b7k.LIZ();
            if (c1532360przLIZ != null) {
                LIZ.getClass();
                LIZIZ(c1532360przLIZ, false);
            }
            LJI = Long.valueOf(System.currentTimeMillis());
            atomicBoolean.set(true);
            XBridgeAuthRecoveryManager.INSTANCE.setConfigProvider(new XBridgeRecoveryConfigProvider() { // from class: X.0pry
                public static C1532360prz LIZ() {
                    C1532360prz c1532360przLIZ2 = C965530b7k.LIZ();
                    if (c1532360przLIZ2 == null) {
                        return new C1532360prz();
                    }
                    return c1532360przLIZ2;
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final long authRequestInterval() {
                    return LIZ().LIZ();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean enableAuthConfigRequest() {
                    return LIZ().LIZJ();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean enableConfigUpdate() {
                    return LIZ().LIZLLL();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final List<String> getCloseAuthUrls() {
                    return LIZ().LIZIZ();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final int getSettingsVersion() {
                    return LIZ().LJ();
                }

                @Override // com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider
                public final boolean isCloseAllAuth() {
                    return LIZ().LJFF();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1532360prz r4, boolean r5) {
        /*
            java.lang.Integer r0 = com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZIZ
            if (r0 == 0) goto L13
            int r1 = r4.LJ()
            java.lang.Integer r0 = com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r1 <= r0) goto L6c
        L13:
            int r0 = r4.LJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZIZ = r0
            boolean r0 = r4.LIZJ()
            if (r0 == 0) goto L5f
            long r0 = r4.LIZ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L5f
            long r2 = r0.longValue()
            com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager r0 = com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZ
            r0.getClass()
            r0 = 900(0x384, double:4.447E-321)
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LJFF = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZLLL
            java.lang.Object r2 = r0.getValue()
            io.reactivex.Observer r2 = (io.reactivex.Observer) r2
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LJ
            boolean r0 = r1.get()
            if (r0 != 0) goto L5f
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r0 = r0.getAppEnterBackgroundOb()
            r0.subscribe(r2)
            r0 = 1
            r1.set(r0)
        L5f:
            boolean r0 = r4.LIZLLL()
            if (r0 == 0) goto L6c
            if (r5 == 0) goto L6c
            X.0paz<V> r0 = X.CallableC1521820paz.a
            bolts.Task.callInBackground(r0)
        L6c:
            int r0 = r4.LJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZIZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager.LIZIZ(X.0prz, boolean):void");
    }
}
