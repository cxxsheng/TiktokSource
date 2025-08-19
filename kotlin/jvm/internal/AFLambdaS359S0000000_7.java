package kotlin.jvm.internal;

import X.AbstractC326850Ckq;
import X.AbstractC335230CyM;
import X.AbstractC347910Ddi;
import X.AbstractC359310Dw6;
import X.C04WG;
import X.C0D0J;
import X.C0D2W;
import X.C0D92;
import X.C0DCT;
import X.C0DDY;
import X.C0DDZ;
import X.C0DE8;
import X.C0DUR;
import X.C0DUV;
import X.C0DWN;
import X.C0DX7;
import X.C0E26;
import X.C0E4D;
import X.C0E6Y;
import X.C10811044o;
import X.C1800406ud;
import X.C1800506ue;
import X.C19549111Tq;
import X.C323310Cf8;
import X.C323450CfM;
import X.C325570Cim;
import X.C325690Ciy;
import X.C326980Cl3;
import X.C327490Cls;
import X.C329550CpC;
import X.C330400CqZ;
import X.C333640Cvn;
import X.C334600CxL;
import X.C336210Czw;
import X.C339700DDh;
import X.C339740DDl;
import X.C339870DDy;
import X.C344170DUm;
import X.C344780DWv;
import X.C345080DXz;
import X.C347120DcR;
import X.C349810Dgm;
import X.C350250DhU;
import X.C351520DjX;
import X.C352120DkV;
import X.C353140Dm9;
import X.C357350Dsw;
import X.C357700DtV;
import X.C357840Dtj;
import X.C358160DuF;
import X.C361580Dzl;
import X.C363060E5d;
import X.C363700E7p;
import X.C420601dZ;
import X.C612510NtW;
import X.InterfaceC330490Cqi;
import X.InterfaceC350920DiZ;
import X.InterfaceC354600DoV;
import X.ViewOnAttachStateChangeListenerC357260Dsn;
import X.ViewOnAttachStateChangeListenerC358200DuJ;
import X.ViewOnClickListenerC361230DzC;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.impl.sku.log.SkuLog;
import com.bytedance.android.ec.common.impl.usertracker.ecmarketing.ECMUserActionTrackerManager;
import com.bytedance.android.ec.common.impl.usertracker.ecmarketing.model.RecordActionResponse;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOptImageHelper;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.hybrid.events.DidApplyCouponEvent;
import com.bytedance.android.ec.core.hybrid.events.NotifyCouponStateEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.sku.CommonMarqueeView;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.api.ResponseExtensionKt;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.preload.SlcExprPreloaderKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.livesdk.livecommerce.room.model.ShortTouchCouponMsgEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.commentv2.view.CommentLynxCardView;
import com.bytedance.android.shopping.anchorv3.dualstream.holders.DualNpsItemVH;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamState;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadState;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchasePageComponentDTO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto.MatchPurchaseResponseDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.GroupInfoResponse;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.collect.slice.CollectYataTemplateManager;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.TopMainProductView;
import com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils;
import com.bytedance.android.shopping.feed.viewholder.DeletedMainProductCardVH;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedState;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.container.CartTemplateMgr;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.slice.viewmanagers.HeaderTabVM;
import com.bytedance.android.shopping.new_cart.slice.widgets.CounterView;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonTemplateManager;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OrderListOftenBuyListViewManager;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayoutViewManager;
import com.bytedance.android.shopping.sameproduct.viewholder.SameProductTitleVH;
import com.bytedance.android.shopping.sameproduct.viewholder.SimilarApiErrorVH;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductState;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductState;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.android.shopping.sku.inner.container.SkuYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.sku.inner.container.SkuYataState;
import com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse;
import com.bytedance.android.shopping.slice.elements.autolocationview.PdpAutoLocationView;
import com.bytedance.android.shopping.slice.elements.liveplayer.SlcPdpLivePlayerView;
import com.bytedance.android.shopping.slice.elements.overlay.PDPOverLayVG;
import com.bytedance.android.shopping.slice.elements.shoprecommend.PdpShopRecScrollViewManager;
import com.bytedance.android.shopping.store.slicecard.viewmanager.ShopPriceViewManager;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Corners;
import com.bytedance.commerce.base.drawable.model.Shape;
import com.bytedance.commerce.base.drawable.model.Size;
import com.bytedance.commerce.base.drawable.model.Stroke;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FlsInviteFriendResp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundXTokenResponseV2;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.model.AuthAppListResponse;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateHistoryData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class AFLambdaS359S0000000_7 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(359);
    public final int $t;

    public static AFLambdaS359S0000000_7 get$arr$(int i) {
        AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = (AFLambdaS359S0000000_7) arr$.get(i);
        if (aFLambdaS359S0000000_7 != null) {
            return aFLambdaS359S0000000_7;
        }
        arr$.compareAndSet(i, null, new AFLambdaS359S0000000_7(i));
        return (AFLambdaS359S0000000_7) arr$.get(i);
    }

    public static final Object invoke$313(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return obj;
    }

    public static final Object invoke$314(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return obj;
    }

    public static final Object invoke$316(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS359S0000000_7(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        CollectYataTemplateManager.LIZ = (C357350Dsw) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((BaseMetricsEvent) obj).newPost();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((BaseMetricsEvent) obj).newPost();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((BaseMetricsEvent) obj).newPost();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((BaseMetricsEvent) obj).newPost();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Object[] p = (Object[]) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return p;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((BaseMetricsEvent) obj).newPost();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewGroupManager<SlcItemView>(it) { // from class: X.0DwS
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "templateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new SlcItemView(context, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInstantRevisionRecommendData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        GroupInfoResponse it = (GroupInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixTextSizeRatio(0.5f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJJLI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHeadV2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGalleryVO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C330400CqZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DraweeController controller = (DraweeController) obj;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Lazy<Field> lazy = PdpMessageOptImageHelper.LJ;
        C345080DXz.LIZ(controller, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C330400CqZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C357350Dsw c357350Dsw = CollectYataTemplateManager.LIZ;
        CollectYataTemplateManager.LIZIZ = (C357350Dsw) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C0E4D>(it) { // from class: X.0E4C
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0E4D(context);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                String str;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("videos_v2");
                if ((obj2 instanceof Map) && obj2 != null) {
                    Object obj3 = props.get("play_btn_url");
                    if ((obj3 instanceof String) && (str = (String) obj3) != null) {
                        C0E4D view = getView();
                        view.getClass();
                        try {
                            ECCommentVideo eCCommentVideo = (ECCommentVideo) GsonUtil.fromJson(ECHybridGsonUtilKt.toJSONString(obj2), ECCommentVideo.class);
                            if (eCCommentVideo != null) {
                                view.LIZIZ(eCCommentVideo, str);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.v.customslice.CommentSliceVideoView", "updateProps", "org/json/JSONException", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new JediSimpleViewHolder<C0DCT<C0DE8>>(parent) { // from class: X.0DJb
            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(parent, "viewGroup");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                super(new C08N4(context));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
            /* JADX WARN: Type inference failed for: r6v2, types: [X.06Uv, android.view.View, com.bytedance.android.ec.core.widget.flow.FlowLayout, com.bytedance.android.ec.core.widget.flow.TagFlowLayout] */
            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(X.C0DCT<X.C0DE8> r19) {
                /*
                    Method dump skipped, instructions count: 546
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C341200DJb.onBind(java.lang.Object):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct service = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        String title = service.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct it = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct it = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct it = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct it = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct service = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        String title = service.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct service = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        String title = service.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((Boolean) obj).booleanValue();
        PdpMessageOpt.LIZLLL = null;
        PdpMessageOpt.LIZJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct service = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        String title = service.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionProductServiceStruct it = (PromotionProductServiceStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ((Boolean) obj).booleanValue();
        PdpMessageOpt.LIZLLL = null;
        PdpMessageOpt.LIZJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        FeedbackBoardDataUtils.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IVmSdkService iVmSdkService = (IVmSdkService) obj;
        if (iVmSdkService != null) {
            iVmSdkService.LIZ("pdp_vmsdk_pendant");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText("元");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText("元");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ViewOnAttachStateChangeListenerC358200DuJ(it, CartTemplateMgr.currentAdapterComponentProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final Function0<CartSliceCustomWidgetAdapterComponent> function0 = CartTemplateMgr.currentAdapterComponentProvider;
        return new BaseSlcViewManager<CounterView>(it, function0) { // from class: X.0Dz5
            public final Function0<CartSliceCustomWidgetAdapterComponent> H4;
            public int I4;
            public String J4;
            public int K4;
            public String L4;
            public int M4;
            public boolean N4;
            public String O4;
            public int P4;
            public boolean Q4;

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                C357620DtN c357620DtN;
                Intrinsics.checkNotNullParameter(context, "context");
                CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke = this.H4.invoke();
                C360930Dyi c360930Dyi = null;
                if (cartSliceCustomWidgetAdapterComponentInvoke != null) {
                    c357620DtN = cartSliceCustomWidgetAdapterComponentInvoke.LJI;
                } else {
                    c357620DtN = null;
                }
                CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke2 = this.H4.invoke();
                if (cartSliceCustomWidgetAdapterComponentInvoke2 != null) {
                    c360930Dyi = cartSliceCustomWidgetAdapterComponentInvoke2.LIZIZ;
                }
                CounterView counterView = new CounterView(context, c357620DtN, c360930Dyi);
                counterView.LIZLLL(getTemplateContext().getRenderContext().getDisplayMetrics());
                return counterView;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                boolean z;
                boolean z2;
                Function1<Boolean, Unit> function1;
                int iIntValue;
                Boolean bool;
                Number number;
                Number number2;
                String str;
                String str2;
                Number number3;
                String str3;
                Intrinsics.checkNotNullParameter(props, "props");
                Iterator<Map.Entry<String, ? extends Object>> it2 = props.entrySet().iterator();
                while (true) {
                    boolean zBooleanValue = false;
                    iIntValue = 0;
                    int iIntValue2 = 0;
                    z = false;
                    boolean z3 = false;
                    iIntValue = 0;
                    int iIntValue3 = 0;
                    iIntValue = 0;
                    int iIntValue4 = 0;
                    zBooleanValue = false;
                    if (it2.hasNext()) {
                        Map.Entry<String, ? extends Object> next = it2.next();
                        String key = next.getKey();
                        String str4 = "";
                        switch (key.hashCode()) {
                            case -1648597450:
                                if (!key.equals("min_limit_toast")) {
                                    break;
                                } else {
                                    Object value = next.getValue();
                                    if ((value instanceof String) && (str3 = (String) value) != null) {
                                        str4 = str3;
                                    }
                                    this.J4 = str4;
                                    break;
                                }
                            case -1285004149:
                                if (!key.equals("quantity")) {
                                    break;
                                } else {
                                    Object value2 = next.getValue();
                                    if ((value2 instanceof Number) && (number3 = (Number) value2) != null) {
                                        iIntValue2 = number3.intValue();
                                    }
                                    this.M4 = iIntValue2;
                                    break;
                                }
                                break;
                            case -538158520:
                                if (!key.equals("max_limit_toast")) {
                                    break;
                                } else {
                                    Object value3 = next.getValue();
                                    if ((value3 instanceof String) && (str2 = (String) value3) != null) {
                                        str4 = str2;
                                    }
                                    this.L4 = str4;
                                    break;
                                }
                            case -320275964:
                                if (!key.equals("counter_edit_status")) {
                                    break;
                                } else {
                                    this.P4 = C0DZ4.LJFF(next.getValue(), 0);
                                    break;
                                }
                            case -113151983:
                                if (!key.equals("invalid_update")) {
                                    break;
                                } else {
                                    Object value4 = next.getValue();
                                    if ((value4 instanceof String) && (str = (String) value4) != null) {
                                        z3 = Boolean.parseBoolean(str);
                                    }
                                    this.Q4 = z3;
                                    break;
                                }
                                break;
                            case 107876:
                                if (!key.equals("max")) {
                                    break;
                                } else {
                                    Object value5 = next.getValue();
                                    if ((value5 instanceof Number) && (number2 = (Number) value5) != null) {
                                        iIntValue3 = number2.intValue();
                                    }
                                    this.K4 = iIntValue3;
                                    break;
                                }
                                break;
                            case 108114:
                                if (!key.equals("min")) {
                                    break;
                                } else {
                                    Object value6 = next.getValue();
                                    if ((value6 instanceof Number) && (number = (Number) value6) != null) {
                                        iIntValue4 = number.intValue();
                                    }
                                    this.I4 = iIntValue4;
                                    break;
                                }
                            case 20361897:
                                if (!key.equals("counter_active")) {
                                    break;
                                } else {
                                    Object value7 = next.getValue();
                                    if ((value7 instanceof Boolean) && (bool = (Boolean) value7) != null) {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                    this.N4 = zBooleanValue;
                                    break;
                                }
                            case 1753008747:
                                if (!key.equals("product_id")) {
                                    break;
                                } else {
                                    this.O4 = String.valueOf(next.getValue());
                                    break;
                                }
                        }
                    } else {
                        final CounterView view = getView();
                        boolean z4 = this.N4;
                        int i = this.M4;
                        int i2 = this.I4;
                        int i3 = this.K4;
                        String minLimitToast = this.J4;
                        String maxLimitToast = this.L4;
                        String productId = this.O4;
                        int i4 = this.P4;
                        boolean z5 = this.Q4;
                        view.getClass();
                        Intrinsics.checkNotNullParameter(minLimitToast, "minLimitToast");
                        Intrinsics.checkNotNullParameter(maxLimitToast, "maxLimitToast");
                        Intrinsics.checkNotNullParameter(productId, "productId");
                        if (view.e && !z4) {
                            Integer numLIZ = C358900DvR.LIZ(view.r.getText().toString());
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            } else {
                                iIntValue = i2;
                            }
                            view.LJ(iIntValue);
                        }
                        view.l = i4;
                        if (z4) {
                            if (view.o.getVisibility() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            view.o.setVisibility(0);
                            view.f7198m.setVisibility(8);
                            C357620DtN c357620DtN = view.c;
                            if (c357620DtN != null && (function1 = c357620DtN.LIZLLL) != null) {
                                function1.invoke(Boolean.TRUE);
                            }
                            if (z2 && AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Dz9
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImageView imageView = view.q;
                                        imageView.setFocusable(true);
                                        imageView.requestFocus();
                                        imageView.setImportantForAccessibility(1);
                                        imageView.performAccessibilityAction(64, null);
                                        imageView.sendAccessibilityEvent(32768);
                                    }
                                });
                            }
                        } else {
                            view.o.setVisibility(8);
                            view.f7198m.setVisibility(0);
                        }
                        if (view.e != z4) {
                            view.requestLayout();
                            view.invalidate();
                        }
                        view.e = z4;
                        view.f = i;
                        view.g = i2;
                        view.h = i3;
                        view.i = minLimitToast;
                        view.j = maxLimitToast;
                        view.k = productId;
                        view.f7199t = z5;
                        view.LJFF(i);
                        if (view.g < view.f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (view.f7199t) {
                                view.p.setImageResource(R.drawable.__res_0x7f080f10);
                            } else {
                                view.p.setImageResource(R.drawable.__res_0x7f080f0f);
                            }
                            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                            C360400Dxr.LJII(view.p, "button", "减少商品数量", false);
                        } else {
                            if (view.f7199t) {
                                view.p.setImageResource(R.drawable.__res_0x7f080f0e);
                            } else {
                                view.p.setImageResource(R.drawable.__res_0x7f080f0d);
                            }
                            C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                            ImageView imageView = view.p;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(view.f);
                            sb.append("为最小数量, 不可减少");
                            C360400Dxr.LJII(imageView, "button", StringBuilderCache.release(sb), false);
                        }
                        if (view.f < view.h) {
                            if (view.f7199t) {
                                view.q.setImageResource(R.drawable.__res_0x7f080f14);
                            } else {
                                view.q.setImageResource(R.drawable.__res_0x7f080f13);
                            }
                            C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                            C360400Dxr.LJII(view.q, "button", "增加商品数量", false);
                        } else {
                            if (view.f7199t) {
                                view.q.setImageResource(R.drawable.__res_0x7f080f12);
                            } else {
                                view.q.setImageResource(R.drawable.__res_0x7f080f11);
                            }
                            C360400Dxr c360400Dxr4 = C360400Dxr.LIZ;
                            ImageView imageView2 = view.q;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(view.f);
                            sb2.append("为最大数量, 不可增加");
                            C360400Dxr.LJII(imageView2, "button", StringBuilderCache.release(sb2), false);
                        }
                        if (z5) {
                            TextView textView = view.n;
                            C337470D4s.LJFF(textView, textView.getPaint(), LivePhotoEditExperiments.DEFAULT);
                            view.n.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060a12));
                            EditText editText = view.r;
                            C337470D4s.LJFF(editText, editText.getPaint(), LivePhotoEditExperiments.DEFAULT);
                            return;
                        }
                        return;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                Intrinsics.checkNotNullParameter(function0, "provider");
                this.H4 = function0;
                this.J4 = "";
                this.L4 = "";
                this.O4 = "";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void applyLayout(int i, int i2, int i3, int i4) {
                super.applyLayout(i, i2, i3, i4);
                getView().LIZJ(this);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C0DUR>(it) { // from class: X.0DUT
            public final SlcTemplateContext H4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                this.H4 = it;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0DUR(context, this.H4);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Number number;
                long jCurrentTimeMillis;
                long jLongValue;
                String str;
                Map<String, ? extends Object> map;
                int iIntValue;
                Number number2;
                Number number3;
                Number number4;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("count_down_seconds");
                if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
                    long jLongValue2 = number.longValue();
                    Object obj3 = props.get("native_origin_count_time_stamp");
                    if ((obj3 instanceof Number) && (number4 = (Number) obj3) != null) {
                        jCurrentTimeMillis = number4.longValue() * 1000;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    Object obj4 = props.get("count_down_type");
                    if ((obj4 instanceof Number) && (number3 = (Number) obj4) != null) {
                        jLongValue = number3.longValue();
                    } else {
                        jLongValue = 1;
                    }
                    Object obj5 = props.get("font_color");
                    if (!(obj5 instanceof String) || (str = (String) obj5) == null) {
                        str = "#BF161823";
                    }
                    Object obj6 = props.get("suffix_text");
                    if (obj6 instanceof Map) {
                        map = (Map) obj6;
                    } else {
                        map = null;
                    }
                    Object obj7 = props.get("font_size");
                    if ((obj7 instanceof Number) && (number2 = (Number) obj7) != null) {
                        iIntValue = number2.intValue();
                    } else {
                        iIntValue = 14;
                    }
                    getView().LIZLLL(iIntValue, jLongValue2, jCurrentTimeMillis, jLongValue, str, map, C0DZ4.LJFF(props.get("count_down_zero_action"), 2));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new HeaderTabVM(it, CartTemplateMgr.currentAdapterComponentProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C1800406ud>(it) { // from class: X.0DtS
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FrameLayout(context) { // from class: X.06ud
                    public final RotateAnimation a;
                    public boolean b;

                    @Override // android.view.ViewGroup, android.view.View
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.a.cancel();
                        this.b = false;
                    }

                    @Override // android.view.View
                    public void setVisibility(int i) {
                        super.setVisibility(i);
                        if (i == 0) {
                            if (!this.b) {
                                this.b = true;
                                this.a.start();
                                return;
                            }
                            return;
                        }
                        this.a.cancel();
                        this.b = false;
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.CartCircleLoadingView", "com_bytedance_android_shopping_new_cart_slice_widgets_CartCircleLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        ImageView imageView = new ImageView(context);
                        imageView.setAnimation(AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0102b9));
                        imageView.setImageResource(R.drawable.__res_0x7f080150);
                        imageView.setBackgroundColor(0);
                        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                        this.a = rotateAnimation;
                        rotateAnimation.setRepeatCount(-1);
                        rotateAnimation.setDuration(1000L);
                        rotateAnimation.setInterpolator(new LinearInterpolator());
                        imageView.setAnimation(rotateAnimation);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                        if (!this.b) {
                            this.b = true;
                            rotateAnimation.start();
                        }
                    }
                };
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateStyle(Map<String, ? extends Object> styles) {
                Intrinsics.checkNotNullParameter(styles, "styles");
                super.onUpdateStyle(styles);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final Function0<CartSliceCustomWidgetAdapterComponent> function0 = CartTemplateMgr.currentAdapterComponentProvider;
        return new BaseSlcViewManager<C325690Ciy>(it, function0) { // from class: X.0Ctr
            public final Function0<CartSliceCustomWidgetAdapterComponent> H4;

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C325690Ciy(context);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                final String str;
                String str2;
                Lifecycle lifecycle;
                View hybridView;
                ComponentActivity componentActivity;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("schema");
                Object obj3 = null;
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Object obj4 = props.get("config");
                if (obj4 instanceof String) {
                    str2 = (String) obj4;
                } else {
                    str2 = null;
                }
                Object obj5 = props.get("loadFromCache");
                if (obj5 instanceof String) {
                    obj3 = obj5;
                }
                if (Intrinsics.areEqual(obj3, ProfileManager.VERSION)) {
                    return;
                }
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str2);
                final C325690Ciy view = getView();
                final Function0<CartSliceCustomWidgetAdapterComponent> function02 = this.H4;
                view.getClass();
                if (str != null && str.length() != 0 && jSONObjectOrNull != null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string, jSONObjectOrNull);
                    String string2 = Uri.parse(str).buildUpon().appendQueryParameter("mega_object_id", string).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(view);
                    view.setVisibility(0);
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.0Cts
                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onFirstScreen(View view2) {
                            IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view2);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onRuntimeReady(View view2) {
                            IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view2);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onLoadSuccess(View lynxView) {
                            final View hybridView2;
                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                            final C325690Ciy c325690Ciy = view;
                            TimonTransmit.android_view_View_post(c325690Ciy, new Runnable() { // from class: X.0Ctt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c325690Ciy.requestLayout();
                                    c325690Ciy.invalidate();
                                }
                            });
                            IECLiveHybridComponent iECLiveHybridComponent = view.c;
                            if (iECLiveHybridComponent != null && (hybridView2 = iECLiveHybridComponent.getHybridView()) != null) {
                                final Function0<CartSliceCustomWidgetAdapterComponent> function03 = function02;
                                final String str3 = str;
                                final ViewTreeObserver viewTreeObserver = hybridView2.getViewTreeObserver();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0D6f
                                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                    public final void onGlobalLayout() {
                                        float fFloatValue;
                                        C357620DtN c357620DtN;
                                        Function1<Integer, Unit> function1;
                                        C357620DtN c357620DtN2;
                                        Function1<Integer, Unit> function12;
                                        Float currentFontScale;
                                        int height = hybridView2.getHeight();
                                        if (height > 0) {
                                            if (viewTreeObserver.isAlive()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                                            }
                                            Function0<CartSliceCustomWidgetAdapterComponent> function04 = function03;
                                            if (function04 != null) {
                                                String str4 = str3;
                                                if (CartSettingUtils.LIZIZ() && (currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale()) != null) {
                                                    fFloatValue = currentFontScale.floatValue();
                                                } else {
                                                    fFloatValue = 1.0f;
                                                }
                                                int iCoerceAtMost = (int) (((60 * fFloatValue) * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels)) / 375.0f);
                                                if (C337620D5h.LIZJ(str4)) {
                                                    int i = (int) ((r4 * 12) / 375.0f);
                                                    CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke = function04.invoke();
                                                    if (cartSliceCustomWidgetAdapterComponentInvoke != null && (c357620DtN2 = cartSliceCustomWidgetAdapterComponentInvoke.LJI) != null && (function12 = c357620DtN2.LJ) != null) {
                                                        function12.invoke(Integer.valueOf(iCoerceAtMost + i + height));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke2 = function04.invoke();
                                                if (cartSliceCustomWidgetAdapterComponentInvoke2 == null || (c357620DtN = cartSliceCustomWidgetAdapterComponentInvoke2.LJI) == null || (function1 = c357620DtN.LJ) == null) {
                                                    return;
                                                }
                                                function1.invoke(Integer.valueOf(iCoerceAtMost));
                                            }
                                        }
                                    }
                                });
                            }
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onInnerFallback(int i, String str3) {
                            IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onLoadFailed(View view2, String str3) {
                            IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, view2, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onPageFinished(View view2, String str3) {
                            IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view2, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onPageStart(View view2, String str3) {
                            IECLiveHybridCallback.DefaultImpls.onPageStart(this, view2, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final boolean onFallback(int i, String str3) {
                            return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onTemplateLoaded(View view2, boolean z) {
                            IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view2, z);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onReceivedError(View view2, String str3, String str4) {
                            IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view2, str3, str4);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final void onTemplateLoaded(View view2, boolean z, String str3) {
                            IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view2, z, str3);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                        public final boolean enableInvoke(String str3, JSONObject jSONObject, String str4) {
                            return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str3, jSONObject, str4);
                        }
                    };
                    ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                    if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                        lifecycle = componentActivity.getLifecycle();
                    } else {
                        lifecycle = null;
                    }
                    IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, string2, null, null, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
                    view.c = iECLiveHybridComponentCreateLiveHybridComponent;
                    if (iECLiveHybridComponentCreateLiveHybridComponent != null && (hybridView = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView()) != null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 8388613;
                        view.addView(hybridView, layoutParams);
                        return;
                    }
                    return;
                }
                view.setVisibility(8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                Intrinsics.checkNotNullParameter(function0, "provider");
                this.H4 = function0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ECCartMonitorReporter.LJ.LIZ += ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new OrderListTabLayoutViewManager(it, OrderCommonTemplateManager.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new OrderListOftenBuyListViewManager(it, OrderCommonTemplateManager.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = ECSettingKeys.getEC_ORDER_CREATE_SLICE_RENDER_INFO();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C0E26 it = (C0E26) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "||";
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = ECSettingKeys.getEC_ORDER_CREATE_SLICE_RENDER_INFO();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C0D92(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SimilarApiErrorVH(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SameProductTitleVH(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C350250DhU it = (C350250DhU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((String) obj, "sku_params_ultimate"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PdpShopRecScrollViewManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<PDPOverLayVG>(it) { // from class: X.0CgW
            public PDPOverLayVG H4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return super.LIZIZ(event);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                PDPOverLayVG pDPOverLayVG = new PDPOverLayVG(context);
                pDPOverLayVG.setSlcDisplayMetrics(getTemplateContext().getRenderContext().getDisplayMetrics());
                this.H4 = pDPOverLayVG;
                return pDPOverLayVG;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUpdateProp(java.util.Map<java.lang.String, ? extends java.lang.Object> r13) {
                /*
                    r12 = this;
                    java.lang.String r0 = "props"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    com.bytedance.android.shopping.slice.elements.overlay.PDPOverLayVG r4 = r12.H4
                    if (r4 == 0) goto Ldd
                    X.0CgR r0 = r4.f
                    if (r0 != 0) goto Ldd
                    java.lang.String r0 = "specification_hint"
                    java.lang.Object r5 = r13.get(r0)
                    boolean r0 = r5 instanceof java.lang.String
                    r3 = 0
                    if (r0 == 0) goto Lab
                    java.lang.String r5 = (java.lang.String) r5
                L1a:
                    java.lang.String r0 = "specifications"
                    java.lang.Object r1 = r13.get(r0)
                    java.util.List r1 = (java.util.List) r1
                    if (r1 == 0) goto Laf
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r8.<init>(r0)
                    java.util.Iterator r11 = r1.iterator()
                L33:
                    boolean r0 = r11.hasNext()
                    if (r0 == 0) goto Lae
                    java.lang.Object r1 = r11.next()
                    boolean r0 = r1 instanceof java.util.Map
                    if (r0 == 0) goto La8
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 == 0) goto La9
                    java.lang.String r0 = "information"
                    java.lang.Object r7 = r1.get(r0)
                L4b:
                    boolean r0 = r7 instanceof java.lang.String
                    if (r0 == 0) goto La6
                    java.lang.String r7 = (java.lang.String) r7
                L51:
                    if (r1 == 0) goto La4
                    java.lang.String r0 = "picture"
                    java.lang.Object r10 = r1.get(r0)
                L59:
                    boolean r0 = r10 instanceof java.util.Map
                    if (r0 == 0) goto La2
                    java.util.Map r10 = (java.util.Map) r10
                    if (r10 == 0) goto La2
                    X.0CV6 r6 = new X.0CV6
                    java.lang.String r0 = "url"
                    java.lang.Object r9 = r10.get(r0)
                    boolean r0 = r9 instanceof java.lang.String
                    if (r0 == 0) goto La0
                    java.lang.String r9 = (java.lang.String) r9
                L6f:
                    java.lang.String r0 = "width"
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.Integer r0 = X.C0DZ4.LJII(r0)
                    r2 = 100
                    if (r0 == 0) goto L9d
                    int r1 = r0.intValue()
                L81:
                    java.lang.String r0 = "height"
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.Integer r0 = X.C0DZ4.LJII(r0)
                    if (r0 == 0) goto L91
                    int r2 = r0.intValue()
                L91:
                    r6.<init>(r9, r1, r2)
                L94:
                    X.0CUr r0 = new X.0CUr
                    r0.<init>(r7, r6)
                    r8.add(r0)
                    goto L33
                L9d:
                    r1 = 100
                    goto L81
                La0:
                    r9 = r3
                    goto L6f
                La2:
                    r6 = r3
                    goto L94
                La4:
                    r10 = r3
                    goto L59
                La6:
                    r7 = r3
                    goto L51
                La8:
                    r1 = r3
                La9:
                    r7 = r3
                    goto L4b
                Lab:
                    r5 = r3
                    goto L1a
                Lae:
                    r3 = r8
                Laf:
                    if (r5 == 0) goto Ldd
                    if (r3 == 0) goto Ldd
                    android.content.Context r2 = r4.getContext()
                    X.0CgC r1 = new X.0CgC
                    com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r0 = r4.c
                    r1.<init>(r2, r3, r0)
                    android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
                    r3 = -2
                    r0.<init>(r3, r3)
                    r4.addView(r1, r0)
                    android.content.Context r1 = r4.getContext()
                    X.0CgR r2 = new X.0CgR
                    com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r0 = r4.c
                    r2.<init>(r1, r5, r0)
                    r4.f = r2
                    android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
                    r0 = -1
                    r1.<init>(r3, r0)
                    r4.addView(r2, r1)
                Ldd:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C324170CgW.onUpdateProp(java.util.Map):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<SlcPdpLivePlayerView>(it) { // from class: X.0DV3
            public final SlcTemplateContext H4;
            public SlcPdpLivePlayerView I4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcContext");
                this.H4 = it;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterCreateView(View view) {
                SlcPdpLivePlayerView view2 = (SlcPdpLivePlayerView) view;
                Intrinsics.checkNotNullParameter(view2, "view");
                super.onAfterCreateView(view2);
                this.I4 = view2;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                LifecycleOwner lifecycleOwner;
                Intrinsics.checkNotNullParameter(context, "context");
                Object service = this.H4.getRenderContext().getService(AnchorV4VM.class);
                LifecycleOwner lifecycleOwner2 = null;
                if (!(service instanceof AnchorV4VM)) {
                    service = null;
                }
                AnchorV4VM anchorV4VM = (AnchorV4VM) service;
                if (anchorV4VM != null && (lifecycleOwner = anchorV4VM.C2) != null) {
                    lifecycleOwner2 = lifecycleOwner;
                } else if (context instanceof LifecycleOwner) {
                    lifecycleOwner2 = (LifecycleOwner) context;
                }
                return new SlcPdpLivePlayerView(context, lifecycleOwner2);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Map map;
                SlcPdpLivePlayerView slcPdpLivePlayerView;
                String str;
                String str2;
                Object obj2;
                Map map2;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj3 = props.get("live_info");
                String str3 = null;
                if ((obj3 instanceof Map) && (map = (Map) obj3) != null && (slcPdpLivePlayerView = this.I4) != null) {
                    Object obj4 = map.get("room_id");
                    if (obj4 instanceof String) {
                        str = (String) obj4;
                    } else {
                        str = null;
                    }
                    Object obj5 = map.get("stream_data");
                    if (obj5 instanceof String) {
                        str2 = (String) obj5;
                    } else {
                        str2 = null;
                    }
                    Object obj6 = map.get("cover");
                    if ((obj6 instanceof Map) && (map2 = (Map) obj6) != null) {
                        obj2 = map2.get("src");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof String) {
                        str3 = (String) obj2;
                    }
                    C0DV4 c0dv4 = new C0DV4(str2, str, str3);
                    if (!Intrinsics.areEqual(c0dv4, slcPdpLivePlayerView.e)) {
                        slcPdpLivePlayerView.e = c0dv4;
                        if (str3 != null) {
                            ImageHelper.LJ(slcPdpLivePlayerView.c, str3, new C1886380z4z("ec_detail", "ec_store_live_cover_image"), null, null, 120);
                            slcPdpLivePlayerView.setVisibility(0);
                        }
                        if (ViewCompat.isAttachedToWindow(slcPdpLivePlayerView)) {
                            slcPdpLivePlayerView.LIZJ(c0dv4);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C323450CfM>(it) { // from class: X.0CgX
            public final SlcTemplateContext H4;

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcContext");
                this.H4 = it;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Object service = this.H4.getRenderContext().getService(AnchorV4VM.class);
                if (!(service instanceof AnchorV4VM)) {
                    service = null;
                }
                C323450CfM c323450CfM = new C323450CfM(context, (AnchorV4VM) service);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c323450CfM, new ViewGroup.LayoutParams(-1, -1));
                return c323450CfM;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C323310Cf8>(it) { // from class: X.0CiC
            public C323310Cf8 H4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterCreateView(View view) {
                C323310Cf8 view2 = (C323310Cf8) view;
                Intrinsics.checkNotNullParameter(view2, "view");
                super.onAfterCreateView(view2);
                this.H4 = view2;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C323310Cf8 c323310Cf8 = new C323310Cf8(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c323310Cf8, new ViewGroup.LayoutParams(-1, -1));
                return c323310Cf8;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Map map;
                String str;
                Boolean bool;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                int i;
                Boolean bool2;
                Integer num;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("lottie_config");
                String str2 = null;
                if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                    Object obj3 = map.get("source");
                    if ((obj3 instanceof String) && (str = (String) obj3) != null) {
                        Object obj4 = map.get("loop_enable");
                        if (obj4 instanceof Boolean) {
                            bool = (Boolean) obj4;
                        } else {
                            bool = null;
                        }
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Object obj5 = map.get("type");
                        if ((obj5 instanceof Integer) && (num = (Integer) obj5) != null) {
                            num.intValue();
                        }
                        Object obj6 = props.get("animating");
                        if ((obj6 instanceof Boolean) && (bool2 = (Boolean) obj6) != null) {
                            zBooleanValue2 = bool2.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        Object obj7 = props.get("static_img_url");
                        if (obj7 instanceof String) {
                            str2 = (String) obj7;
                        }
                        final C323310Cf8 c323310Cf8 = this.H4;
                        if (c323310Cf8 != null) {
                            C325230CiE c325230CiE = new C325230CiE(zBooleanValue, str);
                            if (c323310Cf8.getChildCount() == 0) {
                                ECLottieAnimationView eCLottieAnimationView = new ECLottieAnimationView(c323310Cf8.getContext());
                                c323310Cf8.c = eCLottieAnimationView;
                                eCLottieAnimationView.setAnimation(c325230CiE.LIZIZ);
                                eCLottieAnimationView.setImageAssetsFolder("images");
                                eCLottieAnimationView.setBackgroundColor(-1);
                                if (c325230CiE.LIZ) {
                                    i = -1;
                                } else {
                                    i = 0;
                                }
                                eCLottieAnimationView.setRepeatCount(i);
                                eCLottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0CiD
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ECLottieAnimationView eCLottieAnimationView2 = c323310Cf8.c;
                                        if (eCLottieAnimationView2 != null) {
                                            eCLottieAnimationView2.setVisibility(4);
                                        }
                                        ECDraweeView eCDraweeView = c323310Cf8.d;
                                        if (eCDraweeView != null) {
                                            eCDraweeView.setVisibility(0);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ECLottieAnimationView eCLottieAnimationView2 = c323310Cf8.c;
                                        if (eCLottieAnimationView2 != null) {
                                            eCLottieAnimationView2.setVisibility(4);
                                        }
                                        ECDraweeView eCDraweeView = c323310Cf8.d;
                                        if (eCDraweeView != null) {
                                            eCDraweeView.setVisibility(0);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ECLottieAnimationView eCLottieAnimationView2 = c323310Cf8.c;
                                        if (eCLottieAnimationView2 != null) {
                                            eCLottieAnimationView2.setVisibility(0);
                                        }
                                        ECDraweeView eCDraweeView = c323310Cf8.d;
                                        if (eCDraweeView != null) {
                                            eCDraweeView.setVisibility(4);
                                        }
                                    }
                                });
                                eCLottieAnimationView.setVisibility(4);
                                c323310Cf8.addView(eCLottieAnimationView, -1, -1);
                                if (str2 != null) {
                                    Context context = c323310Cf8.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
                                    c323310Cf8.d = eCDraweeView;
                                    eCDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                                    ImageHelper.LJ(eCDraweeView, str2, null, null, null, 120);
                                    c323310Cf8.addView(eCDraweeView, -1, -1);
                                }
                            }
                            if (zBooleanValue2) {
                                ECLottieAnimationView eCLottieAnimationView2 = c323310Cf8.c;
                                if (eCLottieAnimationView2 != null) {
                                    eCLottieAnimationView2.setVisibility(0);
                                }
                                ECLottieAnimationView eCLottieAnimationView3 = c323310Cf8.c;
                                if (eCLottieAnimationView3 != null) {
                                    eCLottieAnimationView3.playAnimation();
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewGroupManager<C325570Cim>(it) { // from class: X.0Cil
            public C325570Cim M4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterCreateView(View view) {
                C325570Cim view2 = (C325570Cim) view;
                Intrinsics.checkNotNullParameter(view2, "view");
                super.onAfterCreateView(view2);
                this.M4 = view2;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C325570Cim c325570Cim = new C325570Cim(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c325570Cim, new ViewGroup.LayoutParams(-2, -2));
                return c325570Cim;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                List<Map> list;
                Boolean bool;
                Number number;
                float fFloatValue;
                float fFloatValue2;
                Number number2;
                Number number3;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("animates");
                if ((obj2 instanceof List) && (list = (List) obj2) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (Map map : list) {
                        Object obj3 = map.get("scale_x");
                        if (obj3 instanceof Number) {
                            number = (Number) obj3;
                        } else {
                            number = null;
                        }
                        float fFloatValue3 = 1.0f;
                        if (number != null) {
                            fFloatValue = number.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        Object obj4 = map.get("scale_y");
                        if ((obj4 instanceof Number) && (number3 = (Number) obj4) != null) {
                            fFloatValue3 = number3.floatValue();
                        }
                        Object obj5 = map.get("animate_time");
                        if ((obj5 instanceof Number) && (number2 = (Number) obj5) != null) {
                            fFloatValue2 = number2.floatValue();
                        } else {
                            fFloatValue2 = 0.1f;
                        }
                        arrayList.add(new C325590Cio(fFloatValue, fFloatValue3, fFloatValue2));
                    }
                    C325570Cim c325570Cim = this.M4;
                    if (c325570Cim != null) {
                        Object obj6 = props.get("animating");
                        if ((obj6 instanceof Boolean) && (bool = (Boolean) obj6) != null && bool.booleanValue() && !c325570Cim.c) {
                            c325570Cim.LIZIZ(0, arrayList);
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcContentViewManager<ECHotAtmosphereView>(it) { // from class: X.0E4H
            public Object H4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "templateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
            public final View onCreateContentView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECHotAtmosphereView eCHotAtmosphereView = new ECHotAtmosphereView(context, null);
                eCHotAtmosphereView.LJ(false, false, new C1G2J(14.0f, 24.0f, 10, 18, 13, false, null, new float[0], 4.0f, Float.valueOf(8.0f), true, true));
                return eCHotAtmosphereView;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                ECHotAtmosphere eCHotAtmosphere;
                Intrinsics.checkNotNullParameter(props, "props");
                for (Map.Entry<String, ? extends Object> entry : props.entrySet()) {
                    Object value = entry.getValue();
                    if (Intrinsics.areEqual(entry.getKey(), "live_hot_sale_component") && !Intrinsics.areEqual(this.H4, value)) {
                        this.H4 = value;
                        if ((value instanceof ECHotAtmosphere) && (eCHotAtmosphere = (ECHotAtmosphere) value) != null) {
                            ECHotAtmosphereView contentView = getContentView();
                            if (contentView != null) {
                                contentView.setVisibleToUser(true, false);
                            }
                            ECHotAtmosphereView contentView2 = getContentView();
                            if (contentView2 != null) {
                                contentView2.setHotAtmosphere(eCHotAtmosphere, true, false);
                            }
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcContext it = (SlcContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SlcBaseViewHolder<ComponentDTO>(it) { // from class: X.0Cgt
            public final SlcContext b;
            public final View c;

            @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
            public final SlcContext getSlcContext() {
                return this.b;
            }

            @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
            public final View getSlcView() {
                return this.c;
            }

            @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
            public final void onBindSlice(ISlice slice) {
                Intrinsics.checkNotNullParameter(slice, "slice");
                this.c.setVisibility(8);
            }

            {
                View view = new View(it.getContext());
                super(view);
                this.b = it;
                this.c = view;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcContext it = (SlcContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SlcBaseViewHolder<TemplateSlice>(it) { // from class: X.0Cgw
            public final SlcContext b;
            public final View c;

            @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
            public final SlcContext getSlcContext() {
                return this.b;
            }

            @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
            public final View getSlcView() {
                return this.c;
            }

            @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
            public final void onBindSlice(ISlice slice) {
                Intrinsics.checkNotNullParameter(slice, "slice");
                this.c.setVisibility(8);
            }

            {
                View view = new View(it.getContext());
                super(view);
                this.b = it;
                this.c = view;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PdpAutoLocationView(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SlcFlexElementViewManager(it) { // from class: X.0Ci6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                setEnableBeforeBindData(true);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
                super.onUpdateProp(props);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> dataCtx) {
                Map map;
                HashMap map2;
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                Object obj2 = getDataCtx().get("data");
                if ((obj2 instanceof Map) && (map = (Map) obj2) != null && map.get("should_sec_line") != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object obj3 = dataCtx.get("data");
                    if ((obj3 instanceof HashMap) && (map2 = (HashMap) obj3) != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                        linkedHashMap.put("should_sec_line", map.get("should_sec_line"));
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("data", linkedHashMap);
                    return linkedHashMap2;
                }
                return dataCtx;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new SlcScrollElementViewManager(it) { // from class: X.0Ci7
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
                return onCreateView(context);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
                setEnableBeforeBindData(true);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final SlcScrollElementView onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C325530Cii(context);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final Map<String, Object> onBeforeBindData(Map<String, ? extends Object> dataCtx) {
                Object obj2;
                Map map;
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                Object obj3 = dataCtx.get("recommend_item");
                Map<String, ? extends Object> map2 = null;
                if ((obj3 instanceof Map) && (map = (Map) obj3) != null) {
                    obj2 = map.get("slide_params");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Map) {
                    map2 = (Map) obj2;
                }
                VType view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.slice.elements.customscroll.PdpCustomScrollView");
                C325530Cii c325530Cii = (C325530Cii) view;
                if (map2 != null) {
                    c325530Cii.j = map2;
                    return dataCtx;
                }
                c325530Cii.getClass();
                return dataCtx;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ShopPriceViewManager(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionDiscountLabel it = (PromotionDiscountLabel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.isShow());
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ECDuxLoadingAnimationView it = (ECDuxLoadingAnimationView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.startAnimate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ECDuxLoadingAnimationView it = (ECDuxLoadingAnimationView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.stopAnimate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C0DWN(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC350920DiZ it = (InterfaceC350920DiZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Pair) it.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC350920DiZ it = (InterfaceC350920DiZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Pair) it.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AbstractC359310Dw6 it = (AbstractC359310Dw6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.throttleLast(100L, TimeUnit.MILLISECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PromotionDiscountLabel it = (PromotionDiscountLabel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getKolUserTag());
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC350920DiZ it = (InterfaceC350920DiZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Pair) it.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC350920DiZ it = (InterfaceC350920DiZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Pair) it.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IEShoppingService iEShoppingService = (IEShoppingService) obj;
        if (iEShoppingService != null) {
            iEShoppingService.requestShowSimilarProductGuide();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        C344170DUm.LIZJ(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AuthAppListResponse resp = (AuthAppListResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp.LJJLIIIJLJLI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcTextElementViewManager");
        slcLogBuilder.setMsg("newTf is null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcTextElementViewManager");
        slcLogBuilder.setMsg("newTf is null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th, "sku_check_pay_notification_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AbstractC326850Ckq() { // from class: X.0Ckr
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th, "sku_check_pay_notification_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<ViewOnClickListenerC361230DzC>(it) { // from class: X.0DzB
            public final SlcTemplateContext H4;
            public int I4;
            public String J4;
            public int K4;
            public String L4;
            public int M4;
            public String N4;
            public boolean O4;
            public String P4;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                this.H4 = it;
                this.I4 = 1;
                this.J4 = "";
                this.K4 = 1;
                this.L4 = "";
                this.M4 = 1;
                this.N4 = "";
                this.P4 = "";
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Activity activity;
                Intrinsics.checkNotNullParameter(context, "context");
                ViewOnClickListenerC361230DzC viewOnClickListenerC361230DzC = new ViewOnClickListenerC361230DzC(context);
                SlcDisplayMetrics displayMetrics = getTemplateContext().getRenderContext().getDisplayMetrics();
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                View view = viewOnClickListenerC361230DzC.k;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (ECSettingKeys.getBUY_NOW_USE_NEW_STYLE()) {
                    layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                } else {
                    layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                ImageView imageView = viewOnClickListenerC361230DzC.l;
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (ECSettingKeys.getBUY_NOW_USE_NEW_STYLE()) {
                    layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                    layoutParams2.width = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                } else {
                    layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                    layoutParams2.width = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                ImageView imageView2 = viewOnClickListenerC361230DzC.f1528m;
                ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
                if (ECSettingKeys.getBUY_NOW_USE_NEW_STYLE()) {
                    layoutParams3.height = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                    layoutParams3.width = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                } else {
                    layoutParams3.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                    layoutParams3.width = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams3);
                EditText editText = viewOnClickListenerC361230DzC.n;
                ViewGroup.LayoutParams layoutParams4 = editText.getLayoutParams();
                if (ECSettingKeys.getBUY_NOW_USE_NEW_STYLE()) {
                    layoutParams4.height = SlcDimensExtensionsKt.slcDp((Number) 20, displayMetrics);
                    layoutParams4.width = SlcDimensExtensionsKt.slcDp((Number) 36, displayMetrics);
                } else {
                    layoutParams4.height = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
                    layoutParams4.width = SlcDimensExtensionsKt.slcDp((Number) 40, displayMetrics);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editText, layoutParams4);
                viewOnClickListenerC361230DzC.n.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 14, displayMetrics));
                SlcTemplateContext slcTemplateContext = this.H4;
                Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
                if (ECSettingKeys.getECOM_BUYNOW_SLICE_ON_BLUR()) {
                    slcTemplateContext.getRenderContext().registerKeyboardListener(new SlcKeyboardMonitor.IKeyboardBehaviorListener(viewOnClickListenerC361230DzC.n, new ALambdaS891S0100000_7(viewOnClickListenerC361230DzC, 280)) { // from class: X.0Dw1
                        public final EditText LIZ;
                        public final Function1<Integer, Unit> LIZIZ;

                        @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                        public final void onKeyboardShow(int i) {
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                        public final void onKeyboardHide() {
                            int iIntValue;
                            Function1<Integer, Unit> function1 = this.LIZIZ;
                            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.LIZ.getText().toString());
                            if (intOrNull != null) {
                                iIntValue = intOrNull.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            function1.invoke(Integer.valueOf(iIntValue));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(expandTextCounter, "expandTextCounter");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            this.LIZ = expandTextCounter;
                            this.LIZIZ = callback;
                        }
                    });
                    return viewOnClickListenerC361230DzC;
                }
                C361250DzE c361250DzE = new C361250DzE(viewOnClickListenerC361230DzC.n, new ALambdaS891S0100000_7(viewOnClickListenerC361230DzC, 281));
                Context context2 = viewOnClickListenerC361230DzC.getContext();
                C361240DzD c361240DzD = null;
                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                    C361250DzE c361250DzE2 = (C361250DzE) new InterfaceC361300DzJ[]{c361250DzE}[0];
                    c361250DzE2.getClass();
                    try {
                        c361240DzD = new C361240DzD(activity, c361250DzE2, Boolean.FALSE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.AndroidBug5497Workaround", "assistActivity", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    c361250DzE2.LIZJ = c361240DzD;
                }
                viewOnClickListenerC361230DzC.r = c361250DzE;
                return viewOnClickListenerC361230DzC;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                boolean z;
                Boolean bool;
                Number number;
                Number number2;
                String str;
                Number number3;
                String str2;
                Intrinsics.checkNotNullParameter(props, "props");
                Iterator<Map.Entry<String, ? extends Object>> it2 = props.entrySet().iterator();
                while (true) {
                    boolean zBooleanValue = false;
                    int iIntValue = 1;
                    if (it2.hasNext()) {
                        Map.Entry<String, ? extends Object> next = it2.next();
                        String key = next.getKey();
                        String str3 = "";
                        switch (key.hashCode()) {
                            case -1648597450:
                                if (!key.equals("min_limit_toast")) {
                                    break;
                                } else {
                                    Object value = next.getValue();
                                    if ((value instanceof String) && (str2 = (String) value) != null) {
                                        str3 = str2;
                                    }
                                    this.J4 = str3;
                                    break;
                                }
                                break;
                            case -1285004149:
                                if (!key.equals("quantity")) {
                                    break;
                                } else {
                                    Object value2 = next.getValue();
                                    if ((value2 instanceof Number) && (number3 = (Number) value2) != null) {
                                        iIntValue = number3.intValue();
                                    }
                                    this.M4 = iIntValue;
                                    break;
                                }
                                break;
                            case -538158520:
                                if (!key.equals("max_limit_toast")) {
                                    break;
                                } else {
                                    Object value3 = next.getValue();
                                    if ((value3 instanceof String) && (str = (String) value3) != null) {
                                        str3 = str;
                                    }
                                    this.L4 = str3;
                                    break;
                                }
                                break;
                            case -35132843:
                                if (!key.equals("change_quantity_event")) {
                                    break;
                                } else {
                                    this.N4 = String.valueOf(next.getValue());
                                    break;
                                }
                            case 107876:
                                if (!key.equals("max")) {
                                    break;
                                } else {
                                    Object value4 = next.getValue();
                                    if ((value4 instanceof Number) && (number2 = (Number) value4) != null) {
                                        iIntValue = number2.intValue();
                                    }
                                    this.K4 = iIntValue;
                                    break;
                                }
                            case 108114:
                                if (!key.equals("min")) {
                                    break;
                                } else {
                                    Object value5 = next.getValue();
                                    if ((value5 instanceof Number) && (number = (Number) value5) != null) {
                                        iIntValue = number.intValue();
                                    }
                                    this.I4 = iIntValue;
                                    break;
                                }
                            case 20361897:
                                if (!key.equals("counter_active")) {
                                    break;
                                } else {
                                    Object value6 = next.getValue();
                                    if ((value6 instanceof Boolean) && (bool = (Boolean) value6) != null) {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                    this.O4 = zBooleanValue;
                                    break;
                                }
                                break;
                            case 1753008747:
                                if (!key.equals("product_id")) {
                                    break;
                                } else {
                                    this.P4 = String.valueOf(next.getValue());
                                    break;
                                }
                        }
                    } else {
                        ViewOnClickListenerC361230DzC view = getView();
                        boolean z2 = this.O4;
                        int i = this.M4;
                        int i2 = this.I4;
                        int i3 = this.K4;
                        String minLimitToast = this.J4;
                        String maxLimitToast = this.L4;
                        String productId = this.P4;
                        String changeQuantityEvent = this.N4;
                        view.getClass();
                        Intrinsics.checkNotNullParameter(minLimitToast, "minLimitToast");
                        Intrinsics.checkNotNullParameter(maxLimitToast, "maxLimitToast");
                        Intrinsics.checkNotNullParameter(productId, "productId");
                        Intrinsics.checkNotNullParameter(changeQuantityEvent, "changeQuantityEvent");
                        if (view.c && !z2) {
                            view.LIZJ(C0DZ4.LJFF(view.n.getText().toString(), i));
                        }
                        view.c = z2;
                        view.d = i;
                        view.e = i2;
                        view.f = i3;
                        view.g = minLimitToast;
                        view.h = maxLimitToast;
                        view.i = productId;
                        view.j = changeQuantityEvent;
                        view.n.setText(String.valueOf(i));
                        if (view.e < view.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != view.q) {
                            view.q = z;
                            if (z) {
                                view.l.setImageResource(R.drawable.__res_0x7f080edd);
                            } else {
                                view.l.setImageResource(R.drawable.__res_0x7f080edc);
                            }
                        }
                        if (view.d < view.f) {
                            zBooleanValue = true;
                        }
                        if (zBooleanValue != view.p) {
                            view.p = zBooleanValue;
                            if (zBooleanValue) {
                                view.f1528m.setImageResource(R.drawable.__res_0x7f080edf);
                            } else {
                                view.f1528m.setImageResource(R.drawable.__res_0x7f080ede);
                            }
                        }
                        if (z2) {
                            C355360Dpj.LIZIZ = true;
                            return;
                        }
                        return;
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewGroupManager<C357700DtV>(it) { // from class: X.0DtU
            public float M4;
            public float N4;
            public String O4;

            /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View] */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
            public final void LJIJ() {
                FrameLayout.LayoutParams layoutParams;
                Iterator<T> it2 = ViewKt.getChildren(getView()).iterator();
                while (it2.hasNext()) {
                    ViewGroup.LayoutParams layoutParams2 = ((View) it2.next()).getLayoutParams();
                    if (layoutParams2 != null && (layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.gravity = 17;
                    }
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C357700DtV(context);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                this.M4 = 5.0f;
                this.N4 = 1.0f;
                this.O4 = "up";
                setFlexContainer(false);
                this.L4 = true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0194  */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUpdateProp(java.util.Map<java.lang.String, ? extends java.lang.Object> r16) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 425
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C357690DtU.onUpdateProp(java.util.Map):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C0DUV>(it) { // from class: X.0DUW
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0DUV(context, null, 0);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final C1885230z38 LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (getView().dispatchHoverEvent(event)) {
                    return new C1885230z38(this, true);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) throws NumberFormatException {
                Number number;
                long j;
                String str;
                Map<String, ? extends Object> map;
                int i;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(props, "props");
                Object obj2 = props.get("count_down_end_timestamp");
                if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
                    long jLongValue = number.longValue();
                    Object obj3 = props.get("count_down_type");
                    if ((obj3 instanceof String) && (str3 = (String) obj3) != null) {
                        j = Long.parseLong(str3);
                    } else {
                        j = 1;
                    }
                    Object obj4 = props.get("font_color");
                    if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
                        str = "#BF161823";
                    }
                    Object obj5 = props.get("suffix_text");
                    if (obj5 instanceof Map) {
                        map = (Map) obj5;
                    } else {
                        map = null;
                    }
                    Object obj6 = props.get("font_size");
                    if ((obj6 instanceof String) && (str2 = (String) obj6) != null) {
                        i = Integer.parseInt(str2);
                    } else {
                        i = 14;
                    }
                    getView().LIZLLL(i, jLongValue, j, str, map, C0DZ4.LJIILL(props.get("count_down_end_action")));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewGroupManager<C10811044o>(it) { // from class: X.0DlH
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                setFlexContainer(false);
                return new ViewGroup(context) { // from class: X.044o
                    public int a;

                    @Override // android.view.ViewGroup
                    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
                        return new ViewGroup.MarginLayoutParams(layoutParams);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // android.view.ViewGroup
                    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
                        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.sl.el.SkuCommonTagFlowLayout", "com_bytedance_android_shopping_sku_common_slice_element_SkuCommonTagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.view.View
                    public final void onMeasure(int i, int i2) {
                        int i3;
                        int i4;
                        super.onMeasure(i, i2);
                        int size = View.MeasureSpec.getSize(i);
                        int childCount = getChildCount();
                        int paddingStart = getPaddingStart() + getPaddingEnd();
                        int paddingTop = getPaddingTop() + getPaddingBottom();
                        int i5 = 0;
                        while (i5 < childCount) {
                            View childAt = getChildAt(i5);
                            Intrinsics.checkNotNull(childAt);
                            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                measureChildWithMargins(childAt, i, 0, i2, getMeasuredHeight());
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                i3 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                                i4 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                            } else {
                                measureChild(childAt, i, i2);
                                i3 = 0;
                                i4 = 0;
                            }
                            Pair pair = TuplesKt.to(Integer.valueOf(childAt.getMeasuredWidth() + i3), Integer.valueOf(childAt.getMeasuredHeight() + i4));
                            int iIntValue = ((Number) pair.getFirst()).intValue();
                            int iIntValue2 = ((Number) pair.getSecond()).intValue();
                            int i6 = iIntValue + paddingStart;
                            if (i6 > size) {
                                break;
                            }
                            this.a = i5;
                            paddingTop = Math.max(paddingTop, iIntValue2);
                            i5++;
                            paddingStart = i6;
                        }
                        setMeasuredDimension(paddingStart, paddingTop);
                    }

                    @Override // android.view.ViewGroup, android.view.View
                    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                        int paddingStart = getPaddingStart();
                        int i5 = this.a;
                        if (i5 >= 0) {
                            int i6 = 0;
                            while (true) {
                                View childAt = getChildAt(i6);
                                if (childAt != null) {
                                    int paddingTop = getPaddingTop();
                                    int measuredWidth = childAt.getMeasuredWidth() + paddingStart;
                                    childAt.layout(paddingStart, paddingTop, measuredWidth, childAt.getMeasuredHeight() + paddingTop);
                                    paddingStart = measuredWidth;
                                }
                                if (i6 != i5) {
                                    i6++;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                };
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateStyle(Map<String, ? extends Object> styles) {
                Intrinsics.checkNotNullParameter(styles, "styles");
                super.onUpdateStyle(styles);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewManager<C1800506ue>(it) { // from class: X.0DlG
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "context");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FrameLayout(context) { // from class: X.06ue
                    public final RotateAnimation a;
                    public boolean b;

                    @Override // android.view.ViewGroup, android.view.View
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.a.cancel();
                        this.b = false;
                    }

                    @Override // android.view.View
                    public void setVisibility(int i) {
                        super.setVisibility(i);
                        if (i == 0) {
                            if (!this.b) {
                                this.b = true;
                                this.a.start();
                                return;
                            }
                            return;
                        }
                        this.a.cancel();
                        this.b = false;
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.sl.el.SkuCommonCircleLoadingView", "com_bytedance_android_shopping_sku_common_slice_element_SkuCommonCircleLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        ImageView imageView = new ImageView(context);
                        imageView.setAnimation(AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0102b9));
                        imageView.setImageResource(R.drawable.__res_0x7f080150);
                        imageView.setBackgroundColor(0);
                        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                        this.a = rotateAnimation;
                        rotateAnimation.setRepeatCount(-1);
                        rotateAnimation.setDuration(600L);
                        rotateAnimation.setInterpolator(new LinearInterpolator());
                        imageView.setAnimation(rotateAnimation);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                        if (!this.b) {
                            this.b = true;
                            rotateAnimation.start();
                        }
                    }
                };
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateStyle(Map<String, ? extends Object> styles) {
                Intrinsics.checkNotNullParameter(styles, "styles");
                super.onUpdateStyle(styles);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseSlcViewGroupManager<CommonMarqueeView>(it) { // from class: X.0Dit
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
            public final void LJIJ() {
                ((CommonMarqueeView) getView()).LIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "slcTemplateContext");
                this.L4 = true;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final View onCreateView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new CommonMarqueeView(context, null, 6);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterCreateView(View view) {
                final CommonMarqueeView view2 = (CommonMarqueeView) view;
                Intrinsics.checkNotNullParameter(view2, "view");
                super.onAfterCreateView(view2);
                view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Diw
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        view2.LIZJ();
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        view2.LIZLLL();
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterBindSelf(Map<String, ? extends Object> dataCtx) {
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                super.onAfterBindSelf(dataCtx);
                ((CommonMarqueeView) getView()).LIZLLL();
                ((CommonMarqueeView) getView()).h = 0;
                ((CommonMarqueeView) getView()).LIZJ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onAfterInitView(SlcElement slcElement) {
                super.onAfterInitView(slcElement);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), new FrameLayout.LayoutParams(-1, -2));
                ((CommonMarqueeView) getView()).setInterval(3000);
                ((CommonMarqueeView) getView()).setItemSpacing(C357840Dtj.LIZIZ(4));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
            public final void onUpdateProp(Map<String, ? extends Object> props) {
                Intrinsics.checkNotNullParameter(props, "props");
                float fLJIJ = C0DZ4.LJIJ("time_switch_interval", props, 3.0f);
                ((CommonMarqueeView) getView()).setInterval((int) (fLJIJ * 1000.0f));
                ((CommonMarqueeView) getView()).setStartDelay(C0DZ4.LJIJ("scroll_delay", props, fLJIJ) * 1000.0f);
                ((CommonMarqueeView) getView()).setScrollDuration((int) (C0DZ4.LJIJ("time_animation_interval", props, 0.4f) * 1000.0f));
                boolean z = false;
                int iLJFF = C0DZ4.LJFF(props.get("scroll_direction"), 0);
                CommonMarqueeView commonMarqueeView = (CommonMarqueeView) getView();
                if (iLJFF == 0) {
                    z = true;
                }
                commonMarqueeView.setOrientation(z);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
            public final void LJIJJ(BaseSlcViewManager<?> childViewManager, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                childViewManager.applyLayout(0, 0, childViewManager.getView().getWidth(), childViewManager.getView().getHeight());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DraweeController controller = (DraweeController) obj;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Lazy<Field> lazy = PdpMessageOptImageHelper.LJ;
        C345080DXz.LIZ(controller, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DualNpsItemVH(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new JediSimpleViewHolder<LynxCellData>(it) { // from class: X.0DU4
            public final View a;

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(LynxCellData lynxCellData) {
                LynxCellData item = lynxCellData;
                Intrinsics.checkNotNullParameter(item, "item");
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.commentv2.view.CommentLynxCardView");
                ((CommentLynxCardView) view).LIZ(new C0DU5(item, null));
                C359160Dvr.LIZIZ(1);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(it, "view");
                Context context = it.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                super(new CommentLynxCardView(context, null, 6));
                this.a = it;
                C0D26 c0d26 = C291270BNa.g;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c0d26.getClass();
                C0D26.LIZIZ(itemView, true);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBottomButtonVO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBottomButtonVO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(C357840Dtj.LIZIZ(20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
        shapeDrawable.corners(get$arr$(105));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPrefixAlignOffset(0.25f);
        it.setSuffixAlignOffset(0.25f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(C357840Dtj.LIZIZ(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FFFFFF"));
        shapeDrawable.corners(get$arr$(108));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        stroke.setWidth(C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(C357840Dtj.LIZIZ(4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(C357840Dtj.LIZIZ(20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnchorV4HeadV2VO headV2 = it.getHeadV2();
        if (headV2 != null) {
            return Integer.valueOf(headV2.getChangeKeyPosition());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        View child = (View) obj;
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.getX() >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Size size = (Size) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.setWidth(C357840Dtj.LIZIZ(5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.size(get$arr$(137));
        shapeDrawable.setSolidColor(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Size size = (Size) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.setHeight(C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.size(get$arr$(139));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F6F7FB"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Size size = (Size) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.setHeight(C357840Dtj.LIZIZ(16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.size(get$arr$(141));
        shapeDrawable.setSolidColor(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Size size = (Size) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.setHeight(C357840Dtj.LIZIZ(8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.size(get$arr$(143));
        shapeDrawable.setSolidColor(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setBottomLeft(C357840Dtj.LIZIZ(12));
        corners.setBottomRight(C357840Dtj.LIZIZ(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(C357840Dtj.LIZIZ(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it.getFirst(), C334600CxL.LIZ(it.getSecond()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it.getFirst(), C334600CxL.LIZ(it.getSecond()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        if (SystemClock.elapsedRealtime() - ((Number) obj).longValue() < UltimateBuyCacheHelper.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportAsync + ");
        sb.append(((Throwable) obj).getCause());
        BuyNowLog.LIZJ("BuyNowNetworkMonitor", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Lazy lazy = CollectCommonLog.LIZ;
        CollectCommonLog.LIZ("CollectSelfFun-selfToast", AFLambdaS303S0000000_7.get$arr$(353));
        C352120DkV.LIZ((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SlcTemplateContext it = (SlcTemplateContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C357350Dsw c357350Dsw = CollectYataTemplateManager.LIZ;
        return new ViewOnAttachStateChangeListenerC357260Dsn(it, CollectYataTemplateManager.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        CommerceBaseResponse it = (CommerceBaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ResponseExtensionKt.isResponseSuccess(it)) {
            return it;
        }
        throw new IllegalStateException("report failed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C339740DDl(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText("");
        it.setPrefixText("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        List<C339700DDh> listLIZIZ;
        C0DDZ c0ddzLIZ;
        C0DDY c0ddy = (C0DDY) obj;
        if (c0ddy != null && (c0ddzLIZ = c0ddy.LIZ()) != null) {
            listLIZIZ = c0ddzLIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            FeedbackBoardDataUtils.LIZ = c0ddy;
        }
        FeedbackBoardDataUtils.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText("");
        it.setPrefixText("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Intrinsics.checkNotNullParameter((Map.Entry) obj, "<destruct>");
        return Boolean.valueOf(!((C0D2W) r1.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ProductFeedState setState = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.inflowList, false, setState.hasMore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ProductFeedState setState = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.inflowList, true, setState.hasMore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ThemeFeedState setState = (ThemeFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.feedCardList, false, setState.hasMore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ThemeFeedState setState = (ThemeFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.feedCardList, true, setState.hasMore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        EventBusWrapper.post(new C420601dZ(OrderListPreloadController.LJI, ((Number) obj).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DownLinkDataResponse downLinkDataResponse = (DownLinkDataResponse) obj;
        if (downLinkDataResponse.isError()) {
            C358160DuF.LIZ(downLinkDataResponse.getStatusMsg(), false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setTopLeft(C357840Dtj.LIZIZ(12));
        corners.setTopRight(C357840Dtj.LIZIZ(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061553));
        shapeDrawable.corners(get$arr$(249));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(555));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRequestUseCase", AFLambdaS303S0000000_7.get$arr$(639));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SameProductState setState = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.headerList, setState.sameProductList, true, setState.isProductListLoading, setState.hasMoreSameProduct, setState.isMainProductApiError, setState.isProductListApiError, setState.loadedProductListApi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SameProductState setState = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.headerList, setState.sameProductList, false, setState.isProductListLoading, setState.hasMoreSameProduct, true, setState.isProductListApiError, setState.loadedProductListApi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SameProductState setState = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.headerList, setState.sameProductList, false, setState.isProductListLoading, setState.hasMoreSameProduct, false, setState.isProductListApiError, setState.loadedProductListApi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SameProductState setState = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.headerList, setState.sameProductList, setState.isMainProductLoading, true, setState.hasMoreSameProduct, setState.isMainProductApiError, setState.isProductListApiError, setState.loadedProductListApi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SameProductState setState = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.headerList, setState.sameProductList, setState.isMainProductLoading, false, true, setState.isMainProductApiError, true, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixText(null);
        priceBuilder.setSuffixText(null);
        priceBuilder.setPriceInFen(0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C329550CpC it = (C329550CpC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(SpanUtil.INSTANCE.getFinalLineAveragePixel(it.LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.hasMore, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, false, setState.isNoData, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, true, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, true, setState.isNoData, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, false, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, setState.isLoadingError, true, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, false, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, setState.isLoadingError, setState.isNoData, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, true, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, true, setState.isNoData, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isLoadingMore, true, setState.isInitializeLoadingSuccess, setState.similarProductList, setState.productFrameList, setState.sortRuleList, false, false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SkuYataState setState = (SkuYataState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C351520DjX(SkuYataSkeletonLoadingStatus.LOADING, 0, 0), setState.refreshProtocolAction);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C350250DhU it = (C350250DhU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuSelfFun-selfCalCurSkuIdToUpdate", new ALambdaS838S0100000_7(it, 974));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String str = (String) obj;
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuSelfFun-selfToast", new ALambdaS105S1000000_7(str, 81));
        SkuCommonToast.LIZJ(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IVideoFloatWindowAdapter liveWindowService;
        AbstractC347910Ddi abstractC347910Ddi = (AbstractC347910Ddi) obj;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
        if (abstractC347910Ddi != null) {
            abstractC347910Ddi.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ECLogService.INSTANCE.tag("SchemaSkuActionHandler2").i("diff success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText(null);
        it.setSuffixTextIcon(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C347120DcR priceBuilder = (C347120DcR) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.LJIILIIL = null;
        priceBuilder.LJIJ = null;
        priceBuilder.LIZJ = 0L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        FlsInviteFriendResp it = (FlsInviteFriendResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823"));
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(get$arr$(329));
        shapeDrawable.stroke(get$arr$(330));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823"));
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(get$arr$(332));
        shapeDrawable.stroke(get$arr$(333));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A000000"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        XGroundXTokenResponseV2 response = (XGroundXTokenResponseV2) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Integer code = response.getCode();
        if (code != null && code.intValue() == 0) {
            return response.getToken();
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF"));
        stroke.setWidth(DimensUtilKt.getDp(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
        stroke.setWidth(DimensUtilKt.getDp(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF"));
        stroke.setWidth(DimensUtilKt.getDp(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(DimensUtilKt.getDp(36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        shapeDrawable.corners(get$arr$(351));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        android.util.Pair p = (android.util.Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        Integer num = (Integer) p.first;
        if (num != null && num.intValue() == 1000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        android.util.Pair p = (android.util.Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        Integer num = (Integer) p.first;
        if (num != null && num.intValue() == 1000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECAnchorFlashUploadImage"), "request error", null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(Float.valueOf(14.0f)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(Float.valueOf(17.0f)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(Float.valueOf(17.0f)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(Float.valueOf(14.0f)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus.getDefault().post(new DidApplyCouponEvent(params));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus.getDefault().post(new C361580Dzl(params));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus.getDefault().post(new Object(params) { // from class: X.02zn
            public final JSONObject LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ChangeTempWidthEvent:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ = params;
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C813202zn)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C813202zn) obj2).LIZ}, new Object[]{this.LIZ});
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        final JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus.getDefault().post(new Object(params) { // from class: X.02zo
            public final JSONObject LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ShowNormalStateEvent:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ = params;
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C813302zo)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C813302zo) obj2).LIZ}, new Object[]{this.LIZ});
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        InterfaceC354600DoV renderObject = (InterfaceC354600DoV) obj;
        Intrinsics.checkNotNullParameter(renderObject, "renderObject");
        return Boolean.valueOf(Intrinsics.areEqual(renderObject.getNodeName(), "specs"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Lazy lazy = SkuLog.LIZ;
        SkuLog.LIZ("SkuViewModel", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setTopRight(C357840Dtj.LIZIZ(2));
        corners.setBottomRight(C357840Dtj.LIZIZ(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AnchorV4HeadView) && !(it instanceof C330400CqZ)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.dualStreamVO, true, 0L, setState.loadMore, true, LoadState.LOADING, setState.surveyV2, setState.newNpsInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.dualStreamVO, setState.hasMore, 0L, setState.loadMore, setState.refresh, LoadState.LOADING, setState.surveyV2, setState.newNpsInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.dualStreamVO, setState.hasMore, setState.cursor, true, setState.refresh, LoadState.LOADING, setState.surveyV2, setState.newNpsInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C0DX7 requestParam = (C0DX7) obj;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        C344780DWv.a.getClass();
        Observable<CommentListResponse> observableSubscribeOn = C344780DWv.b.request(requestParam).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.dualStreamVO, setState.hasMore, setState.cursor, setState.loadMore, setState.refresh, LoadState.FAILED, setState.surveyV2, setState.newNpsInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.dualStreamVO, setState.hasMore, setState.cursor, setState.loadMore, setState.refresh, LoadState.FAILED, setState.surveyV2, setState.newNpsInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        return Boolean.valueOf(ShoppingOpenAppBackLogWatcher.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        return Boolean.valueOf(ShoppingOpenAppBackLogWatcher.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AbstractC335230CyM it = (AbstractC335230CyM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!ECUserService.INSTANCE.isLogin()) {
            it.LIZIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        CommerceBaseResponse it = (CommerceBaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatusCode() == 0) {
            return it;
        }
        throw new IllegalStateException("report failed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILIIL().LJIIIIZZ(-1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILIIL().LJIIIIZZ(-1, it.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixTextSizeRatio(0.6666667f);
        priceBuilder.setSuffixTextSizeRatio(0.6666667f);
        priceBuilder.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(18));
        priceBuilder.setPriceDecimalTextSizeRatio(0.8333333f);
        priceBuilder.setPrefixMarginRight(UnitExtensionKt.dp2px(2));
        priceBuilder.setSuffixTextMarginLeft(UnitExtensionKt.dp2px(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixTextSizeRatio(0.65f);
        priceBuilder.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(20));
        priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
        priceBuilder.setYuanSymbolTextSizeRatio(0.65f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFE2C55"));
        shapeDrawable.setShape(Shape.Rectangle.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A161823"));
        shapeDrawable.setShape(Shape.Rectangle.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF6275"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1C49")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
        stroke.setColor(C04WG.LIZ(0, "#80FFFFFF"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean zAreEqual;
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = BuyNowPerformanceOpt.LJI();
        Map mapLJFF = BuyNowPerformanceOpt.LJFF();
        if (mapLJFF != null) {
            zAreEqual = Intrinsics.areEqual(mapLJFF.get("buynow_firstscreen_container_opt"), (Object) 1);
        } else {
            zAreEqual = false;
        }
        it.LJ = zAreEqual;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.stroke(get$arr$(15));
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C339870DDy(companion.get(context).getView(R.layout.__res_0x7f0d0d3a, null, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new DeletedMainProductCardVH(companion.get(context).getView(R.layout.__res_0x7f0d0d38, null, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        List<C19549111Tq> switchList;
        RecordActionResponse recordActionResponse = (RecordActionResponse) obj;
        if (recordActionResponse.getStatusCode() == 0 && (switchList = recordActionResponse.getSwitchList()) != null) {
            for (C19549111Tq c19549111Tq : switchList) {
                c19549111Tq.LIZ = System.currentTimeMillis();
                ECMUserActionTrackerManager.LJ.put(c19549111Tq, c19549111Tq);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = companion.get(context).getView(R.layout.__res_0x7f0d0d3a, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -2));
        return new C339870DDy(view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        corners.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Corners corners = (Corners) obj;
        Intrinsics.checkNotNullParameter(corners, "$this$corners");
        Float fValueOf = Float.valueOf(8.0f);
        corners.setTopLeft(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(fValueOf));
        corners.setTopRight(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(fValueOf));
        corners.setBottomLeft(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(fValueOf));
        corners.setBottomRight(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(fValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C0E6Y getRenderObjectByPredicate = (C0E6Y) obj;
        Intrinsics.checkNotNullParameter(getRenderObjectByPredicate, "$this$getRenderObjectByPredicate");
        NodeData nodeData = getRenderObjectByPredicate.getNodeInfo().getNodeData();
        Object obj2 = null;
        if (nodeData != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("is_bottom_bar", Reflection.getOrCreateKotlinClass(Boolean.class));
            if (objLJIIIZ instanceof Boolean) {
                obj2 = objLJIIIZ;
            }
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj2, Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C0E6Y getRenderObjectByPredicate = (C0E6Y) obj;
        Intrinsics.checkNotNullParameter(getRenderObjectByPredicate, "$this$getRenderObjectByPredicate");
        NodeData nodeData = getRenderObjectByPredicate.getNodeInfo().getNodeData();
        Object obj2 = null;
        if (nodeData != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("is_scroll_tracker_node", Reflection.getOrCreateKotlinClass(Boolean.class));
            if (objLJIIIZ instanceof Boolean) {
                obj2 = objLJIIIZ;
            }
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj2, Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SimilarProductState setState = (SimilarProductState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isLoadingMore, setState.hasMore, setState.isInitializeLoadingSuccess, new ArrayList(), setState.productFrameList, setState.sortRuleList, setState.isLoadingError, setState.isNoData, setState.isRefreshLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        C353140Dm9 it = (C353140Dm9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(it.LIZ);
        sb.append(", ");
        sb.append(it.LIZIZ);
        sb.append("]  ");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        boolean zBooleanValue;
        Boolean bool;
        C363700E7p it = (C363700E7p) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = ECSettingKeys.getEC_YATA_SWITCH_CONFIG().get("use_sku_slice_render_v2");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        it.LIZLLL = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IECUserTrackerMarketingService marketingService;
        AbstractC347910Ddi abstractC347910Ddi = (AbstractC347910Ddi) obj;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("product_detail_click_purchase", PostActionType.DO, "product_detail");
        }
        if (abstractC347910Ddi != null) {
            abstractC347910Ddi.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IECUserTrackerMarketingService marketingService;
        AbstractC347910Ddi abstractC347910Ddi = (AbstractC347910Ddi) obj;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("product_detail_add_cart", PostActionType.DO, "product_detail");
        }
        if (abstractC347910Ddi != null) {
            abstractC347910Ddi.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String asString;
        JsonObject jsonObject = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonElement jsonElement = jsonObject.get("component_id");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null || asString.length() == 0) {
            return null;
        }
        jsonObject.addProperty("slice_type", "PdpVO");
        return (ISlice) GsonUtil.fromJson(jsonObject, ComponentDTO.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        RoundingParams roundingParamsAsCircle = RoundingParams.asCircle();
        roundingParamsAsCircle.setBorderColor(C612510NtW.LIZJ(R.color.__res_0x7f060b25, context));
        roundingParamsAsCircle.setBorderWidth(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(1));
        hierarchy.setRoundingParams(roundingParamsAsCircle);
        return simpleDraweeView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(60));
        shapeDrawable.stroke(get$arr$(335));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.setWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        stroke.setColor(-1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setShape(Shape.Rectangle.INSTANCE);
        shapeDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        shapeDrawable.stroke(get$arr$(338));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        PriceView priceView = new PriceView(context);
        priceView.setLineSpacing(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(2), priceView.getLineSpacingMultiplier());
        priceView.setTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(17));
        priceView.updatePrice(new ALambdaS891S0100000_7(context, 38));
        return priceView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.stroke(get$arr$(340));
        shapeDrawable.corners(get$arr$(341));
        shapeDrawable.setSolidColor(ResUtilKt.getColor(R.color.__res_0x7f060727));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.corners(get$arr$(343));
        shapeDrawable.stroke(get$arr$(344));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#17FFFFFF"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.stroke(get$arr$(346));
        shapeDrawable.corners(get$arr$(347));
        shapeDrawable.setSolidColor(ResUtilKt.getColor(R.color.__res_0x7f060727));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        textView.setMaxLines(1);
        textView.setTextColor(C612510NtW.LIZJ(R.color.__res_0x7f061976, context));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 12.0f);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        shapeDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        shapeDrawable.stroke(get$arr$(349));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Object[] list = (Object[]) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof AVChallenge) {
                arrayList.add(obj2);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        GenericTemplateHistoryData config = (GenericTemplateHistoryData) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getStatus_code() == 0) {
            List<CKGenericTemplateModel> loki_template_list = config.getLoki_template_list();
            if (loki_template_list == null) {
                loki_template_list = new ArrayList<>();
            }
            return Observable.just(loki_template_list);
        }
        return Observable.just(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceBold(false);
        ECFontHelper.LIZ.getClass();
        Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
        if (typefaceLIZIZ != null) {
            it.setPriceTypeface(typefaceLIZIZ);
        }
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(17));
        it.setYuanSymbolTextSizeRatio(0.8235294f);
        it.setPriceTextColor(-52412);
        it.setSuffixTextColor(-52412);
        it.setPrefixTextColor(-52412);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceBold(false);
        ECFontHelper.LIZ.getClass();
        Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
        if (typefaceLIZIZ != null) {
            it.setPriceTypeface(typefaceLIZIZ);
        }
        it.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getSpFloat(17));
        it.setYuanSymbolTextSizeRatio(0.8235294f);
        it.setPriceTextColor(-52412);
        it.setSuffixTextColor(-52412);
        it.setPrefixTextColor(-52412);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus eventBus = EventBus.getDefault();
        JsonUtil jsonUtil = JsonUtil.INSTANCE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eventBus.post(jsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ShortTouchCouponMsgEvent.class));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus eventBus = EventBus.getDefault();
        JsonUtil jsonUtil = JsonUtil.INSTANCE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eventBus.post(jsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ShortTouchCouponMsgEvent.class));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Object orNull;
        MatchPurchaseResponseDTO it = (MatchPurchaseResponseDTO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MatchPurchasePageComponentDTO> data = it.getData();
        if (data == null) {
            data = CollectionsKt__CollectionsKt.emptyList();
        }
        MatchPurchaseRepository.LIZIZ = data;
        List<MatchPurchasePageComponentDTO> data2 = it.getData();
        if (data2 != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(data2, 0);
        } else {
            orNull = null;
        }
        return Observable.just(orNull);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJI();
        } else {
            ECProcessMonitor.LIZ.getClass();
            C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -3, null, 30);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Map<String, SlcElement> templates;
        PackResponseDTO it = (PackResponseDTO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PackParsedDTO parsedDTO = it.getParsedDTO();
        if (parsedDTO != null && (templates = parsedDTO.getTemplates()) != null) {
            for (SlcElement slcElement : templates.values()) {
                if (slcElement != null) {
                    AnchorV4DataManager.LIZ.getClass();
                    SlcExprPreloaderKt.LIZIZ((SlcExprContext) AnchorV4DataManager.LJII.getValue(), slcElement, null, null);
                }
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPrefixTextSizeRatio(1.0f);
        priceBuilder.setSuffixTextSizeRatio(1.0f);
        priceBuilder.setBasePriceTextSize(com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(10));
        priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        priceBuilder.setPrefixMarginRight(0);
        priceBuilder.setSuffixTextMarginLeft(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Map<String, Object> linkedHashMap;
        Boolean bool;
        C363060E5d event = (C363060E5d) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZ = event.LIZ();
        if (mapLIZ == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("is_client_cache", Boolean.TRUE);
        Object obj2 = ECSettingKeys.getEC_YATA_SWITCH_CONFIG().get("fix_skubuy_cut_protocol");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null && !bool.booleanValue()) {
            event.LJIILIIL(linkedHashMap);
        } else {
            event.LJIIL(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final TopMainProductView topMainProductView = new TopMainProductView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(98), C357840Dtj.LIZIZ(16), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topMainProductView, layoutParams);
        return new JediSimpleViewHolder<C0DE8>(topMainProductView) { // from class: X.0DJL
            public final TopMainProductView a;

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(topMainProductView);
                Intrinsics.checkNotNullParameter(topMainProductView, "view");
                this.a = topMainProductView;
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(C0DE8 c0de8) {
                C0DE8 item = c0de8;
                Intrinsics.checkNotNullParameter(item, "item");
                this.a.LIZ(item, new C0DHQ("a1.b7365.c050957.d682579"), MapsKt__MapsKt.emptyMap());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        SkuShowAndDismissState state = (SkuShowAndDismissState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!ECSettingKeys.getECOM_SKU_JS_EVENT_OPT()) {
            if (state.isShow()) {
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "stage", "will_show");
                ECLiveHybridUtil.enqueueEvent("ecom.sku.show", jSONObject);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject2, "stage", "will_dismiss");
                KtSafeMethodExtensionKt.safePut(jSONObject2, "close_type", Integer.valueOf(state.getPageState().getCloseType()));
                ECLiveHybridUtil.enqueueEvent("ecom.sku.dismiss", jSONObject2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        com.bytedance.android.shopping.feed.viewmodel.ProductFeedState setState = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.navBtnVO, setState.activityVO, false, true, setState.headerList, setState.guessULikeList, setState.firstLoadGuessULikeResourceCardList, setState.isRecommendUpdateRequest, setState.isResourceCardLoaded, setState.cardList, setState.topicCardPosition, setState.mallDivertResourceCard, setState.isFloatMallIconVisible, setState.searchCard, setState.goodPriceCards, setState.goodPriceStrips, setState.removeGoodPriceCardByProdId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        com.bytedance.android.shopping.feed.viewmodel.ProductFeedState setState = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.navBtnVO, setState.activityVO, true, setState.hasMore, setState.headerList, setState.guessULikeList, setState.firstLoadGuessULikeResourceCardList, setState.isRecommendUpdateRequest, setState.isResourceCardLoaded, setState.cardList, setState.topicCardPosition, setState.mallDivertResourceCard, setState.isFloatMallIconVisible, setState.searchCard, setState.goodPriceCards, setState.goodPriceStrips, setState.removeGoodPriceCardByProdId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String value;
        Object next;
        SsResponse ssResp = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(ssResp, "ssResp");
        String str = (String) ssResp.body();
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = "{}";
        }
        C349810Dgm c349810Dgm = new C349810Dgm(new JSONObject(str));
        List<Header> listHeaders = ssResp.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            value = null;
            if (it.hasNext()) {
                next = it.next();
                String name = ((Header) next).getName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = "X-Tt-Logid".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(name, lowerCase)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header != null) {
            value = header.getValue();
        }
        c349810Dgm.LJ = value;
        return c349810Dgm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        String value;
        Object next;
        SsResponse ssResp = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(ssResp, "ssResp");
        SkuOuterAddToCartResponse skuOuterAddToCartResponse = (SkuOuterAddToCartResponse) ssResp.body();
        List<Header> listHeaders = ssResp.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            value = null;
            if (it.hasNext()) {
                next = it.next();
                String name = ((Header) next).getName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = "X-Tt-Logid".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(name, lowerCase)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header != null) {
            value = header.getValue();
        }
        skuOuterAddToCartResponse.setLogId(value);
        return skuOuterAddToCartResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        EventBus eventBus = EventBus.getDefault();
        String strOptString = params.optString("state");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        int iOptInt = params.optInt("num");
        boolean zOptBoolean = params.optBoolean("isD3");
        String strOptString2 = params.optString("couponShowType");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        eventBus.post(new NotifyCouponStateEvent(strOptString, iOptInt, zOptBoolean, strOptString2, params.optBoolean("animate"), params.optBoolean("useNative"), params.optJSONObject("logData")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C327490Cls c327490Cls = new C327490Cls();
        c327490Cls.b = true;
        c327490Cls.c = true;
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, c327490Cls, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        Boolean bool;
        Map params = (Map) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Object obj2 = params.get("has_ad_info");
            if (obj2 instanceof Boolean) {
                bool = (Boolean) obj2;
            } else {
                bool = null;
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Object obj3 = params.get("extParam");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).postAdEvent(String.valueOf(params.get("tag")), String.valueOf(params.get("label")), String.valueOf(params.get("refer")), String.valueOf(params.get("creative_id")), String.valueOf(params.get("log_extra")), (Map) ((Map) obj3).get("ad_extra_data"), null, null);
            }
            linkedHashMap.put("code", 1);
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopAbilityPresenter$sendAdLogBridge$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap.put("code", 0);
            return linkedHashMap;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C327490Cls showGuessULike = setState.getShowGuessULike();
        if (showGuessULike == null) {
            showGuessULike = new C327490Cls();
        }
        showGuessULike.b = true;
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, new C326980Cl3(null, null, null, 7), setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.getInteractTime() + 1, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, new C336210Czw(null, null, null, null, null, 0, true, 63), setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS359S0000000_7 aFLambdaS359S0000000_7, Object obj) {
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, new C336210Czw(null, null, null, null, null, 0, true, 63), setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }
}
