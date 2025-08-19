package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.C0ME3;
import X.C1229190hz0;
import X.C1229290hzA;
import X.C1230110i0U;
import X.C1B8J;
import X.C1BCM;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class DPPC2FeedMonitorComponent extends C1B8J {
    public boolean b;

    @Override // X.C1B8J
    public final void LJIJ() {
    }

    @Override // X.C1B8J
    public final void LJIL() {
    }

    @Override // X.C1B8J
    public final void onResume() {
    }

    public DPPC2FeedMonitorComponent() {
    }

    public DPPC2FeedMonitorComponent(int i) {
    }

    public final void LJJIIJZLJL(int i) {
        if (!this.b) {
            this.b = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DPP C2Feed CoverComplete ");
            sb.append(i);
            Trace.beginSection(StringBuilderCache.release(sb));
            C1229190hz0 c1229190hz0 = C1229290hzA.LIZ;
            c1229190hz0.LIZ("sc_cover_status", Integer.valueOf(i));
            c1229190hz0.LIZJ(SystemClock.uptimeMillis(), "sc_data_to_cover");
            c1229190hz0.LIZJ(SystemClock.uptimeMillis(), "sc_first_video_show_total");
            c1229190hz0.LJ();
            Trace.endSection();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<Aweme> it = LJIILIIL().getDataContext().iterator();
        while (it.hasNext()) {
            C1BCM.LJJII(it.next(), false);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 143));
    }
}
