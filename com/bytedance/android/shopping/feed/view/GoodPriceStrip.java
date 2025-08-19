package com.bytedance.android.shopping.feed.view;

import X.C0DIU;
import X.C0DIY;
import X.C0DIZ;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C340930DIa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS15S0000100_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GoodPriceStrip extends FrameLayout {
    public final ECDraweeView a;
    public final TextView b;
    public final PriceView c;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.GoodPriceStrip", "com_bytedance_android_shopping_feed_view_GoodPriceStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodPriceStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d2c, this, true);
        this.a = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6p);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6q);
        this.c = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6m);
    }

    public final void LIZ(C0DIU iGoodPriceStrip, C340930DIa resourceBarData) {
        C0DIY c0diy;
        C0DIZ c0dizLIZ;
        Long lLIZ;
        String firstUrl;
        ECUrlModel eCUrlModelLIZLLL;
        Intrinsics.checkNotNullParameter(resourceBarData, "resourceBarData");
        Intrinsics.checkNotNullParameter(iGoodPriceStrip, "iGoodPriceStrip");
        List<C0DIY> listLIZ = resourceBarData.LIZ();
        if (listLIZ != null) {
            c0diy = (C0DIY) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
        } else {
            c0diy = null;
        }
        ECDraweeView eCDraweeView = this.a;
        if (eCDraweeView != null) {
            if (c0diy != null && (eCUrlModelLIZLLL = c0diy.LIZLLL()) != null) {
                firstUrl = eCUrlModelLIZLLL.getFirstUrl();
            } else {
                firstUrl = null;
            }
            ImageHelper.LJ(eCDraweeView, firstUrl, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, 120);
        }
        TextView textView = this.b;
        if (textView != null) {
            String strLIZIZ = resourceBarData.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            textView.setText(strLIZIZ);
        }
        PriceView priceView = this.c;
        if (priceView != null) {
            priceView.setVisibility(8);
        }
        if (c0diy != null && (c0dizLIZ = c0diy.LIZ()) != null && (lLIZ = c0dizLIZ.LIZ()) != null && lLIZ.longValue() > 0) {
            long jLongValue = lLIZ.longValue();
            PriceView priceView2 = this.c;
            if (priceView2 != null) {
                priceView2.setVisibility(0);
                priceView2.updatePrice(new ALambdaS15S0000100_7(jLongValue, 3));
            }
        }
        C321390Cc2.LIZIZ(this, null, null, new ALambdaS480S0200000_7(iGoodPriceStrip, resourceBarData, 99));
        iGoodPriceStrip.LIZIZ(resourceBarData);
    }
}
