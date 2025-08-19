package com.bytedance.android.shopping.feed.photofindsimilar.fragment;

import X.C0DCA;
import X.C0DE8;
import X.C0DGL;
import X.C0DGM;
import X.C0DJO;
import X.C0DJQ;
import X.C0DJT;
import X.C0DKK;
import X.C0DLH;
import X.C0OL7;
import X.C1886380z4z;
import X.C281040At9;
import X.C321390Cc2;
import X.C337470D4s;
import X.C340300DFp;
import X.C340760DHj;
import X.C341350DJq;
import X.C341510DKg;
import X.C357840Dtj;
import X.InterfaceC341460DKb;
import Y.ACallableS11S1300000_7;
import Y.AConsumerS95S0100000_7;
import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.customview.widget.ViewDragHelper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.TopViewType;
import com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage;
import com.bytedance.android.shopping.feed.photofindsimilar.view.InflowSearchNestedScrollView;
import com.bytedance.android.shopping.feed.photofindsimilar.view.bottomview.BottomViewRootView;
import com.bytedance.android.shopping.feed.photofindsimilar.view.topview.TopBigProductViewV3;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.inflowcardtitle.InFlowCardTitleView;
import com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class InflowSearchPage extends DialogFragment implements C0DGM {
    public static final C341510DKg Companion = new Object() { // from class: X.0DKg
    };
    public ECDraweeView animationView;
    public FrameLayout animationViewContainer;
    public BaseCardDetailView baseCardDetailView;
    public FrameLayout bottomBarViewContainer;
    public FrameLayout bottomViewContainer;
    public int bottomViewContainerTranslationY;
    public int bottomViewDrag;
    public BottomViewRootView bottomViewRootView;
    public ImageView closeBtn;
    public Function0<Unit> createSearchPanelCallBack;
    public C0DE8 data;
    public C0DJT floatProductView;
    public ECDraweeView inflowImageView;
    public Float inflowOffset;
    public int initBottomViewContainerTranslationY;
    public boolean isHasShowInflowSearchPage;
    public boolean isHasShowSearchResultShow;
    public boolean isPlayAnimationIng;
    public boolean isShow;
    public InflowSearchNestedScrollView nestedScrollView;
    public FrameLayout pageContainer;
    public InterfaceC341460DKb pageListener;
    public String searchId;
    public C281040At9 searchPanelView;
    public C0DJQ topBar;
    public FrameLayout topBarViewContainer;
    public C0DJO topCard;
    public FrameLayout topCardBgContainer;
    public ECDraweeView topCardBgOne;
    public ImageView topCardBgTwo;
    public int topViewAndTopCardBgDiffHeight;
    public FrameLayout topViewContainer;
    public int topViewHeight;
    public boolean videoIsPlayIng;
    public ProductFeedViewModel viewModel;
    public final Lazy totalHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 571));
    public final Lazy topCardBgSize$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 569));
    public String enterMethod = "ecom_photo_search_video_slide_up_top_card";
    public final Lazy topViewListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 570));
    public boolean isFirstResume = true;
    public int totalScrollY = -1;

    @Override // X.C0DGM
    public void onBackToTopClick() {
        nestedScrollViewGoTop();
    }

    private final float getBottomViewContainerTranslationY() {
        return this.bottomViewContainerTranslationY * 1.0f;
    }

    private final void initBarView() {
        initBottomBarView();
        initTopBarView();
    }

    private final boolean shouldShowBottomBarView() {
        return C0DCA.LJIIJJI();
    }

    private final int getTopCardBgSize() {
        return ((Number) this.topCardBgSize$delegate.getValue()).intValue();
    }

    private final C340760DHj getTopViewListener() {
        return (C340760DHj) this.topViewListener$delegate.getValue();
    }

    private final int getTotalHeight() {
        return ((Number) this.totalHeight$delegate.getValue()).intValue();
    }

    private final void nestedScrollViewGoTop() {
        InflowSearchNestedScrollView inflowSearchNestedScrollView = this.nestedScrollView;
        if (inflowSearchNestedScrollView != null) {
            inflowSearchNestedScrollView.smoothScrollTo(0, 0);
        }
    }

    private final void removeSearchPanel() {
        FrameLayout frameLayout;
        C281040At9 c281040At9 = this.searchPanelView;
        if (c281040At9 != null && (frameLayout = this.bottomViewContainer) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c281040At9);
        }
        this.createSearchPanelCallBack = null;
    }

    private final void tryResumeVideo() {
        if (this.videoIsPlayIng) {
            C340300DFp c340300DFp = C340300DFp.LIZIZ;
            c340300DFp.recoverVideo();
            c340300DFp.recoverAudio();
        }
    }

    private final int getCardViewType() {
        int innerLandingImageSearch = getInnerLandingImageSearch();
        if (innerLandingImageSearch != 1 && innerLandingImageSearch != 2) {
            return TopViewType.BIG_CARD.getType();
        }
        return TopViewType.SMALL_CARD.getType();
    }

    private final int getInnerLandingImageSearch() {
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        Integer innerLandingImageSearch;
        C0DE8 c0de8 = this.data;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (innerLandingImageSearch = anchorV3ParamAl1.getInnerLandingImageSearch()) != null) {
            return innerLandingImageSearch.intValue();
        }
        return 1;
    }

    private final void initBottomViewRootView() {
        BottomViewRootView bottomViewRootView = this.bottomViewRootView;
        if (bottomViewRootView != null) {
            bottomViewRootView.setInnerLandingImageSearch(getInnerLandingImageSearch());
            bottomViewRootView.setViewDisappearDistance(this.topViewAndTopCardBgDiffHeight);
            bottomViewRootView.setOnDragListener(new C0DLH() { // from class: X.0DJh
                @Override // X.C0DLH
                public final void onExit() {
                    this.LIZ.playAnimationForBottomViewAndTopViewAlpha(false);
                }

                @Override // X.C0DLH
                public final void LIZ(int i) {
                    Object objCreateFailure;
                    float fFloatValue;
                    ECLogService.INSTANCE.tag("InflowSearchPage").d("onDrag position = " + i);
                    this.LIZ.bottomViewDrag = i;
                    try {
                        objCreateFailure = Float.valueOf(1 - ((i * 1.0f) / r3.initBottomViewContainerTranslationY));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.InflowSearchPage$initBottomViewRootView$1$1", "onDrag", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Float f = (Float) objCreateFailure;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    this.LIZ.setTopViewAlpha(fFloatValue);
                }
            });
        }
    }

    private final void initNestedScrollView() {
        final InflowSearchNestedScrollView inflowSearchNestedScrollView = this.nestedScrollView;
        if (inflowSearchNestedScrollView != null) {
            inflowSearchNestedScrollView.setInnerLandingImageSearch(getInnerLandingImageSearch());
            inflowSearchNestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0DJc
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    Object objCreateFailure;
                    Object value;
                    InflowSearchPage inflowSearchPage;
                    int i5;
                    Object value2;
                    View childAt;
                    if (this.LIZ.totalScrollY == -1 && (childAt = inflowSearchNestedScrollView.getChildAt(0)) != null) {
                        this.LIZ.totalScrollY = childAt.getMeasuredHeight() - view.getMeasuredHeight();
                    }
                    InflowSearchPage inflowSearchPage2 = this.LIZ;
                    BottomViewRootView bottomViewRootView = inflowSearchPage2.bottomViewRootView;
                    if (bottomViewRootView != null) {
                        bottomViewRootView.f = i2;
                    }
                    float fFloatValue = 0.0f;
                    if (i2 == 0) {
                        ECLogService.INSTANCE.tag("InflowSearchPage").d("nestedScrollView scrollY is 0 scrollY = " + i2);
                        FrameLayout frameLayout = this.LIZ.topBarViewContainer;
                        if (frameLayout != null) {
                            frameLayout.setAlpha(0.0f);
                        }
                        C0DJQ c0djq = this.LIZ.topBar;
                        if (c0djq != null) {
                            c0djq.setContainerAlpha(0.0f);
                        }
                        Object hostSettings = Boolean.TRUE;
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_photo_search_bottom_bar_fix", hostSettings, true)) == null) {
                                value2 = hostSettings;
                            }
                            hostSettings = OptSettingManager.getHostSettings("ec_inflow_photo_search_bottom_bar_fix", value2, hostSettings);
                        } else {
                            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_photo_search_bottom_bar_fix", hostSettings, true)) != null) {
                                hostSettings = value;
                            }
                        }
                        if (((Boolean) hostSettings).booleanValue() && i2 < (i5 = (inflowSearchPage = this.LIZ).topViewHeight) && i4 >= i5) {
                            inflowSearchPage.playBottomBarAnimation("hide");
                            return;
                        }
                        return;
                    }
                    if (i2 >= inflowSearchPage2.topViewHeight) {
                        ECLogService.INSTANCE.tag("InflowSearchPage").d("nestedScrollView scrollY is topViewHeight scrollY = " + i2);
                        this.LIZ.setTopBarAlpha(1.0f);
                        this.LIZ.playBottomBarAnimation("show");
                        return;
                    }
                    ECLogService.INSTANCE.tag("InflowSearchPage").d("nestedScrollView scrollY = " + i2);
                    try {
                        objCreateFailure = Float.valueOf((i2 * 1.0f) / this.LIZ.topViewHeight);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.InflowSearchPage$initNestedScrollView$1$1", "onScrollChange", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Float f = (Float) objCreateFailure;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    }
                    this.LIZ.setTopBarAlpha(fFloatValue);
                    InflowSearchPage inflowSearchPage3 = this.LIZ;
                    int i6 = inflowSearchPage3.topViewHeight;
                    if (i2 >= i6 || i4 < i6) {
                        return;
                    }
                    inflowSearchPage3.playBottomBarAnimation("hide");
                }
            });
        }
    }

    public final Map<String, String> getLogExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String searchId = getSearchId();
        if (searchId == null) {
            searchId = "";
        }
        linkedHashMap.put("search_id", searchId);
        return linkedHashMap;
    }

    public final String getSearchId() {
        IPhotoSearchPanel iPhotoSearchPanel;
        String searchId;
        ProductFeedViewModel productFeedViewModel = this.viewModel;
        if (productFeedViewModel == null || (iPhotoSearchPanel = productFeedViewModel.h) == null || (searchId = iPhotoSearchPanel.getSearchId()) == null) {
            return this.searchId;
        }
        return searchId;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.isFirstResume) {
            this.isFirstResume = false;
            this.videoIsPlayIng = C340300DFp.LIZIZ.isPlaying();
        }
        C340300DFp.LIZIZ.pauseVideoPlaying(getView());
        interceptVideoPlay(true);
    }

    private final void initBottomViewContainer() {
        int totalHeight = getTotalHeight();
        int i = this.topViewHeight;
        int i2 = totalHeight - i;
        this.initBottomViewContainerTranslationY = i2;
        this.bottomViewContainerTranslationY = i2;
        int bottomViewContainerHeight = getBottomViewContainerHeight(i);
        FrameLayout frameLayout = this.bottomViewContainer;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = bottomViewContainerHeight;
            }
            if (!C0DCA.LIZ()) {
                frameLayout.setTranslationY(this.bottomViewContainerTranslationY);
            }
        }
    }

    private final void initBackgroundView() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        ECUrlModel eCUrlModel;
        ViewGroup.LayoutParams layoutParams;
        List<ECUrlModel> images;
        int i;
        ProductFeedViewModel productFeedViewModel;
        if (C0DCA.LJIIL() > 0) {
            C0DE8 c0de8 = this.data;
            if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                    C0DE8 c0de82 = this.data;
                    if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                        i = productFeedViewModel.e;
                    } else {
                        i = 0;
                    }
                    eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images, i);
                } else {
                    eCUrlModel = null;
                }
                FrameLayout frameLayout = this.topCardBgContainer;
                if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                }
                ImageHelper.LJI(eCUrlModel, new C1886380z4z("ec_inflow_search", "ec_inflow_search_default"), new ALambdaS888S0100000_4(this, 74));
                return;
            }
            return;
        }
        initTopCardBgContainer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0DJO, X.0DJT, android.view.View] */
    private final void initBottomBarView() {
        FrameLayout frameLayout;
        if (shouldShowBottomBarView() && (frameLayout = this.bottomBarViewContainer) != 0) {
            final Context context = getContext();
            if (context != null) {
                ?? r4 = new C0DJO(context) { // from class: X.0DJT
                    public TextView n;
                    public ImageView o;

                    @Override // X.C0DJO
                    public int getLayout() {
                        return R.layout.__res_0x7f0d1d3c;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        setInflowMainCardLocationType(InflowMainCardLocationType.FULL_TOP_BAR.getType());
                        setCheckFullTopBarType(false);
                    }

                    @Override // X.C0DJO, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.FloatProductView", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_FloatProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.C0DJO
                    public final void LIZ(C0DE8 c0de8, C340760DHj c340760DHj, Map logExtra) {
                        PromotionProductStruct promotionInfo;
                        PriceView inflowSearchPrice;
                        String title;
                        PromotionProductBaseStruct baseInfo;
                        Promotion promotionLJFF;
                        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                        super.LIZ(c0de8, c340760DHj, logExtra);
                        C0DE8 data = getData();
                        if (data != null && (promotionLJFF = data.LJFF()) != null) {
                            promotionInfo = promotionLJFF.getPromotionInfo();
                        } else {
                            promotionInfo = null;
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.axh);
                        this.n = textView;
                        if (textView != null) {
                            C0D55.LIZJ(textView, 2, 14.0f);
                        }
                        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ms0);
                        TextView textView2 = this.n;
                        if (textView2 != null) {
                            if (promotionInfo == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                                title = "";
                            }
                            textView2.setText(title);
                        }
                        InflowFeedBottomBarView inflowSearchBuyBtn = getInflowSearchBuyBtn();
                        if (inflowSearchBuyBtn != null) {
                            inflowSearchBuyBtn.setRadius(C357840Dtj.LIZIZ(100));
                            inflowSearchBuyBtn.setBuyButtonTextSize(13.0f);
                            ViewGroup.LayoutParams layoutParams = inflowSearchBuyBtn.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = -2;
                                float f = C0D55.LIZ;
                                layoutParams.height = (int) C0D55.LIZ(C357840Dtj.LIZIZ(28));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(inflowSearchBuyBtn, layoutParams);
                            }
                            inflowSearchBuyBtn.setbuttonContainerWidth(-2);
                        }
                        if (C0DCA.LJIJ() && (inflowSearchPrice = getInflowSearchPrice()) != null) {
                            inflowSearchPrice.updateBasePriceTextSize(19.0f);
                        }
                        if (C0DCA.LJFF()) {
                            ViewGroup container = getContainer();
                            if (container != null) {
                                C0DU9.LIZLLL(container, C357840Dtj.LIZ(98));
                            }
                            ImageView imageView = this.o;
                            if (imageView != null) {
                                C0DU9.LIZLLL(imageView, C357840Dtj.LIZ(86));
                                return;
                            }
                            return;
                        }
                        if (C20624015gJ.LIZ(getContext()) <= 0) {
                            return;
                        }
                        ViewGroup container2 = getContainer();
                        if (container2 != null) {
                            C0DU9.LIZLLL(container2, C357840Dtj.LIZ(80));
                        }
                        ImageView imageView2 = this.o;
                        if (imageView2 == null) {
                            return;
                        }
                        C0DU9.LIZLLL(imageView2, C357840Dtj.LIZ(68));
                    }
                };
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, C357840Dtj.LIZIZ(44), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, layoutParams);
                r4.LIZ(this.data, getTopViewListener(), getLogExtra());
                this.floatProductView = r4;
                frameLayout.addView(r4);
            }
            frameLayout.setTranslationY(C357840Dtj.LIZIZ(114));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0DJO, X.0DJQ, android.view.View] */
    private final void initTopBarView() {
        FrameLayout frameLayout;
        final Context context;
        if (shouldShowTopBarView() && (frameLayout = this.topBarViewContainer) != 0 && (context = frameLayout.getContext()) != null) {
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f060b0c));
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = C357840Dtj.LIZIZ(88);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
            ?? r3 = new C0DJO(context) { // from class: X.0DJQ
                public TextView n;
                public ImageView o;

                @Override // X.C0DJO
                public int getLayout() {
                    return R.layout.__res_0x7f0d1d3e;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    setInflowMainCardLocationType(InflowMainCardLocationType.FULL_TOP_BAR.getType());
                }

                @Override // X.C0DJO, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.TopBarProductView", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_TopBarProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.FrameLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    List<View> children;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    int i3;
                    int i4;
                    super.onMeasure(i, i2);
                    ViewGroup container = getContainer();
                    int i5 = 0;
                    if (container != null && (children = ViewKt.getChildren(container)) != null) {
                        i5 = 0;
                        for (View view : children) {
                            if (!Intrinsics.areEqual(view.getTag(), "bar_title")) {
                                measureChild(view, i, i2);
                                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                } else {
                                    marginLayoutParams = null;
                                }
                                int measuredWidth = view.getMeasuredWidth();
                                if (marginLayoutParams != null) {
                                    i3 = marginLayoutParams.leftMargin;
                                } else {
                                    i3 = 0;
                                }
                                int i6 = measuredWidth + i3;
                                if (marginLayoutParams != null) {
                                    i4 = marginLayoutParams.rightMargin;
                                } else {
                                    i4 = 0;
                                }
                                i5 += i6 + i4;
                            }
                        }
                    }
                    TextView textView = this.n;
                    if (textView != null) {
                        textView.setMaxWidth(ScreenUtils.getScreenWidth(getContext()) - i5);
                    }
                }

                @Override // X.C0DJO
                public final void LIZ(C0DE8 c0de8, C340760DHj c340760DHj, Map logExtra) {
                    PromotionProductStruct promotionInfo;
                    String title;
                    PromotionProductBaseStruct baseInfo;
                    Promotion promotionLJFF;
                    Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                    super.LIZ(c0de8, c340760DHj, logExtra);
                    C0DE8 data = getData();
                    if (data != null && (promotionLJFF = data.LJFF()) != null) {
                        promotionInfo = promotionLJFF.getPromotionInfo();
                    } else {
                        promotionInfo = null;
                    }
                    this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.axh);
                    this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bpe);
                    TextView textView = this.n;
                    if (textView != null) {
                        if (promotionInfo == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                            title = "";
                        }
                        textView.setText(title);
                    }
                    ImageView imageView = this.o;
                    if (imageView != null) {
                        C321390Cc2.LIZIZ(imageView, null, null, new ALambdaS891S0100000_7(this, 349));
                    }
                    InflowFeedBottomBarView inflowSearchBuyBtn = getInflowSearchBuyBtn();
                    if (inflowSearchBuyBtn != null) {
                        inflowSearchBuyBtn.setRadius(C357840Dtj.LIZIZ(100));
                        inflowSearchBuyBtn.setBuyButtonTextSize(12.0f);
                        inflowSearchBuyBtn.LIZJ(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                        ViewGroup.LayoutParams layoutParams2 = inflowSearchBuyBtn.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = C357840Dtj.LIZIZ(64);
                            layoutParams2.height = C357840Dtj.LIZIZ(24);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(inflowSearchBuyBtn, layoutParams2);
                        }
                    }
                }
            };
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(0, C357840Dtj.LIZIZ(44), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, layoutParams2);
            r3.LIZ(this.data, getTopViewListener(), getLogExtra());
            this.topBar = r3;
            frameLayout.addView(r3);
        }
    }

    private final void initTopCardBgContainer() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        Object orNull;
        ViewGroup.LayoutParams layoutParams;
        List<ECUrlModel> images;
        int i;
        ProductFeedViewModel productFeedViewModel;
        C0DE8 c0de8 = this.data;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
            if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                C0DE8 c0de82 = this.data;
                if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                    i = productFeedViewModel.e;
                } else {
                    i = 0;
                }
                orNull = CollectionsKt___CollectionsKt.getOrNull(images, i);
            } else {
                orNull = null;
            }
            FrameLayout frameLayout = this.topCardBgContainer;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                layoutParams.width = getTopCardBgSize();
                layoutParams.height = getTopCardBgSize();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
            ECDraweeView eCDraweeView = this.topCardBgOne;
            if (eCDraweeView != null) {
                C0OL7 c0ol7 = new C0OL7(orNull, C0DGL.LIZ());
                c0ol7.LIZIZ(24, 2);
                c0ol7.LIZ(eCDraweeView);
            }
        }
    }

    private final void initTopViewContainer() {
        FrameLayout frameLayout;
        Context context;
        Context context2;
        int cardViewType = getCardViewType();
        TopViewType topViewType = TopViewType.SMALL_CARD;
        if (cardViewType == topViewType.getType()) {
            FrameLayout frameLayout2 = this.topViewContainer;
            if (frameLayout2 != null && (context2 = frameLayout2.getContext()) != null) {
                C0DJO topProductCard = getTopProductCard(context2, topViewType);
                this.topCard = topProductCard;
                if (topProductCard != null) {
                    frameLayout2.addView(topProductCard);
                }
            }
        } else {
            TopViewType topViewType2 = TopViewType.BIG_CARD;
            if (cardViewType == topViewType2.getType() && (frameLayout = this.topViewContainer) != null && (context = frameLayout.getContext()) != null) {
                C0DJO topProductCard2 = getTopProductCard(context, topViewType2);
                this.topCard = topProductCard2;
                if (topProductCard2 != null) {
                    frameLayout.addView(topProductCard2);
                }
            }
        }
        FrameLayout frameLayout3 = this.topViewContainer;
        int measuredHeight = 0;
        if (frameLayout3 != null) {
            frameLayout3.measure(0, 0);
        }
        FrameLayout frameLayout4 = this.topViewContainer;
        if (frameLayout4 != null) {
            measuredHeight = frameLayout4.getMeasuredHeight();
        }
        this.topViewHeight = measuredHeight;
    }

    private final void resetView() {
        Context context;
        BackgroundDrawable backgroundDrawable;
        FrameLayout frameLayout = this.topCardBgContainer;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.0f);
        }
        FrameLayout frameLayout2 = this.topBarViewContainer;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(0.0f);
        }
        FrameLayout frameLayout3 = this.topViewContainer;
        if (frameLayout3 != null) {
            frameLayout3.setAlpha(0.0f);
        }
        C0DJO c0djo = this.topCard;
        if (c0djo != null) {
            c0djo.setContainerAlpha(0.0f);
        }
        C0DJQ c0djq = this.topBar;
        if (c0djq != null) {
            c0djq.setContainerAlpha(0.0f);
        }
        if (C0DCA.LJIIL() == 1 && (context = getContext()) != null) {
            FrameLayout frameLayout4 = this.bottomViewContainer;
            Drawable background = null;
            if (frameLayout4 != null) {
                background = frameLayout4.getBackground();
            }
            if ((background instanceof BackgroundDrawable) && (backgroundDrawable = (BackgroundDrawable) background) != null) {
                backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06190c));
                backgroundDrawable.invalidate();
            }
        }
    }

    private final boolean shouldShowTopBarView() {
        Object value;
        Object value2;
        int innerLandingImageSearch = getInnerLandingImageSearch();
        if (innerLandingImageSearch == 1 || innerLandingImageSearch == 3) {
            Object hostSettings = Boolean.TRUE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("inner_search_show_top_nav", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("inner_search_show_top_nav", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("inner_search_show_top_nav", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (((Boolean) hostSettings).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void initAnimationView() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        float fIntValue;
        FrameLayout.LayoutParams layoutParams;
        List<ECUrlModel> images;
        int i;
        ProductFeedViewModel productFeedViewModel;
        Integer num = C0DKK.LJ;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = C0DKK.LJFF;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                C0DE8 c0de8 = this.data;
                if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                    PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                    ECUrlModel eCUrlModel = null;
                    if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                        C0DE8 c0de82 = this.data;
                        if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                            i = productFeedViewModel.e;
                        } else {
                            i = 0;
                        }
                        eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images, i);
                    }
                    ECDraweeView eCDraweeView = this.animationView;
                    if (eCDraweeView != null) {
                        ViewGroup.LayoutParams layoutParams2 = eCDraweeView.getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.width = iIntValue;
                            layoutParams.height = iIntValue2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                        }
                        ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_inflow_search", "ec_inflow_search_default"), null, null, null, null);
                        Integer num3 = C0DKK.LIZLLL;
                        float fIntValue2 = 0.0f;
                        if (num3 != null) {
                            fIntValue = num3.intValue();
                        } else {
                            fIntValue = 0.0f;
                        }
                        eCDraweeView.setTranslationY(fIntValue);
                        Integer num4 = C0DKK.LIZJ;
                        if (num4 != null) {
                            fIntValue2 = num4.intValue();
                        }
                        eCDraweeView.setTranslationX(fIntValue2);
                    }
                }
            }
        }
    }

    public final void addSearchPanel() {
        IPhotoSearchPanel iPhotoSearchPanel;
        Fragment searchPanelFragment;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FrameLayout frameLayout = this.bottomViewContainer;
        if (frameLayout != null && frameLayout.getChildCount() == 1) {
            return;
        }
        C281040At9 c281040At9 = this.searchPanelView;
        Object objCreateFailure = null;
        if (c281040At9 != null) {
            if (c281040At9.getIsHasPreLoad()) {
                FrameLayout frameLayout2 = this.bottomViewContainer;
                if (frameLayout2 != null) {
                    ViewParent parent = c281040At9.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c281040At9);
                    }
                    frameLayout2.addView(c281040At9);
                    if (C0DCA.LIZ()) {
                        TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0DG1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IPhotoSearchPanel iPhotoSearchPanel2;
                                ProductFeedViewModel productFeedViewModel = this.a.viewModel;
                                if (productFeedViewModel != null && (iPhotoSearchPanel2 = productFeedViewModel.h) != null) {
                                    iPhotoSearchPanel2.scrollPanelToTop();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            } else {
                Function0<Unit> function0 = this.createSearchPanelCallBack;
                if (function0 != null) {
                    function0.invoke();
                }
                ViewParent parent2 = c281040At9.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c281040At9);
                }
                FrameLayout frameLayout3 = this.bottomViewContainer;
                if (frameLayout3 == null) {
                    return;
                }
                frameLayout3.addView(c281040At9);
                return;
            }
        }
        try {
            ProductFeedViewModel productFeedViewModel = this.viewModel;
            if (productFeedViewModel != null && (iPhotoSearchPanel = productFeedViewModel.h) != null && (searchPanelFragment = iPhotoSearchPanel.getSearchPanelFragment()) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.a8u, searchPanelFragment, "PhotoSearchInFlowFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.inf32", "aseapan", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    @Override // X.C0DGM
    public void setInflowCardDetailView(BaseCardDetailView baseCardDetailView) {
        this.baseCardDetailView = baseCardDetailView;
    }

    @Override // X.C0DGM
    public void setIsHasShowInflowSearchPage(boolean z) {
        this.isHasShowInflowSearchPage = z;
    }

    @Override // X.C0DGM
    public void setSearchPanelView(C281040At9 c281040At9) {
        this.searchPanelView = c281040At9;
    }

    @Override // X.C0DGM
    public void setCreateSearchPanelCallBack(Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.createSearchPanelCallBack = function;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12048a);
    }

    private final int getBottomViewContainerHeight(int i) {
        int innerLandingImageSearch = getInnerLandingImageSearch();
        if (innerLandingImageSearch != 1 && innerLandingImageSearch != 3) {
            return getTotalHeight() - i;
        }
        return getTotalHeight();
    }

    @Override // X.C0DGM
    public void onAppbarStateChanged(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InflowSearchNestedScrollView inflowSearchNestedScrollView = this.nestedScrollView;
        if (inflowSearchNestedScrollView != null) {
            inflowSearchNestedScrollView.d = state;
        }
        BottomViewRootView bottomViewRootView = this.bottomViewRootView;
        if (bottomViewRootView != null) {
            bottomViewRootView.j = state;
        }
    }

    @Override // X.C0DGM
    public void onSearchIdReceived(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.searchId = searchId;
        this.isHasShowSearchResultShow = true;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        C0DE8 c0de8 = this.data;
        String searchId2 = getSearchId();
        String str = this.enterMethod;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJJI(context, c0de8, searchId2, str);
    }

    public final void setTopBarAlpha(float f) {
        if (!shouldShowTopBarView()) {
            return;
        }
        FrameLayout frameLayout = this.topBarViewContainer;
        if (frameLayout != null) {
            frameLayout.setAlpha(1.0f);
        }
        C0DJQ c0djq = this.topBar;
        if (c0djq != null) {
            c0djq.setContainerAlpha(1.0f);
        }
    }

    public final void setTopViewAlpha(float f) {
        FrameLayout frameLayout = this.topCardBgContainer;
        if (frameLayout != null) {
            frameLayout.setAlpha(f);
        }
        FrameLayout frameLayout2 = this.topViewContainer;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(f);
        }
        C0DJO c0djo = this.topCard;
        if (c0djo != null) {
            c0djo.setContainerAlpha(f);
        }
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            imageView.setAlpha(f);
        }
    }

    private final void interceptVideoPlay(boolean z) {
        String enterFrom;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        C340300DFp c340300DFp = C340300DFp.LIZIZ;
        ProductFeedViewModel productFeedViewModel = this.viewModel;
        if (productFeedViewModel == null || (anchorV3ParamAl1 = productFeedViewModel.al1()) == null || (logExtraData = anchorV3ParamAl1.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        IECPlayerHostService.DefaultImpls.interceptVideoPlay$default(c340300DFp, z, enterFrom, "InflowSearchPage", getActivity(), true, false, null, 96, null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0DKL
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.pageDismiss(true);
                    return true;
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    public void pageDismiss(boolean z) {
        if (!this.isShow) {
            return;
        }
        this.isShow = false;
        removeSearchPanel();
        interceptVideoPlay(false);
        try {
            InterfaceC341460DKb interfaceC341460DKb = this.pageListener;
            if (interfaceC341460DKb != null) {
                interfaceC341460DKb.LIZJ(z);
            }
            super.dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.inf32", "pagdis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        tryResumeVideo();
    }

    @Override // X.C0DGM
    public void pageShow(FragmentManager manager) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.isShow) {
            return;
        }
        this.isShow = true;
        InterfaceC341460DKb interfaceC341460DKb = this.pageListener;
        if (interfaceC341460DKb != null) {
            interfaceC341460DKb.LIZ();
        }
        try {
            super.show(manager, "");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.inf32", "pags", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            this.isShow = false;
        }
    }

    @Override // X.C0DGM
    public void setInflowHeadImageView(ECDraweeView eCDraweeView) {
        int[] iArr = new int[2];
        if (eCDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(eCDraweeView, iArr);
            this.inflowImageView = eCDraweeView;
            C0DKK.LIZJ = Integer.valueOf(iArr[0]);
            C0DKK.LIZLLL = Integer.valueOf(iArr[1]);
            C0DKK.LJ = Integer.valueOf(eCDraweeView.getWidth());
            C0DKK.LJFF = Integer.valueOf(eCDraweeView.getHeight());
        }
    }

    public final void setIsDisableAction(boolean z) {
        if (z) {
            View view = getView();
            if (view != null) {
                view.setEnabled(false);
            }
            View view2 = getView();
            if (view2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new View.OnTouchListener() { // from class: X.0DKh
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        return true;
                    }
                });
                return;
            }
            return;
        }
        View view3 = getView();
        if (view3 != null) {
            view3.setEnabled(true);
        }
        View view4 = getView();
        if (view4 == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new View.OnTouchListener() { // from class: X.0DKi
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view5, MotionEvent motionEvent) {
                return false;
            }
        });
    }

    public final void playAnimationForBottomViewAndTopViewAlpha(final boolean z) {
        float f;
        FrameLayout frameLayout;
        if (this.isPlayAnimationIng) {
            return;
        }
        if (z && C0DCA.LIZ() && (frameLayout = this.bottomViewContainer) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0DKU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addSearchPanel();
                }
            });
        }
        float bottomViewContainerTranslationY = getBottomViewContainerTranslationY();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowSearchPage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom translationY = ");
        sb.append(bottomViewContainerTranslationY);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        float[] fArr = new float[2];
        if (!z) {
            bottomViewContainerTranslationY = 0.0f;
        }
        fArr[0] = bottomViewContainerTranslationY;
        if (z) {
            f = this.bottomViewDrag * (-1.0f);
        } else {
            f = (this.initBottomViewContainerTranslationY * 1.0f) - this.bottomViewDrag;
        }
        fArr[1] = f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: X.0DJi
            public final /* synthetic */ InflowSearchPage b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f2;
                FrameLayout frameLayout2;
                Object objCreateFailure;
                float fFloatValue;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Object obj = null;
                if ((animatedValue instanceof Float) && (f2 = (Float) animatedValue) != null) {
                    boolean z2 = z;
                    InflowSearchPage inflowSearchPage = this.b;
                    float fFloatValue2 = f2.floatValue();
                    if ((!z2 || !C0DCA.LIZ()) && (frameLayout2 = inflowSearchPage.bottomViewContainer) != null) {
                        frameLayout2.setTranslationY(fFloatValue2);
                    }
                    try {
                        objCreateFailure = Float.valueOf(1 - ((fFloatValue2 + inflowSearchPage.bottomViewDrag) / inflowSearchPage.initBottomViewContainerTranslationY));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.InflowSearchPage$playAnimationForBottomViewAndTopViewAlpha$2$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    Float f3 = (Float) obj;
                    if (f3 != null) {
                        fFloatValue = f3.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    inflowSearchPage.setTopViewAlpha(fFloatValue);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0DJa
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InflowSearchPage inflowSearchPage = this.a;
                inflowSearchPage.isPlayAnimationIng = true;
                inflowSearchPage.setIsDisableAction(true);
                ECDraweeView eCDraweeView = this.a.animationView;
                if (eCDraweeView != null) {
                    eCDraweeView.setVisibility(0);
                }
                final InflowSearchPage inflowSearchPage2 = this.a;
                ECDraweeView eCDraweeView2 = inflowSearchPage2.animationView;
                if (eCDraweeView2 != null) {
                    final boolean z2 = z;
                    TimonTransmit.android_view_View_post(eCDraweeView2, new Runnable() { // from class: X.0DKW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            inflowSearchPage2.playAnimationForImage(z2);
                        }
                    });
                }
                if (z && C0DCA.LIZ()) {
                    ECDraweeView eCDraweeView3 = this.a.animationView;
                    if (eCDraweeView3 != null) {
                        eCDraweeView3.setVisibility(8);
                    }
                    final InflowSearchPage inflowSearchPage3 = this.a;
                    ECDraweeView eCDraweeView4 = inflowSearchPage3.animationView;
                    if (eCDraweeView4 != null) {
                        TimonTransmit.android_view_View_post(eCDraweeView4, new Runnable() { // from class: X.0DKX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                inflowSearchPage3.addSearchPanel();
                            }
                        });
                    }
                    FrameLayout frameLayout2 = this.a.bottomViewContainer;
                    if (frameLayout2 != null) {
                        frameLayout2.setTranslationY(0.0f);
                    }
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                final InflowSearchPage inflowSearchPage;
                ECDraweeView eCDraweeView;
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setIsDisableAction(false);
                if (!z) {
                    this.a.pageDismiss(false);
                } else {
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    Context context = this.a.getContext();
                    C0DE8 c0de8 = this.a.data;
                    feedProductEventTracker.getClass();
                    Single.fromCallable(new ACallableS11S1300000_7(context, c0de8, 2, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                    InterfaceC341460DKb interfaceC341460DKb = this.a.pageListener;
                    if (interfaceC341460DKb != null) {
                        interfaceC341460DKb.LIZIZ();
                    }
                    final BottomViewRootView bottomViewRootView = this.a.bottomViewRootView;
                    if (bottomViewRootView != null && bottomViewRootView.b == null) {
                        bottomViewRootView.b = ViewDragHelper.create(bottomViewRootView, 1.0f, new ViewDragHelper.Callback() { // from class: X.0DLG
                            @Override // androidx.customview.widget.ViewDragHelper.Callback
                            public final int getViewVerticalDragRange(View child) {
                                Intrinsics.checkNotNullParameter(child, "child");
                                return 1;
                            }

                            @Override // androidx.customview.widget.ViewDragHelper.Callback
                            public final boolean tryCaptureView(View child, int i) {
                                Intrinsics.checkNotNullParameter(child, "child");
                                ECLogService.INSTANCE.tag("BottomViewRootView").d("tryCaptureView");
                                ViewDragHelper viewDragHelper = bottomViewRootView.b;
                                if (viewDragHelper == null || viewDragHelper.getViewDragState() != 0 || !Intrinsics.areEqual(child.getTag(), "bottom_view_container")) {
                                    return false;
                                }
                                bottomViewRootView.e = child.getTop();
                                return true;
                            }

                            @Override // androidx.customview.widget.ViewDragHelper.Callback
                            public final int clampViewPositionVertical(View child, int i, int i2) {
                                Intrinsics.checkNotNullParameter(child, "child");
                                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BottomViewRootView");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("clampViewPositionVertical top = ");
                                sb2.append(i);
                                sb2.append(" dy = ");
                                sb2.append(i2);
                                sb2.append(" scrollY = ");
                                sb2.append(bottomViewRootView.f);
                                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                                int i3 = bottomViewRootView.e;
                                if (i < i3) {
                                    return i3;
                                }
                                return i;
                            }

                            @Override // androidx.customview.widget.ViewDragHelper.Callback
                            public final void onViewReleased(View releasedChild, float f2, float f3) {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BottomViewRootView");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onViewReleased yvel = ");
                                sb2.append(f3);
                                sb2.append(" viewDragState = ");
                                ViewDragHelper viewDragHelper = bottomViewRootView.b;
                                if (viewDragHelper != null) {
                                    numValueOf = Integer.valueOf(viewDragHelper.getViewDragState());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                                if (f3 > 0.0f) {
                                    bottomViewRootView.LIZIZ();
                                } else {
                                    ViewDragHelper viewDragHelper2 = bottomViewRootView.b;
                                    if (viewDragHelper2 != null) {
                                        viewDragHelper2.settleCapturedViewAt(releasedChild.getLeft(), bottomViewRootView.e);
                                    }
                                }
                                bottomViewRootView.postInvalidateOnAnimation();
                            }

                            @Override // androidx.customview.widget.ViewDragHelper.Callback
                            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(changedView, "changedView");
                                ECLogService eCLogService = ECLogService.INSTANCE;
                                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("BottomViewRootView");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onViewPositionChanged top = ");
                                sb2.append(i2);
                                sb2.append(" disappearDistance = ");
                                sb2.append(bottomViewRootView.g);
                                sb2.append(" viewDragState = ");
                                ViewDragHelper viewDragHelper = bottomViewRootView.b;
                                if (viewDragHelper != null) {
                                    numValueOf = Integer.valueOf(viewDragHelper.getViewDragState());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                                C0DLH c0dlh = bottomViewRootView.a;
                                if (c0dlh != null) {
                                    c0dlh.LIZ(i2);
                                }
                                ViewDragHelper viewDragHelper2 = bottomViewRootView.b;
                                if (viewDragHelper2 != null && viewDragHelper2.getViewDragState() == 1) {
                                    BottomViewRootView bottomViewRootView2 = bottomViewRootView;
                                    if (i2 >= bottomViewRootView2.e + bottomViewRootView2.g) {
                                        eCLogService.tag("BottomViewRootView").d("STATE_DRAGGING exit");
                                        bottomViewRootView.LIZIZ();
                                        return;
                                    }
                                }
                                ViewDragHelper viewDragHelper3 = bottomViewRootView.b;
                                if (viewDragHelper3 == null || viewDragHelper3.getViewDragState() != 2 || i2 != bottomViewRootView.e + changedView.getHeight()) {
                                    return;
                                }
                                eCLogService.tag("BottomViewRootView").d("STATE_SETTLING exit");
                                bottomViewRootView.LIZIZ();
                            }
                        });
                    }
                    this.a.setTopViewAlpha(1.0f);
                    if (!C0DCA.LIZ() && (eCDraweeView = (inflowSearchPage = this.a).animationView) != null) {
                        TimonTransmit.android_view_View_post(eCDraweeView, new Runnable() { // from class: X.0DKV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                inflowSearchPage.addSearchPanel();
                            }
                        });
                    }
                }
                ECDraweeView eCDraweeView2 = this.a.animationView;
                if (eCDraweeView2 != null) {
                    eCDraweeView2.setVisibility(8);
                }
                this.a.isPlayAnimationIng = false;
            }
        });
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    public final void playBottomBarAnimation(String str) {
        if (!shouldShowBottomBarView()) {
            return;
        }
        if (Intrinsics.areEqual(str, "show")) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C357840Dtj.LIZIZ(114), 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 6));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0DJx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0DJT c0djt = this.a.floatProductView;
                    if (c0djt != null) {
                        c0djt.setContainerAlpha(1.0f);
                    }
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        if (!Intrinsics.areEqual(str, "hide")) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, C357840Dtj.LIZIZ(114));
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS194S0100000_7(this, 7));
        valueAnimatorOfFloat2.start();
    }

    @Override // X.C0DGM
    public void setOffset(float f) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowSearchPage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOffset offsetFraction = ");
        sb.append(f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (f == 0.0f) {
            int[] iArr = new int[2];
            ECDraweeView eCDraweeView = this.inflowImageView;
            if (eCDraweeView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(eCDraweeView, iArr);
                C0DKK.LIZ = Integer.valueOf(iArr[0]);
                C0DKK.LIZIZ = Integer.valueOf(iArr[1]);
            }
        }
        this.inflowOffset = Float.valueOf(f);
    }

    private final void initView(View view) {
        this.pageContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ozw);
        this.nestedScrollView = (InflowSearchNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r3h);
        this.topCardBgContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xi_res_0x7f0aaf2c);
        this.topCardBgOne = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xj_res_0x7f0aaf2d);
        this.topCardBgTwo = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xk_res_0x7f0aaf2e);
        this.topBarViewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0w3_res_0x7f0aaf17);
        this.bottomBarViewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5i);
        this.topViewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8x);
        this.bottomViewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8u);
        this.bottomViewRootView = (BottomViewRootView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b___res_0x7f0a131f);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        this.closeBtn = imageView;
        if (imageView != null) {
            C321390Cc2.LIZIZ(imageView, null, null, new ALambdaS891S0100000_7(this, 345));
        }
        this.animationViewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax8);
        this.animationView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._05_res_0x7f0a0490);
        resetView();
        initAnimationView();
        initNestedScrollView();
        initBackgroundView();
        initBarView();
        initTopViewContainer();
        this.topViewAndTopCardBgDiffHeight = getTopCardBgSize() - this.topViewHeight;
        initBottomViewRootView();
        initBottomViewContainer();
        playAnimationForBottomViewAndTopViewAlpha(true);
    }

    public final int getFullBackgroundRes(float f) {
        int iLJIIL = C0DCA.LJIIL();
        if (iLJIIL != 1) {
            if (iLJIIL != 2) {
                return R.drawable.__res_0x7f081a19;
            }
            double d = f;
            if (1.0d <= d && d <= 90.0d) {
                return R.drawable.__res_0x7f081a1e;
            }
            if (91.0d <= d && d <= 180.0d) {
                return R.drawable.__res_0x7f081a22;
            }
            if (181.0d <= d && d <= 270.0d) {
                return R.drawable.__res_0x7f081a1c;
            }
            if (271.0d <= d && d <= 360.0d) {
                return R.drawable.__res_0x7f081a20;
            }
            return R.drawable.__res_0x7f081a1a;
        }
        double d2 = f;
        if (1.0d <= d2 && d2 <= 90.0d) {
            return R.drawable.__res_0x7f081a1d;
        }
        if (91.0d <= d2 && d2 <= 180.0d) {
            return R.drawable.__res_0x7f081a21;
        }
        if (181.0d <= d2 && d2 <= 270.0d) {
            return R.drawable.__res_0x7f081a1b;
        }
        if (271.0d > d2 || d2 > 360.0d) {
            return R.drawable.__res_0x7f081a19;
        }
        return R.drawable.__res_0x7f081a1f;
    }

    public final void playAnimationForImage(boolean z) {
        FrameLayout frameLayout;
        FrameLayout.LayoutParams layoutParams;
        boolean z2;
        int iLIZIZ;
        int iLIZIZ2;
        FrameLayout.LayoutParams layoutParams2;
        ECDraweeView eCDraweeView = this.animationView;
        if (eCDraweeView == null || (frameLayout = this.animationViewContainer) == null) {
            return;
        }
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(200L);
        autoTransition.addTarget((View) eCDraweeView);
        Integer numValueOf = null;
        if (z) {
            int innerLandingImageSearch = getInnerLandingImageSearch();
            if (innerLandingImageSearch != 1 && innerLandingImageSearch != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            float f = 8.0f;
            if (z2) {
                iLIZIZ = C357840Dtj.LIZIZ(98);
                numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(24));
                iLIZIZ2 = C357840Dtj.LIZIZ(96);
            } else {
                int iLJIIL = C0DCA.LJIIL();
                if (iLJIIL != 1) {
                    if (iLJIIL != 2) {
                        iLIZIZ = C357840Dtj.LIZIZ(57);
                        iLIZIZ2 = C357840Dtj.LIZIZ(117);
                    } else {
                        iLIZIZ = C357840Dtj.LIZIZ(87);
                        numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(32));
                        iLIZIZ2 = C357840Dtj.LIZIZ(122);
                        f = 16.0f;
                    }
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(87);
                    iLIZIZ2 = C357840Dtj.LIZIZ(122);
                    f = 16.0f;
                }
            }
            TransitionManager.beginDelayedTransition(frameLayout, autoTransition);
            ViewGroup.LayoutParams layoutParams3 = eCDraweeView.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.width = iLIZIZ2;
                layoutParams2.height = iLIZIZ2;
                if (numValueOf != null) {
                    layoutParams2.setMargins(numValueOf.intValue(), iLIZIZ, 0, 0);
                } else {
                    layoutParams2.setMargins(0, iLIZIZ, 0, 0);
                    layoutParams2.gravity = 1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
            }
            C337470D4s.LJI(eCDraweeView, true, f, f, f, f);
            eCDraweeView.animate().translationX(0.0f).translationY(0.0f).setDuration(200L);
            return;
        }
        Integer num = C0DKK.LJ;
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        Integer num2 = C0DKK.LJ;
        if (num2 == null) {
            return;
        }
        int iIntValue2 = num2.intValue();
        Integer num3 = C0DKK.LIZ;
        if (num3 == null) {
            return;
        }
        float fIntValue = num3.intValue();
        Integer num4 = C0DKK.LIZIZ;
        if (num4 == null) {
            return;
        }
        float fIntValue2 = num4.intValue();
        TransitionManager.beginDelayedTransition(frameLayout, autoTransition);
        ViewGroup.LayoutParams layoutParams4 = eCDraweeView.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.width = iIntValue;
            layoutParams.height = iIntValue2;
            layoutParams.setMargins(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
        }
        C337470D4s.LJI(eCDraweeView, true, 16.0f, 16.0f, 0.0f, 0.0f);
        eCDraweeView.animate().translationX(fIntValue).translationY(fIntValue2).setDuration(200L);
    }

    public final void bind(ProductFeedViewModel productFeedViewModel, InterfaceC341460DKb interfaceC341460DKb) {
        C0DE8 c0de8;
        if (productFeedViewModel != null) {
            c0de8 = productFeedViewModel.d;
        } else {
            c0de8 = null;
        }
        this.data = c0de8;
        this.viewModel = productFeedViewModel;
        this.pageListener = interfaceC341460DKb;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // X.C0DGM
    public void setNestedPanelScroll(int i, boolean z) {
        InflowSearchNestedScrollView inflowSearchNestedScrollView = this.nestedScrollView;
        if (inflowSearchNestedScrollView != null) {
            inflowSearchNestedScrollView.c = z;
        }
        BottomViewRootView bottomViewRootView = this.bottomViewRootView;
        if (bottomViewRootView != null) {
            bottomViewRootView.LIZJ(i, z);
        }
    }

    @Override // X.C0DGM
    public void setSearchPanelScroll(int i, boolean z) {
        InflowSearchNestedScrollView inflowSearchNestedScrollView = this.nestedScrollView;
        if (inflowSearchNestedScrollView != null) {
            inflowSearchNestedScrollView.c = z;
        }
        BottomViewRootView bottomViewRootView = this.bottomViewRootView;
        if (bottomViewRootView != null) {
            bottomViewRootView.LIZJ(i, z);
        }
    }

    private final C0DJO getTopProductCard(final Context context, TopViewType topViewType) {
        int i = C341350DJq.LIZ[topViewType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                int iLJIIL = C0DCA.LJIIL();
                if (iLJIIL != 1) {
                    if (iLJIIL != 2) {
                        C0DJO c0djo = new C0DJO(context) { // from class: X.0DJR
                            public final TextView n;

                            @Override // X.C0DJO
                            public int getLayout() {
                                return R.layout.__res_0x7f0d1d3f;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, 0);
                                Intrinsics.checkNotNullParameter(context, "context");
                                setInflowMainCardLocationType(InflowMainCardLocationType.FULL_TOP_BIG.getType());
                                this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lti);
                            }

                            @Override // X.C0DJO, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.TopBigProductView", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_TopBigProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
                            @Override // X.C0DJO
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(X.C0DE8 r8, X.C340760DHj r9, java.util.Map r10) {
                                /*
                                    r7 = this;
                                    java.lang.String r0 = "logExtra"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                    com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView r2 = r7.getInflowSearchProductSellingPoint()
                                    if (r2 == 0) goto L21
                                    android.content.Context r0 = r2.getContext()
                                    int r1 = com.bytedance.android.ec.core.utils.ScreenUtils.getScreenWidth(r0)
                                    r0 = 44
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    int r0 = X.C357840Dtj.LIZIZ(r0)
                                    int r1 = r1 - r0
                                    r2.setViewMaxWidth(r1)
                                L21:
                                    com.bytedance.android.shopping.feed.widget.inflowcardtitle.InFlowCardTitleView r1 = r7.getInflowSearchProductTitle()
                                    if (r1 == 0) goto L32
                                    r0 = 2131102477(0x7f060b0d, float:1.7817393E38)
                                    r1.setTitleTextColor(r0)
                                    r0 = 1097859072(0x41700000, float:15.0)
                                    r1.setTitleTextSize(r0)
                                L32:
                                    super.LIZ(r8, r9, r10)
                                    X.0DE8 r0 = r7.getData()
                                    r1 = 0
                                    if (r0 == 0) goto Lba
                                    com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r0.LJFF()
                                    if (r0 == 0) goto Lba
                                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r2 = r0.getPromotionInfo()
                                    if (r2 == 0) goto Lba
                                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r2.getBaseInfo()
                                    if (r0 == 0) goto L52
                                    com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct r1 = r0.getSalesInfo()
                                L52:
                                    r6 = 0
                                    if (r1 == 0) goto L73
                                    java.lang.String r1 = r1.getText()
                                    if (r1 == 0) goto L73
                                    boolean r0 = X.C337620D5h.LIZJ(r1)
                                    if (r0 == 0) goto L73
                                    android.widget.TextView r0 = r7.n
                                    if (r0 == 0) goto L68
                                    r0.setText(r1)
                                L68:
                                    android.widget.TextView r0 = r7.n
                                    if (r0 == 0) goto L73
                                    r0.setVisibility(r6)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    if (r0 != 0) goto Lc3
                                L73:
                                    if (r2 == 0) goto Lba
                                    com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r2.getBaseInfo()
                                    if (r0 == 0) goto Lba
                                    java.lang.Long r5 = r0.getSales()
                                    if (r5 == 0) goto Lba
                                    long r3 = r5.longValue()
                                    r1 = 0
                                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                    r1 = 1
                                    if (r0 <= 0) goto Lba
                                    long r4 = r5.longValue()
                                    android.widget.TextView r3 = r7.n
                                    if (r3 == 0) goto Laf
                                    android.content.Context r2 = r7.getContext()
                                    java.lang.String r0 = "getContext(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                    java.lang.Object[] r1 = new java.lang.Object[r1]
                                    java.lang.String r0 = X.C345000DXr.LIZ(r4)
                                    r1[r6] = r0
                                    r0 = 2131854058(0x7f1182ea, float:1.934178E38)
                                    java.lang.String r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r2, r0, r1)
                                    r3.setText(r0)
                                Laf:
                                    android.widget.TextView r0 = r7.n
                                    if (r0 == 0) goto Lba
                                    r0.setVisibility(r6)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    if (r0 != 0) goto Lc3
                                Lba:
                                    android.widget.TextView r1 = r7.n
                                    if (r1 == 0) goto Lc3
                                    r0 = 8
                                    r1.setVisibility(r0)
                                Lc3:
                                    com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView r3 = r7.getInflowSearchBuyBtn()
                                    if (r3 == 0) goto L111
                                    r0 = 6
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    int r0 = X.C357840Dtj.LIZIZ(r0)
                                    float r0 = (float) r0
                                    r3.setRadius(r0)
                                    r0 = 1094713344(0x41400000, float:12.0)
                                    r3.setBuyButtonTextSize(r0)
                                    r2 = 12
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                                    int r1 = X.C357840Dtj.LIZIZ(r0)
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                                    int r0 = X.C357840Dtj.LIZIZ(r0)
                                    r3.LIZJ(r1, r0)
                                    android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
                                    if (r1 == 0) goto L111
                                    r0 = 143(0x8f, float:2.0E-43)
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    int r0 = X.C357840Dtj.LIZIZ(r0)
                                    r1.width = r0
                                    r0 = 32
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    int r0 = X.C357840Dtj.LIZIZ(r0)
                                    r1.height = r0
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r1)
                                L111:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0DJR.LIZ(X.0DE8, X.0DHj, java.util.Map):void");
                            }
                        };
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.setMargins(0, C357840Dtj.LIZIZ(57), 0, C357840Dtj.LIZIZ(20));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0djo, layoutParams);
                        c0djo.LIZ(this.data, getTopViewListener(), getLogExtra());
                        return c0djo;
                    }
                    TopBigProductViewV3 topBigProductViewV3 = new TopBigProductViewV3(context);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.setMargins(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(98), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBigProductViewV3, layoutParams2);
                    topBigProductViewV3.LIZ(this.data, getTopViewListener(), getLogExtra());
                    return topBigProductViewV3;
                }
                C0DJO c0djo2 = new C0DJO(context) { // from class: X.0DJP
                    public final TextView n;

                    @Override // X.C0DJO
                    public int getLayout() {
                        return R.layout.__res_0x7f0d1d40;
                    }

                    @Override // X.C0DJO
                    public final void LIZJ() {
                        Promotion promotionLJFF;
                        PromotionProductStruct promotionInfo;
                        InFlowSellingPointAreaView inflowSearchProductSellingPoint;
                        C0DE8 data = getData();
                        if (data != null && (promotionLJFF = data.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (inflowSearchProductSellingPoint = getInflowSearchProductSellingPoint()) != null) {
                            inflowSearchProductSellingPoint.setContentColor(R.color.__res_0x7f060b01);
                            inflowSearchProductSellingPoint.setSellTextSize(13.0f);
                            inflowSearchProductSellingPoint.setSellTextStyle(400);
                            inflowSearchProductSellingPoint.setLogisticsTextViewBold(false);
                            inflowSearchProductSellingPoint.LIZ(data, promotionInfo, getAnchorV3Param());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        setInflowMainCardLocationType(InflowMainCardLocationType.FULL_TOP_BIG.getType());
                        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lti);
                    }

                    @Override // X.C0DJO, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.TopBigProductViewV2", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_TopBigProductViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
                    @Override // X.C0DJO
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C0DE8 r12, X.C340760DHj r13, java.util.Map r14) {
                        /*
                            Method dump skipped, instructions count: 304
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0DJP.LIZ(X.0DE8, X.0DHj, java.util.Map):void");
                    }
                };
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams3.setMargins(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(87), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0djo2, layoutParams3);
                c0djo2.LIZ(this.data, getTopViewListener(), getLogExtra());
                return c0djo2;
            }
            throw new NoWhenBranchMatchedException();
        }
        C0DJO c0djo3 = new C0DJO(context) { // from class: X.0DJZ
            @Override // X.C0DJO
            public int getLayout() {
                return R.layout.__res_0x7f0d1d42;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                setInflowMainCardLocationType(InflowMainCardLocationType.FULL_TOP_SMALL.getType());
            }

            @Override // X.C0DJO, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.TopSmallProductView", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_TopSmallProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C0DJO
            public final void LIZ(C0DE8 c0de8, C340760DHj c340760DHj, Map logExtra) {
                Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                InFlowSellingPointAreaView inflowSearchProductSellingPoint = getInflowSearchProductSellingPoint();
                if (inflowSearchProductSellingPoint != null) {
                    inflowSearchProductSellingPoint.setViewMaxWidth(ScreenUtils.getScreenWidth(inflowSearchProductSellingPoint.getContext()) - C357840Dtj.LIZIZ(156));
                }
                InFlowCardTitleView inflowSearchProductTitle = getInflowSearchProductTitle();
                if (inflowSearchProductTitle != null) {
                    inflowSearchProductTitle.setTitleTextColor(R.color.__res_0x7f060b0e);
                    inflowSearchProductTitle.setTitleTextSize(14.0f);
                }
                super.LIZ(c0de8, c340760DHj, logExtra);
                InflowFeedBottomBarView inflowSearchBuyBtn = getInflowSearchBuyBtn();
                if (inflowSearchBuyBtn != null) {
                    inflowSearchBuyBtn.setRadius(C357840Dtj.LIZIZ(100));
                    inflowSearchBuyBtn.setBuyButtonTextSize(11.0f);
                    inflowSearchBuyBtn.LIZJ(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                    ViewGroup.LayoutParams layoutParams4 = inflowSearchBuyBtn.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = C357840Dtj.LIZIZ(64);
                        layoutParams4.height = C357840Dtj.LIZIZ(26);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(inflowSearchBuyBtn, layoutParams4);
                    }
                }
            }
        };
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(86), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0djo3, layoutParams4);
        c0djo3.LIZ(this.data, getTopViewListener(), getLogExtra());
        return c0djo3;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d3d, viewGroup, false);
    }
}
