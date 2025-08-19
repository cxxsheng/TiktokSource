package com.bytedance.android.shopping.feed.widget;

import X.AbstractC339970DEi;
import X.AbstractViewOnClickListenerC324150CgU;
import X.C02YH;
import X.C0D55;
import X.C0D5L;
import X.C0D93;
import X.C0D9F;
import X.C0DAJ;
import X.C0DCA;
import X.C0DCV;
import X.C0DE8;
import X.C0DEG;
import X.C0DEP;
import X.C0DF2;
import X.C0DFS;
import X.C0DG6;
import X.C0DIW;
import X.C0DJV;
import X.C0DJW;
import X.C0DJX;
import X.C0XNL;
import X.C2163108Ss;
import X.C321390Cc2;
import X.C337190D3q;
import X.C337520D4x;
import X.C337620D5h;
import X.C338660D9h;
import X.C338810D9w;
import X.C338820D9x;
import X.C339470DCk;
import X.C339930DEe;
import X.C339950DEg;
import X.C339960DEh;
import X.C339980DEj;
import X.C340060DEr;
import X.C341030DIk;
import X.C345000DXr;
import X.C357840Dtj;
import X.InterfaceC340650DGy;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.BenefitComponent;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStructV2;
import com.bytedance.android.ec.model.response.anchorv3.CountDown;
import com.bytedance.android.ec.model.response.anchorv3.MarketingTip;
import com.bytedance.android.ec.model.response.anchorv3.MarketingTipComponent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAppointment;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.detail.widget.InflowFeedServiceView;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.view.InflowFeedCommentView;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowCardBuyButton;
import com.bytedance.android.shopping.inflow.detail.viewholder.info.BenefitGroupLayout;
import com.bytedance.android.shopping.inflow.detail.viewholder.info.MarketingBannerLayout;
import com.bytedance.android.shopping.inflow.view.TopRoundRelativeLayout;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPrefixActivityIconPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPriceAndSalesView;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class BaseCardDetailView extends FrameLayout implements InterfaceC340650DGy {
    public final MarketingBannerLayout A;
    public final boolean B;
    public final LinearLayout.LayoutParams C;
    public final FrameLayout.LayoutParams D;
    public final FrameLayout.LayoutParams E;
    public final View F;
    public Function3<? super View, ? super String, ? super String, Unit> G;
    public final FrameLayout.LayoutParams H;
    public final LinearLayout.LayoutParams I;

    /* renamed from: J, reason: collision with root package name */
    public final FrameLayout f7127J;
    public InflowFeedServiceView K;
    public MutableLiveData<SpecDetail> L;
    public MutableLiveData<SkuProductDetailInfo> M;
    public final AObjectS147S0100000_7 N;

    /* renamed from: O, reason: collision with root package name */
    public final C0DEG f7128O;
    public AbstractC339970DEi a;
    public FrameLayout b;
    public InflowSkuWidget c;
    public TopRoundRelativeLayout d;
    public View e;
    public View f;
    public View g;
    public ViewGroup h;
    public LinearLayout i;
    public final FrameLayout j;
    public InflowFeedBottomBarView k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public TopRoundRelativeLayout f7129m;
    public View n;
    public final FrameLayout o;
    public C0DJW p;
    public C0DG6 q;
    public PromotionProductStruct r;
    public ProductFeedViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public C0D9F f7130t;
    public C0DE8 u;
    public InflowFeedCommentView v;
    public View w;
    public ViewGroup x;
    public final BenefitGroupLayout y;
    public final ExchangeCouponView z;

    public void LJ() {
    }

    public final C0DE8 getAnchorInflowFeedItem() {
        return this.u;
    }

    public final TopRoundRelativeLayout getBarContainer() {
        return this.f7129m;
    }

    public final C0DCV getBottomBarCallBack() {
        return this.f7128O;
    }

    public final InflowFeedBottomBarView getBottomBarView() {
        return this.k;
    }

    public final AbstractC339970DEi getCardHeaderView() {
        return this.a;
    }

    public final View getDetailRootView() {
        return this.n;
    }

    public final ViewGroup getDiscountInfoContainer() {
        return this.x;
    }

    public final LinearLayout getExtraInfoContainer() {
        return this.i;
    }

    public final FrameLayout getHeaderViewContainer() {
        return this.b;
    }

    public final View getPriceAndSalesView() {
        return this.e;
    }

    public final TopRoundRelativeLayout getPriceContainer() {
        return this.d;
    }

    public final View getProductTitleDivider() {
        return this.g;
    }

    public final View getProductTitleView() {
        return this.f;
    }

    public final FrameLayout getRightContainerView() {
        return this.f7127J;
    }

    public final LinearLayout.LayoutParams getRightContainerViewParams() {
        return this.I;
    }

    public final InflowFeedServiceView getRightSafeguardInfoView() {
        return this.K;
    }

    public final FrameLayout.LayoutParams getRightSafeguardInfoViewParams() {
        return this.H;
    }

    public final ViewGroup getSameProductEntrance() {
        return this.h;
    }

    public final MutableLiveData<SkuProductDetailInfo> getSkuProductDetailInfo() {
        return this.M;
    }

    public final InflowSkuWidget getSkuWidget() {
        return this.c;
    }

    public final MutableLiveData<SpecDetail> getSpecDetailLiveData() {
        return this.L;
    }

    public final View getStrokeView() {
        return this.F;
    }

    public final ProductFeedViewModel getViewModel() {
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ECViewFlipper eCViewFlipper;
        super.onAttachedToWindow();
        InflowFeedCommentView inflowFeedCommentView = this.v;
        if (inflowFeedCommentView != null && (eCViewFlipper = inflowFeedCommentView.b) != null) {
            eCViewFlipper.startFlipping();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MutableLiveData<C0DFS> mutableLiveData;
        ECViewFlipper eCViewFlipper;
        super.onDetachedFromWindow();
        InflowFeedCommentView inflowFeedCommentView = this.v;
        if (inflowFeedCommentView != null && (eCViewFlipper = inflowFeedCommentView.b) != null) {
            eCViewFlipper.stopFlipping();
        }
        ProductFeedViewModel productFeedViewModel = this.s;
        if (productFeedViewModel != null && (mutableLiveData = productFeedViewModel.s) != null) {
            mutableLiveData.removeObserver(this.N);
        }
    }

    public final void LJI() {
        Long sales;
        PromotionProductBaseStruct baseInfo;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionProductStruct promotionProductStruct = this.r;
        if (promotionProductStruct != null) {
            ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotionProductStruct);
            LIZLLL(activityVOLIZJ);
            AnchorV3Param anchorV3ParamAl1 = null;
            commonGirdleV2 = null;
            commonGirdleV2 = null;
            CommonGirdleStructV2 commonGirdleV2 = null;
            if (this.B) {
                C0DG6 c0dg6 = this.q;
                if (c0dg6 != null) {
                    PromotionProductStruct promotionProductStruct2 = this.r;
                    if (promotionProductStruct2 != null && (privilegeInfo = promotionProductStruct2.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null) {
                        commonGirdleV2 = activities.getCommonGirdleV2();
                    }
                    c0dg6.LIZIZ(commonGirdleV2);
                    return;
                }
                return;
            }
            C0DJW c0djw = this.p;
            if (c0djw == null) {
                return;
            }
            PromotionProductStruct promotionProductStruct3 = this.r;
            if (promotionProductStruct3 != null && (baseInfo = promotionProductStruct3.getBaseInfo()) != null) {
                sales = baseInfo.getSales();
            } else {
                sales = null;
            }
            ProductFeedViewModel productFeedViewModel = this.s;
            if (productFeedViewModel != null) {
                anchorV3ParamAl1 = productFeedViewModel.al1();
            }
            c0djw.LJ(activityVOLIZJ, sales, anchorV3ParamAl1, this.r);
        }
    }

    @Override // X.InterfaceC340650DGy
    public final void LIZ() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        JSONObject jSONObjectOrNull;
        String sourcePage;
        String productId;
        AnchorV3Param anchorV3ParamAl1;
        String videoId;
        String strOptString;
        AnchorV3Param anchorV3ParamAl12;
        AnchorV3PromotionRequestParam requestParam;
        String logExtra;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        C0DE8 c0de8 = this.u;
        feedProductEventTracker.getClass();
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            C340060DEr c340060DEr = new C340060DEr();
            PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
            if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null) {
                jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra);
            } else {
                jSONObjectOrNull = null;
            }
            c340060DEr.a = "product_flow_page";
            ProductFeedViewModel productFeedViewModel = c0de8.LJIJ;
            String str = "";
            if (productFeedViewModel == null || (anchorV3ParamAl12 = productFeedViewModel.al1()) == null || (requestParam = anchorV3ParamAl12.getRequestParam()) == null || (sourcePage = requestParam.getSourcePage()) == null) {
                sourcePage = "";
            }
            c340060DEr.b = sourcePage;
            c340060DEr.c = "under_price_panel";
            if (jSONObjectOrNull != null && (strOptString = jSONObjectOrNull.optString("exchange_coupon_activity_name")) != null && StringUtilKt.isNotNullOrEmpty(strOptString)) {
                c340060DEr.d = strOptString;
            }
            ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
            if (productFeedViewModel2 != null && (anchorV3ParamAl1 = productFeedViewModel2.al1()) != null && (videoId = anchorV3ParamAl1.getVideoId()) != null) {
                str = videoId;
            }
            c340060DEr.e = str;
            PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
            if (baseInfo != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            c340060DEr.f = productId;
            C0D93.LIZJ(c340060DEr, context, null);
        }
    }

    public final void setAnchorInflowFeedItem(C0DE8 c0de8) {
        this.u = c0de8;
    }

    public final void setCardHeaderView(AbstractC339970DEi abstractC339970DEi) {
        this.a = abstractC339970DEi;
    }

    public final void setRightSafeguardInfoView(InflowFeedServiceView inflowFeedServiceView) {
        this.K = inflowFeedServiceView;
    }

    public final void setSkuWidget(InflowSkuWidget inflowSkuWidget) {
        this.c = inflowSkuWidget;
    }

    public final void setViewModel(ProductFeedViewModel productFeedViewModel) {
        this.s = productFeedViewModel;
    }

    public final void setBarContainer(TopRoundRelativeLayout topRoundRelativeLayout) {
        Intrinsics.checkNotNullParameter(topRoundRelativeLayout, "<set-?>");
        this.f7129m = topRoundRelativeLayout;
    }

    public final void setBottomBarView(InflowFeedBottomBarView inflowFeedBottomBarView) {
        Intrinsics.checkNotNullParameter(inflowFeedBottomBarView, "<set-?>");
        this.k = inflowFeedBottomBarView;
    }

    public final void setDetailRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.n = view;
    }

    public final void setDiscountInfoContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.x = viewGroup;
    }

    public final void setExtraInfoContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.i = linearLayout;
    }

    public final void setHeaderViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.b = frameLayout;
    }

    public final void setPriceAndSalesView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.e = view;
    }

    public final void setPriceContainer(TopRoundRelativeLayout topRoundRelativeLayout) {
        Intrinsics.checkNotNullParameter(topRoundRelativeLayout, "<set-?>");
        this.d = topRoundRelativeLayout;
    }

    public final void setProductTitleDivider(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.g = view;
    }

    public final void setProductTitleView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f = view;
    }

    public final void setSameProductEntrance(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.h = viewGroup;
    }

    public final void setSkuProductDetailInfo(MutableLiveData<SkuProductDetailInfo> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.M = mutableLiveData;
    }

    public final void setSpecDetailLiveData(MutableLiveData<SpecDetail> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.L = mutableLiveData;
    }

    public final void setTransitionFactor(float f) {
        C0DF2 c0df2;
        Drawable background = this.n.getBackground();
        if ((background instanceof C0DF2) && (c0df2 = (C0DF2) background) != null) {
            c0df2.LIZ(f);
        }
    }

    public final void LJII(C0DE8 c0de8) {
        C0DIW c0diw;
        String str;
        AbstractC339970DEi abstractC339970DEi;
        C339980DEj videoProductFeedBanner;
        C339980DEj videoProductFeedBanner2;
        AbstractC339970DEi abstractC339970DEi2 = this.a;
        RecyclerView.Adapter<C341030DIk> adapter = null;
        if (abstractC339970DEi2 != null && (videoProductFeedBanner2 = abstractC339970DEi2.getVideoProductFeedBanner()) != null) {
            adapter = videoProductFeedBanner2.getAdapter();
        }
        if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
            c0diw.b = c0de8;
            if (c0de8 != null && (str = c0de8.LJJIIZI) != null && str.length() != 0 && (abstractC339970DEi = this.a) != null && (videoProductFeedBanner = abstractC339970DEi.getVideoProductFeedBanner()) != null) {
                videoProductFeedBanner.b.notifyItemChanged(0, "updateGoodPriceStrip");
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.BaseCardDetailView", "com_bytedance_android_shopping_feed_widget_BaseCardDetailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(ActivityVO activityVO) {
        if (activityVO != null) {
            if (activityVO.getActivityType() == 1 || activityVO.getActivityType() == 2 || activityVO.getActivityType() == 3 || activityVO.getActivityType() == 6 || activityVO.getActivityType() == 7 || activityVO.getActivityType() == 8 || activityVO.getActivityType() == 13) {
                if (this.B) {
                    C0DG6 c0dg6 = this.q;
                    if (c0dg6 != null) {
                        c0dg6.stopCountDown();
                        return;
                    }
                    return;
                }
                C0DJW c0djw = this.p;
                if (c0djw == null) {
                    return;
                }
                c0djw.stopCountDown();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, java.lang.StringBuilder] */
    public final void LIZJ(final MarketingTip marketingTip) {
        String string;
        boolean z;
        final CountDown countDown;
        String str;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        PromotionDepositPresaleActivity depositPresaleActivity;
        int iIntValue;
        boolean z2;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductCouponsStruct coupons;
        BenefitComponent benefitComponent;
        Map<String, String> data;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        PromotionProductStruct promotionProductStruct = this.r;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (coupons = privilegeInfo.getCoupons()) != null && (benefitComponent = coupons.getBenefitComponent()) != null && (data = benefitComponent.getData()) != null) {
            objectRef.element = data.get("jump_url");
            string = data.get("detail");
        } else {
            string = null;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new StringBuilder("");
        String str2 = string;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && marketingTip != null) {
            StringBuilder sb = new StringBuilder("");
            List<MarketingTipComponent> tipComponentList = marketingTip.getTipComponentList();
            if (tipComponentList != null) {
                countDown = null;
                for (MarketingTipComponent marketingTipComponent : tipComponentList) {
                    Integer type = marketingTipComponent.getType();
                    if (type != null) {
                        if (type.intValue() == 1) {
                            sb.append(marketingTipComponent.getText());
                            ?? r1 = (StringBuilder) objectRef2.element;
                            r1.append(marketingTipComponent.getText());
                            objectRef2.element = r1;
                        } else if (type.intValue() == 2) {
                            if (marketingTipComponent.getCountDown() != null) {
                                sb.append("%s:%s:%s");
                            }
                            countDown = marketingTipComponent.getCountDown();
                        }
                    }
                }
            } else {
                countDown = null;
            }
            string = sb.toString();
            objectRef.element = marketingTip.getJumpUrl();
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = getContext();
            String string2 = ((StringBuilder) objectRef2.element).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Integer type2 = marketingTip.getType();
            if (type2 != null) {
                iIntValue = type2.intValue();
            } else {
                iIntValue = 0;
            }
            if (this instanceof C0DEP) {
                z2 = true;
            } else {
                z2 = false;
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJIZ(context, false, z2, string2, iIntValue);
            booleanRef.element = true;
        } else {
            countDown = null;
        }
        final String str3 = string;
        if (StringUtilKt.isNotNullOrEmpty(str3)) {
            this.y.setVisibility(0);
            BenefitGroupLayout benefitGroupLayout = this.y;
            final String str4 = (String) objectRef.element;
            new Object(str4, str3, countDown) { // from class: X.0DF0
                public final String LIZ;
                public final String LIZIZ;
                public final CountDown LIZJ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0DF0)) {
                        return false;
                    }
                    C0DF0 c0df0 = (C0DF0) obj;
                    return Intrinsics.areEqual(this.LIZ, c0df0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0df0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0df0.LIZJ);
                }

                public final int hashCode() {
                    String str5 = this.LIZ;
                    int iHashCode = (str5 == null ? 0 : str5.hashCode()) * 31;
                    String str6 = this.LIZIZ;
                    int iHashCode2 = (iHashCode + (str6 == null ? 0 : str6.hashCode())) * 31;
                    CountDown countDown2 = this.LIZJ;
                    return iHashCode2 + (countDown2 != null ? countDown2.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BenefitInfoVO(url=");
                    sb2.append(this.LIZ);
                    sb2.append(", detailText=");
                    sb2.append(this.LIZIZ);
                    sb2.append(", countDown=");
                    sb2.append(this.LIZJ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                {
                    this.LIZ = str4;
                    this.LIZIZ = str3;
                    this.LIZJ = countDown;
                }
            };
            PromotionProductStruct promotionProductStruct2 = this.r;
            benefitGroupLayout.getClass();
            TextView textView = benefitGroupLayout.a;
            if (textView != null) {
                textView.setText(str3);
            }
            benefitGroupLayout.c = str3;
            if (StringUtilKt.isNotNullOrEmpty(str4)) {
                ImageView imageView = benefitGroupLayout.b;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = benefitGroupLayout.b;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            if (benefitGroupLayout.d) {
                if (promotionProductStruct2 != null && (depositPresaleActivity = C339470DCk.LIZJ(promotionProductStruct2).getDepositPresaleActivity()) != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity) && C02YH.LIZ() == 1) {
                    TextView textView2 = benefitGroupLayout.a;
                    if (textView2 != null) {
                        ResourceHelper.Companion companion = ResourceHelper.Companion;
                        Context context2 = benefitGroupLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        textView2.setTextColor(companion.getColor(context2, R.color.__res_0x7f061139));
                    }
                    ImageView imageView3 = benefitGroupLayout.b;
                    if (imageView3 != null) {
                        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                        Context context3 = benefitGroupLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        imageView3.setImageDrawable(companion2.getDrawable(context3, R.drawable.__res_0x7f0819f2));
                    }
                    benefitGroupLayout.setBackgroundResource(R.drawable.__res_0x7f0819f5);
                } else {
                    benefitGroupLayout.setBackgroundResource(R.drawable.__res_0x7f0819f4);
                }
                ImageView imageView4 = benefitGroupLayout.b;
                if (imageView4 != null && (layoutParams2 = imageView4.getLayoutParams()) != null) {
                    layoutParams2.width = C357840Dtj.LIZIZ(8);
                }
                ImageView imageView5 = benefitGroupLayout.b;
                if (imageView5 != null && (layoutParams = imageView5.getLayoutParams()) != null) {
                    layoutParams.height = C357840Dtj.LIZIZ(8);
                }
            }
            if (countDown != null) {
                try {
                    TextView textView3 = benefitGroupLayout.a;
                    if (textView3 != null) {
                        String str5 = benefitGroupLayout.c;
                        if (str5 != null) {
                            str = String.format(str5, Arrays.copyOf(new Object[]{"00", "00", "00"}, 3));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = null;
                        }
                        textView3.setText(str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.de.vie.inf7.ben1", "bid", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                ActivityCountDownTimer.Companion.getInstance().startCountDown(System.currentTimeMillis() / 1000, countDown.getEndTime(), benefitGroupLayout, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DEd
                /* JADX WARN: Removed duplicated region for block: B:45:0x00e3 A[PHI: r11
                  0x00e3: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:44:0x00e1, B:42:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[PHI: r14
                  0x010b: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:62:0x0109, B:60:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:76:0x012d A[PHI: r16
                  0x012d: PHI (r16v2 java.lang.String) = (r16v0 java.lang.String), (r16v3 java.lang.String) binds: [B:75:0x012b, B:73:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:82:0x0144 A[PHI: r14
                  0x0144: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:62:0x0109, B:64:0x010d, B:66:0x0111, B:68:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:83:0x0146 A[PHI: r11
                  0x0146: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:44:0x00e1, B:46:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractViewOnClickListenerC324150CgU
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r21) {
                    /*
                        Method dump skipped, instructions count: 335
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C339920DEd.LIZ(android.view.View):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, "bind_product_flow_card", 1);
                }
            });
            return;
        }
        this.y.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x040e A[PHI: r3
      0x040e: PHI (r3v14 android.view.View) = (r3v245 android.view.View), (r3v246 android.view.View) binds: [B:179:0x0383, B:202:0x040b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0762  */
    /* JADX WARN: Type inference failed for: r3v145, types: [X.08Sp] */
    /* JADX WARN: Type inference failed for: r3v156, types: [X.08Sp] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(kotlin.jvm.functions.Function3<? super android.view.View, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r30, final X.C0DE8 r31) {
        /*
            Method dump skipped, instructions count: 1898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.widget.BaseCardDetailView.LIZIZ(kotlin.jvm.functions.Function3, X.0DE8):void");
    }

    public final void LJFF(PromotionProductStruct promotionProductStruct, ProductFeedViewModel productFeedViewModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        View viewPoll;
        List<PromotionProductBannerStruct> banners;
        Object next;
        int i;
        ProductFlowCardPriceAndSalesView productFlowCardPriceAndSalesView;
        Long sales;
        SalesInfoStruct salesInfo;
        String text;
        ProductFlowCardPrefixActivityIconPriceView productFlowCardPrefixActivityIconPriceView;
        String header;
        int i2;
        PromotionDepositPresaleActivity depositPresaleActivity;
        PromotionDiscountPrice discountPrice;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        PromotionDiscountPrice promotionDiscountPrice;
        Long minPrice;
        Long l;
        Long l2;
        Long l3;
        ProductFlowCardPriceAndSalesView productFlowCardPriceAndSalesView2;
        PromotionProductActivitiesStruct activities;
        Integer numValueOf;
        View viewPoll2;
        PromotionProductBaseStruct baseInfo;
        View viewPoll3;
        Long sales2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String priceLowLabel;
        int i3;
        C339930DEe c339930DEe;
        Long sales3;
        SalesInfoStruct salesInfo2;
        String text2;
        PromotionProductPriceStructV2 productPriceV2;
        C0DJV c0djv;
        long jLongValue5;
        long jLongValue6;
        String priceLowLabel2;
        PromotionProductPriceStruct productPrice;
        C339930DEe c339930DEe2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        PromotionProductActivitiesStruct activities2;
        CommonGirdleStructV2 commonGirdleV2;
        View viewPoll4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.l);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f7129m);
        TopRoundRelativeLayout topRoundRelativeLayout = this.f7129m;
        ViewGroup.LayoutParams layoutParams = topRoundRelativeLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topRoundRelativeLayout, marginLayoutParams);
        }
        this.r = promotionProductStruct;
        this.s = productFeedViewModel;
        if (this.B) {
            PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo != null && (activities2 = privilegeInfo.getActivities()) != null && (commonGirdleV2 = activities2.getCommonGirdleV2()) != null) {
                HashMap<String, Queue<View>> map = C338660D9h.LIZ;
                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                    Queue<View> queue = C338660D9h.LIZ.get(C0DG6.class.getName());
                    if (queue != null) {
                        viewPoll4 = queue.poll();
                    } else {
                        viewPoll4 = null;
                    }
                    if (!(viewPoll4 instanceof C0DG6)) {
                        viewPoll4 = null;
                    }
                    C0DG6 c0dg6 = (C0DG6) viewPoll4;
                    if (c0dg6 == null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c0dg6 = new C0DG6(context);
                    }
                    this.q = c0dg6;
                    c0dg6.LIZIZ(commonGirdleV2);
                    this.f7129m.addView(this.q, this.E);
                    TopRoundRelativeLayout topRoundRelativeLayout2 = this.f7129m;
                    ViewGroup.LayoutParams layoutParams2 = topRoundRelativeLayout2.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams4.topMargin = C357840Dtj.LIZIZ(-16);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topRoundRelativeLayout2, marginLayoutParams4);
                    }
                } else {
                    throw new IllegalStateException("only main thread can touch");
                }
            }
            this.e.setVisibility(0);
            if (C0DCA.LJIIZILJ() && promotionProductStruct.getProductPriceV2() != null) {
                i3 = 3;
            } else {
                PromotionProductPriceStruct productPrice2 = promotionProductStruct.getProductPrice();
                if (productPrice2 != null) {
                    priceLowLabel = productPrice2.getPriceLowLabel();
                } else {
                    priceLowLabel = null;
                }
                if (StringUtilKt.isNotNullOrEmpty(priceLowLabel)) {
                    i3 = 2;
                } else {
                    Object shopSetting = 0;
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj = ExperimentEntityUtiilKt.setting("video_inner_new_price_express", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("video_inner_new_price_express", obj, shopSetting);
                        } else {
                            Object obj2 = ExperimentEntityUtiilKt.setting("video_inner_new_price_express", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = obj2;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf13", "get14newuipri8", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (C337520D4x.LJ(((Number) shopSetting).intValue())) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                }
            }
            if (C0DCA.LJIIZILJ() && i3 == 3) {
                View view = this.e;
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams3.bottomMargin = C357840Dtj.LIZIZ(2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                }
            }
            View view2 = this.e;
            if ((view2 instanceof C339930DEe) && (c339930DEe2 = (C339930DEe) view2) != null) {
                c339930DEe2.setStyle(i3);
            }
            View view3 = this.e;
            if ((view3 instanceof C339930DEe) && (c339930DEe = (C339930DEe) view3) != null) {
                Integer num = c339930DEe.g;
                if (num != null) {
                    if (num.intValue() == 0) {
                        InFlowPriceViewV0 inFlowPriceViewV0 = c339930DEe.d;
                        if (inFlowPriceViewV0 != null) {
                            inFlowPriceViewV0.f = promotionProductStruct;
                            inFlowPriceViewV0.e = promotionProductStruct.getProductPrice();
                            inFlowPriceViewV0.LIZ();
                        }
                    } else if (num.intValue() == 1) {
                        C339950DEg c339950DEg = c339930DEe.c;
                        if (c339950DEg != null) {
                            c339950DEg.b = promotionProductStruct;
                            c339950DEg.d = promotionProductStruct.getProductPrice();
                            c339950DEg.LIZIZ();
                        }
                    } else if (num.intValue() == 2) {
                        C339960DEh c339960DEh = c339930DEe.e;
                        if (c339960DEh != null) {
                            c339960DEh.d = promotionProductStruct;
                            PromotionProductPriceStruct productPrice3 = promotionProductStruct.getProductPrice();
                            c339960DEh.c = productPrice3;
                            Long lLJ = C0DAJ.LJ(productPrice3);
                            if (lLJ != null) {
                                jLongValue5 = lLJ.longValue();
                            } else {
                                jLongValue5 = 0;
                            }
                            Long minPrice2 = C0DAJ.LIZIZ(c339960DEh.c).getMinPrice();
                            if (minPrice2 != null) {
                                jLongValue6 = minPrice2.longValue();
                            } else {
                                jLongValue6 = 0;
                            }
                            c339960DEh.a.setVisibility(0);
                            if (jLongValue6 > 0) {
                                c339960DEh.a.updatePrice(new ALambdaS36S0100100_7(jLongValue6, c339960DEh, 5));
                            } else if (jLongValue5 > 0) {
                                c339960DEh.a.updatePrice(new ALambdaS36S0100100_7(jLongValue5, c339960DEh, 6));
                            } else {
                                c339960DEh.setVisibility(8);
                            }
                            PromotionProductStruct promotionProductStruct2 = c339960DEh.d;
                            if (promotionProductStruct2 != null && (productPrice = promotionProductStruct2.getProductPrice()) != null) {
                                priceLowLabel2 = productPrice.getPriceLowLabel();
                            } else {
                                priceLowLabel2 = null;
                            }
                            if (C337620D5h.LIZJ(priceLowLabel2)) {
                                c339960DEh.b.setText(priceLowLabel2);
                                c339960DEh.b.setVisibility(0);
                            } else {
                                c339960DEh.b.setVisibility(8);
                            }
                        }
                    } else if (num.intValue() == 3 && (productPriceV2 = promotionProductStruct.getProductPriceV2()) != null && (c0djv = c339930DEe.f) != null) {
                        c0djv.LIZ(productPriceV2);
                    }
                }
                PromotionProductBaseStruct baseInfo2 = promotionProductStruct.getBaseInfo();
                if (baseInfo2 != null && (salesInfo2 = baseInfo2.getSalesInfo()) != null && (text2 = salesInfo2.getText()) != null && C337620D5h.LIZJ(text2)) {
                    c339930DEe.b.setText(text2);
                    c339930DEe.b.setVisibility(0);
                    return;
                }
                PromotionProductBaseStruct baseInfo3 = promotionProductStruct.getBaseInfo();
                if (baseInfo3 != null && (sales3 = baseInfo3.getSales()) != null && sales3.longValue() > 0) {
                    long jLongValue7 = sales3.longValue();
                    TextView textView = c339930DEe.b;
                    Context context2 = c339930DEe.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView.setText(PluginResourcesKt.string(context2, R.string.__res_0x7f1182ea, C345000DXr.LIZ(jLongValue7)));
                    c339930DEe.b.setVisibility(0);
                    return;
                }
                c339930DEe.b.setVisibility(8);
                return;
            }
            return;
        }
        ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotionProductStruct);
        if (activityVOLIZJ.getCanShowActivityBarStyle() && activityVOLIZJ.getNeedShowActivityBarStyle()) {
            this.e.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
            HashMap<String, Queue<View>> map2 = C338660D9h.LIZ;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                Queue<View> queue2 = C338660D9h.LIZ.get(C0DJW.class.getName());
                if (queue2 != null) {
                    viewPoll3 = queue2.poll();
                } else {
                    viewPoll3 = null;
                }
                if (!(viewPoll3 instanceof C0DJW)) {
                    viewPoll3 = null;
                }
                C0DJW c0djx = (C0DJW) viewPoll3;
                if (c0djx == null) {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    c0djx = new C0DJX(context3);
                }
                this.p = c0djx;
                PromotionProductBaseStruct baseInfo4 = promotionProductStruct.getBaseInfo();
                if (baseInfo4 != null) {
                    sales2 = baseInfo4.getSales();
                } else {
                    sales2 = null;
                }
                c0djx.LJ(activityVOLIZJ, sales2, productFeedViewModel.al1(), promotionProductStruct);
                this.f7129m.addView(this.p, this.E);
                TopRoundRelativeLayout topRoundRelativeLayout3 = this.f7129m;
                ViewGroup.LayoutParams layoutParams4 = topRoundRelativeLayout3.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(-12);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topRoundRelativeLayout3, marginLayoutParams2);
                    return;
                }
                return;
            }
            throw new IllegalStateException("only main thread can touch");
        }
        PromotionDepositPresaleActivity depositPresaleActivity2 = activityVOLIZJ.getDepositPresaleActivity();
        if (depositPresaleActivity2 != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity2) && activityVOLIZJ.getNeedShowActivityBarStyle() && C02YH.LIZ() == 1) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.p = new C0D5L(context4);
            this.e.setVisibility(8);
            Long sales4 = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
            C0DJW c0djw = this.p;
            if (c0djw != null) {
                PromotionProductBaseStruct baseInfo5 = promotionProductStruct.getBaseInfo();
                if (baseInfo5 != null) {
                    sales4 = baseInfo5.getSales();
                }
                c0djw.LJ(activityVOLIZJ, sales4, productFeedViewModel.al1(), promotionProductStruct);
            }
            this.f7129m.addView(this.p, this.E);
            return;
        }
        if (!activityVOLIZJ.isPreSeckillActivity() || ((baseInfo = promotionProductStruct.getBaseInfo()) != null && baseInfo.isSoldOut())) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsDepositActivity = activityVOLIZJ.isDepositActivity();
        if (z) {
            HashMap<String, Queue<View>> map3 = C338660D9h.LIZ;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                Queue<View> queue3 = C338660D9h.LIZ.get(C0D9F.class.getName());
                if (queue3 != null) {
                    viewPoll2 = queue3.poll();
                } else {
                    viewPoll2 = null;
                }
                if (!(viewPoll2 instanceof C0D9F)) {
                    viewPoll2 = null;
                }
                C0D9F c0d9f = (C0D9F) viewPoll2;
                if (c0d9f == null) {
                    Context context5 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    c0d9f = new C0D9F(context5);
                }
                this.f7130t = c0d9f;
                c0d9f.setSecKillInfo(promotionProductStruct);
                this.l.addView(this.f7130t, this.D);
            } else {
                throw new IllegalStateException("only main thread can touch");
            }
        } else if (zIsDepositActivity) {
            HashMap<String, Queue<View>> map4 = C338660D9h.LIZ;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                Queue<View> queue4 = C338660D9h.LIZ.get(C2163108Ss.class.getName());
                if (queue4 != null) {
                    viewPoll = queue4.poll();
                } else {
                    viewPoll = null;
                }
                if (!(viewPoll instanceof C2163108Ss)) {
                    viewPoll = null;
                }
                C2163108Ss c2163108Ss = (C2163108Ss) viewPoll;
                if (c2163108Ss == null) {
                    Context context6 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    c2163108Ss = new C2163108Ss(context6);
                }
                PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
                if (privilegeInfo2 != null && (banners = privilegeInfo2.getBanners()) != null) {
                    Iterator<T> it = banners.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Integer bannerType = ((PromotionProductBannerStruct) next).getBannerType();
                            if (bannerType != null && bannerType.intValue() == 4) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    PromotionProductBannerStruct promotionProductBannerStruct = (PromotionProductBannerStruct) next;
                    if (promotionProductBannerStruct != null) {
                        C2163108Ss.LIZ(c2163108Ss, promotionProductBannerStruct);
                        this.l.addView(c2163108Ss, this.D);
                    }
                }
            } else {
                throw new IllegalStateException("only main thread can touch");
            }
        }
        this.e.setVisibility(0);
        PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo3 != null && (activities = privilegeInfo3.getActivities()) != null && (numValueOf = Integer.valueOf(activities.getActivityStyle())) != null && numValueOf.intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        View view4 = this.e;
        if ((view4 instanceof ProductFlowCardPriceAndSalesView) && (productFlowCardPriceAndSalesView2 = (ProductFlowCardPriceAndSalesView) view4) != null) {
            productFlowCardPriceAndSalesView2.setStyle(i);
        }
        View view5 = this.e;
        if (!(view5 instanceof ProductFlowCardPriceAndSalesView) || (productFlowCardPriceAndSalesView = (ProductFlowCardPriceAndSalesView) view5) == null) {
            return;
        }
        Integer num2 = productFlowCardPriceAndSalesView.e;
        if (num2 != null) {
            if (num2.intValue() == 0) {
                ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView = productFlowCardPriceAndSalesView.d;
                if (productFlowCardDiscountOrMarketPriceView != null) {
                    productFlowCardDiscountOrMarketPriceView.g = C338810D9w.LIZ(promotionProductStruct);
                    productFlowCardDiscountOrMarketPriceView.h = C339470DCk.LIZJ(promotionProductStruct);
                    C338820D9x c338820D9x = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x != null && (l3 = c338820D9x.c) != null) {
                        jLongValue = l3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C338820D9x c338820D9x2 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x2 != null && (l2 = c338820D9x2.d) != null) {
                        jLongValue2 = l2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    C338820D9x c338820D9x3 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x3 != null && (l = c338820D9x3.e) != null) {
                        jLongValue3 = l.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    C338820D9x c338820D9x4 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x4 != null && (promotionDiscountPrice = c338820D9x4.q) != null && (minPrice = promotionDiscountPrice.getMinPrice()) != null) {
                        jLongValue4 = minPrice.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    productFlowCardDiscountOrMarketPriceView.LIZ(jLongValue, jLongValue2, jLongValue4, jLongValue3);
                }
            } else if (num2.intValue() == 1 && (productFlowCardPrefixActivityIconPriceView = productFlowCardPriceAndSalesView.c) != null) {
                productFlowCardPrefixActivityIconPriceView.e = promotionProductStruct;
                productFlowCardPrefixActivityIconPriceView.h = C338810D9w.LIZ(promotionProductStruct);
                ActivityVO activityVOLIZJ2 = C339470DCk.LIZJ(promotionProductStruct);
                productFlowCardPrefixActivityIconPriceView.g = activityVOLIZJ2;
                PromotionProductPriceStruct productPrice4 = promotionProductStruct.getProductPrice();
                if (productPrice4 == null || (discountPrice = productPrice4.getDiscountPrice()) == null || (header = discountPrice.getHeader()) == null) {
                    PromotionProductPriceStruct productPrice5 = promotionProductStruct.getProductPrice();
                    if (productPrice5 != null) {
                        header = productPrice5.getHeader();
                    } else {
                        header = null;
                    }
                }
                if (StringUtilKt.isNotNullOrEmpty(header)) {
                    productFlowCardPrefixActivityIconPriceView.a.setVisibility(0);
                    productFlowCardPrefixActivityIconPriceView.a.setText(header);
                    i2 = 8;
                } else {
                    i2 = 8;
                    productFlowCardPrefixActivityIconPriceView.a.setVisibility(8);
                }
                if (activityVOLIZJ2.getActivityType() == i2 && (depositPresaleActivity = activityVOLIZJ2.getDepositPresaleActivity()) != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity) && C02YH.LIZ() == 1) {
                    TextView textView2 = productFlowCardPrefixActivityIconPriceView.a;
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context7 = productFlowCardPrefixActivityIconPriceView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    textView2.setTextColor(companion.getColor(context7, R.color.__res_0x7f060b08));
                    productFlowCardPrefixActivityIconPriceView.a.setBackgroundResource(R.drawable.__res_0x7f081a27);
                }
                promotionProductStruct.setActivityLabel(header);
                productFlowCardPrefixActivityIconPriceView.LIZ();
            }
        }
        PromotionProductBaseStruct baseInfo6 = promotionProductStruct.getBaseInfo();
        if (baseInfo6 != null && (salesInfo = baseInfo6.getSalesInfo()) != null && (text = salesInfo.getText()) != null && C337620D5h.LIZJ(text)) {
            productFlowCardPriceAndSalesView.b.setText(text);
            productFlowCardPriceAndSalesView.b.setVisibility(0);
            return;
        }
        PromotionProductBaseStruct baseInfo7 = promotionProductStruct.getBaseInfo();
        if (baseInfo7 != null && (sales = baseInfo7.getSales()) != null && sales.longValue() > 0) {
            long jLongValue8 = sales.longValue();
            TextView textView3 = productFlowCardPriceAndSalesView.b;
            Context context8 = productFlowCardPriceAndSalesView.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            textView3.setText(PluginResourcesKt.string(context8, R.string.__res_0x7f1182ea, C345000DXr.LIZ(jLongValue8)));
            productFlowCardPriceAndSalesView.b.setVisibility(0);
            return;
        }
        productFlowCardPriceAndSalesView.b.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0DCV, X.0DEG] */
    public BaseCardDetailView(Context context, AttributeSet attributeSet, int i) {
        View productFlowCardPriceAndSalesView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        RoundedLinearLayout roundedLinearLayout;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZIZ());
        this.B = zLJ;
        this.C = new LinearLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(12), 0);
        this.D = layoutParams;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, C357840Dtj.LIZIZ(3));
        this.E = layoutParams2;
        int iLIZIZ = C357840Dtj.LIZIZ(36);
        C357840Dtj.LIZIZ(24);
        View view = new View(context);
        this.F = view;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 8388613;
        this.H = layoutParams3;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = iLIZIZ;
        this.I = layoutParams4;
        this.f7127J = new FrameLayout(context);
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new AObjectS147S0100000_7(this, 107);
        ?? r3 = new C0DCV() { // from class: X.0DEG
            @Override // X.C0DCV
            public final void LIZIZ(InflowCardBuyButton productFeedBuyButton) {
                Intrinsics.checkNotNullParameter(productFeedBuyButton, "productFeedBuyButton");
            }

            @Override // X.C0DCV
            public final void LIZJ(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
            }

            @Override // X.C0DCV
            public final void LIZ(boolean z) {
                PromotionProductStruct promotionInfo;
                Promotion promotionLJFF;
                int i2;
                PromotionProductActivitiesStruct activities;
                PromotionAppointment appointActivity;
                C0DE8 anchorInflowFeedItem = this.LIZ.getAnchorInflowFeedItem();
                ActivityVO activityVOLIZJ = null;
                if (anchorInflowFeedItem != null && (promotionLJFF = anchorInflowFeedItem.LJFF()) != null) {
                    promotionInfo = promotionLJFF.getPromotionInfo();
                    if (promotionInfo != null) {
                        int sales = C339470DCk.LIZJ(promotionInfo).getSales();
                        if (z) {
                            i2 = sales + 1;
                        } else {
                            i2 = sales - 1;
                        }
                        PromotionProductPrivilegesStruct privilegeInfo = promotionInfo.getPrivilegeInfo();
                        if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (appointActivity = activities.getAppointActivity()) != null) {
                            appointActivity.setAppointment(z);
                            appointActivity.setAppointmentNum(i2);
                        }
                    }
                } else {
                    promotionInfo = null;
                }
                BaseCardDetailView baseCardDetailView = this.LIZ;
                if (promotionInfo != null) {
                    activityVOLIZJ = C339470DCk.LIZJ(promotionInfo);
                }
                baseCardDetailView.LIZLLL(activityVOLIZJ);
                this.LIZ.LJI();
            }
        };
        this.f7128O = r3;
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d26, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d26, this, true);
        }
        this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jxx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (zLJ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RoundedLinearLayout) && (roundedLinearLayout = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            roundedLinearLayout.setRadius(C357840Dtj.LIZIZ(16));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kmr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = (InflowSkuWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TopRoundRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        if (zLJ) {
            this.d.setBorderRadius(C357840Dtj.LIZ(12));
            TopRoundRelativeLayout topRoundRelativeLayout = this.d;
            ViewGroup.LayoutParams layoutParams6 = topRoundRelativeLayout.getLayoutParams();
            if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                marginLayoutParams3.topMargin = C357840Dtj.LIZIZ(-16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topRoundRelativeLayout, marginLayoutParams3);
            }
            layoutParams5.setMargins(C357840Dtj.LIZ(12), C357840Dtj.LIZ(12), C357840Dtj.LIZ(12), 0);
            productFlowCardPriceAndSalesView = new C339930DEe(context);
        } else {
            layoutParams5.setMargins(C357840Dtj.LIZ(12), C357840Dtj.LIZ(14), C357840Dtj.LIZ(12), 0);
            productFlowCardPriceAndSalesView = new ProductFlowCardPriceAndSalesView(context, null, 6);
        }
        this.e = productFlowCardPriceAndSalesView;
        this.d.addView(productFlowCardPriceAndSalesView, layoutParams5);
        if (zLJ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us0);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vw6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        InflowFeedBottomBarView inflowFeedBottomBarView = (InflowFeedBottomBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.k = inflowFeedBottomBarView;
        ViewGroup.LayoutParams layoutParams7 = inflowFeedBottomBarView.getLayoutParams();
        float f = C0D55.LIZ;
        layoutParams7.height = (int) C0D55.LIZ(this.k.getLayoutParams().height);
        if (zLJ) {
            InflowFeedBottomBarView inflowFeedBottomBarView2 = this.k;
            ViewGroup.LayoutParams layoutParams8 = inflowFeedBottomBarView2.getLayoutParams();
            if ((layoutParams8 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8) != null) {
                marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(16);
                marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(inflowFeedBottomBarView2, marginLayoutParams2);
            }
        }
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.setViewGroupNoZoom(this.k, 0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.l = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ust);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        TopRoundRelativeLayout topRoundRelativeLayout2 = (TopRoundRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.f7129m = topRoundRelativeLayout2;
        if (zLJ) {
            topRoundRelativeLayout2.setBorderRadius(C357840Dtj.LIZ(12));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.j = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.us6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        BenefitGroupLayout benefitGroupLayout = (BenefitGroupLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.y = benefitGroupLayout;
        if (zLJ) {
            ViewGroup.LayoutParams layoutParams9 = benefitGroupLayout.getLayoutParams();
            if ((layoutParams9 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                marginLayoutParams.topMargin = C357840Dtj.LIZIZ(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(benefitGroupLayout, marginLayoutParams);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.A = (MarketingBannerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hz__res_0x7f0a3767);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.z = (ExchangeCouponView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View view2 = this.n;
        if ((view2 instanceof LinearLayout) && (viewGroup = (ViewGroup) view2) != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
        this.n.setBackgroundResource(R.drawable.__res_0x7f081143);
        C321390Cc2.LIZIZ(this.i, null, "bind_product_flow_card", new ALambdaS891S0100000_7(this, 369));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DEx
            {
                super(null, "bind_product_flow_card", 1);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseCardDetailView baseCardDetailView = this.g;
                Function3<? super View, ? super String, ? super String, Unit> function3 = baseCardDetailView.G;
                if (function3 != null) {
                    function3.invoke(baseCardDetailView.l, "click", "blank");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f7129m, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DEw
            {
                super(null, "bind_product_flow_card", 1);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseCardDetailView baseCardDetailView = this.g;
                Function3<? super View, ? super String, ? super String, Unit> function3 = baseCardDetailView.G;
                if (function3 != null) {
                    function3.invoke(baseCardDetailView.getBarContainer(), "click", "blank");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DEz
            {
                super(null, "bind_product_flow_card", 1);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseCardDetailView baseCardDetailView = this.g;
                Function3<? super View, ? super String, ? super String, Unit> function3 = baseCardDetailView.G;
                if (function3 != null) {
                    function3.invoke(baseCardDetailView.getPriceAndSalesView(), "click", "blank");
                }
            }
        });
        this.k.setOnBottomBarEventCallBack(r3);
    }
}
