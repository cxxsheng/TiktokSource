package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0DEH;
import X.C0XNL;
import X.C1392005Qd;
import X.C426500GhB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InnerProductPriceView extends FrameLayout {

    /* loaded from: classes53.dex */
    public static final class DepositPriceViewImpl implements C0DEH {
        public PriceView LIZ;
        public PriceView LIZIZ;

        @Override // X.C0DEH
        public final void LIZIZ(PromotionProductStruct promotionProductStruct) {
            PromotionProductPriceStruct productPrice = promotionProductStruct.getProductPrice();
            PriceView priceView = this.LIZ;
            if (priceView != null) {
                priceView.updatePrice(new ALambdaS891S0100000_7(productPrice, 523));
            }
            PriceView priceView2 = this.LIZIZ;
            if (priceView2 != null) {
                priceView2.updatePrice(new ALambdaS480S0200000_7(productPrice, this, 191));
            }
        }

        @Override // X.C0DEH
        public final View LIZ(LayoutInflater inflater, InnerProductPriceView parent) throws Throwable {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07b4, parent, false);
            this.LIZ = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fvu);
            this.LIZIZ = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uey);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.InnerProductPriceView", "com_ss_android_ugc_aweme_commerce_sdk_widget_InnerProductPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* loaded from: classes53.dex */
    public static final class NormalPriceViewImpl implements C0DEH {
        public PriceView LIZ;
        public TextView LIZIZ;

        @Override // X.C0DEH
        public final void LIZIZ(PromotionProductStruct promotionProductStruct) {
            long jLongValue;
            Context context;
            Long sales;
            PromotionProductPriceStruct productPrice = promotionProductStruct.getProductPrice();
            PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
            if (baseInfo != null && (sales = baseInfo.getSales()) != null) {
                jLongValue = sales.longValue();
            } else {
                jLongValue = 0;
            }
            TextView textView = this.LIZIZ;
            if (textView != null && (context = textView.getContext()) != null) {
                PriceView priceView = this.LIZ;
                if (priceView != null) {
                    priceView.updatePrice(new ALambdaS480S0200000_7(productPrice, this, 192));
                }
                if (jLongValue == 0) {
                    TextView textView2 = this.LIZIZ;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                TextView textView3 = this.LIZIZ;
                if (textView3 == null) {
                    return;
                }
                textView3.setText(C1392005Qd.LIZIZ(context, R.string.__res_0x7f1117ef, C426500GhB.LIZ(jLongValue)));
            }
        }

        @Override // X.C0DEH
        public final View LIZ(LayoutInflater inflater, InnerProductPriceView parent) throws Throwable {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07bb, parent, false);
            this.LIZ = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qhh);
            this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sfp);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    /* loaded from: classes53.dex */
    public static final class PromotionCommonPriceViewImpl implements C0DEH {
        public TextView LIZ;
        public PriceView LIZIZ;
        public TextView LIZJ;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0171  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00d1 A[PHI: r9
          0x00d1: PHI (r9v8 java.lang.String) = (r9v10 java.lang.String), (r9v11 java.lang.String) binds: [B:19:0x004a, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.C0DEH
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r14) {
            /*
                Method dump skipped, instructions count: 380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.widget.InnerProductPriceView.PromotionCommonPriceViewImpl.LIZIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct):void");
        }

        @Override // X.C0DEH
        public final View LIZ(LayoutInflater inflater, InnerProductPriceView parent) throws Throwable {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07bc, parent, false);
            this.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qa8);
            this.LIZIZ = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qhh);
            this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sfp);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerProductPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
