package com.ss.android.ugc.aweme.search.common.kiwifruit.behavior;

import X.C1227170hvk;
import X.InterfaceC1184090goG;
import X.InterfaceC1227250hvs;
import X.RunnableC1227190hvm;
import X.RunnableC1227210hvo;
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
import com.ss.android.ugc.aweme.discover.commodity.view.SearchGridCoordinatorLayout;
import com.ss.android.ugc.aweme.search.common.kiwifruit.KiwiFruitHandlerKt;
import com.ss.android.ugc.aweme.search.common.kiwifruit.behavior.KiwiFruitBasicBehavior;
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
    public boolean A;
    public WeakReference<View> B;
    public final Set<InterfaceC1227250hvs> C;
    public Boolean D;
    public int E;
    public Function2<? super Integer, ? super int[], Unit> F;
    public long G;
    public RunnableC1227210hvo H;
    public final C1227170hvk I;
    public int a;
    public boolean b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f12046m;
    public int n;
    public int o;
    public int p;
    public WeakReference<View> q;
    public ViewDragHelper r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12047t;
    public int u;
    public int v;
    public boolean w;
    public final int x;
    public final int y;
    public VelocityTracker z;

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.n;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hvk] */
    public KiwiFruitBasicBehavior() {
        this.a = 4;
        this.b = true;
        this.f = true;
        this.v = -1;
        this.w = true;
        this.C = new LinkedHashSet();
        this.I = new ViewDragHelper.Callback(this) { // from class: X.0hvk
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
                if (!kiwiFruitBasicBehavior.d && !kiwiFruitBasicBehavior.e) {
                    return kiwiFruitBasicBehavior.p;
                }
                return kiwiFruitBasicBehavior.f12046m;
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
                ViewDragHelper viewDragHelper = kiwiFruitBasicBehavior2.r;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.B;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i2 = (kiwiFruitBasicBehavior = this.LIZ).f12047t) - kiwiFruitBasicBehavior.u) == 0) {
                    return false;
                }
                if ((kiwiFruitBasicBehavior.a != 4 || (!kiwiFruitBasicBehavior.d && i3 >= 0)) && LIZ(kiwiFruitBasicBehavior.s, i2, -i3, child) != null) {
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
                if (!kiwiFruitBasicBehavior.d && !kiwiFruitBasicBehavior.e) {
                    i3 = kiwiFruitBasicBehavior.p;
                } else {
                    i3 = kiwiFruitBasicBehavior.f12046m;
                }
                return RangesKt___RangesKt.coerceIn(i, kiwiFruitBasicBehavior.getExpandedOffset(), i3);
            }

            public final View LIZ(int i, int i2, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.r;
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
        return this.f12046m / 2;
    }

    public final void setFitToContents(boolean z) {
        int i;
        int iMax;
        if (this.b != z) {
            this.b = z;
            if (this.q != null) {
                if (z) {
                    iMax = Math.max(this.f12046m - this.l, this.n);
                } else {
                    iMax = this.f12046m - this.l;
                }
                this.p = iMax;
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
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && (view = weakReference.get()) != null) {
            int i2 = this.p;
            if (i > i2) {
                expandedOffset = this.f12046m - i2;
            } else {
                expandedOffset = i2 - getExpandedOffset();
            }
            if (this.e) {
                expandedOffset = this.p - getExpandedOffset();
            }
            for (InterfaceC1227250hvs interfaceC1227250hvs : this.C) {
                interfaceC1227250hvs.LIZ(view);
                if (this.b) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(expandedOffset - (this.p - i), expandedOffset);
                    interfaceC1227250hvs.LIZIZ(iCoerceAtMost, iCoerceAtMost, expandedOffset);
                } else {
                    interfaceC1227250hvs.LIZIZ(RangesKt___RangesKt.coerceAtMost(expandedOffset - (this.p - i), this.o), RangesKt___RangesKt.coerceAtMost(expandedOffset - (this.p - i), expandedOffset), this.o);
                }
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<View> weakReference;
        final View view;
        if (i == -2) {
            if (this.h > 0) {
                this.i = true;
            } else {
                return;
            }
        } else if (i == -1) {
            if (this.j) {
                return;
            }
            this.h = 0;
            this.i = false;
            this.j = true;
        } else {
            if (!this.i && !this.j && this.c == i) {
                return;
            }
            this.j = false;
            this.h = 0;
            this.i = false;
            this.c = Math.max(0, i);
            this.p = this.f12046m - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.q) != null && (view = weakReference.get()) != null) {
            final int i3 = this.a;
            view.requestLayout();
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hvq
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
            kiwiFruitBasicBehavior.G = System.currentTimeMillis();
        }
        if (kiwiFruitBasicBehavior.a != i) {
            kiwiFruitBasicBehavior.a = i;
            WeakReference<View> weakReference = kiwiFruitBasicBehavior.q;
            if (weakReference != null && (view = weakReference.get()) != null) {
                Iterator<InterfaceC1227250hvs> it = kiwiFruitBasicBehavior.C.iterator();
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
        if (this.j) {
            i = -1;
        } else {
            i = this.c;
        }
        return new KiwiSavedState(parcelableOnSaveInstanceState, i2, i, this.b, this.d, this.g, this.f);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0hvo] */
    public final void LJII(final int i, final boolean z) {
        final View view;
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<View> weakReference2 = this.q;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                RunnableC1227210hvo runnableC1227210hvo = this.H;
                if (runnableC1227210hvo != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, runnableC1227210hvo);
                    this.H = null;
                }
                this.H = new Runnable(this) { // from class: X.0hvo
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
                        if (Intrinsics.areEqual(kiwiFruitBasicBehavior.H, view)) {
                            this.a.H = null;
                        }
                        this.a.LJIIJ(i, view, z);
                    }
                };
                if (view.getParent() != null && view.getParent().isLayoutRequested() && view.isAttachedToWindow()) {
                    TimonTransmit.android_view_View_post(view, this.H);
                    return;
                }
                RunnableC1227210hvo runnableC1227210hvo2 = this.H;
                if (runnableC1227210hvo2 == null) {
                    return;
                }
                runnableC1227210hvo2.run();
                return;
            }
            return;
        }
        if (this.a == i) {
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.d && i == 5)) {
            this.a = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hvk] */
    public KiwiFruitBasicBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = true;
        this.f = true;
        this.v = -1;
        this.w = true;
        this.C = new LinkedHashSet();
        this.I = new ViewDragHelper.Callback(this) { // from class: X.0hvk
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
                if (!kiwiFruitBasicBehavior.d && !kiwiFruitBasicBehavior.e) {
                    return kiwiFruitBasicBehavior.p;
                }
                return kiwiFruitBasicBehavior.f12046m;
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
                ViewDragHelper viewDragHelper = kiwiFruitBasicBehavior2.r;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.B;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i22 = (kiwiFruitBasicBehavior = this.LIZ).f12047t) - kiwiFruitBasicBehavior.u) == 0) {
                    return false;
                }
                if ((kiwiFruitBasicBehavior.a != 4 || (!kiwiFruitBasicBehavior.d && i3 >= 0)) && LIZ(kiwiFruitBasicBehavior.s, i22, -i3, child) != null) {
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
                if (!kiwiFruitBasicBehavior.d && !kiwiFruitBasicBehavior.e) {
                    i3 = kiwiFruitBasicBehavior.p;
                } else {
                    i3 = kiwiFruitBasicBehavior.f12046m;
                }
                return RangesKt___RangesKt.coerceIn(i2, kiwiFruitBasicBehavior.getExpandedOffset(), i3);
            }

            public final View LIZ(int i2, int i22, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.r;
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
        if (this.d != z) {
            this.d = z;
            if (!z && this.a == 5) {
                LJII(4, true);
            }
        }
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.g = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.x = viewConfiguration.getScaledMinimumFlingVelocity();
        this.y = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void LJIIJ(int i, View view, boolean z) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.p;
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (i == 6) {
            expandedOffset = this.o;
            if (this.b && expandedOffset <= (i2 = this.n)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 5 && this.d) {
            expandedOffset = this.f12046m;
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
        ViewDragHelper viewDragHelper = this.r;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            LJIIIIZZ(this, 2);
            ViewCompat.postOnAnimation(view, new RunnableC1227190hvm(this, view, i));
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
        this.f = kiwiSavedState.f;
        setPeekHeight(kiwiSavedState.b);
        setFitToContents(kiwiSavedState.c);
        boolean z = kiwiSavedState.d;
        int i = 4;
        if (this.d != z) {
            this.d = z;
            if (!z && this.a == 5) {
                LJII(4, true);
            }
        }
        this.g = kiwiSavedState.e;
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
        if (this.f && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.s = (int) event.getX();
            this.f12047t = (int) event.getY();
            if (actionMasked == 0) {
                this.v = -1;
                VelocityTracker velocityTracker = this.z;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.z = null;
            }
            if (this.z == null) {
                this.z = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.z;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.v = -1;
                    if (!this.w) {
                        this.w = true;
                        return false;
                    }
                }
            } else {
                this.v = event.getPointerId(event.getActionIndex());
                int y = (int) event.getY();
                this.u = y;
                this.A = false;
                this.B = null;
                if (!parent.isPointInChildBounds(child, this.s, y)) {
                    this.w = false;
                }
            }
            if (!this.w || (viewDragHelper = this.r) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.w = false;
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
        this.f12046m = parent.getHeight();
        if (this.i) {
            if (this.k == 0) {
                InterfaceC1184090goG.B1.getClass();
                this.k = KiwiFruitHandlerKt.LIZ;
            }
            this.l = RangesKt___RangesKt.coerceAtLeast(this.f12046m - this.h, this.k);
        } else if (this.j) {
            if (this.k == 0) {
                this.k = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.l = Math.max(this.k, this.f12046m - ((parent.getWidth() * 9) / 16));
        } else {
            this.l = this.c;
        }
        this.n = Math.max(0, this.f12046m - child.getHeight());
        this.o = LJI(parent);
        if (this.b) {
            iMax = Math.max(this.f12046m - this.l, this.n);
        } else {
            iMax = this.f12046m - this.l;
        }
        this.p = iMax;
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
                ViewCompat.offsetTopAndBottom(child, this.f12046m);
                break;
            case 6:
                ViewCompat.offsetTopAndBottom(child, this.o);
                break;
        }
        this.q = new WeakReference<>(child);
        if (this.r == null) {
            this.r = LJFF(parent, this.I);
        }
        this.E = parent.getHeight() - this.l;
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f || !child.isShown()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && this.a == 1) {
            return true;
        }
        this.s = (int) event.getX();
        this.f12047t = (int) event.getY();
        ViewDragHelper viewDragHelper = null;
        if (actionMasked == 0) {
            this.v = -1;
            VelocityTracker velocityTracker = this.z;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.z = null;
        }
        if (this.z == null) {
            this.z = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.z;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.r;
        if (viewDragHelper2 != null) {
            viewDragHelper2.processTouchEvent(event);
        }
        if (this.w && actionMasked == 2) {
            int iAbs = Math.abs(this.u - this.f12047t);
            ViewDragHelper viewDragHelper3 = this.r;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper3 = null;
            }
            if (iAbs >= viewDragHelper3.getTouchSlop()) {
                ViewDragHelper viewDragHelper4 = this.r;
                if (viewDragHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper = viewDragHelper4;
                }
                viewDragHelper.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
        }
        return this.w;
    }

    public final void LJIIIZ(float f, View view, boolean z) {
        boolean z2;
        int i;
        boolean zSmoothSlideViewTo;
        int i2 = 0;
        if (Math.abs(f) > this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 3;
        if (!Intrinsics.areEqual(this.D, Boolean.TRUE)) {
            if (this.b) {
                i2 = this.n;
            }
        } else if (z2 && f < 0.0f) {
            if (this.b) {
                i2 = this.n;
            } else {
                int top = view.getTop();
                i = this.o;
                if (top > i) {
                    i3 = 6;
                    i2 = i;
                }
            }
        } else if (this.d && (this.g || (view.getTop() >= this.p && Math.abs((view.getTop() + (0.1f * f)) - this.p) / this.c > 0.5f))) {
            i2 = this.f12046m;
            i3 = 5;
        } else if (z2 && f > 0.0f) {
            if (this.b) {
                i2 = this.p;
            } else {
                int top2 = view.getTop();
                i = this.o;
                if (top2 > i) {
                    i2 = this.p;
                }
                i3 = 6;
                i2 = i;
            }
            i3 = 4;
        } else {
            int top3 = view.getTop();
            if (this.b) {
                if (Math.abs(top3 - this.n) < Math.abs(top3 - this.p)) {
                    i2 = this.n;
                } else {
                    i2 = this.p;
                    i3 = 4;
                }
            } else {
                int i4 = this.o;
                if (top3 < i4) {
                    if (top3 >= Math.abs(top3 - this.p)) {
                        i = this.o;
                    }
                } else if (Math.abs(top3 - i4) < Math.abs(top3 - this.p)) {
                    i = this.o;
                } else {
                    i2 = this.p;
                    i3 = 4;
                }
                i3 = 6;
                i2 = i;
            }
        }
        ViewDragHelper viewDragHelper = null;
        if (z) {
            ViewDragHelper viewDragHelper2 = this.r;
            if (viewDragHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper2;
            }
            zSmoothSlideViewTo = viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2);
        } else {
            ViewDragHelper viewDragHelper3 = this.r;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper3;
            }
            zSmoothSlideViewTo = viewDragHelper.settleCapturedViewAt(view.getLeft(), i2);
        }
        if (zSmoothSlideViewTo) {
            LJIIIIZZ(this, 2);
            ViewCompat.postOnAnimation(view, new RunnableC1227190hvm(this, view, i3));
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
        WeakReference<View> weakReference = this.B;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (Intrinsics.areEqual(target, view) && this.A) {
            VelocityTracker velocityTracker = this.z;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.y);
                yVelocity = velocityTracker.getYVelocity(this.v);
            } else {
                yVelocity = 0.0f;
            }
            LJIIIZ(yVelocity, child, true);
            this.A = false;
            this.B = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f) {
            WeakReference<View> weakReference = this.B;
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
        this.A = false;
        if (this.f) {
            WeakReference<View> weakReference = this.q;
            View view = null;
            if (weakReference != null) {
                view = weakReference.get();
            }
            if (Intrinsics.areEqual(view, directTargetChild) && (i & 2) != 0) {
                this.B = new WeakReference<>(target);
                if ((coordinatorLayout instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) coordinatorLayout) != null && (currentEvent = searchGridCoordinatorLayout.getCurrentEvent()) != null && (velocityTracker = this.z) != null) {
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
        WeakReference<View> weakReference = this.B;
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
            Function2<? super Integer, ? super int[], Unit> function2 = this.F;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i2), consumed);
            }
        } else if (i2 < 0 && !target.canScrollVertically(-1)) {
            int i6 = this.p;
            if (i4 > i6 && !this.d && !this.e) {
                int i7 = top - i6;
                consumed[1] = i7;
                ViewCompat.offsetTopAndBottom(child, -i7);
                LJIIIIZZ(this, 4);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                LJIIIIZZ(this, 1);
            }
            Function2<? super Integer, ? super int[], Unit> function22 = this.F;
            if (function22 != null) {
                function22.invoke(Integer.valueOf(i2), consumed);
            }
        }
        if (i5 != consumed[1] && (coordinatorLayout instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) coordinatorLayout) != null && (currentEvent = searchGridCoordinatorLayout.getCurrentEvent()) != null && (velocityTracker = this.z) != null) {
            velocityTracker.addMovement(currentEvent);
        }
        dispatchOnSlide(child.getTop());
        this.A = true;
    }
}
