package com.ss.android.ugc.aweme.pizza_impl.db;

import X.C1789630wYw;
import X.C1789680wZ1;
import X.InterfaceC1789820wZF;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzServiceConfigHelper {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public PzServiceConfigHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 281));
    }

    public final String LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConfigContent, domain(");
        sb.append(domain);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Enter (");
        sb2.append(strRelease);
        sb2.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        try {
            String strLIZ = ((InterfaceC1789820wZF) this.LIZIZ.getValue()).LIZ(domain);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (PzDBMonitorMobAB.LIZ()) {
                PzMobHelper.LIZIZ(0, 0, jCurrentTimeMillis2, strRelease, domain, null, true);
                return strLIZ;
            }
            C1789630wYw.LJI(0, jCurrentTimeMillis2, 0, strRelease, true);
            return strLIZ;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzs", "gconcon2", "java/lang/Throwable", ProfileManager.VERSION);
                i = 1;
                C1789680wZ1.LIZ(strRelease, th);
                C1789630wYw.LIZLLL(th);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(1, 0, jCurrentTimeMillis3, strRelease, domain, null, true);
                    return null;
                }
                C1789630wYw.LJI(1, jCurrentTimeMillis3, 0, strRelease, true);
                return null;
            } catch (Throwable th2) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(i, 0, jCurrentTimeMillis4, strRelease, domain, null, true);
                    throw th2;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis4, 0, strRelease, true);
                throw th2;
            }
        }
    }

    public final String LIZIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConfigHash, domain(");
        sb.append(domain);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Enter (");
        sb2.append(strRelease);
        sb2.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        try {
            String strLIZIZ = ((InterfaceC1789820wZF) this.LIZIZ.getValue()).LIZIZ(domain);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (PzDBMonitorMobAB.LIZ()) {
                PzMobHelper.LIZIZ(0, 0, jCurrentTimeMillis2, strRelease, domain, null, true);
                return strLIZIZ;
            }
            C1789630wYw.LJI(0, jCurrentTimeMillis2, 0, strRelease, true);
            return strLIZIZ;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzs", "gconhas", "java/lang/Throwable", ProfileManager.VERSION);
                i = 1;
                C1789680wZ1.LIZ(strRelease, th);
                C1789630wYw.LIZLLL(th);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(1, 0, jCurrentTimeMillis3, strRelease, domain, null, true);
                    return null;
                }
                C1789630wYw.LJI(1, jCurrentTimeMillis3, 0, strRelease, true);
                return null;
            } catch (Throwable th2) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(i, 0, jCurrentTimeMillis4, strRelease, domain, null, true);
                    throw th2;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis4, 0, strRelease, true);
                throw th2;
            }
        }
    }
}
