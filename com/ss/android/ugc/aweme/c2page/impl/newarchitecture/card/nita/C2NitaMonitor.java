package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.nita;

import X.C1259950imc;
import X.C1BEE;
import X.C1BEF;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.INitaView;
import com.ss.android.ugc.aweme.c2feed.api.NitaMonitorExt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class C2NitaMonitor implements NitaMonitorExt {
    public static C2NitaMonitor LIZIZ() {
        return new C2NitaMonitor();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.api.NitaMonitorExt
    public final void LIZ(long j, Object nitaView, boolean z, boolean z2, Context context) {
        Intrinsics.checkNotNullParameter(nitaView, "nitaView");
        Intrinsics.checkNotNullParameter(context, "context");
        if (nitaView instanceof INitaView) {
            if ((nitaView instanceof C1BEE) || (nitaView instanceof C1BEF)) {
                boolean z3 = C1259950imc.LJJIIZI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("useful ");
                sb.append(((AbsNitaView) nitaView).viewTag());
                sb.append(' ');
                sb.append(j);
                sb.append("(ms) [cached: ");
                sb.append(z2);
                sb.append("] [locked: ");
                sb.append(z);
                sb.append("] [bootFinish: ");
                sb.append(z3 ? 1 : 0);
                sb.append(']');
                StringBuilderCache.release(sb);
            }
        }
    }
}
