package com.ss.ugc.android.cachalot.common.container.core;

import X.C0O4E;
import X.C0XNL;
import X.C0Z66;
import X.C0Z67;
import X.C0Z7F;
import X.C0Z7K;
import X.C1183010gmW;
import X.C344850DXc;
import X.InterfaceC1193000h2d;
import X.InterfaceC883590Yeg;
import X.InterfaceC893430YuY;
import X.InterfaceC893460Yub;
import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedRecyclerView extends C344850DXc implements C0Z66, InterfaceC1193000h2d, C0Z67, InterfaceC883590Yeg, InterfaceC893430YuY {
    public final InterruptibleDrawingViewHelper e;
    public final Map<Long, C1183010gmW> f;
    public final ArrayList<C0Z7F> g;
    public final ArrayList<C0Z7K> h;
    public final CopyOnWriteArrayList<InterfaceC893460Yub> i;
    public float j;
    public int k;

    public final float getFlingVelocityDiscount() {
        return this.j;
    }

    public final int getFlingVelocityLimit() {
        return this.k;
    }

    @Override // X.C0Z66
    public final void LJFF() {
        this.e.LIZJ();
    }

    @Override // X.C0Z66
    public final void LJIIL() {
        InterruptibleDrawingViewHelper interruptibleDrawingViewHelper = this.e;
        interruptibleDrawingViewHelper.b = false;
        interruptibleDrawingViewHelper.c = false;
    }

    @Override // X.C0Z66
    public final void LIZLLL() {
        InterruptibleDrawingViewHelper interruptibleDrawingViewHelper = this.e;
        interruptibleDrawingViewHelper.e.LIZIZ().clear();
        interruptibleDrawingViewHelper.c = true;
    }

    public final void setFlingVelocityDiscount(float f) {
        this.j = f;
    }

    public final void setFlingVelocityLimit(int i) {
        this.k = i;
    }

    @Override // com.bytedance.android.chunkstreamprediction.SignalFeedViewReactor
    public final void removeStateChangedListener(String str) {
        this.e.removeStateChangedListener(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedRecyclerView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC883590Yeg
    public final void LIZIZ(C0Z7F listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.add(listener);
    }

    @Override // X.InterfaceC893430YuY
    public final void LJIIJJI(InterfaceC893460Yub listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.addIfAbsent(listener);
    }

    @Override // X.InterfaceC893430YuY
    public final void LJIJI(InterfaceC893460Yub listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.remove(listener);
    }

    @Override // X.C0Z67
    public final void LJIILLIIL(long j) {
        C1183010gmW c1183010gmW = new C1183010gmW();
        this.f.put(Long.valueOf(j), c1183010gmW);
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof C0O4E) {
            ((C0O4E) layoutManager).LJIIJJI(c1183010gmW);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(final Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.e.LIZLLL(new Runnable() { // from class: X.0Z9R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CachalotALog.LJ("FeedRecyclerView", "draw start");
                long jCurrentTimeMillis = System.currentTimeMillis();
                super/*androidx.recyclerview.widget.RecyclerView*/.draw(c);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                for (C1183010gmW c1183010gmW : ((LinkedHashMap) this.a.f).values()) {
                    c1183010gmW.LJIIIZ = jCurrentTimeMillis2;
                    c1183010gmW.LJIIIIZZ += jCurrentTimeMillis2 - jCurrentTimeMillis;
                }
                Iterator<C0Z7K> it = this.a.h.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                CachalotALog.LJ("FeedRecyclerView", "draw end");
            }
        }, false);
    }

    @Override // X.C0Z67
    public final C1183010gmW LJI(long j) {
        C1183010gmW c1183010gmW = (C1183010gmW) ((LinkedHashMap) this.f).get(Long.valueOf(j));
        if (c1183010gmW != null) {
            this.f.remove(Long.valueOf(j));
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof C0O4E) {
                ((C0O4E) layoutManager).LJIIJJI(null);
            }
        }
        return c1183010gmW;
    }

    @Override // X.C344850DXc, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.FeedRecyclerView", "com_ss_ugc_android_cachalot_common_container_core_FeedRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1193000h2d
    public final void LJIIZILJ(final View itemView, final Runnable mobTask) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mobTask, "mobTask");
        this.e.LJIIZILJ(itemView, new Runnable() { // from class: X.0hhq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CachalotLayoutManager cachalotLayoutManager;
                RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                    final View itemView2 = itemView;
                    final Runnable task = mobTask;
                    Intrinsics.checkNotNullParameter(itemView2, "itemView");
                    Intrinsics.checkNotNullParameter(task, "task");
                    final C1218540hhp c1218540hhp = cachalotLayoutManager.h;
                    c1218540hhp.getClass();
                    if (c1218540hhp.LIZIZ.LJFF[1] <= 0) {
                        task.run();
                        return;
                    }
                    while (itemView2.getParent() != null && !(itemView2.getParent() instanceof RecyclerView)) {
                        Object parent = itemView2.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        itemView2 = (View) parent;
                    }
                    Runnable runnable = new Runnable() { // from class: X.0hhr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            List list = (List) ((LinkedHashMap) c1218540hhp.LIZLLL).get(itemView2);
                            if (list != null && list.isEmpty()) {
                                task.run();
                                return;
                            }
                            OrientationHelperEx mainOrientationHelper = c1218540hhp.LIZ.getMainOrientationHelper();
                            if (mainOrientationHelper.getDecoratedStart(itemView2) >= mainOrientationHelper.getEnd()) {
                                Map<View, List<Runnable>> map = c1218540hhp.LIZLLL;
                                View view = itemView2;
                                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                                Object arrayList = linkedHashMap.get(view);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(view, arrayList);
                                }
                                ((List) arrayList).add(task);
                                return;
                            }
                            task.run();
                        }
                    };
                    if (itemView2.isLaidOut()) {
                        runnable.run();
                    } else {
                        MapModeKtxKt.runOnUiThread(c1218540hhp, 0L, new ALambdaS857S0100000_26(runnable, 1180));
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new InterruptibleDrawingViewHelper(this);
        this.f = new LinkedHashMap();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new CopyOnWriteArrayList<>();
        this.j = 1.0f;
        this.k = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        if (Math.abs(i2) < 5000) {
            return super.fling(i, i2);
        }
        int maxFlingVelocity = this.k;
        if (maxFlingVelocity <= 0) {
            maxFlingVelocity = getMaxFlingVelocity();
        }
        return super.fling(i, Math.max(-maxFlingVelocity, Math.min((int) (i2 * this.j), maxFlingVelocity)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Iterator<InterfaceC893460Yub> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onSizeChanged(i, i2, i3, i4);
        }
        Object layoutManager = getLayoutManager();
        if (layoutManager instanceof InterfaceC893460Yub) {
            ((InterfaceC893460Yub) layoutManager).onSizeChanged(i, i2, i3, i4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        for (C1183010gmW c1183010gmW : ((LinkedHashMap) this.f).values()) {
            if (c1183010gmW.LJIIL == 0) {
                c1183010gmW.LJIIL = jCurrentTimeMillis;
            }
            c1183010gmW.LJIIJJI += jUptimeMillis2;
            c1183010gmW.LJIIJ += jUptimeMillis2 - c1183010gmW.LIZLLL;
        }
    }
}
