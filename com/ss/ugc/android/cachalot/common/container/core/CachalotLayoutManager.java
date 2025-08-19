package com.ss.ugc.android.cachalot.common.container.core;

import X.C0O4E;
import X.C0Z7E;
import X.C0Z8N;
import X.C1183010gmW;
import X.C1218540hhp;
import X.C1218570hhs;
import X.C169100e6;
import X.C896500YzV;
import X.C900750ZFe;
import X.InterfaceC1192920h2V;
import X.InterfaceC893460Yub;
import X.InterfaceC896430YzO;
import Y.ASListenerS12S0100000_21;
import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CachalotLayoutManager extends ScrollFixLayoutManager implements C0Z8N, C0O4E, InterfaceC893460Yub {
    public static boolean k;
    public C1183010gmW a;
    public final ArrayList<Runnable> b;
    public final ArrayList<C0Z7E> c;
    public int d;
    public int e;
    public int f;
    public final C1218570hhs g;
    public final C1218540hhp h;
    public final C900750ZFe i;
    public final Set<InterfaceC1192920h2V> j;

    public final boolean LJIJJLI() {
        return this.mShouldReverseLayoutExpose;
    }

    public final void LJIJ() {
        boolean z;
        C1218570hhs c1218570hhs = this.g;
        int[] iArr = c1218570hhs.LJFF;
        if (iArr[0] > 0) {
            z = true;
        } else {
            z = false;
        }
        iArr[0] = 0;
        c1218570hhs.LJ = 0;
        if (z) {
            RecyclerView recyclerView = c1218570hhs.LIZIZ;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
            c1218570hhs.LJII = true;
        }
    }

    public final void LJIJJ() {
        int i;
        if (getRecyclerView() == null || (i = this.e) <= 0) {
            return;
        }
        if (this.d == -1) {
            this.d = getPaddingBottom();
        }
        getRecyclerView().setPadding(getRecyclerView().getPaddingLeft(), getRecyclerView().getPaddingTop(), getRecyclerView().getPaddingRight(), i);
        getRecyclerView().setClipToPadding(false);
    }

    @Override // X.C0O4E
    public final void LJIIJJI(C1183010gmW c1183010gmW) {
        this.a = c1183010gmW;
    }

    public final LayoutHelper LJIIZILJ(int i) {
        return this.mHelperFinder.getLayoutHelper(i);
    }

    @Override // X.C0Z8N
    public final void LIZIZ(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.remove(listener);
    }

    @Override // X.C0Z8N
    public final void LIZLLL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.add(listener);
    }

    @Override // X.C0Z8N
    public final void LJII(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.add(listener);
    }

    @Override // X.C0Z8N
    public final void LJIILL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.remove(listener);
    }

    public final void LJIJI(int i) {
        C1218570hhs c1218570hhs = this.g;
        int[] iArr = c1218570hhs.LJFF;
        if (i > iArr[1]) {
            iArr[1] = i;
            c1218570hhs.LIZJ = i;
            RecyclerView recyclerView = c1218570hhs.LIZIZ;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.detachAndScrapAttachedViews(recycler);
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJFF += SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.container.core.ScrollFixLayoutManager, com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        Iterator<Runnable> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachalotLayoutManager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C169100e6.LIZ) {
            setItemPrefetchEnabled(true);
        }
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.d = -1;
        this.e = -1;
        C1218570hhs c1218570hhs = new C1218570hhs(this);
        this.g = c1218570hhs;
        this.h = new C1218540hhp(this, c1218570hhs);
        this.i = new C900750ZFe(this);
        this.j = new LinkedHashSet();
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager, com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        C1218570hhs c1218570hhs = this.g;
        c1218570hhs.LIZIZ = recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(c1218570hhs, 18));
        }
        this.h.LIZJ = recyclerView;
        C900750ZFe c900750ZFe = this.i;
        c900750ZFe.getClass();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS12S0100000_21(c900750ZFe, 16));
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(this, 17));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view) {
        C896500YzV c896500YzV;
        CachalotCard<?> cachalotCard;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Iterator<C0Z7E> it = this.c.iterator();
        while (it.hasNext()) {
            C0Z7E next = it.next();
            if (next != null) {
                next.LIZ(jUptimeMillis, jCurrentTimeMillis2);
            }
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
        for (InterfaceC1192920h2V interfaceC1192920h2V : this.j) {
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(view);
            String cardTypeName = null;
            if ((childViewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder) != null && (cachalotCard = c896500YzV.b) != null) {
                cardTypeName = cachalotCard.getCardTypeName();
            }
            interfaceC1192920h2V.LIZIZ(jCurrentTimeMillis2, jUptimeMillis, cardTypeName);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
        C1218570hhs c1218570hhs = this.g;
        c1218570hhs.getClass();
        if (state.hasTargetScrollPosition()) {
            int[] iArr = c1218570hhs.LJFF;
            iArr[0] = 0;
            iArr[1] = 0;
            c1218570hhs.LIZJ = 0;
            super.calculateExtraLayoutSpace(state, extraLayoutSpace);
            return;
        }
        int[] iArr2 = c1218570hhs.LJFF;
        int i = iArr2[1];
        if (i > 0) {
            extraLayoutSpace[1] = i;
        }
        int i2 = iArr2[0];
        if (i2 <= 0) {
            return;
        }
        extraLayoutSpace[0] = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view, int i) {
        C896500YzV c896500YzV;
        CachalotCard<?> cachalotCard;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Iterator<C0Z7E> it = this.c.iterator();
        while (it.hasNext()) {
            C0Z7E next = it.next();
            if (next != null) {
                next.LIZ(jUptimeMillis, jCurrentTimeMillis2);
            }
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
        for (InterfaceC1192920h2V interfaceC1192920h2V : this.j) {
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(view);
            String cardTypeName = null;
            if ((childViewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder) != null && (cachalotCard = c896500YzV.b) != null) {
                cardTypeName = cachalotCard.getCardTypeName();
            }
            interfaceC1192920h2V.LIZIZ(jCurrentTimeMillis2, jUptimeMillis, cardTypeName);
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.container.core.ScrollFixLayoutManager, com.alibaba.android.vlayout.VirtualLayoutManager, com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Iterator<InterfaceC1192920h2V> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
        C1218570hhs c1218570hhs = this.g;
        if (c1218570hhs.LJII) {
            c1218570hhs.LJII = false;
            recycleChildrenIfNeed(recycler, state);
        }
        super.onLayoutChildren(recycler, state);
        C1218540hhp c1218540hhp = this.h;
        RecyclerView recyclerView = c1218540hhp.LIZJ;
        if (recyclerView != null) {
            OrientationHelperEx mainOrientationHelper = c1218540hhp.LIZ.getMainOrientationHelper();
            Intrinsics.checkNotNull(mainOrientationHelper);
            c1218540hhp.LIZ(0, recyclerView, mainOrientationHelper);
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LIZLLL += SystemClock.uptimeMillis() - jUptimeMillis;
        }
        Iterator<InterfaceC1192920h2V> it2 = this.j.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ();
        }
        this.e = Math.max(this.e, getRecyclerView().getHeight());
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.CachalotLayoutManager", "com_ss_ugc_android_cachalot_common_container_core_CachalotLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager, com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.recycleChildren(recycler, i, i2);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Iterator<InterfaceC1192920h2V> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LJI(jUptimeMillis2, jUptimeMillis);
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(View child, int i, int i2) {
        C896500YzV c896500YzV;
        CachalotCard<?> cachalotCard;
        Intrinsics.checkNotNullParameter(child, "child");
        if (k) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CachalotLayoutManager.measureChildWithMargins was called. child=");
            sb.append(child);
            CachalotALog.LJ("gradually_render_anr", StringBuilderCache.release(sb));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.measureChildWithMargins(child, i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Iterator<C0Z7E> it = this.c.iterator();
        while (it.hasNext()) {
            C0Z7E next = it.next();
            if (next != null) {
                next.LJFF(jUptimeMillis, jCurrentTimeMillis2);
            }
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJI += jCurrentTimeMillis2;
        }
        for (InterfaceC1192920h2V interfaceC1192920h2V : this.j) {
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(child);
            String cardTypeName = null;
            if ((childViewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder) != null && (cachalotCard = c896500YzV.b) != null) {
                cardTypeName = cachalotCard.getCardTypeName();
            }
            interfaceC1192920h2V.LJII(jCurrentTimeMillis2, jUptimeMillis, cardTypeName);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL(int r12, androidx.recyclerview.widget.RecyclerView.Recycler r13, androidx.recyclerview.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager.LJIILLIIL(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    @Override // X.InterfaceC893460Yub
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        List<LayoutHelper> layoutHelpers = getLayoutHelpers();
        Intrinsics.checkNotNullExpressionValue(layoutHelpers, "getLayoutHelpers(...)");
        for (Object obj : layoutHelpers) {
            if (obj instanceof InterfaceC896430YzO) {
                ((InterfaceC896430YzO) obj).LIZIZ(this, i, i3);
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void layoutChildWithMargins(View view, int i, int i2, int i3, int i4) {
        C896500YzV c896500YzV;
        CachalotCard<?> cachalotCard;
        if (k) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CachalotLayoutManager.layoutChildWithMargins was called. child=");
            sb.append(view);
            CachalotALog.LJ("gradually_render_anr", StringBuilderCache.release(sb));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.layoutChildWithMargins(view, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Iterator<C0Z7E> it = this.c.iterator();
        while (it.hasNext()) {
            C0Z7E next = it.next();
            if (next != null) {
                next.LIZLLL(jUptimeMillis, jCurrentTimeMillis2);
            }
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJII += jCurrentTimeMillis2;
        }
        for (InterfaceC1192920h2V interfaceC1192920h2V : this.j) {
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(view);
            String cardTypeName = null;
            if ((childViewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder) != null && (cachalotCard = c896500YzV.b) != null) {
                cardTypeName = cachalotCard.getCardTypeName();
            }
            interfaceC1192920h2V.LIZ(jCurrentTimeMillis2, jUptimeMillis, cardTypeName);
        }
    }
}
