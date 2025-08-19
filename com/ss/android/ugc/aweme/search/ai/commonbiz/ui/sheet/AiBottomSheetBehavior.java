package com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet;

import X.AbstractC1204590hLK;
import X.AbstractC1227330hw0;
import X.C1227290hvw;
import X.C1227300hvx;
import X.C1227310hvy;
import X.C1227360hw3;
import X.C1227400hw7;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AiBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public int A;
    public boolean B;
    public Map<View, Integer> C;
    public final boolean D;
    public boolean E;
    public final boolean F;
    public final int G;
    public final C1227300hvx H;
    public final C1227310hvy I;

    /* renamed from: J, reason: collision with root package name */
    public int f12000J;
    public boolean a;
    public final int b;
    public final float c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12001m;
    public int n;
    public int o;
    public C1227400hw7 p;
    public C1227290hvw q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12002t;
    public int u;
    public WeakReference<V> v;
    public WeakReference<View> w;
    public final ArrayList<AbstractC1204590hLK> x;
    public VelocityTracker y;
    public int z;

    public enum DirectionY {
        T2B,
        B2T,
        NO
    }

    public final int getExpandedOffset() {
        if (this.a) {
            return this.h;
        }
        return 0;
    }

    public final float LJFF() {
        WeakReference<V> weakReference = this.v;
        if (weakReference != null && weakReference.get() != null) {
            return LJI(this.v.get().getTop());
        }
        return -1.0f;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hvx] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hvy] */
    public AiBottomSheetBehavior() {
        this.a = true;
        this.b = -1;
        this.l = true;
        this.n = 4;
        this.o = 4;
        this.x = new ArrayList<>();
        this.D = true;
        this.E = false;
        this.F = true;
        this.G = 1500;
        this.H = new AbstractC1227330hw0() { // from class: X.0hvx
            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                if (aiBottomSheetBehavior.k) {
                    return aiBottomSheetBehavior.u;
                }
                return aiBottomSheetBehavior.j;
            }

            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i) {
                if (i == 1) {
                    AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                    if (aiBottomSheetBehavior.l) {
                        aiBottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i) {
                Reference reference;
                View view2;
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                int i2 = aiBottomSheetBehavior.n;
                if (i2 == 1 || aiBottomSheetBehavior.B) {
                    return false;
                }
                if ((i2 == 3 && aiBottomSheetBehavior.z == i && (view2 = aiBottomSheetBehavior.w.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.v) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i, int i2) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                if (aiBottomSheetBehavior.k) {
                    i3 = aiBottomSheetBehavior.u;
                } else {
                    i3 = aiBottomSheetBehavior.j;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View view, float f, float f2) {
                C1227360hw3 c1227360hw3LJIIIIZZ = this.LIZ.LJIIIIZZ(f, f2, view);
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                aiBottomSheetBehavior.o = c1227360hw3LJIIIIZZ.LIZIZ;
                if (aiBottomSheetBehavior.p.LJIILLIIL(view.getLeft(), c1227360hw3LJIIIIZZ.LIZ)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1227340hw1(this.LIZ, view, c1227360hw3LJIIIIZZ.LIZIZ));
                } else {
                    this.LIZ.setStateInternal(c1227360hw3LJIIIIZZ.LIZIZ);
                }
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
        this.I = new AbstractC1227330hw0() { // from class: X.0hvy
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i) {
                LIZLLL(i);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                return LIZJ(view);
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i) {
                return LJI(view, i);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i, int i2) {
                return this.LIZ.LJII(i, i2, view);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i, int i2) {
                getClass();
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(final View view, float f, float f2) {
                float f3;
                float f4;
                float f5;
                float f6;
                C1227360hw3 c1227360hw3LJIIIIZZ = this.LIZ.LJIIIIZZ(f, f2, view);
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                aiBottomSheetBehavior.o = c1227360hw3LJIIIIZZ.LIZIZ;
                C1227290hvw c1227290hvw = aiBottomSheetBehavior.q;
                int left = view.getLeft();
                int i = c1227360hw3LJIIIIZZ.LIZ;
                int i2 = (int) f;
                int i3 = (int) f2;
                c1227290hvw.getClass();
                int left2 = view.getLeft();
                int top = view.getTop();
                int i4 = left - left2;
                int i5 = i - top;
                if (i4 == 0 && i5 == 0) {
                    c1227290hvw.LIZ.abortAnimation();
                    this.LIZ.setStateInternal(c1227360hw3LJIIIIZZ.LIZIZ);
                    return;
                }
                int i6 = (int) c1227290hvw.LIZLLL;
                int i7 = (int) c1227290hvw.LIZJ;
                int iAbs = Math.abs(i2);
                if (iAbs < i6) {
                    i2 = 0;
                } else if (iAbs > i7) {
                    if (i2 > 0) {
                        i2 = i7;
                    } else {
                        i2 = -i7;
                    }
                }
                int i8 = (int) c1227290hvw.LIZLLL;
                int i9 = (int) c1227290hvw.LIZJ;
                int iAbs2 = Math.abs(i3);
                if (iAbs2 < i8) {
                    i3 = 0;
                } else if (iAbs2 > i9) {
                    if (i3 > 0) {
                        i3 = i9;
                    } else {
                        i3 = -i9;
                    }
                }
                int iAbs3 = Math.abs(i4);
                int iAbs4 = Math.abs(i5);
                int iAbs5 = Math.abs(i2);
                int iAbs6 = Math.abs(i3);
                int i10 = iAbs5 + iAbs6;
                int i11 = iAbs3 + iAbs4;
                if (i2 != 0) {
                    f3 = iAbs5;
                    f4 = i10;
                } else {
                    f3 = iAbs3;
                    f4 = i11;
                }
                float f7 = f3 / f4;
                if (i3 != 0) {
                    f5 = iAbs6;
                    f6 = i10;
                } else {
                    f5 = iAbs4;
                    f6 = i11;
                }
                c1227290hvw.LIZIZ.getClass();
                c1227290hvw.LIZ.startScroll(left2, top, i4, i5, (int) ((c1227290hvw.LIZ(i4, i2, 0) * f7) + (c1227290hvw.LIZ(i5, i3, c1227290hvw.LIZIZ.LIZJ(view)) * (f5 / f6))));
                c1227290hvw.LJIIL = true;
                this.LIZ.setStateInternal(2);
                final AiBottomSheetBehavior aiBottomSheetBehavior2 = this.LIZ;
                final int i12 = c1227360hw3LJIIIIZZ.LIZIZ;
                ViewCompat.postOnAnimation(view, new Runnable(view, i12) { // from class: X.0hvz
                    public CallbackRunnable _d_p;
                    public final View a;
                    public final int b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1227290hvw c1227290hvw2 = this.c.q;
                        if (c1227290hvw2 != null) {
                            View view2 = this.a;
                            if (c1227290hvw2.LJIIL) {
                                boolean zComputeScrollOffset = c1227290hvw2.LIZ.computeScrollOffset();
                                int currX = c1227290hvw2.LIZ.getCurrX();
                                int currY = c1227290hvw2.LIZ.getCurrY();
                                int left3 = currX - view2.getLeft();
                                int top2 = currY - view2.getTop();
                                if (left3 != 0) {
                                    ViewCompat.offsetLeftAndRight(view2, left3);
                                }
                                if (top2 != 0) {
                                    ViewCompat.offsetTopAndBottom(view2, top2);
                                }
                                if (left3 != 0 || top2 != 0) {
                                    c1227290hvw2.LIZIZ.LJ(view2, currX, currY, left3, top2);
                                }
                                if (zComputeScrollOffset) {
                                    if (currX == c1227290hvw2.LIZ.getFinalX() && currY == c1227290hvw2.LIZ.getFinalY()) {
                                        c1227290hvw2.LIZ.abortAnimation();
                                        TimonTransmit.android_view_View_post(c1227290hvw2.LJFF, c1227290hvw2.LJIILIIL);
                                    }
                                } else {
                                    TimonTransmit.android_view_View_post(c1227290hvw2.LJFF, c1227290hvw2.LJIILIIL);
                                }
                            }
                            if (c1227290hvw2.LJIIL) {
                                ViewCompat.postOnAnimation(this.a, this);
                                return;
                            }
                        }
                        this.c.setStateInternal(this.b);
                    }

                    {
                        this.a = view;
                        this.b = i12;
                    }
                });
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i, int i2, int i3, int i4) {
                LJ(view, i, i2, i3, i4);
            }
        };
        this.f12000J = 0;
    }

    public final float LJI(int i) {
        float f;
        float expandedOffset;
        int i2 = this.j;
        if (i <= i2 && i2 != getExpandedOffset()) {
            int i3 = this.j;
            f = i3 - i;
            expandedOffset = i3 - getExpandedOffset();
        } else {
            int i4 = this.j;
            f = i4 - i;
            expandedOffset = this.u - i4;
        }
        return f / expandedOffset;
    }

    public final void dispatchOnSlide(int i) {
        V v = this.v.get();
        if (v != null && !this.x.isEmpty()) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                this.x.get(i2).LIZ(v, LJI(i));
            }
        }
    }

    public View findScrollingChild(View view) {
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
        }
        return null;
    }

    public final void setFitToContents(boolean z) {
        int i;
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (this.v != null) {
            if (z) {
                this.j = Math.max(this.u - this.g, this.h);
            } else {
                this.j = this.u - this.g;
            }
        }
        if (this.a && this.n == 6) {
            i = 3;
        } else {
            i = this.n;
        }
        setStateInternal(i);
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.e) {
                this.e = true;
            } else {
                return;
            }
        } else {
            if (!this.e && this.d == i) {
                return;
            }
            this.e = false;
            this.d = Math.max(0, i);
            this.j = this.u - i;
        }
        if (this.n == 4 && (weakReference = this.v) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        if (i != 6 && i != 3) {
            if (i == 5 || i == 4) {
                updateImportantForAccessibility(false);
            }
        } else {
            updateImportantForAccessibility(true);
        }
        V v = this.v.get();
        for (int i2 = 0; i2 < this.x.size(); i2++) {
            this.x.get(i2).LIZIZ(v, i);
        }
    }

    public C1227360hw3 LJIIJ(View view) {
        int top = view.getTop();
        if (this.a) {
            if (Math.abs(top - this.h) < Math.abs(top - this.j)) {
                return new C1227360hw3(this.h, 3);
            }
            return new C1227360hw3(this.j, 4);
        }
        int i = this.i;
        if (top < i) {
            if (top < Math.abs(top - this.j)) {
                return new C1227360hw3(0, 3);
            }
            return new C1227360hw3(this.i, 6);
        }
        if (Math.abs(top - i) < Math.abs(top - this.j)) {
            return new C1227360hw3(this.i, 6);
        }
        return new C1227360hw3(this.j, 4);
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.v;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int childCount = viewGroup.getChildCount();
        if (z) {
            if (this.C == null) {
                this.C = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != this.v.get()) {
                if (!z) {
                    Map<View, Integer> map = this.C;
                    if (map != null && map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.C.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).intValue());
                    }
                } else {
                    this.C.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                    ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 4);
                }
            }
        }
        if (!z) {
            this.C = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hw4
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new AiBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new AiBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final AiBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new AiBottomSheetBehavior.SavedState(parcel, classLoader);
            }
        };
        public final int a;

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.n);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hvx] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hvy] */
    public AiBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = true;
        this.b = -1;
        this.l = true;
        this.n = 4;
        this.o = 4;
        this.x = new ArrayList<>();
        this.D = true;
        this.E = false;
        this.F = true;
        this.G = 1500;
        this.H = new AbstractC1227330hw0() { // from class: X.0hvx
            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                if (aiBottomSheetBehavior.k) {
                    return aiBottomSheetBehavior.u;
                }
                return aiBottomSheetBehavior.j;
            }

            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
                if (i2 == 1) {
                    AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                    if (aiBottomSheetBehavior.l) {
                        aiBottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i2) {
                Reference reference;
                View view2;
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                int i22 = aiBottomSheetBehavior.n;
                if (i22 == 1 || aiBottomSheetBehavior.B) {
                    return false;
                }
                if ((i22 == 3 && aiBottomSheetBehavior.z == i2 && (view2 = aiBottomSheetBehavior.w.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.v) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i2, int i22) {
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i2, int i22) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                if (aiBottomSheetBehavior.k) {
                    i3 = aiBottomSheetBehavior.u;
                } else {
                    i3 = aiBottomSheetBehavior.j;
                }
                return MathUtils.clamp(i2, expandedOffset, i3);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View view, float f, float f2) {
                C1227360hw3 c1227360hw3LJIIIIZZ = this.LIZ.LJIIIIZZ(f, f2, view);
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                aiBottomSheetBehavior.o = c1227360hw3LJIIIIZZ.LIZIZ;
                if (aiBottomSheetBehavior.p.LJIILLIIL(view.getLeft(), c1227360hw3LJIIIIZZ.LIZ)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1227340hw1(this.LIZ, view, c1227360hw3LJIIIIZZ.LIZIZ));
                } else {
                    this.LIZ.setStateInternal(c1227360hw3LJIIIIZZ.LIZIZ);
                }
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i2, int i22, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        this.I = new AbstractC1227330hw0() { // from class: X.0hvy
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
                LIZLLL(i2);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                return LIZJ(view);
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i2) {
                return LJI(view, i2);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i2, int i22) {
                return this.LIZ.LJII(i2, i22, view);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i2, int i22) {
                getClass();
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(final View view, float f, float f2) {
                float f3;
                float f4;
                float f5;
                float f6;
                C1227360hw3 c1227360hw3LJIIIIZZ = this.LIZ.LJIIIIZZ(f, f2, view);
                AiBottomSheetBehavior aiBottomSheetBehavior = this.LIZ;
                aiBottomSheetBehavior.o = c1227360hw3LJIIIIZZ.LIZIZ;
                C1227290hvw c1227290hvw = aiBottomSheetBehavior.q;
                int left = view.getLeft();
                int i2 = c1227360hw3LJIIIIZZ.LIZ;
                int i22 = (int) f;
                int i3 = (int) f2;
                c1227290hvw.getClass();
                int left2 = view.getLeft();
                int top = view.getTop();
                int i4 = left - left2;
                int i5 = i2 - top;
                if (i4 == 0 && i5 == 0) {
                    c1227290hvw.LIZ.abortAnimation();
                    this.LIZ.setStateInternal(c1227360hw3LJIIIIZZ.LIZIZ);
                    return;
                }
                int i6 = (int) c1227290hvw.LIZLLL;
                int i7 = (int) c1227290hvw.LIZJ;
                int iAbs = Math.abs(i22);
                if (iAbs < i6) {
                    i22 = 0;
                } else if (iAbs > i7) {
                    if (i22 > 0) {
                        i22 = i7;
                    } else {
                        i22 = -i7;
                    }
                }
                int i8 = (int) c1227290hvw.LIZLLL;
                int i9 = (int) c1227290hvw.LIZJ;
                int iAbs2 = Math.abs(i3);
                if (iAbs2 < i8) {
                    i3 = 0;
                } else if (iAbs2 > i9) {
                    if (i3 > 0) {
                        i3 = i9;
                    } else {
                        i3 = -i9;
                    }
                }
                int iAbs3 = Math.abs(i4);
                int iAbs4 = Math.abs(i5);
                int iAbs5 = Math.abs(i22);
                int iAbs6 = Math.abs(i3);
                int i10 = iAbs5 + iAbs6;
                int i11 = iAbs3 + iAbs4;
                if (i22 != 0) {
                    f3 = iAbs5;
                    f4 = i10;
                } else {
                    f3 = iAbs3;
                    f4 = i11;
                }
                float f7 = f3 / f4;
                if (i3 != 0) {
                    f5 = iAbs6;
                    f6 = i10;
                } else {
                    f5 = iAbs4;
                    f6 = i11;
                }
                c1227290hvw.LIZIZ.getClass();
                c1227290hvw.LIZ.startScroll(left2, top, i4, i5, (int) ((c1227290hvw.LIZ(i4, i22, 0) * f7) + (c1227290hvw.LIZ(i5, i3, c1227290hvw.LIZIZ.LIZJ(view)) * (f5 / f6))));
                c1227290hvw.LJIIL = true;
                this.LIZ.setStateInternal(2);
                final AiBottomSheetBehavior aiBottomSheetBehavior2 = this.LIZ;
                final int i12 = c1227360hw3LJIIIIZZ.LIZIZ;
                ViewCompat.postOnAnimation(view, new Runnable(view, i12) { // from class: X.0hvz
                    public CallbackRunnable _d_p;
                    public final View a;
                    public final int b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1227290hvw c1227290hvw2 = this.c.q;
                        if (c1227290hvw2 != null) {
                            View view2 = this.a;
                            if (c1227290hvw2.LJIIL) {
                                boolean zComputeScrollOffset = c1227290hvw2.LIZ.computeScrollOffset();
                                int currX = c1227290hvw2.LIZ.getCurrX();
                                int currY = c1227290hvw2.LIZ.getCurrY();
                                int left3 = currX - view2.getLeft();
                                int top2 = currY - view2.getTop();
                                if (left3 != 0) {
                                    ViewCompat.offsetLeftAndRight(view2, left3);
                                }
                                if (top2 != 0) {
                                    ViewCompat.offsetTopAndBottom(view2, top2);
                                }
                                if (left3 != 0 || top2 != 0) {
                                    c1227290hvw2.LIZIZ.LJ(view2, currX, currY, left3, top2);
                                }
                                if (zComputeScrollOffset) {
                                    if (currX == c1227290hvw2.LIZ.getFinalX() && currY == c1227290hvw2.LIZ.getFinalY()) {
                                        c1227290hvw2.LIZ.abortAnimation();
                                        TimonTransmit.android_view_View_post(c1227290hvw2.LJFF, c1227290hvw2.LJIILIIL);
                                    }
                                } else {
                                    TimonTransmit.android_view_View_post(c1227290hvw2.LJFF, c1227290hvw2.LJIILIIL);
                                }
                            }
                            if (c1227290hvw2.LJIIL) {
                                ViewCompat.postOnAnimation(this.a, this);
                                return;
                            }
                        }
                        this.c.setStateInternal(this.b);
                    }

                    {
                        this.a = view;
                        this.b = i12;
                    }
                });
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i2, int i22, int i3, int i4) {
                LJ(view, i2, i22, i3, i4);
            }
        };
        this.f12000J = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.f12001m = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final boolean shouldHide(View view, float f) {
        if (this.f12001m) {
            return true;
        }
        if (f == 0.0f) {
            if (view.getTop() > ((this.u - getExpandedOffset()) / 2) + getExpandedOffset()) {
                return true;
            }
            return false;
        }
        if (this.o == 4) {
            DuxUnitExtensionKt.LIZIZ(view.getContext());
        }
        if (Math.abs((view.getTop() + (f * 0.1f)) - this.j) / this.d > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI(MotionEvent motionEvent, View view) {
        C1227290hvw c1227290hvw;
        int i;
        if (this.E && !this.r && (c1227290hvw = this.q) != null) {
            c1227290hvw.getClass();
            c1227290hvw.LJIIIIZZ = (int) motionEvent.getX();
            c1227290hvw.LJIIIZ = false;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                c1227290hvw.LJI = (int) motionEvent.getX();
                c1227290hvw.LJII = (int) motionEvent.getY();
                motionEvent.getRawX();
                motionEvent.getRawY();
            }
            int x = ((int) motionEvent.getX()) - c1227290hvw.LJI;
            int y = ((int) motionEvent.getY()) - c1227290hvw.LJII;
            if (actionMasked == 2) {
                float f = x;
                float f2 = y;
                int i2 = c1227290hvw.LJIIJJI;
                if (i2 == 1 ? f > 0.0f : !(i2 == 2 && f >= 0.0f)) {
                    if (Math.abs(f) > c1227290hvw.LJ && Math.abs(f) * 0.5f > Math.abs(f2) && !c1227290hvw.LIZIZ(motionEvent, view)) {
                        if (x > 0) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        c1227290hvw.LJIIJ = i;
                        c1227290hvw.LIZIZ.LIZLLL(1);
                        c1227290hvw.LJIIIZ = true;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int LJII(int i, int i2, View view) {
        return LIZIZ(view, i, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.n = i;
        } else {
            this.n = 4;
        }
    }

    public final C1227360hw3 LJIIIIZZ(float f, float f2, View view) {
        if (f2 < 0.0f && Math.abs(f2) > this.G) {
            if (this.a) {
                return new C1227360hw3(this.h, 3);
            }
            int top = view.getTop();
            int i = this.i;
            if (top > i) {
                return new C1227360hw3(i, 6);
            }
            return new C1227360hw3(0, 3);
        }
        if (this.k && shouldHide(view, f2) && (view.getTop() > this.j || Math.abs(f) < Math.abs(f2))) {
            return new C1227360hw3(this.u, 5);
        }
        if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
            return new C1227360hw3(this.j, 4);
        }
        return LJIIJ(view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        C1227400hw7 c1227400hw7;
        if (v.isShown() && this.l) {
            int actionMasked = motionEvent.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.z = -1;
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.y = null;
                }
            }
            if (this.y == null) {
                this.y = VelocityTracker.obtain();
            }
            this.y.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.B = false;
                    this.z = -1;
                    if (this.r) {
                        this.r = false;
                        return false;
                    }
                }
            } else {
                int x = (int) motionEvent.getX();
                this.A = (int) motionEvent.getY();
                motionEvent.getRawY();
                WeakReference<View> weakReference = this.w;
                if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.A)) {
                    this.z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.B = true;
                }
                if (this.z == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.A)) {
                    z = true;
                } else {
                    z = false;
                }
                this.r = z;
            }
            if (LJIIJJI(motionEvent, v)) {
                return true;
            }
            if (!this.r && (c1227400hw7 = this.p) != null && c1227400hw7.LJIIZILJ(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.w;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            motionEvent.getRawY();
            if (actionMasked != 2 || view2 == null || this.r || this.n == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.p == null || Math.abs(this.A - motionEvent.getY()) <= this.p.LIZIZ) {
                return false;
            }
            return true;
        }
        this.r = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, int r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior.onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1227290hvw c1227290hvw;
        C1227290hvw c1227290hvw2;
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.n == 1) {
            if (actionMasked == 0) {
                return true;
            }
        } else if (actionMasked == 0) {
            this.z = -1;
            VelocityTracker velocityTracker = this.y;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.y = null;
            }
        }
        if (this.y == null) {
            this.y = VelocityTracker.obtain();
        }
        this.y.addMovement(motionEvent);
        if (this.E && (c1227290hvw2 = this.q) != null && c1227290hvw2.LJIIIZ) {
            int i = this.n;
            VelocityTracker velocityTracker2 = this.y;
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 2) {
                int x = (int) motionEvent.getX();
                int i2 = x - c1227290hvw2.LJIIIIZZ;
                c1227290hvw2.LJIIIIZZ = x;
                int left = v.getLeft();
                int height = (int) (i2 * (v.getHeight() / v.getWidth()) * 1.2f);
                int top = v.getTop() + height;
                int left2 = v.getLeft();
                int top2 = v.getTop();
                if (height != 0) {
                    int iLIZIZ = c1227290hvw2.LIZIZ.LIZIZ(v, top, height);
                    ViewCompat.offsetTopAndBottom(v, iLIZIZ - top2);
                    if (height != 0) {
                        c1227290hvw2.LIZIZ.LJ(v, left, iLIZIZ, left - left2, iLIZIZ - top2);
                    }
                }
            } else if (actionMasked2 == 1) {
                if (i == 1) {
                    velocityTracker2.computeCurrentVelocity(1000, c1227290hvw2.LIZJ);
                    velocityTracker2.computeCurrentVelocity(1000, c1227290hvw2.LIZJ);
                    float xVelocity = velocityTracker2.getXVelocity(0);
                    float f = c1227290hvw2.LIZLLL;
                    float f2 = c1227290hvw2.LIZJ;
                    float fAbs = Math.abs(xVelocity);
                    if (fAbs < f) {
                        xVelocity = 0.0f;
                    } else if (fAbs > f2) {
                        if (xVelocity > 0.0f) {
                            xVelocity = f2;
                        } else {
                            xVelocity = -f2;
                        }
                    }
                    c1227290hvw2.LIZIZ.LJFF(v, 0.0f, xVelocity);
                }
            } else if (actionMasked2 == 3 && i == 1) {
                c1227290hvw2.LIZIZ.LJFF(v, 0.0f, 0.0f);
            }
        } else {
            C1227400hw7 c1227400hw7 = this.p;
            if (c1227400hw7 != null) {
                c1227400hw7.LJIIJ(motionEvent);
            }
        }
        if ((!this.E || (c1227290hvw = this.q) == null || !c1227290hvw.LJIIIZ) && actionMasked == 2 && !this.r) {
            float fAbs2 = Math.abs(this.A - motionEvent.getY());
            C1227400hw7 c1227400hw72 = this.p;
            if (fAbs2 > c1227400hw72.LIZIZ) {
                c1227400hw72.LIZIZ(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        boolean z = this.r;
        return !z;
    }

    public C1227360hw3 LJIIIZ(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        return new C1227360hw3(getExpandedOffset(), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r8, V r9, android.view.View r10, int r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.w.get()) {
            if (this.n != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.s = 0;
        this.f12002t = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1 || view != this.w.get()) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                iArr[1] = expandedOffset;
                ViewCompat.offsetTopAndBottom(v, -expandedOffset);
                setStateInternal(3);
            } else {
                if (!this.l) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.j;
            if (i4 > i5 && !this.k) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(v, -i6);
                setStateInternal(4);
            } else {
                if (!this.l) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.s = i2;
        this.f12002t = true;
    }
}
