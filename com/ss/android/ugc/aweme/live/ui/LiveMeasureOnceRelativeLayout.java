package com.ss.android.ugc.aweme.live.ui;

import X.C0XNL;
import X.C14OI;
import X.C2234701CRt;
import X.C2234721CRv;
import X.C2234741CRx;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ILiveCheckDraw;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public class LiveMeasureOnceRelativeLayout extends RelativeLayout {
    public static final int[] l = {2, 3, 4, 6, 8};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f11063m = {0, 1, 5, 7, 16, 17, 18, 19};
    public static C14OI n;
    public View a;
    public final Rect b;
    public final Rect c;
    public boolean d;
    public View[] e;
    public View[] f;
    public final C2234701CRt g;
    public Map<View, Integer> h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return LiveMeasureOnceRelativeLayout.class.getName();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.d = true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this.k) {
            return new C2234721CRv();
        }
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public int getBaseline() {
        if (this.k) {
            View view = this.a;
            if (view != null) {
                return view.getBaseline();
            }
            return super.getBaseline();
        }
        return super.getBaseline();
    }

    public static void setOptimizeConfig(C14OI c14oi) {
        n = c14oi;
    }

    public void setEnableOptimize(boolean z) {
        this.k = z;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.k) {
            return layoutParams instanceof C2234721CRv;
        }
        return super.checkLayoutParams(layoutParams);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (this.k) {
            return new C2234721CRv(getContext(), attributeSet);
        }
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (this.k && view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof C2234721CRv) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new C2234721CRv((RelativeLayout.LayoutParams) layoutParams));
            }
        }
        super.addView(view);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.k) {
            if (layoutParams instanceof C2234721CRv) {
                return new C2234721CRv((C2234721CRv) layoutParams);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                return new C2234721CRv((RelativeLayout.LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new C2234721CRv((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new C2234721CRv(layoutParams);
        }
        return super.generateLayoutParams(layoutParams);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.LiveMeasureOnceRelativeLayout", "com_ss_android_ugc_aweme_live_ui_LiveMeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean LJFF(View view, C2234721CRv c2234721CRv) {
        if (c2234721CRv.getRules()[4] != 0) {
            if ((view instanceof TextView) || (view instanceof RelativeLayout) || (view instanceof ImageView) || (view instanceof ViewAnimator)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C2234721CRv LJ(int i, int[] iArr) {
        View viewLIZLLL = LIZLLL(i, iArr);
        if (viewLIZLLL != null && (viewLIZLLL.getLayoutParams() instanceof C2234721CRv)) {
            return (C2234721CRv) viewLIZLLL.getLayoutParams();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.k && view != null && layoutParams != null && !(layoutParams instanceof C2234721CRv) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234721CRv((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, layoutParams);
    }

    public void onSetLayoutParams(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.k && !(layoutParams instanceof C2234721CRv)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, generateLayoutParams(layoutParams));
        } else {
            requestLayout();
        }
    }

    public final View LIZLLL(int i, int[] iArr) {
        C2234741CRx c2234741CRx;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c2234741CRx = this.g.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c2234741CRx.LIZ;
        while (view2.getVisibility() == 8) {
            C2234741CRx c2234741CRx2 = this.g.LIZIZ.get(((C2234721CRv) view2.getLayoutParams()).getRules()[i]);
            if (c2234741CRx2 == null || view2 == (view = c2234741CRx2.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
    }

    public LiveMeasureOnceRelativeLayout(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet, 0, 0);
        this.b = new Rect();
        this.c = new Rect();
        this.g = new C2234701CRt();
        this.h = null;
        this.i = false;
        this.j = false;
        this.k = false;
        C14OI c14oi = n;
        if (c14oi != null) {
            this.k = c14oi.enableOptimize();
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = i >= 18;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02f1 A[PHI: r21
      0x02f1: PHI (r21v9 boolean) = (r21v4 boolean), (r21v6 boolean), (r21v2 boolean) binds: [B:194:0x0396, B:188:0x0375, B:161:0x02ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0311 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03cb  */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r41, int r42) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.LiveMeasureOnceRelativeLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (ILiveCheckDraw.LIZ(view) && super.drawChild(canvas, view, j)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.k && view != null && layoutParams != null && !(layoutParams instanceof C2234721CRv) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234721CRv((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, i, layoutParams);
    }

    public final void LIZ(C2234721CRv c2234721CRv, int i, int[] iArr) {
        c2234721CRv.LIZ = Integer.MIN_VALUE;
        c2234721CRv.LIZJ = Integer.MIN_VALUE;
        C2234721CRv c2234721CRvLJ = LJ(0, iArr);
        if (c2234721CRvLJ != null) {
            c2234721CRv.LIZJ = c2234721CRvLJ.LIZ - (((RelativeLayout.LayoutParams) c2234721CRvLJ).leftMargin + ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin);
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && iArr[0] != 0 && i >= 0) {
            c2234721CRv.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin;
        }
        C2234721CRv c2234721CRvLJ2 = LJ(1, iArr);
        if (c2234721CRvLJ2 != null) {
            c2234721CRv.LIZ = c2234721CRvLJ2.LIZJ + ((RelativeLayout.LayoutParams) c2234721CRvLJ2).rightMargin + ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && iArr[1] != 0) {
            c2234721CRv.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin;
        }
        C2234721CRv c2234721CRvLJ3 = LJ(5, iArr);
        if (c2234721CRvLJ3 != null) {
            c2234721CRv.LIZ = c2234721CRvLJ3.LIZ + ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && iArr[5] != 0) {
            c2234721CRv.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin;
        }
        C2234721CRv c2234721CRvLJ4 = LJ(7, iArr);
        if (c2234721CRvLJ4 != null) {
            c2234721CRv.LIZJ = c2234721CRvLJ4.LIZJ - ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && iArr[7] != 0 && i >= 0) {
            c2234721CRv.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin;
        }
        if (iArr[9] != 0) {
            c2234721CRv.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin;
        }
        if (iArr[11] != 0 && i >= 0) {
            c2234721CRv.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin;
        }
    }

    public final void LIZIZ(C2234721CRv c2234721CRv, int i, int i2) {
        int i3;
        int baseline;
        int[] rules = c2234721CRv.getRules();
        View viewLIZLLL = LIZLLL(4, rules);
        if (viewLIZLLL != null && (baseline = viewLIZLLL.getBaseline()) != -1 && (viewLIZLLL.getLayoutParams() instanceof C2234721CRv)) {
            i3 = ((C2234721CRv) viewLIZLLL.getLayoutParams()).LIZIZ + baseline;
        } else {
            i3 = -1;
        }
        if (i3 != -1) {
            if (i2 != -1) {
                i3 -= i2;
            }
            c2234721CRv.LIZIZ = i3;
            c2234721CRv.LIZLLL = Integer.MIN_VALUE;
            return;
        }
        c2234721CRv.LIZIZ = Integer.MIN_VALUE;
        c2234721CRv.LIZLLL = Integer.MIN_VALUE;
        C2234721CRv c2234721CRvLJ = LJ(2, rules);
        if (c2234721CRvLJ != null) {
            c2234721CRv.LIZLLL = c2234721CRvLJ.LIZIZ - (((RelativeLayout.LayoutParams) c2234721CRvLJ).topMargin + ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin);
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && rules[2] != 0 && i >= 0) {
            c2234721CRv.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin;
        }
        C2234721CRv c2234721CRvLJ2 = LJ(3, rules);
        if (c2234721CRvLJ2 != null) {
            c2234721CRv.LIZIZ = c2234721CRvLJ2.LIZLLL + ((RelativeLayout.LayoutParams) c2234721CRvLJ2).bottomMargin + ((RelativeLayout.LayoutParams) c2234721CRv).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && rules[3] != 0) {
            c2234721CRv.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234721CRv).topMargin;
        }
        C2234721CRv c2234721CRvLJ3 = LJ(6, rules);
        if (c2234721CRvLJ3 != null) {
            c2234721CRv.LIZIZ = c2234721CRvLJ3.LIZIZ + ((RelativeLayout.LayoutParams) c2234721CRv).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && rules[6] != 0) {
            c2234721CRv.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234721CRv).topMargin;
        }
        C2234721CRv c2234721CRvLJ4 = LJ(8, rules);
        if (c2234721CRvLJ4 != null) {
            c2234721CRv.LIZLLL = c2234721CRvLJ4.LIZLLL - ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin;
        } else if (((RelativeLayout.LayoutParams) c2234721CRv).alignWithParent && rules[8] != 0 && i >= 0) {
            c2234721CRv.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin;
        }
        if (rules[10] != 0) {
            c2234721CRv.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234721CRv).topMargin;
        }
        if (rules[12] != 0 && i >= 0) {
            c2234721CRv.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin;
        }
    }

    public final void LJI(View view, C2234721CRv c2234721CRv, int i, int i2) {
        view.measure(LIZJ(c2234721CRv.LIZ, c2234721CRv.LIZJ, ((RelativeLayout.LayoutParams) c2234721CRv).width, ((RelativeLayout.LayoutParams) c2234721CRv).leftMargin, ((RelativeLayout.LayoutParams) c2234721CRv).rightMargin, getPaddingLeft(), getPaddingRight(), i), LIZJ(c2234721CRv.LIZIZ, c2234721CRv.LIZLLL, ((RelativeLayout.LayoutParams) c2234721CRv).height, ((RelativeLayout.LayoutParams) c2234721CRv).topMargin, ((RelativeLayout.LayoutParams) c2234721CRv).bottomMargin, getPaddingTop(), getPaddingBottom(), i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.view.View r6, X.C2234721CRv r7, int r8, boolean r9) {
        /*
            r5 = this;
            r5.getLayoutDirection()
            int[] r4 = r7.getRules()
            int r1 = r7.LIZ
            r3 = 1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L21
            int r1 = r7.LIZJ
            if (r1 == r2) goto L31
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 - r0
            r7.LIZ = r1
        L19:
            r0 = 21
            r0 = r4[r0]
            if (r0 != 0) goto L20
            r3 = 0
        L20:
            return r3
        L21:
            if (r1 == r2) goto L31
            int r0 = r7.LIZJ
            if (r0 != r2) goto L2f
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            goto L19
        L2f:
            if (r1 != r2) goto L19
        L31:
            int r0 = r7.LIZJ
            if (r0 != r2) goto L19
            r0 = 13
            r0 = r4[r0]
            if (r0 != 0) goto L52
            r0 = 14
            r0 = r4[r0]
            if (r0 != 0) goto L52
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            goto L19
        L52:
            if (r9 != 0) goto L61
            int r1 = r6.getMeasuredWidth()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZ = r0
            int r0 = r0 + r1
            r7.LIZJ = r0
            return r3
        L61:
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.LiveMeasureOnceRelativeLayout.LJII(android.view.View, X.1CRv, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(android.view.View r6, X.C2234721CRv r7, int r8, boolean r9) {
        /*
            r5 = this;
            int[] r4 = r7.getRules()
            int r1 = r7.LIZIZ
            r3 = 1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L1e
            int r1 = r7.LIZLLL
            if (r1 == r2) goto L2e
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 - r0
            r7.LIZIZ = r1
        L16:
            r0 = 12
            r0 = r4[r0]
            if (r0 != 0) goto L1d
            r3 = 0
        L1d:
            return r3
        L1e:
            if (r1 == r2) goto L2e
            int r0 = r7.LIZLLL
            if (r0 != r2) goto L2c
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            goto L16
        L2c:
            if (r1 != r2) goto L16
        L2e:
            int r0 = r7.LIZLLL
            if (r0 != r2) goto L16
            r0 = 13
            r0 = r4[r0]
            if (r0 != 0) goto L4f
            r0 = 15
            r0 = r4[r0]
            if (r0 != 0) goto L4f
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZIZ = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            goto L16
        L4f:
            if (r9 != 0) goto L5e
            int r1 = r6.getMeasuredHeight()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZIZ = r0
            int r0 = r0 + r1
            r7.LIZLLL = r0
            return r3
        L5e:
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZIZ = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.ui.LiveMeasureOnceRelativeLayout.LJIIIIZZ(android.view.View, X.1CRv, int, boolean):boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.k) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                C2234721CRv c2234721CRv = (C2234721CRv) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(c2234721CRv.LIZ, c2234721CRv.LIZIZ, c2234721CRv.LIZJ, c2234721CRv.LIZLLL);
            }
        }
    }

    public final int LIZJ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        int i9;
        int i10;
        int i11 = 0;
        if (i8 < 0) {
            z = true;
        } else {
            z = false;
        }
        int i12 = 1073741824;
        if (z && !this.i) {
            if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
                i3 = Math.max(0, i2 - i);
            } else {
                if (i3 < 0) {
                    i3 = 0;
                }
                return View.MeasureSpec.makeMeasureSpec(i3, i11);
            }
            i11 = 1073741824;
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
        }
        if (i == Integer.MIN_VALUE) {
            i9 = i6 + i4;
        } else {
            i9 = i;
        }
        if (i2 == Integer.MIN_VALUE) {
            i10 = (i8 - i7) - i5;
        } else {
            i10 = i2;
        }
        int i13 = i10 - i9;
        if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
            if (z) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else if (i3 >= 0) {
            if (i13 >= 0) {
                i3 = Math.min(i13, i3);
            }
        } else if (i3 == -1) {
            if (z) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else {
            if (i3 == -2 && i13 >= 0) {
                i3 = i13;
                i11 = Integer.MIN_VALUE;
            } else {
                i3 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
        }
        i11 = i12;
        return View.MeasureSpec.makeMeasureSpec(i3, i11);
    }
}
