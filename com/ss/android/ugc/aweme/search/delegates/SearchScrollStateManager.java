package com.ss.android.ugc.aweme.search.delegates;

import X.C868310Xv8;
import X.C868320Xv9;
import X.C868780Xvt;
import X.C885620Yhx;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.android.ugc.aweme.search.components.media.mob.StartAutoPlayMonitorEvent;
import com.ss.android.ugc.aweme.search.mob.VideoPerformanceEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public class SearchScrollStateManager extends a0 {
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final ScrollStateObserver LJFF() {
        C868780Xvt c868780XvtLIZ;
        VideoPerformanceEvent videoPerformanceEvent;
        ScrollStateObserver scrollStateObserverLJI = LJI(false);
        if (scrollStateObserverLJI != null && (c868780XvtLIZ = C868320Xv9.LIZ(LJIIJJI())) != null && (videoPerformanceEvent = c868780XvtLIZ.a) != null) {
            videoPerformanceEvent.LJJIFFI = SystemClock.uptimeMillis();
        }
        return scrollStateObserverLJI;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final ScrollStateObserver LJII() {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String str;
        int iLJIIJJI;
        ScrollStateObserver scrollStateObserverLJII = super.LJII();
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(LJIIJJI())) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("auto_play");
            SearchResultParam value = ((SearchIntermediateViewModel) this.LJIIJJI.getValue()).pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            if (scrollStateObserverLJII != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            startAutoPlayMonitorEvent.LJJI("has_auto_play_item", str);
            if (scrollStateObserverLJII != null) {
                iLJIIJJI = scrollStateObserverLJII.LJIIJJI();
            } else {
                iLJIIJJI = -1;
            }
            startAutoPlayMonitorEvent.LJJJJI(iLJIIJJI);
            startAutoPlayMonitorEvent.LJJI("trigger_auto_play_type", "dispatchSurfaceAvailableEvent");
            startAutoPlayMonitorEvent.post();
        }
        return scrollStateObserverLJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[PHI: r3
      0x0042: PHI (r3v2 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) = 
      (r3v0 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r3v3 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
     binds: [B:13:0x002c, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIIIZ() {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.LJIIL
            java.lang.Object r0 = r0.getValue()
            r0.getClass()
            com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r0 = r5.LIZ
            r4 = 0
            if (r0 == 0) goto L5c
            android.content.Context r0 = r0.getContext()
        L12:
            boolean r0 = X.C1170560gSR.LIZIZ(r0)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r3 = super.LJIIIZ()
            com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r0 = r5.LIZ
            if (r0 == 0) goto L5a
            android.content.Context r0 = r0.getContext()
        L24:
            X.0YVY r2 = X.C0YVZ.LIZ(r0)
            if (r2 == 0) goto L5e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r2.a
            if (r0 == 0) goto L42
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L40
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver
            if (r0 == 0) goto L3f
            r4 = r3
        L3f:
            r3 = r4
        L40:
            if (r2 == 0) goto L5e
        L42:
            java.util.Set<X.0YVa> r0 = r2.b
            java.util.HashSet r0 = (java.util.HashSet) r0
            java.util.Iterator r1 = r0.iterator()
        L4a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r1.next()
            X.0YVa r0 = (X.InterfaceC879390YVa) r0
            r0.LIZ(r5, r3)
            goto L4a
        L5a:
            r0 = r4
            goto L24
        L5c:
            r0 = r4
            goto L12
        L5e:
            return r3
        L5f:
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r0 = super.LJIIIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager.LJIIIZ():com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final ScrollStateObserver LJI(boolean z) {
        C868310Xv8 c868310Xv8LIZ;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        int index;
        String str;
        int iLJIIJJI;
        ScrollStateObserver scrollStateObserverLJI = super.LJI(z);
        if (MonitorSearchAutoPlayEventExperiment.LIZIZ && (c868310Xv8LIZ = C885620Yhx.LIZ(LJIIJJI())) != null && (startAutoPlayMonitorEvent = c868310Xv8LIZ.a) != null) {
            startAutoPlayMonitorEvent.LJJJJJ("auto_play");
            SearchResultParam value = ((SearchIntermediateViewModel) this.LJIIJJI.getValue()).pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            startAutoPlayMonitorEvent.LJJJJJL(index);
            if (scrollStateObserverLJI != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            startAutoPlayMonitorEvent.LJJI("has_auto_play_item", str);
            if (scrollStateObserverLJI != null) {
                iLJIIJJI = scrollStateObserverLJI.LJIIJJI();
            } else {
                iLJIIJJI = -1;
            }
            startAutoPlayMonitorEvent.LJJJJI(iLJIIJJI);
            startAutoPlayMonitorEvent.LJJI("trigger_auto_play_type", "dispatchPlayTargetChangedEvent");
            startAutoPlayMonitorEvent.post();
        }
        return scrollStateObserverLJI;
    }

    public SearchScrollStateManager(RecyclerViewAbstract recyclerViewAbstract, a0.c cVar) {
        super(recyclerViewAbstract, (t) null, cVar);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 934));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 933));
    }

    public SearchScrollStateManager(RecyclerView recyclerView, t tVar, a0.c cVar) {
        super(recyclerView, tVar, cVar);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 934));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 933));
    }
}
