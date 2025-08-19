package com.bytedance.android.shopping.feed.view.bottombar;

import X.C0D55;
import X.C0DCA;
import X.C0DCV;
import X.C0DCY;
import X.C0DCZ;
import X.C0DE8;
import X.C0DKQ;
import X.C0DKY;
import X.C0XNL;
import X.C337190D3q;
import X.C337520D4x;
import X.C338990DAo;
import X.C339370DCa;
import X.C339430DCg;
import X.C339470DCk;
import X.C339980DEj;
import X.C340250DFk;
import X.C357840Dtj;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS8S0300000_7;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPageConfigStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ClickProductPosition;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.InflowBottomCartView;
import com.bytedance.android.shopping.feed.widget.InflowBottomCommonButton;
import com.bytedance.android.shopping.feed.widget.InflowBottomMemberView;
import com.bytedance.android.shopping.feed.widget.InflowCardBuyButton;
import com.bytedance.android.shopping.feed.widget.ProductFeedAbilityBarView;
import com.bytedance.android.ui.base.widget.round.RoundLinearLayout;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InflowFeedBottomBarView extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7120m = 0;
    public final ProductFeedAbilityBarView a;
    public C0DE8 b;
    public C0DCV c;
    public final boolean d;
    public final RoundLinearLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public String h;
    public C0DKY i;
    public Map<String, String> j;
    public C0DKQ k;
    public final AObjectS147S0100000_7 l;

    public final ProductFeedAbilityBarView getAbilityViewView() {
        return this.a;
    }

    public final C0DCV getOnBottomBarEventCallBack() {
        return this.c;
    }

    public final int getBuyButtonActivityType() {
        InflowCardBuyButton inflowCardBuyButton;
        View childAt = this.g.getChildAt(0);
        if (!(childAt instanceof InflowCardBuyButton) || (inflowCardBuyButton = (InflowCardBuyButton) childAt) == null) {
            return 0;
        }
        return inflowCardBuyButton.getBuyButtonActivityType();
    }

    public final void setInflowProductCardCallback(C0DKQ c0dkq) {
        this.k = c0dkq;
    }

    public void setInflowSearchTopViewListener(C0DKY c0dky) {
        this.i = c0dky;
    }

    public final void setOnBottomBarEventCallBack(C0DCV c0dcv) {
        this.c = c0dcv;
    }

    public void setInflowMainCardLocationType(String inflowMainCardLocationType) {
        Intrinsics.checkNotNullParameter(inflowMainCardLocationType, "inflowMainCardLocationType");
        this.h = inflowMainCardLocationType;
    }

    public void setInflowSearchLogExtra(Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.j = logExtra;
    }

    public void setBackGroundDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        View childAt = this.g.getChildAt(0);
        if ((childAt instanceof InflowCardBuyButton) && childAt != null) {
            childAt.setBackground(drawable);
        }
    }

    public void setBuyButtonTextSize(float f) {
        TextView textView;
        View childAt = this.g.getChildAt(0);
        if ((childAt instanceof InflowCardBuyButton) && (textView = (TextView) childAt) != null) {
            C0D55.LIZJ(textView, 2, f);
        }
    }

    public void setMaxLine(int i) {
        TextView textView;
        View childAt = this.g.getChildAt(0);
        if ((childAt instanceof InflowCardBuyButton) && (textView = (TextView) childAt) != null) {
            textView.setMaxLines(i);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public void setRadius(float f) {
        InflowCardBuyButton inflowCardBuyButton;
        View childAt = this.g.getChildAt(0);
        if ((childAt instanceof InflowCardBuyButton) && (inflowCardBuyButton = (InflowCardBuyButton) childAt) != null) {
            inflowCardBuyButton.setRadius(f);
        }
    }

    public final void setbuttonContainerWidth(int i) {
        this.e.setMinimumWidth(C357840Dtj.LIZIZ(80));
        this.e.getLayoutParams().width = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.bo.InflowFeedBottomBarView", "com_bytedance_android_shopping_feed_view_bottombar_InflowFeedBottomBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LIZIZ(C0DE8 c0de8) {
        C339430DCg c339430DCg = InflowMainCardLocationType.Companion;
        String str = this.h;
        c339430DCg.getClass();
        if (Intrinsics.areEqual(str, InflowMainCardLocationType.TOP_MAIN_CARD.getType())) {
            return "a1.b7365.c050957.d59368";
        }
        if (Intrinsics.areEqual(this.h, InflowMainCardLocationType.BOTTOM_MAIN_CARD.getType())) {
            return "a1.b7365.c14762.d29397";
        }
        if (Intrinsics.areEqual(this.h, InflowMainCardLocationType.FULL_TOP_BAR.getType())) {
            return "a1.b7365.c041356.d17059";
        }
        if (C339430DCg.LIZ(this.h)) {
            return "a1.b7365.c84932.d680947";
        }
        if (c0de8.LJIJJLI) {
            return "a1.b7365.c3865.d60364";
        }
        return "a1.b7365.c4701.d05311";
    }

    public final void LIZJ(int i, int i2) {
        TextView textView;
        View childAt = this.g.getChildAt(0);
        if ((childAt instanceof InflowCardBuyButton) && (textView = (TextView) childAt) != null) {
            textView.setPadding(i, 0, i2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFeedBottomBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C337520D4x.LJ(C337520D4x.LIZIZ());
        this.l = new AObjectS147S0100000_7(this, 105);
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dde, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dde, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b4t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ProductFeedAbilityBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = roundLinearLayout;
        Lazy lazy = TransitionAnimationHelper.LIZ;
        TransitionAnimationHelper.LJIIIIZZ(500.0f, roundLinearLayout, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824 || getChildCount() <= 0) {
            return;
        }
        View view2 = ViewKt.getChildren(this).get(0);
        if ((view2 instanceof ViewGroup) && (view = view2) != null) {
            int size = View.MeasureSpec.getSize(i);
            int i5 = 0;
            int i6 = 0;
            for (Object obj : ViewKt.getChildren(view)) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view3 = (View) obj;
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (view3.getVisibility() == 0) {
                    int measuredWidth = view3.getMeasuredWidth();
                    if (marginLayoutParams != null) {
                        i3 = marginLayoutParams.leftMargin;
                    } else {
                        i3 = 0;
                    }
                    int i8 = measuredWidth + i3;
                    if (marginLayoutParams != null) {
                        i4 = marginLayoutParams.rightMargin;
                    } else {
                        i4 = 0;
                    }
                    i5 += i8 + i4;
                }
                i6 = i7;
            }
            if (i5 < size) {
                ProductFeedAbilityBarView productFeedAbilityBarView = this.a;
                productFeedAbilityBarView.measure(View.MeasureSpec.makeMeasureSpec(productFeedAbilityBarView.getMeasuredWidth() + (size - i5), 1073741824), i2);
            } else {
                this.e.measure(View.MeasureSpec.makeMeasureSpec(this.e.getMeasuredWidth() - (i5 - size), 1073741824), i2);
            }
            setMeasuredDimension(size, getMeasuredHeight());
        }
    }

    public final void LIZLLL(int i, int i2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View childAt = this.g.getChildAt(0);
        if (!(childAt instanceof InflowCardBuyButton)) {
            childAt = null;
        }
        if (z) {
            this.e.getLayoutParams().width = -1;
            if (childAt != null && (layoutParams2 = childAt.getLayoutParams()) != null) {
                layoutParams2.width = -1;
                layoutParams2.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams2);
                return;
            }
            return;
        }
        if (i > this.e.getLayoutParams().width) {
            ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
            layoutParams3.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams3);
        }
        if (childAt == null || (layoutParams = childAt.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
    }

    public final void LIZ(final C0DE8 anchorInflowFeedItem, final MutableLiveData<SkuProductDetailInfo> mutableLiveData, C339980DEj c339980DEj) {
        PromotionProductStruct promotionInfo;
        String extra;
        PromotionProductButtonStruct promotionProductButtonStruct;
        PromotionProductButtonStruct promotionProductButtonStruct2;
        PromotionProductButtonStruct promotionProductButtonStruct3;
        PromotionProductButtonStruct promotionProductButtonStruct4;
        PromotionProductButtonStruct promotionProductButtonStruct5;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        PromotionProductButtonStruct promotionProductButtonStruct6;
        PromotionProductStruct promotionInfo2;
        PromotionProductExtraStruct extraInfo;
        PromotionProductButtonStruct buyButton;
        LifecycleOwner lifecycleOwner;
        ProductFeedViewModel productFeedViewModel;
        MutableLiveData<C0DCZ> mutableLiveData2;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Object context = getContext();
        PromotionProductButtonStruct promotionProductButtonStruct7 = null;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (productFeedViewModel = anchorInflowFeedItem.LJIJ) != null && (mutableLiveData2 = productFeedViewModel.f7126t) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.l);
        }
        this.b = anchorInflowFeedItem;
        Promotion promotionLJFF = anchorInflowFeedItem.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            this.a.LIZIZ(anchorInflowFeedItem);
            if (!promotionInfo.isOnlyHeadImg() && !promotionInfo.isUseAnchorInfo()) {
                if (this.d) {
                    this.e.getLayoutParams().width = C357840Dtj.LIZIZ(188);
                } else {
                    this.e.getLayoutParams().width = C357840Dtj.LIZIZ(151);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, new LinearLayout.LayoutParams(-2, -1));
                FrameLayout frameLayout = this.g;
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
                layoutParams3.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams3);
                final boolean z = true;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getBuyClickListener$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, InflowFeedBottomBarView$getBuyClickListener$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(InflowFeedBottomBarView$getBuyClickListener$1 inflowFeedBottomBarView$getBuyClickListener$1, View view) {
                        Fragment fragment;
                        View view2;
                        String str;
                        String str2;
                        String strOptString;
                        String str3;
                        FragmentActivity fragmentActivity;
                        C0DCV onBottomBarEventCallBack;
                        PromotionProductStruct promotionInfo3;
                        PromotionProductExtraStruct extraInfo2;
                        String logExtra;
                        JSONObject jsonObject;
                        inflowFeedBottomBarView$getBuyClickListener$1.getClass();
                        EventBus.getDefault().post(new C340250DFk("forward"));
                        ProductFeedViewModel productFeedViewModel2 = anchorInflowFeedItem.LJIJ;
                        String simpleName = null;
                        if (productFeedViewModel2 != null) {
                            fragment = productFeedViewModel2.g;
                        } else {
                            fragment = null;
                        }
                        if (!(fragment instanceof ProductFeedContentFragment) || fragment == null || (view2 = fragment.getView()) == null) {
                            view2 = view;
                        }
                        final BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZIZ(anchorInflowFeedItem), null);
                        btmItemBuilder.withPageFinder(PageFinder.via(view2));
                        InflowFeedBottomBarView inflowFeedBottomBarView = this;
                        C0DE8 c0de8 = anchorInflowFeedItem;
                        inflowFeedBottomBarView.getClass();
                        C339430DCg c339430DCg = InflowMainCardLocationType.Companion;
                        String str4 = inflowFeedBottomBarView.h;
                        c339430DCg.getClass();
                        if (Intrinsics.areEqual(str4, InflowMainCardLocationType.TOP_MAIN_CARD.getType())) {
                            str = "c050957.d59368";
                        } else if (Intrinsics.areEqual(inflowFeedBottomBarView.h, InflowMainCardLocationType.BOTTOM_MAIN_CARD.getType())) {
                            str = "c14762.d29397";
                        } else if (Intrinsics.areEqual(inflowFeedBottomBarView.h, InflowMainCardLocationType.FULL_TOP_BAR.getType())) {
                            str = "c041356.d17059";
                        } else if (C339430DCg.LIZ(inflowFeedBottomBarView.h)) {
                            str = "c84932.d680947";
                        } else if (c0de8.LJIJJLI) {
                            str = "c3865.d60364";
                        } else {
                            str = "c4701.d05311";
                        }
                        BtmModel btmModel = new BtmModel();
                        C0DE8 c0de82 = anchorInflowFeedItem;
                        PageFinder pageFinderVia = PageFinder.via(view2);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        btmModel.setPageFinder(pageFinderVia);
                        btmModel.setBtm(str);
                        BcmParams bcmParams = new BcmParams();
                        if (c0de82.LJIJJLI) {
                            str2 = "product";
                        } else {
                            str2 = UGCMonitor.TYPE_VIDEO;
                        }
                        bcmParams.put("bst_group_type", str2);
                        Promotion promotionLJFF2 = c0de82.LJFF();
                        if (promotionLJFF2 != null && (promotionInfo3 = promotionLJFF2.getPromotionInfo()) != null && (extraInfo2 = promotionInfo3.getExtraInfo()) != null && (logExtra = extraInfo2.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
                            strOptString = jsonObject.optString("standard_chain_param");
                        } else {
                            strOptString = null;
                        }
                        C338990DAo.LIZ(bcmParams, strOptString);
                        btmModel.setBcm(bcmParams);
                        Map<String, String> map = this.j;
                        if (map != null) {
                            str3 = map.get("search_id");
                        } else {
                            str3 = null;
                        }
                        Intrinsics.checkNotNull(view2);
                        Context context2 = this.getContext();
                        if (context2 instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) context2;
                        } else {
                            fragmentActivity = null;
                        }
                        final C0DE8 c0de83 = anchorInflowFeedItem;
                        final InflowFeedBottomBarView inflowFeedBottomBarView2 = this;
                        final boolean z2 = z;
                        ProductFeedActionHelper.LIZLLL(view2, fragmentActivity, c0de83, new ILogClickBuyButtonCallback() { // from class: X.0DCW
                            @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
                            public final void logWhenClickBuyButton(String enterPageType, boolean z3, Map<String, String> map2) {
                                PromotionProductStruct promotionInfo4;
                                Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                                C0DE8 c0de84 = c0de83;
                                Boolean bool = Boolean.FALSE;
                                feedProductEventTracker.getClass();
                                FeedProductEventTracker.LJIIJJI(c0de84, "button", null, null, bool, null, null);
                                if (c0de83.LJIJJLI) {
                                    Context context3 = inflowFeedBottomBarView2.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    FeedProductEventTracker.LJIJJ(feedProductEventTracker, context3, c0de83, enterPageType, btmItemBuilder.obtainEventBtmParams(), null, 40);
                                } else {
                                    FeedProductEventTracker.LJIILIIL(feedProductEventTracker, c0de83, inflowFeedBottomBarView2.getContext(), enterPageType, ClickProductPosition.CLICK_AREA_BUTTON.getPosition(), btmItemBuilder.obtainEventBtmParams());
                                }
                                Promotion promotionLJFF3 = c0de83.LJFF();
                                if (promotionLJFF3 != null) {
                                    promotionInfo4 = promotionLJFF3.getPromotionInfo();
                                } else {
                                    promotionInfo4 = null;
                                }
                                if (C339470DCk.LIZIZ(promotionInfo4)) {
                                    FeedProductEventTracker.LJJIJ(inflowFeedBottomBarView2.getContext(), c0de83, z2, btmItemBuilder.obtainEventBtmParams());
                                }
                                EventBusWrapper.post(new C331890Csy());
                            }
                        }, new ALambdaS480S0200000_7(inflowFeedBottomBarView2, c0de83, 102), null, null, btmItemBuilder, btmModel, z, new ALambdaS891S0100000_7(mutableLiveData, (MutableLiveData<SkuProductDetailInfo>) 360), this.h, str3, 96);
                        InflowFeedBottomBarView inflowFeedBottomBarView3 = this;
                        C0DKY c0dky = inflowFeedBottomBarView3.i;
                        String str5 = "";
                        if (c0dky != null) {
                            C0DE8 c0de84 = anchorInflowFeedItem;
                            String str6 = inflowFeedBottomBarView3.h;
                            if (str6 == null) {
                                str6 = "";
                            }
                            c0dky.LIZJ(c0de84, str6);
                        }
                        InflowFeedBottomBarView inflowFeedBottomBarView4 = this;
                        C0DKQ c0dkq = inflowFeedBottomBarView4.k;
                        if (c0dkq != null) {
                            String str7 = inflowFeedBottomBarView4.h;
                            if (str7 != null) {
                                str5 = str7;
                            }
                            c0dkq.LIZJ(str5);
                        }
                        if (!C0DCA.LJIILLIIL() && (onBottomBarEventCallBack = this.getOnBottomBarEventCallBack()) != null) {
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InflowCardBuyButton");
                            onBottomBarEventCallBack.LIZIZ((InflowCardBuyButton) view);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(inflowFeedBottomBarView$getBuyClickListener$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.bo.InflowFeedBottomBarView$getBuyClickListener$1", "com_bytedance_android_shopping_feed_view_bottombar_InflowFeedBottomBarView$getBuyClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                Promotion promotionLJFF2 = anchorInflowFeedItem.LJFF();
                if (promotionLJFF2 != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (extraInfo = promotionInfo2.getExtraInfo()) != null && (buyButton = extraInfo.getBuyButton()) != null) {
                    extra = buyButton.getExtra();
                } else {
                    extra = null;
                }
                C339370DCa c339370DCaLIZ = C0DCY.LIZ(extra);
                final boolean z2 = false;
                if (c339370DCaLIZ != null && c339370DCaLIZ.LIZ == 2) {
                    if (C0DCY.LIZ) {
                        FrameLayout frameLayout2 = this.g;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        InflowCardBuyButton inflowCardBuyButton = new InflowCardBuyButton(context2, null, 14);
                        inflowCardBuyButton.setDefaultButtonText(c339370DCaLIZ.LIZLLL);
                        List<PromotionProductButtonStruct> buyButtonInfos = promotionInfo.getBuyButtonInfos();
                        if (buyButtonInfos != null) {
                            promotionProductButtonStruct6 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos, 0);
                        } else {
                            promotionProductButtonStruct6 = null;
                        }
                        inflowCardBuyButton.LIZ(promotionInfo, promotionProductButtonStruct6, onClickListener, null);
                        frameLayout2.addView(inflowCardBuyButton);
                        return;
                    }
                    ACListenerS19S0200000_6 aCListenerS19S0200000_6 = new ACListenerS19S0200000_6(onClickListener, c339370DCaLIZ, 53);
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    InflowBottomMemberView inflowBottomMemberView = new InflowBottomMemberView(context3, null, 0);
                    List<PromotionProductButtonStruct> buyButtonInfos2 = promotionInfo.getBuyButtonInfos();
                    if (buyButtonInfos2 != null) {
                        promotionProductButtonStruct7 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos2, 0);
                    }
                    inflowBottomMemberView.LJIJJ(promotionInfo, promotionProductButtonStruct7, aCListenerS19S0200000_6, anchorInflowFeedItem);
                    C0D55.LIZJ(inflowBottomMemberView, 2, 13.0f);
                    inflowBottomMemberView.setPadding(C357840Dtj.LIZIZ(8), 0, C357840Dtj.LIZIZ(8), 0);
                    this.g.addView(inflowBottomMemberView);
                    return;
                }
                if (C339470DCk.LIZIZ(promotionInfo)) {
                    List<PromotionProductButtonStruct> buyButtonInfos3 = promotionInfo.getBuyButtonInfos();
                    if (buyButtonInfos3 != null && buyButtonInfos3.size() > 1) {
                        this.e.getLayoutParams().width = C357840Dtj.LIZIZ(216);
                        ViewGroup.LayoutParams layoutParams4 = this.f.getLayoutParams();
                        if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                            layoutParams2.width = 0;
                            layoutParams2.weight = 1.0f;
                        }
                        ViewGroup.LayoutParams layoutParams5 = this.g.getLayoutParams();
                        if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                            layoutParams.width = 0;
                            layoutParams.weight = 1.0f;
                        }
                        FrameLayout frameLayout3 = this.f;
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        InflowCardBuyButton inflowCardBuyButton2 = new InflowCardBuyButton(context4, new ActivityVO("", 0L, 0L, 0L, null, null, new PromotionDiscountPrice(null, null, "", ""), null, false, 0, null, 0, false, null, null, null, null, new PromotionDiscountPrice(null, null, "", ""), null, null, 0, null, null, null, null, null), 6);
                        List<PromotionProductButtonStruct> buyButtonInfos4 = promotionInfo.getBuyButtonInfos();
                        if (buyButtonInfos4 != null) {
                            promotionProductButtonStruct4 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos4, 1);
                        } else {
                            promotionProductButtonStruct4 = null;
                        }
                        inflowCardBuyButton2.LIZ(promotionInfo, promotionProductButtonStruct4, new View.OnClickListener() { // from class: com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getBuyClickListener$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, InflowFeedBottomBarView$getBuyClickListener$1.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(InflowFeedBottomBarView$getBuyClickListener$1 inflowFeedBottomBarView$getBuyClickListener$1, View view) {
                                Fragment fragment;
                                View view2;
                                String str;
                                String str2;
                                String strOptString;
                                String str3;
                                FragmentActivity fragmentActivity;
                                C0DCV onBottomBarEventCallBack;
                                PromotionProductStruct promotionInfo3;
                                PromotionProductExtraStruct extraInfo2;
                                String logExtra;
                                JSONObject jsonObject;
                                inflowFeedBottomBarView$getBuyClickListener$1.getClass();
                                EventBus.getDefault().post(new C340250DFk("forward"));
                                ProductFeedViewModel productFeedViewModel2 = anchorInflowFeedItem.LJIJ;
                                String simpleName = null;
                                if (productFeedViewModel2 != null) {
                                    fragment = productFeedViewModel2.g;
                                } else {
                                    fragment = null;
                                }
                                if (!(fragment instanceof ProductFeedContentFragment) || fragment == null || (view2 = fragment.getView()) == null) {
                                    view2 = view;
                                }
                                final BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZIZ(anchorInflowFeedItem), null);
                                btmItemBuilder.withPageFinder(PageFinder.via(view2));
                                InflowFeedBottomBarView inflowFeedBottomBarView = this;
                                C0DE8 c0de8 = anchorInflowFeedItem;
                                inflowFeedBottomBarView.getClass();
                                C339430DCg c339430DCg = InflowMainCardLocationType.Companion;
                                String str4 = inflowFeedBottomBarView.h;
                                c339430DCg.getClass();
                                if (Intrinsics.areEqual(str4, InflowMainCardLocationType.TOP_MAIN_CARD.getType())) {
                                    str = "c050957.d59368";
                                } else if (Intrinsics.areEqual(inflowFeedBottomBarView.h, InflowMainCardLocationType.BOTTOM_MAIN_CARD.getType())) {
                                    str = "c14762.d29397";
                                } else if (Intrinsics.areEqual(inflowFeedBottomBarView.h, InflowMainCardLocationType.FULL_TOP_BAR.getType())) {
                                    str = "c041356.d17059";
                                } else if (C339430DCg.LIZ(inflowFeedBottomBarView.h)) {
                                    str = "c84932.d680947";
                                } else if (c0de8.LJIJJLI) {
                                    str = "c3865.d60364";
                                } else {
                                    str = "c4701.d05311";
                                }
                                BtmModel btmModel = new BtmModel();
                                C0DE8 c0de82 = anchorInflowFeedItem;
                                PageFinder pageFinderVia = PageFinder.via(view2);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                btmModel.setPageFinder(pageFinderVia);
                                btmModel.setBtm(str);
                                BcmParams bcmParams = new BcmParams();
                                if (c0de82.LJIJJLI) {
                                    str2 = "product";
                                } else {
                                    str2 = UGCMonitor.TYPE_VIDEO;
                                }
                                bcmParams.put("bst_group_type", str2);
                                Promotion promotionLJFF22 = c0de82.LJFF();
                                if (promotionLJFF22 != null && (promotionInfo3 = promotionLJFF22.getPromotionInfo()) != null && (extraInfo2 = promotionInfo3.getExtraInfo()) != null && (logExtra = extraInfo2.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
                                    strOptString = jsonObject.optString("standard_chain_param");
                                } else {
                                    strOptString = null;
                                }
                                C338990DAo.LIZ(bcmParams, strOptString);
                                btmModel.setBcm(bcmParams);
                                Map<String, String> map = this.j;
                                if (map != null) {
                                    str3 = map.get("search_id");
                                } else {
                                    str3 = null;
                                }
                                Intrinsics.checkNotNull(view2);
                                Context context22 = this.getContext();
                                if (context22 instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) context22;
                                } else {
                                    fragmentActivity = null;
                                }
                                final C0DE8 c0de83 = anchorInflowFeedItem;
                                final InflowFeedBottomBarView inflowFeedBottomBarView2 = this;
                                final boolean z22 = z2;
                                ProductFeedActionHelper.LIZLLL(view2, fragmentActivity, c0de83, new ILogClickBuyButtonCallback() { // from class: X.0DCW
                                    @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
                                    public final void logWhenClickBuyButton(String enterPageType, boolean z3, Map<String, String> map2) {
                                        PromotionProductStruct promotionInfo4;
                                        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                                        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                                        C0DE8 c0de84 = c0de83;
                                        Boolean bool = Boolean.FALSE;
                                        feedProductEventTracker.getClass();
                                        FeedProductEventTracker.LJIIJJI(c0de84, "button", null, null, bool, null, null);
                                        if (c0de83.LJIJJLI) {
                                            Context context32 = inflowFeedBottomBarView2.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context32, "getContext(...)");
                                            FeedProductEventTracker.LJIJJ(feedProductEventTracker, context32, c0de83, enterPageType, btmItemBuilder.obtainEventBtmParams(), null, 40);
                                        } else {
                                            FeedProductEventTracker.LJIILIIL(feedProductEventTracker, c0de83, inflowFeedBottomBarView2.getContext(), enterPageType, ClickProductPosition.CLICK_AREA_BUTTON.getPosition(), btmItemBuilder.obtainEventBtmParams());
                                        }
                                        Promotion promotionLJFF3 = c0de83.LJFF();
                                        if (promotionLJFF3 != null) {
                                            promotionInfo4 = promotionLJFF3.getPromotionInfo();
                                        } else {
                                            promotionInfo4 = null;
                                        }
                                        if (C339470DCk.LIZIZ(promotionInfo4)) {
                                            FeedProductEventTracker.LJJIJ(inflowFeedBottomBarView2.getContext(), c0de83, z22, btmItemBuilder.obtainEventBtmParams());
                                        }
                                        EventBusWrapper.post(new C331890Csy());
                                    }
                                }, new ALambdaS480S0200000_7(inflowFeedBottomBarView2, c0de83, 102), null, null, btmItemBuilder, btmModel, z2, new ALambdaS891S0100000_7(mutableLiveData, (MutableLiveData<SkuProductDetailInfo>) 360), this.h, str3, 96);
                                InflowFeedBottomBarView inflowFeedBottomBarView3 = this;
                                C0DKY c0dky = inflowFeedBottomBarView3.i;
                                String str5 = "";
                                if (c0dky != null) {
                                    C0DE8 c0de84 = anchorInflowFeedItem;
                                    String str6 = inflowFeedBottomBarView3.h;
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    c0dky.LIZJ(c0de84, str6);
                                }
                                InflowFeedBottomBarView inflowFeedBottomBarView4 = this;
                                C0DKQ c0dkq = inflowFeedBottomBarView4.k;
                                if (c0dkq != null) {
                                    String str7 = inflowFeedBottomBarView4.h;
                                    if (str7 != null) {
                                        str5 = str7;
                                    }
                                    c0dkq.LIZJ(str5);
                                }
                                if (!C0DCA.LJIILLIIL() && (onBottomBarEventCallBack = this.getOnBottomBarEventCallBack()) != null) {
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.InflowCardBuyButton");
                                    onBottomBarEventCallBack.LIZIZ((InflowCardBuyButton) view);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(inflowFeedBottomBarView$getBuyClickListener$1.toString());
                                        sb.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.bo.InflowFeedBottomBarView$getBuyClickListener$1", "com_bytedance_android_shopping_feed_view_bottombar_InflowFeedBottomBarView$getBuyClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }, null);
                        inflowCardBuyButton2.setBackgroundResource(R.drawable.__res_0x7f081b27);
                        ResourceHelper.Companion companion = ResourceHelper.Companion;
                        Context context5 = inflowCardBuyButton2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        inflowCardBuyButton2.setTextColor(companion.getColor(context5, R.color.__res_0x7f060882));
                        frameLayout3.addView(inflowCardBuyButton2);
                        FrameLayout frameLayout4 = this.g;
                        Context context6 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        InflowCardBuyButton inflowCardBuyButton3 = new InflowCardBuyButton(context6, null, 14);
                        List<PromotionProductButtonStruct> buyButtonInfos5 = promotionInfo.getBuyButtonInfos();
                        if (buyButtonInfos5 != null) {
                            promotionProductButtonStruct5 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos5, 0);
                        } else {
                            promotionProductButtonStruct5 = null;
                        }
                        inflowCardBuyButton3.LIZ(promotionInfo, promotionProductButtonStruct5, onClickListener, null);
                        frameLayout4.addView(inflowCardBuyButton3);
                        return;
                    }
                    FrameLayout frameLayout5 = this.g;
                    Context context7 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    InflowBottomCommonButton inflowBottomCommonButton = new InflowBottomCommonButton(context7, null, 0);
                    List<PromotionProductButtonStruct> buyButtonInfos6 = promotionInfo.getBuyButtonInfos();
                    if (buyButtonInfos6 != null) {
                        promotionProductButtonStruct3 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos6, 0);
                    } else {
                        promotionProductButtonStruct3 = null;
                    }
                    inflowBottomCommonButton.LIZ(promotionInfo, promotionProductButtonStruct3, new ACListenerS8S0300000_7(inflowBottomCommonButton, anchorInflowFeedItem, this, 13), null);
                    frameLayout5.addView(inflowBottomCommonButton);
                    return;
                }
                PromotionProductPageConfigStruct pageComsConfig = promotionInfo.getPageComsConfig();
                if (pageComsConfig != null && pageComsConfig.getShoppingCart()) {
                    Context context8 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    InflowBottomCartView inflowBottomCartView = new InflowBottomCartView(context8);
                    final AddCartListener addCartListener = inflowBottomCartView.getAddCartListener();
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getCartClickListener$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) throws JSONException {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, InflowFeedBottomBarView$getCartClickListener$1.class.getName());
                                LIZ(this, view);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getCartClickListener$1 r11, android.view.View r12) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 284
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getCartClickListener$1.LIZ(com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView$getCartClickListener$1, android.view.View):void");
                        }
                    };
                    inflowBottomCartView.e = c339980DEj;
                    inflowBottomCartView.LIZ(promotionInfo, null, onClickListener2, null);
                    this.f.addView(inflowBottomCartView);
                    FrameLayout frameLayout6 = this.g;
                    Context context9 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    InflowCardBuyButton inflowCardBuyButton4 = new InflowCardBuyButton(context9, null, 14);
                    List<PromotionProductButtonStruct> buyButtonInfos7 = promotionInfo.getBuyButtonInfos();
                    if (buyButtonInfos7 != null) {
                        promotionProductButtonStruct2 = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos7, 0);
                    } else {
                        promotionProductButtonStruct2 = null;
                    }
                    inflowCardBuyButton4.LIZ(promotionInfo, promotionProductButtonStruct2, onClickListener, null);
                    frameLayout6.addView(inflowCardBuyButton4);
                    return;
                }
                FrameLayout frameLayout7 = this.g;
                Context context10 = getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                InflowCardBuyButton inflowCardBuyButton5 = new InflowCardBuyButton(context10, null, 14);
                List<PromotionProductButtonStruct> buyButtonInfos8 = promotionInfo.getBuyButtonInfos();
                if (buyButtonInfos8 != null) {
                    promotionProductButtonStruct = (PromotionProductButtonStruct) CollectionsKt___CollectionsKt.getOrNull(buyButtonInfos8, 0);
                } else {
                    promotionProductButtonStruct = null;
                }
                inflowCardBuyButton5.LIZ(promotionInfo, promotionProductButtonStruct, onClickListener, null);
                frameLayout7.addView(inflowCardBuyButton5);
                return;
            }
            FrameLayout frameLayout8 = this.f;
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            frameLayout8.addView(new InflowBottomCartView(context11));
            FrameLayout frameLayout9 = this.g;
            Context context12 = getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            frameLayout9.addView(new InflowCardBuyButton(context12, null, 14));
        }
    }
}
