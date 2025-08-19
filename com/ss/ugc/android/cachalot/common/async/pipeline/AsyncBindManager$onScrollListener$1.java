package com.ss.ugc.android.cachalot.common.async.pipeline;

import X.C1218570hhs;
import X.C2295431EmI;
import X.InterfaceC2295661Emf;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.StickyLayoutHelper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onScrollListener$1;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.async.AsyncUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS91S0100100_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class AsyncBindManager$onScrollListener$1 extends RecyclerView.OnScrollListener {
    public final Map<Integer, Long> a = new LinkedHashMap();
    public final /* synthetic */ AsyncBindManager<T> b;

    public AsyncBindManager$onScrollListener$1(AsyncBindManager<T> asyncBindManager) {
        this.b = asyncBindManager;
    }

    public final void LLJJIJIL(int i) {
        C2295431EmI c2295431EmILIZJ = this.b.LJIIIIZZ.LIZJ(i);
        if (c2295431EmILIZJ != null && c2295431EmILIZJ.LJIIIZ.get() && !c2295431EmILIZJ.LJIIJ.get()) {
            Object obj = c2295431EmILIZJ.LJFF;
            if (obj instanceof InterfaceC2295661Emf) {
                ((InterfaceC2295661Emf) obj).LLLLLIL();
            }
            c2295431EmILIZJ.LJIIJ.set(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(final RecyclerView recyclerView, final int i) {
        Integer numPoll;
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (!AsyncUtils.LIZIZ(recyclerView)) {
            return;
        }
        this.b.LJIJ = i;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.put(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis));
        if (this.b.LIZ() && i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJ();
            }
        }
        final Queue<Integer> queueOnScrollStateChanged = this.b.LJI.onScrollStateChanged(recyclerView, i);
        if (queueOnScrollStateChanged != null) {
            final AsyncBindManager<T> asyncBindManager = this.b;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onScrollListener$1$onScrollStateChanged$1$task$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int i2;
                    if ((!queueOnScrollStateChanged.isEmpty()) && (i2 = asyncBindManager.LJIJ) == i) {
                        long j = jCurrentTimeMillis;
                        Long l = (Long) ((LinkedHashMap) this.a).get(Integer.valueOf(i2));
                        if (l != null && j == l.longValue()) {
                            AsyncBindManager<T> asyncBindManager2 = asyncBindManager;
                            asyncBindManager2.LJIJI = null;
                            asyncBindManager2.LJIIIIZZ.LIZIZ(queueOnScrollStateChanged);
                            final AsyncBindManager<T> asyncBindManager3 = asyncBindManager;
                            Queue<Integer> queue = queueOnScrollStateChanged;
                            final int i3 = i;
                            final long j2 = jCurrentTimeMillis;
                            final AsyncBindManager$onScrollListener$1 asyncBindManager$onScrollListener$1 = this;
                            SerialPreloader serialPreloader = new SerialPreloader(asyncBindManager3, queue, new Function0<Boolean>() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onScrollListener$1$onScrollStateChanged$1$task$1$preloader$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
                                @Override // kotlin.jvm.functions.Function0
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                                    /*
                                        r5 = this;
                                        com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager<T> r1 = r2
                                        boolean r0 = r1.LJIIJJI
                                        if (r0 == 0) goto L2e
                                        int r2 = r1.LJIJ
                                        int r0 = r3
                                        if (r2 != r0) goto L2e
                                        long r3 = r4
                                        com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onScrollListener$1 r0 = r6
                                        java.util.Map<java.lang.Integer, java.lang.Long> r1 = r0.a
                                        java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                                        java.lang.Object r0 = r1.get(r0)
                                        java.lang.Long r0 = (java.lang.Long) r0
                                        if (r0 == 0) goto L2e
                                        long r1 = r0.longValue()
                                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                        if (r0 != 0) goto L2e
                                        r0 = 1
                                    L29:
                                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                        return r0
                                    L2e:
                                        r0 = 0
                                        goto L29
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onScrollListener$1$onScrollStateChanged$1$task$1$preloader$1.invoke():java.lang.Object");
                                }
                            }, false, Trigger.SCROLL_STOP, false, new ALambdaS574S0200000_49((AsyncBindManager) asyncBindManager, recyclerView, (RecyclerView) 27), 40);
                            serialPreloader.LIZ();
                            asyncBindManager.LJIJJ.add(serialPreloader);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            long jLIZJ = asyncBindManager.LJI.LIZJ();
            if (jLIZJ > 0) {
                MapModeKtxKt.runOnUiThread(this, jLIZJ, function0);
            } else {
                function0.invoke();
            }
        }
        AsyncBindManager<T> asyncBindManager2 = this.b;
        if (asyncBindManager2.LJIIJJI && asyncBindManager2.LIZ.LIZ.getEnableCachePreBindOnIdle() && this.b.LIZJ()) {
            AsyncBindManager<T> asyncBindManager3 = this.b;
            Queue<Integer> queueOnScrollStateChanged2 = asyncBindManager3.LJI.onScrollStateChanged(recyclerView, asyncBindManager3.LJIJ);
            if (queueOnScrollStateChanged2 != null && (numPoll = queueOnScrollStateChanged2.poll()) != null) {
                LLJJIJIL(numPoll.intValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(final RecyclerView recyclerView, final int i, final int i2) {
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!AsyncUtils.LIZIZ(recyclerView)) {
            return;
        }
        if (this.b.LIZ() && this.b.LJIJ != 0 && i2 > 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                int i3 = this.b.LJIILL;
                C1218570hhs c1218570hhs = cachalotLayoutManager.g;
                if (i3 > 0) {
                    if (c1218570hhs.LJ != i3) {
                        List<LayoutHelper> layoutHelpers = c1218570hhs.LIZ.getLayoutHelpers();
                        Intrinsics.checkNotNullExpressionValue(layoutHelpers, "getLayoutHelpers(...)");
                        if ((layoutHelpers instanceof Collection) && layoutHelpers.isEmpty()) {
                            c1218570hhs.LJ = i3;
                        } else {
                            Iterator<T> it = layoutHelpers.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof StickyLayoutHelper) {
                                    break;
                                }
                            }
                            c1218570hhs.LJ = i3;
                        }
                    }
                } else {
                    c1218570hhs.getClass();
                }
            }
        }
        Queue queueLIZ = this.b.LJI.LIZ(recyclerView, i2);
        if (queueLIZ != null) {
            AsyncBindManager<T> asyncBindManager = this.b;
            if (true ^ queueLIZ.isEmpty()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                asyncBindManager.LJIJI = Long.valueOf(jCurrentTimeMillis);
                SerialPreloader serialPreloader = new SerialPreloader(asyncBindManager, queueLIZ, new ALambdaS91S0100100_49(asyncBindManager, (AsyncBindManager<Object>) jCurrentTimeMillis, 2), true, Trigger.SCROLL, asyncBindManager.LJI.LJ(), null, 64);
                serialPreloader.LIZ();
                asyncBindManager.LJIJJ.add(serialPreloader);
            }
        }
        if (this.b.LIZ.LIZ.getEnableCachePreBindOnScroll()) {
            final AsyncBindManager<T> asyncBindManager2 = this.b;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable(asyncBindManager2, recyclerView, i, i2, this) { // from class: X.1Ema
                public CallbackRunnable _d_p;
                public final /* synthetic */ AsyncBindManager<T> a;
                public final /* synthetic */ RecyclerView b;
                public final /* synthetic */ int c;
                public final /* synthetic */ AsyncBindManager$onScrollListener$1 d;

                {
                    this.c = i2;
                    this.d = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numLIZIZ;
                    AsyncBindManager<T> asyncBindManager3 = this.a;
                    if (asyncBindManager3.LJIIJJI && (numLIZIZ = asyncBindManager3.LJI.LIZIZ(this.b, this.c)) != null) {
                        this.d.LLJJIJIL(numLIZIZ.intValue());
                    }
                }
            });
        }
    }
}
