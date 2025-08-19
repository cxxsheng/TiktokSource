package com.ss.android.ugc.aweme.impl;

import X.C0H7U;
import X.C0H9R;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.impl.downgrade.OptimizePushProcessImpl;
import com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("push_process_background")
/* loaded from: classes3.dex */
public final class PushProcessLaunchImp implements IPushProcessLaunch {
    public static boolean LIZLLL;
    public static final PushProcessLaunchImp LIZ = new PushProcessLaunchImp();
    public static long LIZIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(223));
    public static final List<Runnable> LJ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public final void enableIntercept() {
        LIZLLL = true;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public final long launchTime() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public final void tryStartMainProcessListener() {
        if (!C0H7U.LIZLLL(AppContextManager.INSTANCE.getApplicationContext())) {
            C0H9R.LIZ();
        }
    }

    public static void LIZIZ() {
        C0H7U.LJ = true;
        ArrayList arrayList = new ArrayList();
        synchronized (LIZ) {
            if (LIZIZ == -1) {
                LIZIZ = SystemClock.uptimeMillis();
            }
            List<Runnable> list = LJ;
            arrayList.addAll(list);
            ((ArrayList) list).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) it.next();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static boolean LIZJ(Context context, Runnable runnable) {
        synchronized (LIZ) {
            if (C0H7U.LIZLLL(context)) {
                return false;
            }
            ((ArrayList) LJ).add(runnable);
            OptimizePushProcessImpl.LIZ();
            OutMechanismAB outMechanismAB = OutMechanismAB.LIZ;
            OutMechanismAB.LIZ();
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public final boolean isIntercept(Context context, final Intent intent) {
        if (LIZLLL && LIZ(context, intent)) {
            return LIZJ(context, new Runnable() { // from class: X.01zV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(AppContextManager.INSTANCE.getApplicationContext(), intent);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.PushProcessLaunchImp$isIntercept$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r23, android.content.Intent r24) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.impl.PushProcessLaunchImp.LIZ(android.content.Context, android.content.Intent):boolean");
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public final boolean isIntercept(Context context, final Intent intent, final ServiceConnection connection, final int i) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (LIZLLL && LIZ(context, intent)) {
            return LIZJ(context, new Runnable() { // from class: X.0H9a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Intent intent2 = intent;
                        Intrinsics.checkNotNull(intent2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent2, connection, i);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.PushProcessLaunchImp$isIntercept$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        if (StringsKt__StringsKt.contains$default((CharSequence) AppContextManager.INSTANCE.getChannel(), (CharSequence) "gray", false, 2, (Object) null)) {
                            throw th;
                        }
                    }
                }
            });
        }
        return false;
    }
}
