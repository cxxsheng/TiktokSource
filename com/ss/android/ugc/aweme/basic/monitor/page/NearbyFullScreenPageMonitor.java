package com.ss.android.ugc.aweme.basic.monitor.page;

import X.C871930Y2i;
import X.C928050a9I;
import X.InterfaceC1000940c2r;
import X.InterfaceC999400c0N;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class NearbyFullScreenPageMonitor implements InterfaceC999400c0N {
    public static volatile boolean LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(213));

    @Override // X.InterfaceC999400c0N
    public final void destroy() {
        LIZIZ().clear();
    }

    public final List<InterfaceC1000940c2r<?>> LIZIZ() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC999400c0N
    public final void LIZ() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void LJ() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LJFF(LIZJ);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void LJI() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LJI(LIZJ);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void handlePageStop() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).handlePageStop(LIZJ);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void onStop() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LIZIZ(LIZJ);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void setUserVisibleHint(boolean z) {
        LIZJ = z;
    }

    @Override // X.InterfaceC999400c0N
    public final void LIZLLL(int i) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LIZLLL(i);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void LJFF(List<? extends Aweme> list) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LJ(list, LIZJ);
        }
    }

    @Override // X.InterfaceC999400c0N
    public void onLivePreviewPlayerEvent(C928050a9I c928050a9I) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).onLivePreviewPlayEvent(c928050a9I);
        }
    }

    @Override // X.InterfaceC999400c0N
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).onVideoPlayerEvent(c871930Y2i);
        }
    }

    @Override // X.InterfaceC999400c0N
    public final void LJII(boolean z, boolean z2) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LJII(AppContextManager.INSTANCE.getApplicationContext(), z, z2);
        }
    }
}
