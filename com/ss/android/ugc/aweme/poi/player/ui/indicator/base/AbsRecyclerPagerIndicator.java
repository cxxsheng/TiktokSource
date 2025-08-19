package com.ss.android.ugc.aweme.poi.player.ui.indicator.base;

import X.C05SU;
import X.C0XNL;
import X.C1HN0;
import X.C1HN2;
import X.C1HN3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiPagerIndicator;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiRecyclerIndicatorAdapter;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsPagerIndicatorAdapter;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public abstract class AbsRecyclerPagerIndicator extends FrameLayout {
    public int a;
    public int b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public float h;
    public final Lazy i;
    public float j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C1HN3 f11742m;
    public RecyclerView n;
    public AbsPagerIndicatorAdapter o;
    public LinearLayoutManager p;
    public C05SU q;

    public abstract C1HN2 LIZIZ();

    public abstract PoiRecyclerIndicatorAdapter LIZJ();

    public final boolean getIndicatorCenterAlign() {
        return this.k;
    }

    public final int getIndicatorColor() {
        return this.a;
    }

    public final float getIndicatorCornerRadius() {
        return this.e;
    }

    public final float getIndicatorEdgeAlpha() {
        return this.h;
    }

    public final int getIndicatorEdgeAlphaCount() {
        return this.g;
    }

    public final int getIndicatorOrientation() {
        return this.l;
    }

    public final int getIndicatorSelectedColor() {
        return this.b;
    }

    public final float getIndicatorSelectedSize() {
        return this.d;
    }

    public final float getIndicatorSize() {
        return this.c;
    }

    public final float getIndicatorSpacing() {
        return this.j;
    }

    public final int getIndicatorVisibleCount() {
        return this.f;
    }

    public final C05SU getMDecoration() {
        return this.q;
    }

    public final C1HN3 getMPager() {
        return this.f11742m;
    }

    public final boolean LIZLLL() {
        if (this.o != null) {
            return true;
        }
        return false;
    }

    private final C1HN0 getMSmoothScroller() {
        return (C1HN0) this.i.getValue();
    }

    public final void LJ() {
        if (this.f11742m == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HN1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [X.05SU, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.05SU, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
            @Override // java.lang.Runnable
            public final void run() {
                int itemCount;
                int currentItem;
                int currentItem2;
                AbsRecyclerPagerIndicator absRecyclerPagerIndicator = this.a;
                C1HN3 c1hn3 = absRecyclerPagerIndicator.f11742m;
                int iLJII = 0;
                if (c1hn3 != null) {
                    itemCount = c1hn3.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (itemCount != absRecyclerPagerIndicator.getMAdapter().getItemCount()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < itemCount; i++) {
                        arrayList.add(new PoiPagerIndicator(absRecyclerPagerIndicator.a, absRecyclerPagerIndicator.b, absRecyclerPagerIndicator.c, absRecyclerPagerIndicator.d, absRecyclerPagerIndicator.e, absRecyclerPagerIndicator.j));
                    }
                    AbsPagerIndicatorAdapter mAdapter = absRecyclerPagerIndicator.getMAdapter();
                    mAdapter.getClass();
                    ((ArrayList) mAdapter.e).clear();
                    ((ArrayList) mAdapter.e).addAll(arrayList);
                    mAdapter.notifyDataSetChanged();
                    if (absRecyclerPagerIndicator.k) {
                        float fMax = Math.max(absRecyclerPagerIndicator.f, 3) - 1;
                        float f = (absRecyclerPagerIndicator.c * fMax) + absRecyclerPagerIndicator.d + (fMax * absRecyclerPagerIndicator.j);
                        ViewGroup.LayoutParams layoutParams = absRecyclerPagerIndicator.getLayoutParams();
                        if (layoutParams != null) {
                            if (absRecyclerPagerIndicator.l == 0) {
                                layoutParams.width = (int) f;
                            } else {
                                layoutParams.height = (int) f;
                            }
                        } else {
                            layoutParams = absRecyclerPagerIndicator.l == 0 ? new ViewGroup.LayoutParams((int) f, -2) : new ViewGroup.LayoutParams(-2, (int) f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(absRecyclerPagerIndicator, layoutParams);
                        C05SU c05su = absRecyclerPagerIndicator.q;
                        if (c05su != null) {
                            absRecyclerPagerIndicator.getMRecyclerView().removeItemDecoration(c05su);
                        }
                        RecyclerView mRecyclerView = absRecyclerPagerIndicator.getMRecyclerView();
                        float f2 = 2;
                        ?? r7 = new RecyclerView.ItemDecoration((int) absRecyclerPagerIndicator.j, MathKt__MathJVMKt.roundToInt((f - absRecyclerPagerIndicator.d) / f2), MathKt__MathJVMKt.roundToInt((f - absRecyclerPagerIndicator.d) / f2), 24) { // from class: X.05SU
                            public final int a;
                            public final int b;
                            public final int c;
                            public final boolean d;
                            public final boolean e;

                            {
                                i = (i & 2) != 0 ? 0 : i;
                                i = (i & 4) != 0 ? 0 : i;
                                this.a = i;
                                this.b = i;
                                this.c = i;
                                this.d = false;
                                this.e = false;
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                LinearLayoutManager linearLayoutManager;
                                int childAdapterPosition;
                                int i2;
                                int i3;
                                int i4;
                                int i5;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                super.getItemOffsets(outRect, view, parent, state);
                                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                                if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (childAdapterPosition = parent.getChildAdapterPosition(view)) == -1) {
                                    return;
                                }
                                int orientation = linearLayoutManager.getOrientation();
                                if (orientation != 0) {
                                    if (orientation == 1) {
                                        if (childAdapterPosition == 0) {
                                            if (this.d) {
                                                i4 = this.a + this.b;
                                            } else {
                                                i4 = this.b;
                                            }
                                        } else {
                                            i4 = this.a / 2;
                                        }
                                        outRect.top = i4;
                                        if (childAdapterPosition == state.getItemCount() - 1) {
                                            if (this.e) {
                                                i5 = this.a + this.c;
                                            } else {
                                                i5 = this.c;
                                            }
                                        } else {
                                            i5 = this.a / 2;
                                        }
                                        outRect.bottom = i5;
                                        return;
                                    }
                                    return;
                                }
                                if (childAdapterPosition == 0) {
                                    if (this.d) {
                                        i2 = this.a + this.b;
                                    } else {
                                        i2 = this.b;
                                    }
                                } else {
                                    i2 = this.a / 2;
                                }
                                outRect.left = i2;
                                if (childAdapterPosition == state.getItemCount() - 1) {
                                    if (this.e) {
                                        i3 = this.a + this.c;
                                    } else {
                                        i3 = this.c;
                                    }
                                } else {
                                    i3 = this.a / 2;
                                }
                                outRect.right = i3;
                            }
                        };
                        absRecyclerPagerIndicator.q = r7;
                        mRecyclerView.addItemDecoration(r7);
                        C1HN3 c1hn32 = absRecyclerPagerIndicator.f11742m;
                        if (c1hn32 != null) {
                            currentItem2 = c1hn32.getCurrentItem();
                        } else {
                            currentItem2 = 0;
                        }
                        absRecyclerPagerIndicator.LJFF(currentItem2);
                    } else {
                        C05SU c05su2 = absRecyclerPagerIndicator.q;
                        if (c05su2 != null) {
                            absRecyclerPagerIndicator.getMRecyclerView().removeItemDecoration(c05su2);
                        }
                        RecyclerView mRecyclerView2 = absRecyclerPagerIndicator.getMRecyclerView();
                        ?? r2 = new RecyclerView.ItemDecoration((int) absRecyclerPagerIndicator.j, iLJII, iLJII, 30) { // from class: X.05SU
                            public final int a;
                            public final int b;
                            public final int c;
                            public final boolean d;
                            public final boolean e;

                            {
                                i = (i & 2) != 0 ? 0 : iLJII;
                                i = (i & 4) != 0 ? 0 : iLJII;
                                this.a = i;
                                this.b = i;
                                this.c = i;
                                this.d = false;
                                this.e = false;
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                LinearLayoutManager linearLayoutManager;
                                int childAdapterPosition;
                                int i2;
                                int i3;
                                int i4;
                                int i5;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                super.getItemOffsets(outRect, view, parent, state);
                                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                                if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (childAdapterPosition = parent.getChildAdapterPosition(view)) == -1) {
                                    return;
                                }
                                int orientation = linearLayoutManager.getOrientation();
                                if (orientation != 0) {
                                    if (orientation == 1) {
                                        if (childAdapterPosition == 0) {
                                            if (this.d) {
                                                i4 = this.a + this.b;
                                            } else {
                                                i4 = this.b;
                                            }
                                        } else {
                                            i4 = this.a / 2;
                                        }
                                        outRect.top = i4;
                                        if (childAdapterPosition == state.getItemCount() - 1) {
                                            if (this.e) {
                                                i5 = this.a + this.c;
                                            } else {
                                                i5 = this.c;
                                            }
                                        } else {
                                            i5 = this.a / 2;
                                        }
                                        outRect.bottom = i5;
                                        return;
                                    }
                                    return;
                                }
                                if (childAdapterPosition == 0) {
                                    if (this.d) {
                                        i2 = this.a + this.b;
                                    } else {
                                        i2 = this.b;
                                    }
                                } else {
                                    i2 = this.a / 2;
                                }
                                outRect.left = i2;
                                if (childAdapterPosition == state.getItemCount() - 1) {
                                    if (this.e) {
                                        i3 = this.a + this.c;
                                    } else {
                                        i3 = this.c;
                                    }
                                } else {
                                    i3 = this.a / 2;
                                }
                                outRect.right = i3;
                            }
                        };
                        absRecyclerPagerIndicator.q = r2;
                        mRecyclerView2.addItemDecoration(r2);
                    }
                }
                AbsRecyclerPagerIndicator absRecyclerPagerIndicator2 = this.a;
                C1HN3 c1hn33 = absRecyclerPagerIndicator2.f11742m;
                if (c1hn33 != null) {
                    c1hn33.LIZ();
                }
                C1HN2 c1hn2LIZIZ = absRecyclerPagerIndicator2.LIZIZ();
                C1HN3 c1hn34 = absRecyclerPagerIndicator2.f11742m;
                if (c1hn34 != null) {
                    c1hn34.LIZIZ(c1hn2LIZIZ);
                }
                C1HN3 c1hn35 = absRecyclerPagerIndicator2.f11742m;
                if (c1hn35 != null) {
                    currentItem = c1hn35.getCurrentItem();
                } else {
                    currentItem = 0;
                }
                c1hn2LIZIZ.LIZIZ(0.0f, currentItem);
                C1HN3 c1hn36 = absRecyclerPagerIndicator2.f11742m;
                if (c1hn36 != null) {
                    c1hn36.getCurrentItem();
                }
                C1HN3 c1hn37 = absRecyclerPagerIndicator2.f11742m;
                if (c1hn37 != null) {
                    iLJII = c1hn37.LJII();
                }
                c1hn2LIZIZ.LIZ(iLJII);
            }
        });
    }

    public final AbsPagerIndicatorAdapter getMAdapter() {
        AbsPagerIndicatorAdapter absPagerIndicatorAdapter = this.o;
        if (absPagerIndicatorAdapter != null) {
            return absPagerIndicatorAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final LinearLayoutManager getMLayoutManager() {
        LinearLayoutManager linearLayoutManager = this.p;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
        return null;
    }

    public final RecyclerView getMRecyclerView() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HN4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
    }

    public final void setIndicatorCenterAlign(boolean z) {
        this.k = z;
    }

    public final void setIndicatorOrientation(int i) {
        this.l = i;
    }

    public final void setIndicatorSpacing(float f) {
        this.j = f;
    }

    public final void setMDecoration(C05SU c05su) {
        this.q = c05su;
    }

    public final void setMPager(C1HN3 c1hn3) {
        this.f11742m = c1hn3;
    }

    public final void setMAdapter(AbsPagerIndicatorAdapter absPagerIndicatorAdapter) {
        Intrinsics.checkNotNullParameter(absPagerIndicatorAdapter, "<set-?>");
        this.o = absPagerIndicatorAdapter;
    }

    public final void setMLayoutManager(LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<set-?>");
        this.p = linearLayoutManager;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.n = recyclerView;
    }

    public final void setPager(C1HN3 pager) {
        Intrinsics.checkNotNullParameter(pager, "pager");
        this.f11742m = pager;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HN5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
    }

    public final void LJFF(int i) {
        getMSmoothScroller().setTargetPosition(i);
        getMLayoutManager().startSmoothScroll(getMSmoothScroller());
    }

    public final void setIndicatorEdgeAlphaCount(int i) {
        this.g = i;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            mAdapter.c = i;
            mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_edge_alpha_count");
        }
    }

    public final void setIndicatorVisibleCount(int i) {
        this.f = i;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            mAdapter.b = i;
            mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_visible_count");
        }
    }

    public final void LIZ(final ViewPager2 pager) {
        Intrinsics.checkNotNullParameter(pager, "pager");
        Intrinsics.checkNotNullParameter(this, "indicator");
        final RecyclerView.Adapter adapter = pager.getAdapter();
        if (adapter != null) {
            final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 307);
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0LZD
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    super.onChanged();
                    aLambdaS882S0100000_51.invoke();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    super.onItemRangeInserted(i, i2);
                    aLambdaS882S0100000_51.invoke();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeRemoved(int i, int i2) {
                    super.onItemRangeRemoved(i, i2);
                    aLambdaS882S0100000_51.invoke();
                }
            });
            setPager(new C1HN3() { // from class: X.1Dwt
                public C2276531Dwu LIZ;

                @Override // X.C1HN3
                public final int LJII() {
                    return pager.getScrollState();
                }

                @Override // X.C1HN3
                public final int getCurrentItem() {
                    return pager.getCurrentItem();
                }

                @Override // X.C1HN3
                public final int getItemCount() {
                    return adapter.getItemCount();
                }

                @Override // X.C1HN3
                public final void LIZ() {
                    C2276531Dwu c2276531Dwu = this.LIZ;
                    if (c2276531Dwu != null) {
                        pager.unregisterOnPageChangeCallback(c2276531Dwu);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [X.1Dwu, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
                @Override // X.C1HN3
                public final void LIZIZ(final AbstractC796070V4o callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    ?? r1 = new ViewPager2.OnPageChangeCallback() { // from class: X.1Dwu
                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                        public final void onPageScrollStateChanged(int i) {
                            super.onPageScrollStateChanged(i);
                            callback.LIZ(i);
                        }

                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                        public final void onPageSelected(int i) {
                            super.onPageSelected(i);
                            callback.getClass();
                        }

                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                        public final void onPageScrolled(int i, float f, int i2) {
                            super.onPageScrolled(i, f, i2);
                            callback.LIZIZ(f, i);
                        }
                    };
                    this.LIZ = r1;
                    pager.registerOnPageChangeCallback(r1);
                }
            });
            LJ();
            return;
        }
        throw new IllegalStateException("You must set an adapter to Pager before attach");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.ind1.ba.AbsRecyclerPagerIndicator", "com_ss_android_ugc_aweme_poi_player_ui_indicator_base_AbsRecyclerPagerIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIndicatorEdgeAlpha(float f) {
        if (f < 0.0f || f > 1.0f) {
            f = 0.25f;
        }
        this.h = f;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            mAdapter.d = f;
            mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_edge_alpha");
        }
    }

    public final void setIndicatorColor(int i) {
        this.a = i;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            if (!((ArrayList) mAdapter.e).isEmpty() && ((PoiPagerIndicator) CollectionsKt___CollectionsKt.first((List) mAdapter.e)).getIndicatorColor() != i) {
                Iterator it = ((ArrayList) mAdapter.e).iterator();
                while (it.hasNext()) {
                    ((PoiPagerIndicator) it.next()).setIndicatorColor(i);
                }
                mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_color");
            }
        }
    }

    public final void setIndicatorCornerRadius(float f) {
        this.e = f;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            if (!((ArrayList) mAdapter.e).isEmpty() && ((PoiPagerIndicator) CollectionsKt___CollectionsKt.first((List) mAdapter.e)).getIndicatorRadius() != f) {
                Iterator it = ((ArrayList) mAdapter.e).iterator();
                while (it.hasNext()) {
                    ((PoiPagerIndicator) it.next()).setIndicatorRadius(f);
                }
                mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_radius");
            }
        }
    }

    public final void setIndicatorSelectedColor(int i) {
        this.b = i;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            if (!((ArrayList) mAdapter.e).isEmpty() && ((PoiPagerIndicator) CollectionsKt___CollectionsKt.first((List) mAdapter.e)).getIndicatorSelectedColor() != i) {
                Iterator it = ((ArrayList) mAdapter.e).iterator();
                while (it.hasNext()) {
                    ((PoiPagerIndicator) it.next()).setIndicatorSelectedColor(i);
                }
                mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_selected_color");
            }
        }
    }

    public final void setIndicatorSelectedSize(float f) {
        this.d = f;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            if (!((ArrayList) mAdapter.e).isEmpty() && ((PoiPagerIndicator) CollectionsKt___CollectionsKt.first((List) mAdapter.e)).getIndicatorSelectedSize() != f) {
                Iterator it = ((ArrayList) mAdapter.e).iterator();
                while (it.hasNext()) {
                    ((PoiPagerIndicator) it.next()).setIndicatorSelectedSize(f);
                }
                mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_size");
            }
        }
    }

    public final void setIndicatorSize(float f) {
        this.c = f;
        if (LIZLLL()) {
            AbsPagerIndicatorAdapter mAdapter = getMAdapter();
            if (!((ArrayList) mAdapter.e).isEmpty() && ((PoiPagerIndicator) CollectionsKt___CollectionsKt.first((List) mAdapter.e)).getIndicatorSize() != f) {
                Iterator it = ((ArrayList) mAdapter.e).iterator();
                while (it.hasNext()) {
                    ((PoiPagerIndicator) it.next()).setIndicatorSize(f);
                }
                mAdapter.notifyItemRangeChanged(0, ((ArrayList) mAdapter.e).size(), "pay_loads_indicator_size");
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsRecyclerPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRecyclerPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = -1;
        this.c = UIUtils.dip2Px(context, 5.0f);
        this.d = UIUtils.dip2Px(context, 16.0f);
        this.f = UserPublishActiveness.INVALID_VALUE;
        this.g = 1;
        this.h = 0.25f;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(context, 308));
        this.j = UIUtils.dip2Px(context, 3.0f);
        this.k = true;
        this.l = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409c9, R.attr.__res_0x7f0409ca, R.attr.__res_0x7f0409cb, R.attr.__res_0x7f0409cc, R.attr.__res_0x7f0409cd, R.attr.__res_0x7f0409ce, R.attr.__res_0x7f0409cf, R.attr.__res_0x7f0409d0, R.attr.__res_0x7f0409d1, R.attr.__res_0x7f0409d2, R.attr.__res_0x7f0409d3});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setIndicatorColor(typedArrayObtainStyledAttributes.getColor(1, -1));
            setIndicatorSelectedColor(typedArrayObtainStyledAttributes.getColor(6, -1));
            setIndicatorSize(typedArrayObtainStyledAttributes.getDimension(8, UIUtils.dip2Px(context, 5.0f)));
            setIndicatorSelectedSize(typedArrayObtainStyledAttributes.getDimension(7, UIUtils.dip2Px(context, 16.0f)));
            setIndicatorCornerRadius(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            this.j = typedArrayObtainStyledAttributes.getDimension(9, UIUtils.dip2Px(context, 3.0f));
            this.l = typedArrayObtainStyledAttributes.getInt(5, 1);
            setIndicatorVisibleCount(typedArrayObtainStyledAttributes.getInt(10, UserPublishActiveness.INVALID_VALUE));
            setIndicatorEdgeAlphaCount(typedArrayObtainStyledAttributes.getInt(4, 1));
            setIndicatorEdgeAlpha(typedArrayObtainStyledAttributes.getFloat(3, 0.25f));
            this.k = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        setMLayoutManager(new LinearLayoutManager(context, this.l == 0 ? 0 : 1, false));
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new View.OnTouchListener() { // from class: X.1HN7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(getMLayoutManager());
        PoiRecyclerIndicatorAdapter poiRecyclerIndicatorAdapterLIZJ = LIZJ();
        setMAdapter(poiRecyclerIndicatorAdapterLIZJ);
        recyclerView.setAdapter(poiRecyclerIndicatorAdapterLIZJ);
        setMRecyclerView(recyclerView);
        RecyclerView mRecyclerView = getMRecyclerView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(mRecyclerView, layoutParams);
    }
}
