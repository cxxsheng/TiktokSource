package com.bytedance.highperformanceview.layout;

import X.C0XNL;
import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import X.C2234511CRa;
import X.C2234631CRm;
import X.C2234641CRn;
import X.C2234651CRo;
import X.InterfaceC831300WcX;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public class MeasureOnceRelativeLayout2 extends C2234511CRa {
    public static final int[] q = {2, 3, 4, 6, 8};
    public static final int[] r = {0, 1, 5, 7, 16, 17, 18, 19};
    public static InterfaceC831300WcX s;
    public View f;
    public final Rect g;
    public final Rect h;
    public boolean i;
    public View[] j;
    public View[] k;
    public final C2234631CRm l;

    /* renamed from: m, reason: collision with root package name */
    public Map<View, Integer> f7560m;
    public boolean n;
    public boolean o;
    public boolean p;

    public MeasureOnceRelativeLayout2() {
        throw null;
    }

    public RenderNode updateDisplayListIfDirty() {
        return com_bytedance_highperformanceview_layout_MeasureOnceRelativeLayout2_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren4(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MeasureOnceRelativeLayout2.class.getName();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.i = true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this.p) {
            return new C2234651CRo(-2, -2);
        }
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public int getBaseline() {
        if (this.p) {
            View view = this.f;
            if (view != null) {
                return view.getBaseline();
            }
            return super.getBaseline();
        }
        return super.getBaseline();
    }

    public static void setOptimizeConfig(InterfaceC831300WcX interfaceC831300WcX) {
        s = interfaceC831300WcX;
    }

    public void setEnableOptimize(boolean z) {
        this.p = z;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.p) {
            return layoutParams instanceof C2234651CRo;
        }
        return super.checkLayoutParams(layoutParams);
    }

    @Override // X.C285500B0v, android.widget.RelativeLayout, android.view.ViewGroup
    public final RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (this.p) {
            return new C2234651CRo(getContext(), attributeSet);
        }
        return super.generateLayoutParams(attributeSet);
    }

    public static RenderNode com_bytedance_highperformanceview_layout_MeasureOnceRelativeLayout2_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren4(MeasureOnceRelativeLayout2 measureOnceRelativeLayout2) {
        Intrinsics.checkNotNull(measureOnceRelativeLayout2, "null cannot be cast to non-null type android.view.ViewGroup");
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (measureOnceRelativeLayout2.getParent() instanceof C1CS6)) {
            ViewParent parent = measureOnceRelativeLayout2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(measureOnceRelativeLayout2)) {
                return super.updateDisplayListIfDirty();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return super.updateDisplayListIfDirty();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (this.p && view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof C2234651CRo) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new C2234651CRo((RelativeLayout.LayoutParams) layoutParams));
            }
        }
        super.addView(view);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.p) {
            if (layoutParams instanceof C2234651CRo) {
                return new C2234651CRo((C2234651CRo) layoutParams);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                return new C2234651CRo((RelativeLayout.LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new C2234651CRo((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new C2234651CRo(layoutParams);
        }
        return super.generateLayoutParams(layoutParams);
    }

    @Override // X.C2234511CRa, X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.lay.MeasureOnceRelativeLayout2", "com_bytedance_highperformanceview_layout_MeasureOnceRelativeLayout2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MeasureOnceRelativeLayout2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public static boolean LJIIIZ(View view, C2234651CRo c2234651CRo) {
        if (c2234651CRo.getRules()[4] != 0) {
            if ((view instanceof TextView) || (view instanceof RelativeLayout) || (view instanceof ImageView) || (view instanceof ViewAnimator)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C2234651CRo LJIIIIZZ(int i, int[] iArr) {
        View viewLJII = LJII(i, iArr);
        if (viewLJII != null && (viewLJII.getLayoutParams() instanceof C2234651CRo)) {
            return (C2234651CRo) viewLJII.getLayoutParams();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.p && view != null && layoutParams != null && !(layoutParams instanceof C2234651CRo) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234651CRo((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, layoutParams);
    }

    public void onSetLayoutParams(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.p && !(layoutParams instanceof C2234651CRo)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, generateLayoutParams(layoutParams));
        } else {
            requestLayout();
        }
    }

    private View LJII(int i, int[] iArr) {
        C2234641CRn c2234641CRn;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c2234641CRn = this.l.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c2234641CRn.LIZ;
        while (view2.getVisibility() == 8) {
            C2234641CRn c2234641CRn2 = this.l.LIZIZ.get(((C2234651CRo) view2.getLayoutParams()).getRules()[i]);
            if (c2234641CRn2 == null || view2 == (view = c2234641CRn2.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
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
    public void onMeasure(int r41, int r42) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.p && view != null && layoutParams != null && !(layoutParams instanceof C2234651CRo) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234651CRo((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, i, layoutParams);
    }

    public final void LJ(C2234651CRo c2234651CRo, int i, int[] iArr) {
        c2234651CRo.LIZ = Integer.MIN_VALUE;
        c2234651CRo.LIZJ = Integer.MIN_VALUE;
        C2234651CRo c2234651CRoLJIIIIZZ = LJIIIIZZ(0, iArr);
        if (c2234651CRoLJIIIIZZ != null) {
            c2234651CRo.LIZJ = c2234651CRoLJIIIIZZ.LIZ - (((RelativeLayout.LayoutParams) c2234651CRoLJIIIIZZ).leftMargin + ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin);
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && iArr[0] != 0 && i >= 0) {
            c2234651CRo.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ2 = LJIIIIZZ(1, iArr);
        if (c2234651CRoLJIIIIZZ2 != null) {
            c2234651CRo.LIZ = c2234651CRoLJIIIIZZ2.LIZJ + ((RelativeLayout.LayoutParams) c2234651CRoLJIIIIZZ2).rightMargin + ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && iArr[1] != 0) {
            c2234651CRo.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ3 = LJIIIIZZ(5, iArr);
        if (c2234651CRoLJIIIIZZ3 != null) {
            c2234651CRo.LIZ = c2234651CRoLJIIIIZZ3.LIZ + ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && iArr[5] != 0) {
            c2234651CRo.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ4 = LJIIIIZZ(7, iArr);
        if (c2234651CRoLJIIIIZZ4 != null) {
            c2234651CRo.LIZJ = c2234651CRoLJIIIIZZ4.LIZJ - ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && iArr[7] != 0 && i >= 0) {
            c2234651CRo.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin;
        }
        if (iArr[9] != 0) {
            c2234651CRo.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin;
        }
        if (iArr[11] != 0 && i >= 0) {
            c2234651CRo.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin;
        }
    }

    public final void LJFF(C2234651CRo c2234651CRo, int i, int i2) {
        int i3;
        int baseline;
        int[] rules = c2234651CRo.getRules();
        View viewLJII = LJII(4, rules);
        if (viewLJII != null && (baseline = viewLJII.getBaseline()) != -1 && (viewLJII.getLayoutParams() instanceof C2234651CRo)) {
            i3 = ((C2234651CRo) viewLJII.getLayoutParams()).LIZIZ + baseline;
        } else {
            i3 = -1;
        }
        if (i3 != -1) {
            if (i2 != -1) {
                i3 -= i2;
            }
            c2234651CRo.LIZIZ = i3;
            c2234651CRo.LIZLLL = Integer.MIN_VALUE;
            return;
        }
        c2234651CRo.LIZIZ = Integer.MIN_VALUE;
        c2234651CRo.LIZLLL = Integer.MIN_VALUE;
        C2234651CRo c2234651CRoLJIIIIZZ = LJIIIIZZ(2, rules);
        if (c2234651CRoLJIIIIZZ != null) {
            c2234651CRo.LIZLLL = c2234651CRoLJIIIIZZ.LIZIZ - (((RelativeLayout.LayoutParams) c2234651CRoLJIIIIZZ).topMargin + ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin);
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && rules[2] != 0 && i >= 0) {
            c2234651CRo.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ2 = LJIIIIZZ(3, rules);
        if (c2234651CRoLJIIIIZZ2 != null) {
            c2234651CRo.LIZIZ = c2234651CRoLJIIIIZZ2.LIZLLL + ((RelativeLayout.LayoutParams) c2234651CRoLJIIIIZZ2).bottomMargin + ((RelativeLayout.LayoutParams) c2234651CRo).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && rules[3] != 0) {
            c2234651CRo.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234651CRo).topMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ3 = LJIIIIZZ(6, rules);
        if (c2234651CRoLJIIIIZZ3 != null) {
            c2234651CRo.LIZIZ = c2234651CRoLJIIIIZZ3.LIZIZ + ((RelativeLayout.LayoutParams) c2234651CRo).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && rules[6] != 0) {
            c2234651CRo.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234651CRo).topMargin;
        }
        C2234651CRo c2234651CRoLJIIIIZZ4 = LJIIIIZZ(8, rules);
        if (c2234651CRoLJIIIIZZ4 != null) {
            c2234651CRo.LIZLLL = c2234651CRoLJIIIIZZ4.LIZLLL - ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin;
        } else if (((RelativeLayout.LayoutParams) c2234651CRo).alignWithParent && rules[8] != 0 && i >= 0) {
            c2234651CRo.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin;
        }
        if (rules[10] != 0) {
            c2234651CRo.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234651CRo).topMargin;
        }
        if (rules[12] != 0 && i >= 0) {
            c2234651CRo.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin;
        }
    }

    public final void LJIIJ(View view, C2234651CRo c2234651CRo, int i, int i2) {
        view.measure(LJI(c2234651CRo.LIZ, c2234651CRo.LIZJ, ((RelativeLayout.LayoutParams) c2234651CRo).width, ((RelativeLayout.LayoutParams) c2234651CRo).leftMargin, ((RelativeLayout.LayoutParams) c2234651CRo).rightMargin, getPaddingLeft(), getPaddingRight(), i), LJI(c2234651CRo.LIZIZ, c2234651CRo.LIZLLL, ((RelativeLayout.LayoutParams) c2234651CRo).height, ((RelativeLayout.LayoutParams) c2234651CRo).topMargin, ((RelativeLayout.LayoutParams) c2234651CRo).bottomMargin, getPaddingTop(), getPaddingBottom(), i2));
    }

    public MeasureOnceRelativeLayout2(Context context, AttributeSet attributeSet, int i, int i2) {
        boolean z;
        super(context, attributeSet, i, i2);
        this.g = new Rect();
        this.h = new Rect();
        this.l = new C2234631CRm();
        this.f7560m = null;
        this.n = false;
        this.o = false;
        this.p = false;
        InterfaceC831300WcX interfaceC831300WcX = s;
        if (interfaceC831300WcX != null) {
            this.p = interfaceC831300WcX.enableOptimize();
        }
        int i3 = context.getApplicationInfo().targetSdkVersion;
        if (i3 <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.o = i3 >= 18;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(android.view.View r6, X.C2234651CRo r7, int r8, boolean r9) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2.LJIIJJI(android.view.View, X.1CRo, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(android.view.View r6, X.C2234651CRo r7, int r8, boolean r9) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2.LJIIL(android.view.View, X.1CRo, int, boolean):boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.p) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C2234651CRo c2234651CRo = (C2234651CRo) childAt.getLayoutParams();
                childAt.layout(c2234651CRo.LIZ, c2234651CRo.LIZIZ, c2234651CRo.LIZJ, c2234651CRo.LIZLLL);
            }
        }
    }

    private int LJI(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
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
        if (z && !this.n) {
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
