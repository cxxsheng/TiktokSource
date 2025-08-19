package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.AbstractC1698840uCV;
import X.C094W;
import X.C094X;
import X.C1699430uDS;
import X.C1699790uE2;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.widget.CenterLinearLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SegmentPresenter {
    public final View LIZ;
    public final C1699430uDS LIZIZ;
    public final CompilationListFragment LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public C094X LJIIIIZZ;
    public CenterLinearLayoutManager LJIIIZ;
    public final List<C094W> LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;

    public final AppBarLayout LIZIZ() {
        return (AppBarLayout) this.LJFF.getValue();
    }

    public final RecyclerView LIZJ() {
        return (RecyclerView) this.LJI.getValue();
    }

    public final void LIZLLL() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        long j;
        int i;
        int i2;
        AbstractC1698840uCV abstractC1698840uCV;
        Aweme awemeLLLLZIL;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        if (this.LIZIZ.LJ && this.LJIIJJI) {
            RecyclerView recyclerView = (RecyclerView) this.LIZLLL.getValue();
            RecyclerView.Adapter adapter = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            if (linearLayoutManager != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            if (iFindFirstVisibleItemPosition < this.LIZJ.j && !((ArrayList) this.LJIIJ).isEmpty()) {
                LIZ(0);
                RecyclerView recyclerView2 = (RecyclerView) this.LIZLLL.getValue();
                if (recyclerView2 != null) {
                    adapter = recyclerView2.getAdapter();
                }
                if ((adapter instanceof C1699790uE2) && (abstractC1698840uCV = (AbstractC1698840uCV) adapter) != null && (awemeLLLLZIL = abstractC1698840uCV.LLLLZIL(iFindFirstVisibleItemPosition)) != null && (mixInfo = awemeLLLLZIL.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                    j = mixStatisStruct.currentEpisode;
                } else {
                    j = 0;
                }
                C094X c094x = this.LJIIIIZZ;
                if (c094x != null) {
                    Iterator it = ((ArrayList) this.LJIIJ).iterator();
                    while (it.hasNext()) {
                        C094W c094w = (C094W) it.next();
                        long j2 = c094w.LIZIZ;
                        if (j < c094w.LIZJ && j2 <= j && (i = c094x.c) != (i2 = c094w.LIZ)) {
                            if (this.LJIILJJIL < 0) {
                                this.LJIILIIL = true;
                                c094x.c = i2;
                                RecyclerView recyclerViewLIZJ = LIZJ();
                                if (recyclerViewLIZJ != null) {
                                    recyclerViewLIZJ.smoothScrollToPosition(c094w.LIZ);
                                }
                                c094x.notifyItemChanged(i);
                                c094x.notifyItemChanged(c094w.LIZ);
                            }
                            this.LJIILJJIL = -1;
                        }
                    }
                    return;
                }
                return;
            }
            LIZ(8);
        }
    }

    public final void LJ(int i) {
        C094X c094x = this.LJIIIIZZ;
        if (c094x != null) {
            int i2 = c094x.c;
            c094x.c = i;
            c094x.notifyItemChanged(i2);
            c094x.notifyItemChanged(i);
            RecyclerView recyclerViewLIZJ = LIZJ();
            if (recyclerViewLIZJ != null) {
                recyclerViewLIZJ.smoothScrollToPosition(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r6) {
        /*
            r5 = this;
            com.google.android.material.appbar.AppBarLayout r0 = r5.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L91
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
        Lb:
            kotlin.Lazy r0 = r5.LJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L8f
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L19:
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L8d
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r1
        L1f:
            r2 = 0
            if (r6 != 0) goto L5a
            r2 = -2
            if (r3 == 0) goto L42
            int r0 = r3.height
            if (r0 != r2) goto L37
            com.google.android.material.appbar.AppBarLayout r0 = r5.LIZIZ()
            if (r0 == 0) goto L94
            int r0 = r0.getHeight()
            if (r0 != 0) goto L94
            if (r3 == 0) goto L42
        L37:
            r3.height = r2
            com.google.android.material.appbar.AppBarLayout r0 = r5.LIZIZ()
            if (r0 == 0) goto L42
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L42:
            if (r1 == 0) goto L59
            com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r0 = new com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior
            r0.<init>()
            r1.setBehavior(r0)
            kotlin.Lazy r0 = r5.LJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L59
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L59:
            return
        L5a:
            if (r3 == 0) goto L7a
            int r0 = r3.height
            if (r0 != 0) goto L6f
            com.google.android.material.appbar.AppBarLayout r0 = r5.LIZIZ()
            if (r0 == 0) goto L6d
            int r0 = r0.getHeight()
            if (r0 != 0) goto L6d
            return
        L6d:
            if (r3 == 0) goto L7a
        L6f:
            r3.height = r2
            com.google.android.material.appbar.AppBarLayout r0 = r5.LIZIZ()
            if (r0 == 0) goto L7a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L7a:
            if (r1 == 0) goto L59
            r1.setBehavior(r4)
            kotlin.Lazy r0 = r5.LJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L59
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            return
        L8d:
            r1 = r4
            goto L1f
        L8f:
            r1 = r4
            goto L19
        L91:
            r3 = r4
            goto Lb
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter.LIZ(int):void");
    }

    public SegmentPresenter(View view, C1699430uDS config, CompilationListFragment component) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = view;
        this.LIZIZ = config;
        this.LIZJ = component;
        this.LIZLLL = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 580));
        this.LJ = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 581));
        this.LJFF = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 578));
        this.LJI = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 582));
        this.LJII = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 579));
        this.LJIIJ = new ArrayList();
        this.LJIILJJIL = -1;
    }
}
