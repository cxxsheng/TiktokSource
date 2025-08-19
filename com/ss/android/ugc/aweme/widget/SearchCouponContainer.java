package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C0YMY;
import X.C0YN2;
import X.C0YN5;
import X.C938603ev;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;

/* loaded from: classes15.dex */
public class SearchCouponContainer extends LinearLayout {
    public int a;
    public float b;
    public float c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public final int h;
    public C0YMY i;
    public Boolean j;
    public Function0<Unit> k;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public final int getCouponLeftAndRightPadding() {
        return this.e;
    }

    public final int getCouponLineHeight() {
        return this.d;
    }

    public final float getCouponTextSize() {
        return this.c;
    }

    public final Function0<Unit> getLayoutChildrenMethod() {
        return this.k;
    }

    public final C0YMY getListener() {
        return this.i;
    }

    public final float getMGap() {
        return this.b;
    }

    public final int getMRemainWidth() {
        return this.a;
    }

    public final boolean getMatchParent() {
        return this.f;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void setCouponLeftAndRightPadding(int i) {
        this.e = i;
    }

    public final void setCouponLineHeight(int i) {
        this.d = i;
    }

    public final void setCouponTextSize(float f) {
        this.c = f;
    }

    public final void setLayoutChildrenMethod(Function0<Unit> function0) {
        this.k = function0;
    }

    public final void setListener(C0YMY c0ymy) {
        this.i = c0ymy;
    }

    public final void setMGap(float f) {
        this.b = f;
    }

    public final void setMRemainWidth(int i) {
        this.a = i;
    }

    public final void setMatchParent(boolean z) {
        this.f = z;
    }

    public static int LIZJ(List list) {
        int iIntValue;
        Iterator it = list.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            Integer textSize = ((Coupon) it.next()).getTextSize();
            if (textSize != null) {
                iIntValue = textSize.intValue();
            } else {
                iIntValue = 0;
            }
            iMax = Math.max(iIntValue, iMax);
        }
        return iMax;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchCouponContainer", "com_ss_android_ugc_aweme_widget_SearchCouponContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0YN5 LIZLLL(java.lang.Boolean r8) {
        /*
            r7 = this;
            boolean r0 = X.C877120YMh.LIZ
            r4 = 0
            r6 = 0
            if (r0 == 0) goto L65
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L85
            X.0ZK7 r1 = r0.LJJIJLIJ()
        L15:
            boolean r0 = r1 instanceof X.InterfaceC1199880hDj
            if (r0 == 0) goto L83
            if (r1 == 0) goto L83
            X.0YN5 r5 = r1.LIZIZ()
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L63
            if (r5 == 0) goto L65
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.c
            if (r0 == 0) goto L81
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
        L31:
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r2)
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            r1 = 16
            r5.setGravity(r1)
            r3.topMargin = r4
            r3.bottomMargin = r4
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.c
            if (r0 == 0) goto L48
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        L48:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.e
            if (r0 == 0) goto L50
            android.view.ViewGroup$LayoutParams r6 = r0.getLayoutParams()
        L50:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            r5.setGravity(r1)
            r6.topMargin = r4
            r6.bottomMargin = r4
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.e
            if (r0 == 0) goto L63
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r6)
        L63:
            if (r5 != 0) goto L80
        L65:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto L87
            X.0YN5 r5 = new X.0YN5
            android.content.Context r1 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            float r0 = X.C938603ev.LIZ(r4)
            int r0 = (int) r0
            r5.<init>(r1, r0, r4)
        L80:
            return r5
        L81:
            r3 = r6
            goto L31
        L83:
            r5 = r6
            goto L1f
        L85:
            r1 = r6
            goto L15
        L87:
            X.0YN5 r5 = new X.0YN5
            android.content.Context r0 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.SearchCouponContainer.LIZLLL(java.lang.Boolean):X.0YN5");
    }

    public void setCoupons(List<Coupon> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            setVisibility(8);
            C0YMY c0ymy = this.i;
            if (c0ymy != null) {
                c0ymy.LIZ(null, null);
                return;
            }
            return;
        }
        setVisibility(0);
        C0YN5 c0yn5LIZLLL = LIZLLL(this.j);
        if (this.g) {
            int i = this.e;
            int i2 = this.h;
            c0yn5LIZLLL.setPadding(i, i2, i, i2);
        } else {
            c0yn5LIZLLL.setLeftAndRightPadding(this.e);
        }
        Coupon coupon = new Coupon();
        coupon.setFirstTag("未知");
        coupon.setSecondTag("未知");
        c0yn5LIZLLL.setCouponInfo(coupon);
        int iLIZJ = LIZJ(list);
        c0yn5LIZLLL.setSubInfoTextSize(Math.max(this.c, C938603ev.LIZ(iLIZJ)));
        int iMax = Math.max(this.d, (int) C938603ev.LIZ(iLIZJ + 4));
        c0yn5LIZLLL.setLineHeight(iMax);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Math.max(C0YN2.LJI(c0yn5LIZLLL).LIZIZ, iMax);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.k = new ALambdaS546S0200000_21(this, (SearchCouponContainer) list, (List<Coupon>) 94);
        if (getMeasuredWidth() > 0) {
            Function0<Unit> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
            this.k = null;
        }
    }

    public SearchCouponContainer(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, 0);
        float fLIZ = C938603ev.LIZ(2);
        this.b = fLIZ;
        this.c = C938603ev.LIZ(10);
        this.d = (int) C938603ev.LIZ(14);
        this.e = (int) C938603ev.LIZ(2);
        this.h = (int) C938603ev.LIZ(0);
        this.j = Boolean.FALSE;
        setOrientation(0);
        if (context != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bf6}, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                fLIZ = typedArrayObtainStyledAttributes.getDimension(0, fLIZ);
            }
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        this.b = fLIZ;
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            function0.invoke();
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
