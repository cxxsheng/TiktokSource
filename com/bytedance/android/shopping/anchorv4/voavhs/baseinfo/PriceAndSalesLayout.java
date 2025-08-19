package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0XNL;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceAndSalesLayout extends ConstraintLayout {
    public Map<Integer, View> a;

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.bas45.PriceAndSalesLayout", "com_bytedance_android_shopping_anchorv4_voavhs_baseinfo_PriceAndSalesLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceAndSalesLayout(FragmentActivity context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3406, this, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement r5, com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement r6, com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement r7) {
        /*
            r4 = this;
            if (r5 == 0) goto L4f
            X.0Cep r0 = r5.getFont()
            java.lang.String r1 = "#FE2C55"
            if (r0 == 0) goto L13
            com.bytedance.android.shopping.anchorv4.dto.base.FontStyle r0 = r0.LIZIZ()
            if (r0 == 0) goto L13
            r0.setTextColor(r1)
        L13:
            X.0Cep r0 = r5.getFont()
            if (r0 == 0) goto L22
            com.bytedance.android.shopping.anchorv4.dto.base.FontStyle r0 = r0.LIZ()
            if (r0 == 0) goto L22
            r0.setTextColor(r1)
        L22:
            X.0Cep r0 = r5.getFont()
            if (r0 == 0) goto L31
            com.bytedance.android.shopping.anchorv4.dto.base.FontStyle r0 = r0.LIZJ()
            if (r0 == 0) goto L31
            r0.setTextColor(r1)
        L31:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r5.getPrefix()
            if (r0 == 0) goto L40
            com.bytedance.android.shopping.anchorv4.dto.base.FontStyle r0 = r0.getFontStyle()
            if (r0 == 0) goto L40
            r0.setTextColor(r1)
        L40:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r5.getSuffix()
            if (r0 == 0) goto L4f
            com.bytedance.android.shopping.anchorv4.dto.base.FontStyle r0 = r0.getFontStyle()
            if (r0 == 0) goto L4f
            r0.setTextColor(r1)
        L4f:
            r0 = 2131365751(0x7f0a0f77, float:1.8351376E38)
            android.view.View r1 = r4.D1(r0)
            X.0Cbm r0 = new X.0Cbm
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            r1 = 2131365748(0x7f0a0f74, float:1.835137E38)
            android.view.View r0 = r4.D1(r1)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView r0 = (com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView) r0
            r0.LJIJJ(r5)
            android.view.View r1 = r4.D1(r1)
            com.bytedance.android.ec.core.widget.price.PriceView r1 = (com.bytedance.android.ec.core.widget.price.PriceView) r1
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$2 r0 = new com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$2
            r0.<init>()
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$2 r0 = (com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$2) r0
            r1.updatePrice(r0)
            r2 = 2131365744(0x7f0a0f70, float:1.8351362E38)
            android.view.View r0 = r4.D1(r2)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView r0 = (com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView) r0
            r0.LJIJJ(r6)
            android.view.View r1 = r4.D1(r2)
            com.bytedance.android.ec.core.widget.price.PriceView r1 = (com.bytedance.android.ec.core.widget.price.PriceView) r1
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$3 r0 = new com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$3
            r0.<init>()
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$3 r0 = (com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$3) r0
            r1.updatePrice(r0)
            r1 = 1
            r3 = 0
            if (r6 == 0) goto Ld0
            int r0 = r6.getBgType()
            if (r0 != r1) goto Lb4
            android.view.View r1 = r4.D1(r2)
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$4 r0 = new com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$4
            r0.<init>()
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$4 r0 = (com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout$bindPrice$4) r0
            android.graphics.drawable.Drawable r0 = com.bytedance.commerce.base.drawable.DrawableDslKt.shapeDrawable(r0)
            r1.setBackground(r0)
            if (r6 == 0) goto Ld0
        Lb4:
            int r0 = r6.getBgType()
            if (r0 != 0) goto Ld0
            android.view.View r2 = r4.D1(r2)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Ld0
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto Ld0
            r1.setMarginStart(r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        Ld0:
            r0 = 2131365747(0x7f0a0f73, float:1.8351368E38)
            android.view.View r0 = r4.D1(r0)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView r0 = (com.bytedance.android.shopping.anchorv4.voavhs.base.elements.PriceElementView) r0
            r0.LJIJJ(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.PriceAndSalesLayout.E1(com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement, com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement, com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement):void");
    }
}
