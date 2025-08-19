package com.bytedance.salamander.adapter;

import X.C471200ITb;
import X.InterfaceC471220ITd;
import Y.ARunnableS347S0100000_11;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes4.dex */
public final class SLThread {
    public static final Companion LIZ = new Companion();

    public static final class Companion {
        public boolean inMainThread() {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                return true;
            }
            return false;
        }

        public void runOnMainThread(Function1<? super Boolean, ? extends Object> workload, double d) {
            Intrinsics.checkNotNullParameter(workload, "workload");
            Companion companion = SLThread.LIZ;
            C471200ITb c471200ITb = C471200ITb.LIZJ;
            companion.runOnThread(d, C471200ITb.LIZJ, workload);
        }

        public void runOnThread(double d, C471200ITb queue, Function1 workload) {
            InterfaceC471220ITd interfaceC471220ITd;
            Intrinsics.checkNotNullParameter(workload, "workload");
            Intrinsics.checkNotNullParameter(queue, "queue");
            Object obj = queue.LIZIZ;
            if ((obj instanceof InterfaceC471220ITd) && (interfaceC471220ITd = (InterfaceC471220ITd) obj) != null) {
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((long) (d * 1000), 0L);
                ARunnableS347S0100000_11 aRunnableS347S0100000_11 = new ARunnableS347S0100000_11(workload, 52);
                if (jCoerceAtLeast > 0) {
                    interfaceC471220ITd.LIZ(aRunnableS347S0100000_11, jCoerceAtLeast);
                    return;
                } else {
                    interfaceC471220ITd.LIZIZ(aRunnableS347S0100000_11);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Queue.ref must be Handler for ");
            sb.append(queue.LIZ);
            System.out.println((Object) StringBuilderCache.release(sb));
        }
    }
}
