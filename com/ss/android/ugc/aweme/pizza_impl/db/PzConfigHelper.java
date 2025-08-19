package com.ss.android.ugc.aweme.pizza_impl.db;

import X.C1789630wYw;
import X.C1789680wZ1;
import X.InterfaceC1789830wZG;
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
public final class PzConfigHelper {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter (");
        sb.append("getConfigContent");
        sb.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        try {
            String content = ((InterfaceC1789830wZG) this.LIZIZ.getValue()).getContent();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (PzDBMonitorMobAB.LIZ()) {
                PzMobHelper.LIZIZ(0, 0, jCurrentTimeMillis2, "getConfigContent", null, null, true);
                return content;
            }
            C1789630wYw.LJI(0, jCurrentTimeMillis2, 0, "getConfigContent", true);
            return content;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzc", "gconcon2", "java/lang/Throwable", ProfileManager.VERSION);
                i = 1;
                C1789680wZ1.LIZ("getConfigContent", th);
                C1789630wYw.LIZLLL(th);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(1, 0, jCurrentTimeMillis3, "getConfigContent", null, null, true);
                    return null;
                }
                C1789630wYw.LJI(1, jCurrentTimeMillis3, 0, "getConfigContent", true);
                return null;
            } catch (Throwable th2) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(i, 0, jCurrentTimeMillis4, "getConfigContent", null, null, true);
                    throw th2;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis4, 0, "getConfigContent", true);
                throw th2;
            }
        }
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter (");
        sb.append("getConfigHash");
        sb.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        try {
            String hash = ((InterfaceC1789830wZG) this.LIZIZ.getValue()).getHash();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (PzDBMonitorMobAB.LIZ()) {
                PzMobHelper.LIZIZ(0, 0, jCurrentTimeMillis2, "getConfigHash", null, null, true);
                return hash;
            }
            C1789630wYw.LJI(0, jCurrentTimeMillis2, 0, "getConfigHash", true);
            return hash;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzc", "gconhas", "java/lang/Throwable", ProfileManager.VERSION);
                i = 1;
                C1789680wZ1.LIZ("getConfigHash", th);
                C1789630wYw.LIZLLL(th);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(1, 0, jCurrentTimeMillis3, "getConfigHash", null, null, true);
                    return null;
                }
                C1789630wYw.LJI(1, jCurrentTimeMillis3, 0, "getConfigHash", true);
                return null;
            } catch (Throwable th2) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (PzDBMonitorMobAB.LIZ()) {
                    PzMobHelper.LIZIZ(i, 0, jCurrentTimeMillis4, "getConfigHash", null, null, true);
                    throw th2;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis4, 0, "getConfigHash", true);
                throw th2;
            }
        }
    }

    public PzConfigHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 275));
    }
}
