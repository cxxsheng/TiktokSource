package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior;

import X.C1227160hvj;
import X.InterfaceC1227240hvr;
import X.RunnableC1227180hvl;
import X.RunnableC1227200hvn;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBasicBehavior;
import com.ss.android.ugc.aweme.discover.commodity.view.SearchGridCoordinatorLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class KiwiFruitBasicBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public VelocityTracker A;
    public boolean B;
    public WeakReference<View> C;
    public final Set<InterfaceC1227240hvr> D;
    public Boolean E;
    public int F;
    public Function2<? super Integer, ? super int[], Unit> G;
    public long H;
    public RunnableC1227200hvn I;

    /* renamed from: J, reason: collision with root package name */
    public final C1227160hvj f9390J;
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9391m;
    public int n;
    public int o;
    public int p;
    public int q;
    public WeakReference<View> r;
    public ViewDragHelper s;

    /* renamed from: t, reason: collision with root package name */
    public int f9392t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public final int y;
    public final int z;

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.o;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hvj] */
    public KiwiFruitBasicBehavior() {
        this.a = 4;
        this.b = true;
        this.g = true;
        this.w = -1;
        this.x = true;
        this.D = new LinkedHashSet();
        this.f9390J = new ViewDragHelper.Callback(this) { // from class: X.0hvj
            public final /* synthetic */ KiwiFruitBasicBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    KiwiFruitBasicBehavior.LJIIIIZZ(this.LIZ, 1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.LIZ;
                if (!kiwiFruitBasicBehavior.e && !kiwiFruitBasicBehavior.f) {
                    return kiwiFruitBasicBehavior.q;
                }
                return kiwiFruitBasicBehavior.n;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior;
                int i2;
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior2 = this.LIZ;
                if (kiwiFruitBasicBehavior2.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = kiwiFruitBasicBehavior2.s;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.C;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i2 = (kiwiFruitBasicBehavior = this.LIZ).u) - kiwiFruitBasicBehavior.v) == 0) {
                    return false;
                }
                if ((kiwiFruitBasicBehavior.a != 4 || (!kiwiFruitBasicBehavior.e && i3 >= 0)) && LIZ(kiwiFruitBasicBehavior.f9392t, i2, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJIIIZ(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.LIZ;
                if (!kiwiFruitBasicBehavior.e && !kiwiFruitBasicBehavior.f) {
                    i3 = kiwiFruitBasicBehavior.q;
                } else {
                    i3 = kiwiFruitBasicBehavior.n;
                }
                return RangesKt___RangesKt.coerceIn(i, kiwiFruitBasicBehavior.getExpandedOffset(), i3);
            }

            public final View LIZ(int i, int i2, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.s;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i, i2)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                View viewLIZ = LIZ(i - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                if (viewLIZ != null) {
                                    return viewLIZ;
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public int LJI(CoordinatorLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.n / 2;
    }

    public final void setFitToContents(boolean z) {
        int i;
        int iMax;
        if (this.b != z) {
            this.b = z;
            if (this.r != null) {
                if (z) {
                    iMax = Math.max(this.n - this.f9391m, this.o);
                } else {
                    iMax = this.n - this.f9391m;
                }
                this.q = iMax;
            }
            if (this.b && this.a == 6) {
                i = 3;
            } else {
                i = this.a;
            }
            LJIIIIZZ(this, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        View view;
        int expandedOffset;
        int expandedOffset2;
        WeakReference<View> weakReference = this.r;
        if (weakReference != null && (view = weakReference.get()) != null) {
            int i2 = this.q;
            if (i > i2) {
                expandedOffset = this.n - i2;
            } else {
                expandedOffset = i2 - getExpandedOffset();
            }
            if (this.f) {
                expandedOffset2 = this.q - getExpandedOffset();
            } else {
                expandedOffset2 = expandedOffset;
            }
            for (InterfaceC1227240hvr interfaceC1227240hvr : this.D) {
                interfaceC1227240hvr.onSlide(view, this.q - i, expandedOffset, (r0 - i) / expandedOffset);
                if (this.b && !this.c) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(expandedOffset2 - (this.q - i), expandedOffset2);
                    interfaceC1227240hvr.onKiwiSlide(iCoerceAtMost, iCoerceAtMost, expandedOffset2, (this.q - i) / expandedOffset2);
                } else {
                    int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(expandedOffset2 - (this.q - i), this.p);
                    int iCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(expandedOffset2 - (this.q - i), expandedOffset2);
                    int i3 = this.p;
                    interfaceC1227240hvr.onKiwiSlide(iCoerceAtMost2, iCoerceAtMost3, i3, iCoerceAtMost2 / i3);
                }
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<View> weakReference;
        final View view;
        if (i == -2) {
            if (this.i > 0) {
                this.j = true;
            } else {
                return;
            }
        } else if (i == -1) {
            if (this.k) {
                return;
            }
            this.i = 0;
            this.j = false;
            this.k = true;
        } else {
            if (!this.j && !this.k && this.d == i) {
                return;
            }
            this.k = false;
            this.i = 0;
            this.j = false;
            this.d = Math.max(0, i);
            this.q = this.n - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.r) != null && (view = weakReference.get()) != null) {
            final int i3 = this.a;
            view.requestLayout();
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hvp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this;
                    int i5 = kiwiFruitBasicBehavior.a;
                    if (i4 == i5) {
                        kiwiFruitBasicBehavior.LJIIJ(i5, view, false);
                    }
                }
            });
        }
    }

    public ViewDragHelper LJFF(ViewGroup forParent, ViewDragHelper.Callback cb) {
        Intrinsics.checkNotNullParameter(forParent, "forParent");
        Intrinsics.checkNotNullParameter(cb, "cb");
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(forParent, cb);
        Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(...)");
        return viewDragHelperCreate;
    }

    public static void LJIIIIZZ(KiwiFruitBasicBehavior kiwiFruitBasicBehavior, int i) {
        View view;
        kiwiFruitBasicBehavior.getClass();
        if (i != 2 && i != 1) {
            kiwiFruitBasicBehavior.H = System.currentTimeMillis();
        }
        if (kiwiFruitBasicBehavior.a != i) {
            kiwiFruitBasicBehavior.a = i;
            WeakReference<View> weakReference = kiwiFruitBasicBehavior.r;
            if (weakReference != null && (view = weakReference.get()) != null) {
                Iterator<InterfaceC1227240hvr> it = kiwiFruitBasicBehavior.D.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(view, i);
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = Bundle.EMPTY;
        }
        int i2 = this.a;
        if (this.k) {
            i = -1;
        } else {
            i = this.d;
        }
        return new KiwiSavedState(parcelableOnSaveInstanceState, i2, i, this.b, this.e, this.h, this.g);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0hvn] */
    public final void LJII(final int i, final boolean z) {
        final View view;
        WeakReference<View> weakReference = this.r;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<View> weakReference2 = this.r;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                RunnableC1227200hvn runnableC1227200hvn = this.I;
                if (runnableC1227200hvn != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, runnableC1227200hvn);
                    this.I = null;
                }
                this.I = new Runnable(this) { // from class: X.0hvn
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ KiwiFruitBasicBehavior<V> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.a;
                        int i2 = kiwiFruitBasicBehavior.a;
                        int i3 = i;
                        if (i2 == i3) {
                            kiwiFruitBasicBehavior.LJIIJ(i3, view, false);
                            return;
                        }
                        if (Intrinsics.areEqual(kiwiFruitBasicBehavior.I, view)) {
                            this.a.I = null;
                        }
                        this.a.LJIIJ(i, view, z);
                    }
                };
                if (view.getParent() != null && view.getParent().isLayoutRequested() && view.isAttachedToWindow()) {
                    TimonTransmit.android_view_View_post(view, this.I);
                    return;
                }
                RunnableC1227200hvn runnableC1227200hvn2 = this.I;
                if (runnableC1227200hvn2 == null) {
                    return;
                }
                runnableC1227200hvn2.run();
                return;
            }
            return;
        }
        if (this.a == i) {
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.e && i == 5)) {
            this.a = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hvj] */
    public KiwiFruitBasicBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = true;
        this.g = true;
        this.w = -1;
        this.x = true;
        this.D = new LinkedHashSet();
        this.f9390J = new ViewDragHelper.Callback(this) { // from class: X.0hvj
            public final /* synthetic */ KiwiFruitBasicBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    KiwiFruitBasicBehavior.LJIIIIZZ(this.LIZ, 1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.LIZ;
                if (!kiwiFruitBasicBehavior.e && !kiwiFruitBasicBehavior.f) {
                    return kiwiFruitBasicBehavior.q;
                }
                return kiwiFruitBasicBehavior.n;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i2) {
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior;
                int i22;
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior2 = this.LIZ;
                if (kiwiFruitBasicBehavior2.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = kiwiFruitBasicBehavior2.s;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.C;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i22 = (kiwiFruitBasicBehavior = this.LIZ).u) - kiwiFruitBasicBehavior.v) == 0) {
                    return false;
                }
                if ((kiwiFruitBasicBehavior.a != 4 || (!kiwiFruitBasicBehavior.e && i3 >= 0)) && LIZ(kiwiFruitBasicBehavior.f9392t, i22, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i2, int i22) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJIIIZ(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i2, int i22) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                KiwiFruitBasicBehavior<V> kiwiFruitBasicBehavior = this.LIZ;
                if (!kiwiFruitBasicBehavior.e && !kiwiFruitBasicBehavior.f) {
                    i3 = kiwiFruitBasicBehavior.q;
                } else {
                    i3 = kiwiFruitBasicBehavior.n;
                }
                return RangesKt___RangesKt.coerceIn(i2, kiwiFruitBasicBehavior.getExpandedOffset(), i3);
            }

            public final View LIZ(int i2, int i22, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.s;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i2, i22)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                View viewLIZ = LIZ(i2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i22 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                if (viewLIZ != null) {
                                    return viewLIZ;
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i2, int i22, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        setPeekHeight((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1) : i);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (this.e != z) {
            this.e = z;
            if (!z && this.a == 5) {
                LJII(4, true);
            }
        }
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.h = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.z = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void LJIIJ(int i, View view, boolean z) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.q;
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (i == 6) {
            expandedOffset = this.p;
            if (this.b && expandedOffset <= (i2 = this.o)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 5 && this.e) {
            expandedOffset = this.n;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (!z) {
            ViewCompat.offsetTopAndBottom(view, expandedOffset - view.getTop());
            LJIIIIZZ(this, i);
            dispatchOnSlide(expandedOffset);
            return;
        }
        ViewDragHelper viewDragHelper = this.s;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            LJIIIIZZ(this, 2);
            ViewCompat.postOnAnimation(view, new RunnableC1227180hvl(this, view, i));
        } else {
            LJIIIIZZ(this, i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        KiwiSavedState kiwiSavedState = (KiwiSavedState) state;
        Parcelable superState = kiwiSavedState.getSuperState();
        if (superState == null) {
            superState = Bundle.EMPTY;
        }
        super.onRestoreInstanceState(parent, child, superState);
        this.g = kiwiSavedState.f;
        setPeekHeight(kiwiSavedState.b);
        setFitToContents(kiwiSavedState.c);
        boolean z = kiwiSavedState.d;
        int i = 4;
        if (this.e != z) {
            this.e = z;
            if (!z && this.a == 5) {
                LJII(4, true);
            }
        }
        this.h = kiwiSavedState.e;
        int i2 = kiwiSavedState.a;
        if (i2 != 1 && i2 != 2) {
            i = i2;
        }
        this.a = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.f9392t = (int) event.getX();
            this.u = (int) event.getY();
            if (actionMasked == 0) {
                this.w = -1;
                VelocityTracker velocityTracker = this.A;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.A = null;
            }
            if (this.A == null) {
                this.A = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.A;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.w = -1;
                    if (!this.x) {
                        this.x = true;
                        return false;
                    }
                }
            } else {
                this.w = event.getPointerId(event.getActionIndex());
                int y = (int) event.getY();
                this.v = y;
                this.B = false;
                this.C = null;
                if (!parent.isPointInChildBounds(child, this.f9392t, y)) {
                    this.x = false;
                }
            }
            if (!this.x || (viewDragHelper = this.s) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.x = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int iMax;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (parent.getFitsSystemWindows() && !child.getFitsSystemWindows()) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        this.n = parent.getHeight();
        if (this.j) {
            if (this.l == 0) {
                this.l = KiwiFruitHandler.Companion.getPeekMinHeight();
            }
            this.f9391m = RangesKt___RangesKt.coerceAtLeast(this.n - this.i, this.l);
        } else if (this.k) {
            if (this.l == 0) {
                this.l = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.f9391m = Math.max(this.l, this.n - ((parent.getWidth() * 9) / 16));
        } else {
            this.f9391m = this.d;
        }
        this.o = Math.max(0, this.n - child.getHeight());
        this.p = LJI(parent);
        if (this.b) {
            iMax = Math.max(this.n - this.f9391m, this.o);
        } else {
            iMax = this.n - this.f9391m;
        }
        this.q = iMax;
        switch (this.a) {
            case 1:
            case 2:
                ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                break;
            case 3:
                ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
                break;
            case 4:
                ViewCompat.offsetTopAndBottom(child, iMax);
                break;
            case 5:
                ViewCompat.offsetTopAndBottom(child, this.n);
                break;
            case 6:
                ViewCompat.offsetTopAndBottom(child, this.p);
                break;
        }
        this.r = new WeakReference<>(child);
        if (this.s == null) {
            this.s = LJFF(parent, this.f9390J);
        }
        this.F = parent.getHeight() - this.f9391m;
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g || !child.isShown()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && this.a == 1) {
            return true;
        }
        this.f9392t = (int) event.getX();
        this.u = (int) event.getY();
        ViewDragHelper viewDragHelper = null;
        if (actionMasked == 0) {
            this.w = -1;
            VelocityTracker velocityTracker = this.A;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.A = null;
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.A;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.s;
        if (viewDragHelper2 != null) {
            viewDragHelper2.processTouchEvent(event);
        }
        if (this.x && actionMasked == 2) {
            int iAbs = Math.abs(this.v - this.u);
            ViewDragHelper viewDragHelper3 = this.s;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper3 = null;
            }
            if (iAbs >= viewDragHelper3.getTouchSlop()) {
                ViewDragHelper viewDragHelper4 = this.s;
                if (viewDragHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper = viewDragHelper4;
                }
                viewDragHelper.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
        }
        return this.x;
    }

    public final void LJIIIZ(float f, View view, boolean z) {
        boolean z2;
        int i;
        boolean zSmoothSlideViewTo;
        int i2 = 0;
        if (Math.abs(f) > this.y) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 3;
        if (!Intrinsics.areEqual(this.E, Boolean.TRUE)) {
            if (this.b) {
                i2 = this.o;
            }
        } else if (z2 && f < 0.0f) {
            if (this.b) {
                i2 = this.o;
            } else {
                int top = view.getTop();
                i = this.p;
                if (top > i) {
                    i3 = 6;
                    i2 = i;
                }
            }
        } else if (this.e && (this.h || (view.getTop() >= this.q && Math.abs((view.getTop() + (0.1f * f)) - this.q) / this.d > 0.5f))) {
            i2 = this.n;
            i3 = 5;
        } else if (z2 && f > 0.0f) {
            if (this.b) {
                i2 = this.q;
            } else {
                int top2 = view.getTop();
                i = this.p;
                if (top2 > i) {
                    i2 = this.q;
                }
                i3 = 6;
                i2 = i;
            }
            i3 = 4;
        } else {
            int top3 = view.getTop();
            if (this.b) {
                if (Math.abs(top3 - this.o) < Math.abs(top3 - this.q)) {
                    i2 = this.o;
                } else {
                    i2 = this.q;
                    i3 = 4;
                }
            } else {
                int i4 = this.p;
                if (top3 < i4) {
                    if (top3 >= Math.abs(top3 - this.q)) {
                        i = this.p;
                    }
                } else if (Math.abs(top3 - i4) < Math.abs(top3 - this.q)) {
                    i = this.p;
                } else {
                    i2 = this.q;
                    i3 = 4;
                }
                i3 = 6;
                i2 = i;
            }
        }
        ViewDragHelper viewDragHelper = null;
        if (z) {
            ViewDragHelper viewDragHelper2 = this.s;
            if (viewDragHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper2;
            }
            zSmoothSlideViewTo = viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2);
        } else {
            ViewDragHelper viewDragHelper3 = this.s;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper3;
            }
            zSmoothSlideViewTo = viewDragHelper.settleCapturedViewAt(view.getLeft(), i2);
        }
        if (zSmoothSlideViewTo) {
            LJIIIIZZ(this, 2);
            ViewCompat.postOnAnimation(view, new RunnableC1227180hvl(this, view, i3));
        } else {
            LJIIIIZZ(this, i3);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        View view;
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (child.getTop() == getExpandedOffset()) {
            LJIIIIZZ(this, 3);
            return;
        }
        WeakReference<View> weakReference = this.C;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (Intrinsics.areEqual(target, view) && this.B) {
            VelocityTracker velocityTracker = this.A;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.z);
                yVelocity = velocityTracker.getYVelocity(this.w);
            } else {
                yVelocity = 0.0f;
            }
            LJIIIZ(yVelocity, child, true);
            this.B = false;
            this.C = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.g) {
            WeakReference<View> weakReference = this.C;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (Intrinsics.areEqual(target, view)) {
                if (this.a != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        SearchGridCoordinatorLayout searchGridCoordinatorLayout;
        MotionEvent currentEvent;
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.B = false;
        if (this.g) {
            WeakReference<View> weakReference = this.r;
            View view = null;
            if (weakReference != null) {
                view = weakReference.get();
            }
            if (Intrinsics.areEqual(view, directTargetChild) && (i & 2) != 0) {
                this.C = new WeakReference<>(target);
                if ((coordinatorLayout instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) coordinatorLayout) != null && (currentEvent = searchGridCoordinatorLayout.getCurrentEvent()) != null && (velocityTracker = this.A) != null) {
                    velocityTracker.addMovement(currentEvent);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        SearchGridCoordinatorLayout searchGridCoordinatorLayout;
        MotionEvent currentEvent;
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.C;
        View view = null;
        if (weakReference != null) {
            view = weakReference.get();
        }
        if (!Intrinsics.areEqual(target, view)) {
            return;
        }
        int top = child.getTop();
        int i4 = top - i2;
        int i5 = consumed[1];
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                consumed[1] = expandedOffset;
                ViewCompat.offsetTopAndBottom(child, -expandedOffset);
                LJIIIIZZ(this, 3);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                LJIIIIZZ(this, 1);
            }
            Function2<? super Integer, ? super int[], Unit> function2 = this.G;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i2), consumed);
            }
        } else if (i2 < 0 && !target.canScrollVertically(-1)) {
            int i6 = this.q;
            if (i4 > i6 && !this.e && !this.f) {
                int i7 = top - i6;
                consumed[1] = i7;
                ViewCompat.offsetTopAndBottom(child, -i7);
                LJIIIIZZ(this, 4);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                LJIIIIZZ(this, 1);
            }
            Function2<? super Integer, ? super int[], Unit> function22 = this.G;
            if (function22 != null) {
                function22.invoke(Integer.valueOf(i2), consumed);
            }
        }
        if (i5 != consumed[1] && (coordinatorLayout instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) coordinatorLayout) != null && (currentEvent = searchGridCoordinatorLayout.getCurrentEvent()) != null && (velocityTracker = this.A) != null) {
            velocityTracker.addMovement(currentEvent);
        }
        dispatchOnSlide(child.getTop());
        this.B = true;
    }
}
