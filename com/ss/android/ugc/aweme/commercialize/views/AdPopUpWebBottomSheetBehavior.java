package com.ss.android.ugc.aweme.commercialize.views;

import X.AbstractC1556400qUl;
import X.C1228290hxY;
import X.C1555890qTw;
import X.C2281661ECj;
import X.C2281691ECm;
import X.RunnableC2281671ECk;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AdPopUpWebBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final float a;
    public int b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public C2281661ECj j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9211m;
    public int n;
    public WeakReference<V> o;
    public WeakReference<View> p;
    public AbstractC1556400qUl q;
    public VelocityTracker r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f9212t;
    public boolean u;
    public boolean v;
    public WebView w;
    public final C2281691ECm x;

    public AdPopUpWebBottomSheetBehavior() {
        this.i = 4;
        this.x = new C2281691ECm(this);
    }

    public final void setStateInternal(int i) {
        AbstractC1556400qUl abstractC1556400qUl;
        if (this.i == i) {
            return;
        }
        this.i = i;
        V v = this.o.get();
        if (v != null && (abstractC1556400qUl = this.q) != null) {
            abstractC1556400qUl.LIZIZ(v, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        AbstractC1556400qUl abstractC1556400qUl;
        V v = this.o.get();
        if (v != null && (abstractC1556400qUl = this.q) != null) {
            if (i > this.f) {
                abstractC1556400qUl.LIZ(v, (r2 - i) / (this.n - r2));
            } else {
                abstractC1556400qUl.LIZ(v, (r2 - i) / (r2 - this.e));
            }
        }
    }

    public final View findScrollingChild(View view) {
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewPager) {
            return findScrollingChild(C1228290hxY.LIZ((ViewPager) view));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getVisibility() == 0) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewFindScrollingChild = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    if (viewFindScrollingChild != null) {
                        return viewFindScrollingChild;
                    }
                }
            }
        }
        return null;
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.c) {
                this.c = true;
            } else {
                return;
            }
        } else {
            if (!this.c && this.b == i) {
                return;
            }
            this.c = false;
            this.b = Math.max(0, i);
            this.f = this.n - i;
        }
        if (this.i == 4 && (weakReference = this.o) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setState(final int i) {
        if (i == this.i) {
            return;
        }
        WeakReference<V> weakReference = this.o;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.g && i == 5)) {
                this.i = i;
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.startSettlingAnimation(v, i);
                }
            });
        } else {
            startSettlingAnimation(v, i);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1ECl
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new AdPopUpWebBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new AdPopUpWebBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final AdPopUpWebBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new AdPopUpWebBottomSheetBehavior.SavedState(parcel, classLoader);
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
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.i);
    }

    public AdPopUpWebBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.i = 4;
        this.x = new C2281691ECm(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.g = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.h = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.a = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void startSettlingAnimation(View view, int i) {
        int i2;
        float f;
        boolean z = this.v;
        if (i == 4) {
            i2 = this.f;
            z = false;
        } else if (i == 3) {
            i2 = this.e;
        } else if (this.g && i == 5) {
            i2 = this.n;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        C2281661ECj c2281661ECj = this.j;
        int left = view.getLeft();
        c2281661ECj.getClass();
        if (z) {
            f = 0.8f;
        } else {
            f = 1.0f;
        }
        C2281661ECj.LJIJJLI = f;
        c2281661ECj.LJIIZILJ = view;
        c2281661ECj.LIZJ = -1;
        if (!c2281661ECj.LJIIIZ(left, i2, 0, 0)) {
            if (c2281661ECj.LIZ == 0 && c2281661ECj.LJIIZILJ != null) {
                c2281661ECj.LJIIZILJ = null;
            }
            setStateInternal(i);
            return;
        }
        setStateInternal(2);
        ViewCompat.postOnAnimation(view, new RunnableC2281671ECk(this, view, i));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.i = i;
        } else {
            this.i = 4;
        }
    }

    public final boolean LJFF(float f, float f2, View view) {
        if (C1555890qTw.LIZIZ) {
            if (!this.h) {
                if (view.getTop() >= this.f) {
                    float top = view.getTop() + (f * 0.3f);
                    float top2 = view.getTop() + (0.3f * f2);
                    if (C1555890qTw.LIZ && f2 > Math.abs(f) && f2 > 500.0f) {
                        WebView webView = this.w;
                        if (webView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
                        }
                    } else if (f2 > Math.abs(f) && !C1555890qTw.LIZ) {
                        if ((top2 - this.f) / this.b > 0.1f) {
                            return true;
                        }
                    } else if (f >= Math.abs(f2) && (top - this.f) / this.b > 0.1f) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        } else if (!this.h) {
            if (view.getTop() >= this.f && Math.abs((view.getTop() + (f * 0.3f)) - this.f) / this.b > 0.1f) {
                return true;
            }
        } else {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.n = coordinatorLayout.getHeight();
        if (this.c) {
            if (this.d == 0) {
                this.d = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.d, this.n - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.b;
        }
        int iMax2 = Math.max(0, this.n - v.getHeight());
        this.e = iMax2;
        int iMax3 = Math.max(this.n - iMax, iMax2);
        this.f = iMax3;
        int i2 = this.i;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.e);
        } else if (this.g && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.n);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iMax3);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.j == null) {
            this.j = new C2281661ECj(coordinatorLayout.getContext(), coordinatorLayout, this.x);
        }
        this.o = new WeakReference<>(v);
        this.p = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.View r9) {
        /*
            r6 = this;
            int r1 = r8.getTop()
            int r0 = r6.e
            r3 = 3
            if (r1 != r0) goto Ld
            r6.setStateInternal(r3)
            return
        Ld:
            java.lang.ref.WeakReference<android.view.View> r0 = r6.p
            if (r0 == 0) goto L43
            java.lang.Object r0 = r0.get()
            if (r9 != r0) goto L43
            boolean r0 = r6.f9211m
            if (r0 == 0) goto L43
            int r0 = r6.l
            if (r0 <= 0) goto L51
            int r5 = r6.e
        L21:
            X.1ECj r4 = r6.j
            int r2 = r8.getLeft()
            r4.LJIIZILJ = r8
            r0 = -1
            r4.LIZJ = r0
            r1 = 0
            boolean r0 = r4.LJIIIZ(r2, r5, r1, r1)
            if (r0 != 0) goto L44
            int r0 = r4.LIZ
            if (r0 != 0) goto L3e
            android.view.View r0 = r4.LJIIZILJ
            if (r0 == 0) goto L3e
            r0 = 0
            r4.LJIIZILJ = r0
        L3e:
            r6.setStateInternal(r3)
        L41:
            r6.f9211m = r1
        L43:
            return
        L44:
            r0 = 2
            r6.setStateInternal(r0)
            X.1ECk r0 = new X.1ECk
            r0.<init>(r6, r8, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r8, r0)
            goto L41
        L51:
            boolean r0 = r6.g
            if (r0 == 0) goto L7f
            android.view.VelocityTracker r1 = r6.r
            float r0 = r6.a
            r4 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r4, r0)
            android.view.VelocityTracker r1 = r6.r
            int r0 = r6.s
            float r2 = r1.getYVelocity(r0)
            android.view.VelocityTracker r1 = r6.r
            float r0 = r6.a
            r1.computeCurrentVelocity(r4, r0)
            android.view.VelocityTracker r1 = r6.r
            int r0 = r6.s
            float r0 = r1.getXVelocity(r0)
            boolean r0 = r6.LJFF(r2, r0, r8)
            if (r0 == 0) goto L7f
            int r5 = r6.n
            r3 = 5
            goto L21
        L7f:
            int r0 = r6.l
            if (r0 != 0) goto L9b
            int r2 = r8.getTop()
            int r0 = r6.e
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r6.f
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L9e
            int r5 = r6.e
            goto L21
        L9b:
            int r5 = r6.f
            goto La0
        L9e:
            int r5 = r6.f
        La0:
            r3 = 4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0179  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r22, V r23, android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0231  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r16, V r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.l = 0;
        this.f9211m = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.p.get()) {
            if (this.i != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        if (view != this.p.get()) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.e;
            if (i3 < i4) {
                int i5 = top - i4;
                iArr[1] = i5;
                ViewCompat.offsetTopAndBottom(v, -i5);
                setStateInternal(3);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.f;
            if (i3 > i6 && !this.g) {
                int i7 = top - i6;
                iArr[1] = i7;
                ViewCompat.offsetTopAndBottom(v, -i7);
                setStateInternal(4);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.l = i2;
        this.f9211m = true;
    }
}
