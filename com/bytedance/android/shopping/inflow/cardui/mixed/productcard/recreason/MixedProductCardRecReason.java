package com.bytedance.android.shopping.inflow.cardui.mixed.productcard.recreason;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MixedProductCardRecReason extends LinearLayout {
    public final LinearLayout.LayoutParams a;
    public final LinearLayout.LayoutParams b;

    public final LinearLayout.LayoutParams getDividerLayoutParams() {
        return this.b;
    }

    public final LinearLayout.LayoutParams getRecReasonLayoutParams() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.mix7.pro104.recreason.MixedProductCardRecReason", "com_bytedance_android_shopping_inflow_cardui_mixed_productcard_recreason_MixedProductCardRecReason_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x011d, code lost:
    
        r3 = new android.widget.ImageView(getContext());
        r2 = com.bytedance.android.ec.core.utils.ResourceHelper.Companion;
        r1 = r3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getContext(...)");
        r3.setImageDrawable(r2.getDrawable(r1, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084e68));
        r3.setScaleType(android.widget.ImageView.ScaleType.CENTER_INSIDE);
        addView(r3, r15.b);
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0112 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.model.FeedCardProduct r16) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.cardui.mixed.productcard.recreason.MixedProductCardRecReason.LIZ(com.bytedance.android.shopping.model.FeedCardProduct):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedProductCardRecReason(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinearLayout.LayoutParams(-2, -2);
        float f = 2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Math.round(getResources().getDisplayMetrics().density * f), Math.round(getResources().getDisplayMetrics().density * f));
        layoutParams.leftMargin = C357840Dtj.LIZIZ(6);
        layoutParams.rightMargin = C357840Dtj.LIZIZ(6);
        layoutParams.gravity = 16;
        this.b = layoutParams;
        setOrientation(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i8 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            view.measure(View.MeasureSpec.makeMeasureSpec(size, 0), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            int measuredWidth = view.getMeasuredWidth();
            if (marginLayoutParams != null) {
                i3 = marginLayoutParams.leftMargin;
            } else {
                i3 = 0;
            }
            int i9 = measuredWidth + i3;
            if (marginLayoutParams != null) {
                i4 = marginLayoutParams.rightMargin;
            } else {
                i4 = 0;
            }
            i7 += i9 + i4;
            if (i7 > size) {
                view.setVisibility(8);
                if (i6 % 2 == 0 && i6 > 0) {
                    ViewKt.getChildren(this).get(i6 - 1).setVisibility(8);
                }
            } else {
                i5 = i7;
            }
            i6 = i8;
        }
        setMeasuredDimension(i5, getMeasuredHeight());
    }
}
