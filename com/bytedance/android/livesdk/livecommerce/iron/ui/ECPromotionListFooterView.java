package com.bytedance.android.livesdk.livecommerce.iron.ui;

import X.C0OKM;
import X.C0OKN;
import X.C0OKP;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionListFooterView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public C0OKM h;
    public List<String> i;
    public WeakReference<C0OKN> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0OKP f6817m;

    private final TextView getTvItemFooter() {
        return (TextView) this.a.getValue();
    }

    private final View getViewFooterDividerLineLeft() {
        return (View) this.b.getValue();
    }

    private final View getViewFooterDividerLineRight() {
        return (View) this.c.getValue();
    }

    @Override // android.view.View
    public final ECDraweeView getBackground() {
        return (ECDraweeView) this.d.getValue();
    }

    public final View getGuildMargin() {
        return (View) this.e.getValue();
    }

    public final ECCustomizedElementView getLeftContent() {
        return (ECCustomizedElementView) this.f.getValue();
    }

    public final ECCustomizedElementView getRightContent() {
        return (ECCustomizedElementView) this.g.getValue();
    }

    public final void E1() {
        ECDraweeView background = getBackground();
        Intrinsics.checkNotNullExpressionValue(background, "<get-background>(...)");
        ExtensionsKt.gone(background);
        ECCustomizedElementView leftContent = getLeftContent();
        Intrinsics.checkNotNullExpressionValue(leftContent, "<get-leftContent>(...)");
        ExtensionsKt.gone(leftContent);
        ECCustomizedElementView rightContent = getRightContent();
        Intrinsics.checkNotNullExpressionValue(rightContent, "<get-rightContent>(...)");
        ExtensionsKt.gone(rightContent);
    }

    public final void H1() {
        C0OKN c0okn;
        WeakReference<C0OKN> weakReference = this.j;
        if (weakReference != null && (c0okn = weakReference.get()) != null) {
            c0okn.LJII(false);
        }
        TextView tvItemFooter = getTvItemFooter();
        Intrinsics.checkNotNullExpressionValue(tvItemFooter, "<get-tvItemFooter>(...)");
        ExtensionsKt.gone(tvItemFooter);
        View viewFooterDividerLineLeft = getViewFooterDividerLineLeft();
        Intrinsics.checkNotNullExpressionValue(viewFooterDividerLineLeft, "<get-viewFooterDividerLineLeft>(...)");
        ExtensionsKt.gone(viewFooterDividerLineLeft);
        View viewFooterDividerLineRight = getViewFooterDividerLineRight();
        Intrinsics.checkNotNullExpressionValue(viewFooterDividerLineRight, "<get-viewFooterDividerLineRight>(...)");
        ExtensionsKt.gone(viewFooterDividerLineRight);
        E1();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ECPromotionListFooterView", "com_bytedance_android_livesdk_livecommerce_iron_ui_ECPromotionListFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void P1(C0OKM c0okm) {
        if (c0okm != null) {
            if (c0okm.LIZ() != null) {
                if (this.l) {
                    ECDraweeView background = getBackground();
                    Intrinsics.checkNotNullExpressionValue(background, "<get-background>(...)");
                    ExtensionsKt.visible(background);
                }
            } else {
                ECDraweeView background2 = getBackground();
                Intrinsics.checkNotNullExpressionValue(background2, "<get-background>(...)");
                ExtensionsKt.gone(background2);
            }
            if (c0okm.LJ() != null) {
                if (this.l) {
                    ECCustomizedElementView leftContent = getLeftContent();
                    Intrinsics.checkNotNullExpressionValue(leftContent, "<get-leftContent>(...)");
                    ExtensionsKt.visible(leftContent);
                }
            } else {
                ECCustomizedElementView leftContent2 = getLeftContent();
                Intrinsics.checkNotNullExpressionValue(leftContent2, "<get-leftContent>(...)");
                ExtensionsKt.gone(leftContent2);
            }
            if (c0okm.LJII() != null) {
                if (this.l) {
                    ECCustomizedElementView rightContent = getRightContent();
                    Intrinsics.checkNotNullExpressionValue(rightContent, "<get-rightContent>(...)");
                    ExtensionsKt.visible(rightContent);
                    return;
                }
                return;
            }
            ECCustomizedElementView rightContent2 = getRightContent();
            Intrinsics.checkNotNullExpressionValue(rightContent2, "<get-rightContent>(...)");
            ExtensionsKt.gone(rightContent2);
        }
    }

    public final void L1(C0OKN c0okn) {
        String strLJ;
        LifecycleOwner lifecycleOwner;
        C0OKN c0okn2;
        if (c0okn != null) {
            this.j = new WeakReference<>(c0okn);
        }
        WeakReference<C0OKN> weakReference = this.j;
        if (weakReference != null && (c0okn2 = weakReference.get()) != null) {
            c0okn2.LJII(true);
        }
        TextView tvItemFooter = getTvItemFooter();
        Intrinsics.checkNotNullExpressionValue(tvItemFooter, "<get-tvItemFooter>(...)");
        ExtensionsKt.visible(tvItemFooter);
        View viewFooterDividerLineLeft = getViewFooterDividerLineLeft();
        Intrinsics.checkNotNullExpressionValue(viewFooterDividerLineLeft, "<get-viewFooterDividerLineLeft>(...)");
        ExtensionsKt.visible(viewFooterDividerLineLeft);
        View viewFooterDividerLineRight = getViewFooterDividerLineRight();
        Intrinsics.checkNotNullExpressionValue(viewFooterDividerLineRight, "<get-viewFooterDividerLineRight>(...)");
        ExtensionsKt.visible(viewFooterDividerLineRight);
        TextView tvItemFooter2 = getTvItemFooter();
        List<String> listLJI = null;
        if (c0okn != null) {
            strLJ = c0okn.LJ();
        } else {
            strLJ = null;
        }
        tvItemFooter2.setText(strLJ);
        if (c0okn != null) {
            listLJI = c0okn.LJI();
        }
        this.i = listLJI;
        if (c0okn != null && c0okn.LIZJ()) {
            this.l = true;
            if (this.k) {
                P1(c0okn.LJFF());
                return;
            }
            Object context = getContext();
            if (!(context instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) context) == null) {
                return;
            }
            c0okn.LIZLLL(lifecycleOwner, new ALambdaS487S0200000_14(this, c0okn, 15));
            this.k = true;
            return;
        }
        this.l = false;
        E1();
    }

    public ECPromotionListFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 118));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 119));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 120));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 114));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 115));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 116));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 117));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        boolean z;
        int measuredWidth;
        float fLIZIZ;
        super.onMeasure(i, i2);
        if (!ECLiveABUtils.INSTANCE.getECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE()) {
            return;
        }
        int measuredWidth2 = getLeftContent().getMeasuredWidth();
        int measuredWidth3 = getRightContent().getMeasuredWidth();
        boolean z2 = true;
        if (getLeftContent().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getRightContent().getVisibility() != 0) {
            z2 = false;
        }
        if ((!z && !z2) || (measuredWidth = getMeasuredWidth() - UtilityKotlinExtentionsKt.LIZJ(32)) <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getBackground().getLayoutParams();
        if (layoutParams != null) {
            float f = measuredWidth;
            C0OKP c0okp = this.f6817m;
            if (c0okp != null) {
                fLIZIZ = c0okp.LIZIZ();
            } else {
                fLIZIZ = 1.0f;
            }
            int i3 = (int) (f * fLIZIZ);
            if (layoutParams.width != measuredWidth || layoutParams.height != i3) {
                layoutParams.width = measuredWidth;
                layoutParams.height = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getBackground(), layoutParams);
                measureChild(getBackground(), i, i2);
            }
        }
        if (measuredWidth2 + measuredWidth3 <= measuredWidth) {
            return;
        }
        if (z2 && measuredWidth3 > 0 && getRightContent().getChildCount() > 0) {
            ECCustomizedElementView rightContent = getRightContent();
            Intrinsics.checkNotNullExpressionValue(rightContent, "<get-rightContent>(...)");
            int iI1 = I1(rightContent, measuredWidth3, measuredWidth - measuredWidth2);
            if (iI1 != measuredWidth3) {
                measureChild(getRightContent(), i, i2);
            }
            measuredWidth3 = iI1;
        }
        if (z && measuredWidth2 > 0 && getLeftContent().getChildCount() > 0) {
            ECCustomizedElementView leftContent = getLeftContent();
            Intrinsics.checkNotNullExpressionValue(leftContent, "<get-leftContent>(...)");
            if (I1(leftContent, measuredWidth2, measuredWidth - measuredWidth3) != measuredWidth2) {
                measureChild(getLeftContent(), i, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042 A[EDGE_INSN: B:24:0x0042->B:17:0x0042 BREAK  A[LOOP:0: B:5:0x0009->B:28:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[LOOP:0: B:5:0x0009->B:28:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int I1(com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r6, int r7, int r8) {
        /*
            if (r7 > r8) goto L3
            return r7
        L3:
            int r0 = r6.getChildCount()
            int r4 = r0 + (-1)
        L9:
            if (r4 < 0) goto L42
            android.view.View r5 = r6.getChildAt(r4)
            int r4 = r4 + (-1)
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE()
            r3 = 0
            if (r0 == 0) goto L43
            int r2 = r5.getMeasuredWidth()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r0 = X.C291470BNu.LIZ(r5)
            int r2 = r2 + r0
            int r0 = X.C291470BNu.LIZIZ(r5)
            int r2 = r2 + r0
            if (r2 <= 0) goto L40
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            if (r1 == 0) goto L3f
            r1.width = r3
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L3f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r1.leftMargin = r3
            r1.rightMargin = r3
        L3f:
            int r7 = r7 - r2
        L40:
            if (r7 > r8) goto L9
        L42:
            return r7
        L43:
            int r2 = r5.getWidth()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r0 = X.C291470BNu.LIZ(r5)
            int r2 = r2 + r0
            int r0 = X.C291470BNu.LIZIZ(r5)
            int r2 = r2 + r0
            if (r2 <= 0) goto L40
            X.C291470BNu.LJFF(r5, r3)
            X.C291470BNu.LJ(r5, r3)
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L3f
            r0 = r1
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            r0.rightMargin = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r1)
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView.I1(com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(final com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r11, final java.util.List<com.bytedance.android.ec.model.live.ECCustomizedElement> r12, final boolean r13) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView.D1(com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView, java.util.List, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        /*
            r10 = this;
            super.onLayout(r11, r12, r13, r14, r15)
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getECOM_LIVE_FIX_PROMOTION_FOOTER_VIEW_BG_SIZE()
            if (r0 == 0) goto Lc
            return
        Lc:
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getLeftContent()
            int r3 = r0.getWidth()
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getRightContent()
            int r5 = r0.getWidth()
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getLeftContent()
            int r0 = r0.getVisibility()
            r9 = 0
            if (r0 != 0) goto L3a
            r8 = 1
        L28:
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getRightContent()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L38
            r7 = 1
        L33:
            if (r8 != 0) goto L3c
            if (r7 != 0) goto L3c
            return
        L38:
            r7 = 0
            goto L33
        L3a:
            r8 = 0
            goto L28
        L3c:
            int r4 = r10.getWidth()
            int r0 = r10.getPaddingLeft()
            int r4 = r4 - r0
            int r0 = r10.getPaddingRight()
            int r4 = r4 - r0
            int r6 = r10.getWidth()
            r0 = 32
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            int r6 = r6 - r0
            float r1 = (float) r6
            X.0OKP r0 = r10.f6817m
            if (r0 == 0) goto Lc9
            float r0 = r0.LIZIZ()
        L62:
            float r1 = r1 * r0
            int r2 = (int) r1
            com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView r0 = r10.getBackground()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L7d
            int r0 = r1.width
            if (r0 != r6) goto L76
            int r0 = r1.height
            if (r0 == r2) goto L7d
        L76:
            r1.width = r6
            r1.height = r2
            r10.requestLayout()
        L7d:
            if (r4 <= 0) goto Lc5
            int r0 = r3 + r5
            if (r0 <= r4) goto Lc5
            if (r7 == 0) goto La4
            if (r5 <= 0) goto La4
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getRightContent()
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto La4
            int r2 = r4 - r3
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r1 = r10.getRightContent()
            java.lang.String r0 = "<get-rightContent>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = I1(r1, r5, r2)
            if (r0 == r5) goto La3
            r9 = 1
        La3:
            r5 = r0
        La4:
            if (r8 == 0) goto Lc6
            if (r3 <= 0) goto Lc6
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r0 = r10.getLeftContent()
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto Lc6
            int r4 = r4 - r5
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView r1 = r10.getLeftContent()
            java.lang.String r0 = "<get-leftContent>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = I1(r1, r3, r4)
            if (r0 == r3) goto Lc6
        Lc2:
            r10.requestLayout()
        Lc5:
            return
        Lc6:
            if (r9 == 0) goto Lc5
            goto Lc2
        Lc9:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView.onLayout(boolean, int, int, int, int):void");
    }
}
