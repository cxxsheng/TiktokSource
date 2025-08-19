package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0YJ2;
import X.InterfaceC880940YaP;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes15.dex */
public class a0 implements InterfaceC880940YaP {
    public final RecyclerViewAbstract LIZ;
    public final Set<ScrollStateObserver> LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final t LJFF;
    public final c LJI;
    public IHittingArea LJII;
    public f LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;

    public interface c {
        boolean LJJZZI();
    }

    public boolean LIZJ(int i, ScrollStateObserver scrollStateObserver) {
        return false;
    }

    public boolean LIZLLL() {
        return false;
    }

    public int LJIIIIZZ() {
        return 0;
    }

    public boolean LJIILIIL(ScrollStateObserver scrollStateObserver) {
        return true;
    }

    public final void LIZ() {
        this.LIZIZ.clear();
    }

    public ScrollStateObserver LJFF() {
        return LJI(false);
    }

    public final RecyclerView LJIIJJI() {
        return this.LIZ.getRecyclerView();
    }

    public ScrollStateObserver LJIIIZ() {
        return this.LJII.LJIILJJIL(this.LIZIZ);
    }

    public final void LJIILJJIL() {
        IHittingArea iHittingArea = this.LJII;
        if (iHittingArea instanceof C0YJ2) {
            ((C0YJ2) iHittingArea).onPause();
        }
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            a0.this.LJIIIIZZ.LIZ(new e("waitForItemAnimationFinished", -1));
            a0.this.LJFF();
        }

        public b() {
        }
    }

    public final ScrollStateObserver LJIIJ() {
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (scrollStateObserver.a == 16) {
                return scrollStateObserver;
            }
        }
        return null;
    }

    public final void LJIIL() {
        LJ();
        this.LJIIIIZZ.LIZ(new e("invalidate", -1));
        LJFF();
    }

    public final void LJIJ() {
        LIZIZ();
        LJ();
        this.LJIIIIZZ.LIZ(new e("refresh", -1));
        LJFF();
    }

    public final void LIZIZ() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return;
        }
        Iterator<ScrollStateObserver> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJ(0);
        }
    }

    public final void LJ() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return;
        }
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (this.LJII.LJIIIIZZ(scrollStateObserver.getLocation()) && !scrollStateObserver.f) {
                scrollStateObserver.f = true;
                scrollStateObserver.LJ();
            }
        }
    }

    public final void LJIILL() {
        Context context;
        LIZIZ();
        LJ();
        this.LJIIIIZZ.LIZ(new e("onResume", -1));
        RecyclerViewAbstract recyclerViewAbstract = this.LIZ;
        if (recyclerViewAbstract != null && recyclerViewAbstract.getRecyclerView() != null) {
            context = this.LIZ.getRecyclerView().getContext();
        } else {
            context = null;
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LLIIIZ(context)) {
            LJII();
        }
    }

    public ScrollStateObserver LJII() {
        t tVar;
        if (this.LIZJ == 2 || CollectionUtils.isEmpty(this.LIZIZ)) {
            return null;
        }
        c cVar = this.LJI;
        if (cVar != null && !cVar.LJJZZI()) {
            return null;
        }
        if (this.LIZJ == 1 && (tVar = this.LJFF) != null) {
            tVar.LIZJ();
            return null;
        }
        ScrollStateObserver scrollStateObserverLJIIIZ = LJIIIZ();
        if (scrollStateObserverLJIIIZ != null) {
            this.LJIIIIZZ.LIZIZ(new e("onSurfaceAvailable", scrollStateObserverLJIIIZ.LJIIJJI()));
            scrollStateObserverLJIIIZ.LJJI(this.LIZJ);
        }
        return scrollStateObserverLJIIIZ;
    }

    public class a extends w {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
        @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r7) {
            /*
                r6 = this;
                com.ss.android.ugc.aweme.flowfeed.utils.a0 r5 = com.ss.android.ugc.aweme.flowfeed.utils.a0.this
                com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r1 = r5.LJII
                com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r0 = r5.LIZ
                int r0 = r0.getOrientation()
                r1.setOrientation(r0)
                r5.LIZJ = r7
                com.ss.android.ugc.aweme.flowfeed.utils.t r0 = r5.LJFF
                if (r0 == 0) goto L16
                r0.LIZIZ()
            L16:
                r1 = 1
                if (r7 != 0) goto L49
                boolean r0 = r5.LJ
                r4 = 0
                if (r0 == 0) goto L47
                com.ss.android.ugc.aweme.flowfeed.utils.t r0 = r5.LJFF
                if (r0 == 0) goto L40
                r0.LIZJ()
            L25:
                boolean r0 = r5.LIZLLL
                if (r0 != 0) goto L2b
                if (r1 == 0) goto L3b
            L2b:
                com.ss.android.ugc.aweme.flowfeed.utils.f r3 = r5.LJIIIIZZ
                com.ss.android.ugc.aweme.flowfeed.utils.e r2 = new com.ss.android.ugc.aweme.flowfeed.utils.e
                java.lang.String r1 = "onScrollStateChanged"
                r0 = -1
                r2.<init>(r1, r0)
                r3.LIZ(r2)
                r5.LJFF()
            L3b:
                r5.LIZLLL = r4
                r5.LJ = r4
            L3f:
                return
            L40:
                boolean r0 = r5.LIZLLL()
                if (r0 == 0) goto L47
                goto L25
            L47:
                r1 = 0
                goto L25
            L49:
                r0 = 2
                if (r7 != r0) goto L4f
                r5.LIZLLL = r1
                return
            L4f:
                if (r7 != r1) goto L3f
                r5.LJ = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.utils.a0.a.LIZ(int):void");
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
        public final void LIZIZ(int i, int i2) {
            a0.this.LJIIZILJ(i, i2);
        }
    }

    public final void LJIJI(ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver != null) {
            scrollStateObserver.LJIIIZ();
            scrollStateObserver.LJIIJJI();
            this.LIZIZ.add(scrollStateObserver);
        }
    }

    public final void LJIJJ(ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver != null) {
            scrollStateObserver.LJIIIZ();
            this.LIZIZ.remove(scrollStateObserver);
        }
    }

    public ScrollStateObserver LJI(boolean z) {
        ScrollStateObserver scrollStateObserverLJIIIZ;
        if ((!z && this.LIZJ == 2) || CollectionUtils.isEmpty(this.LIZIZ)) {
            return null;
        }
        c cVar = this.LJI;
        if ((cVar != null && !cVar.LJJZZI()) || (scrollStateObserverLJIIIZ = LJIIIZ()) == null) {
            return null;
        }
        this.LJIIIIZZ.LIZIZ(new e("onRollToPlayRegion", scrollStateObserverLJIIIZ.LJIIJJI()));
        if (!LIZJ(this.LIZJ, scrollStateObserverLJIIIZ)) {
            if (this.LJII.LIZJ() && scrollStateObserverLJIIIZ.LJIIIIZZ()) {
                scrollStateObserverLJIIIZ.LJIL(this.LIZJ);
            } else {
                scrollStateObserverLJIIIZ.LJIJJLI(this.LIZJ);
                return scrollStateObserverLJIIIZ;
            }
        }
        return scrollStateObserverLJIIIZ;
    }

    public final void LJIILLIIL(long j) {
        Context context;
        t tVar;
        LIZIZ();
        LJ();
        this.LJIIIIZZ.LIZ(new e("onResume", -1));
        RecyclerViewAbstract recyclerViewAbstract = this.LIZ;
        if (recyclerViewAbstract != null && recyclerViewAbstract.getRecyclerView() != null) {
            context = this.LIZ.getRecyclerView().getContext();
        } else {
            context = null;
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LLIIIZ(context) && this.LIZJ != 2 && !CollectionUtils.isEmpty(this.LIZIZ)) {
            c cVar = this.LJI;
            if (cVar != null && !cVar.LJJZZI()) {
                return;
            }
            if (this.LIZJ == 1 && (tVar = this.LJFF) != null) {
                tVar.LIZJ();
                return;
            }
            ScrollStateObserver scrollStateObserverLJIIIZ = LJIIIZ();
            if (scrollStateObserverLJIIIZ == null) {
                return;
            }
            this.LJIIIIZZ.LIZIZ(new e("onSurfaceAvailable", scrollStateObserverLJIIIZ.LJIIJJI()));
            if (LJIILIIL(scrollStateObserverLJIIIZ)) {
                scrollStateObserverLJIIIZ.LJJIFFI(this.LIZJ, j);
            } else {
                scrollStateObserverLJIIIZ.LJJI(this.LIZJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r8, int r9) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r1 = r7.LJII
            com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r0 = r7.LIZ
            int r0 = r0.getOrientation()
            r1.setOrientation(r0)
            com.ss.android.ugc.aweme.flowfeed.utils.t r1 = r7.LJFF
            if (r1 == 0) goto L17
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r0 = r7.LJII
            r0.getOrientation()
            r1.LIZ()
        L17:
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r0 = r7.LJII
            int r0 = r0.getOrientation()
            r5 = 1
            if (r0 == r5) goto L21
            r8 = r9
        L21:
            int r1 = java.lang.Math.abs(r8)
            int r0 = r7.LJIIJ
            r4 = 0
            if (r1 >= r0) goto L4d
            boolean r0 = r7.LJIIIZ
            if (r0 == 0) goto L4d
            r6 = 1
        L2f:
            boolean r0 = r7.LJIIIZ
            if (r0 != 0) goto L3e
            int r0 = r7.LIZJ
            if (r0 != r5) goto L3e
            com.ss.android.ugc.aweme.flowfeed.utils.t r0 = r7.LJFF
            if (r0 == 0) goto L4b
            r0.LIZJ()
        L3e:
            r1 = 0
        L3f:
            r1 = r1 | r6
            int r0 = r7.LIZJ
            if (r0 != r5) goto L4f
            boolean r0 = r7.LIZLLL()
            if (r0 == 0) goto L9e
            return
        L4b:
            r1 = 1
            goto L3f
        L4d:
            r6 = 0
            goto L2f
        L4f:
            if (r1 != 0) goto Lae
        L51:
            int r0 = r7.LIZJ
            if (r0 != 0) goto L61
            if (r9 != 0) goto L61
            com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r1 = r7.LIZ
            com.ss.android.ugc.aweme.flowfeed.utils.a0$b r0 = new com.ss.android.ugc.aweme.flowfeed.utils.a0$b
            r0.<init>()
            r1.LJIIIZ(r0)
        L61:
            r7.LJ()
            java.util.Set<com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r0 = r7.LIZIZ
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Lbf
            java.util.Set<com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r0 = r7.LIZIZ
            java.util.Iterator r3 = r0.iterator()
        L72:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r2 = (com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) r2
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r1 = r7.LJII
            android.graphics.Rect r0 = r2.getLocation()
            boolean r0 = r1.LJIILIIL(r0)
            if (r0 == 0) goto L94
            boolean r0 = r2.g
            if (r0 != 0) goto L72
            r2.g = r5
            r2.LJIJJ()
            goto L72
        L94:
            boolean r0 = r2.g
            if (r0 == 0) goto L72
            r2.g = r4
            r2.LJIJI()
            goto L72
        L9e:
            int r0 = r7.LJIIIIZZ()
            if (r0 <= 0) goto L4f
            int r1 = java.lang.Math.abs(r9)
            int r0 = r7.LJIIIIZZ()
            if (r1 >= r0) goto L51
        Lae:
            com.ss.android.ugc.aweme.flowfeed.utils.f r3 = r7.LJIIIIZZ
            com.ss.android.ugc.aweme.flowfeed.utils.e r2 = new com.ss.android.ugc.aweme.flowfeed.utils.e
            java.lang.String r1 = "onScrolled"
            r0 = -1
            r2.<init>(r1, r0)
            r3.LIZ(r2)
            r7.LJI(r6)
            goto L61
        Lbf:
            java.util.Set<com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r0 = r7.LIZIZ
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Ldd
            java.util.Set<com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r0 = r7.LIZIZ
            java.util.Iterator r1 = r0.iterator()
        Lcd:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r0 = (com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) r0
            r0.LJJ()
            goto Lcd
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.utils.a0.LJIIZILJ(int, int):void");
    }

    public a0(RecyclerView recyclerView, t tVar, c cVar) {
        this(new b0(recyclerView), tVar, cVar);
    }

    public a0(RecyclerViewAbstract recyclerViewAbstract, t tVar, c cVar) {
        this.LJIIIIZZ = new g();
        this.LJIIIZ = false;
        this.LJIIJ = UserPublishActiveness.INVALID_VALUE;
        this.LJFF = tVar;
        this.LJI = cVar;
        this.LIZ = recyclerViewAbstract;
        recyclerViewAbstract.LJIILLIIL(new a());
        this.LIZIZ = new LinkedHashSet();
    }
}
