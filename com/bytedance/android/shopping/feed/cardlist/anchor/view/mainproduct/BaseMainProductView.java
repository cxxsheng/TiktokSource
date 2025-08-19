package com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct;

import X.C0DE8;
import X.C0DKQ;
import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.widget.inflowcardtitle.InFlowCardTitleView;
import com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseMainProductView extends FrameLayout {
    public C0DKQ a;
    public Map<String, String> b;
    public C0DE8 c;
    public AnchorV3Param d;
    public ViewGroup e;
    public ECDraweeView f;
    public InFlowCardTitleView g;
    public InFlowSellingPointAreaView h;
    public PriceView i;
    public InflowFeedBottomBarView j;
    public String k;

    public abstract int getLayout();

    public final AnchorV3Param getAnchorV3Param() {
        return this.d;
    }

    public final InflowFeedBottomBarView getBuyButton() {
        return this.j;
    }

    public final ViewGroup getContainer() {
        return this.e;
    }

    public final C0DE8 getData() {
        return this.c;
    }

    public final String getInflowMainCardLocationType() {
        return this.k;
    }

    public final Map<String, String> getLogExtra() {
        return this.b;
    }

    public final PriceView getPriceView() {
        return this.i;
    }

    public final ECDraweeView getProductPic() {
        return this.f;
    }

    public final InFlowSellingPointAreaView getProductSellingPoint() {
        return this.h;
    }

    public final InFlowCardTitleView getProductTitle() {
        return this.g;
    }

    public final C0DKQ getViewListener() {
        return this.a;
    }

    public void LIZJ() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        InFlowSellingPointAreaView inFlowSellingPointAreaView;
        C0DE8 c0de8 = this.c;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (inFlowSellingPointAreaView = this.h) != null) {
            inFlowSellingPointAreaView.setContentColor(R.color.__res_0x7f060b03);
            inFlowSellingPointAreaView.setSellTextSize(11.0f);
            inFlowSellingPointAreaView.setSellTextStyle(400);
            inFlowSellingPointAreaView.LIZ(c0de8, promotionInfo, this.d);
        }
    }

    public final Drawable getBackGroundDrawable() {
        try {
            InflowFeedBottomBarView inflowFeedBottomBarView = this.j;
            boolean z = false;
            if (inflowFeedBottomBarView != null && inflowFeedBottomBarView.getBuyButtonActivityType() == 8) {
                z = true;
            }
            if (!z) {
                return getResources().getDrawable(R.drawable.__res_0x7f0818e5);
            }
            return getResources().getDrawable(R.drawable.__res_0x7f080418);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.an.v.mainproduct.BaseMainProductView", "gbacgrodra1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setAnchorV3Param(AnchorV3Param anchorV3Param) {
        this.d = anchorV3Param;
    }

    public final void setBuyButton(InflowFeedBottomBarView inflowFeedBottomBarView) {
        this.j = inflowFeedBottomBarView;
    }

    public final void setContainer(ViewGroup viewGroup) {
        this.e = viewGroup;
    }

    public final void setData(C0DE8 c0de8) {
        this.c = c0de8;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.b = map;
    }

    public final void setPriceView(PriceView priceView) {
        this.i = priceView;
    }

    public final void setProductPic(ECDraweeView eCDraweeView) {
        this.f = eCDraweeView;
    }

    public final void setProductSellingPoint(InFlowSellingPointAreaView inFlowSellingPointAreaView) {
        this.h = inFlowSellingPointAreaView;
    }

    public final void setProductTitle(InFlowCardTitleView inFlowCardTitleView) {
        this.g = inFlowCardTitleView;
    }

    public final void setViewListener(C0DKQ c0dkq) {
        this.a = c0dkq;
    }

    public final void setInflowMainCardLocationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.an.v.mainproduct.BaseMainProductView", "com_bytedance_android_shopping_feed_cardlist_anchor_view_mainproduct_BaseMainProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r2, java.lang.String r3) {
        /*
            if (r3 == 0) goto L2d
            int r0 = r3.length()
            if (r0 == 0) goto L26
            if (r2 == 0) goto L24
            int r0 = r2.length()
            if (r0 == 0) goto L24
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "  "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L23:
            return r2
        L24:
            if (r3 == 0) goto L2d
        L26:
            int r0 = r3.length()
            if (r0 == 0) goto L2d
            return r3
        L2d:
            if (r2 == 0) goto L35
            int r0 = r2.length()
            if (r0 != 0) goto L23
        L35:
            java.lang.String r2 = ""
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView.LIZIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMainProductView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = "";
        ShoppingAsyncInflater.Companion.get(context).getView(getLayout(), this, true);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.f = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltf);
        this.g = (InFlowCardTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lth);
        this.h = (InFlowSellingPointAreaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltg);
        this.i = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lte);
        this.j = (InflowFeedBottomBarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltc);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C0DE8 r25, X.C0DKQ r26, java.util.Map<java.lang.String, java.lang.String> r27) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView.LIZ(X.0DE8, X.0DKQ, java.util.Map):void");
    }
}
