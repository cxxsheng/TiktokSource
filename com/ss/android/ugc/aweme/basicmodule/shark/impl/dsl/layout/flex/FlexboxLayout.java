package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C0XNL;
import X.C1002970c68;
import X.C20303814Px;
import X.C2289611Ecu;
import X.C2289631Ecw;
import X.C2289641Ecx;
import X.C2289661Ecz;
import X.InterfaceC2289701Ed3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class FlexboxLayout extends ViewGroup implements InterfaceC2289701Ed3 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Drawable g;
    public Drawable h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f8687m;
    public SparseIntArray n;
    public final FlexboxHelper o;
    public final C2289641Ecx p;
    public List<C2289631Ecw> q;
    public final C2289611Ecu r;

    @Override // X.InterfaceC2289701Ed3
    public final int getDecorationLengthCrossAxis(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return 0;
    }

    @Override // X.InterfaceC2289701Ed3
    public final void updateViewCache(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC2289701Ed3
    public int getAlignContent() {
        return this.e;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getAlignItems() {
        return this.d;
    }

    public final Drawable getDividerDrawableHorizontal() {
        return this.g;
    }

    public final Drawable getDividerDrawableVertical() {
        return this.h;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getFlexDirection() {
        return this.a;
    }

    @Override // X.InterfaceC2289701Ed3
    public List<C2289631Ecw> getFlexLinesInternal() {
        return this.q;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.c;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getMaxLine() {
        return this.f;
    }

    public final int getShowDividerHorizontal() {
        return this.i;
    }

    public final int getShowDividerVertical() {
        return this.j;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // X.InterfaceC2289701Ed3
    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getLargestMainSize() {
        Iterator<C2289631Ecw> it = this.q.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().LJ);
        }
        return iMax;
    }

    public List<C2289631Ecw> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.q.size());
        for (C2289631Ecw c2289631Ecw : this.q) {
            if (c2289631Ecw.LJII - c2289631Ecw.LJIIIIZZ != 0) {
                arrayList.add(c2289631Ecw);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC2289701Ed3
    public int getSumOfCrossSize() {
        int i;
        int size = this.q.size();
        if (isMainAxisDirectionHorizontal()) {
            i = this.k;
        } else {
            i = this.l;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            C2289631Ecw c2289631Ecw = this.q.get(i3);
            if (LJII(i3)) {
                i2 += i;
            }
            if (LJIIIIZZ(i3)) {
                i2 += i;
            }
            i2 += c2289631Ecw.LJI;
        }
        return i2;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p instanceof FlexboxLayoutParams;
    }

    @Override // X.InterfaceC2289701Ed3
    public final View getFlexItemAt(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
    }

    @Override // X.InterfaceC2289701Ed3
    public final View getReorderedFlexItemAt(int i) {
        return LJ(i);
    }

    public final void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    @Override // X.InterfaceC2289701Ed3
    public void setFlexLines(List<C2289631Ecw> flexLines) {
        Intrinsics.checkNotNullParameter(flexLines, "flexLines");
        this.q = flexLines;
    }

    public final void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setAlignContent(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setFlexDirection(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    public void setFlexWrap(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    public final void setShowDividerHorizontal(int i) {
        if (i != this.i) {
            this.i = i;
            requestLayout();
        }
    }

    public final void setShowDividerVertical(int i) {
        if (i != this.j) {
            this.j = i;
            requestLayout();
        }
    }

    private final View LJ(int i) {
        int[] iArr = this.f8687m;
        if (iArr != null) {
            if (i >= 0 && i < iArr.length) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, iArr[i]);
            }
            return null;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new FlexboxLayoutParams(context, attrs);
    }

    public final boolean LJIIIIZZ(int i) {
        if (i >= 0 && i < this.q.size()) {
            int size = this.q.size();
            for (int i2 = i + 1; i2 < size; i2++) {
                C2289631Ecw c2289631Ecw = this.q.get(i2);
                if (c2289631Ecw.LJII - c2289631Ecw.LJIIIIZZ > 0) {
                    return false;
                }
            }
            if (isMainAxisDirectionHorizontal()) {
                if ((this.i & 4) != 0) {
                    return true;
                }
            } else if ((this.j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2289701Ed3
    public final void LJIIL(C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        if (isMainAxisDirectionHorizontal()) {
            if ((this.j & 4) > 0) {
                int i = flexLine.LJ;
                int i2 = this.l;
                flexLine.LJ = i + i2;
                flexLine.LJFF += i2;
                return;
            }
            return;
        }
        if ((this.i & 4) <= 0) {
            return;
        }
        int i3 = flexLine.LJ;
        int i4 = this.k;
        flexLine.LJ = i3 + i4;
        flexLine.LJFF += i4;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (lp instanceof FlexboxLayoutParams) {
            return new FlexboxLayoutParams((FlexboxLayoutParams) lp);
        }
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new FlexboxLayoutParams((ViewGroup.MarginLayoutParams) lp);
        }
        return new FlexboxLayoutParams(lp);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.FlexboxLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_FlexboxLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDividerDrawableHorizontal(Drawable drawable) {
        int intrinsicHeight;
        if (drawable == this.g) {
            return;
        }
        this.g = drawable;
        if (drawable != null) {
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else {
            intrinsicHeight = 0;
        }
        this.k = intrinsicHeight;
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public final void setDividerDrawableVertical(Drawable drawable) {
        int intrinsicWidth;
        if (drawable == this.h) {
            return;
        }
        this.h = drawable;
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        } else {
            intrinsicWidth = 0;
        }
        this.l = intrinsicWidth;
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(int r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 < 0) goto L2a
            java.util.List<X.1Ecw> r0 = r4.q
            int r0 = r0.size()
            if (r5 >= r0) goto L2a
            r2 = 0
        Lc:
            if (r2 >= r5) goto L35
            java.util.List<X.1Ecw> r0 = r4.q
            java.lang.Object r0 = r0.get(r2)
            X.1Ecw r0 = (X.C2289631Ecw) r0
            int r1 = r0.LJII
            int r0 = r0.LJIIIIZZ
            int r1 = r1 - r0
            if (r1 <= 0) goto L32
            boolean r0 = r4.isMainAxisDirectionHorizontal()
            if (r0 == 0) goto L2b
            int r0 = r4.i
            r0 = r0 & 2
            if (r0 == 0) goto L2a
        L29:
            r3 = 1
        L2a:
            return r3
        L2b:
            int r0 = r4.j
            r0 = r0 & 2
            if (r0 == 0) goto L2a
            goto L29
        L32:
            int r2 = r2 + 1
            goto Lc
        L35:
            boolean r0 = r4.isMainAxisDirectionHorizontal()
            if (r0 == 0) goto L42
            int r0 = r4.i
            r0 = r0 & 1
            if (r0 == 0) goto L2a
            goto L29
        L42:
            int r0 = r4.j
            r0 = r0 & 1
            if (r0 == 0) goto L2a
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout.LJII(int):boolean");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.h == null && this.g == null) {
            return;
        }
        if (this.i == 0 && this.j == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i = this.a;
        boolean z3 = false;
        boolean z4 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (layoutDirection == 1) {
                            z3 = true;
                        }
                        if (this.b == 2) {
                            z3 = !z3;
                        }
                        LIZIZ(canvas, z3, true);
                        return;
                    }
                    return;
                }
                if (layoutDirection != 1) {
                    z4 = false;
                }
                if (this.b == 2) {
                    z4 = !z4;
                }
                LIZIZ(canvas, z4, false);
                return;
            }
            if (layoutDirection != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.b == 2) {
                z3 = true;
            }
            LIZ(canvas, z2, z3);
            return;
        }
        if (layoutDirection == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.b == 2) {
            z3 = true;
        }
        LIZ(canvas, z, z3);
    }

    public final boolean LJI(int i, int i2) {
        if (1 <= i2) {
            int i3 = 1;
            while (true) {
                View viewLJ = LJ(i - i3);
                if (viewLJ != null && viewLJ.getVisibility() != 8) {
                    if (isMainAxisDirectionHorizontal()) {
                        if ((this.j & 2) == 0) {
                            return false;
                        }
                    } else if ((this.i & 2) == 0) {
                        return false;
                    }
                } else {
                    if (i3 == i2) {
                        break;
                    }
                    i3++;
                }
            }
        } else if (isMainAxisDirectionHorizontal()) {
            if ((this.j & 1) == 0) {
                return false;
            }
        } else if ((this.i & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        if (sparseIntArray != null) {
            FlexboxHelper flexboxHelper = this.o;
            flexboxHelper.getClass();
            int flexItemCount = flexboxHelper.LIZ.getFlexItemCount();
            if (sparseIntArray.size() == flexItemCount) {
                for (int i3 = 0; i3 < flexItemCount; i3++) {
                    View flexItemAt = flexboxHelper.LIZ.getFlexItemAt(i3);
                    if (flexItemAt != null) {
                        Object layoutParams = flexItemAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
                        if (((FlexItem) layoutParams).getOrder() != sparseIntArray.get(i3)) {
                            FlexboxHelper flexboxHelper2 = this.o;
                            flexboxHelper2.getClass();
                            int flexItemCount2 = flexboxHelper2.LIZ.getFlexItemCount();
                            this.f8687m = FlexboxHelper.LJIIJ(flexItemCount2, flexboxHelper2.LIZJ(flexItemCount2), sparseIntArray);
                            break;
                        }
                    }
                }
            } else {
                FlexboxHelper flexboxHelper22 = this.o;
                flexboxHelper22.getClass();
                int flexItemCount22 = flexboxHelper22.LIZ.getFlexItemCount();
                this.f8687m = FlexboxHelper.LJIIJ(flexItemCount22, flexboxHelper22.LIZJ(flexItemCount22), sparseIntArray);
                break;
            }
            int i4 = this.a;
            if (i4 != 0 && i4 != 1) {
                if (i4 != 2 && i4 != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid value for the flex direction is set: ");
                    sb.append(this.a);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                this.q.clear();
                C2289611Ecu c2289611Ecu = this.r;
                c2289611Ecu.LIZ = null;
                c2289611Ecu.LIZIZ = 0;
                this.o.LIZ(this.r, new C20303814Px(i2, i, (Integer) null, (Integer) null, 28), null);
                List<C2289631Ecw> arrayList = this.r.LIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.q = arrayList;
                this.o.LJ(i, i2, 0);
                this.o.LIZLLL(i, i2, getPaddingLeft() + getPaddingRight());
                this.o.LJIILIIL(0);
                LJIIJJI(this.a, i, i2, this.r.LIZIZ);
                return;
            }
            this.q.clear();
            C2289611Ecu c2289611Ecu2 = this.r;
            c2289611Ecu2.LIZ = null;
            c2289611Ecu2.LIZIZ = 0;
            this.o.LIZ(this.r, new C20303814Px(i, i2, (Integer) null, (Integer) null, 28), null);
            List<C2289631Ecw> arrayList2 = this.r.LIZ;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            this.q = arrayList2;
            this.o.LJ(i, i2, 0);
            if (this.d == 3) {
                C2289641Ecx c2289641Ecx = this.p;
                List<C2289631Ecw> flexLines = this.q;
                c2289641Ecx.getClass();
                Intrinsics.checkNotNullParameter(flexLines, "flexLines");
                for (C2289631Ecw c2289631Ecw : flexLines) {
                    int i5 = c2289631Ecw.LJII;
                    int iMax = Integer.MIN_VALUE;
                    for (int i6 = 0; i6 < i5; i6++) {
                        View viewLJ = c2289641Ecx.LIZ.LJ(c2289631Ecw.LJIILJJIL + i6);
                        if (viewLJ != null && viewLJ.getVisibility() != 8) {
                            ViewGroup.LayoutParams layoutParams2 = viewLJ.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            if (c2289641Ecx.LIZ.getFlexWrap() != 2) {
                                iMax = Math.max(iMax, viewLJ.getMeasuredHeight() + Math.max(c2289631Ecw.LJIIJJI - viewLJ.getBaseline(), marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin);
                            } else {
                                iMax = Math.max(iMax, viewLJ.getMeasuredHeight() + marginLayoutParams.topMargin + Math.max((c2289631Ecw.LJIIJJI - viewLJ.getMeasuredHeight()) + viewLJ.getBaseline(), marginLayoutParams.bottomMargin));
                            }
                        }
                    }
                    c2289631Ecw.LJI = iMax;
                }
            }
            this.o.LIZLLL(i, i2, getPaddingTop() + getPaddingBottom());
            this.o.LJIILIIL(0);
            LJIIJJI(this.a, i, i2, this.r.LIZIZ);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getDecorationLengthMainAxis(View view, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(view, "view");
        int i4 = 0;
        if (isMainAxisDirectionHorizontal()) {
            if (LJI(i, i2)) {
                i4 = 0 + this.l;
            }
            if ((this.j & 4) > 0) {
                i3 = this.l;
            } else {
                return i4;
            }
        } else {
            if (LJI(i, i2)) {
                i4 = 0 + this.k;
            }
            if ((this.i & 4) <= 0) {
                return i4;
            }
            i3 = this.k;
        }
        return i4 + i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = -1;
        this.o = new FlexboxHelper(this);
        this.p = new C2289641Ecx((C1002970c68) this);
        this.q = new ArrayList();
        this.r = new C2289611Ecu();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040119, R.attr.__res_0x7f04011a, R.attr.__res_0x7f0404bd, R.attr.__res_0x7f0404ff, R.attr.__res_0x7f040500, R.attr.__res_0x7f040501, R.attr.__res_0x7f0405d6, R.attr.__res_0x7f040610, R.attr.__res_0x7f0408dd, R.attr.__res_0x7f040c3e, R.attr.__res_0x7f040c3f, R.attr.__res_0x7f040c40}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(5);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i2 != 0) {
            this.j = i2;
            this.i = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i3 != 0) {
            this.j = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i4 != 0) {
            this.i = i4;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZ(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.q.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2289631Ecw c2289631Ecw = this.q.get(i3);
            int i4 = c2289631Ecw.LJII;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = c2289631Ecw.LJIILJJIL + i5;
                View viewLJ = LJ(i6);
                if (viewLJ != null && viewLJ.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = viewLJ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (LJI(i6, i5)) {
                        if (z) {
                            left = viewLJ.getRight() + marginLayoutParams.rightMargin;
                        } else {
                            left = (viewLJ.getLeft() - marginLayoutParams.leftMargin) - this.l;
                        }
                        LIZLLL(canvas, left, c2289631Ecw.LIZIZ, c2289631Ecw.LJI);
                    }
                    if (i5 == c2289631Ecw.LJII - 1 && (this.j & 4) > 0) {
                        if (z) {
                            right = (viewLJ.getLeft() - marginLayoutParams.leftMargin) - this.l;
                        } else {
                            right = viewLJ.getRight() + marginLayoutParams.rightMargin;
                        }
                        LIZLLL(canvas, right, c2289631Ecw.LIZIZ, c2289631Ecw.LJI);
                    }
                }
            }
            if (LJII(i3)) {
                if (z2) {
                    i2 = c2289631Ecw.LIZLLL;
                } else {
                    i2 = c2289631Ecw.LIZIZ - this.k;
                }
                LIZJ(canvas, paddingLeft, i2, iMax);
            }
            if (LJIIIIZZ(i3) && (this.i & 4) > 0) {
                if (z2) {
                    i = c2289631Ecw.LIZIZ - this.k;
                } else {
                    i = c2289631Ecw.LIZLLL;
                }
                LIZJ(canvas, paddingLeft, i, iMax);
            }
        }
    }

    public final void LIZIZ(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.q.size();
        for (int i3 = 0; i3 < size; i3++) {
            C2289631Ecw c2289631Ecw = this.q.get(i3);
            int i4 = c2289631Ecw.LJII;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = c2289631Ecw.LJIILJJIL + i5;
                View viewLJ = LJ(i6);
                if (viewLJ != null && viewLJ.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = viewLJ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (LJI(i6, i5)) {
                        if (z2) {
                            top = viewLJ.getBottom() + marginLayoutParams.bottomMargin;
                        } else {
                            top = (viewLJ.getTop() - marginLayoutParams.topMargin) - this.k;
                        }
                        LIZJ(canvas, c2289631Ecw.LIZ, top, c2289631Ecw.LJI);
                    }
                    if (i5 == c2289631Ecw.LJII - 1 && (this.i & 4) > 0) {
                        if (z2) {
                            bottom = (viewLJ.getTop() - marginLayoutParams.topMargin) - this.k;
                        } else {
                            bottom = viewLJ.getBottom() + marginLayoutParams.bottomMargin;
                        }
                        LIZJ(canvas, c2289631Ecw.LIZ, bottom, c2289631Ecw.LJI);
                    }
                }
            }
            if (LJII(i3)) {
                if (z) {
                    i2 = c2289631Ecw.LIZJ;
                } else {
                    i2 = c2289631Ecw.LIZ - this.l;
                }
                LIZLLL(canvas, i2, paddingTop, iMax);
            }
            if (LJIIIIZZ(i3) && (this.j & 4) > 0) {
                if (z) {
                    i = c2289631Ecw.LIZ - this.l;
                } else {
                    i = c2289631Ecw.LIZJ;
                }
                LIZLLL(canvas, i, paddingTop, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View child, int i, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        if (sparseIntArray != null) {
            FlexboxHelper flexboxHelper = this.o;
            flexboxHelper.getClass();
            int flexItemCount = flexboxHelper.LIZ.getFlexItemCount();
            List<C2289661Ecz> listLIZJ = flexboxHelper.LIZJ(flexItemCount);
            C2289661Ecz c2289661Ecz = new C2289661Ecz();
            if (params instanceof FlexItem) {
                c2289661Ecz.b = ((FlexItem) params).getOrder();
            } else {
                c2289661Ecz.b = 1;
            }
            if (i != -1 && i != flexItemCount && i < flexboxHelper.LIZ.getFlexItemCount()) {
                c2289661Ecz.a = i;
                for (int i2 = i; i2 < flexItemCount; i2++) {
                    ((C2289661Ecz) ((ArrayList) listLIZJ).get(i2)).a++;
                }
            } else {
                c2289661Ecz.a = flexItemCount;
            }
            ((ArrayList) listLIZJ).add(c2289661Ecz);
            this.f8687m = FlexboxHelper.LJIIJ(flexItemCount + 1, listLIZJ, sparseIntArray);
            super.addView(child, i, params);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void LIZJ(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(i, i2, i3 + i, this.k + i2);
        Drawable drawable2 = this.g;
        Intrinsics.checkNotNull(drawable2);
        drawable2.draw(canvas);
    }

    public final void LIZLLL(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.h;
        if (drawable == null) {
            return;
        }
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(i, i2, this.l + i, i3 + i2);
        Drawable drawable2 = this.h;
        Intrinsics.checkNotNull(drawable2);
        drawable2.draw(canvas);
    }

    @Override // X.InterfaceC2289701Ed3
    public final void LJFF(View view, int i, int i2, C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        if (LJI(i, i2)) {
            if (isMainAxisDirectionHorizontal()) {
                int i3 = flexLine.LJ;
                int i4 = this.l;
                flexLine.LJ = i3 + i4;
                flexLine.LJFF += i4;
                return;
            }
            int i5 = flexLine.LJ;
            int i6 = this.k;
            flexLine.LJ = i5 + i6;
            flexLine.LJFF += i6;
        }
    }

    public final void LJIIJJI(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iCombineMeasuredStates;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i != 0 && i != 1) {
            if (i != 2 && i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    if (size < largestMainSize) {
                        iCombineMeasuredStates = ViewGroup.combineMeasuredStates(i4, ViewCompat.MEASURED_STATE_TOO_SMALL);
                    } else {
                        iCombineMeasuredStates = i4;
                    }
                    iResolveSizeAndState = ViewGroup.resolveSizeAndState(size, i2, iCombineMeasuredStates);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unknown width mode is set: ");
                    sb2.append(mode);
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
            } else {
                iResolveSizeAndState = ViewGroup.resolveSizeAndState(largestMainSize, i2, i4);
                iCombineMeasuredStates = i4;
            }
        } else {
            if (size < largestMainSize) {
                iCombineMeasuredStates = ViewGroup.combineMeasuredStates(i4, ViewCompat.MEASURED_STATE_TOO_SMALL);
            } else {
                iCombineMeasuredStates = i4;
                size = largestMainSize;
            }
            iResolveSizeAndState = ViewGroup.resolveSizeAndState(size, i2, iCombineMeasuredStates);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    if (size2 < sumOfCrossSize) {
                        iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, 256);
                    }
                    iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(size2, i3, iCombineMeasuredStates);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Unknown height mode is set: ");
                    sb3.append(mode2);
                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                }
            } else {
                iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(sumOfCrossSize, i3, i4);
            }
        } else {
            if (size2 < sumOfCrossSize) {
                iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(size2, i3, iCombineMeasuredStates);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i5 = this.a;
        boolean z4 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (layoutDirection == 1) {
                            z4 = true;
                        }
                        if (this.b == 2) {
                            z4 = !z4;
                        }
                        LJIIJ(i, i2, i3, i4, z4, true);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid flex direction is set: ");
                    sb.append(this.a);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                if (layoutDirection == 1) {
                    z4 = true;
                }
                if (this.b == 2) {
                    z4 = !z4;
                }
                LJIIJ(i, i2, i3, i4, z4, false);
                return;
            }
            if (layoutDirection != 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            LJIIIZ(i, i2, i3, i4, z3);
            return;
        }
        if (layoutDirection == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIIZ(i, i2, i3, i4, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r33, int r34, int r35, int r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout.LJIIIZ(int, int, int, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r33, int r34, int r35, int r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout.LJIIJ(int, int, int, int, boolean, boolean):void");
    }
}
