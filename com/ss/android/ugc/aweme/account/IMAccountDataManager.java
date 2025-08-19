package com.ss.android.ugc.aweme.account;

import X.C0FQE;
import X.InterfaceC19388710mY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class IMAccountDataManager implements InterfaceC19388710mY {
    public static SubscriptionMessageRepo a;
    public static final Lazy b;
    public static final CompositeDisposable c;

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new IMAccountDataManager());
        LIZ();
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(120));
        c = new CompositeDisposable();
    }

    public static void LIZ() {
        boolean zIsLogin = PlatformAbility.LIZIZ.getAccount().isLogin();
        IMLog.i("IMAccountDataManager", "init processor with login state:" + zIsLogin);
        if (!zIsLogin) {
            return;
        }
        try {
            SubscriptionMessageRepo subscriptionMessageRepo = new SubscriptionMessageRepo();
            a = subscriptionMessageRepo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subs_mesage_box_cache_");
            sb.append(C0FQE.LIZ());
            subscriptionMessageRepo.LIZ = Keva.getRepo(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ima35", "inalcom26", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static void LIZJ(Disposable disposable) {
        if (disposable == null) {
            return;
        }
        c.add(disposable);
    }

    public static void LIZIZ(int i) {
        IMLog.i("IMAccountDataManager", "onDestroy source:" + i);
        c.clear();
        if (a != null) {
            SubscriptionMessageManager.a.getClass();
            SubscriptionMessageManager.c = 0L;
            SubscriptionMessageManager.d = false;
            QmiHandler.removeCallbacksAndMessages2(SubscriptionMessageManager.b, null);
        }
        a = null;
        Lazy lazy = b;
        synchronized (lazy.getValue()) {
            Iterator it = ((LinkedList) lazy.getValue()).iterator();
            while (it.hasNext()) {
                try {
                    ((Function0) it.next()).invoke();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.ima35", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog.e("logout callback failed", th);
                }
            }
            ((LinkedList) b.getValue()).clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x002e, B:11:0x0038, B:13:0x0042, B:14:0x0046, B:15:0x004e), top: B:21:0x0001 }] */
    @Override // X.InterfaceC19388710mY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAccountResult(int r4, boolean r5, int r6, com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r2 = "IMAccountDataManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "onAccountResult:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L56
            r1.append(r4)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = ", success:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L56
            r1.append(r5)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L56
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)     // Catch: java.lang.Throwable -> L56
            if (r5 != 0) goto L22
            monitor-exit(r3)
            return
        L22:
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ     // Catch: java.lang.Throwable -> L56
            X.0vPb r0 = r1.getAccount()     // Catch: java.lang.Throwable -> L56
            r0.LJIJI()     // Catch: java.lang.Throwable -> L56
            r0 = 1
            if (r4 == r0) goto L4e
            X.0vPb r0 = r1.getAccount()     // Catch: java.lang.Throwable -> L56
            r0.LJIIJ()     // Catch: java.lang.Throwable -> L56
            r0 = 2
            if (r4 == r0) goto L4e
            X.0vPb r0 = r1.getAccount()     // Catch: java.lang.Throwable -> L56
            r0.LJIILLIIL()     // Catch: java.lang.Throwable -> L56
            r0 = 3
            if (r4 != r0) goto L46
            LIZIZ(r4)     // Catch: java.lang.Throwable -> L56
            goto L54
        L46:
            X.0vPb r0 = r1.getAccount()     // Catch: java.lang.Throwable -> L56
            r0.LJIJ()     // Catch: java.lang.Throwable -> L56
            goto L54
        L4e:
            LIZIZ(r4)     // Catch: java.lang.Throwable -> L56
            LIZ()     // Catch: java.lang.Throwable -> L56
        L54:
            monitor-exit(r3)
            return
        L56:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.IMAccountDataManager.onAccountResult(int, boolean, int, com.ss.android.ugc.aweme.profile.model.User):void");
    }
}
