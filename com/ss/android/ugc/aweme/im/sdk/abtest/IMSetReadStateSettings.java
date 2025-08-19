package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1754050vdY;
import X.C405100Fnl;
import X.C505170Jkm;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_set_read_state_settings")
/* loaded from: classes5.dex */
public final class IMSetReadStateSettings {

    @Group(isDefault = true)
    public static final C505170Jkm LIZ = new C505170Jkm(100, 5, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 1000, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(231));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(230));
    public static volatile boolean LIZLLL;

    public static C505170Jkm LIZ() {
        C505170Jkm c505170Jkm = (C505170Jkm) LIZIZ.getValue();
        if (c505170Jkm == null) {
            return LIZ;
        }
        return c505170Jkm;
    }

    public static C405100Fnl LIZIZ() {
        return (C405100Fnl) LIZJ.getValue();
    }

    public static int LIZJ() {
        C405100Fnl c405100FnlLIZIZ = LIZIZ();
        c405100FnlLIZIZ.getClass();
        if (System.currentTimeMillis() > c405100FnlLIZIZ.LIZIZ) {
            return C1754050vdY.LJ().LIZ.getInt("read_switch_status", 0);
        }
        return LIZIZ().LIZ;
    }

    public static void LIZLLL(int i, long j) {
        long jCurrentTimeMillis;
        boolean z;
        if (j == -1) {
            jCurrentTimeMillis = System.currentTimeMillis() + LIZ().LIZLLL();
        } else {
            jCurrentTimeMillis = j;
        }
        if (!LIZLLL) {
            if (LIZIZ().LIZ != i) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL = z;
        }
        LIZIZ().LIZ = i;
        C1754050vdY.LJ().LIZ.storeInt("read_switch_status", i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update switch ");
        sb.append(i);
        sb.append(' ');
        sb.append(j);
        sb.append(' ');
        sb.append(jCurrentTimeMillis);
        IMLog.i(StringBuilderCache.release(sb));
        LIZIZ().LIZIZ = jCurrentTimeMillis;
    }
}
