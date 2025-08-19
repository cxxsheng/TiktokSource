package com.bytedance.android.shopping.feed.fragment;

import X.AbstractC339970DEi;
import X.AbstractViewOnClickListenerC324150CgU;
import X.C0D25;
import X.C0D2W;
import X.C0D6X;
import X.C0D8U;
import X.C0D93;
import X.C0DAC;
import X.C0DAJ;
import X.C0DAK;
import X.C0DBH;
import X.C0DC7;
import X.C0DCA;
import X.C0DCR;
import X.C0DE8;
import X.C0DF2;
import X.C0DF8;
import X.C0DFC;
import X.C0DFD;
import X.C0DFE;
import X.C0DFG;
import X.C0DG2;
import X.C0DGS;
import X.C0DI4;
import X.C0DJI;
import X.C0DOJ;
import X.C0DOR;
import X.C0E5M;
import X.C2186791AbS;
import X.C281040At9;
import X.C333640Cvn;
import X.C337470D4s;
import X.C337620D5h;
import X.C338390D8g;
import X.C338570D8y;
import X.C338620D9d;
import X.C338740D9p;
import X.C340180DFd;
import X.C340230DFi;
import X.C340250DFk;
import X.C340260DFl;
import X.C340300DFp;
import X.C341720DLb;
import X.C342540DOf;
import X.C357840Dtj;
import X.InterfaceC2149008Nh;
import X.InterfaceC338530D8u;
import X.InterfaceC340530DGm;
import X.InterfaceC340540DGn;
import X.InterfaceC341460DKb;
import Y.AConsumerS95S0100000_7;
import Y.AObjectS147S0100000_7;
import Y.ATListenerS617S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.common.api.IECInflowService;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitBanner;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitSchema;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitToast;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.innerflow.di.IProductFlowCallback;
import com.bytedance.android.ec.innerflow.di.InnerFlowClose;
import com.bytedance.android.ec.innerflow.di.InnerFlowEvent;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.CouponUrgeInfo;
import com.bytedance.android.ec.model.response.anchorv3.InnerFlowCouponExtra;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.PageDestroyTypeEvent;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.SearchDataCenter;
import com.bytedance.android.shopping.feed.activity.FullProductFlowActivity;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.CustomNestedRollingChildBehavior;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import com.bytedance.android.shopping.feed.model.FullProductFlowConfig;
import com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage;
import com.bytedance.android.shopping.feed.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.android.shopping.feed.repository.api.InnerProductScene;
import com.bytedance.android.shopping.feed.view.CouponView;
import com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.inflow.view.TopRoundRelativeLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class VideoProductFeedFragment extends VideoZoomableToggleBottomSheetFragment implements C0D8U, IECInflowService, IProductFlowCallback {
    public static final C338570D8y Companion = new C338570D8y();
    public final int SCREEN_HEIGHT;
    public AnchorV3Param anchorV3Params;
    public C0D6X awemeFeedVideoController;
    public CouponView bottomCouponView;
    public C0DOR cardListFragment;
    public ProductFeedContentFragment contentFragment;
    public View contentFragmentContainer;
    public boolean dismissing;
    public ViewGroup dragGestureGuideLayout;
    public Fragment fullFragment;
    public boolean gcOnSwipe;
    public InnerFlowPageStyleDTO innerFlowPageStyleDTO;
    public boolean isExpanded;
    public boolean isFeedTabPause;
    public boolean isFirstResume;
    public boolean isShowInflowCardPage;
    public float lastOffsetFactor;
    public boolean mIsVideoOriginalPlaying;
    public int peekHeight;
    public C0DBH preloadDataCenter;
    public SearchDataCenter searchDataCenter;
    public boolean shouldStopVideoWhenNotExpend;
    public View strengthenCardSegmentationBgHalf;
    public int strengthenCardSegmentationBgHalfMarginTop;
    public int strengthenCardSegmentationBgHalfSheetDownY;
    public FrameLayout topBarViewContainer;
    public final C0DGS topBarViewManager;
    public View transitionDialogBg;

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0d77;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d78;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/feed/fragment/VideoProductFeedFragment";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoProductFeedFragment";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public String getTAG() {
        return "video_product_flow";
    }

    public final AnchorV3Param getAnchorV3Params() {
        return this.anchorV3Params;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    private final void recoverAudio() {
        C340300DFp.LIZIZ.recoverAudio();
    }

    private final void recoverVideo() {
        C340300DFp.LIZIZ.recoverVideo();
    }

    private final void pauseVideoPlaying() {
        if (getVideoPlayController() != null) {
            IVideoPlayController videoPlayController = getVideoPlayController();
            if (videoPlayController != null) {
                videoPlayController.pausePlay();
                return;
            }
            return;
        }
        C340300DFp.LIZIZ.pauseVideoPlaying(getView());
    }

    private final void recordVideoPlayRelativeInfo() {
        boolean zIsPlaying;
        IVideoPlayController videoPlayController = getVideoPlayController();
        if (videoPlayController != null) {
            zIsPlaying = videoPlayController.isPlaying();
        } else {
            zIsPlaying = C340300DFp.LIZIZ.isPlaying();
        }
        this.mIsVideoOriginalPlaying = zIsPlaying;
    }

    @Override // com.bytedance.android.ec.common.api.IECInflowService
    public String getScreenshotSearchSchema() {
        AnchorV3Param anchorV3Param;
        PromotionProductStruct currentPromotion;
        PromotionProductExtraStruct extraInfo;
        if (!this.isExpanded || (anchorV3Param = this.anchorV3Params) == null || (currentPromotion = anchorV3Param.getCurrentPromotion()) == null || (extraInfo = currentPromotion.getExtraInfo()) == null) {
            return null;
        }
        return extraInfo.getScreenshotSearchSchema();
    }

    public final void resumeVideoPlaying() {
        if (getVideoPlayController() != null) {
            IVideoPlayController videoPlayController = getVideoPlayController();
            if (videoPlayController != null) {
                videoPlayController.resumePlay();
                return;
            }
            return;
        }
        recoverAudio();
        recoverVideo();
    }

    public VideoProductFeedFragment() {
        int screenHeight = ScreenUtils.getScreenHeight(getContext());
        this.SCREEN_HEIGHT = screenHeight;
        int preferred_dialog_height = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
        this.peekHeight = preferred_dialog_height;
        this.strengthenCardSegmentationBgHalfMarginTop = (screenHeight - preferred_dialog_height) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.isFirstResume = true;
        this.gcOnSwipe = true;
        this.topBarViewManager = new C0DGS();
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ILiveCommerceService iLiveCommerceService;
        super.onDestroy();
        if (C0DCA.LJIJJLI() == 0 && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null) {
            iLiveCommerceService.resumeReplayVideo();
        }
        C338390D8g c338390D8g = C338390D8g.LIZ;
        Iterator<Function1<String, Unit>> it = C338390D8g.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().invoke(null);
        }
        EventBusWrapper.post(PageDestroyTypeEvent.PRODUCT_INNER);
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ECLogService.INSTANCE.tag("lgz_log_debug").d("VideoProductFeedFragment onPause");
        if (C0DCA.LJIJJLI() == 0 && !this.mIsVideoOriginalPlaying && !this.dismissing) {
            C340300DFp.LIZIZ.interruptResumePlayerOnResume(true, getContext());
        }
        IVideoPlayController videoPlayController = getVideoPlayController();
        if (videoPlayController != null) {
            videoPlayController.pausePlay();
        }
    }

    private final void createRedPacketView() {
        Object value;
        Object value2;
        final ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "VideoProductFeedFragment_createRedPacketView_mHandler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0DLe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup;
                    Window window;
                    if (C341760DLf.LIZ != null) {
                        Dialog dialog = this.getDialog();
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                            ProductFeedContentFragment productFeedContentFragment2 = productFeedContentFragment;
                            VideoProductFeedFragment videoProductFeedFragment = this;
                            Context context = viewGroup.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C341900DLt c341900DLt = new C341900DLt(context);
                            productFeedContentFragment2.y = c341900DLt;
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.setMargins(0, (videoProductFeedFragment.SCREEN_HEIGHT * 3) / 4, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            layoutParams.gravity = viewGroup.getBottom();
                            viewGroup.addView(c341900DLt, layoutParams);
                            c341900DLt.LIZ(C341760DLf.LIZ, C341760DLf.LIZIZ, C341760DLf.LIZJ, C341760DLf.LIZLLL, C341760DLf.LJ, C341760DLf.LJFF);
                        }
                    }
                }
            }, 1000L);
            Object hostSettings = Boolean.TRUE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_inflow_benefit_banner", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("iesec_inflow_benefit_banner", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_inflow_benefit_banner", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (((Boolean) hostSettings).booleanValue()) {
                C0DOJ c0doj = new C0DOJ() { // from class: X.0DLY
                    @Override // X.C0DOJ
                    public final void LIZ(C341720DLb benefitData) {
                        String availableAmount;
                        String tip;
                        ECUrlModel icon;
                        String benefitType;
                        String text;
                        Map<String, String> trackParams;
                        String schema;
                        String halfScreenSchema;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        ViewGroup viewGroup;
                        boolean z;
                        Window window;
                        AnchorBenefitSchema benefitSchema;
                        AnchorBenefitSchema benefitSchema2;
                        AnchorBenefitToast clickToast;
                        AnchorBenefitToast clickToast2;
                        String schema2;
                        String halfScreenSchema2;
                        AnchorBenefitSchema benefitSchema3;
                        AnchorBenefitSchema benefitSchema4;
                        Intrinsics.checkNotNullParameter(benefitData, "benefitData");
                        String videoId = null;
                        if (C0DCA.LJIJI()) {
                            ProductFeedContentFragment productFeedContentFragment2 = productFeedContentFragment;
                            AnchorBenefitBanner anchorBenefitBanner = benefitData.LIZIZ;
                            if (anchorBenefitBanner != null && (benefitSchema4 = anchorBenefitBanner.getBenefitSchema()) != null) {
                                schema2 = benefitSchema4.getSchema();
                            } else {
                                schema2 = null;
                            }
                            AnchorBenefitBanner anchorBenefitBanner2 = benefitData.LIZIZ;
                            if (anchorBenefitBanner2 != null && (benefitSchema3 = anchorBenefitBanner2.getBenefitSchema()) != null) {
                                halfScreenSchema2 = benefitSchema3.getHalfScreenSchema();
                            } else {
                                halfScreenSchema2 = null;
                            }
                            if (productFeedContentFragment2.S) {
                                if (schema2 != null) {
                                    productFeedContentFragment2.xV().f7124Y = schema2;
                                }
                                if (halfScreenSchema2 != null) {
                                    productFeedContentFragment2.xV().Z = halfScreenSchema2;
                                }
                            } else {
                                if (schema2 != null) {
                                    productFeedContentFragment2.Q = schema2;
                                }
                                productFeedContentFragment2.R = halfScreenSchema2;
                            }
                        }
                        AnchorBenefitBanner anchorBenefitBanner3 = benefitData.LIZIZ;
                        if (anchorBenefitBanner3 != null) {
                            long serverTime = anchorBenefitBanner3.getServerTime();
                            AnchorBenefitBanner anchorBenefitBanner4 = benefitData.LIZIZ;
                            if (anchorBenefitBanner4 != null) {
                                long earliestAvailableExpiredTime = anchorBenefitBanner4.getEarliestAvailableExpiredTime();
                                AnchorBenefitBanner anchorBenefitBanner5 = benefitData.LIZIZ;
                                if (anchorBenefitBanner5 != null && (availableAmount = anchorBenefitBanner5.getAvailableAmount()) != null && availableAmount.length() != 0 && serverTime > 0 && earliestAvailableExpiredTime > 0) {
                                    AnchorBenefitBanner anchorBenefitBanner6 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner6 != null && (clickToast2 = anchorBenefitBanner6.getClickToast()) != null) {
                                        tip = clickToast2.getTip();
                                    } else {
                                        tip = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner7 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner7 != null && (clickToast = anchorBenefitBanner7.getClickToast()) != null) {
                                        icon = clickToast.getIcon();
                                    } else {
                                        icon = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner8 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner8 != null) {
                                        benefitType = anchorBenefitBanner8.getBenefitType();
                                    } else {
                                        benefitType = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner9 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner9 != null) {
                                        text = anchorBenefitBanner9.getText();
                                    } else {
                                        text = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner10 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner10 != null) {
                                        trackParams = anchorBenefitBanner10.getTrackParams();
                                    } else {
                                        trackParams = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner11 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner11 != null && (benefitSchema2 = anchorBenefitBanner11.getBenefitSchema()) != null) {
                                        schema = benefitSchema2.getSchema();
                                    } else {
                                        schema = null;
                                    }
                                    AnchorBenefitBanner anchorBenefitBanner12 = benefitData.LIZIZ;
                                    if (anchorBenefitBanner12 != null && (benefitSchema = anchorBenefitBanner12.getBenefitSchema()) != null) {
                                        halfScreenSchema = benefitSchema.getHalfScreenSchema();
                                    } else {
                                        halfScreenSchema = null;
                                    }
                                    C341710DLa c341710DLa = new C341710DLa(availableAmount, earliestAvailableExpiredTime, serverTime, tip, icon, benefitType, text, trackParams, schema, halfScreenSchema);
                                    VideoProductFeedFragment videoProductFeedFragment = this;
                                    ProductFeedContentFragment productFeedContentFragment3 = productFeedContentFragment;
                                    Dialog dialog = videoProductFeedFragment.getDialog();
                                    if (dialog != null && (window = dialog.getWindow()) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                                    }
                                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                                        if (c341710DLa.LIZIZ - c341710DLa.LIZJ <= 86400) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        Context context = viewGroup.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        C341890DLs c341890DLs = new C341890DLs(context, viewGroup, z);
                                        productFeedContentFragment3.y = c341890DLs;
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                        if (C0DAC.LIZ(videoProductFeedFragment.anchorV3Params)) {
                                            layoutParams.setMargins(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 85, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                            layoutParams.gravity = 83;
                                        } else {
                                            layoutParams.setMargins(0, (SharedUtils.Companion.getSCREEN_HEIGHT() * 3) / 4, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        }
                                        viewGroup.addView(c341890DLs, layoutParams);
                                        AnchorV3Param anchorV3Param = videoProductFeedFragment.anchorV3Params;
                                        if (anchorV3Param != null) {
                                            videoId = anchorV3Param.getVideoId();
                                        }
                                        c341890DLs.LIZ(c341710DLa, videoId, videoProductFeedFragment.contentFragment);
                                    }
                                }
                            }
                        }
                    }
                };
                C341720DLb c341720DLb = C342540DOf.LIZJ;
                if (c341720DLb != null) {
                    c0doj.LIZ(c341720DLb);
                } else {
                    C342540DOf.LIZLLL = c0doj;
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onResume() {
        View view;
        ILiveCommerceService iLiveCommerceService;
        super.onResume();
        ECLogService.INSTANCE.tag("lgz_log_debug").d("VideoProductFeedFragment onResume");
        if (C0DCA.LJIJJLI() == 0) {
            if (this.isExpanded || this.shouldStopVideoWhenNotExpend) {
                pauseVideoPlaying();
            }
            if (this.isFirstResume) {
                recordVideoPlayRelativeInfo();
                this.isFirstResume = false;
            }
            if ((this.isExpanded || this.shouldStopVideoWhenNotExpend) && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null) {
                iLiveCommerceService.pauseReplayVideo();
            }
        }
        if (!this.mIsVideoOriginalPlaying) {
            interceptVideoPlay(true);
        }
        if (getVideoPlayController() != null && this.mIsVideoOriginalPlaying && !this.isFirstResume && !this.isExpanded && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0DG3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.resumeVideoPlaying();
                }
            });
        }
    }

    private final void initView() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        CouponView couponView;
        PageStyle pageStyle;
        Integer bgHighLight;
        Dialog dialog = getDialog();
        FrameLayout frameLayout = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.us4);
        } else {
            viewFindViewById = null;
        }
        this.transitionDialogBg = viewFindViewById;
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            viewFindViewById2 = dialog2.findViewById(R.id.utl);
        } else {
            viewFindViewById2 = null;
        }
        this.strengthenCardSegmentationBgHalf = viewFindViewById2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = this.innerFlowPageStyleDTO;
        if (innerFlowPageStyleDTO != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (bgHighLight = pageStyle.getBgHighLight()) != null && bgHighLight.intValue() == 1) {
            View view = this.transitionDialogBg;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.strengthenCardSegmentationBgHalf;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.strengthenCardSegmentationBgHalf;
            if (view3 != null) {
                view3.setTranslationY(this.strengthenCardSegmentationBgHalfMarginTop);
            }
            this.strengthenCardSegmentationBgHalfSheetDownY = getPeekHeight();
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            viewFindViewById3 = dialog3.findViewById(R.id.usy);
        } else {
            viewFindViewById3 = null;
        }
        this.contentFragmentContainer = viewFindViewById3;
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            couponView = (CouponView) dialog4.findViewById(R.id.uss);
        } else {
            couponView = null;
        }
        this.bottomCouponView = couponView;
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            frameLayout = (FrameLayout) dialog5.findViewById(R.id.i8o);
        }
        this.topBarViewContainer = frameLayout;
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null) {
            bindTopView(anchorV3Param);
        }
    }

    private final void tryOpenInflowCardPage() {
        BaseCardDetailView baseCardDetailView;
        AbstractC339970DEi cardHeaderView;
        C0DE8 c0de8;
        CustomNestedRollingChildBehavior customNestedRollingChildBehavior;
        C0DJI c0dji;
        BaseCardDetailView baseCardDetailView2;
        AbstractC339970DEi cardHeaderView2;
        ProductFeedViewModel productFeedViewModelXV;
        if (C0DAC.LIZ(this.anchorV3Params) && !this.isShowInflowCardPage && isAdded() && !isDetached() && getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && activity2.isDestroyed()) {
                return;
            }
            this.isShowInflowCardPage = true;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            C0DOR c0dor = this.cardListFragment;
            ECDraweeView selectImageView = null;
            if (c0dor == null) {
                C0DOR c0dor2 = new C0DOR();
                ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
                if (productFeedContentFragment != null && (productFeedViewModelXV = productFeedContentFragment.xV()) != null) {
                    c0de8 = productFeedViewModelXV.d;
                } else {
                    c0de8 = null;
                }
                c0dor2.f = c0de8;
                c0dor2.s = this.anchorV3Params;
                c0dor2.l = this;
                BottomSheetBehavior<View> behavior = getBehavior();
                if (behavior instanceof CustomNestedRollingChildBehavior) {
                    customNestedRollingChildBehavior = (CustomNestedRollingChildBehavior) behavior;
                } else {
                    customNestedRollingChildBehavior = null;
                }
                c0dor2.j = customNestedRollingChildBehavior;
                ProductFeedContentFragment productFeedContentFragment2 = this.contentFragment;
                if (productFeedContentFragment2 != null) {
                    c0dji = productFeedContentFragment2.y;
                } else {
                    c0dji = null;
                }
                c0dor2.o = c0dji;
                if (productFeedContentFragment2 != null && (baseCardDetailView2 = productFeedContentFragment2.l) != null && (cardHeaderView2 = baseCardDetailView2.getCardHeaderView()) != null) {
                    selectImageView = cardHeaderView2.getSelectImageView();
                }
                c0dor2.setInflowHeadImageView(selectImageView);
                fragmentTransactionBeginTransaction.add(R.id.lsp, c0dor2, "inflow_card_list");
                safeCommit(fragmentTransactionBeginTransaction);
                this.cardListFragment = c0dor2;
                return;
            }
            ProductFeedContentFragment productFeedContentFragment3 = this.contentFragment;
            if (productFeedContentFragment3 != null && (baseCardDetailView = productFeedContentFragment3.l) != null && (cardHeaderView = baseCardDetailView.getCardHeaderView()) != null) {
                selectImageView = cardHeaderView.getSelectImageView();
            }
            c0dor.setInflowHeadImageView(selectImageView);
            fragmentTransactionBeginTransaction.show(c0dor);
            safeCommit(fragmentTransactionBeginTransaction);
        }
    }

    public final void showProductFeedDragGestureGuidIfNeed() {
        final ViewGroup viewGroup;
        Window window;
        C0DI4.LIZ.getClass();
        ECSPService eCSPService = ECSPService.INSTANCE;
        int i = eCSPService.getInt("product_feed_drag_gesture_shown_times", 0);
        if (i >= 3) {
            return;
        }
        eCSPService.setInt("product_feed_drag_gesture_shown_times", i + 1);
        Dialog dialog = getDialog();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            final LottieAnimationView lottieAnimationView = new LottieAnimationView(viewGroup.getContext());
            TimonTransmit.android_view_View_post(lottieAnimationView, new Runnable() { // from class: X.0DFf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    lottieAnimationView.setImageAssetsFolder("images");
                    lottieAnimationView.setAnimation("commerce_anchor_v3_guide.json");
                    lottieAnimationView.loop(true);
                    lottieAnimationView.setRepeatCount(1);
                    lottieAnimationView.playAnimation();
                }
            });
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            float f = BuildConfig.VERSION_CODE;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.gravity = 17;
            frameLayout.addView(lottieAnimationView, layoutParams);
            frameLayout.setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f060183));
            this.dragGestureGuideLayout = frameLayout;
            viewGroup.addView(frameLayout, -1, -1);
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0DFY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    lottieAnimationView.removeAllUpdateListeners();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.dragGestureGuideLayout);
                }
            });
            ViewGroup viewGroup2 = this.dragGestureGuideLayout;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DFZ
                    @Override // X.AbstractViewOnClickListenerC324150CgU
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        lottieAnimationView.removeAllUpdateListeners();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.dragGestureGuideLayout);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null, 3);
                    }
                });
            }
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            final Context context = viewGroup.getContext();
            final AnchorV3Param anchorV3Param = this.anchorV3Params;
            feedProductEventTracker.getClass();
            final int i2 = 2;
            Single.fromCallable(new Callable() { // from class: X.0DJj
                public final /* synthetic */ int c = 0;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String videoId;
                    String authorId;
                    String enterFrom;
                    ECLogExtraData logExtraData;
                    C341310DJm c341310DJm = new C341310DJm();
                    c341310DJm.a = String.valueOf(this.c);
                    AnchorV3Param anchorV3Param2 = anchorV3Param;
                    if (anchorV3Param2 != null) {
                        videoId = anchorV3Param2.getVideoId();
                    } else {
                        videoId = null;
                    }
                    c341310DJm.b = videoId;
                    AnchorV3Param anchorV3Param3 = anchorV3Param;
                    if (anchorV3Param3 != null) {
                        authorId = anchorV3Param3.getAuthorId();
                    } else {
                        authorId = null;
                    }
                    c341310DJm.c = authorId;
                    AnchorV3Param anchorV3Param4 = anchorV3Param;
                    if (anchorV3Param4 != null && (logExtraData = anchorV3Param4.getLogExtraData()) != null) {
                        enterFrom = logExtraData.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    c341310DJm.d = enterFrom;
                    Integer num = i2;
                    if (num != null) {
                        if (num.intValue() == 2) {
                            C0D93.LIZ(c341310DJm, context, null);
                        } else if (num.intValue() == 0) {
                            C0D93.LIZIZ(c341310DJm, context);
                        }
                    }
                    c341310DJm.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c341310DJm.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c341310DJm;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    private final void initContentFragment() {
        boolean zAreEqual;
        Object value;
        Object value2;
        Fragment fullProductFlowFragment;
        FullProductFlowConfig fullProductFlowConfig;
        FullProductFlowConfig fullProductFlowConfig2;
        AnchorV3PromotionRequestParam requestParam;
        FullProductFlowConfig fullProductFlowConfig3;
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null && (fullProductFlowConfig3 = anchorV3Param.getFullProductFlowConfig()) != null) {
            zAreEqual = Intrinsics.areEqual(fullProductFlowConfig3.getEnabled(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            AnchorV3Param anchorV3Param2 = this.anchorV3Params;
            String sourceBtmToken = null;
            if (anchorV3Param2 == null || (requestParam = anchorV3Param2.getRequestParam()) == null || requestParam.getAggParams() == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    fullProductFlowFragment = iEShoppingHostService.getFullProductFlowFragment(this, this);
                } else {
                    fullProductFlowFragment = null;
                }
                this.fullFragment = fullProductFlowFragment;
                Bundle bundle = new Bundle();
                AnchorV3Param anchorV3Param3 = this.anchorV3Params;
                if (anchorV3Param3 != null && (fullProductFlowConfig2 = anchorV3Param3.getFullProductFlowConfig()) != null) {
                    fullProductFlowConfig2.setActivityMode(getActivity() instanceof FullProductFlowActivity);
                }
                AnchorV3Param anchorV3Param4 = this.anchorV3Params;
                if (anchorV3Param4 != null) {
                    fullProductFlowConfig = anchorV3Param4.getFullProductFlowConfig();
                } else {
                    fullProductFlowConfig = null;
                }
                bundle.putSerializable("full_product_flow_config", fullProductFlowConfig);
                AnchorV3Param anchorV3Param5 = this.anchorV3Params;
                if (anchorV3Param5 != null) {
                    sourceBtmToken = anchorV3Param5.getSourceBtmToken();
                }
                bundle.putString("source_btm_token", sourceBtmToken);
                Fragment fragment = this.fullFragment;
                if (fragment != null) {
                    fragment.setArguments(bundle);
                }
                Fragment fragment2 = this.fullFragment;
                Intrinsics.checkNotNull(fragment2);
                fragmentTransactionBeginTransaction.add(R.id.usy, fragment2, "full_product_flow");
                fragmentTransactionBeginTransaction.commit();
                return;
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
        ProductFeedContentFragment productFeedContentFragment = new ProductFeedContentFragment();
        productFeedContentFragment.setArguments(getArguments());
        productFeedContentFragment.s = this;
        productFeedContentFragment.A = this.preloadDataCenter;
        productFeedContentFragment.w = new ALambdaS838S0100000_7(this, 565);
        productFeedContentFragment.x = new VideoProductFeedFragment$initContentFragment$2$1$2(this);
        this.contentFragment = productFeedContentFragment;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_inflow_red_packet", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_inflow_red_packet", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_inflow_red_packet", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Boolean) hostSettings).booleanValue()) {
            createRedPacketView();
        }
        ProductFeedContentFragment productFeedContentFragment2 = this.contentFragment;
        Intrinsics.checkNotNull(productFeedContentFragment2);
        fragmentTransactionBeginTransaction2.add(R.id.usy, productFeedContentFragment2);
        fragmentTransactionBeginTransaction2.commit();
    }

    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void setOnBackPressListener(Function0<Boolean> function0) {
        setOnBackClickListener(function0);
    }

    @Override // X.C0D8U
    public void close(boolean z) {
        this.isFeedTabPause = z;
        dismissAllowingStateLoss();
    }

    private final void toggleStatusBar(boolean z) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C2186791AbS.LIZ(window, z);
        }
    }

    public final void setInflowState(int i) {
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setState(i);
        }
    }

    private final void toggleVideoStateByExpandedState(boolean z) {
        if (isResumed()) {
            if (!z && !this.shouldStopVideoWhenNotExpend) {
                resumeVideoPlaying();
            } else {
                pauseVideoPlaying();
            }
        }
    }

    private final void updateStrengthenCardSegmentationView(float f) {
        View view;
        if (f <= 0.0f && (view = this.strengthenCardSegmentationBgHalf) != null) {
            view.setTranslationY(this.strengthenCardSegmentationBgHalfMarginTop - (this.strengthenCardSegmentationBgHalfSheetDownY * f));
        }
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public void onStateChanged(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            C0D25.LIZ.getClass();
        } else {
            if (this.gcOnSwipe) {
                C0D25.LIZ.getClass();
            }
            z = false;
        }
        this.gcOnSwipe = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryCloseInflow(InnerFlowClose event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isDetached() && getActivity() != null) {
            close(true);
        }
    }

    private final void interceptVideoPlay(boolean z) {
        String enterFrom;
        ECLogExtraData logExtraData;
        if (!C0DCR.LIZ()) {
            return;
        }
        C340300DFp c340300DFp = C340300DFp.LIZIZ;
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param == null || (logExtraData = anchorV3Param.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        IECPlayerHostService.DefaultImpls.interceptVideoPlay$default(c340300DFp, z, enterFrom, "VideoProductFeedFragment", getActivity(), true, this.mIsVideoOriginalPlaying, null, 64, null);
    }

    private final void safeCommit(FragmentTransaction fragmentTransaction) {
        if (C0DCA.LIZJ() == 2) {
            fragmentTransaction.commitAllowingStateLoss();
            return;
        }
        if (C0DCA.LIZJ() == 1) {
            try {
                fragmentTransaction.commit();
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.fra.vid244", "safeCommit", "java/lang/Throwable", ProfileManager.VERSION);
                this.isShowInflowCardPage = false;
                return;
            }
        }
        fragmentTransaction.commit();
    }

    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void logFullProductFlowPageSlide(Map<String, String> map) {
        String inflowRecommendType;
        ECLogExtraData logExtraData;
        C0DFE c0dfe = new C0DFE("slide_product_internal_flow");
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null && (logExtraData = anchorV3Param.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c0dfe.a = String.valueOf(inflowRecommendType);
        c0dfe.b = "big_card";
        if (map != null) {
            c0dfe.appendParam(map);
        }
        C0D93.LIZJ(c0dfe, getContext(), null);
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onShow(dialog);
        C338390D8g c338390D8g = C338390D8g.LIZ;
        Iterator<Function1<String, Unit>> it = C338390D8g.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(null);
        }
    }

    public final void setInnerFlowPageStyle(InnerFlowPageStyleDTO innerFlowPageStyle) {
        Intrinsics.checkNotNullParameter(innerFlowPageStyle, "innerFlowPageStyle");
        final ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null) {
            productFeedContentFragment.xV().z = innerFlowPageStyle;
            InnerFeedPageHeadWidget innerFeedPageHeadWidget = productFeedContentFragment.e;
            if (innerFeedPageHeadWidget != null) {
                innerFeedPageHeadWidget.LIZ(productFeedContentFragment.xV(), productFeedContentFragment.B);
            }
            InnerFeedPageRightWidget innerFeedPageRightWidget = productFeedContentFragment.f;
            if (innerFeedPageRightWidget != null) {
                innerFeedPageRightWidget.LIZ(productFeedContentFragment.xV(), new InterfaceC2149008Nh() { // from class: X.0DDu
                    @Override // X.InterfaceC2149008Nh
                    public final void LIZ() {
                        C0DAQ.LIZIZ(productFeedContentFragment.getContext());
                        RecyclerView recyclerView = productFeedContentFragment.h;
                        if (recyclerView != null) {
                            recyclerView.smoothScrollToPosition(0);
                        }
                    }
                });
            }
            RecyclerView recyclerView = productFeedContentFragment.h;
            if (recyclerView != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS617S0100000_7(productFeedContentFragment, 8));
            }
            productFeedContentFragment.initBackground();
        }
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment
    public void zoomVideo(float f) {
        int height;
        int i;
        super.zoomVideo(f);
        int videoZoomPeekHeight = getVideoZoomPeekHeight();
        ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null) {
            if (f <= 0.0f) {
                i = (int) (videoZoomPeekHeight * (1 + f));
            } else {
                RecyclerView recyclerView = productFeedContentFragment.h;
                if (recyclerView != null) {
                    height = recyclerView.getHeight();
                } else {
                    height = videoZoomPeekHeight;
                }
                i = (int) (videoZoomPeekHeight + ((height - videoZoomPeekHeight) * f));
            }
            IPageStateListenerHelper iPageStateListenerHelper = productFeedContentFragment.G;
            if (iPageStateListenerHelper != null) {
                iPageStateListenerHelper.onPageHeightChange(i, videoZoomPeekHeight, f);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        interceptVideoPlay(false);
        if (C0DCA.LJIJJLI() == 0 && !this.isFeedTabPause) {
            this.dismissing = true;
            ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
            if (productFeedContentFragment != null && !productFeedContentFragment.isDetached() && !productFeedContentFragment.isDestroyed() && productFeedContentFragment.getActivity() != null) {
                productFeedContentFragment.xV().getClass();
            }
            C340300DFp c340300DFp = C340300DFp.LIZIZ;
            c340300DFp.interruptResumePlayerOnResume(false, getContext());
            boolean zIsPlaying = c340300DFp.isPlaying();
            if (this.mIsVideoOriginalPlaying && !zIsPlaying) {
                recoverVideo();
            }
            recoverAudio();
        }
        EventBusWrapper.post(new C340250DFk("slide"));
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        ViewGroup viewGroup;
        Window window;
        super.onExpandStateChanged(z);
        this.isExpanded = z;
        ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null) {
            productFeedContentFragment.EV(z, true);
        }
        if (z) {
            Dialog dialog = getDialog();
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.dragGestureGuideLayout);
            }
        }
        if (C0DCA.LJIJJLI() == 0 && this.mIsVideoOriginalPlaying) {
            toggleVideoStateByExpandedState(z);
        }
        if (z) {
            if (this.mIsVideoOriginalPlaying) {
                interceptVideoPlay(true);
            }
        } else {
            interceptVideoPlay(false);
        }
        EventBusWrapper.post(new InnerFlowEvent(z));
    }

    private final void expandedInflow(float f) {
        FullProductFlowConfig fullProductFlowConfig;
        AbstractC339970DEi cardHeaderView;
        final ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null && productFeedContentFragment.xV().ll1() && !productFeedContentFragment.f7114J) {
            C0DG2 c0dg2 = productFeedContentFragment.f7115O;
            if (c0dg2 != null) {
                QmiHandler.removeCallbacks2(productFeedContentFragment.L, c0dg2);
            }
            ECDraweeView selectImageView = null;
            productFeedContentFragment.f7115O = null;
            productFeedContentFragment.f7114J = true;
            productFeedContentFragment.K = false;
            ProductFeedViewModel productFeedViewModelXV = productFeedContentFragment.xV();
            InterfaceC341460DKb interfaceC341460DKb = new InterfaceC341460DKb() { // from class: X.0DF5
                @Override // X.InterfaceC341460DKb
                public final void LIZ() {
                }

                @Override // X.InterfaceC341460DKb
                public final void LIZIZ() {
                    Object next;
                    int iIndexOf;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    C339880DDz c339880DDz;
                    ViewGroup viewGroupBd;
                    FrameLayout frameLayout;
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    List<? extends Object> list;
                    List<? extends Object> list2;
                    Function1<? super Integer, Unit> function1 = productFeedContentFragment.x;
                    if (function1 != null) {
                        function1.invoke(4);
                    }
                    ProductFeedContentFragment productFeedContentFragment2 = productFeedContentFragment;
                    if (productFeedContentFragment2.BV()) {
                        ProductFeedAdapter productFeedAdapter = productFeedContentFragment2.f7116m;
                        if (productFeedAdapter != null && (list2 = productFeedAdapter.z) != null) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C339810DDs) {
                                    break;
                                }
                            }
                            next = null;
                        } else {
                            next = null;
                        }
                        ProductFeedAdapter productFeedAdapter2 = productFeedContentFragment2.f7116m;
                        if (productFeedAdapter2 != null && (list = productFeedAdapter2.z) != null) {
                            iIndexOf = CollectionsKt___CollectionsKt.indexOf(list, next);
                        } else {
                            iIndexOf = 0;
                        }
                        RecyclerView recyclerView = productFeedContentFragment2.h;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIndexOf);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        if ((viewHolderFindViewHolderForAdapterPosition instanceof C339880DDz) && (c339880DDz = (C339880DDz) viewHolderFindViewHolderForAdapterPosition) != null && C0DCA.LJIIIZ()) {
                            LottieAnimationView lottieAnimationView = c339880DDz.b;
                            lottieAnimationView.cancelAnimation();
                            ViewParent parent = lottieAnimationView.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, lottieAnimationView);
                            }
                            IPhotoSearchPanel iPhotoSearchPanel = c339880DDz.a.f7110t.h;
                            if (iPhotoSearchPanel != null && (viewGroupBd = iPhotoSearchPanel.bd()) != null && (frameLayout = c339880DDz.c) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupBd, frameLayout);
                                ViewParent parent2 = frameLayout.getParent();
                                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
                                }
                                c339880DDz.c = null;
                            }
                        }
                    }
                }

                @Override // X.InterfaceC341460DKb
                public final void LIZJ(boolean z) {
                    Object next;
                    C339880DDz c339880DDz;
                    ViewGroup viewGroup;
                    C281040At9 c281040At9;
                    ViewGroup viewGroup2;
                    List<? extends Object> list;
                    List<? extends Object> list2;
                    C0D8U c0d8u;
                    int iIndexOf = 0;
                    if (z) {
                        ProductFeedContentFragment productFeedContentFragment2 = productFeedContentFragment;
                        int i = ProductFeedContentFragment.W;
                        if (!productFeedContentFragment2.isDetached() && !productFeedContentFragment2.isDestroyed() && productFeedContentFragment2.getActivity() != null && (c0d8u = productFeedContentFragment2.s) != null) {
                            c0d8u.close(false);
                        }
                    } else {
                        ProductFeedContentFragment productFeedContentFragment3 = productFeedContentFragment;
                        int iWV = productFeedContentFragment3.wV(productFeedContentFragment3.getContext());
                        TopRoundRelativeLayout topRoundRelativeLayout = productFeedContentFragment3.g;
                        if (topRoundRelativeLayout != null) {
                            topRoundRelativeLayout.setBorderRadius(iWV);
                        }
                    }
                    ProductFeedContentFragment productFeedContentFragment4 = productFeedContentFragment;
                    productFeedContentFragment4.f7114J = false;
                    if (productFeedContentFragment4.BV()) {
                        ProductFeedAdapter productFeedAdapter = productFeedContentFragment.f7116m;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                        if (productFeedAdapter != null && (list2 = productFeedAdapter.z) != null) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C339810DDs) {
                                    break;
                                }
                            }
                            next = null;
                        } else {
                            next = null;
                        }
                        ProductFeedAdapter productFeedAdapter2 = productFeedContentFragment.f7116m;
                        if (productFeedAdapter2 != null && (list = productFeedAdapter2.z) != null) {
                            iIndexOf = CollectionsKt___CollectionsKt.indexOf(list, next);
                        }
                        RecyclerView recyclerView = productFeedContentFragment.h;
                        if (recyclerView != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIndexOf);
                        }
                        if ((viewHolderFindViewHolderForAdapterPosition instanceof C339880DDz) && (c339880DDz = (C339880DDz) viewHolderFindViewHolderForAdapterPosition) != null && C0DCA.LJIIIZ()) {
                            View view = c339880DDz.itemView;
                            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (c281040At9 = c339880DDz.a.f7110t.i) != null) {
                                if (viewGroup.getLayoutParams() == null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new ViewGroup.LayoutParams(-1, ScreenUtils.getScreenHeight(viewGroup.getContext())));
                                } else {
                                    viewGroup.getLayoutParams().width = -1;
                                    viewGroup.getLayoutParams().height = ScreenUtils.getScreenHeight(viewGroup.getContext());
                                }
                                ViewParent parent = c281040At9.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c281040At9);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                                viewGroup.addView(c281040At9);
                            }
                        }
                    }
                }
            };
            InflowSearchPage inflowSearchPage = new InflowSearchPage();
            inflowSearchPage.bind(productFeedViewModelXV, interfaceC341460DKb);
            inflowSearchPage.setCreateSearchPanelCallBack(new ProductFeedContentFragment$openInflowSearchPage$2$1(productFeedContentFragment));
            inflowSearchPage.setInflowCardDetailView(productFeedContentFragment.l);
            inflowSearchPage.setIsHasShowInflowSearchPage(productFeedContentFragment.I);
            inflowSearchPage.setSearchPanelView((C281040At9) productFeedContentFragment.N.getValue());
            inflowSearchPage.setOffset(f);
            BaseCardDetailView baseCardDetailView = productFeedContentFragment.l;
            if (baseCardDetailView != null && (cardHeaderView = baseCardDetailView.getCardHeaderView()) != null) {
                selectImageView = cardHeaderView.getSelectImageView();
            }
            inflowSearchPage.setInflowHeadImageView(selectImageView);
            FragmentManager childFragmentManager = productFeedContentFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            inflowSearchPage.pageShow(childFragmentManager);
            productFeedContentFragment.I = true;
            productFeedContentFragment.H = inflowSearchPage;
        }
        tryOpenInflowCardPage();
        BottomSheetBehavior<View> behavior = getBehavior();
        if (behavior != null) {
            behavior.setState(3);
        }
        ProductFeedContentFragment productFeedContentFragment2 = this.contentFragment;
        if (productFeedContentFragment2 != null) {
            productFeedContentFragment2.xV().v = true;
        }
        View sheetView = getSheetView();
        if (sheetView != null) {
            sheetView.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null && (fullProductFlowConfig = anchorV3Param.getFullProductFlowConfig()) != null && Intrinsics.areEqual(fullProductFlowConfig.getEnabled(), Boolean.TRUE)) {
            toggleStatusBar(false);
        } else {
            toggleStatusBar(true);
        }
        ProductFeedContentFragment productFeedContentFragment3 = this.contentFragment;
        if (productFeedContentFragment3 != null) {
            int i = ProductFeedContentFragment.W;
            productFeedContentFragment3.EV(true, false);
        }
    }

    public final void bindTopView(AnchorV3Param anchorV3Param) {
        FrameLayout frameLayout;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(anchorV3Param, "anchorV3Param");
        if (anchorV3Param.getCurrentPromotion().isApiBack() && !anchorV3Param.getCurrentPromotion().isPreload() && (frameLayout = this.topBarViewContainer) != null) {
            C0DGS c0dgs = this.topBarViewManager;
            Context context = getContext();
            SearchDataCenter searchDataCenter = this.searchDataCenter;
            CouponView couponView = this.bottomCouponView;
            ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
            Dialog dialog = getDialog();
            if (dialog != null) {
                viewFindViewById = dialog.findViewById(R.id.eiv);
            } else {
                viewFindViewById = null;
            }
            C340180DFd c340180DFd = new C340180DFd(anchorV3Param, frameLayout, context, searchDataCenter, couponView, productFeedContentFragment, viewFindViewById);
            c0dgs.getClass();
            if (!(!((ArrayList) c0dgs.LIZ).isEmpty())) {
                ((ArrayList) c0dgs.LIZ).add(new InterfaceC340540DGn() { // from class: X.0DFb
                    @Override // X.InterfaceC340540DGn
                    public final boolean LIZ(final C340180DFd data) {
                        PromotionProductCouponsStruct coupons;
                        InnerFlowCouponExtra innerFlowCouponExtra;
                        final CouponUrgeInfo couponUrgeInfo;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        Intrinsics.checkNotNullParameter(data, "data");
                        PromotionProductPrivilegesStruct privilegeInfo = data.LIZ.getCurrentPromotion().getPrivilegeInfo();
                        if (privilegeInfo == null || (coupons = privilegeInfo.getCoupons()) == null || (innerFlowCouponExtra = coupons.getInnerFlowCouponExtra()) == null || (couponUrgeInfo = innerFlowCouponExtra.getCouponUrgeInfo()) == null || data.LIZJ == null) {
                            return false;
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        final CouponView couponView2 = new CouponView(data.LIZJ, null, 6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(data.LIZIZ);
                        couponView2.setElevation(2.5f);
                        couponView2.setBackgroundResource(R.drawable.__res_0x7f081a00);
                        FrameLayout frameLayout2 = data.LIZIZ;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.setMargins(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
                        frameLayout2.addView(couponView2, layoutParams);
                        couponView2.LIZ(couponUrgeInfo, false, new InterfaceC1435905cw() { // from class: X.0DLR
                            @Override // X.InterfaceC1435905cw
                            public final void LIZIZ(String couponInfo) {
                                Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
                            }

                            @Override // X.InterfaceC1435905cw
                            public final void LIZ(String couponInfo) {
                                Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                if (booleanRef2.element) {
                                    booleanRef2.element = false;
                                    Context context2 = data.LIZJ;
                                    String strValueOf = String.valueOf(couponUrgeInfo.getCouponId());
                                    String strValueOf2 = String.valueOf(couponUrgeInfo.getCouponType());
                                    String videoId = data.LIZ.getVideoId();
                                    String productId = data.LIZ.getProductId();
                                    C0DLT c0dlt = new C0DLT() { // from class: X.0DLV
                                    };
                                    c0dlt.a = "product_flow_page";
                                    c0dlt.b = strValueOf;
                                    c0dlt.c = strValueOf2;
                                    c0dlt.d = couponInfo;
                                    c0dlt.e = null;
                                    c0dlt.f = null;
                                    c0dlt.g = videoId;
                                    c0dlt.h = productId;
                                    C0D93.LIZJ(c0dlt, context2, null);
                                }
                            }
                        });
                        data.LIZIZ.setTranslationY(-C357840Dtj.LIZIZ(52));
                        final AnchorV3Param anchorV3Param2 = data.LIZ;
                        final Context context2 = data.LIZJ;
                        final CouponView couponView3 = data.LJ;
                        ProductFeedContentFragment productFeedContentFragment2 = data.LJFF;
                        if (couponView3 != null) {
                            couponView3.setVisibility(0);
                        }
                        if (productFeedContentFragment2 != null) {
                            int iLIZIZ = C357840Dtj.LIZIZ(48);
                            InnerFeedPageRightWidget innerFeedPageRightWidget = productFeedContentFragment2.f;
                            if (innerFeedPageRightWidget != null) {
                                ViewGroup.LayoutParams layoutParams2 = innerFeedPageRightWidget.getLayoutParams();
                                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin + iLIZIZ);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(innerFeedPageRightWidget, marginLayoutParams);
                                }
                            }
                        }
                        if (couponView3 != null) {
                            couponView3.LIZ(couponUrgeInfo, true, new InterfaceC1435905cw() { // from class: X.0DLS
                                @Override // X.InterfaceC1435905cw
                                public final void LIZ(String couponInfo) {
                                    Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
                                }

                                @Override // X.InterfaceC1435905cw
                                public final void LIZIZ(String couponInfo) {
                                    Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
                                    Context context3 = context2;
                                    String strValueOf = String.valueOf(couponUrgeInfo.getCouponId());
                                    String strValueOf2 = String.valueOf(couponUrgeInfo.getCouponType());
                                    String videoId = anchorV3Param2.getVideoId();
                                    String productId = anchorV3Param2.getProductId();
                                    C0DLT c0dlt = new C0DLT() { // from class: X.0DLU
                                    };
                                    c0dlt.a = "product_flow_page";
                                    c0dlt.b = strValueOf;
                                    c0dlt.c = strValueOf2;
                                    c0dlt.d = couponInfo;
                                    c0dlt.e = null;
                                    c0dlt.f = null;
                                    c0dlt.g = videoId;
                                    c0dlt.h = productId;
                                    C0D93.LIZJ(c0dlt, context3, null);
                                    couponView3.setVisibility(8);
                                    CouponView couponView4 = couponView2;
                                    if (couponView4 != null) {
                                        couponView4.setVisibility(8);
                                    }
                                }
                            });
                        }
                        return true;
                    }
                });
                ((ArrayList) c0dgs.LIZ).add(new InterfaceC340540DGn() { // from class: X.0DFa
                    @Override // X.InterfaceC340540DGn
                    public final boolean LIZ(C340180DFd data) {
                        ProductFeedContentFragment productFeedContentFragment2;
                        Intrinsics.checkNotNullParameter(data, "data");
                        SearchDataCenter searchDataCenter2 = data.LIZLLL;
                        if (searchDataCenter2 == null || (productFeedContentFragment2 = data.LJFF) == null) {
                            return false;
                        }
                        searchDataCenter2.LIZ.observe(productFeedContentFragment2, new AObjectS147S0100000_7(data, 151));
                        return true;
                    }
                });
            }
            Iterator it = ((ArrayList) c0dgs.LIZ).iterator();
            while (it.hasNext() && !((InterfaceC340540DGn) it.next()).LIZ(c340180DFd)) {
            }
        }
    }

    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void logFullProductFlowPageShow(Map<String, String> map) {
        String promotionLogId;
        String inflowRecommendType;
        String str;
        String itemId;
        String entranceInfo;
        String strOptString;
        String authorId;
        String creativeId;
        String adType;
        ECAdLogExtra adLogExtra;
        AnchorV3PromotionRequestParam requestParam;
        String rawCreativeId;
        PromotionProductStruct currentPromotion;
        ECLogExtraData logExtraData;
        ECAnchorV3ExtraData anchorV3ExtraData;
        C0DF8 c0df8 = new C0DF8();
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null && (anchorV3ExtraData = anchorV3Param.getAnchorV3ExtraData()) != null) {
            promotionLogId = anchorV3ExtraData.getPromotionLogId();
        } else {
            promotionLogId = null;
        }
        c0df8.a = promotionLogId;
        AnchorV3Param anchorV3Param2 = this.anchorV3Params;
        if (anchorV3Param2 != null && (logExtraData = anchorV3Param2.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c0df8.b = String.valueOf(inflowRecommendType);
        c0df8.c = "big_card";
        AnchorV3Param anchorV3Param3 = this.anchorV3Params;
        boolean z = false;
        if (anchorV3Param3 != null && (currentPromotion = anchorV3Param3.getCurrentPromotion()) != null && C338740D9p.LIZ(currentPromotion).LIZ) {
            z = true;
        }
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c0df8.e = str;
        AnchorV3Param anchorV3Param4 = this.anchorV3Params;
        if (anchorV3Param4 != null && (rawCreativeId = anchorV3Param4.getRawCreativeId()) != null) {
            c0df8.f = rawCreativeId;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            AnchorV3Param anchorV3Param5 = this.anchorV3Params;
            if (anchorV3Param5 != null && (requestParam = anchorV3Param5.getRequestParam()) != null) {
                itemId = requestParam.getItemId();
            } else {
                itemId = null;
            }
            jSONObject.put("group_id", itemId);
            AnchorV3Param anchorV3Param6 = this.anchorV3Params;
            if (anchorV3Param6 != null) {
                entranceInfo = anchorV3Param6.getEntranceInfo();
            } else {
                entranceInfo = null;
            }
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo);
            if (jSONObjectOrNull == null) {
                strOptString = null;
            } else {
                strOptString = jSONObjectOrNull.optString("request_id", "");
            }
            jSONObject.put("request_id", strOptString);
            AnchorV3Param anchorV3Param7 = this.anchorV3Params;
            if (anchorV3Param7 != null) {
                authorId = anchorV3Param7.getAuthorId();
            } else {
                authorId = null;
            }
            jSONObject.put("author_id", authorId);
            AnchorV3Param anchorV3Param8 = this.anchorV3Params;
            if (anchorV3Param8 != null && (adLogExtra = anchorV3Param8.getAdLogExtra()) != null) {
                creativeId = adLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            jSONObject.put("cid", creativeId);
            AnchorV3Param anchorV3Param9 = this.anchorV3Params;
            if (anchorV3Param9 != null && (adType = anchorV3Param9.getAdType()) != null) {
                str2 = adType;
            }
            Result.m1866constructorimpl(jSONObject.put("ad_type", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.fra.vid244", "lfupro5flo1pags", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c0df8.appendParam("video_guide_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (map != null) {
            c0df8.appendParam(map);
        }
        C0D93.LIZJ(c0df8, getContext(), null);
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        AnchorV3Param anchorV3Param;
        Object obj2;
        Integer splitPercent;
        Integer panelHeight;
        int iIntValue;
        C0D25 c0d25 = C0D25.LIZ;
        Intrinsics.checkNotNullExpressionValue(requireContext(), "requireContext(...)");
        c0d25.getClass();
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (obj instanceof AnchorV3Param) {
            anchorV3Param = (AnchorV3Param) obj;
        } else {
            anchorV3Param = null;
        }
        if (anchorV3Param != null) {
            this.anchorV3Params = anchorV3Param;
            ECUIParam uiParam = anchorV3Param.getUiParam();
            if (uiParam != null && (panelHeight = uiParam.getPanelHeight()) != null && (iIntValue = panelHeight.intValue()) > 0) {
                this.peekHeight = iIntValue;
            }
            ECUIParam uiParam2 = anchorV3Param.getUiParam();
            if (uiParam2 != null && (splitPercent = uiParam2.getSplitPercent()) != null && splitPercent.intValue() == 9) {
                this.peekHeight = SharedUtils.Companion.getNINE_TENTHS_SCREEN_HEIGHT();
                this.shouldStopVideoWhenNotExpend = true;
            }
            this.strengthenCardSegmentationBgHalfMarginTop = (this.SCREEN_HEIGHT - this.peekHeight) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (C0DCA.LJIJJLI() != 0) {
            C0D6X c0d6x = new C0D6X(this);
            getLifecycleOwner();
            getLifecycle().addObserver(c0d6x);
            this.awemeFeedVideoController = c0d6x;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            obj2 = arguments2.get("page_style");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof InnerFlowPageStyleDTO) {
            innerFlowPageStyleDTO = (InnerFlowPageStyleDTO) obj2;
        }
        this.innerFlowPageStyleDTO = innerFlowPageStyleDTO;
        EventBusWrapper.register(this);
        ECLiveHybridUtil.registerJsEventSubscriber("ecGetTagProductInfo", C0DC7.LIZIZ);
    }

    public final void setAnchorV3Fragment(AnchorV3Param anchorV3Param) {
        String strLLLLL;
        Long lLIZLLL;
        ECUrlModel eCUrlModel;
        Intrinsics.checkNotNullParameter(anchorV3Param, "anchorV3Param");
        ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null) {
            productFeedContentFragment.xV().ol1(anchorV3Param);
            Context context = productFeedContentFragment.getContext();
            if (context != null) {
                C0DFG.LIZ(context, C338620D9d.LIZ(anchorV3Param, BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) productFeedContentFragment))));
            }
            AnchorV3Param anchorV3ParamAl1 = productFeedContentFragment.xV().al1();
            if (anchorV3ParamAl1 != null && anchorV3ParamAl1.isFullScreen()) {
                productFeedContentFragment.FV();
            } else {
                productFeedContentFragment.GV();
            }
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context2 = productFeedContentFragment.getContext();
            AnchorV3Param anchorV3ParamAl12 = productFeedContentFragment.xV().al1();
            ProductFeedAdapter productFeedAdapter = productFeedContentFragment.f7116m;
            String firstUrl = null;
            if (productFeedAdapter != null) {
                strLLLLL = productFeedAdapter.LLLLL();
            } else {
                strLLLLL = null;
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIJ(context2, anchorV3ParamAl12, strLLLLL);
            PromotionProductBaseStruct baseInfo = anchorV3Param.getCurrentPromotion().getBaseInfo();
            if (baseInfo != null && baseInfo.isSoldOut() && !productFeedContentFragment.xV().ll1() && !productFeedContentFragment.xV().Zk1()) {
                productFeedContentFragment.notifyListChanged();
            }
            if (anchorV3Param.getCurrentPromotion().isApiBack() && !anchorV3Param.getCurrentPromotion().isPreload() && (lLIZLLL = C0DAJ.LIZLLL(anchorV3Param.getCurrentPromotion().getProductPrice())) != null) {
                long jLongValue = lLIZLLL.longValue();
                PromotionProductBaseStruct baseInfo2 = anchorV3Param.getCurrentPromotion().getBaseInfo();
                if (baseInfo2 != null) {
                    String productId = baseInfo2.getProductId();
                    String shopId = baseInfo2.getShopId();
                    String skuId = baseInfo2.getSkuId();
                    List<ECUrlModel> images = baseInfo2.getImages();
                    if (images != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
                        firstUrl = eCUrlModel.getFirstUrl();
                    }
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0DFC(productId, shopId, skuId, firstUrl, Long.valueOf(jLongValue), anchorV3Param.getAuthorId()));
                    Integer goodPriceCardMainOpt = anchorV3Param.getRequestParam().getGoodPriceCardMainOpt();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(GoodPriceCardOrStripType.MAIN_PRODUCT_BAR.getType());
                    if (goodPriceCardMainOpt != null && goodPriceCardMainOpt.intValue() == 0) {
                        arrayList.add(GoodPriceCardOrStripType.GOOD_PRICE_CARD_1.getType());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        productFeedContentFragment.xV().sl1((String) it.next(), listListOf);
                    }
                }
            }
            productFeedContentFragment.zV();
        }
        bindTopView(anchorV3Param);
    }

    @Override // com.bytedance.android.shopping.inflow.compat.VideoZoomableToggleBottomSheetFragment, com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public void onOffset(float f) {
        boolean z;
        boolean z2;
        PageStyle pageStyle;
        Integer bgHighLight;
        float f2;
        ProductFeedViewModel productFeedViewModelXV;
        int iLIZIZ;
        Context contextPluginContext;
        Resources resources;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        Object objFindViewHolderForLayoutPosition;
        InterfaceC340530DGm interfaceC340530DGm;
        Drawable background;
        PageStyle pageStyle2;
        Integer bgHighLight2;
        RecyclerView recyclerView;
        Drawable background2;
        C0DF2 c0df2;
        View view;
        CouponView couponView;
        super.onOffset(f);
        double d = f;
        if (0.0d <= d && d <= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view2 = this.transitionDialogBg;
            if (view2 != null) {
                view2.setAlpha(f);
            }
            FrameLayout frameLayout = this.topBarViewContainer;
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f - f);
            }
            CouponView couponView2 = this.bottomCouponView;
            if (couponView2 != null && couponView2.getVisibility() == 0 && (couponView = this.bottomCouponView) != null) {
                couponView.setAlpha(f);
            }
        }
        ProductFeedContentFragment productFeedContentFragment = this.contentFragment;
        if (productFeedContentFragment != null && f >= 0.0f && f <= 1.0f) {
            float f3 = 1.0f - f;
            final InnerFeedPageHeadWidget innerFeedPageHeadWidget = productFeedContentFragment.e;
            if (innerFeedPageHeadWidget != null) {
                if (d > 0.99d) {
                    if (!innerFeedPageHeadWidget.s) {
                        innerFeedPageHeadWidget.LIZLLL();
                        innerFeedPageHeadWidget.setAlpha(1.0f);
                    }
                    innerFeedPageHeadWidget.s = true;
                    View[] viewArr = {innerFeedPageHeadWidget.p, innerFeedPageHeadWidget.a, innerFeedPageHeadWidget.d};
                    int i = 0;
                    do {
                        View view3 = viewArr[i];
                        if (view3 != null) {
                            view3.setAlpha(1.0f);
                        }
                        i++;
                    } while (i < 3);
                    View view4 = innerFeedPageHeadWidget.f7119t;
                    if (view4 != null) {
                        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0DFN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.LayoutParams layoutParams;
                                View view5 = innerFeedPageHeadWidget.f7119t;
                                if (view5 != null) {
                                    layoutParams = view5.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.height = C357840Dtj.LIZIZ(100);
                                    }
                                } else {
                                    layoutParams = null;
                                }
                                View view6 = innerFeedPageHeadWidget.f7119t;
                                if (view6 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
                                }
                            }
                        });
                    }
                } else if (d > 0.7d) {
                    final int iLIZIZ2 = C357840Dtj.LIZIZ(Double.valueOf(30 - ((d - 0.7d) * 100)));
                    View view5 = innerFeedPageHeadWidget.f7119t;
                    if (view5 != null) {
                        TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.0DFO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.LayoutParams layoutParams;
                                View view6 = innerFeedPageHeadWidget.f7119t;
                                if (view6 != null) {
                                    layoutParams = view6.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.height = C357840Dtj.LIZIZ(100) - iLIZIZ2;
                                    }
                                } else {
                                    layoutParams = null;
                                }
                                View view7 = innerFeedPageHeadWidget.f7119t;
                                if (view7 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams);
                                }
                            }
                        });
                    }
                    float f4 = 1;
                    float f5 = (f4 - ((f4 - f) * 3)) - 0.1f;
                    View[] viewArr2 = {innerFeedPageHeadWidget.p, innerFeedPageHeadWidget.a, innerFeedPageHeadWidget.d};
                    int i2 = 0;
                    do {
                        View view6 = viewArr2[i2];
                        if (view6 != null) {
                            view6.setAlpha(f5);
                        }
                        i2++;
                    } while (i2 < 3);
                } else {
                    if (innerFeedPageHeadWidget.s) {
                        View view7 = innerFeedPageHeadWidget.f7119t;
                        if (view7 != null) {
                            TimonTransmit.android_view_View_post(view7, new Runnable() { // from class: X.0DFP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewGroup.LayoutParams layoutParams;
                                    View view8 = innerFeedPageHeadWidget.f7119t;
                                    if (view8 != null) {
                                        layoutParams = view8.getLayoutParams();
                                        if (layoutParams != null) {
                                            layoutParams.height = C357840Dtj.LIZIZ(70);
                                        }
                                    } else {
                                        layoutParams = null;
                                    }
                                    View view9 = innerFeedPageHeadWidget.f7119t;
                                    if (view9 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view9, layoutParams);
                                    }
                                }
                            });
                        }
                        innerFeedPageHeadWidget.LJ();
                    }
                    if (C0DCA.LJJ() && (view = innerFeedPageHeadWidget.a) != null) {
                        view.setAlpha(1 - f);
                    }
                    innerFeedPageHeadWidget.s = false;
                }
            }
            if (!productFeedContentFragment.isDetached()) {
                int iWV = (int) (f3 * productFeedContentFragment.wV(productFeedContentFragment.getContext()));
                TopRoundRelativeLayout topRoundRelativeLayout = productFeedContentFragment.g;
                if (topRoundRelativeLayout != null) {
                    topRoundRelativeLayout.setBorderRadius(iWV);
                }
                RecyclerView recyclerView2 = productFeedContentFragment.h;
                if (recyclerView2 != null) {
                    background = recyclerView2.getBackground();
                } else {
                    background = null;
                }
                if ((background instanceof C0DF2) && (c0df2 = (C0DF2) background) != null) {
                    c0df2.LIZ(f);
                }
                InnerFlowPageStyleDTO innerFlowPageStyleDTO = productFeedContentFragment.xV().z;
                if (innerFlowPageStyleDTO != null && (pageStyle2 = innerFlowPageStyleDTO.getPageStyle()) != null && (bgHighLight2 = pageStyle2.getBgHighLight()) != null && bgHighLight2.intValue() == 1 && (recyclerView = productFeedContentFragment.h) != null && (background2 = recyclerView.getBackground()) != null) {
                    background2.setAlpha((int) (255 * f));
                }
            }
            if (productFeedContentFragment.f7117t) {
                if (f == 1.0f) {
                    View view8 = productFeedContentFragment.j;
                    if (view8 != null) {
                        view8.setVisibility(4);
                    }
                } else {
                    View view9 = productFeedContentFragment.j;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                }
            }
            RecyclerView recyclerView3 = productFeedContentFragment.h;
            if (recyclerView3 != null) {
                layoutManager = recyclerView3.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
                while (true) {
                    RecyclerView recyclerView4 = productFeedContentFragment.h;
                    if (recyclerView4 != null) {
                        objFindViewHolderForLayoutPosition = recyclerView4.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                    } else {
                        objFindViewHolderForLayoutPosition = null;
                    }
                    if ((objFindViewHolderForLayoutPosition instanceof InterfaceC340530DGm) && (interfaceC340530DGm = (InterfaceC340530DGm) objFindViewHolderForLayoutPosition) != null) {
                        interfaceC340530DGm.LLLLIIIILLL(f, productFeedContentFragment.K);
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
            InflowSearchPage inflowSearchPage = productFeedContentFragment.H;
            if (inflowSearchPage != null) {
                inflowSearchPage.setOffset(f);
            }
        }
        C0DOR c0dor = this.cardListFragment;
        if (c0dor != null) {
            Context context = c0dor.getContext();
            if (context != null && (contextPluginContext = PluginResourcesKt.pluginContext(context, true)) != null && (resources = contextPluginContext.getResources()) != null) {
                iLIZIZ = (int) resources.getDimension(R.dimen.__res_0x7f070327);
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(20);
            }
            float f6 = iLIZIZ;
            View view10 = c0dor.d;
            if (view10 != null) {
                C337470D4s.LJI(view10, false, f6, f6, 0.0f, 0.0f);
            }
        }
        ProductFeedContentFragment productFeedContentFragment2 = this.contentFragment;
        if (productFeedContentFragment2 != null && (productFeedViewModelXV = productFeedContentFragment2.xV()) != null && productFeedViewModelXV.ll1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (C0DCA.LIZ()) {
                f2 = 0.75f;
            } else {
                f2 = 0.34f;
            }
            if (this.lastOffsetFactor < f2 && f >= f2) {
                expandedInflow(f);
            }
        } else if (this.lastOffsetFactor < 0.4f && f >= 0.4f) {
            expandedInflow(f);
        }
        if (this.lastOffsetFactor >= 0.4f && f < 0.4f) {
            BottomSheetBehavior<View> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(4);
            }
            View sheetView = getSheetView();
            if (sheetView != null) {
                sheetView.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            }
            toggleStatusBar(false);
            ProductFeedContentFragment productFeedContentFragment3 = this.contentFragment;
            if (productFeedContentFragment3 != null) {
                int i3 = ProductFeedContentFragment.W;
                productFeedContentFragment3.EV(false, false);
            }
            final C0DOR c0dor2 = this.cardListFragment;
            if (c0dor2 != null) {
                c0dor2.uV(new AnimatorListenerAdapter() { // from class: X.0DLc
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        C342730DOy c342730DOy;
                        CustomNestedRollingChildBehavior customNestedRollingChildBehavior;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        if (this.a.isAdded() && !this.a.isDetached() && this.a.getActivity() != null) {
                            FragmentActivity activity = this.a.getActivity();
                            if (activity != null && activity.isFinishing()) {
                                return;
                            }
                            FragmentActivity activity2 = this.a.getActivity();
                            if (activity2 != null && activity2.isDestroyed()) {
                                return;
                            }
                            try {
                                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                                ProductFeedContentFragment productFeedContentFragment4 = this.a.contentFragment;
                                if (productFeedContentFragment4 != null) {
                                    fragmentTransactionBeginTransaction.show(productFeedContentFragment4);
                                }
                                fragmentTransactionBeginTransaction.hide(c0dor2);
                                VideoProductFeedFragment videoProductFeedFragment = this.a;
                                videoProductFeedFragment.isShowInflowCardPage = false;
                                BottomSheetBehavior<View> behavior2 = videoProductFeedFragment.getBehavior();
                                RecyclerView recyclerView5 = null;
                                if ((behavior2 instanceof CustomNestedRollingChildBehavior) && (customNestedRollingChildBehavior = (CustomNestedRollingChildBehavior) behavior2) != null) {
                                    customNestedRollingChildBehavior.LJFF(null);
                                }
                                VideoProductFeedFragment videoProductFeedFragment2 = this.a;
                                ProductFeedContentFragment productFeedContentFragment5 = videoProductFeedFragment2.contentFragment;
                                if (productFeedContentFragment5 != null) {
                                    C0DOR c0dor3 = videoProductFeedFragment2.cardListFragment;
                                    if (c0dor3 != null && (c342730DOy = c0dor3.f1512m) != null) {
                                        recyclerView5 = c342730DOy.LIZIZ().e;
                                    }
                                    productFeedContentFragment5.P = recyclerView5;
                                    productFeedContentFragment5.notifyListChanged();
                                }
                                fragmentTransactionBeginTransaction.commit();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.fra.VideoProductFeedFragment$onOffset$1$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere();
                            }
                        }
                    }
                }, false);
            }
        }
        this.lastOffsetFactor = f;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2 = this.innerFlowPageStyleDTO;
        if (innerFlowPageStyleDTO2 != null && (pageStyle = innerFlowPageStyleDTO2.getPageStyle()) != null && (bgHighLight = pageStyle.getBgHighLight()) != null && bgHighLight.intValue() == 1) {
            updateStrengthenCardSegmentationView(f);
        }
        Iterator it = ((ArrayList) C338390D8g.LIZIZ).iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(null, Float.valueOf(f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initContentFragment();
        initView();
    }

    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void setTracker(Context context, String str) {
        AnchorV3Param anchorV3Param = this.anchorV3Params;
        if (anchorV3Param != null && context != null) {
            Intrinsics.checkNotNull(anchorV3Param);
            C0DFG.LIZ(context, C338620D9d.LIZ(anchorV3Param, str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void getPromotionApi(int i, Map<String, ? extends Object> map, Function1<? super String, Unit> callback) throws JSONException {
        String metaParam;
        final String userId;
        final String userId2;
        final String shopId;
        final String enterFrom;
        Observable<String> observableSubscribeOn;
        Observable<String> observableObserveOn;
        AnchorV3PromotionRequestParam requestParam;
        ReplaySubject replaySubject;
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = 0;
        final String eComEntranceForm = null;
        if (i <= 0) {
            AnchorV3Param anchorV3Param = this.anchorV3Params;
            if (anchorV3Param != null && (requestParam = anchorV3Param.getRequestParam()) != null) {
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(anchorV3Param.getNewMonitorName());
                AnchorV3Api.LIZ.getClass();
                C0D2W c0d2wLIZIZ = AnchorV3Api.Companion.LIZIZ(requestParam, map);
                Observable<CACHE> observable = c0d2wLIZIZ.LIZIZ;
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZJ(c0d2wLIZIZ.LIZ, "request_start");
                    Observable<CACHE> observable2 = c0d2wLIZIZ.LIZIZ;
                    if ((observable2 instanceof ReplaySubject) && (replaySubject = (ReplaySubject) observable2) != null && replaySubject.a.size() != 0) {
                        i2 = 1;
                    }
                    interfaceC338530D8u.LIZIZ(String.valueOf(i2), "is_preload");
                }
                observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(interfaceC338530D8u, (InterfaceC338530D8u) c0d2wLIZIZ, (C0D2W<String>) callback, (Function1<? super String, Unit>) 14), 61), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(184), 61));
                return;
            }
            return;
        }
        AnchorV3Param anchorV3Param2 = this.anchorV3Params;
        if (anchorV3Param2 == null) {
            return;
        }
        final String productId = anchorV3Param2.getProductId();
        final String str = "";
        if (productId == null) {
            productId = "";
        }
        AnchorV3PromotionRequestParam requestParam2 = anchorV3Param2.getRequestParam();
        if (requestParam2 != null) {
            metaParam = requestParam2.getMetaParam();
        } else {
            metaParam = null;
        }
        String strLJ = C0DAK.LJ(metaParam);
        if (strLJ != null) {
            str = strLJ;
        }
        final String authorId = anchorV3Param2.getAuthorId();
        final String authorOpenId = anchorV3Param2.getAuthorOpenId();
        AnchorV3PromotionRequestParam requestParam3 = anchorV3Param2.getRequestParam();
        if (requestParam3 != null) {
            userId = requestParam3.getUserId();
        } else {
            userId = null;
        }
        AnchorV3PromotionRequestParam requestParam4 = anchorV3Param2.getRequestParam();
        if (requestParam4 != null) {
            userId2 = requestParam4.getUserId();
        } else {
            userId2 = null;
        }
        final String secAuthorId = anchorV3Param2.getRequestParam().getSecAuthorId();
        ECAnchorV3ExtraData anchorV3ExtraData = anchorV3Param2.getAnchorV3ExtraData();
        if (anchorV3ExtraData != null) {
            shopId = anchorV3ExtraData.getShopId();
        } else {
            shopId = null;
        }
        final String videoId = anchorV3Param2.getVideoId();
        final String enterFrom2 = anchorV3Param2.getRequestParam().getEnterFrom();
        ECLogExtraData logExtraData = anchorV3Param2.getLogExtraData();
        if (logExtraData != null) {
            enterFrom = logExtraData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        ECLogExtraData logExtraData2 = anchorV3Param2.getLogExtraData();
        if (logExtraData2 != null) {
            eComEntranceForm = logExtraData2.getEComEntranceForm();
        }
        final String strLIZ = C0DFD.LIZ(anchorV3Param2.getRequestParam().getAggParams(), false, false);
        final InnerProductScene innerProductScene = new InnerProductScene();
        innerProductScene.setSceneType(4);
        final String str2 = null;
        final int i3 = 0;
        final int i4 = 0;
        final int i5 = 0;
        final Object[] objArr = null == true ? 1 : 0;
        final Object[] objArr2 = null == true ? 1 : 0;
        final Object[] objArr3 = null == true ? 1 : 0;
        final Object[] objArr4 = null == true ? 1 : 0;
        final Object[] objArr5 = null == true ? 1 : 0;
        final Object[] objArr6 = null == true ? 1 : 0;
        final Object[] objArr7 = null == true ? 1 : 0;
        final Object[] objArr8 = null == true ? 1 : 0;
        final Object[] objArr9 = null == true ? 1 : 0;
        final Object[] objArr10 = null == true ? 1 : 0;
        final Object[] objArr11 = null == true ? 1 : 0;
        final Object[] objArr12 = null == true ? 1 : 0;
        final Object[] objArr13 = null == true ? 1 : 0;
        final Object[] objArr14 = null == true ? 1 : 0;
        final Object[] objArr15 = null == true ? 1 : 0;
        final Object[] objArr16 = null == true ? 1 : 0;
        final Object[] objArr17 = null == true ? 1 : 0;
        final Object[] objArr18 = null == true ? 1 : 0;
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(new Gson(), GsonProtectorUtils.toJson(new Gson(), new Object(userId, userId2, str2, objArr, videoId, objArr2, secAuthorId, enterFrom2, str, authorId, authorOpenId, objArr3, objArr4, objArr5, objArr6, objArr7, objArr8, objArr9, objArr10, objArr11, objArr12, objArr13, productId, objArr14, objArr15, objArr16, objArr17, enterFrom, i4, i5, strLIZ, eComEntranceForm, i3, objArr18, shopId, innerProductScene) { // from class: X.0D2N

            @SerializedName("user_id")
            public String LIZ;

            @SerializedName("user_open_id")
            public String LIZIZ;

            @SerializedName("sec_user_id")
            public String LIZJ;

            @SerializedName("promotion_ids")
            public List<String> LIZLLL;

            @SerializedName("item_id")
            public String LJ;

            @SerializedName("video_id")
            public String LJFF;

            @SerializedName("sec_author_id")
            public String LJI;

            @SerializedName("enter_from")
            public String LJII;

            @SerializedName("meta_param")
            public String LJIIIIZZ;

            @SerializedName("author_id")
            public String LJIIIZ;

            @SerializedName("author_open_id")
            public String LJIIJ;

            @SerializedName("width")
            public Integer LJIIJJI;

            @SerializedName("height")
            public Integer LJIIL;

            @SerializedName("rank_id")
            public String LJIILIIL;

            @SerializedName("internal_feed_ab")
            public Integer LJIILJJIL;

            @SerializedName("source_type")
            public String LJIILL;

            @SerializedName("qianchuan_ab")
            public String LJIILLIIL;

            @SerializedName("use_new_price")
            public Integer LJIIZILJ;

            @SerializedName("cps_track")
            public String LJIJ;

            @SerializedName("user_addr_id")
            public String LJIJI;

            @SerializedName("marketing_channel")
            public String LJIJJ;

            @SerializedName("gps_on")
            public Integer LJIJJLI;

            @SerializedName("product_id")
            public String LJIL;

            @SerializedName("creative_id")
            public String LJJ;

            @SerializedName("promotion_id")
            public String LJJI;

            @SerializedName("inflow_meta_param")
            public String LJJIFFI;
            public final Map<String, String> LJJII;

            @SerializedName("video_page_source")
            public String LJJIII;

            @SerializedName("same_product_scene")
            public Integer LJJIIJ;

            @SerializedName("is_preload")
            public Integer LJJIIJZLJL;

            @SerializedName("agg_params")
            public String LJJIIZ;

            @SerializedName("ecom_entrance_form")
            public String LJJIIZI;

            @SerializedName("page_num")
            public Integer LJJIJ;

            @SerializedName("cursor")
            public String LJJIJIIJI;

            @SerializedName("shop_id")
            public String LJJIJIIJIL;

            @SerializedName("inner_product_scene")
            public InnerProductScene LJJIJIL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0D2N)) {
                    return false;
                }
                C0D2N c0d2n = (C0D2N) obj;
                return Intrinsics.areEqual(this.LIZ, c0d2n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d2n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d2n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d2n.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d2n.LJ) && Intrinsics.areEqual(this.LJFF, c0d2n.LJFF) && Intrinsics.areEqual(this.LJI, c0d2n.LJI) && Intrinsics.areEqual(this.LJII, c0d2n.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d2n.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0d2n.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0d2n.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0d2n.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0d2n.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0d2n.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0d2n.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0d2n.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0d2n.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0d2n.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0d2n.LJIJ) && Intrinsics.areEqual(this.LJIJI, c0d2n.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c0d2n.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c0d2n.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c0d2n.LJIL) && Intrinsics.areEqual(this.LJJ, c0d2n.LJJ) && Intrinsics.areEqual(this.LJJI, c0d2n.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c0d2n.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c0d2n.LJJII) && Intrinsics.areEqual(this.LJJIII, c0d2n.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c0d2n.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c0d2n.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c0d2n.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c0d2n.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c0d2n.LJJIJ) && Intrinsics.areEqual(this.LJJIJIIJI, c0d2n.LJJIJIIJI) && Intrinsics.areEqual(this.LJJIJIIJIL, c0d2n.LJJIJIIJIL) && Intrinsics.areEqual(this.LJJIJIL, c0d2n.LJJIJIL);
            }

            public final int hashCode() {
                String str3 = this.LIZ;
                int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                String str4 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
                List<String> list = this.LIZLLL;
                int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                String str6 = this.LJ;
                int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.LJFF;
                int iHashCode6 = (((((iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
                String str8 = this.LJIIIIZZ;
                int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.LJIIIZ;
                int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.LJIIJ;
                int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
                Integer num = this.LJIIJJI;
                int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.LJIIL;
                int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str11 = this.LJIILIIL;
                int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
                Integer num3 = this.LJIILJJIL;
                int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str12 = this.LJIILL;
                int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
                String str13 = this.LJIILLIIL;
                int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
                Integer num4 = this.LJIIZILJ;
                int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
                String str14 = this.LJIJ;
                int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
                String str15 = this.LJIJI;
                int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
                String str16 = this.LJIJJ;
                int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
                Integer num5 = this.LJIJJLI;
                int iHashCode20 = (iHashCode19 + (num5 == null ? 0 : num5.hashCode())) * 31;
                String str17 = this.LJIL;
                int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
                String str18 = this.LJJ;
                int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
                String str19 = this.LJJI;
                int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
                String str20 = this.LJJIFFI;
                int iHashCode24 = (iHashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
                Map<String, String> map2 = this.LJJII;
                int iHashCode25 = (iHashCode24 + (map2 == null ? 0 : map2.hashCode())) * 31;
                String str21 = this.LJJIII;
                int iHashCode26 = (iHashCode25 + (str21 == null ? 0 : str21.hashCode())) * 31;
                Integer num6 = this.LJJIIJ;
                int iHashCode27 = (iHashCode26 + (num6 == null ? 0 : num6.hashCode())) * 31;
                Integer num7 = this.LJJIIJZLJL;
                int iHashCode28 = (iHashCode27 + (num7 == null ? 0 : num7.hashCode())) * 31;
                String str22 = this.LJJIIZ;
                int iHashCode29 = (iHashCode28 + (str22 == null ? 0 : str22.hashCode())) * 31;
                String str23 = this.LJJIIZI;
                int iHashCode30 = (iHashCode29 + (str23 == null ? 0 : str23.hashCode())) * 31;
                Integer num8 = this.LJJIJ;
                int iHashCode31 = (iHashCode30 + (num8 == null ? 0 : num8.hashCode())) * 31;
                String str24 = this.LJJIJIIJI;
                int iHashCode32 = (iHashCode31 + (str24 == null ? 0 : str24.hashCode())) * 31;
                String str25 = this.LJJIJIIJIL;
                int iHashCode33 = (iHashCode32 + (str25 == null ? 0 : str25.hashCode())) * 31;
                InnerProductScene innerProductScene2 = this.LJJIJIL;
                return iHashCode33 + (innerProductScene2 != null ? innerProductScene2.hashCode() : 0);
            }

            public final String toString() {
                return "FullProductFlowGuessBody(userId=" + this.LIZ + ", userOpenId=" + this.LIZIZ + ", secUsrId=" + this.LIZJ + ", promotionIds=" + this.LIZLLL + ", itemId=" + this.LJ + ", videoId=" + this.LJFF + ", secAuthorId=" + this.LJI + ", enterFrom=" + this.LJII + ", metaParam=" + this.LJIIIIZZ + ", authorId=" + this.LJIIIZ + ", authorOpenId=" + this.LJIIJ + ", width=" + this.LJIIJJI + ", height=" + this.LJIIL + ", rankId=" + this.LJIILIIL + ", internalFeedAB=" + this.LJIILJJIL + ", sourceType=" + this.LJIILL + ", qianChuanAb=" + this.LJIILLIIL + ", useNewPrice=" + this.LJIIZILJ + ", cpsTrack=" + this.LJIJ + ", addressId=" + this.LJIJI + ", marketChannel=" + this.LJIJJ + ", gpsOn=" + this.LJIJJLI + ", productId=" + this.LJIL + ", creativeId=" + this.LJJ + ", promotionId=" + this.LJJI + ", inflowMetaParam=" + this.LJJIFFI + ", fieldMap=" + this.LJJII + ", videoPageSource=" + this.LJJIII + ", sameProductScene=" + this.LJJIIJ + ", isPreload=" + this.LJJIIJZLJL + ", aggParams=" + this.LJJIIZ + ", ecomEntranceForm=" + this.LJJIIZI + ", pageNum=" + this.LJJIJ + ", cursor=" + this.LJJIJIIJI + ", shopId=" + this.LJJIJIIJIL + ", innerProductScene=" + this.LJJIJIL + ')';
            }

            {
                Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                this.LIZ = userId;
                this.LIZIZ = userId2;
                this.LIZJ = str2;
                this.LIZLLL = objArr;
                this.LJ = videoId;
                this.LJFF = objArr2;
                this.LJI = secAuthorId;
                this.LJII = enterFrom2;
                this.LJIIIIZZ = str;
                this.LJIIIZ = authorId;
                this.LJIIJ = authorOpenId;
                this.LJIIJJI = objArr3;
                this.LJIIL = objArr4;
                this.LJIILIIL = objArr5;
                this.LJIILJJIL = objArr6;
                this.LJIILL = objArr7;
                this.LJIILLIIL = objArr8;
                this.LJIIZILJ = objArr9;
                this.LJIJ = objArr10;
                this.LJIJI = objArr11;
                this.LJIJJ = objArr12;
                this.LJIJJLI = objArr13;
                this.LJIL = productId;
                this.LJJ = objArr14;
                this.LJJI = objArr15;
                this.LJJIFFI = objArr16;
                this.LJJII = objArr17;
                this.LJJIII = enterFrom;
                this.LJJIIJ = i4;
                this.LJJIIJZLJL = i5;
                this.LJJIIZ = strLIZ;
                this.LJJIIZI = eComEntranceForm;
                this.LJJIJ = i3;
                this.LJJIJIIJI = objArr18;
                this.LJJIJIIJIL = shopId;
                this.LJJIJIL = innerProductScene;
            }
        }), JsonObject.class);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    jsonObject.addProperty(key, (String) value);
                } else if (value instanceof Number) {
                    jsonObject.addProperty(key, (Number) value);
                } else if (value instanceof Boolean) {
                    jsonObject.addProperty(key, (Boolean) value);
                } else if (value instanceof Character) {
                    jsonObject.addProperty(key, (Character) value);
                } else {
                    jsonObject.add(key, new JsonPrimitive(String.valueOf(value)));
                }
            }
        }
        InnerGuessULikeApi.LIZ.getClass();
        InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZJ;
        if (innerGuessULikeApi == null) {
            return;
        }
        Intrinsics.checkNotNull(jsonObject);
        Observable<String> observableFetchRecommendDataV2 = innerGuessULikeApi.fetchRecommendDataV2(jsonObject);
        if (observableFetchRecommendDataV2 == null || (observableSubscribeOn = observableFetchRecommendDataV2.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            return;
        }
        observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS885S0100000_1(callback, (Function1<? super Boolean, Unit>) 23), 61), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(185), 61));
    }

    @Override // com.bytedance.android.ec.innerflow.di.IProductFlowCallback
    public void logShowCartEntranceEvent(Context context, String str, JSONObject jSONObject, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C340260DFl c340260DFl = new C340260DFl();
        c340260DFl.a = str;
        if (jSONObject != null) {
            c340260DFl.appendParam(C337620D5h.LJJ(jSONObject));
        }
        c340260DFl.appendParam("inflow_cart_type", str2);
        C0D93.LIZJ(c340260DFl, context, null);
    }
}
