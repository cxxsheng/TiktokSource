package com.ixigua.nestedswiperefreshlayout;

import X.C08GN;
import X.C2295161Elr;
import X.C2295231Ely;
import X.C2295411EmG;
import X.C2296601EoB;
import X.C2296951Eok;
import X.C2296961Eol;
import X.C838400Wnz;
import X.InterfaceC2295241Elz;
import X.InterfaceC2296971Eom;
import X.InterfaceC2296981Eon;
import X.InterfaceC2297001Eop;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ixigua.nestedswiperefreshlayout.TouchEventHelper;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes46.dex */
public class NestedSwipeRefreshLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingChild2 {
    public static boolean n = false;
    public final C2295231Ely a;
    public final C2295231Ely b;
    public View c;
    public InterfaceC2296971Eom d;
    public final TouchEventHelper e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public final boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f8210m;

    public void setDebug(boolean z) {
    }

    public void setOnInterceptCall(InterfaceC2296981Eon interfaceC2296981Eon) {
    }

    public void setOnScrollListener(InterfaceC2297001Eop interfaceC2297001Eop) {
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.e.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.e.isNestedScrollingEnabled();
    }

    public final boolean LIZIZ() {
        if (this.e.r == TouchEventHelper.State.REFRESHING) {
            return true;
        }
        return false;
    }

    public int getHeaderRefreshAnimatingHeight() {
        return (int) C08GN.LIZ(getContext(), this.i);
    }

    public int getHeaderRefreshReadyScrollRange() {
        return (int) C08GN.LIZ(getContext(), 44.0f);
    }

    public final void LIZ() {
        if (this.c == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.equals(this.a) && !viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.equals(this.b)) {
                    this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LIZIZ()) {
            this.e.LJ(false, false);
        }
        TouchEventHelper touchEventHelper = this.e;
        if (touchEventHelper.r == TouchEventHelper.State.LOADING_MORE) {
            touchEventHelper.LIZLLL(false);
        }
        this.a.reset();
        this.b.reset();
    }

    public static void setDemotionEnable(boolean z) {
        n = z;
    }

    public void setAnimatingHeight(int i) {
        this.i = i;
    }

    public void setFixRecyclerViewFlingBug(boolean z) {
        this.h = z;
    }

    public void setOnRefreshListener(InterfaceC2296971Eom interfaceC2296971Eom) {
        this.d = interfaceC2296971Eom;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.e.hasNestedScrollingParent(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.e.onStopNestedScroll(view, 0);
    }

    public void setFooterViewBackground(Drawable drawable) {
        ViewCompat.setBackground(this.b, drawable);
    }

    public void setHeaderViewBackground(Drawable drawable) {
        ViewCompat.setBackground(this.a, drawable);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.e.setNestedScrollingEnabled(z);
    }

    public void setRefreshErrorText(String str) {
        this.a.setErrorText(str);
    }

    public void setSupportNotNested(boolean z) {
        this.e.u = z;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.e.stopNestedScroll(i);
    }

    public void setFooterViewBackgroundColor(int i) {
        setFooterViewBackground(new ColorDrawable(i));
    }

    public void setHeaderViewBackgroundColor(int i) {
        setHeaderViewBackground(new ColorDrawable(i));
    }

    public void setLoadMoreEnabled(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        this.e.LIZLLL(true);
    }

    public void setRefreshEnabled(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        this.e.LJ(false, true);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (!this.j) {
            return;
        }
        this.k = z;
        if (!z && this.l) {
            requestLayout();
            this.l = false;
        }
    }

    public final void LIZJ(int i) {
        this.f8210m += i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ViewCompat.offsetTopAndBottom(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2), i);
        }
        int i3 = this.f8210m;
        if (i3 > 0) {
            this.a.LIZIZ(i3);
        } else {
            if (i3 >= 0) {
                return;
            }
            this.b.LIZIZ(-i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            com.ixigua.nestedswiperefreshlayout.TouchEventHelper r3 = r7.e
            r3.getClass()
            int r2 = r8.getActionMasked()
            boolean r0 = r3.n
            r5 = 0
            if (r0 != 0) goto L38
            boolean r0 = r3.u
            if (r0 == 0) goto L38
            if (r2 == 0) goto L80
            r4 = 1
            r1 = -1
            if (r2 == r4) goto L7b
            r6 = 2
            if (r2 == r6) goto L43
            r0 = 3
            if (r2 == r0) goto L7b
            r0 = 6
            if (r2 != r0) goto L36
            int r2 = r8.getActionIndex()
            int r1 = r8.getPointerId(r2)
            int r0 = r3.e
            if (r1 != r0) goto L36
            if (r2 != 0) goto L30
            r5 = 1
        L30:
            int r0 = r8.getPointerId(r5)
            r3.e = r0
        L36:
            boolean r5 = r3.h
        L38:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto La8
            boolean r1 = r0.booleanValue()
            goto L96
        L43:
            int r0 = r3.e
            if (r0 == r1) goto L38
            int r0 = r8.findPointerIndex(r0)
            if (r0 < 0) goto L38
            float r0 = r8.getY(r0)
            int r2 = (int) r0
            int r0 = r3.f
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            boolean r0 = r3.h
            if (r0 != 0) goto L36
            int r1 = java.lang.Math.abs(r1)
            int r0 = r3.g
            if (r1 <= r0) goto L36
            r3.h = r4
            r3.startNestedScroll(r6, r5)
            r3.f = r2
            r3.f8211m = r5
            com.ixigua.nestedswiperefreshlayout.NestedSwipeRefreshLayout r0 = r3.a
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L36
            r0.requestDisallowInterceptTouchEvent(r4)
            goto L36
        L7b:
            r3.h = r5
            r3.e = r1
            goto L36
        L80:
            int r0 = r8.getPointerId(r5)
            r3.e = r0
            r3.h = r5
            int r0 = r8.findPointerIndex(r0)
            if (r0 < 0) goto L38
            float r0 = r8.getY(r0)
            int r0 = (int) r0
            r3.f = r0
            goto L36
        L96:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto La7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La7
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto La7
            defpackage.v2.LIZIZ(r1, r8, r7)     // Catch: java.lang.Exception -> La7
        La7:
            return r1
        La8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.nestedswiperefreshlayout.NestedSwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.nestedswiperefreshlayout.NestedSwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.e.startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        this.e.onStopNestedScroll(view, i);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.c == null) {
            LIZ();
        }
        View view = this.c;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        C2295231Ely c2295231Ely = this.a;
        if (c2295231Ely != null) {
            c2295231Ely.measure(i, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        }
        C2295231Ely c2295231Ely2 = this.b;
        if (c2295231Ely2 != null) {
            c2295231Ely2.measure(i, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        }
    }

    public NestedSwipeRefreshLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f = true;
        this.g = true;
        this.i = 44;
        this.j = true;
        C2296951Eok c2296951Eok = new C2296951Eok(this);
        C2295231Ely c2295231Ely = new C2295231Ely(getContext(), true);
        this.a = c2295231Ely;
        c2295231Ely.setClipChildren(false);
        addView(c2295231Ely);
        C2295231Ely c2295231Ely2 = new C2295231Ely(getContext(), false);
        this.b = c2295231Ely2;
        c2295231Ely2.setClipChildren(false);
        addView(c2295231Ely2);
        this.e = new TouchEventHelper(this, new C2296961Eol(this), c2296951Eok);
        if (n) {
            Context context2 = getContext();
            Resources resources = getResources();
            View viewInflate = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d26f3, (ViewGroup) null);
            Drawable drawable = resources.getDrawable(R.drawable.__res_0x7f0815f5);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u75);
            imageView.setImageDrawable(drawable);
            int iLIZ = (int) C08GN.LIZ(context2, 2.0f);
            int iLIZ2 = (int) C08GN.LIZ(context2, 22.0f);
            imageView.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
            C838400Wnz c838400Wnz = new C838400Wnz(imageView, viewInflate, iLIZ2, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_3_res_0x7f0a1961), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f3j));
            if (c2295231Ely.b != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2295231Ely);
                c2295231Ely.b = null;
            }
            if (viewInflate != null) {
                c2295231Ely.addView(viewInflate);
                c2295231Ely.b = viewInflate;
            }
            c2295231Ely.c = c838400Wnz;
        } else {
            Context context3 = getContext();
            getResources();
            View viewInflate2 = LayoutInflater.from(context3).inflate(R.layout.__res_0x7f0d26f3, (ViewGroup) null);
            C2296601EoB c2296601EoB = new C2296601EoB(context3);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.u75);
            imageView2.setImageDrawable(c2296601EoB);
            int iLIZ3 = (int) C08GN.LIZ(context3, 2.0f);
            imageView2.setPadding(iLIZ3, iLIZ3, iLIZ3, iLIZ3);
            C2295411EmG c2295411EmG = new C2295411EmG(imageView2, c2296601EoB, viewInflate2, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.c_3_res_0x7f0a1961), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.f3j));
            if (c2295231Ely.b != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2295231Ely);
                c2295231Ely.b = null;
            }
            if (viewInflate2 != null) {
                c2295231Ely.addView(viewInflate2);
                c2295231Ely.b = viewInflate2;
            }
            c2295231Ely.c = c2295411EmG;
        }
        Context context4 = getContext();
        Resources resources2 = getResources();
        final View viewInflate3 = LayoutInflater.from(context4).inflate(R.layout.__res_0x7f0d26f2, (ViewGroup) null);
        final C2295161Elr c2295161Elr = new C2295161Elr(context4);
        final ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate3, R.id.u75);
        imageView3.setImageDrawable(c2295161Elr);
        setFooterViewBackground(resources2.getDrawable(R.color.__res_0x7f0614e0));
        InterfaceC2295241Elz interfaceC2295241Elz = new InterfaceC2295241Elz() { // from class: X.1Elt
            public final Matrix a = new Matrix();
            public final RectF b = new RectF();

            @Override // X.InterfaceC2295241Elz
            public final void LIZJ(float f) {
            }

            @Override // X.InterfaceC2295241Elz
            public final void setErrorText(String str) {
            }

            @Override // X.InterfaceC2295241Elz
            public final void LIZ() {
                c2295161Elr.start();
            }

            @Override // X.InterfaceC2295241Elz
            public final void LJJJLIIL() {
                c2295161Elr.stop();
            }

            @Override // X.InterfaceC2295241Elz
            public final void reset() {
                c2295161Elr.stop();
            }

            @Override // X.InterfaceC2295241Elz
            public final void LIZIZ(int i) {
                if (!c2295161Elr.isRunning()) {
                    float fMin = Math.min(viewInflate3.getHeight(), i) / viewInflate3.getHeight();
                    c2295161Elr.LIZLLL(fMin, false);
                    imageView3.invalidate();
                    this.b.set(0.0f, 0.0f, imageView3.getWidth(), imageView3.getHeight());
                    this.a.setScale(fMin, fMin, this.b.centerX(), this.b.centerY());
                    Matrix matrix = this.a;
                    RectF rectF = this.b;
                    matrix.mapRect(rectF, rectF);
                    imageView3.setTranslationY((i / 2) - this.b.centerY());
                    return;
                }
                if (i >= imageView3.getHeight()) {
                    this.b.set(0.0f, 0.0f, imageView3.getWidth(), imageView3.getHeight());
                    imageView3.setTranslationY((i / 2) - this.b.centerY());
                } else {
                    imageView3.setTranslationY(0.0f);
                }
            }
        };
        if (c2295231Ely2.b != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2295231Ely2);
            c2295231Ely2.b = null;
        }
        if (viewInflate3 != null) {
            c2295231Ely2.addView(viewInflate3);
            c2295231Ely2.b = viewInflate3;
        }
        c2295231Ely2.c = interfaceC2295241Elz;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.e.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.e.onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return this.e.onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.e.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.e.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.e.onNestedPreScroll(view, i, i2, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return this.e.onStartNestedScroll(view, view2, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.e.onNestedScrollAccepted(view, view2, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.e.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        this.e.onNestedPreScroll(view, i, i2, iArr, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.e.onNestedScroll(view, i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.k) {
            this.l = true;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.c == null) {
            LIZ();
        }
        View view = this.c;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        C2295231Ely c2295231Ely = this.a;
        if (c2295231Ely != null) {
            c2295231Ely.layout(paddingLeft, -c2295231Ely.getMeasuredHeight(), this.a.getMeasuredWidth(), 0);
        }
        C2295231Ely c2295231Ely2 = this.b;
        if (c2295231Ely2 != null) {
            c2295231Ely2.getMeasuredWidth();
            this.b.getMeasuredHeight();
            this.b.layout(0, view.getBottom(), this.b.getMeasuredWidth(), view.getBottom() + this.b.getMeasuredHeight());
        }
        int i5 = this.f8210m;
        this.f8210m = i5;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ViewCompat.offsetTopAndBottom(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6), i5);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.e.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        this.e.onNestedScroll(view, i, i2, i3, i4, i5);
    }
}
