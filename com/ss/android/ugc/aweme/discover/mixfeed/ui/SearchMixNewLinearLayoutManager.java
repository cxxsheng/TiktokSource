package com.ss.android.ugc.aweme.discover.mixfeed.ui;

import X.C0O4E;
import X.C0Z7E;
import X.C0Z8H;
import X.C0Z8N;
import X.C1181120gjT;
import X.C1183010gmW;
import X.C1192900h2T;
import X.C1192910h2U;
import X.InterfaceC1192860h2P;
import X.InterfaceC1192920h2V;
import X.InterfaceC885730Yi8;
import X.InterfaceC891070Yqk;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMixNewLinearLayoutManager extends LinearLayoutManager implements C0O4E, C0Z8N, InterfaceC891070Yqk {
    public final SparseIntArray a;
    public final boolean b;
    public final C1192900h2T<InterfaceC885730Yi8> c;
    public final Set<InterfaceC1192920h2V> d;
    public C1183010gmW e;
    public C0Z8H f;
    public InterfaceC1192860h2P g;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (super.canScrollVertically() && this.b) {
            return true;
        }
        return false;
    }

    @Override // X.C0O4E
    public final void LJIIJJI(C1183010gmW c1183010gmW) {
        this.e = c1183010gmW;
    }

    @Override // X.C0Z8N
    public final void LIZLLL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC891070Yqk
    public final void LJI(C0Z8H cardBindData) {
        Intrinsics.checkNotNullParameter(cardBindData, "cardBindData");
        this.f = cardBindData;
    }

    @Override // X.C0Z8N
    public final void LJIILL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0Z8N
    public final void LIZIZ(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    @Override // X.C0Z8N
    public final void LJII(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.f;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.detachAndScrapAttachedViews(recycler);
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            c1183010gmW.LJFF += SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView view) {
        Object objFindViewById;
        Activity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAttachedToWindow(view);
        Context context = view.getContext();
        InterfaceC1192860h2P interfaceC1192860h2P = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            objFindViewById = activity.findViewById(R.id.f_);
        } else {
            objFindViewById = null;
        }
        if (objFindViewById instanceof InterfaceC1192860h2P) {
            interfaceC1192860h2P = (InterfaceC1192860h2P) objFindViewById;
        }
        this.g = interfaceC1192860h2P;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        int iFindFirstVisibleItemPosition;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            if (getChildCount() == 0 || (viewFindViewByPosition = findViewByPosition((iFindFirstVisibleItemPosition = findFirstVisibleItemPosition()))) == null) {
                return 0;
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int i = -(getDecoratedTop(viewFindViewByPosition) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).topMargin);
            int iAbs = 0;
            for (int i2 = 0; i2 < iFindFirstVisibleItemPosition; i2++) {
                int i3 = this.a.get(i2, -1);
                if (i3 == -1) {
                    if (iAbs == 0) {
                        int iFindFirstVisibleItemPosition2 = findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
                        View viewFindViewByPosition2 = findViewByPosition(iFindFirstVisibleItemPosition2);
                        View viewFindViewByPosition3 = findViewByPosition(iFindLastVisibleItemPosition);
                        if (viewFindViewByPosition2 != null && viewFindViewByPosition3 != null) {
                            iAbs = Math.abs(getDecoratedBottom(viewFindViewByPosition3) - getDecoratedTop(viewFindViewByPosition2)) / (Math.abs(iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition2) + 1);
                        } else {
                            iAbs = 0;
                        }
                    }
                    i3 = iAbs;
                }
                i += i3;
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.sea423", "com8ver2scr1off1", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = StackTraceUtils.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            C1181120gjT.LIZJ("zhangxiaoyang.yyds", stackTraceString, null);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        if (childCount > 0) {
            int i = 0;
            do {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof RecyclerView.LayoutParams) {
                        this.a.put(((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition(), childAt.getHeight());
                    }
                }
                i++;
            } while (i < childCount);
        }
        C1192900h2T<InterfaceC885730Yi8> c1192900h2T = this.c;
        if (c1192900h2T.LIZIZ().size() > 0) {
            if (!c1192900h2T.LIZLLL) {
                c1192900h2T.LIZLLL = true;
                c1192900h2T.LIZIZ = null;
                C1192910h2U<InterfaceC885730Yi8> c1192910h2U = c1192900h2T.LIZJ;
                ArrayList arrayList = c1192900h2T.LIZ;
                c1192910h2U.LIZ = arrayList;
                c1192910h2U.LIZIZ = arrayList.size();
                C1192910h2U<InterfaceC885730Yi8> c1192910h2U2 = c1192900h2T.LIZJ;
                Intrinsics.checkNotNullExpressionValue(c1192910h2U2, "start(...)");
                try {
                    int i2 = c1192910h2U2.LIZIZ;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ArrayList<InterfaceC885730Yi8> arrayList2 = c1192910h2U2.LIZ;
                        if (arrayList2 != null) {
                            arrayList2.get(i3).LIZ();
                        } else {
                            throw new IllegalStateException("mData == null");
                        }
                    }
                } finally {
                    c1192900h2T.LIZ();
                }
            } else {
                throw new IllegalStateException("Iteration already started");
            }
        }
        this.f = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.f;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        long measureCost;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Iterator<InterfaceC1192920h2V> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
        this.f = null;
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            InterfaceC1192860h2P interfaceC1192860h2P = this.g;
            if (interfaceC1192860h2P != null) {
                measureCost = interfaceC1192860h2P.getMeasureCost();
            } else {
                measureCost = 0;
            }
            c1183010gmW.LIZIZ = measureCost;
        }
        super.onLayoutChildren(recycler, state);
        C1183010gmW c1183010gmW2 = this.e;
        if (c1183010gmW2 != null) {
            c1183010gmW2.LIZLLL += SystemClock.uptimeMillis() - jUptimeMillis;
        }
        Iterator<InterfaceC1192920h2V> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.sea423", "com_ss_android_ugc_aweme_discover_mixfeed_ui_SearchMixNewLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f = null;
        Iterator<InterfaceC1192920h2V> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Iterator<InterfaceC1192920h2V> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().LJFF(jUptimeMillis2, jUptimeMillis);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(View child, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.measureChildWithMargins(child, i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.f;
        if (c0z8h != null) {
            c0z8h.LJIIJJI = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            c1183010gmW.LJI += jCurrentTimeMillis2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixNewLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SparseIntArray(30);
        this.b = true;
        this.c = new C1192900h2T<>();
        this.d = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecoratedWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.layoutDecoratedWithMargins(child, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.f;
        if (c0z8h != null) {
            c0z8h.LJIIL = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.e;
        if (c1183010gmW != null) {
            c1183010gmW.LJII += jCurrentTimeMillis2;
        }
    }
}
