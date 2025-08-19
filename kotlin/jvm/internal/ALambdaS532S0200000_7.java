package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.AbstractC335230CyM;
import X.AbstractC356710Dru;
import X.AbstractViewOnClickListenerC324150CgU;
import X.C0CWA;
import X.C0CXG;
import X.C0CXR;
import X.C0D0T;
import X.C0D1C;
import X.C0D3Q;
import X.C0D6Q;
import X.C0DBN;
import X.C0DDD;
import X.C0DE8;
import X.C0DF7;
import X.C0DHZ;
import X.C0DK0;
import X.C0DK1;
import X.C0DMZ;
import X.C0DZH;
import X.C0E00;
import X.C0E05;
import X.C0E07;
import X.C0E09;
import X.C0E0O;
import X.C0E0U;
import X.C0E12;
import X.C0E16;
import X.C0E1D;
import X.C0E26;
import X.C0E29;
import X.C0E2A;
import X.C0E2U;
import X.C0E5M;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C0E6E;
import X.C0E6R;
import X.C0E6Y;
import X.C0OP6;
import X.C20618115fM;
import X.C326810Ckm;
import X.C326970Cl2;
import X.C326980Cl3;
import X.C327200ClP;
import X.C327880CmV;
import X.C327900CmX;
import X.C327910CmY;
import X.C328260Cn7;
import X.C328650Cnk;
import X.C328690Cno;
import X.C329160CoZ;
import X.C329630CpK;
import X.C330960CrT;
import X.C331000CrX;
import X.C331490CsK;
import X.C333070Cus;
import X.C334320Cwt;
import X.C336360D0l;
import X.C336430D0s;
import X.C337140D3l;
import X.C337600D5f;
import X.C337620D5h;
import X.C338540D8v;
import X.C347930Ddk;
import X.C348080Ddz;
import X.C348390DeU;
import X.C349770Dgi;
import X.C349790Dgk;
import X.C349810Dgm;
import X.C349820Dgn;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C350540Dhx;
import X.C350850DiS;
import X.C351390DjK;
import X.C351820Dk1;
import X.C351870Dk6;
import X.C352400Dkx;
import X.C353390DmY;
import X.C353740Dn7;
import X.C354470DoI;
import X.C354860Dov;
import X.C354960Dp5;
import X.C354970Dp6;
import X.C355550Dq2;
import X.C355590Dq6;
import X.C355810DqS;
import X.C355940Dqf;
import X.C355960Dqh;
import X.C356100Dqv;
import X.C356170Dr2;
import X.C356830Ds6;
import X.C356860Ds9;
import X.C357840Dtj;
import X.C358450Dui;
import X.C358600Dux;
import X.C359340Dw9;
import X.C359550DwU;
import X.C360110DxO;
import X.C360150DxS;
import X.C360270Dxe;
import X.C360620DyD;
import X.C360930Dyi;
import X.C361010Dyq;
import X.C361060Dyv;
import X.C361640Dzr;
import X.C361670Dzu;
import X.C361690Dzw;
import X.C361820E0j;
import X.C361850E0m;
import X.C361890E0q;
import X.C361930E0u;
import X.C361950E0w;
import X.C361960E0x;
import X.C362310E2g;
import X.C363040E5b;
import X.C363130E5k;
import X.C363660E7l;
import X.C596920NMp;
import X.C598970NUm;
import X.C599702Fk;
import X.C958003i3;
import X.HandlerC361130Dz2;
import X.InterfaceC333750Cvy;
import X.InterfaceC338530D8u;
import X.InterfaceC355000Dp9;
import X.InterfaceC355760DqN;
import X.InterfaceC355890Dqa;
import X.InterfaceC360590DyA;
import X.InterfaceC362300E2f;
import X.InterfaceC363200E5r;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS141S0100000_1;
import Y.AUListenerS1S0501000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SpecInfo;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonOptimizePresenter;
import com.bytedance.android.ec.common.impl.sku.presenter.ButtonPresenter;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuAddCartGuideInfo;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.gallery2.opt.GalleryViewerV2;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.ec.model.response.HeadVideoExtraInfo;
import com.bytedance.android.ec.model.response.VideoExtraInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$initStoreStateSubscribe$1;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$submitStoreData$1;
import com.bytedance.android.ec.yata.common.biz.PackAbilityProvider;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.init.IYataSdkConfig;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataAdjustPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementViewManager$onScrollListener$1;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.flowlayout.SlcXFlowLayoutElementView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateNode;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.CoreFlowModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.CoreFlowModule$onFakeRetry$1;
import com.bytedance.android.shopping.abscontainer.commonbiz.widget.error.ErrorButtonAction;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.PageInternalFlowStyle;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottom.IMComponent;
import com.bytedance.android.shopping.anchorv4.bottom.IMMeta;
import com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent;
import com.bytedance.android.shopping.anchorv4.bottom.SkuMeta;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.dto.ComponentSize;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.dto.Control;
import com.bytedance.android.shopping.anchorv4.dto.LynxElement;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PageConfig;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;
import com.bytedance.android.shopping.anchorv4.dto.adapter.PackResponseDTOAdapter;
import com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper;
import com.bytedance.android.shopping.anchorv4.dto.adapter.VideoModelTypeAdapterHelper;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottom;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryBottomConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryPendants;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.business.VideoHolderItem;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.Config;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryDialogFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.GalleryViewerDialogFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ConfigMode;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantLynx;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantNative;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedApiCacheConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedOptService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity;
import com.bytedance.android.shopping.buynow.container.BuyNowHalfScreenDialogFragment;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import com.bytedance.android.shopping.buynow.opt.BuyNowPrefetcher;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfUpdateCommonEventParamsFunction;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl;
import com.bytedance.android.shopping.collect.monitor.fps.CollectYataFpsMonitor;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.deepfeed.DeepFeedProductFragment;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.fullproductinflow.view.buybuttonsview.InflowFullBuyButtonsView;
import com.bytedance.android.shopping.feed.resourcecard.frequency.ResourceCardFreqController;
import com.bytedance.android.shopping.feed.view.InflowSkuThumbnail;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH;
import com.bytedance.android.shopping.inflow.product.viewmodel.MixedProductFeedViewModel;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.mall.homepage.component.ECMPinTopComponent;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.RecommendShowTrackerFunction;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.android.shopping.new_cart.widgets.ECCartLoadingView;
import com.bytedance.android.shopping.new_cart.widgets.gul.ECMallFeedConfigGenerator;
import com.bytedance.android.shopping.new_cart.widgets.gul.ECMallFeedContainerAbility;
import com.bytedance.android.shopping.new_cart.yata.abilities.CartYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonTemplateManager;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonQueryWhenAppearFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonRegisterScrollStrategyFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonScrollToGULFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonSetStatusBarFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonUpdateRawParamsFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderScrollToPositionFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonDropFrameMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.skeleton.OrderSkeletonMonitorScene;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.cache.OrderCacheManager;
import com.bytedance.android.shopping.orderlist.list.cache.OrderListCacheKey;
import com.bytedance.android.shopping.orderlist.list.cache.SingleOrderListCache;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListStarter;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListStarterHolder;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshHelper;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultRefreshHelper;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultStateController;
import com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULComponent;
import com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULView;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import com.bytedance.android.shopping.sku.common.controller.uplink.SkuCommonUplinkController;
import com.bytedance.android.shopping.sku.common.function.SkuCommonPreviewImgFunction;
import com.bytedance.android.shopping.sku.common.monitor.business.SkuBusinessMonitor;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.monitor.fps.SkuYataFpsMonitor;
import com.bytedance.android.shopping.sku.inner.container.SkuEmptyContainerActivity;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataAssembleDataController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataStatusController;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataPollQueueEvents;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataUpdateCommonEventParams;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataUpdateLocalCommonEventParams;
import com.bytedance.android.shopping.sku.inner.tracker.SkuYataTracker;
import com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.widget.Widget;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ALambdaS532S0200000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C327910CmY c327910CmY, C327880CmV c327880CmV, int i) {
        super(0);
        this.$t = i;
        this.l0 = c327910CmY;
        this.l1 = c327880CmV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC335230CyM abstractC335230CyM, AbstractC335230CyM abstractC335230CyM2, Ref.ObjectRef<Dialog> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = abstractC335230CyM;
        this.l1 = abstractC335230CyM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0DE8 c0de8, BaseCardDetailView baseCardDetailView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0de8;
        this.l1 = baseCardDetailView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0DHZ c0dhz, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0dhz;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(C0DHZ c0dhz, C0DHZ c0dhz2, Ref.ObjectRef<C0DK1> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c0dhz;
        this.l0 = c0dhz2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0DMZ c0dmz, FeedCardProduct feedCardProduct, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0dmz;
        this.l0 = feedCardProduct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(C347930Ddk c347930Ddk, C347930Ddk c347930Ddk2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c347930Ddk;
        this.l0 = c347930Ddk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C348080Ddz c348080Ddz, SkuAddCartGuideInfo skuAddCartGuideInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c348080Ddz;
        this.l0 = skuAddCartGuideInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C349790Dgk c349790Dgk, SkuOuterAddToCartResponse skuOuterAddToCartResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = c349790Dgk;
        this.l1 = skuOuterAddToCartResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C349810Dgm c349810Dgm, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = c349810Dgm;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C349820Dgn c349820Dgn, C349810Dgm c349810Dgm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c349820Dgn;
        this.l1 = c349810Dgm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(C350850DiS c350850DiS, C350850DiS c350850DiS2, Class<?>[] clsArr) {
        super(0);
        this.$t = clsArr;
        this.l1 = c350850DiS;
        this.l0 = c350850DiS2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C355940Dqf c355940Dqf) {
        super(0);
        this.$t = c355940Dqf;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C355960Dqh c355960Dqh) {
        super(0);
        this.$t = c355960Dqh;
        this.l1 = abstractC356710Dru;
        this.l0 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C356170Dr2 c356170Dr2) {
        super(0);
        this.$t = c356170Dr2;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C356830Ds6 c356830Ds6) {
        super(0);
        this.$t = c356830Ds6;
        this.l1 = abstractC356710Dru;
        this.l0 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C360930Dyi c360930Dyi, NewCartActivity newCartActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = c360930Dyi;
        this.l1 = newCartActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C361640Dzr c361640Dzr, OrderSearchResultActivity orderSearchResultActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = c361640Dzr;
        this.l1 = orderSearchResultActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E09 c0e09, OrderListRequestViewModel orderListRequestViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e09;
        this.l1 = orderListRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C361850E0m c361850E0m, OrderListRequestType orderListRequestType, int i) {
        super(0);
        this.$t = i;
        this.l1 = c361850E0m;
        this.l0 = orderListRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E2U c0e2u, DownLinkDataResponse downLinkDataResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0e2u;
        this.l0 = downLinkDataResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, SelfUpdateCommonEventParamsFunction selfUpdateCommonEventParamsFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = selfUpdateCommonEventParamsFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, RecommendShowTrackerFunction recommendShowTrackerFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = recommendShowTrackerFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderCommonQueryWhenAppearFunction orderCommonQueryWhenAppearFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderCommonQueryWhenAppearFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderCommonRegisterScrollStrategyFunction orderCommonRegisterScrollStrategyFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderCommonRegisterScrollStrategyFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderCommonScrollToGULFunction orderCommonScrollToGULFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderCommonScrollToGULFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderCommonSetStatusBarFunction orderCommonSetStatusBarFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderCommonSetStatusBarFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderCommonUpdateRawParamsFunction orderCommonUpdateRawParamsFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderCommonUpdateRawParamsFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, OrderScrollToPositionFunction orderScrollToPositionFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = orderScrollToPositionFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, SkuYataPollQueueEvents skuYataPollQueueEvents, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = skuYataPollQueueEvents;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, SkuYataUpdateLocalCommonEventParams skuYataUpdateLocalCommonEventParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = skuYataUpdateLocalCommonEventParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(C0E62 c0e62, C0E62 c0e622, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = c0e62;
        this.l0 = c0e622;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E6Y c0e6y, CartYataPageCallbackImpl cartYataPageCallbackImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e6y;
        this.l1 = cartYataPageCallbackImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C596920NMp c596920NMp, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = c596920NMp;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C598970NUm c598970NUm, LazyStatusView lazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c598970NUm;
        this.l0 = lazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0OP6 c0op6, PrefetchExtraParams prefetchExtraParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0op6;
        this.l0 = prefetchExtraParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, CartAnimationManager cartAnimationManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = cartAnimationManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, InflowFullBuyButtonsView inflowFullBuyButtonsView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = inflowFullBuyButtonsView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, InflowSkuThumbnail inflowSkuThumbnail, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = inflowSkuThumbnail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, CartGULView cartGULView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = cartGULView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, OrderSearchResultGULView orderSearchResultGULView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = orderSearchResultGULView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Uri uri, C0D1C c0d1c, int i) {
        super(0);
        this.$t = i;
        this.l1 = uri;
        this.l0 = c0d1c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Uri uri, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = uri;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Bundle bundle, BuyNowFullscreenActivity buyNowFullscreenActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = buyNowFullscreenActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(View view, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(RecyclerView recyclerView, CollectYataFpsMonitor collectYataFpsMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = collectYataFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(RecyclerView recyclerView, SkuYataFpsMonitor skuYataFpsMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = skuYataFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuViewModel skuViewModel, SpecInfo specInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuViewModel;
        this.l0 = specInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ButtonOptimizePresenter buttonOptimizePresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = buttonOptimizePresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ButtonPresenter buttonPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = buttonPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(GalleryViewerV2 galleryViewerV2, GalleryViewerV2 galleryViewerV22, C354470DoI<InterfaceC355760DqN, C355810DqS> c354470DoI) {
        super(0);
        this.$t = c354470DoI;
        this.l0 = galleryViewerV2;
        this.l1 = galleryViewerV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(GalleryViewerV2 galleryViewerV2, SkuCommonPreviewImgFunction skuCommonPreviewImgFunction, int i) {
        super(0);
        this.$t = i;
        this.l0 = galleryViewerV2;
        this.l1 = skuCommonPreviewImgFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(MonitorScenes monitorScenes, OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = monitorScenes;
        this.l1 = orderCommonFirstScreenMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ECParamTracker eCParamTracker, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCParamTracker;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(SkuParams skuParams, SkuParams skuParams2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = skuParams;
        this.l0 = skuParams2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(IYaTaInstance$initStoreStateSubscribe$1 iYaTaInstance$initStoreStateSubscribe$1, YataStoreData yataStoreData, int i) {
        super(0);
        this.$t = i;
        this.l1 = iYaTaInstance$initStoreStateSubscribe$1;
        this.l0 = yataStoreData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(IYaTaInstance iYaTaInstance, InterfaceC363200E5r interfaceC363200E5r, int i) {
        super(0);
        this.$t = i;
        this.l1 = iYaTaInstance;
        this.l0 = interfaceC363200E5r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(IYaTaInstance iYaTaInstance, C0E6R c0e6r, int i) {
        super(0);
        this.$t = i;
        this.l0 = iYaTaInstance;
        this.l1 = c0e6r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(YataErrorManager yataErrorManager, C363660E7l c363660E7l, int i) {
        super(0);
        this.$t = i;
        this.l1 = yataErrorManager;
        this.l0 = c363660E7l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(YataAdjustPerfMonitor yataAdjustPerfMonitor, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l0 = yataAdjustPerfMonitor;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(DownLinkDataResponse downLinkDataResponse, CartFragment cartFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = downLinkDataResponse;
        this.l1 = cartFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(DownLinkDataResponse downLinkDataResponse, NewCartActivity newCartActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = downLinkDataResponse;
        this.l1 = newCartActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(DownLinkDataResponse downLinkDataResponse, OrderListTracker orderListTracker, int i) {
        super(0);
        this.$t = i;
        this.l0 = downLinkDataResponse;
        this.l1 = orderListTracker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ExecuteContext executeContext, C336360D0l c336360D0l, int i) {
        super(0);
        this.$t = i;
        this.l0 = executeContext;
        this.l1 = c336360D0l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BaseSlcViewGroupManager baseSlcViewGroupManager, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSlcViewGroupManager;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BaseSlcViewGroupManager baseSlcViewGroupManager, IndexOutOfBoundsException indexOutOfBoundsException, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSlcViewGroupManager;
        this.l0 = indexOutOfBoundsException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BaseSlcViewGroupManager baseSlcViewGroupManager, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSlcViewGroupManager;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SlcListElementView slcListElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcListElementView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SlcListElementViewManager$onScrollListener$1 slcListElementViewManager$onScrollListener$1, IAction iAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcListElementViewManager$onScrollListener$1;
        this.l0 = iAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SlcECTagGroupElementViewManager slcECTagGroupElementViewManager, List list, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcECTagGroupElementViewManager;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SlcXFlowLayoutElementView slcXFlowLayoutElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcXFlowLayoutElementView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(CoreFlowModule coreFlowModule, CoreFlowModule<STATE, PROPS> coreFlowModule2, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = coreFlowModule;
        this.l0 = coreFlowModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(PlayerBlock playerBlock, C329630CpK c329630CpK, int i) {
        super(0);
        this.$t = i;
        this.l1 = playerBlock;
        this.l0 = c329630CpK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(PlayerBlock playerBlock, PlayerBlock playerBlock2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = playerBlock;
        this.l0 = playerBlock2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BottomButtonComponent bottomButtonComponent, C0DDD c0ddd, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomButtonComponent;
        this.l0 = c0ddd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BottomButtonComponent bottomButtonComponent, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomButtonComponent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(IMComponent iMComponent, IMMeta iMMeta, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMComponent;
        this.l0 = iMMeta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuComponentComponent skuComponentComponent, SkuMeta skuMeta, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuComponentComponent;
        this.l0 = skuMeta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ConfigPageAdapterComponent configPageAdapterComponent, C336430D0s c336430D0s, int i) {
        super(0);
        this.$t = i;
        this.l1 = configPageAdapterComponent;
        this.l0 = c336430D0s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ConfigPageAdapterComponent configPageAdapterComponent, AnchorV4Adapter anchorV4Adapter, int i) {
        super(0);
        this.$t = i;
        this.l1 = configPageAdapterComponent;
        this.l0 = anchorV4Adapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(AnchorV4Activity anchorV4Activity, C326980Cl3 c326980Cl3, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorV4Activity;
        this.l0 = c326980Cl3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(AnchorV4Fragment anchorV4Fragment, C326980Cl3 c326980Cl3, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorV4Fragment;
        this.l0 = c326980Cl3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(PdpSchemaParam pdpSchemaParam, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l1 = pdpSchemaParam;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AnchorV4GalleryDialogFragment anchorV4GalleryDialogFragment, AnchorV4GalleryDialogFragment anchorV4GalleryDialogFragment2, ArrayList<GalleryMediaModel> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = anchorV4GalleryDialogFragment;
        this.l0 = anchorV4GalleryDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(ItemMediaLayer itemMediaLayer, ItemMediaLayer itemMediaLayer2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = itemMediaLayer;
        this.l0 = itemMediaLayer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = buyNowHalfScreenDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(BuyNowYataPageCallbackImpl buyNowYataPageCallbackImpl, Strategy strategy, int i) {
        super(0);
        this.$t = i;
        this.l1 = buyNowYataPageCallbackImpl;
        this.l0 = strategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ProductFeedAdapter productFeedAdapter, ProductFeedContentFragment productFeedContentFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = productFeedAdapter;
        this.l1 = productFeedContentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(MixedFeedCard mixedFeedCard, MixedProductFeedViewModel mixedProductFeedViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = mixedFeedCard;
        this.l1 = mixedProductFeedViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(FeedProductCardVH feedProductCardVH, FeedCard feedCard, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedProductCardVH;
        this.l0 = feedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(PromoCardViewModel promoCardViewModel, FeedCard feedCard, int i) {
        super(0);
        this.$t = i;
        this.l1 = promoCardViewModel;
        this.l0 = feedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ThemeProductCardVH themeProductCardVH, FeedCard feedCard, int i) {
        super(0);
        this.$t = i;
        this.l1 = themeProductCardVH;
        this.l0 = feedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ECMPinTopComponent eCMPinTopComponent, ECJs2NativeEvent eCJs2NativeEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMPinTopComponent;
        this.l0 = eCJs2NativeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(FeedCardProduct feedCardProduct, C0DMZ c0dmz, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedCardProduct;
        this.l1 = c0dmz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(CartDialogFragment cartDialogFragment, C361010Dyq c361010Dyq, int i) {
        super(0);
        this.$t = i;
        this.l1 = cartDialogFragment;
        this.l0 = c361010Dyq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(CartFragment cartFragment, C361010Dyq c361010Dyq, int i) {
        super(0);
        this.$t = i;
        this.l1 = cartFragment;
        this.l0 = c361010Dyq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(NewCartActivity newCartActivity, C361010Dyq c361010Dyq, int i) {
        super(0);
        this.$t = i;
        this.l1 = newCartActivity;
        this.l0 = c361010Dyq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderCommonBusinessMonitor orderCommonBusinessMonitor, C0E0U c0e0u, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCommonBusinessMonitor;
        this.l0 = c0e0u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor, FirstScreenPoint firstScreenPoint, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCommonFirstScreenMonitor;
        this.l0 = firstScreenPoint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(OrderSkeletonMonitorScene orderSkeletonMonitorScene, OrderSkeletonMonitorScene orderSkeletonMonitorScene2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l0 = orderSkeletonMonitorScene;
        this.l1 = orderSkeletonMonitorScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderCommonYataPageCallbackImpl orderCommonYataPageCallbackImpl, Strategy strategy, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCommonYataPageCallbackImpl;
        this.l0 = strategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderCacheManager orderCacheManager, C0E0O c0e0o, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCacheManager;
        this.l0 = c0e0o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListFragment orderListFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListRefreshHelper orderListRefreshHelper, OrderListRequestType orderListRequestType, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListRefreshHelper;
        this.l0 = orderListRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListTabLayout.BindType bindType, C0E29 c0e29, int i) {
        super(0);
        this.$t = i;
        this.l1 = bindType;
        this.l0 = c0e29;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListTabLayout orderListTabLayout, C0E29 c0e29, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListTabLayout;
        this.l0 = c0e29;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListStarter orderListStarter, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListStarter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderListHeadRefreshHelper orderListHeadRefreshHelper, DownLinkDataResponse downLinkDataResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListHeadRefreshHelper;
        this.l0 = downLinkDataResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(OrderListHeadRefreshHelper orderListHeadRefreshHelper, OrderListHeadRefreshHelper orderListHeadRefreshHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = orderListHeadRefreshHelper;
        this.l0 = orderListHeadRefreshHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderSearchResultActivity orderSearchResultActivity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderSearchResultActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderSearchResultRefreshHelper orderSearchResultRefreshHelper, OrderSearchRequestType orderSearchRequestType, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderSearchResultRefreshHelper;
        this.l0 = orderSearchRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(OrderSearchResultRefreshHelper orderSearchResultRefreshHelper, OrderSearchResultRefreshHelper orderSearchResultRefreshHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = orderSearchResultRefreshHelper;
        this.l0 = orderSearchResultRefreshHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(OrderSearchResultStateController orderSearchResultStateController, OrderSearchRequestType orderSearchRequestType, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderSearchResultStateController;
        this.l0 = orderSearchRequestType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuCommonUplinkController skuCommonUplinkController, YaTaInstance yaTaInstance, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuCommonUplinkController;
        this.l0 = yaTaInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(SkuCommonUplinkController skuCommonUplinkController, SkuCommonUplinkController skuCommonUplinkController2, Function0<String> function0) {
        super(0);
        this.$t = function0;
        this.l1 = skuCommonUplinkController;
        this.l0 = skuCommonUplinkController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuYataFragment skuYataFragment, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuYataFragment;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuYataFragment skuYataFragment, DialogInterface dialogInterface, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuYataFragment;
        this.l0 = dialogInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(SkuOuterAddToCartResponse skuOuterAddToCartResponse, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = skuOuterAddToCartResponse;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(ReceiverHolder receiverHolder, ReceiverHolder<? extends RECEIVER> receiverHolder2, Function1<? super RECEIVER, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = receiverHolder;
        this.l0 = receiverHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(JsonReader jsonReader, PackResponseDTOAdapter packResponseDTOAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsonReader;
        this.l1 = packResponseDTOAdapter;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS532S0200000_7(com.google.gson.stream.JsonReader r3, com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 46: goto Lf;
                case 47: goto Lf;
                case 48: goto Lf;
                case 49: goto Lf;
                case 50: goto Lf;
                case 51: goto Lf;
                case 52: goto Lf;
                case 53: goto Lf;
                case 54: goto Lf;
                case 55: goto Lf;
                case 56: goto Lf;
                case 57: goto Lf;
                case 58: goto Lf;
                case 59: goto Lf;
                case 60: goto Lf;
                case 61: goto Lf;
                case 62: goto Lf;
                case 63: goto Lf;
                case 64: goto L5;
                case 65: goto L5;
                case 66: goto L5;
                case 67: goto L5;
                case 68: goto L5;
                case 69: goto L5;
                case 70: goto L5;
                case 71: goto L5;
                case 72: goto L5;
                case 73: goto L5;
                case 74: goto Lf;
                case 75: goto Lf;
                case 76: goto Lf;
                case 77: goto Lf;
                case 78: goto Lf;
                case 79: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.<init>(com.google.gson.stream.JsonReader, com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(List list, List<InFeedProductV2> list2, DeepFeedProductFragment deepFeedProductFragment) {
        super(0);
        this.$t = deepFeedProductFragment;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Map map, Map<String, String> map2, OrderListTracker orderListTracker) {
        super(0);
        this.$t = orderListTracker;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Map map, Map<String, ? extends Object> map2, SkuYataAssembleDataController skuYataAssembleDataController) {
        super(0);
        this.$t = skuYataAssembleDataController;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Function0 function0, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = function0;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Function1 function1, Function1<? super RECEIVER, Unit> function12, RECEIVER receiver) {
        super(0);
        this.$t = receiver;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Function1 function1, Function1<? super C0E66, Unit> function12, Long l) {
        super(0);
        this.$t = l;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Function1 function1, Function1<? super C0E66, Unit> function12, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(ALambdaS532S0200000_7 aLambdaS532S0200000_7, Map map, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS532S0200000_7;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<Map<String, Object>> objectRef2, C353390DmY c353390DmY) {
        super(0);
        this.$t = c353390DmY;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<Map<String, Object>> objectRef2, BuyNowViewModel buyNowViewModel) {
        super(0);
        this.$t = buyNowViewModel;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(JSONObject jSONObject, CartEventCenterComponent cartEventCenterComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = cartEventCenterComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return ((ECParamTracker) aLambdaS532S0200000_7.l1).LJIIIIZZ((Uri) aLambdaS532S0200000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final C0DHZ c0dhz = (C0DHZ) aLambdaS532S0200000_7.l1;
        final Context context = (Context) aLambdaS532S0200000_7.l0;
        return new IECJsEventSubscriber() { // from class: X.0DHY
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Integer numLIZIZ;
                C0DHV c0dhvLJIIIIZZ;
                C0DIC c0dicLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                C0DE8 anchorInflowFeedItem = c0dhz.getAnchorInflowFeedItem();
                Boolean bool = Boolean.FALSE;
                Context context2 = context;
                C0DHZ c0dhz2 = c0dhz;
                String strLIZJ = c0dhz2.LIZJ(c0dhz2.getAnchorInflowFeedItem(), params);
                feedProductEventTracker.getClass();
                FeedProductEventTracker.LJIIJJI(anchorInflowFeedItem, "others", null, null, bool, context2, strLIZJ);
                Lazy lazy = ResourceCardFreqController.LIZ;
                C0DE8 anchorInflowFeedItem2 = c0dhz.getAnchorInflowFeedItem();
                if (anchorInflowFeedItem2 != null && (c0dhvLJIIIIZZ = anchorInflowFeedItem2.LJIIIIZZ()) != null && (c0dicLIZJ = c0dhvLJIIIIZZ.LIZJ()) != null) {
                    numLIZIZ = c0dicLIZJ.LIZIZ();
                } else {
                    numLIZIZ = null;
                }
                ResourceCardFreqController.LIZLLL(numLIZIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((C0DMZ) aLambdaS532S0200000_7.l1).Zk1((FeedCardProduct) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new PackAbilityProvider((IYaTaInstance) aLambdaS532S0200000_7.l1, (InterfaceC363200E5r) aLambdaS532S0200000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((FeedProductCardVH) aLambdaS532S0200000_7.l1).onBind((FeedCard) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((ThemeProductCardVH) aLambdaS532S0200000_7.l1).onBind((FeedCard) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((CartDialogFragment) aLambdaS532S0200000_7.l1).doCartQuerySuccess((C361010Dyq) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((CartFragment) aLambdaS532S0200000_7.l1).doCartQuerySuccess((C361010Dyq) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((NewCartActivity) aLambdaS532S0200000_7.l1).X3((C361010Dyq) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0E2U c0e2u = (C0E2U) aLambdaS532S0200000_7.l1;
        if (c0e2u != null) {
            c0e2u.LIZ((DownLinkDataResponse) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new OrderSearchResultGULComponent((Context) aLambdaS532S0200000_7.l0, ((OrderSearchResultGULView) aLambdaS532S0200000_7.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((Function1) aLambdaS532S0200000_7.l0).invoke((IReceiver) aLambdaS532S0200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((Function1) aLambdaS532S0200000_7.l0).invoke((IReceiver) aLambdaS532S0200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        super/*android.view.ViewGroup*/.dispatchDraw((Canvas) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        super/*android.view.ViewGroup*/.onDraw((Canvas) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((AbstractC356710Dru) aLambdaS532S0200000_7.l0).LIZJ((C356100Dqv) aLambdaS532S0200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((AbstractC356710Dru) aLambdaS532S0200000_7.l0).LIZLLL((C355940Dqf) aLambdaS532S0200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((AbstractC356710Dru) aLambdaS532S0200000_7.l0).LJFF((C358600Dux) aLambdaS532S0200000_7.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return ((AbstractC356710Dru) aLambdaS532S0200000_7.l1).LJIIJ((C355960Dqh) aLambdaS532S0200000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final ButtonOptimizePresenter buttonOptimizePresenter = (ButtonOptimizePresenter) aLambdaS532S0200000_7.l1;
        final Fragment fragment = (Fragment) aLambdaS532S0200000_7.l0;
        return new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DeY
            /* JADX WARN: Removed duplicated region for block: B:85:0x01a2  */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r38) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1771
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C348430DeY.LIZ(android.view.View):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 3);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return ((AbstractC356710Dru) aLambdaS532S0200000_7.l0).LJIIJJI((C356170Dr2) aLambdaS532S0200000_7.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((PlayerBlock) aLambdaS532S0200000_7.l1).LJIL((C329630CpK) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((IMComponent) aLambdaS532S0200000_7.l1).LIZ((IMMeta) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((IMComponent) aLambdaS532S0200000_7.l1).LIZ((IMMeta) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final ButtonOptimizePresenter buttonOptimizePresenter = (ButtonOptimizePresenter) aLambdaS532S0200000_7.l1;
        final Fragment fragment = (Fragment) aLambdaS532S0200000_7.l0;
        return new AbstractViewOnClickListenerC324150CgU() { // from class: X.0Dei
            /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r24) {
                /*
                    Method dump skipped, instructions count: 441
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C348530Dei.LIZ(android.view.View):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 3);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ConfigPageAdapterComponent configPageAdapterComponent = (ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1;
        C336430D0s c336430D0s = (C336430D0s) aLambdaS532S0200000_7.l0;
        configPageAdapterComponent.p = c336430D0s;
        return c336430D0s;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final ButtonPresenter buttonPresenter = (ButtonPresenter) aLambdaS532S0200000_7.l1;
        final Fragment fragment = (Fragment) aLambdaS532S0200000_7.l0;
        return new AbstractViewOnClickListenerC324150CgU() { // from class: X.0Dea
            /* JADX WARN: Removed duplicated region for block: B:99:0x01df  */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r35) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1077
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C348450Dea.LIZ(android.view.View):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 3);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return ((ECParamTracker) aLambdaS532S0200000_7.l1).LJIIIIZZ((Uri) aLambdaS532S0200000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        SkuParams skuParams = (SkuParams) aLambdaS532S0200000_7.l1;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        jSONObject.put("sku_params", skuParams.asJsonDescription());
        jSONObject.put("promotion_list_entrance_info", function0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        SkuParams skuParams = (SkuParams) aLambdaS532S0200000_7.l1;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        jSONObject.put("sku_params", skuParams.asJsonDescription());
        jSONObject.put("promotion_list_entrance_info", function0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return Integer.valueOf(ScreenUtils.getScreenWidth((Context) aLambdaS532S0200000_7.l0) - ((InflowFullBuyButtonsView) aLambdaS532S0200000_7.l1).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0DK0 c0dk0;
        C0DHZ c0dhz = (C0DHZ) aLambdaS532S0200000_7.l1;
        C0DK1 c0dk1 = (C0DK1) ((Ref.ObjectRef) aLambdaS532S0200000_7.l0).element;
        c0dhz.getClass();
        if ((c0dk1 instanceof C0DK0) && (c0dk0 = (C0DK0) c0dk1) != null) {
            c0dk0.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        View view = new View((Context) aLambdaS532S0200000_7.l0);
        ViewCompat.setBackground(view, ((InflowSkuThumbnail) aLambdaS532S0200000_7.l1).f);
        view.setVisibility(4);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = (C0DE8) aLambdaS532S0200000_7.l0;
        Context context = ((BaseCardDetailView) aLambdaS532S0200000_7.l1).getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIJIL(context, c0de8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = (C0DE8) aLambdaS532S0200000_7.l0;
        Context context = ((BaseCardDetailView) aLambdaS532S0200000_7.l1).getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIJIL(context, c0de8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        MutableLiveData mutableLiveData = ((PromoCardViewModel) aLambdaS532S0200000_7.l1).d;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue((FeedCard) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        return new CartBackToTopBtnManageComponent(c360930Dyi, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ViewStub viewStub;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_p_res_0x7f0aa4e2);
        } else {
            viewStub = null;
        }
        return new C360270Dxe(c360930Dyi, viewStub);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinearLayout linearLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6u);
        } else {
            linearLayout = null;
        }
        return new C360150DxS(c360930Dyi, linearLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FrameLayout frameLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izn);
        } else {
            frameLayout = null;
        }
        return new C361060Dyv(c360930Dyi, frameLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ECCartLoadingView eCCartLoadingView;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            eCCartLoadingView = (ECCartLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g___res_0x7f0a334e);
        } else {
            eCCartLoadingView = null;
        }
        return new CartLoadingComponent(c360930Dyi, eCCartLoadingView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinearLayout linearLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6r);
        } else {
            linearLayout = null;
        }
        return new C360110DxO(c360930Dyi, linearLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        return new CartBackToTopBtnManageComponent(c360930Dyi, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ViewStub viewStub;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_p_res_0x7f0aa4e2);
        } else {
            viewStub = null;
        }
        return new C360270Dxe(c360930Dyi, viewStub);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinearLayout linearLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6u);
        } else {
            linearLayout = null;
        }
        return new C360150DxS(c360930Dyi, linearLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FrameLayout frameLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izn);
        } else {
            frameLayout = null;
        }
        return new C361060Dyv(c360930Dyi, frameLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ECCartLoadingView eCCartLoadingView;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            eCCartLoadingView = (ECCartLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g___res_0x7f0a334e);
        } else {
            eCCartLoadingView = null;
        }
        return new CartLoadingComponent(c360930Dyi, eCCartLoadingView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinearLayout linearLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6r);
        } else {
            linearLayout = null;
        }
        return new C360110DxO(c360930Dyi, linearLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new CartBackToTopBtnManageComponent((C360930Dyi) aLambdaS532S0200000_7.l0, ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.bk4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new C360270Dxe((C360930Dyi) aLambdaS532S0200000_7.l0, (ViewStub) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.y_p_res_0x7f0aa4e2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new C360150DxS((C360930Dyi) aLambdaS532S0200000_7.l0, (LinearLayout) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.c6u));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new C361060Dyv((C360930Dyi) aLambdaS532S0200000_7.l0, (FrameLayout) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.izn));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new CartLoadingComponent((C360930Dyi) aLambdaS532S0200000_7.l0, (ECCartLoadingView) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.g___res_0x7f0a334e));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new C360110DxO((C360930Dyi) aLambdaS532S0200000_7.l0, (LinearLayout) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.c6r));
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((Function1) aLambdaS532S0200000_7.l0).invoke(C0E67.LIZJ(false, (Map) aLambdaS532S0200000_7.l1, null, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            iYataLogInterfaceLJFF.LIZIZ((String) ((Function0) aLambdaS532S0200000_7.l1).invoke(), (Throwable) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((OrderCommonBusinessMonitor) aLambdaS532S0200000_7.l1).LIZJ("silent_uplink_duration", new ALambdaS838S0100000_7((C0E0U) aLambdaS532S0200000_7.l0, 783));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((OrderCommonFirstScreenMonitor) aLambdaS532S0200000_7.l1).LIZJ());
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ(((FirstScreenPoint) aLambdaS532S0200000_7.l0).getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        MonitorScenes monitorScenes = (MonitorScenes) aLambdaS532S0200000_7.l0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(((OrderCommonFirstScreenMonitor) aLambdaS532S0200000_7.l1).LIZJ);
        commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((GalleryViewerV2) aLambdaS532S0200000_7.l0).dismiss();
        ((SkuCommonPreviewImgFunction) aLambdaS532S0200000_7.l1).LJII.LJJ(SkuHandleEventOpportunity.PREVIEW_CLICK_DETAIL, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject((C349820Dgn) aLambdaS532S0200000_7.l0);
        KtSafeMethodExtensionKt.safePut(jSONObject, "status_code", Integer.valueOf(((C349810Dgm) aLambdaS532S0200000_7.l1).LIZIZ));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject((C349790Dgk) aLambdaS532S0200000_7.l0);
        KtSafeMethodExtensionKt.safePut(jSONObject, "status_code", Integer.valueOf(((SkuOuterAddToCartResponse) aLambdaS532S0200000_7.l1).getStatusCode()));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        if (((RecyclerView) aLambdaS532S0200000_7.l0) != null) {
            ((FpsTracer) ((SkuYataFpsMonitor) aLambdaS532S0200000_7.l1).LIZLLL.getValue()).startRecyclerView((RecyclerView) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ExecuteContext executeContext = (ExecuteContext) aLambdaS532S0200000_7.l0;
        if (executeContext != null) {
            ((C336360D0l) aLambdaS532S0200000_7.l1).getClass();
            AbstractC327660Cm9.LIZIZ(executeContext, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        SkuParams skuParams = (SkuParams) aLambdaS532S0200000_7.l1;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        jSONObject.put("sku_params", skuParams.asJsonDescription());
        jSONObject.put("promotion_list_entrance_info", function0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        IReceiver receiver = ((ReceiverHolder) aLambdaS532S0200000_7.l1).getReceiver();
        if (receiver != null) {
            ((Function1) aLambdaS532S0200000_7.l0).invoke(receiver);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C359550DwU c359550DwU = ((SlcListElementViewManager$onScrollListener$1) aLambdaS532S0200000_7.l1).a;
        c359550DwU.getTemplateContext().dispatchAction((IAction) aLambdaS532S0200000_7.l0, c359550DwU.getView(), c359550DwU.getDataCtx(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        AbstractC356710Dru abstractC356710Dru = (AbstractC356710Dru) aLambdaS532S0200000_7.l1;
        C356830Ds6 info = (C356830Ds6) aLambdaS532S0200000_7.l0;
        abstractC356710Dru.getClass();
        Intrinsics.checkNotNullParameter(info, "info");
        return new C356860Ds9(info.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((PlayerBlock) aLambdaS532S0200000_7.l1).Q = true;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((PlayerBlock) aLambdaS532S0200000_7.l1).LJIILJJIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((PlayerBlock) aLambdaS532S0200000_7.l1).Q = true;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((PlayerBlock) aLambdaS532S0200000_7.l1).LJIILJJIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        if (C327200ClP.LIZIZ(((AnchorV4Fragment) aLambdaS532S0200000_7.l1).getViewModel()) == null) {
            ((AnchorV4Fragment) aLambdaS532S0200000_7.l1).getQuestionnaireEntranceComponent().LJJII((C326980Cl3) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C333070Cus.LIZ((View) aLambdaS532S0200000_7.l1, ((Integer) aLambdaS532S0200000_7.l0).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C333070Cus.LIZ((View) aLambdaS532S0200000_7.l1, ((Integer) aLambdaS532S0200000_7.l0).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        GalleryViewerDialogFragment.setMedias$default((AnchorV4GalleryDialogFragment) aLambdaS532S0200000_7.l1, (ArrayList) aLambdaS532S0200000_7.l0, false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((ItemMediaLayer) aLambdaS532S0200000_7.l1).d.setClipToOutline(false);
        ((Function0) aLambdaS532S0200000_7.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((ItemMediaLayer) aLambdaS532S0200000_7.l1).LIZJ();
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS532S0200000_7.l0;
        JSONObject jSONObjectOptJSONObject = ((C353390DmY) aLambdaS532S0200000_7.l1).LJ.r.optJSONObject("fields");
        Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
        objectRef.element = StringExtensionsKt.LJFF(jSONObjectOptJSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ECLogService.INSTANCE.tag("BuyNowPrefetcher").d("judgeToPrefetch successCallback");
        BuyNowPrefetcher.LIZIZ((C0OP6) aLambdaS532S0200000_7.l1, (PrefetchExtraParams) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws NoSuchMethodException, SecurityException {
        C350850DiS c350850DiS = (C350850DiS) aLambdaS532S0200000_7.l1;
        Class<?> cls = c350850DiS.LIZ;
        String str = c350850DiS.LIZIZ;
        Class[] clsArr = (Class[]) aLambdaS532S0200000_7.l0;
        Method method = cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        method.setAccessible(true);
        return method;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS532S0200000_7.l0;
        JSONObject jSONObjectOptJSONObject = ((BuyNowViewModel) aLambdaS532S0200000_7.l1).r.optJSONObject("fields");
        Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
        objectRef.element = StringExtensionsKt.LJFF(jSONObjectOptJSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        if (((RecyclerView) aLambdaS532S0200000_7.l0) != null) {
            ((FpsTracer) ((CollectYataFpsMonitor) aLambdaS532S0200000_7.l1).LIZLLL.getValue()).startRecyclerView((RecyclerView) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C20618115fM c20618115fM;
        if (((List) aLambdaS532S0200000_7.l0).size() > 1 && (c20618115fM = ((DeepFeedProductFragment) aLambdaS532S0200000_7.l1).h) != null) {
            c20618115fM.LLLLIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return Integer.valueOf(((ScreenUtils.getScreenWidth((Context) aLambdaS532S0200000_7.l0) - ((InflowFullBuyButtonsView) aLambdaS532S0200000_7.l1).d) - C357840Dtj.LIZIZ(26)) - C357840Dtj.LIZIZ(26));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        PromotionProductStruct product;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        FeedCardProduct feedCardProduct = (FeedCardProduct) aLambdaS532S0200000_7.l0;
        if (feedCardProduct != null && (product = feedCardProduct.getProduct()) != null && (privilegeInfo = product.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            depositPresaleActivity.setAppointStatus(2);
        }
        ((C0DMZ) aLambdaS532S0200000_7.l1).Zk1((FeedCardProduct) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FeedCardProduct promotion;
        PromotionProductStruct product;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        MixedFeedCard mixedFeedCard = (MixedFeedCard) aLambdaS532S0200000_7.l0;
        if (mixedFeedCard != null && (promotion = mixedFeedCard.getPromotion()) != null && (product = promotion.getProduct()) != null && (privilegeInfo = product.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            depositPresaleActivity.setAppointStatus(2);
        }
        MutableLiveData mutableLiveData = ((MixedProductFeedViewModel) aLambdaS532S0200000_7.l1).f;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue((MixedFeedCard) aLambdaS532S0200000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List list = (List) ((ECMPinTopComponent) aLambdaS532S0200000_7.l1).c.getValue();
        ECJs2NativeEvent eCJs2NativeEvent = (ECJs2NativeEvent) aLambdaS532S0200000_7.l0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C0CXR) it.next()).LIZ(eCJs2NativeEvent.getParams());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        IYaTaInstance iYaTaInstance = ((IYaTaInstance$initStoreStateSubscribe$1) aLambdaS532S0200000_7.l1).LIZ;
        YataStoreData yataStoreData = (YataStoreData) aLambdaS532S0200000_7.l0;
        iYaTaInstance.LJJIII(yataStoreData, iYaTaInstance.LJIIL().LIZIZ.invoke().LIZLLL, new IYaTaInstance$submitStoreData$1(iYaTaInstance, yataStoreData));
        ((IYaTaInstance$initStoreStateSubscribe$1) aLambdaS532S0200000_7.l1).LIZ.LJIIL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FrameLayout frameLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        String prefetchSessionId = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getPrefetchSessionId();
        CartParams cartParam = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getCartParam();
        View view = ((CartDialogFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izo);
        } else {
            frameLayout = null;
        }
        return new CartPageCallBackComponent(c360930Dyi, prefetchSessionId, cartParam, frameLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        JSONObject jSONObject = new JSONObject(GsonProtectorUtils.toJson(C363130E5k.LIZ(), (Map) aLambdaS532S0200000_7.l0));
        jSONObject.put("warning", ((C363660E7l) ((ALambdaS532S0200000_7) aLambdaS532S0200000_7.l1).l0).LJIIJ);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        FrameLayout frameLayout;
        C360930Dyi c360930Dyi = (C360930Dyi) aLambdaS532S0200000_7.l0;
        String prefetchSessionId = ((CartFragment) aLambdaS532S0200000_7.l1).getPrefetchSessionId();
        CartParams cartParam = ((CartFragment) aLambdaS532S0200000_7.l1).getCartParam();
        View view = ((CartFragment) aLambdaS532S0200000_7.l1).getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izo);
        } else {
            frameLayout = null;
        }
        return new CartPageCallBackComponent(c360930Dyi, prefetchSessionId, cartParam, frameLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache = ");
        if (((DownLinkDataResponse) aLambdaS532S0200000_7.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", postFrameNum = ");
        sb.append(((CartFragment) aLambdaS532S0200000_7.l1).y);
        sb.append(",main thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return new CartPageCallBackComponent((C360930Dyi) aLambdaS532S0200000_7.l0, ((NewCartActivity) aLambdaS532S0200000_7.l1).a4(), (CartParams) ((NewCartActivity) aLambdaS532S0200000_7.l1).f7196m.getValue(), (FrameLayout) ((NewCartActivity) aLambdaS532S0200000_7.l1).findViewById(R.id.izo));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache = ");
        if (((DownLinkDataResponse) aLambdaS532S0200000_7.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", postFrameNum = ");
        sb.append(((NewCartActivity) aLambdaS532S0200000_7.l1).w);
        sb.append(",main thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonDelayFunction", new ALambdaS832S0100000_1((Long) aLambdaS532S0200000_7.l1, 33));
        ((Function1) aLambdaS532S0200000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Object obj;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderScrollToPositionFunction", AFLambdaS303S0000000_7.get$arr$(478));
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS532S0200000_7.l0).LJIJI();
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("component_id");
        } else {
            obj = null;
        }
        boolean z = obj instanceof String;
        ((OrderScrollToPositionFunction) aLambdaS532S0200000_7.l1).LIZ.LJIILLIIL(c0e6yLJIJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerProcessor selfJudgeFrequency, node_name:");
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS532S0200000_7.l1).LJIJI();
        if (c0e6yLJIJI == null || (strLJIJ = c0e6yLJIJI.LJIJ()) == null) {
            strLJIJ = "";
        }
        sb.append(strLJIJ);
        sb.append(", fields: ");
        sb.append((Map) aLambdaS532S0200000_7.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上报埋点： report scene:");
        sb.append(((OrderSkeletonMonitorScene) aLambdaS532S0200000_7.l0).name());
        sb.append(" params:");
        sb.append((Map) aLambdaS532S0200000_7.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((OrderCommonYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LIZ.Kg(Intrinsics.areEqual((Strategy) aLambdaS532S0200000_7.l0, Strategy.Adjust.INSTANCE));
        Iterator<Function0<Unit>> it = ((OrderCommonYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LIZJ.iterator();
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            if (next != null) {
                next.invoke();
            }
        }
        ((OrderCommonYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LIZJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper", new ALambdaS838S0100000_7((OrderListRequestType) aLambdaS532S0200000_7.l0, 850));
        ((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LIZLLL.LJIILL(AFLambdaS303S0000000_7.get$arr$(543));
        ((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LIZLLL.LJI("OrderListRefreshHelper-showGULForErrorState");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String str;
        C361670Dzu c361670Dzu;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOrderListQuerySuccess sessionId不匹配, response session_id is ");
        sb.append(((C0E09) aLambdaS532S0200000_7.l0).LIZ);
        sb.append(", viewmodel session_id is ");
        OrderListViewModel orderListViewModel = ((OrderListRequestViewModel) aLambdaS532S0200000_7.l1).f;
        if (orderListViewModel != null && (c361670Dzu = orderListViewModel.b) != null) {
            str = c361670Dzu.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView  ");
        sb.append((OrderListTabLayout.BindType) aLambdaS532S0200000_7.l1);
        sb.append("  ");
        sb.append((C0E29) aLambdaS532S0200000_7.l0);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0E2A c0e2a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateIndicatorUI 差量更新浮标UI  old:");
        C0E29 c0e29 = ((OrderListTabLayout) aLambdaS532S0200000_7.l1).d;
        if (c0e29 != null) {
            c0e2a = c0e29.LIZLLL;
        } else {
            c0e2a = null;
        }
        sb.append(c0e2a);
        sb.append("  new:");
        sb.append(((C0E29) aLambdaS532S0200000_7.l0).LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        C0E05 c0e05 = ((OrderListStarter) aLambdaS532S0200000_7.l1).d;
        if (c0e05 != null && (orderCommonFirstScreenMonitor2 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.PRELOAD_TEMPLATE_START);
        }
        AtomicBoolean atomicBoolean = OrderCommonTemplateManager.LIZ;
        OrderCommonTemplateManager.LIZIZ((Context) aLambdaS532S0200000_7.l0, "yata_order_list");
        C0E05 c0e052 = ((OrderListStarter) aLambdaS532S0200000_7.l1).d;
        if (c0e052 != null && (orderCommonFirstScreenMonitor = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.PRELOAD_TEMPLATE_END);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        AbsPerfMonitor.recodeEnd$default((YataAdjustPerfMonitor) aLambdaS532S0200000_7.l0, YataPerfNode.LJFF, 0L, 2, null);
        AbsPerfMonitor.recodeEnd$default((YataAdjustPerfMonitor) aLambdaS532S0200000_7.l0, YataPerfNode.LIZLLL, 0L, 2, null);
        ((Function1) aLambdaS532S0200000_7.l1).invoke(C0E67.LIZJ(false, null, null, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportJsbUnRegister: ");
        sb.append((String) ((Map) aLambdaS532S0200000_7.l0).get("detail"));
        sb.append("; log_id = ");
        sb.append(((OrderListTracker) aLambdaS532S0200000_7.l1).LIZ.b.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(575));
        ((OrderListHeadRefreshHelper) aLambdaS532S0200000_7.l1).LJI = false;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(578));
        OrderListRefreshHelper orderListRefreshHelper = ((OrderListHeadRefreshHelper) aLambdaS532S0200000_7.l1).LIZ.G;
        if (orderListRefreshHelper != null) {
            orderListRefreshHelper.LIZLLL(OrderListRequestType.HEAD_REQUEST, (DownLinkDataResponse) aLambdaS532S0200000_7.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(621));
        super/*com.bytedance.ies.uikit.base.AbsActivity*/.onSaveInstanceState((Bundle) aLambdaS532S0200000_7.l0);
        ((Bundle) aLambdaS532S0200000_7.l0).putBoolean("ORDER_SEARCH_LOAD_AGAIN", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", AFLambdaS303S0000000_7.get$arr$(627));
        ((OrderSearchResultRefreshHelper) aLambdaS532S0200000_7.l1).getClass();
        ((OrderSearchResultRefreshHelper) aLambdaS532S0200000_7.l1).LIZ.Zm(false, false, new C0E0O(null, 1, false), null);
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", new ALambdaS838S0100000_7((OrderSearchRequestType) aLambdaS532S0200000_7.l0, 911));
        ((OrderSearchResultRefreshHelper) aLambdaS532S0200000_7.l1).LIZLLL.LJIILL(AFLambdaS303S0000000_7.get$arr$(631));
        ((OrderSearchResultRefreshHelper) aLambdaS532S0200000_7.l1).LIZLLL.LJI("OrderSearchResultRefreshHelper-showGULForErrorState");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        DownLinkData yataData;
        C351390DjK c351390DjK = ((SkuCommonUplinkController) aLambdaS532S0200000_7.l1).LIZIZ.LJ;
        YaTaInstance yaTaInstance = (YaTaInstance) aLambdaS532S0200000_7.l0;
        String logId = null;
        if (c351390DjK != null) {
            yataData = c351390DjK.getYataData();
        } else {
            yataData = null;
        }
        C0E6E c0e6e = C0E6E.LIZIZ;
        YataRefreshPerfMonitor yataRefreshPerfMonitor = new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_rollback");
        if (c351390DjK != null) {
            logId = c351390DjK.getLogId();
        }
        yaTaInstance.LJIJJLI(yataData, c0e6e, yataRefreshPerfMonitor, logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAddCartRequestEndForNew  responseCode:");
        C349810Dgm c349810Dgm = (C349810Dgm) aLambdaS532S0200000_7.l0;
        String message = null;
        if (c349810Dgm != null) {
            numValueOf = Integer.valueOf(c349810Dgm.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  throwable:");
        Throwable th = (Throwable) aLambdaS532S0200000_7.l1;
        if (th != null) {
            message = th.getMessage();
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAddCartRequestEndForOld  responseCode:");
        SkuOuterAddToCartResponse skuOuterAddToCartResponse = (SkuOuterAddToCartResponse) aLambdaS532S0200000_7.l0;
        String message = null;
        if (skuOuterAddToCartResponse != null) {
            numValueOf = Integer.valueOf(skuOuterAddToCartResponse.getStatusCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  throwable:");
        Throwable th = (Throwable) aLambdaS532S0200000_7.l1;
        if (th != null) {
            message = th.getMessage();
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLJIIJJI = ((C347930Ddk) aLambdaS532S0200000_7.l1).LJIIJJI();
        if (c349920DgxLJIIJJI != null && (c349910Dgw = c349920DgxLJIIJJI.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onOpenDetail schema is invalid; detailUrl:");
            sb.append((String) ((Ref.ObjectRef) aLambdaS532S0200000_7.l0).element);
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        IECSkuYataService skuYataService;
        ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger").d("successCallback");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
            Uri uri = (Uri) aLambdaS532S0200000_7.l1;
            Intrinsics.checkNotNull(uri);
            skuYataService.LJ(uri, (C0D1C) aLambdaS532S0200000_7.l0, null, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return "slice:SliceElementDiff:" + ((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getRenderContext().getBiz() + ':' + ((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getTemplateName() + ",OutOfBounds:" + ((IndexOutOfBoundsException) aLambdaS532S0200000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C327900CmX c327900CmX = ((C327910CmY) aLambdaS532S0200000_7.l0).LIZJ;
        if (c327900CmX != null) {
            C327880CmV c327880CmV = (C327880CmV) aLambdaS532S0200000_7.l1;
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = c327880CmV.a;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = c327900CmX.LIZIZ;
                anchorV4TrackerImplLIZIZ.LIZ(c327900CmX.LIZ, true, "", false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C327900CmX c327900CmX = ((C327910CmY) aLambdaS532S0200000_7.l0).LIZLLL;
        if (c327900CmX != null) {
            C327880CmV c327880CmV = (C327880CmV) aLambdaS532S0200000_7.l1;
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = c327880CmV.a;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = c327900CmX.LIZIZ;
                anchorV4TrackerImplLIZIZ.LIZ(c327900CmX.LIZ, true, "", false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String queryParameter = ((Uri) aLambdaS532S0200000_7.l1).getQueryParameter("biz_tag");
        if (queryParameter == null || queryParameter.length() == 0) {
            ECToast eCToast = ECToast.INSTANCE;
            Context context = (Context) aLambdaS532S0200000_7.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PluginResourcesKt.pluginResources((Context) aLambdaS532S0200000_7.l0).getString(R.string.__res_0x7f11296e));
            sb.append(" : biz_tag");
            eCToast.showToast(context, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((JediViewHolder) aLambdaS532S0200000_7.l0).getClass().getName());
        sb.append('_');
        sb.append(JvmClassMappingKt.getJavaClass((KClass) aLambdaS532S0200000_7.l1).getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Widget) aLambdaS532S0200000_7.l0).getClass().getName());
        sb.append('_');
        sb.append(JvmClassMappingKt.getJavaClass((KClass) aLambdaS532S0200000_7.l1).getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Widget) aLambdaS532S0200000_7.l0).getClass().getName());
        sb.append('_');
        sb.append(JvmClassMappingKt.getJavaClass((KClass) aLambdaS532S0200000_7.l1).getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Widget) aLambdaS532S0200000_7.l0).getClass().getName());
        sb.append('_');
        sb.append(JvmClassMappingKt.getJavaClass((KClass) aLambdaS532S0200000_7.l1).getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTag protocol type in the ECTagGroup must be slice,biz:");
        sb.append(((SlcECTagGroupElementViewManager) aLambdaS532S0200000_7.l1).getTemplateContext().getRenderContext().getBiz());
        sb.append(",templateName:");
        sb.append(((SlcECTagGroupElementViewManager) aLambdaS532S0200000_7.l1).getTemplateContext().getTemplateName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ((GalleryViewerV2) aLambdaS532S0200000_7.l0).dismiss();
        C354860Dov.LIZ(((C354470DoI) aLambdaS532S0200000_7.l1).LIZ.LIZLLL.LIZJ(), (InterfaceC355760DqN) ((C354470DoI) aLambdaS532S0200000_7.l1).LIZ.LIZ, "preview_click_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        BottomButtonComponent bottomButtonComponent = (BottomButtonComponent) aLambdaS532S0200000_7.l1;
        bottomButtonComponent.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = bottomButtonComponent.a;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("module_name", "add_cart_guide_popup"));
            anchorV4TrackerImplLIZIZ.LIZ("non_remind_btn_click", true, "", true, null);
        }
        C359340Dw9.LIZ("detail_add_cart_guide_closed");
        ((C0DDD) aLambdaS532S0200000_7.l0).LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String addCartPopupSchema;
        AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
        SkuComponentComponent skuComponentComponent = (SkuComponentComponent) aLambdaS532S0200000_7.l1;
        Activity activity = skuComponentComponent.LIZ;
        AnchorV4VM anchorV4VM = skuComponentComponent.LJ;
        AddCartMeta addCartMeta = ((SkuMeta) aLambdaS532S0200000_7.l0).getAddCartMeta();
        if (addCartMeta != null) {
            addCartPopupSchema = addCartMeta.getAddCartPopupSchema();
        } else {
            addCartPopupSchema = null;
        }
        anchorV4ToastUtil.getClass();
        AnchorV4ToastUtil.LIZJ(activity, anchorV4VM, addCartPopupSchema, 2000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String addCartPopupSchema;
        AddCartMeta addCartMeta;
        AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
        Context context = (Context) aLambdaS532S0200000_7.l0;
        AnchorV4VM anchorV4VM = ((CartAnimationManager) aLambdaS532S0200000_7.l1).LIZIZ;
        BottomButtonMeta bottomButtonMeta = anchorV4VM.R;
        if (bottomButtonMeta != null && (addCartMeta = bottomButtonMeta.getAddCartMeta()) != null) {
            addCartPopupSchema = addCartMeta.getAddCartPopupSchema();
        } else {
            addCartPopupSchema = null;
        }
        anchorV4ToastUtil.getClass();
        AnchorV4ToastUtil.LIZJ(context, anchorV4VM, addCartPopupSchema, 2000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        if (C327200ClP.LIZIZ(((AnchorV4Activity) aLambdaS532S0200000_7.l1).h4()) == null) {
            ((C326970Cl2) ((AnchorV4Activity) aLambdaS532S0200000_7.l1).l.getValue()).LJJII((C326980Cl3) aLambdaS532S0200000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            if (Intrinsics.areEqual(((JsonReader) aLambdaS532S0200000_7.l1).nextName(), "cells")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7(jsonReader, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 50));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new C331000CrX(listLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            if (Intrinsics.areEqual(((JsonReader) aLambdaS532S0200000_7.l0).nextName(), "slices")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader, 56));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
            }
        }
        return new BottomNavVO(listLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            if (Intrinsics.areEqual(((JsonReader) aLambdaS532S0200000_7.l0).nextName(), "slices")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader, 57));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
            }
        }
        return new TopBannerVO(listLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            linkedHashMap.put(((JsonReader) aLambdaS532S0200000_7.l0).nextName(), ((TypeAdapter) ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1).LIZJ.getValue()).com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0));
        }
        return new SlcStyle(linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        HashMap<String, Object> mapLIZIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            if (Intrinsics.areEqual(((JsonReader) aLambdaS532S0200000_7.l1).nextName(), "track_meta")) {
                mapLIZIZ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new C0CWA(mapLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        SkuViewModel.hl1((SkuViewModel) aLambdaS532S0200000_7.l1, "sku_panel_module_show", new Pair[]{TuplesKt.to("module_name", "sku_model_recommend"), TuplesKt.to(MiPushMessage.KEY_CONTENT, ((SpecInfo) aLambdaS532S0200000_7.l0).getExtraAttribute().getUserDeviceName())}, null, null, null, 28);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        JSONArray jSONArrayLJIILLIIL;
        PdpSchemaParam pdpSchemaParam = (PdpSchemaParam) aLambdaS532S0200000_7.l1;
        Uri uri = (Uri) aLambdaS532S0200000_7.l0;
        if (Intrinsics.areEqual(uri.getQueryParameter(pdpSchemaParam.LIZLLL()), "null")) {
            return new JSONArray();
        }
        String queryParameter = uri.getQueryParameter(pdpSchemaParam.LIZLLL());
        if (queryParameter != null && (jSONArrayLJIILLIIL = C337620D5h.LJIILLIIL(queryParameter)) != null) {
            return jSONArrayLJIILLIIL;
        }
        return new JSONArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String queryParameter = ((Uri) aLambdaS532S0200000_7.l0).getQueryParameter(((PdpSchemaParam) aLambdaS532S0200000_7.l1).LIZLLL());
        if (Intrinsics.areEqual(queryParameter, "null")) {
            return new JSONObject();
        }
        if (queryParameter != null) {
            return C337620D5h.LJIIZILJ(queryParameter);
        }
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C352400Dkx c352400Dkx;
        BuyNowFragment buyNowFragment = ((BuyNowYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LIZJ;
        boolean zAreEqual = Intrinsics.areEqual((Strategy) aLambdaS532S0200000_7.l0, Strategy.Adjust.INSTANCE);
        buyNowFragment.getClass();
        BuyNowLog.LIZLLL("BuyNowFragment", "onUpScreenStart");
        if (!zAreEqual && (c352400Dkx = buyNowFragment.k) != null) {
            c352400Dkx.LIZJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0D6Q c0d6q = new C0D6Q();
        c0d6q.a = "anchor_v3";
        Unit unit = null;
        c0d6q.post(null, null);
        try {
            Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS532S0200000_7.l1).element;
            if (dialog != null) {
                C338540D8v.LIZ(dialog);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ProductFeedStarter$start$8$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ((AbstractC335230CyM) aLambdaS532S0200000_7.l0).LIZIZ(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Unit unit;
        ((AbstractC335230CyM) aLambdaS532S0200000_7.l0).LIZIZ(false);
        try {
            Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS532S0200000_7.l1).element;
            if (dialog != null) {
                C338540D8v.LIZ(dialog);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ProductFeedStarter$start$9$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        LinearLayoutManager linearLayoutManager;
        AnchorV3Param anchorV3ParamAl1;
        C0DF7 c0df7;
        RecyclerView.LayoutManager layoutManager = ((ProductFeedAdapter) aLambdaS532S0200000_7.l0).u.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aLambdaS532S0200000_7.l1;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (itemCount > 2 && (itemCount - 1) - iFindLastVisibleItemPosition <= 3 && (((anchorV3ParamAl1 = productFeedContentFragment.xV().al1()) == null || anchorV3ParamAl1.getPageInternalFlowStyle() != PageInternalFlowStyle.PageInternalFlowStyleFirstCartTile.ordinal()) && (c0df7 = productFeedContentFragment.r) != null)) {
                c0df7.LIZIZ.ml1(C0DBN.LIZ(c0df7.LJI, c0df7.LJFF), false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:10:0x0024, B:14:0x0048, B:11:0x0035, B:8:0x001c, B:13:0x003d), top: B:19:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$115(kotlin.jvm.internal.ALambdaS532S0200000_7 r9) throws android.content.res.Resources.NotFoundException {
        /*
            java.lang.Object r1 = r9.l0
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r0 = "response"
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            java.lang.Object r1 = r9.l1
            com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent r1 = (com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent) r1
            boolean r0 = r1.LJFF
            r5 = 0
            if (r0 == 0) goto L61
            android.content.Context r3 = r1.LIZLLL()
            if (r3 == 0) goto L61
            if (r2 == 0) goto L24
            goto L35
        L1c:
            java.lang.String r0 = "msg"
            java.lang.String r4 = r2.optString(r0)     // Catch: java.lang.Exception -> L52
            if (r4 != 0) goto L48
        L24:
            android.content.res.Resources r1 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r3)     // Catch: java.lang.Exception -> L52
            r0 = 2131830605(0x7f11274d, float:1.9294212E38)
            java.lang.String r4 = r1.getString(r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L52
            goto L48
        L35:
            java.lang.String r0 = "status_code"
            int r0 = r2.optInt(r0)     // Catch: java.lang.Exception -> L52
            if (r0 != 0) goto L1c
            android.content.res.Resources r1 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r3)     // Catch: java.lang.Exception -> L52
            r0 = 2131830606(0x7f11274e, float:1.9294214E38)
            java.lang.String r4 = r1.getString(r0)     // Catch: java.lang.Exception -> L52
        L48:
            com.bytedance.android.ui.ec.widget.toast.ECToast r2 = com.bytedance.android.ui.ec.widget.toast.ECToast.INSTANCE     // Catch: java.lang.Exception -> L52
            r6 = 0
            r7 = 8
            r8 = r6
            com.bytedance.android.ui.ec.widget.toast.ECToast.showToast$default(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L52
            goto L61
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.new7.com7.CartEventCenterComponent$addCartSubscriber$1$onReceiveJsEvent$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
        L61:
            java.lang.Object r0 = r9.l1
            com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent r0 = (com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent) r0
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r2 = r0.LIZJ
            r1 = 0
            java.lang.String r0 = "add_cart_refresh"
            r2.bl1(r0, r1, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$115(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Map<String, Object> mapLJIILLIIL = ((C0E6Y) aLambdaS532S0200000_7.l0).LJIILLIIL();
        if (!((CartYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LJFF.contains(((C0E6Y) aLambdaS532S0200000_7.l0).getKey())) {
            Object objLIZ = C358450Dui.LIZ(mapLJIILLIIL, "fetch_recommend");
            if (!(objLIZ instanceof Boolean)) {
                objLIZ = null;
            }
            if (Intrinsics.areEqual(objLIZ, Boolean.TRUE)) {
                YaTaInstance yaTaInstanceInvoke = ((CartYataPageCallbackImpl) aLambdaS532S0200000_7.l1).LIZ.LIZIZ.LIZ.invoke();
                CartYataPageCallbackImpl cartYataPageCallbackImpl = (CartYataPageCallbackImpl) aLambdaS532S0200000_7.l1;
                C0E6Y c0e6y = (C0E6Y) aLambdaS532S0200000_7.l0;
                YaTaInstance yaTaInstance = yaTaInstanceInvoke;
                cartYataPageCallbackImpl.LJFF.add(c0e6y.getKey());
                yaTaInstance.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstance, null, c0e6y.getKey(), "asyncFetch", null, "asyncFetch_onComponentExposure"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final String strLJIJJ;
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS532S0200000_7.l0).LJIJI();
        String strLJIJ = null;
        if (c0e6yLJIJI != null) {
            strLJIJJ = c0e6yLJIJI.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        final Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonQueryWhenAppearFunction", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonQueryWhenAppearFunction$onExecuteSync$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("selfQueryWhenAppear renderNodeKey:");
                sb.append(strLJIJJ);
                sb.append("  fields:");
                sb.append(C599702Fk.LIZIZ(mapLJJII));
                return StringBuilderCache.release(sb);
            }
        });
        if (strLJIJJ == null) {
            C0E62 c0e62 = (C0E62) aLambdaS532S0200000_7.l0;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OrderCommonQueryWhenAppearFunction-doExecuteSync: ");
            C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJ = c0e6yLJIJI2.LJIJ();
            }
            sb2.append(strLJIJ);
            sb2.append("  renderNodeKey is null");
            sb.append(StringBuilderCache.release(sb2));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonQueryWhenAppearFunction) aLambdaS532S0200000_7.l1).LIZ.LJI(), "SELF_FUN_ERROR", string, MapsKt__MapsKt.emptyMap());
        }
        ((OrderCommonQueryWhenAppearFunction) aLambdaS532S0200000_7.l1).LIZ.LJIIIIZZ(new C0E00(strLJIJJ, mapLJJII));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String string;
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mapLJJII != null) {
            for (Map.Entry<String, Object> entry : mapLJJII.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put(key, string);
            }
        }
        ((OrderCommonUpdateRawParamsFunction) aLambdaS532S0200000_7.l1).LIZ.LJ(linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        IYaTaInstance iYaTaInstance = (IYaTaInstance) aLambdaS532S0200000_7.l0;
        if (iYaTaInstance.LJIILJJIL.LIZJ) {
            iYaTaInstance.LJ().LIZLLL().LIZ("yata_client_sdk_perf", ((C0E6R) aLambdaS532S0200000_7.l1).LIZIZ);
        } else {
            YataSDK.INSTANCE.getClass();
            IYataSdkConfig iYataSdkConfigLIZ = YataSDK.LIZ();
            if (iYataSdkConfigLIZ != null) {
                iYataSdkConfigLIZ.LIZ("yata_client_sdk_perf", new JSONObject(GsonProtectorUtils.toJson(C363130E5k.LIZ(), ((C0E6R) aLambdaS532S0200000_7.l1).LIZIZ)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numValueOf;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(532));
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState((Bundle) aLambdaS532S0200000_7.l0);
        ((Bundle) aLambdaS532S0200000_7.l0).putBoolean("ORDER_LIST_LOAD_AGAIN", true);
        Bundle bundle = (Bundle) aLambdaS532S0200000_7.l0;
        C0E26 c0e26 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJFF;
        if (c0e26 != null) {
            numValueOf = Integer.valueOf(c0e26.LIZLLL);
        } else {
            numValueOf = null;
        }
        bundle.putInt("tab_id", C337620D5h.LJI(numValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Map<String, NodeData> data;
        Collection<NodeData> collectionValues;
        DownLinkData yataData = ((DownLinkDataResponse) aLambdaS532S0200000_7.l0).getYataData();
        Integer numValueOf = null;
        if (yataData != null && (data = yataData.getData()) != null && (collectionValues = data.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                Object objLJIIIZ = ((NodeData) obj).LJIIIZ("y_card_tail", Reflection.getOrCreateKotlinClass(Boolean.class));
                if (!(objLJIIIZ instanceof Boolean)) {
                    objLJIIIZ = null;
                }
                if (Intrinsics.areEqual(objLJIIIZ, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        }
        ((OrderListTracker) aLambdaS532S0200000_7.l1).LJFF(Integer.valueOf(C337620D5h.LJI(numValueOf) + C337620D5h.LJIILJJIL(String.valueOf(((OrderListTracker) aLambdaS532S0200000_7.l1).LJ.get("first_screen_order_count")), 0)), "first_screen_order_count");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C361640Dzr c361640Dzr = (C361640Dzr) aLambdaS532S0200000_7.l0;
        OrderSearchResultActivity orderSearchResultActivity = (OrderSearchResultActivity) aLambdaS532S0200000_7.l1;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onOrderSearchResultQuerySuccess  sessionId不匹配 sessionId1:");
        sb2.append(c361640Dzr.LIZ);
        sb2.append(' ');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sessionId2:");
        sb3.append(orderSearchResultActivity.j4().b.LIZJ);
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result.size:");
        sb.append(((List) ((Ref.ObjectRef) aLambdaS532S0200000_7.l0).element).size());
        sb.append(",childCount:");
        sb.append(((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getChildCount());
        sb.append(",templateName:");
        sb.append(((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getTemplateName());
        sb.append(",biz:");
        sb.append(((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getRenderContext().getBiz());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0E12 c0e12;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListStateController", new ALambdaS838S0100000_7((OrderSearchRequestType) aLambdaS532S0200000_7.l0, 913));
        OrderSearchResultStateController orderSearchResultStateController = (OrderSearchResultStateController) aLambdaS532S0200000_7.l1;
        OrderSearchRequestType orderSearchRequestType = (OrderSearchRequestType) aLambdaS532S0200000_7.l0;
        orderSearchResultStateController.getClass();
        int i = C361820E0j.LIZ[orderSearchRequestType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                c0e12 = new C0E12(false, false, null);
            } else {
                c0e12 = new C0E12(true, true, null);
            }
        } else {
            c0e12 = new C0E12(false, false, null);
        }
        ((OrderSearchResultStateController) aLambdaS532S0200000_7.l1).LIZIZ(c0e12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        SkuCommonUplinkController skuCommonUplinkController = (SkuCommonUplinkController) aLambdaS532S0200000_7.l1;
        Function0 function0 = (Function0) aLambdaS532S0200000_7.l0;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("duration:");
        skuCommonUplinkController.getClass();
        sb2.append(System.currentTimeMillis() - skuCommonUplinkController.LIZJ);
        sb2.append("\t    ");
        sb.append(StringBuilderCache.release(sb2));
        sb.append((String) function0.invoke());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        return "slice:beforeAddChildren:" + ((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getRenderContext().getBiz() + ':' + ((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).getTemplateContext().getTemplateName() + ",children:" + ((ArrayList) ((BaseSlcViewGroupManager) aLambdaS532S0200000_7.l1).I4).size() + ",view:" + ((ViewGroup) aLambdaS532S0200000_7.l0).getChildCount();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String str;
        SkuEmptyContainerActivity skuEmptyContainerActivity;
        SkuYataTracker skuYataTrackerZk1 = ((SkuYataFragment) aLambdaS532S0200000_7.l1).getViewModel().Zk1();
        if (skuYataTrackerZk1.LIZ.getSceneType() == 201) {
            str = "livesdk_product_params_duration_new";
        } else {
            str = "product_params_duration_new";
        }
        skuYataTrackerZk1.LIZJ(str, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - skuYataTrackerZk1.LIZ.getResumeTime()))));
        C351870Dk6 c351870Dk6 = skuYataTrackerZk1.LJII;
        for (C351820Dk1 c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst(); c351820Dk1PollFirst != null; c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst()) {
            c351870Dk6.LIZ.invoke(c351820Dk1PollFirst);
        }
        super/*androidx.fragment.app.DialogFragment*/.onDismiss((DialogInterface) aLambdaS532S0200000_7.l0);
        FragmentActivity activity = ((SkuYataFragment) aLambdaS532S0200000_7.l1).getActivity();
        if ((activity instanceof SkuEmptyContainerActivity) && (skuEmptyContainerActivity = (SkuEmptyContainerActivity) activity) != null) {
            skuEmptyContainerActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        SkuBusinessMonitor skuBusinessMonitor;
        boolean zLJIIZILJ = ((SkuYataFragment) aLambdaS532S0200000_7.l1).getSkuCommonAbility().LJIIZILJ((C358600Dux) aLambdaS532S0200000_7.l0);
        if (zLJIIZILJ) {
            ((SkuYataFragment) aLambdaS532S0200000_7.l1).getStatusController().LIZJ(SkuYataStatusController.StatusType.DOUBLE_BALL);
        }
        C349920Dgx c349920DgxYk1 = ((SkuYataFragment) aLambdaS532S0200000_7.l1).getViewModel().Yk1();
        if (c349920DgxYk1 != null && (skuBusinessMonitor = c349920DgxYk1.LIZJ) != null) {
            C358600Dux model = (C358600Dux) aLambdaS532S0200000_7.l0;
            Intrinsics.checkNotNullParameter(model, "model");
            skuBusinessMonitor.LIZIZ = 0;
            skuBusinessMonitor.LIZJ = zLJIIZILJ;
            skuBusinessMonitor.LIZLLL = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("show_loading", zLJIIZILJ ? 1 : 0);
            jSONObject.put("trigger", model.LIZIZ);
            jSONObject.put("operator_type", model.LIZJ);
            skuBusinessMonitor.LIZ("loading_start", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String string;
        Object obj = ((Map) aLambdaS532S0200000_7.l0).get("show_dou_campaign");
        if (obj != null && (string = obj.toString()) != null && !StringsKt__StringsKt.isBlank(string)) {
            SkuParams skuParams = ((SkuYataAssembleDataController) aLambdaS532S0200000_7.l1).LIZ.getViewModel().a;
            String transmissibleJson = ((SkuYataAssembleDataController) aLambdaS532S0200000_7.l1).LIZ.getViewModel().a.getTransmissibleJson();
            if (string == null) {
                string = "";
            }
            skuParams.setTransmissibleJson(StringExtensionsKt.putJSONValue(transmissibleJson, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_dou_campaign", string))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        boolean zBooleanValue;
        Boolean bool;
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        Object obj = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("is_queue_continue_enable");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C351870Dk6 c351870Dk6 = ((SkuYataPollQueueEvents) aLambdaS532S0200000_7.l1).LIZ.getViewModel().Zk1().LJII;
        for (C351820Dk1 c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst(); c351820Dk1PollFirst != null; c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst()) {
            c351870Dk6.LIZ.invoke(c351820Dk1PollFirst);
        }
        C351870Dk6 c351870Dk62 = ((SkuYataPollQueueEvents) aLambdaS532S0200000_7.l1).LIZ.getViewModel().Zk1().LJII;
        c351870Dk62.LIZIZ = zBooleanValue;
        if (!zBooleanValue) {
            for (C351820Dk1 c351820Dk1PollFirst2 = c351870Dk62.LIZJ.pollFirst(); c351820Dk1PollFirst2 != null; c351820Dk1PollFirst2 = c351870Dk62.LIZJ.pollFirst()) {
                c351870Dk62.LIZ.invoke(c351820Dk1PollFirst2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Object obj;
        Map mapEmptyMap;
        String string;
        Map<String, Object> mapLJIIIIZZ = ((C0E62) aLambdaS532S0200000_7.l0).LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            obj = mapLJIIIIZZ.get("common_event_params");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        if (mapLJJII == null) {
            mapLJJII = MapsKt__MapsKt.emptyMap();
        }
        SkuYataTracker skuYataTrackerZk1 = ((SkuYataUpdateCommonEventParams) aLambdaS532S0200000_7.l1).LIZ.getViewModel().Zk1();
        Map map = MapsKt__MapsKt.plus(mapEmptyMap, mapLJJII);
        synchronized (skuYataTrackerZk1) {
            Intrinsics.checkNotNullParameter(map, "map");
            for (Map.Entry entry : map.entrySet()) {
                Map<String, String> map2 = skuYataTrackerZk1.LJFF;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                map2.put(key, string);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Object obj;
        Map mapEmptyMap;
        Map mapEmptyMap2;
        Map<String, Object> mapLJIIIIZZ = ((C0E62) aLambdaS532S0200000_7.l0).LJIIIIZZ();
        Object obj2 = null;
        if (mapLJIIIIZZ != null) {
            obj = mapLJIIIIZZ.get("common_event_params");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("common_event_params");
        }
        if (!(obj2 instanceof Map) || (mapEmptyMap2 = (Map) obj2) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        ((SkuYataUpdateLocalCommonEventParams) aLambdaS532S0200000_7.l1).LIZ.getViewModel().Zk1().LIZLLL(MapsKt__MapsKt.plus(mapEmptyMap, mapEmptyMap2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C596920NMp c596920NMp = (C596920NMp) aLambdaS532S0200000_7.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS532S0200000_7.l0;
        c596920NMp.getClass();
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(c596920NMp.getQContext().context(), true)), R.layout.__res_0x7f0d34ca, viewGroup, false, 4, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u), new ACListenerS41S0100000_3(c596920NMp, 250));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C598970NUm c598970NUm = (C598970NUm) aLambdaS532S0200000_7.l1;
        LazyStatusView lazyStatusView = (LazyStatusView) aLambdaS532S0200000_7.l0;
        c598970NUm.getClass();
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(c598970NUm.getQContext().context(), true)), R.layout.__res_0x7f0d0e77, lazyStatusView, false, 4, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.x9o), new ACListenerS44S0100000_7(c598970NUm, 68));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C598970NUm c598970NUm = (C598970NUm) aLambdaS532S0200000_7.l1;
        LazyStatusView lazyStatusView = (LazyStatusView) aLambdaS532S0200000_7.l0;
        c598970NUm.getClass();
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(c598970NUm.getQContext().context(), true)), R.layout.__res_0x7f0d0e77, lazyStatusView, false, 4, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, layoutParams);
        view$default.setPadding(0, 0, 0, ExtensionsKt.LIZ(180));
        c598970NUm.d0().f7288m.LIZIZ(c598970NUm.i0(), new AObjectS141S0100000_1(view$default, 8), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.x9o), new ACListenerS44S0100000_7(c598970NUm, 69));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws Throwable {
        if (C337140D3l.LJ() && ((ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1).LJJLI() < 0) {
            PdpTaskManager pdpTaskManager = ((ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1).f.P2;
            final ConfigPageAdapterComponent configPageAdapterComponent = (ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1;
            C0D3Q c0d3q = new C0D3Q() { // from class: X.0CoM
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    configPageAdapterComponent.f.Bl1();
                }

                {
                    super(3);
                }
            };
            TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
            pdpTaskManager.LJII(c0d3q, false);
        } else {
            ((ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1).f.Bl1();
        }
        InterfaceC333750Cvy interfaceC333750Cvy = ((ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1).f.f7054X;
        if (interfaceC333750Cvy != null) {
            interfaceC333750Cvy.onFirstFrameRendered();
        }
        ((ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1).f.Pl1();
        if (C334320Cwt.LIZLLL && !C334320Cwt.LJI) {
            final ConfigPageAdapterComponent configPageAdapterComponent2 = (ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1;
            Single singleObserveOn = Single.create(new SingleOnSubscribe() { // from class: X.0CtC
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<IECMallFeedComponent> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Lazy<Boolean> lazy = GULShowManager.LIZJ;
                    C361400DzT.LIZIZ(configPageAdapterComponent2.g);
                    ConfigPageAdapterComponent configPageAdapterComponent3 = configPageAdapterComponent2;
                    IECMallFeedComponent iECMallFeedComponentLIZ = C361400DzT.LIZ(configPageAdapterComponent3.f, configPageAdapterComponent3.g, null);
                    if (iECMallFeedComponentLIZ != null) {
                        it.onSuccess(iECMallFeedComponentLIZ);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final AnchorV4Adapter anchorV4Adapter = (AnchorV4Adapter) aLambdaS532S0200000_7.l0;
            final ConfigPageAdapterComponent configPageAdapterComponent3 = (ConfigPageAdapterComponent) aLambdaS532S0200000_7.l1;
            singleObserveOn.subscribe(new SingleObserver<IECMallFeedComponent>() { // from class: X.0CtA
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(IECMallFeedComponent iECMallFeedComponent) {
                    IECMallFeedComponent t2 = iECMallFeedComponent;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    anchorV4Adapter.F = t2;
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    AnchorV4Adapter anchorV4Adapter2 = anchorV4Adapter;
                    Lazy<Boolean> lazy = GULShowManager.LIZJ;
                    ConfigPageAdapterComponent configPageAdapterComponent4 = configPageAdapterComponent3;
                    anchorV4Adapter2.F = C361400DzT.LIZ(configPageAdapterComponent4.f, configPageAdapterComponent4.g, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        GalleryBottomConfig galleryBottomConfig = null;
        List listLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (Intrinsics.areEqual(strNextName, "config")) {
                JsonReader reader = (JsonReader) aLambdaS532S0200000_7.l1;
                PackTypeAdapterHelper helper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                Intrinsics.checkNotNullParameter(reader, "reader");
                Intrinsics.checkNotNullParameter(helper, "helper");
                galleryBottomConfig = (GalleryBottomConfig) C0DZH.LJI(reader, new ALambdaS532S0200000_7(reader, helper, 58));
            } else if (Intrinsics.areEqual(strNextName, "slices")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, jsonReader, 51));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new GalleryBottom(galleryBottomConfig, listLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        HashMap mapLJFF = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (Intrinsics.areEqual(strNextName, "visibility")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                mapLJFF = C0DZH.LJFF(jsonReader, false, new ALambdaS891S0100000_7(jsonReader, 137));
                if (!(mapLJFF instanceof Map)) {
                    mapLJFF = null;
                }
            } else if (Intrinsics.areEqual(strNextName, "add_cart_toast")) {
                iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l1);
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new GalleryBottomConfig(mapLJFF, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        VideoModel videoModelLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (Intrinsics.areEqual(strNextName, "tab_name")) {
                strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
            } else if (Intrinsics.areEqual(strNextName, UGCMonitor.TYPE_VIDEO)) {
                videoModelLIZ = VideoModelTypeAdapterHelper.LIZ((JsonReader) aLambdaS532S0200000_7.l1, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0);
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new VideoHolderItem(strLJII, videoModelLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        String strLJII = null;
        HashMap<String, Object> mapLIZJ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -1607490048) {
                    if (iHashCode != -896455731) {
                        if (iHashCode == 966040102 && strNextName.equals("detail_images")) {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                            listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS891S0100000_7(jsonReader, 142));
                        }
                    } else if (strNextName.equals("supermarket_cart_bar_data")) {
                        mapLIZJ = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZJ((JsonReader) aLambdaS532S0200000_7.l0);
                    }
                } else if (strNextName.equals("comment_preload_data")) {
                    strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new C328690Cno(listLIZ, strLJII, mapLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        while (true) {
            HashMap mapLJFF = null;
            while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
                if (Intrinsics.areEqual(((JsonReader) aLambdaS532S0200000_7.l0).nextName(), "action_list")) {
                    JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                    mapLJFF = C0DZH.LJFF(jsonReader, false, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader, 54));
                    if (mapLJFF instanceof Map) {
                    }
                } else {
                    ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
                }
            }
            return new C0CXG(mapLJFF);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Config config = null;
        List listLIZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (Intrinsics.areEqual(strNextName, "config")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                config = (Config) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 380));
            } else if (Intrinsics.areEqual(strNextName, "slices")) {
                JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                listLIZ = C0DZH.LIZ(jsonReader2, new ALambdaS480S0200000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, jsonReader2, 63));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new TopNavVO(config, listLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numLIZLLL = null;
        HashMap<String, Object> mapLIZIZ = null;
        HashMap<String, Object> mapLIZIZ2 = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -1617835906) {
                    if (iHashCode != 435967548) {
                        if (iHashCode == 1159722105 && strNextName.equals("track_meta")) {
                            mapLIZIZ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                        }
                    } else if (strNextName.equals("float_track_meta")) {
                        mapLIZIZ2 = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                    }
                } else if (strNextName.equals("video_type")) {
                    numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeadVideoExtraInfo(numLIZLLL, mapLIZIZ, mapLIZIZ2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        HeadVideoExtraInfo headVideoExtraInfo = null;
        C0CWA c0cwa = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (Intrinsics.areEqual(strNextName, "head_video")) {
                JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                headVideoExtraInfo = (HeadVideoExtraInfo) C0DZH.LJI(jsonReader, new ALambdaS532S0200000_7(jsonReader, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 77));
            } else if (Intrinsics.areEqual(strNextName, "more_video")) {
                JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                c0cwa = (C0CWA) C0DZH.LJI(jsonReader2, new ALambdaS532S0200000_7(jsonReader2, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 78));
            } else {
                ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
            }
        }
        return new VideoExtraInfo(headVideoExtraInfo, c0cwa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Map mapEmptyMap;
        Map<String, Object> mapLJIIIIZZ = ((C0E62) aLambdaS532S0200000_7.l0).LJIIIIZZ();
        Object obj = null;
        if (mapLJIIIIZZ != null) {
            obj = mapLJIIIIZZ.get("common_event_params");
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Object> mapLJJII = ((C0E62) aLambdaS532S0200000_7.l0).LJJII();
        if (mapLJJII == null) {
            mapLJJII = MapsKt__MapsKt.emptyMap();
        }
        C353740Dn7 c353740Dn7 = ((SelfUpdateCommonEventParamsFunction) aLambdaS532S0200000_7.l1).LIZ.c;
        Map<String, ? extends Object> paramsMap = MapsKt__MapsKt.plus(mapEmptyMap, mapLJJII);
        c353740Dn7.getClass();
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        c353740Dn7.LJ.LIZ(paramsMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Float fValueOf;
        String strLJIJJ;
        Object objLJJIFFI = ((C0E62) aLambdaS532S0200000_7.l0).LJJIFFI("page", Reflection.getOrCreateKotlinClass(Number.class));
        String strLJIJ = null;
        if (!(objLJJIFFI instanceof Number)) {
            objLJJIFFI = null;
        }
        Number number = (Number) objLJJIFFI;
        if (number != null) {
            fValueOf = Float.valueOf(number.floatValue());
        } else {
            fValueOf = null;
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonScrollToGULFunction", new ALambdaS832S0100000_1(fValueOf, 34));
        if (fValueOf == null) {
            C0E62 c0e62 = (C0E62) aLambdaS532S0200000_7.l0;
            StringBuilder sb = new StringBuilder();
            Object objLJJIFFI2 = c0e62.LJJIFFI("page", Reflection.getOrCreateKotlinClass(Object.class));
            if (!(objLJJIFFI2 instanceof Object)) {
                objLJJIFFI2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OrderCommonScrollToGULFunction-doExecuteSync: page is null  page:");
            sb2.append(objLJJIFFI2);
            sb2.append("  ");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("renderNodeKey:");
            C0E6Y c0e6yLJIJI = c0e62.LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb3.append(strLJIJJ);
            sb3.append(' ');
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("name:");
            C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJ = c0e6yLJIJI2.LJIJ();
            }
            sb4.append(strLJIJ);
            sb.append(StringBuilderCache.release(sb4));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonScrollToGULFunction) aLambdaS532S0200000_7.l1).LIZ.LJI(), "SELF_FUN_ERROR", string, MapsKt__MapsKt.emptyMap());
        } else {
            ((OrderCommonScrollToGULFunction) aLambdaS532S0200000_7.l1).LIZ.LJIIZILJ(fValueOf.floatValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJIJJ;
        Object objLJJIFFI = ((C0E62) aLambdaS532S0200000_7.l0).LJJIFFI("theme", Reflection.getOrCreateKotlinClass(String.class));
        String strLJIJ = null;
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        String str = (String) objLJJIFFI;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonSetStatusBarFunction", new ALambdaS105S1000000_7(str, 66));
        if (Intrinsics.areEqual(str, "dark")) {
            ImmersionBar immersionBarWith = ImmersionBar.with(((OrderCommonSetStatusBarFunction) aLambdaS532S0200000_7.l1).LIZ);
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(false);
                immersionBarWith.init();
            }
        } else if (Intrinsics.areEqual(str, "light")) {
            ImmersionBar immersionBarWith2 = ImmersionBar.with(((OrderCommonSetStatusBarFunction) aLambdaS532S0200000_7.l1).LIZ);
            if (immersionBarWith2 != null) {
                immersionBarWith2.statusBarDarkFont(true);
                immersionBarWith2.init();
            }
        } else {
            C0E62 c0e62 = (C0E62) aLambdaS532S0200000_7.l0;
            StringBuilder sb = new StringBuilder();
            Object objLJJIFFI2 = c0e62.LJJIFFI("theme", Reflection.getOrCreateKotlinClass(Object.class));
            if (!(objLJJIFFI2 instanceof Object)) {
                objLJJIFFI2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OrderCommonSetStatusBarFunction-doExecuteSync: theme is other  origin:");
            sb2.append(objLJJIFFI2);
            sb2.append(' ');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("renderNodeKey:");
            C0E6Y c0e6yLJIJI = c0e62.LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb3.append(strLJIJJ);
            sb3.append(' ');
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("name:");
            C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJ = c0e6yLJIJI2.LJIJ();
            }
            sb4.append(strLJIJ);
            sb.append(StringBuilderCache.release(sb4));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonSetStatusBarFunction) aLambdaS532S0200000_7.l1).LIZIZ.LJI(), "SELF_FUN_ERROR", string, MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0E1a] */
    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        DownLinkDataResponse downLinkDataResponseLIZLLL;
        String bizIdentity;
        Integer numValueOf;
        DownLinkDataResponse downLinkDataResponseLIZLLL2;
        DownLinkData yataData;
        OrderCacheManager orderCacheManager = (OrderCacheManager) aLambdaS532S0200000_7.l1;
        List<SingleOrderListCache> list = orderCacheManager.LJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SingleOrderListCache singleOrderListCache = (SingleOrderListCache) obj;
            if (singleOrderListCache.isExpired() || !singleOrderListCache.isValid()) {
                arrayList.add(obj);
            }
        }
        orderCacheManager.LJ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        C0E0O c0e0o = (C0E0O) aLambdaS532S0200000_7.l0;
        C0E0O c0e0o2 = null;
        if (c0e0o != null && (downLinkDataResponseLIZLLL = c0e0o.LIZLLL()) != null && downLinkDataResponseLIZLLL.getYataData() != null) {
            final OrderCacheManager orderCacheManager2 = (OrderCacheManager) aLambdaS532S0200000_7.l1;
            C0E0O c0e0o3 = (C0E0O) aLambdaS532S0200000_7.l0;
            final String str = orderCacheManager2.LIZLLL;
            List<SingleOrderListCache> list2 = orderCacheManager2.LJ;
            String str2 = orderCacheManager2.LJIIIIZZ;
            OrderListParams orderListParams = orderCacheManager2.LIZIZ;
            if (orderListParams == null || (bizIdentity = orderListParams.getBizIdentity()) == null) {
                bizIdentity = "";
            }
            OrderListParams orderListParams2 = orderCacheManager2.LIZIZ;
            if (orderListParams2 != null) {
                numValueOf = Integer.valueOf(orderListParams2.getTabId());
            } else {
                numValueOf = null;
            }
            OrderListCacheKey orderListCacheKey = new OrderListCacheKey(str2, bizIdentity, String.valueOf(numValueOf));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c0e0o3 != null && (downLinkDataResponseLIZLLL2 = c0e0o3.LIZLLL()) != null && (yataData = downLinkDataResponseLIZLLL2.getYataData()) != null) {
                C362310E2g c362310E2g = new C362310E2g(C363040E5b.LIZIZ(yataData));
                final Ref.IntRef intRef = new Ref.IntRef();
                c362310E2g.LIZ(new InterfaceC362300E2f() { // from class: X.0E1a
                    @Override // X.InterfaceC362300E2f
                    public final NodeData LIZ(String nodeKey, NodeData nodeData) {
                        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                        if (!Intrinsics.areEqual(str, orderCacheManager2.LIZLLL) || nodeData == null) {
                            return null;
                        }
                        nodeData.LJIILIIL();
                        return nodeData;
                    }

                    @Override // X.InterfaceC362300E2f
                    public final C362020E1d LIZIZ(String nodeKey, String str3, NodeData nodeData) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                        boolean z2 = false;
                        if (Intrinsics.areEqual(str, orderCacheManager2.LIZLLL)) {
                            boolean zContains = CollectionsKt___CollectionsKt.contains(orderCacheManager2.LIZJ.getNodeBlackList(), str3);
                            if (nodeData != null) {
                                Object objLJIIIZ = nodeData.LJIIIZ("y_card_tail", Reflection.getOrCreateKotlinClass(Boolean.class));
                                if (!(objLJIIIZ instanceof Boolean)) {
                                    objLJIIIZ = null;
                                }
                                if (Intrinsics.areEqual(objLJIIIZ, Boolean.TRUE)) {
                                    intRef.element++;
                                }
                            }
                            if (intRef.element >= orderCacheManager2.LIZJ.getCacheOrderCount()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!zContains && !z) {
                                z2 = true;
                            }
                            return new C362020E1d(z2, z);
                        }
                        return new C362020E1d(false, false);
                    }
                });
                c0e0o2 = new C0E0O(new DownLinkDataResponse(C363040E5b.LIZ(c362310E2g.LIZ)), c0e0o3.LIZJ(), c0e0o3.LIZIZ());
            }
            list2.add(new SingleOrderListCache(orderListCacheKey, jCurrentTimeMillis, c0e0o2));
            ((OrderCacheManager) aLambdaS532S0200000_7.l1).LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0E1D c0e1d;
        if (((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LJFF) {
            Lazy lazy = OrderCommonLog.LIZ;
            final AFLambdaS303S0000000_7 msg = AFLambdaS303S0000000_7.get$arr$(539);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ((ExecutorService) OrderCommonLog.LIZ.getValue()).execute(new Runnable() { // from class: X.01p3
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "OrderListRefreshHelper";

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ECLogService eCLogService = ECLogService.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("order_common_");
                        sb.append(this.a);
                        ILogger.DefaultImpls.w$default(eCLogService.tag(StringBuilderCache.release(sb)), msg.invoke(), null, 2, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.OrderCommonLog$w$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            });
        } else {
            switch (C361930E0u.LIZ[((OrderListRequestType) aLambdaS532S0200000_7.l0).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    c0e1d = new C0E1D(true, false);
                    break;
                case 7:
                case 8:
                case 9:
                    c0e1d = new C0E1D(false, true);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRefreshHelper", new ALambdaS838S0100000_7((OrderListRequestType) aLambdaS532S0200000_7.l0, 845));
            OrderListRefreshHelper orderListRefreshHelper = (OrderListRefreshHelper) aLambdaS532S0200000_7.l1;
            orderListRefreshHelper.LJFF = true;
            OrderListFragment orderListFragment = orderListRefreshHelper.LIZ;
            OrderListRequestType orderListRequestType = (OrderListRequestType) aLambdaS532S0200000_7.l0;
            orderListFragment.getClass();
            Intrinsics.checkNotNullParameter(orderListRequestType, "<set-?>");
            orderListFragment.q = orderListRequestType;
            ((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LIZ.lo(false, null);
            OrderListRefreshHelper orderListRefreshHelper2 = (OrderListRefreshHelper) aLambdaS532S0200000_7.l1;
            OrderListViewModel orderListViewModel = orderListRefreshHelper2.LIZIZ;
            int i = orderListViewModel.e + 1;
            orderListViewModel.e = i;
            if (((OrderListRequestType) aLambdaS532S0200000_7.l0) == OrderListRequestType.HEAD_REQUEST) {
                Iterator it = ((ArrayList) orderListRefreshHelper2.LJII).iterator();
                while (it.hasNext()) {
                    ((InterfaceC360590DyA) it.next()).LJFF();
                }
            }
            C0E07 c0e07 = new C0E07((OrderListRequestType) aLambdaS532S0200000_7.l0, i, false, c0e1d.LIZ, c0e1d.LIZIZ, ((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LIZIZ.c, 96);
            OrderListRequestViewModel orderListRequestViewModel = ((OrderListRefreshHelper) aLambdaS532S0200000_7.l1).LIZ.g;
            if (orderListRequestViewModel != null) {
                orderListRequestViewModel.LIZ(c0e07, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C0E12 c0e12;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListStateController", new ALambdaS838S0100000_7((OrderListRequestType) aLambdaS532S0200000_7.l0, 852));
        C361850E0m c361850E0m = (C361850E0m) aLambdaS532S0200000_7.l1;
        OrderListRequestType orderListRequestType = (OrderListRequestType) aLambdaS532S0200000_7.l0;
        c361850E0m.getClass();
        switch (C361960E0x.LIZ[orderListRequestType.ordinal()]) {
            case 1:
            case 8:
            case 9:
                c0e12 = new C0E12(false, false, null);
                break;
            case 2:
            case 5:
            case 6:
                c0e12 = new C0E12(true, false, null);
                break;
            case 3:
            case 4:
            case 7:
                c0e12 = new C0E12(true, true, c361850E0m.LJII.zV().b.LJIIIIZZ);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ((C361850E0m) aLambdaS532S0200000_7.l1).LIZIZ(c0e12);
        ((C361850E0m) aLambdaS532S0200000_7.l1).LJIIIIZZ.LIZLLL();
        switch (C361950E0w.LIZ[((OrderListRequestType) aLambdaS532S0200000_7.l0).ordinal()]) {
            case 1:
            case 2:
            case 3:
                ((C361850E0m) aLambdaS532S0200000_7.l1).LJIIIZ.f = false;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        int iIntValue;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        if (!Intrinsics.areEqual(((C361640Dzr) aLambdaS532S0200000_7.l0).LIZ, ((OrderSearchResultActivity) aLambdaS532S0200000_7.l1).j4().b.LIZJ)) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultActivity", new ALambdaS532S0200000_7((C361640Dzr) aLambdaS532S0200000_7.l0, (OrderSearchResultActivity) aLambdaS532S0200000_7.l1, 175));
        } else {
            DownLinkDataResponse downLinkDataResponse = ((C361640Dzr) aLambdaS532S0200000_7.l0).LIZIZ;
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultActivity", new ALambdaS838S0100000_7(downLinkDataResponse, 897));
            ((OrderSearchResultActivity) aLambdaS532S0200000_7.l1).Zm(false, downLinkDataResponse.isSuccess(), new C0E0O(downLinkDataResponse, 1, false), null);
            if (downLinkDataResponse.isSuccess()) {
                C0E05 c0e05 = ((OrderSearchResultActivity) aLambdaS532S0200000_7.l1).s;
                if (c0e05 != null && (orderCommonFirstScreenMonitor2 = c0e05.LIZ) != null) {
                    orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.YATA_RENDER_START);
                }
                ((OrderSearchResultActivity) aLambdaS532S0200000_7.l1).d4().LIZJ(OrderSearchRequestType.FOOT_REQUEST, downLinkDataResponse);
            }
            C0E05 c0e052 = ((OrderSearchResultActivity) aLambdaS532S0200000_7.l1).s;
            if (c0e052 != null && (orderCommonFirstScreenMonitor = c0e052.LIZ) != null) {
                MonitorScenes monitorScenes = MonitorScenes.EC_PERF_PAGE_SHOW_ORDER_SEARCH_RESULT;
                Integer statusCode = downLinkDataResponse.getStatusCode();
                if (statusCode != null) {
                    iIntValue = statusCode.intValue();
                } else {
                    iIntValue = -1;
                }
                orderCommonFirstScreenMonitor.LIZLLL(monitorScenes, Integer.valueOf(iIntValue), downLinkDataResponse.getStatusMsg());
            }
            OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(617));
            EventBusWrapper.removeSticky(((C361640Dzr) aLambdaS532S0200000_7.l0).getClass());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String addCartPopupSchema;
        BottomButtonMeta bottomButtonMetaValue;
        AddCartMeta addCartMeta;
        BottomButtonMeta bottomButtonMetaValue2;
        AddCartMeta addCartMeta2;
        BottomButtonMeta bottomButtonMetaValue3;
        AddCartMeta addCartMeta3;
        ToastElement addCartToast;
        BottomButtonVO bottomButtonVO = ((BottomButtonComponent) aLambdaS532S0200000_7.l1).f;
        if (bottomButtonVO != null && (bottomButtonMetaValue2 = bottomButtonVO.getBottomButtonMetaValue()) != null && (addCartMeta2 = bottomButtonMetaValue2.getAddCartMeta()) != null && addCartMeta2.getAddCartAnimationStyle() == 1) {
            BottomButtonVO bottomButtonVO2 = ((BottomButtonComponent) aLambdaS532S0200000_7.l1).f;
            if (bottomButtonVO2 != null && (bottomButtonMetaValue3 = bottomButtonVO2.getBottomButtonMetaValue()) != null && (addCartMeta3 = bottomButtonMetaValue3.getAddCartMeta()) != null && (addCartToast = addCartMeta3.getAddCartToast()) != null) {
                Context context = (Context) aLambdaS532S0200000_7.l0;
                BottomButtonComponent bottomButtonComponent = (BottomButtonComponent) aLambdaS532S0200000_7.l1;
                AnchorV4ToastUtil.LIZ(AnchorV4ToastUtil.LIZ, context, addCartToast, bottomButtonComponent.a, new ALambdaS838S0100000_7(bottomButtonComponent, 215), 8);
            }
        } else {
            AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
            Context context2 = ((BottomButtonComponent) aLambdaS532S0200000_7.l1).c.getContext();
            BottomButtonComponent bottomButtonComponent2 = (BottomButtonComponent) aLambdaS532S0200000_7.l1;
            AnchorV4VM anchorV4VM = bottomButtonComponent2.a;
            BottomButtonVO bottomButtonVO3 = bottomButtonComponent2.f;
            if (bottomButtonVO3 != null && (bottomButtonMetaValue = bottomButtonVO3.getBottomButtonMetaValue()) != null && (addCartMeta = bottomButtonMetaValue.getAddCartMeta()) != null) {
                addCartPopupSchema = addCartMeta.getAddCartPopupSchema();
            } else {
                addCartPopupSchema = null;
            }
            anchorV4ToastUtil.getClass();
            AnchorV4ToastUtil.LIZJ(context2, anchorV4VM, addCartPopupSchema, 0L);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numLIZLLL = null;
        Float fLIZJ = null;
        HeaderContentModel headerContentModel = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case 3049826:
                        if (!strNextName.equals("cell")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            headerContentModel = (HeaderContentModel) C0DZH.LJI(jsonReader, new ALambdaS532S0200000_7(jsonReader, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 47));
                            break;
                        }
                    case 100346066:
                        if (!strNextName.equals("index")) {
                            break;
                        } else {
                            numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 176286925:
                        if (!strNextName.equals("click_action")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 1910897543:
                        if (!strNextName.equals("scaling")) {
                            break;
                        } else {
                            fLIZJ = C0DZH.LIZJ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new C330960CrT(numLIZLLL, fLIZJ, headerContentModel, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        String strLJII2 = null;
        JsonObject jsonObject = null;
        ConfigMode configMode = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -1354792126) {
                    if (iHashCode != 3355) {
                        if (iHashCode != 116079) {
                            if (iHashCode == 3076010 && strNextName.equals("data")) {
                                jsonObject = (JsonObject) GsonProtectorUtils.fromJson(((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZ, (JsonReader) aLambdaS532S0200000_7.l1, JsonObject.class);
                            }
                        } else if (strNextName.equals("url")) {
                            strLJII2 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                        }
                    } else if (strNextName.equals("id")) {
                        strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                    }
                } else if (strNextName.equals("config")) {
                    JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                    configMode = (ConfigMode) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 357));
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeaderPendantLynx(strLJII, strLJII2, jsonObject, configMode);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer numLIZLLL = null;
        String strLJII = null;
        ConfigMode configMode = null;
        HeaderSliceModel headerSliceModel = null;
        HeaderPendantNative headerPendantNative = null;
        HeaderPendantLynx headerPendantLynx = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1354792126:
                        if (!strNextName.equals("config")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            configMode = (ConfigMode) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 357));
                            break;
                        }
                    case -1052618729:
                        if (!strNextName.equals("native")) {
                            break;
                        } else {
                            JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                            headerPendantNative = (HeaderPendantNative) C0DZH.LJI(jsonReader2, new ALambdaS532S0200000_7(jsonReader2, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 52));
                            break;
                        }
                    case -522207747:
                        if (!strNextName.equals("pendant_type")) {
                            break;
                        } else {
                            numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 3355:
                        if (!strNextName.equals("id")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 3337239:
                        if (!strNextName.equals("lynx")) {
                            break;
                        } else {
                            JsonReader jsonReader3 = (JsonReader) aLambdaS532S0200000_7.l1;
                            headerPendantLynx = (HeaderPendantLynx) C0DZH.LJI(jsonReader3, new ALambdaS532S0200000_7(jsonReader3, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 50));
                            break;
                        }
                    case 109526418:
                        if (!strNextName.equals("slice")) {
                            break;
                        } else {
                            JsonReader jsonReader4 = (JsonReader) aLambdaS532S0200000_7.l1;
                            headerSliceModel = (HeaderSliceModel) C0DZH.LJI(jsonReader4, new ALambdaS532S0200000_7(jsonReader4, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 53));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeaderPendantModel(numLIZLLL, strLJII, configMode, headerSliceModel, headerPendantNative, headerPendantLynx);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        Integer numLIZLLL = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1522372607:
                        if (!strNextName.equals("max_tab_num")) {
                            break;
                        } else {
                            numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -1289167206:
                        if (!strNextName.equals("expand")) {
                            break;
                        } else {
                            Boolean boolLIZIZ = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ != null) {
                                zBooleanValue = boolLIZIZ.booleanValue();
                                break;
                            } else {
                                zBooleanValue = false;
                                break;
                            }
                        }
                    case -253005230:
                        if (!strNextName.equals("new_style")) {
                            break;
                        } else {
                            Boolean boolLIZIZ2 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ2 != null) {
                                zBooleanValue2 = boolLIZIZ2.booleanValue();
                                break;
                            } else {
                                zBooleanValue2 = false;
                                break;
                            }
                        }
                    case 3552126:
                        if (!strNextName.equals("tabs")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7(jsonReader, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 49));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeaderPendantNative(listLIZ, zBooleanValue, numLIZLLL, zBooleanValue2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        SlcElement slcElement = null;
        HashMap<String, Object> mapLIZIZ = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = null;
        ISlice iSliceLJ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1273531672:
                        if (!strNextName.equals("slice_id")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -599359390:
                        if (!strNextName.equals("slice_template_data")) {
                            break;
                        } else {
                            mapLIZIZ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -372251513:
                        if (!strNextName.equals("slice_template")) {
                            break;
                        } else {
                            slcElement = (SlcElement) GsonProtectorUtils.fromJson(((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZ, (JsonReader) aLambdaS532S0200000_7.l1, SlcElement.class);
                            break;
                        }
                    case 109526418:
                        if (!strNextName.equals("slice")) {
                            break;
                        } else {
                            iSliceLJ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LJ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 279805371:
                        if (!strNextName.equals("show_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeaderSliceModel(strLJII, slcElement, mapLIZIZ, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___, iSliceLJ);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        List listLIZ = null;
        HashMap<String, Object> mapLIZJ = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1649728759:
                        if (!strNextName.equals("label_list")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS891S0100000_7(jsonReader, 136));
                            break;
                        }
                    case -1532887371:
                        if (!strNextName.equals("start_index")) {
                            break;
                        } else {
                            Integer numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL != null) {
                                iIntValue = numLIZLLL.intValue();
                                break;
                            } else {
                                iIntValue = 0;
                                break;
                            }
                        }
                    case -407761836:
                        if (!strNextName.equals("total_count")) {
                            break;
                        } else {
                            Integer numLIZLLL2 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL2 != null) {
                                iIntValue2 = numLIZLLL2.intValue();
                                break;
                            } else {
                                iIntValue2 = 0;
                                break;
                            }
                        }
                    case 3373707:
                        if (!strNextName.equals("name")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 1159722105:
                        if (!strNextName.equals("track_meta")) {
                            break;
                        } else {
                            mapLIZJ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZJ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new C331490CsK(strLJII, iIntValue, listLIZ, iIntValue2, mapLIZJ);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        GalleryBottom galleryBottom = null;
        GalleryPendants galleryPendants = null;
        GalleryConfig galleryConfig = null;
        C329160CoZ c329160CoZ = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1383228885:
                        if (!strNextName.equals("bottom")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            galleryBottom = (GalleryBottom) C0DZH.LJI(jsonReader, new ALambdaS532S0200000_7(jsonReader, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 57));
                            break;
                        }
                    case -1354792126:
                        if (!strNextName.equals("config")) {
                            break;
                        } else {
                            JsonReader reader = (JsonReader) aLambdaS532S0200000_7.l1;
                            PackTypeAdapterHelper helper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            Intrinsics.checkNotNullParameter(reader, "reader");
                            Intrinsics.checkNotNullParameter(helper, "helper");
                            galleryConfig = (GalleryConfig) C0DZH.LJI(reader, new ALambdaS838S0100000_7(reader, 360));
                            break;
                        }
                    case 3347973:
                        if (!strNextName.equals(MetaBox.TYPE)) {
                            break;
                        } else {
                            JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                            c329160CoZ = (C329160CoZ) C0DZH.LJI(jsonReader2, new ALambdaS838S0100000_7(jsonReader2, 361));
                            break;
                        }
                    case 314378327:
                        if (!strNextName.equals("pendants")) {
                            break;
                        } else {
                            JsonReader jsonReader3 = (JsonReader) aLambdaS532S0200000_7.l1;
                            galleryPendants = (GalleryPendants) C0DZH.LJI(jsonReader3, new ALambdaS532S0200000_7(jsonReader3, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 59));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new GalleryVO(galleryBottom, galleryPendants, galleryConfig, c329160CoZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        GalleryConfig galleryConfig = null;
        List listLIZ = null;
        PendantContainer pendantContainer = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -1354792126) {
                    if (iHashCode != -899648223) {
                        if (iHashCode == 1785167222 && strNextName.equals("lynx_pendant_container")) {
                            PackTypeAdapterHelper packTypeAdapterHelper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader reader = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper.getClass();
                            Intrinsics.checkNotNullParameter(reader, "reader");
                            pendantContainer = (PendantContainer) C0DZH.LJI(reader, new ALambdaS532S0200000_7(reader, packTypeAdapterHelper, 71));
                        }
                    } else if (strNextName.equals("slices")) {
                        JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                        listLIZ = C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, jsonReader, 52));
                    }
                } else if (strNextName.equals("config")) {
                    JsonReader reader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                    PackTypeAdapterHelper helper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                    Intrinsics.checkNotNullParameter(reader2, "reader");
                    Intrinsics.checkNotNullParameter(helper, "helper");
                    galleryConfig = (GalleryConfig) C0DZH.LJI(reader2, new ALambdaS838S0100000_7(reader2, 360));
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new GalleryPendants(galleryConfig, listLIZ, pendantContainer);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x001c. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$60(kotlin.jvm.internal.ALambdaS532S0200000_7 r7) {
        /*
            r6 = 0
            r2 = r6
            r4 = r6
        L3:
            r5 = 0
        L4:
            java.lang.Object r0 = r7.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r7.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.lang.String r1 = r0.nextName()
            if (r1 == 0) goto L1f
            int r0 = r1.hashCode()
            switch(r0) {
                case -1618089502: goto L27;
                case -636964152: goto L43;
                case -625107343: goto L5a;
                case 110621003: goto L6f;
                default: goto L1f;
            }
        L1f:
            java.lang.Object r0 = r7.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            r0.skipValue()
            goto L4
        L27:
            java.lang.String r0 = "video_list"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r3 = r7.l1
            com.google.gson.stream.JsonReader r3 = (com.google.gson.stream.JsonReader) r3
            kotlin.jvm.internal.ALambdaS891S0100000_7 r2 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            java.lang.Object r1 = r7.l0
            com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper r1 = (com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper) r1
            r0 = 141(0x8d, float:1.98E-43)
            r2.<init>(r1, r0)
            java.util.List r2 = X.C0DZH.LIZ(r3, r2)
            goto L4
        L43:
            java.lang.String r0 = "anchor_index"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r7.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.lang.Integer r0 = X.C0DZH.LIZLLL(r0)
            if (r0 == 0) goto L3
            int r5 = r0.intValue()
            goto L4
        L5a:
            java.lang.String r0 = "anchor_video"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r1 = r7.l1
            com.google.gson.stream.JsonReader r1 = (com.google.gson.stream.JsonReader) r1
            java.lang.Object r0 = r7.l0
            com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper r0 = (com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper) r0
            com.bytedance.android.shopping.anchorv4.dto.base.VideoModel r6 = com.bytedance.android.shopping.anchorv4.dto.adapter.VideoModelTypeAdapterHelper.LIZ(r1, r0)
            goto L4
        L6f:
            java.lang.String r0 = "track"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r1 = r7.l0
            com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper r1 = (com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper) r1
            java.lang.Object r0 = r7.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.util.HashMap r4 = r1.LIZIZ(r0)
            goto L4
        L84:
            com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo r0 = new com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo
            r0.<init>(r6, r5, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$60(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x001e. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.ALambdaS532S0200000_7 r10) {
        /*
            r3 = 0
            r4 = r3
            r5 = r3
            r7 = r3
            r9 = r3
        L5:
            r6 = 0
        L6:
            java.lang.Object r0 = r10.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r10.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.lang.String r1 = r0.nextName()
            if (r1 == 0) goto L21
            int r0 = r1.hashCode()
            switch(r0) {
                case -1565111597: goto Lad;
                case -1555693311: goto L92;
                case -1383304148: goto L77;
                case -1003455201: goto L66;
                case -16903079: goto L40;
                case 1004831270: goto L29;
                default: goto L21;
            }
        L21:
            java.lang.Object r0 = r10.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            r0.skipValue()
            goto L6
        L29:
            java.lang.String r0 = "round_corner"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r0 = r10.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.lang.Integer r0 = X.C0DZH.LIZLLL(r0)
            if (r0 == 0) goto L5
            int r6 = r0.intValue()
            goto L6
        L40:
            java.lang.String r0 = "url_model"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r0 = r10.l0
            com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper r0 = (com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper) r0
            java.lang.Object r2 = r10.l1
            com.google.gson.stream.JsonReader r2 = (com.google.gson.stream.JsonReader) r2
            r0.getClass()
            java.lang.String r0 = "reader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 377(0x179, float:5.28E-43)
            r1.<init>(r2, r0)
            java.lang.Object r3 = X.C0DZH.LJI(r2, r1)
            com.bytedance.android.ec.model.ECUrlModel r3 = (com.bytedance.android.ec.model.ECUrlModel) r3
            goto L6
        L66:
            java.lang.String r0 = "tint_color"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r0 = r10.l1
            com.google.gson.stream.JsonReader r0 = (com.google.gson.stream.JsonReader) r0
            java.lang.String r7 = X.C0DZH.LJII(r0)
            goto L6
        L77:
            java.lang.String r0 = "border"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r2 = r10.l1
            com.google.gson.stream.JsonReader r2 = (com.google.gson.stream.JsonReader) r2
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 363(0x16b, float:5.09E-43)
            r1.<init>(r2, r0)
            java.lang.Object r9 = X.C0DZH.LJI(r2, r1)
            com.bytedance.android.shopping.anchorv4.dto.base.Border r9 = (com.bytedance.android.shopping.anchorv4.dto.base.Border) r9
            goto L6
        L92:
            java.lang.String r0 = "native_model"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r2 = r10.l1
            com.google.gson.stream.JsonReader r2 = (com.google.gson.stream.JsonReader) r2
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 365(0x16d, float:5.11E-43)
            r1.<init>(r2, r0)
            java.lang.Object r4 = X.C0DZH.LJI(r2, r1)
            com.bytedance.android.shopping.anchorv4.dto.base.LocalImage r4 = (com.bytedance.android.shopping.anchorv4.dto.base.LocalImage) r4
            goto L6
        Lad:
            java.lang.String r0 = "gecko_model"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            java.lang.Object r2 = r10.l1
            com.google.gson.stream.JsonReader r2 = (com.google.gson.stream.JsonReader) r2
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 364(0x16c, float:5.1E-43)
            r1.<init>(r2, r0)
            java.lang.Object r5 = X.C0DZH.LJI(r2, r1)
            X.083l r5 = (X.C20974083l) r5
            goto L6
        Lc8:
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r2 = new com.bytedance.android.shopping.anchorv4.dto.base.ImageModel
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$62(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___2 = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___3 = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___4 = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___5 = null;
        IAction iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___6 = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -2009938232:
                        if (!strNextName.equals("enter_foreground_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___5 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -933600136:
                        if (!strNextName.equals("half_expand_to_full_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___6 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -249779972:
                        if (!strNextName.equals("page_slide_after_comment_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___4 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 999862295:
                        if (!strNextName.equals("after_render_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 1062861503:
                        if (!strNextName.equals("page_slide_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___3 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 2047646740:
                        if (!strNextName.equals("before_render_actions")) {
                            break;
                        } else {
                            iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___2 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZ().com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new C328650Cnk(iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___2, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___3, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___4, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___5, iActionCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C348080Ddz c348080Ddz = (C348080Ddz) aLambdaS532S0200000_7.l1;
        Map<String, String> trackMeta = ((SkuAddCartGuideInfo) aLambdaS532S0200000_7.l0).getTrackMeta();
        if (trackMeta == null) {
            trackMeta = MapsKt__MapsKt.emptyMap();
        }
        SkuViewModel skuViewModel = c348080Ddz.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TuplesKt.to("page_name", "sku"));
        ArrayList arrayList = new ArrayList(trackMeta.size());
        for (Map.Entry<String, String> entry : trackMeta.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Pair[0]));
        SkuViewModel.hl1(skuViewModel, "non_remind_btn_click", (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]), null, null, null, 28);
        C359340Dw9.LIZ("sku_add_cart_guide_closed");
        SkuViewModel skuViewModel3 = ((C348080Ddz) aLambdaS532S0200000_7.l1).a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel3;
        }
        skuViewModel2.el1(2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        List listLIZ2 = null;
        List listLIZ3 = null;
        List listLIZ4 = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1514196637:
                        if (!strNextName.equals("left_bottom")) {
                            break;
                        } else {
                            listLIZ = C0DZH.LIZ((JsonReader) aLambdaS532S0200000_7.l0, new ALambdaS891S0100000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1, 146));
                            break;
                        }
                    case -966253391:
                        if (!strNextName.equals("top_left")) {
                            break;
                        } else {
                            listLIZ4 = C0DZH.LIZ((JsonReader) aLambdaS532S0200000_7.l0, new ALambdaS891S0100000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1, 149));
                            break;
                        }
                    case 116576946:
                        if (!strNextName.equals("top_right")) {
                            break;
                        } else {
                            listLIZ3 = C0DZH.LIZ((JsonReader) aLambdaS532S0200000_7.l0, new ALambdaS891S0100000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1, 148));
                            break;
                        }
                    case 1699249582:
                        if (!strNextName.equals("right_bottom")) {
                            break;
                        } else {
                            listLIZ2 = C0DZH.LIZ((JsonReader) aLambdaS532S0200000_7.l0, new ALambdaS891S0100000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new PendantContainer(listLIZ, listLIZ2, listLIZ3, listLIZ4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        SlcElement slcElement = null;
        String strLJII2 = null;
        String strLJII3 = null;
        String strLJII4 = null;
        String strLJII5 = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case 112680:
                        if (!strNextName.equals("raw")) {
                            break;
                        } else {
                            slcElement = (SlcElement) GsonProtectorUtils.fromJson(((PackTypeAdapterHelper) aLambdaS532S0200000_7.l1).LIZ, (JsonReader) aLambdaS532S0200000_7.l0, SlcElement.class);
                            break;
                        }
                    case 112787:
                        if (!strNextName.equals("ref")) {
                            break;
                        } else {
                            strLJII2 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 116079:
                        if (!strNextName.equals("url")) {
                            break;
                        } else {
                            strLJII3 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 3373707:
                        if (!strNextName.equals("name")) {
                            break;
                        } else {
                            strLJII5 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 3575610:
                        if (!strNextName.equals("type")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 351608024:
                        if (!strNextName.equals("version")) {
                            break;
                        } else {
                            strLJII4 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new TemplateNode(strLJII, slcElement, strLJII2, strLJII3, strLJII4, strLJII5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        boolean z;
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate start savedInstanceState: ");
        if (((Bundle) aLambdaS532S0200000_7.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        BuyNowLog.LIZLLL("BuyNowFullscreenActivity", StringBuilderCache.release(sb));
        ((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1).overridePendingTransition(R.anim.__res_0x7f01013d, R.anim.__res_0x7f010130);
        super/*com.bytedance.ies.uikit.base.AbsActivity*/.onCreate((Bundle) aLambdaS532S0200000_7.l0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1, R.layout.__res_0x7f0d05ed);
        C337600D5f.LIZ((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1);
        BuyNowFullscreenActivity buyNowFullscreenActivity = (BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1;
        buyNowFullscreenActivity.a = C350540Dhx.LIZ(buyNowFullscreenActivity.getIntent().getStringExtra("PrefetchSessionId"), (Uri) ((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1).getIntent().getParcelableExtra("Schema"), (BuyNowOrderSchema) ((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1).getIntent().getParcelableExtra("OrderSchema"), ((BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1).getIntent().getStringExtra("source_btm_token"), 1.0f);
        BuyNowFullscreenActivity buyNowFullscreenActivity2 = (BuyNowFullscreenActivity) aLambdaS532S0200000_7.l1;
        BuyNowFragment buyNowFragment = buyNowFullscreenActivity2.a;
        if (buyNowFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = buyNowFullscreenActivity2.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.cvq, buyNowFragment);
            fragmentTransactionBeginTransaction.commit();
        }
        BuyNowLog.LIZLLL("BuyNowFullscreenActivity", "onCreate end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Map<String, Object> mapEmptyMap;
        String key;
        Object objFirstOrNull;
        Object objLIZ;
        Map mapEmptyMap2;
        Object objLIZ2;
        List list;
        Map mapEmptyMap3;
        Map mapEmptyMap4;
        Object objFirstOrNull2;
        List list2;
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS532S0200000_7.l0).LJIJI();
        if (c0e6yLJIJI == null || (mapEmptyMap = c0e6yLJIJI.LJIILLIIL()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C0E6Y c0e6yLJIJI2 = ((C0E62) aLambdaS532S0200000_7.l0).LJIJI();
        Object obj = "";
        if (c0e6yLJIJI2 == null || (key = c0e6yLJIJI2.getKey()) == null) {
            key = "";
        }
        Object objLIZ3 = C358450Dui.LIZ(C358450Dui.LIZ(mapEmptyMap, "basic_info"), "product_id");
        Object objLIZ4 = null;
        if ((objLIZ3 instanceof String) && objLIZ3 != null) {
            obj = objLIZ3;
        }
        Object objLIZ5 = C358450Dui.LIZ(C358450Dui.LIZ(mapEmptyMap, "invalid_recommend_info"), "product_list");
        if ((objLIZ5 instanceof List) && (list2 = (List) objLIZ5) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
        } else {
            objFirstOrNull = null;
        }
        Object objLIZ6 = C358450Dui.LIZ(objFirstOrNull, "add_cart_schema");
        if (!(objLIZ6 instanceof String)) {
            objLIZ6 = null;
        }
        Object objLIZ7 = C358450Dui.LIZ(mapEmptyMap, "invalid_recommend_info");
        if (objLIZ7 != null) {
            objLIZ = C358450Dui.LIZ(objLIZ7, "find_more");
        } else {
            objLIZ = null;
        }
        if (!(objLIZ instanceof Map) || (mapEmptyMap2 = (Map) objLIZ) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        if (mapEmptyMap.containsKey("invalid_recommend_info")) {
            Object objLIZ8 = C358450Dui.LIZ(mapEmptyMap, "invalid_recommend_info");
            if (objLIZ8 != null) {
                objLIZ2 = C358450Dui.LIZ(objLIZ8, "product_list");
            } else {
                objLIZ2 = null;
            }
            if (objLIZ2 instanceof List) {
                list = (List) objLIZ2;
            } else {
                list = null;
            }
            if (list != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                objLIZ4 = C358450Dui.LIZ(objFirstOrNull2, "log_data_struct");
            }
            if (!(objLIZ4 instanceof Map) || (mapEmptyMap3 = (Map) objLIZ4) == null) {
                mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
            }
            CartViewModel cartViewModel = ((RecommendShowTrackerFunction) aLambdaS532S0200000_7.l1).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid_recommend_show_product:");
            sb.append(key);
            cartViewModel.Zk1("show_product", StringBuilderCache.release(sb), mapEmptyMap3);
            CartViewModel cartViewModel2 = ((RecommendShowTrackerFunction) aLambdaS532S0200000_7.l1).LIZ;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("tab_name", "cart_invalid_similar_close"), TuplesKt.to("invalid_product_id", obj), TuplesKt.to("btm", "c0.d0"));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid_recommend_show_product_close:");
            sb2.append(key);
            cartViewModel2.Zk1("cart_list_tab_show", StringBuilderCache.release(sb2), mapMapOf);
            if (objLIZ6 != null) {
                CartViewModel cartViewModel3 = ((RecommendShowTrackerFunction) aLambdaS532S0200000_7.l1).LIZ;
                Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "c0.d0"));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("invalid_recommend_show_product_add_cart:");
                sb3.append(key);
                cartViewModel3.Zk1("show_add_to_cart", StringBuilderCache.release(sb3), mapMapOf2);
            }
            if (!mapEmptyMap2.isEmpty()) {
                Object objLIZ9 = C358450Dui.LIZ(mapEmptyMap2, "log_data_struct");
                if (!(objLIZ9 instanceof Map) || (mapEmptyMap4 = (Map) objLIZ9) == null) {
                    mapEmptyMap4 = MapsKt__MapsKt.emptyMap();
                }
                CartViewModel cartViewModel4 = ((RecommendShowTrackerFunction) aLambdaS532S0200000_7.l1).LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("invalid_recommend_show_product_find_more:");
                sb4.append(key);
                cartViewModel4.Zk1("cart_list_tab_show", StringBuilderCache.release(sb4), mapEmptyMap4);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String str;
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Number number;
        Number number2;
        Number number3;
        Long lValueOf;
        Number number4;
        Boolean boolValueOf;
        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
        if (iECMallFeedServiceLIZJ != null) {
            Context context = (Context) aLambdaS532S0200000_7.l0;
            boolean mallFeedApiCacheEnable = ((CartGULView) aLambdaS532S0200000_7.l1).getMallFeedApiCacheEnable();
            ECMallFeedConfigGenerator eCMallFeedConfigGenerator = new ECMallFeedConfigGenerator(mallFeedApiCacheEnable);
            C360620DyD stickyConfig = ((CartGULView) aLambdaS532S0200000_7.l1).getStickyConfig();
            Intrinsics.checkNotNullParameter(stickyConfig, "stickyConfig");
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && (boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus())) != null && !boolValueOf.booleanValue()) {
                str = "看了又看";
            } else {
                str = "你可能会喜欢";
            }
            Integer numValueOf = Integer.valueOf(((Number) eCMallFeedConfigGenerator.LIZIZ.getValue()).intValue());
            if (mallFeedApiCacheEnable) {
                Object obj = eCMallFeedConfigGenerator.LIZ.get("api_cache_valid_period");
                if ((obj instanceof Number) && (number4 = (Number) obj) != null) {
                    lValueOf = Long.valueOf(number4.longValue());
                } else {
                    lValueOf = null;
                }
                eCMallFeedApiCacheConfig = new ECMallFeedApiCacheConfig("product_cart_page", 1, lValueOf);
            } else {
                eCMallFeedApiCacheConfig = null;
            }
            if (eCMallFeedConfigGenerator.LIZJ) {
                Object obj2 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_first_screen_enable");
                if (!(obj2 instanceof Boolean)) {
                    obj2 = null;
                }
                Boolean bool = Boolean.TRUE;
                boolean zAreEqual = Intrinsics.areEqual(obj2, bool);
                Object obj3 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_first_screen_count");
                if ((obj3 instanceof Number) && (number3 = (Number) obj3) != null) {
                    iIntValue = number3.intValue();
                } else {
                    iIntValue = 0;
                }
                Object obj4 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_enable");
                if (!(obj4 instanceof Boolean)) {
                    obj4 = null;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(obj4, bool);
                Object obj5 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_count");
                if ((obj5 instanceof Number) && (number2 = (Number) obj5) != null) {
                    iIntValue2 = number2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Object obj6 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_immediate");
                if ((obj6 instanceof Number) && (number = (Number) obj6) != null) {
                    iIntValue3 = number.intValue();
                } else {
                    iIntValue3 = 0;
                }
                eCMallFeedImagePrefetchConfig = new ECMallFeedImagePrefetchConfig(zAreEqual, iIntValue, zAreEqual2, iIntValue2, iIntValue3);
            } else {
                eCMallFeedImagePrefetchConfig = null;
            }
            ECMallFeedConfig eCMallFeedConfig = new ECMallFeedConfig("product_cart_page", str, numValueOf, eCMallFeedApiCacheConfig, eCMallFeedImagePrefetchConfig, null, stickyConfig, null, null, 3136);
            ECMallFeedContainerAbility eCMallFeedContainerAbility = new ECMallFeedContainerAbility((Context) aLambdaS532S0200000_7.l0, ((CartGULView) aLambdaS532S0200000_7.l1).getObjectContainer());
            final boolean mallFeedApiCacheEnable2 = ((CartGULView) aLambdaS532S0200000_7.l1).getMallFeedApiCacheEnable();
            final C360930Dyi objectContainer = ((CartGULView) aLambdaS532S0200000_7.l1).getObjectContainer();
            final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7((CartGULView) aLambdaS532S0200000_7.l1, 738);
            return iECMallFeedServiceLIZJ.createFeedComponent(context, eCMallFeedConfig, eCMallFeedContainerAbility, new IECMallFeedStateListener(mallFeedApiCacheEnable2, objectContainer, aLambdaS838S0100000_7) { // from class: X.0Dx6
                public final boolean LIZ;
                public final C360930Dyi LIZIZ;
                public final Function0<Unit> LIZJ;
                public boolean LIZLLL;

                public final void LIZ() {
                    YaTaInstance yaTaInstanceInvoke;
                    C359780Dwr c359780Dwr;
                    Function0<YaTaInstance> function0;
                    C360930Dyi c360930Dyi = this.LIZIZ;
                    if (c360930Dyi != null && (c359780Dwr = c360930Dyi.LIZIZ) != null && (function0 = c359780Dwr.LIZ) != null) {
                        yaTaInstanceInvoke = function0.invoke();
                    } else {
                        yaTaInstanceInvoke = null;
                    }
                    if (!Intrinsics.areEqual(C359900Dx3.LIZ(yaTaInstanceInvoke, null), Boolean.TRUE)) {
                        this.LIZJ.invoke();
                    }
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
                public final void onFeedStateChanged(ECMallFeedState state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    boolean z = true;
                    switch (C588330Mvc.LIZ[state.ordinal()]) {
                        case 1:
                        case 2:
                            if (this.LIZ && this.LIZLLL && state == ECMallFeedState.REFRESHING) {
                                LIZ();
                            } else {
                                z = false;
                            }
                            this.LIZLLL = z;
                            break;
                        case 3:
                        case 4:
                        case 5:
                            if (!this.LIZLLL) {
                                LIZ();
                                this.LIZLLL = true;
                                break;
                            }
                            break;
                        case 6:
                        case 7:
                            this.LIZLLL = false;
                            break;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(aLambdaS838S0100000_7, "showGULView");
                    this.LIZ = mallFeedApiCacheEnable2;
                    this.LIZIZ = objectContainer;
                    this.LIZJ = aLambdaS838S0100000_7;
                }
            });
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Float fValueOf;
        String str;
        Long lValueOf;
        String strLJIJJ;
        String strLJIJJ2;
        long jLongValue;
        Number number;
        Number number2;
        Object objLJJIFFI = ((C0E62) aLambdaS532S0200000_7.l0).LJJIFFI("scrollTop", Reflection.getOrCreateKotlinClass(List.class));
        if (!(objLJJIFFI instanceof List)) {
            objLJJIFFI = null;
        }
        List<Map> list = (List) objLJJIFFI;
        if (list != null) {
            C0E62 c0e62 = (C0E62) aLambdaS532S0200000_7.l0;
            OrderCommonRegisterScrollStrategyFunction orderCommonRegisterScrollStrategyFunction = (OrderCommonRegisterScrollStrategyFunction) aLambdaS532S0200000_7.l1;
            for (Map map : list) {
                Object obj = map.get("len");
                if ((obj instanceof Number) && (number2 = (Number) obj) != null) {
                    fValueOf = Float.valueOf(SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(number2.floatValue()), OrderCommonPageConfig.LIZ()));
                } else {
                    fValueOf = null;
                }
                Object obj2 = map.get("event_name");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Object obj3 = map.get("repeat_time");
                if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                    lValueOf = Long.valueOf(number.longValue());
                } else {
                    lValueOf = null;
                }
                C0E6Y c0e6yLJIJI = c0e62.LJIJI();
                if (c0e6yLJIJI != null) {
                    strLJIJJ = c0e6yLJIJI.LJIJJ();
                } else {
                    strLJIJJ = null;
                }
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("OrderCommonRegisterScrollStrategyFunction", new ALambdaS135S1200000_4(fValueOf, str, lValueOf, 3));
                if (fValueOf != null && str != null && !StringsKt__StringsKt.isBlank(str) && lValueOf != null && strLJIJJ != null) {
                    StringBuilder sb = new StringBuilder();
                    C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
                    if (c0e6yLJIJI2 != null) {
                        strLJIJJ2 = c0e6yLJIJI2.LJIJJ();
                    } else {
                        strLJIJJ2 = null;
                    }
                    sb.append(strLJIJJ2);
                    sb.append(str);
                    sb.append(fValueOf.floatValue());
                    sb.append(lValueOf.longValue());
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C0E16 c0e16 = orderCommonRegisterScrollStrategyFunction.LIZ;
                    float fFloatValue = fValueOf.floatValue();
                    if (str == null) {
                        str = "";
                    }
                    if (lValueOf.longValue() < 0) {
                        jLongValue = Long.MAX_VALUE;
                    } else {
                        jLongValue = lValueOf.longValue();
                    }
                    c0e16.LJIJ(string, new C361890E0q(jLongValue, str, strLJIJJ, fFloatValue));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig;
        String str;
        OrderListViewModel orderListViewModelZV;
        C361670Dzu c361670Dzu;
        OrderListParams orderListParams;
        Map<String, String> schemaParamsMap;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Number number;
        Number number2;
        Number number3;
        Long lValueOf;
        Number number4;
        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
        if (iECMallFeedServiceLIZJ != null) {
            Context context = (Context) aLambdaS532S0200000_7.l0;
            OrderListGULView orderListGULView = (OrderListGULView) aLambdaS532S0200000_7.l1;
            OrderListGULView.ECMallFeedConfigGenerator eCMallFeedConfigGenerator = new OrderListGULView.ECMallFeedConfigGenerator(orderListGULView);
            Integer numValueOf = Integer.valueOf(((Number) eCMallFeedConfigGenerator.LIZIZ.getValue()).intValue());
            if (orderListGULView.getMallFeedApiCacheEnable()) {
                Object obj = eCMallFeedConfigGenerator.LIZ.get("api_cache_valid_period");
                if ((obj instanceof Number) && (number4 = (Number) obj) != null) {
                    lValueOf = Long.valueOf(number4.longValue());
                } else {
                    lValueOf = null;
                }
                eCMallFeedApiCacheConfig = new ECMallFeedApiCacheConfig("order_list_page", 1, lValueOf);
            } else {
                eCMallFeedApiCacheConfig = null;
            }
            if (eCMallFeedConfigGenerator.LIZJ) {
                Object obj2 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_first_screen_enable");
                if (!(obj2 instanceof Boolean)) {
                    obj2 = null;
                }
                Boolean bool = Boolean.TRUE;
                boolean zAreEqual = Intrinsics.areEqual(obj2, bool);
                Object obj3 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_first_screen_count");
                if ((obj3 instanceof Number) && (number3 = (Number) obj3) != null) {
                    iIntValue = number3.intValue();
                } else {
                    iIntValue = 0;
                }
                Object obj4 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_enable");
                if (!(obj4 instanceof Boolean)) {
                    obj4 = null;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(obj4, bool);
                Object obj5 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_count");
                if ((obj5 instanceof Number) && (number2 = (Number) obj5) != null) {
                    iIntValue2 = number2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Object obj6 = eCMallFeedConfigGenerator.LIZ.get("image_prefetch_load_more_immediate");
                if ((obj6 instanceof Number) && (number = (Number) obj6) != null) {
                    iIntValue3 = number.intValue();
                } else {
                    iIntValue3 = 0;
                }
                eCMallFeedImagePrefetchConfig = new ECMallFeedImagePrefetchConfig(zAreEqual, iIntValue, zAreEqual2, iIntValue2, iIntValue3);
            } else {
                eCMallFeedImagePrefetchConfig = null;
            }
            C360620DyD c360620DyD = new C360620DyD(new ALambdaS838S0100000_7(orderListGULView, 870), new ALambdaS838S0100000_7(orderListGULView, 871));
            OrderListFragment orderListFragment = orderListGULView.c;
            if (orderListFragment != null && (orderListViewModelZV = orderListFragment.zV()) != null && (c361670Dzu = orderListViewModelZV.b) != null && (orderListParams = c361670Dzu.LJ) != null && (schemaParamsMap = orderListParams.getSchemaParamsMap()) != null) {
                str = schemaParamsMap.get("gyl_request_id");
            } else {
                str = null;
            }
            ECMallFeedConfig eCMallFeedConfig = new ECMallFeedConfig("order_list_page", null, numValueOf, eCMallFeedApiCacheConfig, eCMallFeedImagePrefetchConfig, null, c360620DyD, null, str, 1088);
            final OrderListGULView orderListGULView2 = (OrderListGULView) aLambdaS532S0200000_7.l1;
            return iECMallFeedServiceLIZJ.createFeedComponent(context, eCMallFeedConfig, new IECMallFeedContainerAbility() { // from class: X.0DzX
                public Map<String, Object> a;

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final boolean isDarkMode() {
                    return false;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final /* bridge */ /* synthetic */ InterfaceC587300Mtx mB() {
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final boolean By() {
                    OrderListGULView orderListGULView3 = orderListGULView2;
                    boolean z = orderListGULView3.r;
                    orderListGULView3.r = false;
                    return z;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final LifecycleOwner lifecycleOwner() {
                    ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(orderListGULView2.getContext());
                    Intrinsics.checkNotNull(componentCallbacks2FindActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    return (LifecycleOwner) componentCallbacks2FindActivity;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final Map<String, Object> getGlobalProps() {
                    String string;
                    OrderListViewModel orderListViewModelZV2;
                    C361670Dzu c361670Dzu2;
                    C0E26 c0e26;
                    Pair[] pairArr = new Pair[1];
                    OrderListFragment orderListFragment2 = orderListGULView2.c;
                    if (orderListFragment2 == null || (orderListViewModelZV2 = orderListFragment2.zV()) == null || (c361670Dzu2 = orderListViewModelZV2.b) == null || (c0e26 = c361670Dzu2.LJFF) == null || (string = Integer.valueOf(c0e26.LIZLLL).toString()) == null) {
                        string = "";
                    }
                    pairArr[0] = TuplesKt.to("current_tab", string);
                    Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    mapMutableMapOf.putAll(LIZ());
                    return mapMutableMapOf;
                }

                public final Map<String, Object> LIZ() {
                    Map<String, String> schemaParamsMap2;
                    Set<Map.Entry<String, String>> setEntrySet;
                    CharSequence charSequence;
                    IECMallFeedOptService iECMallFeedOptServiceOptServiceForFirstScreen;
                    Map<String, Object> mapLJ;
                    OrderListViewModel orderListViewModelZV2;
                    C361670Dzu c361670Dzu2;
                    OrderListParams orderListParams2;
                    if (this.a == null) {
                        OrderListFragment orderListFragment2 = orderListGULView2.c;
                        String str2 = null;
                        if (orderListFragment2 != null && (orderListViewModelZV2 = orderListFragment2.zV()) != null && (c361670Dzu2 = orderListViewModelZV2.b) != null && (orderListParams2 = c361670Dzu2.LJ) != null) {
                            schemaParamsMap2 = orderListParams2.getSchemaParamsMap();
                        } else {
                            schemaParamsMap2 = null;
                        }
                        IECMallFeedService iECMallFeedServiceLIZJ2 = ECMallFeedService.LIZJ();
                        if (iECMallFeedServiceLIZJ2 != null && (iECMallFeedOptServiceOptServiceForFirstScreen = iECMallFeedServiceLIZJ2.optServiceForFirstScreen()) != null && (mapLJ = iECMallFeedOptServiceOptServiceForFirstScreen.LJ(schemaParamsMap2)) != null) {
                            mapLJ.put("page_name", "order_list_page");
                            this.a = mapLJ;
                            return mapLJ;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        boolean z = false;
                        if (schemaParamsMap2 != null && (setEntrySet = schemaParamsMap2.entrySet()) != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                if ((!StringsKt__StringsKt.isBlank((CharSequence) entry.getKey())) && (charSequence = (CharSequence) entry.getValue()) != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkNotNull(value);
                                    linkedHashMap.put(key, value);
                                }
                            }
                        }
                        linkedHashMap.put("page_name", "order_list_page");
                        if (schemaParamsMap2 == null || (str2 = schemaParamsMap2.get("history_path")) == null || StringsKt__StringsKt.isBlank(str2)) {
                            z = true;
                        }
                        if (z && (schemaParamsMap2 == null || (str2 = schemaParamsMap2.get("enter_from")) == null)) {
                            str2 = "";
                        }
                        linkedHashMap.put("enter_from", str2);
                        this.a = linkedHashMap;
                    }
                    Map<String, Object> map = this.a;
                    if (map == null) {
                        return new LinkedHashMap();
                    }
                    return map;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final Map Ft(int i, String apiKey) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final Map Xq(int i, String apiKey) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    return null;
                }

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(LIZ());
                    if (set != null) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            linkedHashMap.remove(it.next());
                        }
                    }
                    if (map != null) {
                        linkedHashMap.putAll(map);
                    }
                    this.a = linkedHashMap;
                }
            }, new IECMallFeedStateListener() { // from class: X.0E0a
                public boolean LIZ;

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
                public final void onFeedStateChanged(ECMallFeedState state) {
                    String str2;
                    Intrinsics.checkNotNullParameter(state, "state");
                    boolean z = true;
                    switch (C588340Mvd.LIZ[state.ordinal()]) {
                        case 1:
                        case 2:
                            OrderCommonBusinessMonitor businessMonitor = orderListGULView2.getBusinessMonitor();
                            if (businessMonitor != null) {
                                businessMonitor.LIZLLL = System.currentTimeMillis();
                                businessMonitor.LIZJ("load_gul_start", null);
                            }
                            if (orderListGULView2.getMallFeedApiCacheEnable() && this.LIZ && state == ECMallFeedState.REFRESHING) {
                                Lazy lazy = OrderCommonLog.LIZ;
                                OrderCommonLog.LIZJ("OrderListGULView", AFLambdaS303S0000000_7.get$arr$(571));
                                OrderCommonBusinessMonitor businessMonitor2 = orderListGULView2.getBusinessMonitor();
                                if (businessMonitor2 != null) {
                                    businessMonitor2.LJ();
                                }
                                orderListGULView2.LJIIIIZZ();
                            } else {
                                z = false;
                            }
                            this.LIZ = z;
                            break;
                        case 3:
                        case 4:
                        case 5:
                            if (!this.LIZ) {
                                Lazy lazy2 = OrderCommonLog.LIZ;
                                OrderCommonLog.LIZJ("OrderListGULView", AFLambdaS303S0000000_7.get$arr$(571));
                                OrderCommonBusinessMonitor businessMonitor3 = orderListGULView2.getBusinessMonitor();
                                if (businessMonitor3 != null) {
                                    businessMonitor3.LJ();
                                }
                                orderListGULView2.LJIIIIZZ();
                                this.LIZ = true;
                                break;
                            }
                            break;
                        case 6:
                        case 7:
                            this.LIZ = false;
                            OrderCommonBusinessMonitor businessMonitor4 = orderListGULView2.getBusinessMonitor();
                            if (businessMonitor4 != null) {
                                if (state == ECMallFeedState.INIT_FAILED) {
                                    str2 = "failed on init";
                                } else {
                                    str2 = "failed on refresh";
                                }
                                businessMonitor4.LIZLLL(str2);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        final WindowManager windowManager;
        TypeEvaluator<PointF> typeEvaluator;
        View sourceView = (View) aLambdaS532S0200000_7.l1;
        View destinationView = (View) aLambdaS532S0200000_7.l0;
        Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(destinationView, "destinationView");
        Context context = destinationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(sourceView, new int[2]);
        float width = r4[0] + (sourceView.getWidth() / 2);
        float height = r4[1] + (sourceView.getHeight() / 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(destinationView, new int[2]);
        float width2 = r4[0] + (destinationView.getWidth() / 2);
        float height2 = r4[1] + (destinationView.getHeight() / 2);
        Context context2 = sourceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDp2Px = DimensUtilKt.dp2Px(context2, 5.0f);
        Context context3 = sourceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = DimensUtilKt.dp2Px(context3, 10.0f);
        layoutParams.height = DimensUtilKt.dp2Px(context3, 10.0f);
        layoutParams.x = ((int) width) - iDp2Px;
        layoutParams.y = (((int) height) - StatusBarUtils.getStatusBarHeight(context3)) - iDp2Px;
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.gravity = 8388659;
        layoutParams.type = 99;
        Context context4 = destinationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        final Function0 function0 = null;
        final View viewInflate = PluginResourcesKt.inflate(context4, R.layout.__res_0x7f0d3522, null, false);
        if (windowManager != null) {
            WindowViewHook.onWindowViewAdded(new Object[]{viewInflate, layoutParams});
            windowManager.addView(viewInflate, layoutParams);
        }
        if (height2 < height) {
            final PointF pointF = new PointF((width + width2) / 2.0f, (float) (height2 - ((height - height2) * 0.3d)));
            typeEvaluator = new TypeEvaluator<PointF>(pointF) { // from class: X.0DTd
                public final PointF LIZ;

                {
                    Intrinsics.checkNotNullParameter(pointF, "controlPoint");
                    this.LIZ = pointF;
                }

                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f2 = 1 - f;
                    float f3 = f2 * f2;
                    float f4 = startValue.x * f3;
                    float f5 = 2 * f * f2;
                    PointF pointF5 = this.LIZ;
                    float f6 = f * f;
                    pointF4.x = f4 + (pointF5.x * f5) + (endValue.x * f6);
                    pointF4.y = (f3 * startValue.y) + (f5 * pointF5.y) + (f6 * endValue.y);
                    return pointF4;
                }
            };
        } else {
            typeEvaluator = new TypeEvaluator<PointF>() { // from class: X.0DTg
                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f2 = startValue.x;
                    float f3 = 1.0f - f;
                    pointF4.x = f2 + ((endValue.x - f2) * (1.0f - (f3 * f3)));
                    float f4 = startValue.y;
                    pointF4.y = f4 + ((endValue.y - f4) * f * f);
                    return pointF4;
                }
            };
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(typeEvaluator, new PointF(width, height), new PointF(width2, height2));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS1S0501000_6(windowManager, viewInflate, layoutParams, iDp2Px, bool, sourceView, 1));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewInflate, "scaleX", 1.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewInflate, "scaleY", 1.0f, 0.3f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(600L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setStartDelay(500L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0DRR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                WindowManager windowManager2 = windowManager;
                View view = viewInflate;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{view});
                        windowManager2.removeView(view);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.car2.motion.SkuOuterAddCartMotion$doMotion$2", "onAnimationCancel", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewInflate.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                WindowManager windowManager2 = windowManager;
                View view = viewInflate;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{view});
                        windowManager2.removeView(view);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.car2.motion.SkuOuterAddCartMotion$doMotion$2", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            }
        });
        animatorSet.playTogether(valueAnimatorOfObject, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Integer num;
        int iIntValue;
        CoreFlowModule coreFlowModule = (CoreFlowModule) aLambdaS532S0200000_7.l1;
        Map map = (Map) aLambdaS532S0200000_7.l0;
        coreFlowModule.getClass();
        Object obj = map.get("button_action");
        if (!(obj instanceof String)) {
            obj = null;
        }
        Object obj2 = map.get("button_text");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        Object obj3 = map.get("debounce_time");
        if (obj3 instanceof Integer) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (Intrinsics.areEqual(obj, ErrorButtonAction.REFRESH.getValue())) {
            if (coreFlowModule.LIZJ <= 0) {
                coreFlowModule.LIZJ = System.currentTimeMillis();
            }
            if (iIntValue > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - coreFlowModule.LIZJ;
                if (0 < jCurrentTimeMillis && jCurrentTimeMillis <= iIntValue) {
                    ((InterfaceC355890Dqa) coreFlowModule.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, true, false, true));
                    C354960Dp5 c354960Dp5 = ((InterfaceC355890Dqa) coreFlowModule.LIZ.LIZ).LIZIZ().LIZ;
                    ((InterfaceC355890Dqa) coreFlowModule.LIZ.LIZ).LIZIZ().LIZJ(new C354960Dp5(126));
                    coreFlowModule.LIZ.LIZLLL.LJI().LIZIZ(new CoreFlowModule$onFakeRetry$1(coreFlowModule, c354960Dp5, null));
                } else {
                    coreFlowModule.LJIJJLI();
                    coreFlowModule.LIZJ = System.currentTimeMillis();
                }
            } else {
                coreFlowModule.LJIJJLI();
            }
        } else if (Intrinsics.areEqual(obj, ErrorButtonAction.RETURN.getValue())) {
            ((InterfaceC355000Dp9) coreFlowModule.LIZ.LIZ).setCloseMethod("network_error");
            coreFlowModule.LIZ.LJFF.closeContainer();
        }
        C355550Dq2<STATE, PROPS> c355550Dq2 = coreFlowModule.LIZ;
        String str = c355550Dq2.LIZJ.LIZIZ.LIZ;
        C355590Dq6 c355590Dq6LIZ = c355550Dq2.LIZLLL.LIZ();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("btm", C958003i3.LIZ(str, "c10310.d309439"));
        if (obj2 == null) {
            obj2 = "";
        }
        pairArr[1] = TuplesKt.to("button_name", obj2);
        if (obj == null) {
            obj = "";
        }
        pairArr[2] = TuplesKt.to("button_action", obj);
        c355590Dq6LIZ.LIZ("ecom_module_click", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002b. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS532S0200000_7 r19) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$46(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002b. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.ALambdaS532S0200000_7 r21) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$47(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        VideoModel videoModelLIZ = null;
        VideoModel videoModelLIZ2 = null;
        ImageModel imageModel = null;
        String strLJII = null;
        String strLJII2 = null;
        String strLJII3 = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        int iIntValue2 = 0;
        boolean zBooleanValue3 = false;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1362656943:
                        if (!strNextName.equals("preview_type")) {
                            break;
                        } else {
                            Integer numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL != null) {
                                iIntValue = numLIZLLL.intValue();
                                break;
                            } else {
                                iIntValue = 0;
                                break;
                            }
                        }
                    case -1248841527:
                        if (!strNextName.equals("video_button_new_style")) {
                            break;
                        } else {
                            Boolean boolLIZIZ = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ != null) {
                                zBooleanValue3 = boolLIZIZ.booleanValue();
                                break;
                            } else {
                                zBooleanValue3 = false;
                                break;
                            }
                        }
                    case -845240385:
                        if (!strNextName.equals("find_same_url_v2")) {
                            break;
                        } else {
                            strLJII3 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -141068817:
                        if (!strNextName.equals("pre_image_url")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 100313435:
                        if (!strNextName.equals("image")) {
                            break;
                        } else {
                            JsonReader reader = (JsonReader) aLambdaS532S0200000_7.l1;
                            PackTypeAdapterHelper helper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            Intrinsics.checkNotNullParameter(reader, "reader");
                            Intrinsics.checkNotNullParameter(helper, "helper");
                            imageModel = (ImageModel) C0DZH.LJI(reader, new ALambdaS532S0200000_7(reader, helper, 62));
                            break;
                        }
                    case 112202875:
                        if (!strNextName.equals(UGCMonitor.TYPE_VIDEO)) {
                            break;
                        } else {
                            videoModelLIZ = VideoModelTypeAdapterHelper.LIZ((JsonReader) aLambdaS532S0200000_7.l1, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 294366684:
                        if (!strNextName.equals("find_same_url")) {
                            break;
                        } else {
                            strLJII2 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 696809883:
                        if (!strNextName.equals("preview_index")) {
                            break;
                        } else {
                            Integer numLIZLLL2 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL2 != null) {
                                iIntValue2 = numLIZLLL2.intValue();
                                break;
                            } else {
                                iIntValue2 = 0;
                                break;
                            }
                        }
                    case 708666692:
                        if (!strNextName.equals("preview_video")) {
                            break;
                        } else {
                            videoModelLIZ2 = VideoModelTypeAdapterHelper.LIZ((JsonReader) aLambdaS532S0200000_7.l1, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 1332857688:
                        if (!strNextName.equals("support_preview")) {
                            break;
                        } else {
                            Boolean boolLIZIZ2 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ2 != null) {
                                zBooleanValue = boolLIZIZ2.booleanValue();
                                break;
                            } else {
                                zBooleanValue = false;
                                break;
                            }
                        }
                    case 1735821427:
                        if (!strNextName.equals("support_nav_blur")) {
                            break;
                        } else {
                            Boolean boolLIZIZ3 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ3 != null) {
                                zBooleanValue2 = boolLIZIZ3.booleanValue();
                                break;
                            } else {
                                zBooleanValue2 = false;
                                break;
                            }
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new HeaderMediaModel(videoModelLIZ, videoModelLIZ2, imageModel, strLJII, zBooleanValue, iIntValue, strLJII2, strLJII3, zBooleanValue2, iIntValue2, zBooleanValue3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        String strLJII = null;
        String string = null;
        HashMap<String, Object> mapLIZJ = null;
        ComponentSize componentSize = null;
        ComponentSize componentSize2 = null;
        String strLJII2 = null;
        Integer numLIZLLL = null;
        Integer numLIZLLL2 = null;
        Integer numLIZLLL3 = null;
        HashMap<String, Object> mapLIZJ2 = null;
        Integer numLIZLLL4 = null;
        ConfigModel configModel = null;
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1354792126:
                        if (!strNextName.equals("config")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            configModel = (ConfigModel) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 367));
                            break;
                        }
                    case -1298124222:
                        if (!strNextName.equals("bottom_margin")) {
                            break;
                        } else {
                            numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -1221029593:
                        if (!strNextName.equals("height")) {
                            break;
                        } else {
                            JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                            componentSize2 = (ComponentSize) C0DZH.LJI(jsonReader2, new ALambdaS838S0100000_7(jsonReader2, 366));
                            break;
                        }
                    case -1212277530:
                        if (!strNextName.equals("left_margin")) {
                            break;
                        } else {
                            numLIZLLL2 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -907987551:
                        if (!strNextName.equals("schema")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -831289384:
                        if (!strNextName.equals("top_margin")) {
                            break;
                        } else {
                            numLIZLLL4 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case -168637247:
                        if (!strNextName.equals("query_data")) {
                            break;
                        } else {
                            mapLIZJ = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZJ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 113126854:
                        if (!strNextName.equals("width")) {
                            break;
                        } else {
                            JsonReader jsonReader3 = (JsonReader) aLambdaS532S0200000_7.l1;
                            componentSize = (ComponentSize) C0DZH.LJI(jsonReader3, new ALambdaS838S0100000_7(jsonReader3, 366));
                            break;
                        }
                    case 277580631:
                        if (!strNextName.equals("mega_data")) {
                            break;
                        } else {
                            try {
                                JsonElement jsonElement = Streams.parse((JsonReader) aLambdaS532S0200000_7.l1);
                                if (jsonElement != null) {
                                    string = jsonElement.toString();
                                    break;
                                } else {
                                    string = null;
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.ada.LynxElementTypeAdapterHelper$read$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                string = null;
                                break;
                            }
                        }
                    case 635533891:
                        if (!strNextName.equals("lynx_id")) {
                            break;
                        } else {
                            strLJII2 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 1901043637:
                        if (!strNextName.equals("location")) {
                            break;
                        } else {
                            mapLIZJ2 = ((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0).LIZJ((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                    case 2001168689:
                        if (!strNextName.equals("right_margin")) {
                            break;
                        } else {
                            numLIZLLL3 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return new LynxElement(strLJII, string, mapLIZJ, componentSize, componentSize2, strLJII2, numLIZLLL, numLIZLLL2, numLIZLLL3, mapLIZJ2, numLIZLLL4, configModel);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        C328260Cn7 c328260Cn7 = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = true;
        boolean zBooleanValue5 = true;
        boolean zBooleanValue6 = true;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1077918865:
                        if (!strNextName.equals("detail_control")) {
                            break;
                        } else {
                            Boolean boolLIZIZ = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ != null) {
                                zBooleanValue5 = boolLIZIZ.booleanValue();
                                break;
                            } else {
                                zBooleanValue5 = true;
                                break;
                            }
                        }
                    case -883455613:
                        if (!strNextName.equals("long_connection_enabled")) {
                            break;
                        } else {
                            Boolean boolLIZIZ2 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ2 != null) {
                                zBooleanValue2 = boolLIZIZ2.booleanValue();
                                break;
                            } else {
                                zBooleanValue2 = false;
                                break;
                            }
                        }
                    case -541425828:
                        if (!strNextName.equals("gul_control")) {
                            break;
                        } else {
                            Boolean boolLIZIZ3 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ3 != null) {
                                zBooleanValue = boolLIZIZ3.booleanValue();
                                break;
                            } else {
                                zBooleanValue = false;
                                break;
                            }
                        }
                    case 818288702:
                        if (!strNextName.equals("shop_recommends_control")) {
                            break;
                        } else {
                            Boolean boolLIZIZ4 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ4 != null) {
                                zBooleanValue4 = boolLIZIZ4.booleanValue();
                                break;
                            } else {
                                zBooleanValue4 = true;
                                break;
                            }
                        }
                    case 1072437798:
                        if (!strNextName.equals("popup_when_close")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter.getClass();
                            c328260Cn7 = (C328260Cn7) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 369));
                            break;
                        }
                    case 1174446611:
                        if (!strNextName.equals("page_slide_actions_offset")) {
                            break;
                        } else {
                            Integer numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            if (numLIZLLL != null) {
                                iIntValue = numLIZLLL.intValue();
                                break;
                            } else {
                                iIntValue = 0;
                                break;
                            }
                        }
                    case 1573735831:
                        if (!strNextName.equals("should_optimize_half_container_close_interaction")) {
                            break;
                        } else {
                            Boolean boolLIZIZ5 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ5 != null) {
                                zBooleanValue3 = boolLIZIZ5.booleanValue();
                                break;
                            } else {
                                zBooleanValue3 = false;
                                break;
                            }
                        }
                    case 1982635888:
                        if (!strNextName.equals("search_words_control")) {
                            break;
                        } else {
                            Boolean boolLIZIZ6 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l0);
                            if (boolLIZIZ6 != null) {
                                zBooleanValue6 = boolLIZIZ6.booleanValue();
                                break;
                            } else {
                                zBooleanValue6 = true;
                                break;
                            }
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new Control(zBooleanValue, zBooleanValue4, zBooleanValue5, zBooleanValue6, zBooleanValue2, c328260Cn7, iIntValue, zBooleanValue3);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0285  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS532S0200000_7 r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$14(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS532S0200000_7 aLambdaS532S0200000_7) throws JSONException {
        String[] strArr;
        C348080Ddz c348080Ddz = (C348080Ddz) aLambdaS532S0200000_7.l1;
        Map<String, String> trackMeta = ((SkuAddCartGuideInfo) aLambdaS532S0200000_7.l0).getTrackMeta();
        if (trackMeta == null) {
            trackMeta = MapsKt__MapsKt.emptyMap();
        }
        c348080Ddz.getClass();
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZJ("ec_sku").LIZLLL();
        int iIntValue = 0;
        ECProcessMonitor.LIZJ("ec_sku").LIZIZ(TuplesKt.to("module_name", "add_cart_guide_popup"));
        SkuViewModel skuViewModel = c348080Ddz.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TuplesKt.to("page_name", "sku"));
        ArrayList arrayList = new ArrayList(trackMeta.size());
        for (Map.Entry<String, String> entry : trackMeta.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Pair[0]));
        SkuViewModel.hl1(skuViewModel, "click_add_to_cart", (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]), "a1.b5267.c91096.d045550", PageFinder.via(c348080Ddz.getFragment()), null, 16);
        SkuViewModel skuViewModel3 = c348080Ddz.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        if (skuViewModel3.il1() <= 0) {
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_sku"), -6, null, null, null, 14);
        } else {
            SkuViewModel skuViewModel4 = c348080Ddz.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            SkuInfoVO value = skuViewModel4.a.getValue();
            if (value == null) {
                ECProcessMonitor.LIZ.getClass();
                C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_sku"), -7, null, null, null, 14);
            } else {
                ECProcessMonitor.LIZ.getClass();
                C0D0T c0d0tLIZJ = ECProcessMonitor.LIZJ("ec_sku");
                SkuViewModel skuViewModel5 = c348080Ddz.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                boolean zIsSchemaOpen = skuViewModel5.b.isSchemaOpen();
                SkuViewModel skuViewModel6 = c348080Ddz.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                c0d0tLIZJ.LJIIIIZZ(skuViewModel6.b.getSceneType(), zIsSchemaOpen);
                Fragment fragment = c348080Ddz.getFragment();
                SkuViewModel skuViewModel7 = c348080Ddz.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                Context context = c348080Ddz.getQContext().context();
                SkuViewModel skuViewModel8 = c348080Ddz.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel8 = null;
                }
                String originType = skuViewModel8.b.getOriginType();
                SkuViewModel skuViewModel9 = c348080Ddz.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                String originId = skuViewModel9.b.getOriginId();
                SkuViewModel skuViewModel10 = c348080Ddz.a;
                if (skuViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel10 = null;
                }
                String promotionId = skuViewModel10.b.getPromotionId();
                SkuViewModel skuViewModel11 = c348080Ddz.a;
                if (skuViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel11 = null;
                }
                String productId = skuViewModel11.b.getProductId();
                String str = "";
                if (productId == null) {
                    productId = "";
                }
                SkuViewModel skuViewModel12 = c348080Ddz.a;
                if (skuViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel12 = null;
                }
                String authorId = skuViewModel12.b.getAuthorId();
                SkuViewModel skuViewModel13 = c348080Ddz.a;
                if (skuViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel13 = null;
                }
                String roomId = skuViewModel13.b.getRoomId();
                if (roomId == null) {
                    roomId = "";
                }
                SkuViewModel skuViewModel14 = c348080Ddz.a;
                if (skuViewModel14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel14 = null;
                }
                String shopId = skuViewModel14.b.getShopId();
                if (shopId == null) {
                    shopId = "";
                }
                SkuViewModel skuViewModel15 = c348080Ddz.a;
                if (skuViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel15 = null;
                }
                String str2 = skuViewModel15.y;
                if (str2 == null) {
                    str2 = "";
                }
                SkuViewModel skuViewModel16 = c348080Ddz.a;
                if (skuViewModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel16 = null;
                }
                String strValueOf = String.valueOf(skuViewModel16.il1());
                SkuViewModel skuViewModel17 = c348080Ddz.a;
                if (skuViewModel17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel17 = null;
                }
                List<String> list = skuViewModel17.z;
                if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
                    strArr = new String[0];
                }
                SkuViewModel skuViewModel18 = c348080Ddz.a;
                if (skuViewModel18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel18 = null;
                }
                String trackExtra = skuViewModel18.b.getTrackExtra();
                if (trackExtra == null) {
                    trackExtra = "";
                }
                String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(c348080Ddz.getFragment()));
                SkuViewModel skuViewModel19 = c348080Ddz.a;
                if (skuViewModel19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel19 = null;
                }
                String channelId = skuViewModel19.b.getChannelId();
                if (channelId != null) {
                    str = channelId;
                }
                SkuViewModel skuViewModel20 = c348080Ddz.a;
                if (skuViewModel20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel20 = null;
                }
                Integer channelType = skuViewModel20.b.getChannelType();
                if (channelType != null) {
                    iIntValue = channelType.intValue();
                }
                SkuViewModel skuViewModel21 = c348080Ddz.a;
                if (skuViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel21 = null;
                }
                String bizCampaignType = skuViewModel21.b.getBizCampaignType();
                SkuViewModel skuViewModel22 = c348080Ddz.a;
                if (skuViewModel22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel2 = skuViewModel22;
                }
                C348390DeU.LIZ(fragment, skuViewModel7, value, context, originType, originId, promotionId, productId, authorId, roomId, shopId, str2, strValueOf, strArr, trackExtra, pageId, str, iIntValue, bizCampaignType, "a1.b5267.c91096.d045550", skuViewModel2.b.getCpsTrack());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0031. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.ALambdaS532S0200000_7 r23) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$75(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        boolean zBooleanValue;
        ECPDPBaseVideo eCPDPBaseVideo = new ECPDPBaseVideo();
        while (((JsonReader) aLambdaS532S0200000_7.l1).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l1).nextName();
            if (strNextName != null) {
                boolean zBooleanValue2 = false;
                int iIntValue = 0;
                int iIntValue2 = 0;
                long jLongValue = 0;
                switch (strNextName.hashCode()) {
                    case -1992012396:
                        if (!strNextName.equals("duration")) {
                            break;
                        } else {
                            Long lLJ = C0DZH.LJ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (lLJ != null) {
                                jLongValue = lLJ.longValue();
                            }
                            eCPDPBaseVideo.setDuration(jLongValue);
                            break;
                        }
                    case -1927648900:
                        if (!strNextName.equals("big_thumbs")) {
                            break;
                        } else {
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l1;
                            eCPDPBaseVideo.setVideoThumbs(C0DZH.LIZ(jsonReader, new ALambdaS480S0200000_7((PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, jsonReader, 64)));
                            break;
                        }
                    case -1878087140:
                        if (!strNextName.equals("play_addr")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper.getClass();
                            eCPDPBaseVideo.setPlayAddr(PackTypeAdapterHelper.LJI(jsonReader2));
                            break;
                        }
                    case -1782707893:
                        if (!strNextName.equals("play_addr_h264")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper2 = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader jsonReader3 = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper2.getClass();
                            eCPDPBaseVideo.setH264PlayAddr(PackTypeAdapterHelper.LJI(jsonReader3));
                            break;
                        }
                    case -1782707892:
                        if (!strNextName.equals("play_addr_h265")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper3 = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader jsonReader4 = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper3.getClass();
                            eCPDPBaseVideo.setH265PlayAddr(PackTypeAdapterHelper.LJI(jsonReader4));
                            break;
                        }
                    case -1573145462:
                        if (!strNextName.equals("start_time")) {
                            break;
                        } else {
                            Long lLJ2 = C0DZH.LJ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (lLJ2 != null) {
                                jLongValue = lLJ2.longValue();
                            }
                            eCPDPBaseVideo.setInitialStartTimeMs(jLongValue);
                            break;
                        }
                    case -1221029593:
                        if (!strNextName.equals("height")) {
                            break;
                        } else {
                            Integer numLIZLLL = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL != null) {
                                iIntValue = numLIZLLL.intValue();
                            }
                            eCPDPBaseVideo.setHeight(iIntValue);
                            break;
                        }
                    case -229296317:
                        if (!strNextName.equals("cdn_url_expired")) {
                            break;
                        } else {
                            Long lLJ3 = C0DZH.LJ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (lLJ3 != null) {
                                jLongValue = lLJ3.longValue();
                            }
                            eCPDPBaseVideo.setCdnUrlExpired(jLongValue);
                            break;
                        }
                    case 114586:
                        if (!strNextName.equals("tag")) {
                            break;
                        } else {
                            eCPDPBaseVideo.setTags(C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1));
                            break;
                        }
                    case 94852023:
                        if (!strNextName.equals("cover")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper4 = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader jsonReader5 = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper4.getClass();
                            eCPDPBaseVideo.setCover(PackTypeAdapterHelper.LJI(jsonReader5));
                            break;
                        }
                    case 108285963:
                        if (!strNextName.equals("ratio")) {
                            break;
                        } else {
                            eCPDPBaseVideo.setRatio(C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1));
                            break;
                        }
                    case 113126854:
                        if (!strNextName.equals("width")) {
                            break;
                        } else {
                            Integer numLIZLLL2 = C0DZH.LIZLLL((JsonReader) aLambdaS532S0200000_7.l1);
                            if (numLIZLLL2 != null) {
                                iIntValue2 = numLIZLLL2.intValue();
                            }
                            eCPDPBaseVideo.setWidth(iIntValue2);
                            break;
                        }
                    case 576205505:
                        if (!strNextName.equals("play_addr_lowbr")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper5 = (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0;
                            JsonReader jsonReader6 = (JsonReader) aLambdaS532S0200000_7.l1;
                            packTypeAdapterHelper5.getClass();
                            eCPDPBaseVideo.setPlayAddrLowbr(PackTypeAdapterHelper.LJI(jsonReader6));
                            break;
                        }
                    case 747541373:
                        if (!strNextName.equals("extra_info")) {
                            break;
                        } else {
                            JsonReader jsonReader7 = (JsonReader) aLambdaS532S0200000_7.l1;
                            eCPDPBaseVideo.setExtraInfo((VideoExtraInfo) C0DZH.LJI(jsonReader7, new ALambdaS532S0200000_7(jsonReader7, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 79)));
                            break;
                        }
                    case 1107536082:
                        if (!strNextName.equals("bit_rate")) {
                            break;
                        } else {
                            JsonReader jsonReader8 = (JsonReader) aLambdaS532S0200000_7.l1;
                            eCPDPBaseVideo.setBitRate(C0DZH.LIZ(jsonReader8, new ALambdaS480S0200000_7(jsonReader8, (PackTypeAdapterHelper) aLambdaS532S0200000_7.l0, 65)));
                            break;
                        }
                    case 1661180868:
                        if (!strNextName.equals("auto_play")) {
                            break;
                        } else {
                            Boolean boolLIZIZ = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ != null) {
                                zBooleanValue2 = boolLIZIZ.booleanValue();
                            }
                            eCPDPBaseVideo.setAutoPlay(zBooleanValue2);
                            break;
                        }
                    case 2082056206:
                        if (!strNextName.equals("is_mute")) {
                            break;
                        } else {
                            Boolean boolLIZIZ2 = C0DZH.LIZIZ((JsonReader) aLambdaS532S0200000_7.l1);
                            if (boolLIZIZ2 != null) {
                                zBooleanValue = boolLIZIZ2.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            eCPDPBaseVideo.setMute(zBooleanValue);
                            break;
                        }
                    case 2116204999:
                        if (!strNextName.equals("item_id")) {
                            break;
                        } else {
                            eCPDPBaseVideo.setItemId(C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l1));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l1).skipValue();
        }
        return eCPDPBaseVideo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Uri uri;
        BuyNowOrderSchema buyNowOrderSchema;
        Serializable serializable;
        float f;
        Integer numValueOf;
        String string;
        String string2;
        Function1<SkuProductDetailInfo, Unit> function1;
        String string3;
        String string4;
        BuyNowLog.LIZLLL("BuyNowHalfScreenDialogFragment", "onCreate");
        super/*androidx.fragment.app.DialogFragment*/.onCreate((Bundle) aLambdaS532S0200000_7.l0);
        if (((Bundle) aLambdaS532S0200000_7.l0) != null) {
            ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).dismissAllowingStateLoss();
        }
        FragmentActivity fragmentActivityRequireActivity = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C337600D5f.LIZ(fragmentActivityRequireActivity);
        Bundle arguments = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments != null) {
            uri = (Uri) arguments.getParcelable("Schema");
        } else {
            uri = null;
        }
        Bundle arguments2 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments2 != null) {
            buyNowOrderSchema = (BuyNowOrderSchema) arguments2.getParcelable("OrderSchema");
        } else {
            buyNowOrderSchema = null;
        }
        Bundle arguments3 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("ultimate_buy_params");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof UltimateBuyParams)) {
            serializable = null;
        }
        Bundle arguments4 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments4 != null) {
            f = arguments4.getFloat("HeightPercent");
        } else {
            f = 0.73f;
        }
        Bundle arguments5 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments5 != null) {
            numValueOf = Integer.valueOf(arguments5.getInt("ultimate_buy_ab"));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(0, numValueOf);
        if (ECSettingKeys.INSTANCE.getEC_SKU_BUY_PANEL_ANIM() && (serializable != null || iLJFF > 0)) {
            ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).setStyle(0, R.style.__res_0x7f120b0c);
        } else {
            ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).setStyle(0, R.style.__res_0x7f12069c);
        }
        if (serializable == null && iLJFF <= 0) {
            BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment = (BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1;
            Bundle arguments6 = buyNowHalfScreenDialogFragment.getArguments();
            if (arguments6 != null) {
                string3 = arguments6.getString("PrefetchSessionId");
            } else {
                string3 = null;
            }
            Bundle arguments7 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
            if (arguments7 != null) {
                string4 = arguments7.getString("source_btm_token");
            } else {
                string4 = null;
            }
            buyNowHalfScreenDialogFragment.fragment = C350540Dhx.LIZ(string3, uri, buyNowOrderSchema, string4, f);
        } else {
            BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment2 = (BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1;
            Bundle arguments8 = buyNowHalfScreenDialogFragment2.getArguments();
            if (arguments8 != null) {
                string = arguments8.getString("PrefetchSessionId");
            } else {
                string = null;
            }
            C349770Dgi ultimatePanelAction = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getUltimatePanelAction();
            Bundle arguments9 = ((BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1).getArguments();
            if (arguments9 != null) {
                string2 = arguments9.getString("source_btm_token");
            } else {
                string2 = null;
            }
            BuyNowLog.LIZLLL("BuyNowFragment", "create BuyNowFragment as sku_buynow");
            BuyNowFragment buyNowFragment = new BuyNowFragment();
            Bundle bundle = new Bundle();
            bundle.putString("PrefetchSessionId", string);
            bundle.putSerializable("ultimate_buy_params", serializable);
            bundle.putParcelable("OrderSchema", buyNowOrderSchema);
            bundle.putString("source_btm_token", string2);
            bundle.putFloat("height_percent", f);
            bundle.putParcelable("Schema", uri);
            buyNowFragment.setArguments(bundle);
            ISkuLiveService iSkuLiveService = null;
            Function1<String, Unit> function12 = null;
            Function1<SkuShowAndDismissState, Unit> function13 = null;
            SkuParams skuParams = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, null, "", null, true, null, null, "", "", "", null, null, false, 0, 0, null, null, 0, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, 0, null, 0.5f, null, null, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "BuyNowFragment", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, null, null, null, null, null, null);
            if (ultimatePanelAction != null) {
                iSkuLiveService = ultimatePanelAction.LIZ;
                function12 = ultimatePanelAction.LIZIZ;
                function13 = ultimatePanelAction.LIZJ;
                function1 = ultimatePanelAction.LIZLLL;
            } else {
                function1 = null;
            }
            buyNowFragment.j = new C347930Ddk(skuParams, iSkuLiveService, null, function12, function13, function1, null, null, null);
            buyNowHalfScreenDialogFragment2.fragment = buyNowFragment;
        }
        BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment3 = (BuyNowHalfScreenDialogFragment) aLambdaS532S0200000_7.l1;
        BuyNowFragment buyNowFragment2 = buyNowHalfScreenDialogFragment3.fragment;
        if (buyNowFragment2 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = buyNowHalfScreenDialogFragment3.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.cvq, buyNowFragment2);
            fragmentTransactionBeginTransaction.commit();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$95(kotlin.jvm.internal.ALambdaS532S0200000_7 r12) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS532S0200000_7.invoke$95(kotlin.jvm.internal.ALambdaS532S0200000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        Serializable serializable;
        OrderListParams orderListParams;
        String string;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        String sourceBtmToken;
        Integer numValueOf;
        String enterFrom;
        Boolean boolValueOf2;
        Integer numValueOf2;
        String enterFrom2;
        Boolean boolValueOf3;
        OrderListRequestViewModel orderListRequestViewModel;
        String string2;
        Serializable serializable2;
        Boolean boolValueOf4;
        Map map;
        OrderListParams orderListParams2;
        Uri uri;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor4;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor5;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor6;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor7;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor8;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor9;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor10;
        Integer numValueOf3;
        Lazy lazy = OrderCommonLog.LIZ;
        final OrderListFragment orderListFragment = (OrderListFragment) aLambdaS532S0200000_7.l1;
        OrderCommonLog.LIZJ("OrderListFragment", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.list.container.OrderListFragment$initData$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                LinkedHashMap linkedHashMap;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initData ");
                Bundle arguments = orderListFragment.getArguments();
                if (arguments == null) {
                    linkedHashMap = null;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    Set<String> setKeySet = arguments.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str : setKeySet) {
                        linkedHashMap.put(str, String.valueOf(arguments.get(str)));
                    }
                }
                sb.append(linkedHashMap);
                return StringBuilderCache.release(sb);
            }
        });
        Bundle arguments = ((OrderListFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("ORDER_LIST_PARAM");
        } else {
            serializable = null;
        }
        if (serializable instanceof OrderListParams) {
            orderListParams = (OrderListParams) serializable;
        } else {
            orderListParams = null;
        }
        Bundle arguments2 = ((OrderListFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("PrefetchSessionId");
        } else {
            string = null;
        }
        if (orderListParams == null || string == null || string.length() == 0) {
            OrderCommonErrorMonitorKt.LIZ(((OrderListFragment) aLambdaS532S0200000_7.l1).zV().c, "SERIOUS_BUSINESS_ERROR", "orderListFragment reload context is null", MapsKt__MapsKt.emptyMap());
        }
        ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LIZIZ = string;
        ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ = orderListParams;
        Bundle bundle = (Bundle) aLambdaS532S0200000_7.l0;
        if (bundle != null) {
            boolValueOf = Boolean.valueOf(bundle.getBoolean("ORDER_LIST_LOAD_AGAIN"));
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf) && string != null) {
            Bundle arguments3 = ((OrderListFragment) aLambdaS532S0200000_7.l1).getArguments();
            if (arguments3 != null) {
                uri = (Uri) arguments3.getParcelable("ORDER_LIST_URI");
            } else {
                uri = null;
            }
            ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LIZ = true;
            OrderListFragment orderListFragment2 = (OrderListFragment) aLambdaS532S0200000_7.l1;
            OrderListStarter orderListStarter = new OrderListStarter(string);
            OrderListStarterHolder.INSTANCE.put(string, orderListStarter);
            orderListFragment2.j = orderListStarter;
            if (orderListParams != null) {
                Bundle bundle2 = (Bundle) aLambdaS532S0200000_7.l0;
                if (bundle2 != null) {
                    numValueOf3 = Integer.valueOf(bundle2.getInt("tab_id"));
                } else {
                    numValueOf3 = null;
                }
                orderListParams.setTabId(C337620D5h.LJI(numValueOf3));
                OrderListFragment orderListFragment3 = (OrderListFragment) aLambdaS532S0200000_7.l1;
                orderListFragment3.zV().b.LJ = orderListParams;
                OrderListStarter orderListStarter2 = orderListFragment3.j;
                if (orderListStarter2 != null) {
                    orderListStarter2.f = orderListParams;
                }
            }
            OrderListStarter orderListStarter3 = ((OrderListFragment) aLambdaS532S0200000_7.l1).j;
            if (orderListStarter3 != null) {
                C0E05 c0e05 = orderListStarter3.d;
                if (c0e05 != null && (orderCommonFirstScreenMonitor10 = c0e05.LIZ) != null) {
                    orderCommonFirstScreenMonitor10.LJ(MonitorScenes.EC_PERF_PAGE_START_ORDER_LIST);
                }
                C0E05 c0e052 = orderListStarter3.d;
                if (c0e052 != null && (orderCommonFirstScreenMonitor9 = c0e052.LIZ) != null) {
                    orderCommonFirstScreenMonitor9.LIZ(FirstScreenPoint.INITIAL);
                }
                C0E05 c0e053 = orderListStarter3.d;
                if (c0e053 != null && (orderCommonFirstScreenMonitor8 = c0e053.LIZ) != null) {
                    orderCommonFirstScreenMonitor8.LIZ(FirstScreenPoint.C_PAGE_INIT);
                }
                String str = orderListStarter3.b;
                MonitorScenes monitorScenes = MonitorScenes.FPS_SCENE_ORDER_LIST;
                if (uri == null) {
                    uri = Uri.EMPTY;
                }
                Intrinsics.checkNotNull(uri);
                orderListStarter3.d = C361690Dzw.LIZIZ(str, "yata_order_list", monitorScenes, uri);
                String sessionId = orderListStarter3.b;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                OrderListRequestViewModel orderListRequestViewModel2 = new OrderListRequestViewModel(sessionId);
                OrderListRequestViewModel.x.put(sessionId, orderListRequestViewModel2);
                orderListStarter3.e = orderListRequestViewModel2;
                OrderListParams orderListParams3 = orderListStarter3.f;
                orderListRequestViewModel2.i = C361690Dzw.LIZ(orderListRequestViewModel2.b);
                orderListRequestViewModel2.j = orderListParams3;
                C0E05 c0e054 = orderListStarter3.d;
                if (c0e054 != null && (orderCommonFirstScreenMonitor7 = c0e054.LIZ) != null) {
                    orderCommonFirstScreenMonitor7.LJ(MonitorScenes.EC_PERF_PAGE_START_ORDER_LIST);
                }
                C0E05 c0e055 = orderListStarter3.d;
                if (c0e055 != null && (orderCommonFirstScreenMonitor6 = c0e055.LIZ) != null) {
                    orderCommonFirstScreenMonitor6.LIZ(FirstScreenPoint.INITIAL);
                }
                C0E05 c0e056 = orderListStarter3.d;
                if (c0e056 != null && (orderCommonFirstScreenMonitor5 = c0e056.LIZ) != null) {
                    orderCommonFirstScreenMonitor5.LIZ(FirstScreenPoint.C_PAGE_INIT);
                }
                C0E05 c0e057 = orderListStarter3.d;
                if (c0e057 != null && (orderCommonFirstScreenMonitor4 = c0e057.LIZ) != null) {
                    orderCommonFirstScreenMonitor4.LIZ(FirstScreenPoint.PARSE_SCHEMA_START);
                }
                C0E05 c0e058 = orderListStarter3.d;
                if (c0e058 != null && (orderCommonFirstScreenMonitor3 = c0e058.LIZ) != null) {
                    orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.PARSE_SCHEMA_END);
                }
                C0E05 c0e059 = orderListStarter3.d;
                if (c0e059 != null && (orderCommonFirstScreenMonitor2 = c0e059.LIZ) != null) {
                    orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.CONTAINER_INIT_START);
                }
                C0E05 c0e0510 = orderListStarter3.d;
                if (c0e0510 != null && (orderCommonFirstScreenMonitor = c0e0510.LIZ) != null) {
                    orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.T_CONTAINER_INIT);
                }
                orderListStarter3.LIZ();
            }
        }
        OrderListFragment orderListFragment4 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        OrderListStarterHolder orderListStarterHolder = OrderListStarterHolder.INSTANCE;
        orderListFragment4.j = (OrderListStarter) orderListStarterHolder.get((Object) string);
        OrderListFragment orderListFragment5 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        if ((BusinessSample.LJIILLIIL() && orderListParams != null && orderListParams.getTabId() == 0) || (BusinessSample.LJIIZILJ() && ArraysKt___ArraysKt.contains(CollectionsKt___CollectionsKt.toIntArray(ECSettingKeys.getEC_ORDER_LIST_STREAM_TAB()), 0))) {
            z = true;
        } else {
            z = false;
        }
        orderListFragment5.H = z;
        OrderListFragment orderListFragment6 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        if (orderListFragment6.H && (orderListParams2 = orderListFragment6.zV().b.LJ) != null && !orderListParams2.hasScrollAnchorId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        orderListFragment6.H = z2;
        ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJII = "a1.b6871.c0.d0";
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        OrderListFragment orderListFragment7 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        if (orderListParams != null) {
            sourceBtmToken = orderListParams.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDK.registerBtmPageOnCreate(orderListFragment7, "a1.b6871.c0.d0", sourceBtmToken);
        ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().a = PageFinder.via(btmSDK.getPageId(PageFinder.via((Fragment) aLambdaS532S0200000_7.l1)));
        OrderListFragment orderListFragment8 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        MonitorScenes monitorScenes2 = MonitorScenes.ORDER_LIST_PAGE;
        Pair[] pairArr = new Pair[6];
        OrderListParams orderListParams4 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams4 != null) {
            numValueOf = Integer.valueOf(orderListParams4.getTabId());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("tab_id", numValueOf);
        OrderListParams orderListParams5 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams5 != null) {
            enterFrom = orderListParams5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        OrderListParams orderListParams6 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams6 != null) {
            boolValueOf2 = Boolean.valueOf(orderListParams6.isHideGul());
        } else {
            boolValueOf2 = null;
        }
        pairArr[2] = TuplesKt.to("has_gul", Boolean.valueOf(!C337620D5h.LJIIIIZZ(boolValueOf2)));
        pairArr[3] = TuplesKt.to("slice_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIILL);
        pairArr[4] = TuplesKt.to("gecko_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIILLIIL);
        pairArr[5] = TuplesKt.to("yata_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIIZILJ);
        orderListFragment8.f7203J = new OrderCommonDropFrameMonitor(monitorScenes2, "gul", MapsKt__MapsKt.mutableMapOf(pairArr));
        OrderListFragment orderListFragment9 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        Pair[] pairArr2 = new Pair[6];
        OrderListParams orderListParams7 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams7 != null) {
            numValueOf2 = Integer.valueOf(orderListParams7.getTabId());
        } else {
            numValueOf2 = null;
        }
        pairArr2[0] = TuplesKt.to("tab_id", numValueOf2);
        OrderListParams orderListParams8 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams8 != null) {
            enterFrom2 = orderListParams8.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        pairArr2[1] = TuplesKt.to("enter_from", enterFrom2);
        OrderListParams orderListParams9 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJ;
        if (orderListParams9 != null) {
            boolValueOf3 = Boolean.valueOf(orderListParams9.isHideGul());
        } else {
            boolValueOf3 = null;
        }
        pairArr2[2] = TuplesKt.to("has_gul", Boolean.valueOf(!C337620D5h.LJIIIIZZ(boolValueOf3)));
        pairArr2[3] = TuplesKt.to("slice_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIILL);
        pairArr2[4] = TuplesKt.to("gecko_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIILLIIL);
        pairArr2[5] = TuplesKt.to("yata_version", ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LJIIZILJ);
        orderListFragment9.K = new OrderCommonDropFrameMonitor(monitorScenes2, "yata", MapsKt__MapsKt.mutableMapOf(pairArr2));
        OrderListFragment orderListFragment10 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        orderListFragment10.I = C361690Dzw.LIZ(orderListFragment10.zV().b.LIZIZ);
        OrderListFragment orderListFragment11 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        String str2 = orderListFragment11.zV().b.LIZIZ;
        if (str2 == null) {
            orderListRequestViewModel = null;
        } else {
            orderListRequestViewModel = (OrderListRequestViewModel) ((LinkedHashMap) OrderListRequestViewModel.x).get(str2);
        }
        orderListFragment11.g = orderListRequestViewModel;
        C361670Dzu c361670Dzu = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b;
        Bundle arguments4 = ((OrderListFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments4 != null) {
            string2 = arguments4.getString("app_theme");
        } else {
            string2 = null;
        }
        c361670Dzu.LJIIIIZZ = string2;
        C361670Dzu c361670Dzu2 = ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b;
        Bundle arguments5 = ((OrderListFragment) aLambdaS532S0200000_7.l1).getArguments();
        if (arguments5 != null) {
            serializable2 = arguments5.getSerializable("skin_info");
        } else {
            serializable2 = null;
        }
        if ((serializable2 instanceof Map) && (map = (Map) serializable2) != null) {
            boolValueOf4 = Boolean.valueOf(!map.isEmpty());
        } else {
            boolValueOf4 = null;
        }
        c361670Dzu2.LJIIIZ = C337620D5h.LJIIIIZZ(boolValueOf4);
        orderListStarterHolder.get((Object) ((OrderListFragment) aLambdaS532S0200000_7.l1).zV().b.LIZIZ);
        OrderListFragment orderListFragment12 = (OrderListFragment) aLambdaS532S0200000_7.l1;
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS838S0100000_7(orderListFragment12, 829));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS532S0200000_7 aLambdaS532S0200000_7) {
        List listLIZ = null;
        C0CXG c0cxg = null;
        JsonObject jsonObject = null;
        JsonObject jsonObject2 = null;
        List list = null;
        HashMap mapLJFF = null;
        String strLJII = null;
        String strLJII2 = null;
        ComponentDTO componentDTOLIZLLL = null;
        ComponentDTO componentDTOLIZLLL2 = null;
        TopNavVO topNavVO = null;
        BottomNavVO bottomNavVO = null;
        TopBannerVO topBannerVO = null;
        GalleryVO galleryVO = null;
        HeadMoreVideo headMoreVideo = null;
        ComponentDTO componentDTOLIZLLL3 = null;
        PageConfig pageConfig = null;
        QuestionnaireEntrance questionnaireEntrance = null;
        PendantContainer pendantContainer = null;
        JsonObject jsonObject3 = null;
        Control control = null;
        List listLIZ2 = null;
        ComponentDTO componentDTOLIZLLL4 = null;
        ComponentDTO componentDTOLIZLLL5 = null;
        PageMeta pageMeta = null;
        String string = null;
        ComponentDTO componentDTOLIZLLL6 = null;
        ComponentDTO componentDTOLIZLLL7 = null;
        ComponentDTO componentDTOLIZLLL8 = null;
        AnchorV4HeadV2VO anchorV4HeadV2VO = null;
        C328650Cnk c328650Cnk = null;
        C328690Cno c328690Cno = null;
        while (((JsonReader) aLambdaS532S0200000_7.l0).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS532S0200000_7.l0).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1729395546:
                        if (!strNextName.equals("screen_shot_popup_schema")) {
                            break;
                        } else {
                            strLJII2 = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -1594502202:
                        if (!strNextName.equals("bottom_button")) {
                            break;
                        } else {
                            componentDTOLIZLLL = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -1587621626:
                        if (!strNextName.equals("shop_float_entry")) {
                            break;
                        } else {
                            componentDTOLIZLLL3 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -1497068125:
                        if (!strNextName.equals("top_right_controls")) {
                            break;
                        } else {
                            componentDTOLIZLLL2 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -1477382414:
                        if (!strNextName.equals("page_config")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter.getClass();
                            pageConfig = (PageConfig) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 368));
                            break;
                        }
                    case -1383228885:
                        if (!strNextName.equals("bottom")) {
                            break;
                        } else {
                            JsonReader jsonReader2 = (JsonReader) aLambdaS532S0200000_7.l0;
                            bottomNavVO = (BottomNavVO) C0DZH.LJI(jsonReader2, new ALambdaS532S0200000_7(jsonReader2, (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, 68));
                            break;
                        }
                    case -1243020381:
                        if (!strNextName.equals("global")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter2 = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader3 = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter2.getClass();
                            c328690Cno = (C328690Cno) C0DZH.LJI(jsonReader3, new ALambdaS532S0200000_7(jsonReader3, packResponseDTOAdapter2, 66));
                            break;
                        }
                    case -1161803523:
                        if (!strNextName.equals("actions")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter3 = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader4 = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter3.getClass();
                            c328650Cnk = (C328650Cnk) C0DZH.LJI(jsonReader4, new ALambdaS532S0200000_7(jsonReader4, packResponseDTOAdapter3, 64));
                            break;
                        }
                    case -1146322602:
                        if (!strNextName.equals("top_banner")) {
                            break;
                        } else {
                            JsonReader jsonReader5 = (JsonReader) aLambdaS532S0200000_7.l0;
                            topBannerVO = (TopBannerVO) C0DZH.LJI(jsonReader5, new ALambdaS532S0200000_7(jsonReader5, (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, 69));
                            break;
                        }
                    case -1143305448:
                        if (!strNextName.equals("screen_shot_params")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -1139546311:
                        if (!strNextName.equals("top_nav")) {
                            break;
                        } else {
                            JsonReader reader = (JsonReader) aLambdaS532S0200000_7.l0;
                            PackTypeAdapterHelper helper = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ;
                            Intrinsics.checkNotNullParameter(reader, "reader");
                            Intrinsics.checkNotNullParameter(helper, "helper");
                            topNavVO = (TopNavVO) C0DZH.LJI(reader, new ALambdaS532S0200000_7(reader, helper, 74));
                            break;
                        }
                    case -735715426:
                        if (!strNextName.equals("pendant_container")) {
                            break;
                        } else {
                            PackTypeAdapterHelper packTypeAdapterHelper = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ;
                            JsonReader reader2 = (JsonReader) aLambdaS532S0200000_7.l0;
                            packTypeAdapterHelper.getClass();
                            Intrinsics.checkNotNullParameter(reader2, "reader");
                            pendantContainer = (PendantContainer) C0DZH.LJI(reader2, new ALambdaS532S0200000_7(reader2, packTypeAdapterHelper, 71));
                            break;
                        }
                    case -522546319:
                        if (!strNextName.equals("pendant_info")) {
                            break;
                        } else {
                            componentDTOLIZLLL6 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -522458301:
                        if (!strNextName.equals("small_video")) {
                            break;
                        } else {
                            componentDTOLIZLLL5 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -507546927:
                        if (!strNextName.equals("photo_urls")) {
                            break;
                        } else {
                            JsonReader jsonReader6 = (JsonReader) aLambdaS532S0200000_7.l0;
                            List listLIZ3 = C0DZH.LIZ(jsonReader6, new ALambdaS891S0100000_7(jsonReader6, 143));
                            if (listLIZ3 == null) {
                                break;
                            } else {
                                list = listLIZ3;
                                break;
                            }
                        }
                    case -447446250:
                        if (!strNextName.equals("components")) {
                            break;
                        } else {
                            JsonReader jsonReader7 = (JsonReader) aLambdaS532S0200000_7.l0;
                            listLIZ = C0DZH.LIZ(jsonReader7, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader7, 53));
                            break;
                        }
                    case -400732481:
                        if (!strNextName.equals("scroll_nodes")) {
                            break;
                        } else {
                            JsonReader jsonReader8 = (JsonReader) aLambdaS532S0200000_7.l0;
                            listLIZ2 = C0DZH.LIZ(jsonReader8, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader8, 58));
                            break;
                        }
                    case -213292690:
                        if (!strNextName.equals("header_v2")) {
                            break;
                        } else {
                            JsonReader reader3 = (JsonReader) aLambdaS532S0200000_7.l0;
                            PackTypeAdapterHelper helper2 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ;
                            Intrinsics.checkNotNullParameter(reader3, "reader");
                            Intrinsics.checkNotNullParameter(helper2, "helper");
                            anchorV4HeadV2VO = (AnchorV4HeadV2VO) C0DZH.LJI(reader3, new ALambdaS532S0200000_7(reader3, helper2, 46));
                            break;
                        }
                    case -210190558:
                        if (!strNextName.equals("play_back_float_entry")) {
                            break;
                        } else {
                            componentDTOLIZLLL7 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case -196315310:
                        if (!strNextName.equals("gallery")) {
                            break;
                        } else {
                            JsonReader reader4 = (JsonReader) aLambdaS532S0200000_7.l0;
                            PackTypeAdapterHelper helper3 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ;
                            Intrinsics.checkNotNullParameter(reader4, "reader");
                            Intrinsics.checkNotNullParameter(helper3, "helper");
                            galleryVO = (GalleryVO) C0DZH.LJI(reader4, new ALambdaS532S0200000_7(reader4, helper3, 56));
                            break;
                        }
                    case 254598002:
                        if (!strNextName.equals("top_right_meta")) {
                            break;
                        } else {
                            jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZ, (JsonReader) aLambdaS532S0200000_7.l0, JsonObject.class);
                            break;
                        }
                    case 369321694:
                        if (!strNextName.equals("bottom_button_meta")) {
                            break;
                        } else {
                            jsonObject = (JsonObject) GsonProtectorUtils.fromJson(((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZ, (JsonReader) aLambdaS532S0200000_7.l0, JsonObject.class);
                            break;
                        }
                    case 494981490:
                        if (!strNextName.equals("action_storage")) {
                            break;
                        } else {
                            JsonReader jsonReader9 = (JsonReader) aLambdaS532S0200000_7.l0;
                            c0cxg = (C0CXG) C0DZH.LJI(jsonReader9, new ALambdaS532S0200000_7(jsonReader9, (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, 67));
                            break;
                        }
                    case 807084706:
                        if (!strNextName.equals("left_pan_guide")) {
                            break;
                        } else {
                            componentDTOLIZLLL8 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 883666357:
                        if (!strNextName.equals("page_meta")) {
                            break;
                        } else {
                            pageMeta = (PageMeta) GsonProtectorUtils.fromJson(((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZ, (JsonReader) aLambdaS532S0200000_7.l0, PageMeta.class);
                            break;
                        }
                    case 951528690:
                        if (!strNextName.equals("debug_params")) {
                            break;
                        } else {
                            try {
                                JsonElement jsonElement = Streams.parse((JsonReader) aLambdaS532S0200000_7.l0);
                                if (jsonElement != null) {
                                    string = jsonElement.toString();
                                    break;
                                } else {
                                    string = null;
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.ada.PackResponseDTOAdapter$readPackParsedDTO$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                string = null;
                                break;
                            }
                        }
                    case 951543133:
                        if (!strNextName.equals("control")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter4 = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader10 = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter4.getClass();
                            control = (Control) C0DZH.LJI(jsonReader10, new ALambdaS532S0200000_7(jsonReader10, packResponseDTOAdapter4, 65));
                            break;
                        }
                    case 1204835794:
                        if (!strNextName.equals("questionnaire_entrance")) {
                            break;
                        } else {
                            PackResponseDTOAdapter packResponseDTOAdapter5 = (PackResponseDTOAdapter) aLambdaS532S0200000_7.l1;
                            JsonReader jsonReader11 = (JsonReader) aLambdaS532S0200000_7.l0;
                            packResponseDTOAdapter5.getClass();
                            questionnaireEntrance = (QuestionnaireEntrance) C0DZH.LJI(jsonReader11, new ALambdaS838S0100000_7(jsonReader11, 371));
                            break;
                        }
                    case 1449474768:
                        if (!strNextName.equals("head_more_video")) {
                            break;
                        } else {
                            JsonReader reader5 = (JsonReader) aLambdaS532S0200000_7.l0;
                            PackTypeAdapterHelper helper4 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ;
                            Intrinsics.checkNotNullParameter(reader5, "reader");
                            Intrinsics.checkNotNullParameter(helper4, "helper");
                            headMoreVideo = (HeadMoreVideo) C0DZH.LJI(reader5, new ALambdaS532S0200000_7(reader5, helper4, 60));
                            break;
                        }
                    case 1718864040:
                        if (!strNextName.equals("container_layout")) {
                            break;
                        } else {
                            jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZ, (JsonReader) aLambdaS532S0200000_7.l0, JsonObject.class);
                            break;
                        }
                    case 1771597714:
                        if (!strNextName.equals("half_strand")) {
                            break;
                        } else {
                            componentDTOLIZLLL4 = ((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1).LIZJ.LIZLLL((JsonReader) aLambdaS532S0200000_7.l0);
                            break;
                        }
                    case 1981727545:
                        if (!strNextName.equals("templates")) {
                            break;
                        } else {
                            JsonReader jsonReader12 = (JsonReader) aLambdaS532S0200000_7.l0;
                            mapLJFF = C0DZH.LJFF(jsonReader12, true, new ALambdaS480S0200000_7((PackResponseDTOAdapter) aLambdaS532S0200000_7.l1, jsonReader12, 55));
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS532S0200000_7.l0).skipValue();
        }
        return new PackParsedDTO(listLIZ, c0cxg, jsonObject, jsonObject2, list, mapLJFF, strLJII, strLJII2, componentDTOLIZLLL, componentDTOLIZLLL2, topNavVO, bottomNavVO, topBannerVO, galleryVO, headMoreVideo, componentDTOLIZLLL3, pageConfig, questionnaireEntrance, pendantContainer, jsonObject3, control, listLIZ2, componentDTOLIZLLL4, componentDTOLIZLLL5, pageMeta, string, componentDTOLIZLLL6, componentDTOLIZLLL7, componentDTOLIZLLL8, anchorV4HeadV2VO, c328650Cnk, c328690Cno);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C356100Dqv c356100Dqv) {
        super(0);
        this.$t = c356100Dqv;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C360930Dyi c360930Dyi, CartFragment cartFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = c360930Dyi;
        this.l1 = cartFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C0E62 c0e62, SkuYataUpdateCommonEventParams skuYataUpdateCommonEventParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e62;
        this.l1 = skuYataUpdateCommonEventParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(C360930Dyi c360930Dyi, CartDialogFragment cartDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = c360930Dyi;
        this.l1 = cartDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(JediViewHolder jediViewHolder, KClass kClass, int i) {
        super(0);
        this.$t = i;
        this.l0 = jediViewHolder;
        this.l1 = kClass;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Widget widget, KClass kClass, int i) {
        super(0);
        this.$t = i;
        this.l0 = widget;
        this.l1 = kClass;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS532S0200000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C358600Dux c358600Dux) {
        super(0);
        this.$t = c358600Dux;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS532S0200000_7(Context context, OrderListGULView orderListGULView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = orderListGULView;
    }
}
