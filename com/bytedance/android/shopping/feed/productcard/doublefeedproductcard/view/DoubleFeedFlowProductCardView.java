package com.bytedance.android.shopping.feed.productcard.doublefeedproductcard.view;

import X.C0DC3;
import X.C0DE8;
import X.C0XNL;
import X.C1385705Ns;
import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.widget.TinyCardPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardTitleView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class DoubleFeedFlowProductCardView extends C0DC3 {
    @Override // X.C0DC3, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.DoubleFeedFlowProductCardView", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_DoubleFeedFlowProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0DC3
    public final void LIZ(final C0DE8 c0de8) {
        PromotionProductStruct promotionInfo;
        TinyCardPriceView priceView;
        super.LIZ(c0de8);
        Promotion promotionLJFF = c0de8.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (priceView = getPriceView()) != null) {
            priceView.LIZ(promotionInfo);
        }
        TextView buyButtonView = getBuyButtonView();
        if (buyButtonView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buyButtonView, new View.OnClickListener() { // from class: com.bytedance.android.shopping.feed.productcard.doublefeedproductcard.view.DoubleFeedFlowProductCardView$bind$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, DoubleFeedFlowProductCardView$bind$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(DoubleFeedFlowProductCardView$bind$2 doubleFeedFlowProductCardView$bind$2, View view) {
                    FragmentActivity fragmentActivity;
                    doubleFeedFlowProductCardView$bind$2.getClass();
                    Intrinsics.checkNotNull(view);
                    Context context = this.getContext();
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    final C0DE8 c0de82 = c0de8;
                    final DoubleFeedFlowProductCardView doubleFeedFlowProductCardView = this;
                    ProductFeedActionHelper.LIZLLL(view, fragmentActivity, c0de82, new ILogClickBuyButtonCallback() { // from class: X.0DC4
                        @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
                        public final void logWhenClickBuyButton(String enterPageType, boolean z, Map<String, String> map) {
                            Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                            C0DE8 c0de83 = c0de82;
                            Boolean bool = Boolean.FALSE;
                            feedProductEventTracker.getClass();
                            FeedProductEventTracker.LJIIJJI(c0de83, "button", null, null, bool, null, null);
                            Context context2 = doubleFeedFlowProductCardView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            FeedProductEventTracker.LJIJJ(feedProductEventTracker, context2, c0de82, enterPageType, null, null, 56);
                            EventBusWrapper.post(new C331890Csy());
                        }
                    }, new ALambdaS891S0100000_7(doubleFeedFlowProductCardView, 350), null, null, null, null, false, null, null, null, 8160);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + doubleFeedFlowProductCardView$bind$2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.DoubleFeedFlowProductCardView$bind$2", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_DoubleFeedFlowProductCardView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ECDraweeView productImage = getProductImage();
        if (productImage != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productImage, new ACListenerS20S0200000_7(this, c0de8, 14));
        }
        View productCardRootView = getProductCardRootView();
        if (productCardRootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardRootView, new ACListenerS20S0200000_7(this, c0de8, 15));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedFlowProductCardView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ProductFlowCardTitleView productTitle = getProductTitle();
        if (productTitle != null) {
            productTitle.setMaxLine(2);
        }
        if (ECAppInfoService.INSTANCE.fontLargeScale()) {
            TinyCardPriceView priceView = getPriceView();
            if (priceView != null) {
                priceView.setNeedShowSalesAndSuffixText(false);
            }
        } else {
            TinyCardPriceView priceView2 = getPriceView();
            if (priceView2 != null) {
                priceView2.setNeedShowSalesTextWhenSuffixGone(true);
            }
        }
        ProductFlowCardTitleView productTitle2 = getProductTitle();
        if (productTitle2 != null) {
            int imageSize = getImageSize() + C1385705Ns.LIZ(getImageSize() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), productTitle2.getTextview(), getTestText()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View productCardRootView = getProductCardRootView();
            ViewGroup.LayoutParams layoutParams = productCardRootView != null ? productCardRootView.getLayoutParams() : null;
            if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
                layoutParams.height = imageSize;
                View productCardRootView2 = getProductCardRootView();
                if (productCardRootView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardRootView2, layoutParams);
                }
            }
        }
    }
}
