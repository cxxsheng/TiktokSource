package com.ss.android.ugc.aweme.c2page.impl.trait.collector;

import X.C03P1;
import X.C03P2;
import X.C03P3;
import X.C03P4;
import X.C03P5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2FeedTraitCollector {
    public final C03P5 LIZ;
    public final C03P1 LIZIZ;
    public final C03P4 LIZJ;
    public final C03P3 LIZLLL;
    public final Map<String, Long> LJ;
    public final Lazy LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.03P1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.03P4] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.03P3] */
    public C2FeedTraitCollector() {
        final C03P5 c03p5 = new C03P5();
        this.LIZ = c03p5;
        this.LIZIZ = new C03P2(c03p5) { // from class: X.03P1
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c03p5);
                Intrinsics.checkNotNullParameter(c03p5, "selector");
                this.c = "show_position";
            }
        };
        this.LIZJ = new C03P2(c03p5) { // from class: X.03P4
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c03p5);
                Intrinsics.checkNotNullParameter(c03p5, "selector");
                this.c = "ts_show";
            }
        };
        this.LIZLLL = new C03P2(c03p5) { // from class: X.03P3
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
            public final List<OperatorConfig> LJIIIIZZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("plus", null));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c03p5);
                Intrinsics.checkNotNullParameter(c03p5, "selector");
                this.c = "prev_t";
            }
        };
        this.LJ = new LinkedHashMap();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 110));
    }

    public final void LIZIZ(final String tab, final Aweme aweme) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isLive()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAid());
        sb.append('_');
        sb.append(tab);
        String strRelease = StringBuilderCache.release(sb);
        Long l = (Long) ((LinkedHashMap) this.LJ).get(strRelease);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        this.LJ.remove(strRelease);
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03P0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LJIIIZ(aweme, Long.valueOf(jCurrentTimeMillis), tab);
            }
        });
    }

    public final void LIZ(final String tab, final Aweme aweme, final int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isLive()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String aid = aweme.getAid();
        if (aid != null) {
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Map<String, Long> map = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append('_');
            sb.append(tab);
            map.put(StringBuilderCache.release(sb), lValueOf);
        }
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Oz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LJIIIZ(aweme, Integer.valueOf(i), tab);
                LJIIIZ(aweme, Long.valueOf(jCurrentTimeMillis), tab);
                List<C879003Ov> list = (List) this.a.LJFF.getValue();
                String tab2 = tab;
                Aweme aweme2 = aweme;
                for (C879003Ov c879003Ov : list) {
                    c879003Ov.getClass();
                    Intrinsics.checkNotNullParameter(tab2, "tab");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    c879003Ov.c.LIZJ = aweme2.getAid();
                    c879003Ov.c.LIZIZ = tab2;
                    Object objLIZIZ = c879003Ov.b.LIZIZ(aweme2, tab2);
                    if (objLIZIZ != null) {
                        c879003Ov.a.LIZ(objLIZIZ);
                    }
                }
            }
        });
    }
}
