package com.bytedance.android.shopping.product.flow.view.info;

import X.C0XNL;
import X.C337190D3q;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class ProductFlowCardTitleView extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public final TextView a;
    public final View b;
    public Disposable c;

    public final void setIconMarginRight(int i) {
    }

    public final TextView getTextview() {
        return this.a;
    }

    public final void setLineSpacingExtra(float f) {
        this.a.setLineSpacing(f, 1.0f);
    }

    public final void setLines(int i) {
        this.a.setLines(i);
    }

    public final void setMaxLine(int i) {
        this.a.setMaxLines(i);
    }

    public final void setTextAndIconSizeDP(float f) {
        this.a.setTextSize(1, f);
    }

    public final void setArrowStyleVisible(boolean z) {
        if (z) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }

    public final void setTextStyle(boolean z) {
        if (z) {
            this.a.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            this.a.setTypeface(Typeface.defaultFromStyle(0));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.v.inf7.ProductFlowCardTitleView", "com_bytedance_android_shopping_product_flow_view_info_ProductFlowCardTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductFlowCardTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e26, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e26, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.TextReverse));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r10, com.bytedance.android.ec.model.ECUrlModel r11, com.bytedance.android.ec.model.ECUrlModel r12) {
        /*
            r9 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r12 == 0) goto La
            r3.add(r12)
        La:
            if (r11 == 0) goto Lf
            r3.add(r11)
        Lf:
            r1 = 14
            if (r11 == 0) goto L2e
            int r0 = r11.getHeight()
            if (r0 > 0) goto L30
        L19:
            com.bytedance.android.ec.core.utils.SpanUtil r2 = com.bytedance.android.ec.core.utils.SpanUtil.INSTANCE
            r5 = 1082130432(0x40800000, float:4.0)
            float r6 = (float) r1
            android.widget.TextView r7 = r9.a
            java.lang.Float r8 = java.lang.Float.valueOf(r5)
            r4 = r10
            io.reactivex.disposables.Disposable r0 = r2.buildPicturesTextSpan(r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L2d
            r9.c = r0
        L2d:
            return
        L2e:
            r0 = 14
        L30:
            r1 = r0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardTitleView.LIZ(java.lang.String, com.bytedance.android.ec.model.ECUrlModel, com.bytedance.android.ec.model.ECUrlModel):void");
    }
}
