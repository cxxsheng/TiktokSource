package com.bytedance.ies.ugc.timemanager;

import X.C21399018i1;
import X.C21399118i2;
import X.C21399218i3;
import X.InterfaceC21399418i5;
import X.InterfaceC21399518i6;
import android.content.Context;
import android.os.SystemClock;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TimeManager {
    public static final TimeManager INSTANCE = new TimeManager();
    public static C21399018i1 LIZ;

    public final long getCurrentTime() {
        long jLongValue;
        C21399018i1 c21399018i1 = LIZ;
        if (c21399018i1 != null) {
            synchronized (c21399018i1) {
                if (c21399018i1.LJI) {
                    return c21399018i1.LIZIZ();
                }
                int i = c21399018i1.LJFF;
                if (i != 1) {
                    if (i != 2) {
                        jLongValue = c21399018i1.LIZIZ();
                    } else {
                        jLongValue = System.currentTimeMillis();
                    }
                } else {
                    jLongValue = ((Number) c21399018i1.LIZIZ.getValue(c21399018i1, C21399018i1.LJIIIIZZ[1])).longValue() + System.currentTimeMillis();
                }
                return jLongValue;
            }
        }
        return 0L;
    }

    public final synchronized void LIZ(Context context) {
        if (LIZ == null) {
            LIZ = new C21399018i1(context);
        }
    }

    public static void LIZIZ(long j, long j2) {
        C21399018i1 c21399018i1 = LIZ;
        if (c21399018i1 != null) {
            synchronized (c21399018i1) {
                if (j > 0 && j2 > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j3 = jElapsedRealtime - j2;
                    long j4 = 10000;
                    if (j3 <= j4 && j3 > 0) {
                        long j5 = j + (j3 / 2);
                        long j6 = j5 - jElapsedRealtime;
                        if (c21399018i1.LIZ() == 0 || Math.abs(j6 - c21399018i1.LIZ()) > j4) {
                            c21399018i1.LIZ.setValue(c21399018i1, C21399018i1.LJIIIIZZ[0], Long.valueOf(j6));
                            C21399218i3 c21399218i3 = c21399018i1.LIZJ;
                            if (c21399218i3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mIStorageApi");
                            }
                            c21399218i3.LIZ.edit().putLong("last_server_time", j5).apply();
                            C21399218i3 c21399218i32 = c21399018i1.LIZJ;
                            if (c21399218i32 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mIStorageApi");
                            }
                            c21399218i32.LIZ.edit().putLong("time_interval", j6).apply();
                        }
                        if (j5 > 0 && !c21399018i1.LJ) {
                            Iterator<InterfaceC21399418i5> it = c21399018i1.LJII.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ();
                            }
                            c21399018i1.LJ = true;
                        }
                        C21399118i2 c21399118i2 = c21399018i1.LIZLLL;
                        c21399118i2.LIZIZ = j5;
                        long j7 = c21399118i2.LIZJ;
                        c21399118i2.LIZJ = j6;
                        long j8 = j6 - j7;
                        if (j7 > 0 && j8 > c21399118i2.LIZ) {
                            Iterator<InterfaceC21399518i6> it2 = c21399118i2.LIZLLL.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZ();
                            }
                        }
                    }
                }
            }
        }
    }
}
