package com.bytedance.android.shopping.inflow.cardui.mixed.productcard.pricesale;

import X.C0XNL;
import X.C337620D5h;
import X.C338820D9x;
import X.C345000DXr;
import X.C347140DcT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MixedProductCardPriceView extends LinearLayout {
    public final PriceView a;
    public final TextView b;
    public final TextView c;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.mix7.pro104.pricesale.MixedProductCardPriceView", "com_bytedance_android_shopping_inflow_cardui_mixed_productcard_pricesale_MixedProductCardPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedProductCardPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d34d4, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ndf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZ(C338820D9x goodInfo, String str) {
        String strLJ;
        long jLongValue;
        Intrinsics.checkNotNullParameter(goodInfo, "goodInfo");
        Long l = goodInfo.c;
        if (l == null) {
            strLJ = "";
        } else {
            strLJ = C347140DcT.LJ(l.longValue());
        }
        Long minPrice = goodInfo.q.getMinPrice();
        if (minPrice != null) {
            strLJ = C347140DcT.LJ(minPrice.longValue());
        }
        if (C337620D5h.LIZJ(strLJ)) {
            setVisibility(0);
            this.a.setPriceText(strLJ);
            this.a.setExtraText(null);
            if (C337620D5h.LIZJ(str)) {
                this.b.setText(str);
            } else {
                this.b.setText("");
            }
            if (goodInfo.f != null) {
                TextView textView = this.c;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Object[] objArr = new Object[1];
                Long l2 = goodInfo.f;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                objArr[0] = C345000DXr.LIZ(jLongValue);
                textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f1182ea, objArr));
                this.c.setVisibility(0);
                return;
            }
            this.c.setVisibility(4);
            return;
        }
        setVisibility(8);
    }
}
