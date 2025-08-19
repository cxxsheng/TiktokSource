package kotlin.jvm.internal;

import X.AbstractC21647719h2;
import X.C047S;
import X.C097G;
import X.C0N3M;
import X.C0N4D;
import X.C0N5H;
import X.C0N5J;
import X.C0N5N;
import X.C0N5P;
import X.C0N66;
import X.C0NAN;
import X.C0NAV;
import X.C0NB3;
import X.C0NB9;
import X.C0NJ4;
import X.C0NLR;
import X.C0NMK;
import X.C0NO0;
import X.C0NO3;
import X.C0NOU;
import X.C0NP6;
import X.C0NPE;
import X.C0NR5;
import X.C0NRE;
import X.C0NVU;
import X.C0NXS;
import X.C0O9Y;
import X.C0O9Z;
import X.C0OG0;
import X.C0OOR;
import X.C0OP6;
import X.C0OV0;
import X.C0OV6;
import X.C0OWG;
import X.C0WO6;
import X.C1013230cMg;
import X.C10696040d;
import X.C1303170juK;
import X.C1886380z4z;
import X.C1BYR;
import X.C1FYV;
import X.C2004207mP;
import X.C321390Cc2;
import X.C335380Cyb;
import X.C335780CzF;
import X.C337620D5h;
import X.C501530Jeu;
import X.C504530Jjk;
import X.C5643021u;
import X.C565630M0g;
import X.C582430Mm6;
import X.C585240Mqd;
import X.C585330Mqm;
import X.C586060Mrx;
import X.C587350Mu2;
import X.C590830Mze;
import X.C591350N1e;
import X.C591650N2i;
import X.C591800N2x;
import X.C594780NEj;
import X.C594800NEl;
import X.C595080NFn;
import X.C596920NMp;
import X.C597900NQj;
import X.C597980NQr;
import X.C598100NRd;
import X.C598120NRf;
import X.C598430NSk;
import X.C598970NUm;
import X.C599500NWn;
import X.C599670NXe;
import X.C601730Nc8;
import X.C602090Nci;
import X.C602170Ncq;
import X.C602430NdG;
import X.C603250Nea;
import X.C603570Nf6;
import X.C604440NgV;
import X.C604470NgY;
import X.C604690Ngu;
import X.C606480Njn;
import X.C608450Nmy;
import X.C608470Nn0;
import X.C608700NnN;
import X.C608740NnR;
import X.C608950Nnm;
import X.C613840Nvf;
import X.C613940Nvp;
import X.C613960Nvr;
import X.C619130OAa;
import X.C620250OEi;
import X.C620530OFk;
import X.C622770OOa;
import X.C622780OOb;
import X.C622790OOc;
import X.C622800OOd;
import X.C624010OSu;
import X.C624970OWm;
import X.InterfaceC1009050cFw;
import X.InterfaceC2208541BPd;
import X.InterfaceC601840NcJ;
import X.InterfaceC604450NgW;
import X.InterfaceC604800Nh5;
import X.InterfaceC605340Nhx;
import X.InterfaceC605490NiC;
import X.InterfaceC605570NiK;
import X.RunnableC409101bi;
import X.ViewOnClickListenerC600370NZw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0100000_14;
import Y.AConsumerS101S0100000_14;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.events.ECOpenShopEvent;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.prebind.ECHybridRecyclerViewPreBindHelper;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECVirtualLayoutManager;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.xelement.ecomlive.ECLynxLiveView;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.tabkit.IECTabKitDebugService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECAuctionCurrentUserInfo;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.InstantBargainSuccess;
import com.bytedance.android.ec.model.response.PromotionBargainPrice;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage;
import com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.common.param.ProductBasicRequestParam;
import com.bytedance.android.ec.store.common.param.StoreAccountParam;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenterNew;
import com.bytedance.android.ec.store.product.presenter.element.video.StoreCardVideoElementPresenter;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.ec.window.base.product.presenter.element.extmodule.ECWindowProductExtModuleElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.shop.ECWindowBubblePrompt;
import com.bytedance.android.ec.window.base.shop.ECWindowSortBarBasePresenter;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel;
import com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.card.ExplainPlaybackCardPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.list.top.PlaybackPromotionListHeadPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.presenter.ListItemGroupPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.PromotionCardInfoLineContainer;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionV2CardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget.newauction.AuctionBidPriceAreaView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadHandle;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedSplitRenderConfig;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.feed.ECMallFeedSplitRenderHelper;
import com.bytedance.android.shopping.mall.feed.opt.MallRequestEndManager;
import com.bytedance.android.shopping.mall.feed.scroller.SimpleSmoothScroller;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.LayoutFactory;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.WindVaneComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Extra;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.FlexibleNativeCardData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Product;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelAdapter;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.action.ImpressAPI;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.action.Impression;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.action.ImpressionRequestBody;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCID;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECLiveStruct;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECProductStruct;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.CartBadgeStorageStruct;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.preload.PreCreateLynxViewTask;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.event.StoreUserActionEvent;
import com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.home.preload.resource.ECStoreResourcePreloadManager;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatCartEntryPresenterV2;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatLiveIndicatorPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter;
import com.bytedance.android.shopping.store.home.presenter.ECStoreFloatGoTopPresenterV2;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopPreviewBottomInfoPresenter;
import com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.actionhandler.AddProductActionHandler;
import com.bytedance.android.shopping.store.hybridproduct.actionhandler.ProductSubscribeActionHandler;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridTabExtKt;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopRecommendDividerLinePresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSliceCommonCardPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2;
import com.bytedance.android.shopping.store.lifecycle.ResPreloadConfig;
import com.bytedance.android.shopping.store.lifecycle.StoreLogLifecycle;
import com.bytedance.android.shopping.store.lifecycle.StoreLynxResourcePreloadLifecycle;
import com.bytedance.android.shopping.store.lifecycle.StorePreloadLifecycle;
import com.bytedance.android.shopping.store.live.SwitchLiveTabSource;
import com.bytedance.android.shopping.store.live.tab.ECStoreLiveTabPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowRefreshPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import com.bytedance.android.shopping.store.slicecard.SliceItemType;
import com.bytedance.android.shopping.store.slicecard.dto.SliceConfig;
import com.bytedance.android.shopping.store.status.ECShopEmptyPageType;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixEnginePresenter;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixRefreshPresenter;
import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback;
import com.bytedance.android.shopping.store.tabkit.ssr.interfaces.SSRFetchCallbackDelegate;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.window.shop.holder.WindowExtensionLynxModule;
import com.bytedance.android.window.shop.holder.presenter.WindowAnchorCardPresenter;
import com.bytedance.android.window.shop.home.WindowTabExtViewModel;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowLinkageHeaderLivePresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.android.window.shop.home.tab.event.WindowCouponTagPopEvent;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowActivity;
import com.bytedance.android.window.shop.product.presenter.discover.ECWindowGuessYouLickPCGPresenter;
import com.bytedance.android.window.shop.product.presenter.group.ECWindowNoEventProductGroupPresenter;
import com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase;
import com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotSaleProductGroupPresenter;
import com.bytedance.android.window.shop.product.presenter.others.ECWindowProductCardTagInfoElementPresenter;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.search.presenter.WindowSearchResultOrderTypePresenter;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFrameLayerViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.legoImp.task.BDXWebViewPreloadTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.FutureObserver;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS539S0200000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C585330Mqm c585330Mqm, MCTFrameLayerViewComponent mCTFrameLayerViewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c585330Mqm;
        this.l1 = mCTFrameLayerViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C590830Mze c590830Mze, ToolVO toolVO, int i) {
        super(0);
        this.$t = i;
        this.l0 = c590830Mze;
        this.l1 = toolVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(C0N4D c0n4d, C0N4D c0n4d2, Ref.ObjectRef<CartBadgeStorageStruct> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c0n4d;
        this.l0 = c0n4d2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0N5H c0n5h, ECJs2NativeEvent eCJs2NativeEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0n5h;
        this.l0 = eCJs2NativeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NAN c0nan, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0nan;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NB3 c0nb3, ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistry, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0nb3;
        this.l0 = eCLynxAnnieXBridgeRegistry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C595080NFn c595080NFn, MallDeliveryMonitor mallDeliveryMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = c595080NFn;
        this.l1 = mallDeliveryMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NLR c0nlr, LazyStatusView lazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0nlr;
        this.l0 = lazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C596920NMp c596920NMp, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = c596920NMp;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(C0NOU c0nou, C0NOU<C0NPE> c0nou2, Fragment fragment) {
        super(0);
        this.$t = fragment;
        this.l1 = c0nou;
        this.l0 = c0nou2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C597900NQj c597900NQj, StorePreloadLifecycle storePreloadLifecycle, int i) {
        super(0);
        this.$t = i;
        this.l0 = c597900NQj;
        this.l1 = storePreloadLifecycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NR5 c0nr5, ECStoreSortBarBasePresenter eCStoreSortBarBasePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0nr5;
        this.l1 = eCStoreSortBarBasePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NRE c0nre, ECWindowSortBarBasePresenter eCWindowSortBarBasePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0nre;
        this.l1 = eCWindowSortBarBasePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C598970NUm c598970NUm, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c598970NUm;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0NXS c0nxs, C599670NXe c599670NXe, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0nxs;
        this.l0 = c599670NXe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ViewOnClickListenerC600370NZw viewOnClickListenerC600370NZw, ViewOnClickListenerC600370NZw viewOnClickListenerC600370NZw2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = viewOnClickListenerC600370NZw;
        this.l0 = viewOnClickListenerC600370NZw2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C604470NgY c604470NgY, ISSRFetchCallback iSSRFetchCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = c604470NgY;
        this.l0 = iSSRFetchCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C608450Nmy c608450Nmy, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c608450Nmy;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C608450Nmy c608450Nmy, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c608450Nmy;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C608950Nnm c608950Nnm, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c608950Nnm;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0OOR c0oor, ECUIPromotionV2 eCUIPromotionV2, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0oor;
        this.l0 = eCUIPromotionV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C0OWG c0owg, FragmentManager fragmentManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0owg;
        this.l1 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCReplayScrollProductCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, ECScrollProductCardViewModel eCScrollProductCardViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCScrollProductCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, ECStoreResourcePreloadManager eCStoreResourcePreloadManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCStoreResourcePreloadManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, WindowFollowCouponTagView windowFollowCouponTagView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = windowFollowCouponTagView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Context context, ECLiveBoxForLynx eCLiveBoxForLynx, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCLiveBoxForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Uri uri, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = uri;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Fragment fragment, Fragment fragment2, C0NJ4<BaseFollowStoreViewModel> c0nj4) {
        super(0);
        this.$t = c0nj4;
        this.l0 = fragment;
        this.l1 = fragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Fragment fragment, ECShopFloatCartEntryPresenterV2 eCShopFloatCartEntryPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = eCShopFloatCartEntryPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Fragment fragment, ECShopFloatLiveIndicatorPresenter eCShopFloatLiveIndicatorPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = eCShopFloatLiveIndicatorPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Fragment fragment, ECStoreFloatGoTopPresenterV2 eCStoreFloatGoTopPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = eCStoreFloatGoTopPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Fragment fragment, ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = shopSlicedProductCardPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Fragment fragment, Fragment fragment2, BaseFollowRefreshPresenter<T> baseFollowRefreshPresenter) {
        super(0);
        this.$t = baseFollowRefreshPresenter;
        this.l0 = fragment;
        this.l1 = fragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(PromotionParams promotionParams, ContentView contentView, int i) {
        super(0);
        this.$t = i;
        this.l0 = promotionParams;
        this.l1 = contentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(NativePrefetch nativePrefetch, C613940Nvp c613940Nvp, int i) {
        super(0);
        this.$t = i;
        this.l1 = nativePrefetch;
        this.l0 = c613940Nvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECJs2NativeEvent eCJs2NativeEvent, C0N5J c0n5j, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCJs2NativeEvent;
        this.l1 = c0n5j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECJs2NativeEvent eCJs2NativeEvent, ChannelAdapter channelAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCJs2NativeEvent;
        this.l1 = channelAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECHybridNetworkTask.ChunkObserver chunkObserver, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = chunkObserver;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECHybridNetworkTask eCHybridNetworkTask, IOException iOException, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCHybridNetworkTask;
        this.l0 = iOException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECHybridNetworkTask eCHybridNetworkTask, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCHybridNetworkTask;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ECNAMallCardExtra eCNAMallCardExtra, ECNAMallCardExtra eCNAMallCardExtra2, C587350Mu2<String> c587350Mu2) {
        super(0);
        this.$t = c587350Mu2;
        this.l0 = eCNAMallCardExtra;
        this.l1 = eCNAMallCardExtra2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECHybridRecyclerView eCHybridRecyclerView, RecyclerView.ViewHolder viewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCHybridRecyclerView;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECVirtualLayoutManager eCVirtualLayoutManager, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCVirtualLayoutManager;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECVirtualLayoutManager eCVirtualLayoutManager, RecyclerView.State state, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCVirtualLayoutManager;
        this.l0 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECLynxLiveView eCLynxLiveView, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCLynxLiveView;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECUIPromotion eCUIPromotion, ListItemButtonModule listItemButtonModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCUIPromotion;
        this.l1 = listItemButtonModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(StoreCardVideoElementPresenter storeCardVideoElementPresenter, StoreV2ProductItemVO storeV2ProductItemVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = storeCardVideoElementPresenter;
        this.l0 = storeV2ProductItemVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(WindowV2ProductItemVO windowV2ProductItemVO, C608450Nmy c608450Nmy, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowV2ProductItemVO;
        this.l1 = c608450Nmy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(WindowV2ProductItemVO windowV2ProductItemVO, ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowV2ProductItemVO;
        this.l1 = eCWindowProductCardGroupPresenterBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ECWindowBubblePrompt eCWindowBubblePrompt, ECWindowBubblePrompt eCWindowBubblePrompt2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = eCWindowBubblePrompt;
        this.l0 = eCWindowBubblePrompt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ExplainPlaybackCardPresenter explainPlaybackCardPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = explainPlaybackCardPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(PlaybackPromotionListHeadPresenter playbackPromotionListHeadPresenter, C619130OAa c619130OAa, int i) {
        super(0);
        this.$t = i;
        this.l1 = playbackPromotionListHeadPresenter;
        this.l0 = c619130OAa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ListItemImageAreaModule listItemImageAreaModule, PromotionCardItem promotionCardItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = listItemImageAreaModule;
        this.l0 = promotionCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ListItemGroupPresenter listItemGroupPresenter, ECUIPromotion eCUIPromotion, int i) {
        super(0);
        this.$t = i;
        this.l1 = listItemGroupPresenter;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(LivePromotionCardV2 livePromotionCardV2, PromotionParams promotionParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePromotionCardV2;
        this.l0 = promotionParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(PromotionCardInfoLineContainer promotionCardInfoLineContainer, LivePromotionCardArgsV2 livePromotionCardArgsV2, int i) {
        super(0);
        this.$t = i;
        this.l1 = promotionCardInfoLineContainer;
        this.l0 = livePromotionCardArgsV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(EntryController entryController, EntryController entryController2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = entryController;
        this.l0 = entryController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(AuctionV2CardPresenter auctionV2CardPresenter, ECAuctionInfo eCAuctionInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = auctionV2CardPresenter;
        this.l0 = eCAuctionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(AuctionBidPriceAreaView auctionBidPriceAreaView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = auctionBidPriceAreaView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, C586060Mrx c586060Mrx, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.l0 = c586060Mrx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, VirtualLayoutManager virtualLayoutManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.l0 = virtualLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, HomePageDTO homePageDTO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.l0 = homePageDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, ECMallFragment eCMallFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCMallFeed;
        this.l1 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, ECMallFeed eCMallFeed2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = eCMallFeed;
        this.l0 = eCMallFeed2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFeed eCMallFeed, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFeed;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ECMallFragment eCMallFragment, ECMallFragment eCMallFragment2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = eCMallFragment;
        this.l0 = eCMallFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(NegFeedBackWidget negFeedBackWidget, FeedbackData feedbackData, int i) {
        super(0);
        this.$t = i;
        this.l1 = negFeedBackWidget;
        this.l0 = feedbackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECMallFlexibleNativeCard eCMallFlexibleNativeCard, LayoutItem layoutItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCMallFlexibleNativeCard;
        this.l0 = layoutItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(WindVaneComponent windVaneComponent, FlexibleNativeCardData flexibleNativeCardData, int i) {
        super(0);
        this.$t = i;
        this.l1 = windVaneComponent;
        this.l0 = flexibleNativeCardData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(PreCreateLynxViewTask preCreateLynxViewTask, KitViewCacheService kitViewCacheService, int i) {
        super(0);
        this.$t = i;
        this.l1 = preCreateLynxViewTask;
        this.l0 = kitViewCacheService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(AbsShopGroupPresenter absShopGroupPresenter, AbsShopGroupPresenter<T> absShopGroupPresenter2, Fragment fragment) {
        super(0);
        this.$t = fragment;
        this.l1 = absShopGroupPresenter;
        this.l0 = absShopGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECStoreDataFutureManager eCStoreDataFutureManager, ECStoreParam eCStoreParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCStoreDataFutureManager;
        this.l0 = eCStoreParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopHeaderLivePresenter eCShopHeaderLivePresenter, StoreV3LiveRoomVO storeV3LiveRoomVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopHeaderLivePresenter;
        this.l0 = storeV3LiveRoomVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopHeaderPreviewGroupPresenter eCShopHeaderPreviewGroupPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopHeaderPreviewGroupPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopLivePreviewPresenter eCShopLivePreviewPresenter, StoreV3LiveRoomVO storeV3LiveRoomVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopLivePreviewPresenter;
        this.l0 = storeV3LiveRoomVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECStoreHybridTabPresenter eCStoreHybridTabPresenter, LazyStatusView lazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCStoreHybridTabPresenter;
        this.l0 = lazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopRecommendDividerLinePresenter eCShopRecommendDividerLinePresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopRecommendDividerLinePresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ShopSliceCommonCardPresenter shopSliceCommonCardPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = shopSliceCommonCardPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = shopSlicedProductCardPresenterV2;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(StoreLogLifecycle storeLogLifecycle, ECShopHeadInfoBlock eCShopHeadInfoBlock, int i) {
        super(0);
        this.$t = i;
        this.l1 = storeLogLifecycle;
        this.l0 = eCShopHeadInfoBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(StoreLynxResourcePreloadLifecycle storeLynxResourcePreloadLifecycle, ECStoreParam eCStoreParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = storeLynxResourcePreloadLifecycle;
        this.l0 = eCStoreParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECStoreLiveTabPresenter eCStoreLiveTabPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCStoreLiveTabPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECTabKitMixEnginePresenter eCTabKitMixEnginePresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCTabKitMixEnginePresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECTabKitMixRefreshPresenter eCTabKitMixRefreshPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCTabKitMixRefreshPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(SSRFetchCallbackDelegate sSRFetchCallbackDelegate, SSRModel sSRModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = sSRFetchCallbackDelegate;
        this.l0 = sSRModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECStoreViewModel eCStoreViewModel, C0NO0 c0no0, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCStoreViewModel;
        this.l0 = c0no0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECStoreViewModel eCStoreViewModel, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCStoreViewModel;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(WindowAnchorCardPresenter windowAnchorCardPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = windowAnchorCardPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter, WindowLazyStatusView windowLazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowDialogStyleRootPresenter;
        this.l0 = windowLazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowLinkageHeaderLivePresenter eCWindowLinkageHeaderLivePresenter, WindowV3LiveRoomVO windowV3LiveRoomVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowLinkageHeaderLivePresenter;
        this.l0 = windowV3LiveRoomVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowRootPresenter eCWindowRootPresenter, WindowLazyStatusView windowLazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowRootPresenter;
        this.l0 = windowLazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowViewModel eCWindowViewModel, WindowTabInfoProvider windowTabInfoProvider, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowViewModel;
        this.l0 = windowTabInfoProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowGuessYouLickPCGPresenter eCWindowGuessYouLickPCGPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowGuessYouLickPCGPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowNoEventProductGroupPresenter eCWindowNoEventProductGroupPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowNoEventProductGroupPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowProductCardGroupPresenterBase eCWindowProductCardGroupPresenterBase, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowProductCardGroupPresenterBase;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowHotSaleProductGroupPresenter eCWindowHotSaleProductGroupPresenter, WindowV2ProductItemVO windowV2ProductItemVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowHotSaleProductGroupPresenter;
        this.l0 = windowV2ProductItemVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(ECWindowProductCardTagInfoElementPresenter eCWindowProductCardTagInfoElementPresenter, ECWindowProductCardTagInfoElementPresenter eCWindowProductCardTagInfoElementPresenter2, C613840Nvf<ECDraweeView> c613840Nvf) {
        super(0);
        this.$t = c613840Nvf;
        this.l1 = eCWindowProductCardTagInfoElementPresenter;
        this.l0 = eCWindowProductCardTagInfoElementPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(MCTFrameLayerViewComponent mCTFrameLayerViewComponent, C0N66 c0n66, int i) {
        super(0);
        this.$t = i;
        this.l1 = mCTFrameLayerViewComponent;
        this.l0 = c0n66;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(MallCategoryTabLayout.TabLayoutManager tabLayoutManager, MallCategoryTabLayout mallCategoryTabLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = tabLayoutManager;
        this.l1 = mallCategoryTabLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(QContext qContext, QContext qContext2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = qContext;
        this.l0 = qContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(BDXWebViewPreloadTask bDXWebViewPreloadTask, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = bDXWebViewPreloadTask;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<ChannelVO> list2, C0N5N c0n5n) {
        super(0);
        this.$t = c0n5n;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<String> list2, HybridFetchDefault hybridFetchDefault) {
        super(0);
        this.$t = hybridFetchDefault;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<C0O9Y> list2, PdpPreloadHandle pdpPreloadHandle) {
        super(0);
        this.$t = pdpPreloadHandle;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<ECNAMallCardExtra> list2, ECMallFeed eCMallFeed) {
        super(0);
        this.$t = eCMallFeed;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<ECNAMallCardExtra> list2, ECMallFragment eCMallFragment) {
        super(0);
        this.$t = eCMallFragment;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Map map, Map<String, ? extends Object> map2, C594780NEj c594780NEj) {
        super(0);
        this.$t = c594780NEj;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Function1 function1, Function1<? super ECLynxCardHolder, Unit> function12, ECLynxCardHolder eCLynxCardHolder) {
        super(0);
        this.$t = eCLynxCardHolder;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Function1 function1, Function1<? super Pair<AnnieXLynxModel, AnnieXLynxView>, Unit> function12, Pair<AnnieXLynxModel, AnnieXLynxView> pair) {
        super(0);
        this.$t = pair;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(Ref.BooleanRef booleanRef, ECMallFeedComponent eCMallFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = eCMallFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(Ref.ObjectRef objectRef, Ref.ObjectRef<List<ToolVO>> objectRef2, ToolAreaComponent toolAreaComponent) {
        super(0);
        this.$t = toolAreaComponent;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((Function1) aLambdaS539S0200000_14.l0).invoke((Pair) aLambdaS539S0200000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return new C602090Nci((Fragment) aLambdaS539S0200000_14.l0, ((ECStoreLiveTabPresenter) aLambdaS539S0200000_14.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ShopHelper.LIZJ((Context) aLambdaS539S0200000_14.l0, (Uri) aLambdaS539S0200000_14.l1, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ShopHelper.LIZJ((Context) aLambdaS539S0200000_14.l0, (Uri) aLambdaS539S0200000_14.l1, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((SSRFetchCallbackDelegate) aLambdaS539S0200000_14.l1).LIZ.onFailed((SSRModel) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((MCTFrameLayerViewComponent) aLambdaS539S0200000_14.l1).i.add((C0N66) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((MCTFrameLayerViewComponent) aLambdaS539S0200000_14.l1).i.remove((C0N66) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((StoreCardVideoElementPresenter) aLambdaS539S0200000_14.l1).LLJLLL((StoreV2ProductItemVO) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((NegFeedBackWidget) aLambdaS539S0200000_14.l1).LIZIZ((FeedbackData) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((C0N5H) aLambdaS539S0200000_14.l1).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Function1 function1 = (Function1) aLambdaS539S0200000_14.l0;
        if (function1 != null) {
            function1.invoke((ECLynxCardHolder) aLambdaS539S0200000_14.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS539S0200000_14 aLambdaS539S0200000_14) throws JSONException, NumberFormatException {
        ((ECShopHeaderLivePresenter) aLambdaS539S0200000_14.l1).Q0((StoreV3LiveRoomVO) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final ECShopHeaderPreviewGroupPresenter eCShopHeaderPreviewGroupPresenter = (ECShopHeaderPreviewGroupPresenter) aLambdaS539S0200000_14.l1;
        final Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        return new InterfaceC601840NcJ() { // from class: com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter$behavior$2$1
            @Override // X.InterfaceC601840NcJ
            public final void LIZJ() {
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopHeaderPreviewGroupPresenter.LLJLIL().f.getLifecycleMonitorId()));
                if (c599500NWnLIZ != null) {
                    c599500NWnLIZ.LJJJJI(eCShopHeaderPreviewGroupPresenter.LLJLIL().f);
                }
            }

            @Override // X.InterfaceC601840NcJ
            public final void LJIIIIZZ() {
                ECLogService.INSTANCE.tag("点击进直播间").d("openLiveWithAnimation");
                if (eCShopHeaderPreviewGroupPresenter.LLJLIL().dl1()) {
                    eCShopHeaderPreviewGroupPresenter.LLJLIL().D = SwitchLiveTabSource.CLICK_LIVE_PREVIEW;
                }
                eCShopHeaderPreviewGroupPresenter.LLJLIL().z.setValue(new C602170Ncq(-1, ShopStatus.HIDE, 2));
            }

            @Override // X.InterfaceC601840NcJ
            public final void LIZIZ(ShopStatus state) {
                Intrinsics.checkNotNullParameter(state, "state");
                eCShopHeaderPreviewGroupPresenter.LLJLIL().z.setValue(new C602170Ncq(-1, state, 2));
            }

            @Override // X.InterfaceC601840NcJ
            public final void LJFF(StoreUserActionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                event.with(eCShopHeaderPreviewGroupPresenter.LLJLIL().x4);
                event.post(null, null);
            }

            @Override // X.InterfaceC601840NcJ
            public final void LJ(boolean z) {
                if (!Intrinsics.areEqual(eCShopHeaderPreviewGroupPresenter.LLJLIL().f7289t.getValue(), Boolean.valueOf(z))) {
                    eCShopHeaderPreviewGroupPresenter.LLJLIL().f7289t.setValue(Boolean.valueOf(z));
                }
            }

            @Override // X.InterfaceC601840NcJ
            public final void LIZ(StoreV3LiveRoomVO liveInfo) {
                String string;
                Integer liveType;
                Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
                eCShopHeaderPreviewGroupPresenter.getClass();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(eCShopHeaderPreviewGroupPresenter.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c4706.d3124", pageFinderVia);
                ArrayList arrayList = new ArrayList(mapCreateReportParams.size());
                for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
                }
                Map<String, String> map = MapsKt__MapsKt.toMap(arrayList);
                ECStoreViewModel eCStoreViewModelLLJLIL = eCShopHeaderPreviewGroupPresenter.LLJLIL();
                Pair<String, String>[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from_merge", "store_page");
                pairArr[1] = TuplesKt.to("enter_method", eCShopHeaderPreviewGroupPresenter.LLL("live_cell"));
                String roomId = liveInfo.getRoomId();
                if (roomId == null) {
                    roomId = "";
                }
                pairArr[2] = TuplesKt.to("room_id", roomId);
                StoreV3LiveRoomVO value = eCShopHeaderPreviewGroupPresenter.LLJLIL().s.getValue();
                if (value != null && (liveType = value.getLiveType()) != null) {
                    string = liveType.toString();
                } else {
                    string = null;
                }
                pairArr[3] = TuplesKt.to("live_type", string);
                pairArr[4] = TuplesKt.to("pass_through_log_data", eCShopHeaderPreviewGroupPresenter.LLJLIL().pl1());
                eCStoreViewModelLLJLIL.doEventAction("livesdk_live_show", map, pairArr);
            }

            @Override // X.InterfaceC601840NcJ
            public final void doEventAction(String str, Pair<String, String>... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                eCShopHeaderPreviewGroupPresenter.LLJLIL().doEventAction("livesdk_open_audio", (Pair[]) Arrays.copyOf(params, params.length));
            }

            @Override // X.InterfaceC601840NcJ
            public final boolean LJII(View enterLiveWithAnimView, String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(enterLiveWithAnimView, "enterLiveWithAnimView");
                if (!StringsKt__StringsKt.isBlank(schema)) {
                    if (eCShopHeaderPreviewGroupPresenter.LLJLIL().dl1()) {
                        eCShopHeaderPreviewGroupPresenter.LLJLIL().D = SwitchLiveTabSource.CLICK_LIVE_CARD;
                        eCShopHeaderPreviewGroupPresenter.LLJLIL().E = schema;
                        eCShopHeaderPreviewGroupPresenter.getClass();
                        EventBusWrapper.post(new ECOpenShopEvent(TabEnum.LIVE_TAB.getType(), null, null, true, null, null));
                        return true;
                    }
                    return eCShopHeaderPreviewGroupPresenter.LLLFF(enterLiveWithAnimView, schema);
                }
                return false;
            }

            @Override // X.InterfaceC601840NcJ
            public final void LJI(String str, Function1<? super ECCurrentPromotion, Unit> callback) {
                String roomId;
                long jLongValue;
                Observable observableIo2main;
                Disposable disposableSubscribe;
                Long longOrNull;
                String popUrl = str;
                Intrinsics.checkNotNullParameter(callback, "callback");
                StoreV3LiveRoomVO value = eCShopHeaderPreviewGroupPresenter.LLJLIL().s.getValue();
                if (value == null) {
                    return;
                }
                if ((popUrl == null && (popUrl = value.getPopUrl()) == null) || (roomId = value.getRoomId()) == null) {
                    return;
                }
                String anchorId = value.getAnchorId();
                if (anchorId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(anchorId)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                String secUserId = eCShopHeaderPreviewGroupPresenter.LLJLIL().f.getStoreAccountParam().getSecUserId();
                String str2 = "";
                if (secUserId == null) {
                    secUserId = "";
                }
                ECStoreApi.LIZ.getClass();
                ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
                if (eCStoreApi != null) {
                    String str3 = (String) eCShopHeaderPreviewGroupPresenter.LLJLIL().f.getPassThroughParam("pass_through_api");
                    if (str3 != null) {
                        str2 = str3;
                    }
                    Observable<ECCurrentPromotion> storePopData = eCStoreApi.getStorePopData(popUrl, jLongValue, secUserId, 1, str2, roomId);
                    if (storePopData != null && (observableIo2main = SchedulerUtilKt.io2main(storePopData)) != null && (disposableSubscribe = observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((Function1) callback, (Function1<? super ECCurrentPromotion, Unit>) eCShopHeaderPreviewGroupPresenter, (ECShopHeaderPreviewGroupPresenter) 66), 57), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) 303), 57))) != null) {
                        DisposableScopeKt.addTo(disposableSubscribe, eCShopHeaderPreviewGroupPresenter.LLJLIL());
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:45:0x01d4  */
            @Override // X.InterfaceC601840NcJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.view.View r25, java.lang.String r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 668
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter$behavior$2$1.LIZLLL(android.view.View, java.lang.String):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ECShopLivePreviewPresenter) aLambdaS539S0200000_14.l1).LLJZ((StoreV3LiveRoomVO) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (ECShopHybridProductViewModel) ((ECShopRecommendDividerLinePresenter) aLambdaS539S0200000_14.l1).getQContext().asyncVmOfFragment(ECShopHybridProductViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (ECShopHybridProductViewModel) ((ShopSliceCommonCardPresenter) aLambdaS539S0200000_14.l1).getQContext().asyncVmOfFragment(ECShopHybridProductViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (ECShopHybridProductViewModel) ((ShopSlicedProductCardPresenterV2) aLambdaS539S0200000_14.l1).getQContext().asyncVmOfFragment(ECShopHybridProductViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeHorizontalScrollOffset((RecyclerView.State) aLambdaS539S0200000_14.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (BaseFollowStoreViewModel) new ViewModelProvider((Fragment) aLambdaS539S0200000_14.l0).get((Class) ((BaseFollowRefreshPresenter) aLambdaS539S0200000_14.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (BaseFollowStoreViewModel) new ViewModelProvider((Fragment) aLambdaS539S0200000_14.l0).get((Class) ((C0NJ4) aLambdaS539S0200000_14.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C0NLR c0nlr = (C0NLR) aLambdaS539S0200000_14.l1;
        c0nlr.getClass();
        C097G c097g = new C097G(c0nlr.getQContext().context(), ECShopEmptyPageType.SEARCH_RESULT, true);
        ExtensionsKt.gone(c097g);
        return c097g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Fragment fragmentLLJJL = ((ECTabKitMixEnginePresenter) aLambdaS539S0200000_14.l1).LLJJL((Fragment) aLambdaS539S0200000_14.l0);
        Intrinsics.checkNotNull(fragmentLLJJL, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.TabKitFragment");
        return (C603250Nea) new ViewModelProvider(fragmentLLJJL).get(C603250Nea.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (MixFrameViewModel) ((ECTabKitMixEnginePresenter) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(MixFrameViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (MixFrameViewModel) ((ECTabKitMixRefreshPresenter) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(MixFrameViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return Integer.valueOf(super/*androidx.recyclerview.widget.LinearLayoutManager*/.computeVerticalScrollOffset((RecyclerView.State) aLambdaS539S0200000_14.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        final SSRFetchCallbackDelegate sSRFetchCallbackDelegate = (SSRFetchCallbackDelegate) aLambdaS539S0200000_14.l1;
        final SSRModel sSRModel = (SSRModel) aLambdaS539S0200000_14.l0;
        CommonUtils.LIZ.postDelayed(new RunnableC409101bi(new Runnable() { // from class: X.0NgX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                sSRFetchCallbackDelegate.LIZIZ.put("t_tab_ssr_hydrate_start", Long.valueOf(System.currentTimeMillis()));
                sSRFetchCallbackDelegate.LIZ.onSSRHydrate(sSRModel);
            }
        }), 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((WindowAnchorCardPresenter) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ECWindowLinkageHeaderLivePresenter) aLambdaS539S0200000_14.l1).getClass();
        IECPlayerView iECPlayerViewM0 = ((ECWindowLinkageHeaderLivePresenter) aLambdaS539S0200000_14.l1).m0((WindowV3LiveRoomVO) aLambdaS539S0200000_14.l0);
        if (iECPlayerViewM0 != null) {
            return iECPlayerViewM0.getPlayerClient();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return Integer.valueOf(super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.getPosition((View) aLambdaS539S0200000_14.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((ECWindowGuessYouLickPCGPresenter) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((C608950Nnm) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((ECWindowNoEventProductGroupPresenter) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECLiveBoxView iECLiveBoxView = (IECLiveBoxView) ((ECLynxLiveView) aLambdaS539S0200000_14.l1).getView();
        if (iECLiveBoxView != null) {
            iECLiveBoxView.setMute(Intrinsics.areEqual((Boolean) aLambdaS539S0200000_14.l0, Boolean.TRUE));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((C608700NnN) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((C608450Nmy) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        View view = new View((Context) aLambdaS539S0200000_14.l0);
        view.setBackgroundColor(((WindowFollowCouponTagView) aLambdaS539S0200000_14.l1).a.LIZLLL);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((QContext) aLambdaS539S0200000_14.l1).activity().finish();
        ((Function0) aLambdaS539S0200000_14.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return (WindowTabExtViewModel) ((ECWindowProductExtModuleElementPresenter) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(WindowTabExtViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return C0NP6.LIZ(((ECWindowProductExtModuleElementPresenter) aLambdaS539S0200000_14.l1).getQContext(), (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        C0NB3 c0nb3 = (C0NB3) aLambdaS539S0200000_14.l1;
        ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistry = (ECLynxAnnieXBridgeRegistry) aLambdaS539S0200000_14.l0;
        AnnieXLynxView annieXLynxViewLIZ = c0nb3.LIZ();
        if (annieXLynxViewLIZ != null) {
            ECLynxAnnieXCompat.LJIL(annieXLynxViewLIZ, eCLynxAnnieXBridgeRegistry);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((ECWindowBubblePrompt) aLambdaS539S0200000_14.l1);
        Function0 function0 = (Function0) aLambdaS539S0200000_14.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Window window = ((OpenPanel) aLambdaS539S0200000_14.l1).getWindow();
        if (window != null) {
            window.setAttributes((WindowManager.LayoutParams) aLambdaS539S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        PromotionListEventActionImpl promotionListEventActionImpl;
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS539S0200000_14.l1).a;
        if (livePromotionCardArgs != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
            promotionListEventActionImpl.LIZLLL(((PromotionCardItem) aLambdaS539S0200000_14.l0).a.b, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        PromotionListEventActionImpl promotionListEventActionImpl;
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS539S0200000_14.l1).a;
        if (livePromotionCardArgs != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
            promotionListEventActionImpl.LIZ(((PromotionCardItem) aLambdaS539S0200000_14.l0).a.b, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ListItemGroupPresenter) aLambdaS539S0200000_14.l1).a.getContainerHandler().LIZIZ((ECUIPromotion) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((LivePromotionCardV2) aLambdaS539S0200000_14.l1).a.LJIIIZ.LJIIIIZZ((PromotionParams) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C622780OOb(context, ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).a, (LivePromotionCardArgsV2) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C622770OOa(context, ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).a, (LivePromotionCardArgsV2) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C622800OOd(context, ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).a, (LivePromotionCardArgsV2) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C622790OOc(context, ((PromotionCardInfoLineContainer) aLambdaS539S0200000_14.l1).a, (LivePromotionCardArgsV2) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((C0OOR) aLambdaS539S0200000_14.l1).a.getContainerHandler().LIZIZ((ECUIPromotionV2) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZIZ();
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS539S0200000_14.l1;
        callbackListLIZIZ.LJ(eCHybridNetworkTask.LIZ, (IOException) aLambdaS539S0200000_14.l0, eCHybridNetworkTask.LIZIZ, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((PrerenderDialogFragment) ((C0OWG) aLambdaS539S0200000_14.l0)).commitNow((FragmentManager) aLambdaS539S0200000_14.l1, "live_promotion_fragment");
        ((PrerenderDialogFragment) ((C0OWG) aLambdaS539S0200000_14.l0)).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        AuctionBidPriceAreaView auctionBidPriceAreaView = (AuctionBidPriceAreaView) aLambdaS539S0200000_14.l1;
        final ConstraintLayout constraintLayout = auctionBidPriceAreaView.d;
        final ConstraintLayout constraintLayout2 = auctionBidPriceAreaView.b;
        final AuctionBidPriceAreaView auctionBidPriceAreaView2 = (AuctionBidPriceAreaView) aLambdaS539S0200000_14.l1;
        final Context context = (Context) aLambdaS539S0200000_14.l0;
        return new C1FYV<ECAuctionInfo>(constraintLayout, constraintLayout2) { // from class: X.0OR3
            @Override // X.C1FYV
            public final boolean LIZIZ(ECAuctionInfo eCAuctionInfo, ECAuctionInfo eCAuctionInfo2) {
                ECAuctionInfo eCAuctionInfo3 = eCAuctionInfo;
                ECAuctionInfo eCAuctionInfo4 = eCAuctionInfo2;
                if (eCAuctionInfo3 != null && eCAuctionInfo4 != null && Intrinsics.areEqual(eCAuctionInfo3.getPriceLabel(), eCAuctionInfo4.getPriceLabel()) && Intrinsics.areEqual(eCAuctionInfo3.getCurrentUserInfo(), eCAuctionInfo4.getCurrentUserInfo())) {
                    return false;
                }
                return true;
            }

            @Override // X.C1FYV
            public final void LIZ(View view, Object obj) {
                Long lValueOf;
                String priceLabel;
                boolean z;
                String userName;
                ECUrlModel userPic;
                ECAuctionInfo eCAuctionInfo = (ECAuctionInfo) obj;
                Intrinsics.checkNotNullParameter(view, "view");
                ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ns__res_0x7f0a5c81);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14i_res_0x7f0ab68d);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14n_res_0x7f0ab692);
                if (eCDraweeView != null) {
                    eCDraweeView.setVisibility(8);
                }
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                if (eCAuctionInfo != null) {
                    lValueOf = Long.valueOf(eCAuctionInfo.getStatus());
                } else {
                    lValueOf = null;
                }
                String str = "";
                if (lValueOf != null && lValueOf.longValue() == 2) {
                    if (eCAuctionInfo.getCurrentUserInfo() == null) {
                        if (textView != null) {
                            String priceLabel2 = eCAuctionInfo.getPriceLabel();
                            if (priceLabel2 != null) {
                                str = priceLabel2;
                            }
                            textView.setText(str);
                        }
                        ECColorUtils.INSTANCE.getClass();
                        Integer numLIZIZ = ECColorUtils.LIZIZ("#80161823");
                        if (numLIZIZ != null) {
                            AuctionBidPriceAreaView auctionBidPriceAreaView3 = auctionBidPriceAreaView2;
                            int iIntValue = numLIZIZ.intValue();
                            auctionBidPriceAreaView3.getClass();
                            if (textView != null) {
                                textView.setTextColor(iIntValue);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ECAuctionCurrentUserInfo currentUserInfo = eCAuctionInfo.getCurrentUserInfo();
                    if (currentUserInfo != null && currentUserInfo.isSelf()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (textView2 != null) {
                            textView2.setVisibility(0);
                        }
                        if (textView != null) {
                            textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f11273b));
                        }
                        if (textView2 != null) {
                            textView2.setText(PluginResourcesKt.string(context, R.string.__res_0x7f11273a));
                        }
                        ECColorUtils.INSTANCE.getClass();
                        Integer numLIZIZ2 = ECColorUtils.LIZIZ("#57161823");
                        if (numLIZIZ2 == null) {
                            return;
                        }
                        AuctionBidPriceAreaView auctionBidPriceAreaView4 = auctionBidPriceAreaView2;
                        int iIntValue2 = numLIZIZ2.intValue();
                        auctionBidPriceAreaView4.getClass();
                        if (textView == null) {
                            return;
                        }
                        textView.setTextColor(iIntValue2);
                        return;
                    }
                    ECAuctionCurrentUserInfo currentUserInfo2 = eCAuctionInfo.getCurrentUserInfo();
                    if (currentUserInfo2 == null || currentUserInfo2.isSelf()) {
                        return;
                    }
                    ECAuctionCurrentUserInfo currentUserInfo3 = eCAuctionInfo.getCurrentUserInfo();
                    if (currentUserInfo3 != null && (userPic = currentUserInfo3.getUserPic()) != null && eCDraweeView != null) {
                        eCDraweeView.setVisibility(0);
                        eCDraweeView.getRoundingParams().setRoundAsCircle(true);
                        C1886380z4z.LJII.getClass();
                        ImageHelper.LIZIZ(eCDraweeView, userPic, C612440NtP.LIZIZ("auction_price_info_avatar"), null, null, null, null);
                    }
                    if (textView != null) {
                        Context context2 = context;
                        Object[] objArr = new Object[1];
                        ECAuctionCurrentUserInfo currentUserInfo4 = eCAuctionInfo.getCurrentUserInfo();
                        if (currentUserInfo4 != null && (userName = currentUserInfo4.getUserName()) != null) {
                            str = userName;
                        }
                        objArr[0] = str;
                        textView.setText(PluginResourcesKt.string(context2, R.string.__res_0x7f112737, objArr));
                    }
                    ECColorUtils.INSTANCE.getClass();
                    Integer numLIZIZ3 = ECColorUtils.LIZIZ("#57161823");
                    if (numLIZIZ3 == null) {
                        return;
                    }
                    AuctionBidPriceAreaView auctionBidPriceAreaView5 = auctionBidPriceAreaView2;
                    int iIntValue3 = numLIZIZ3.intValue();
                    auctionBidPriceAreaView5.getClass();
                    if (textView == null) {
                        return;
                    }
                    textView.setTextColor(iIntValue3);
                    return;
                }
                if (textView != null) {
                    if (eCAuctionInfo != null && (priceLabel = eCAuctionInfo.getPriceLabel()) != null) {
                        str = priceLabel;
                    }
                    textView.setText(str);
                }
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ4 = ECColorUtils.LIZIZ("#80161823");
                if (numLIZIZ4 == null) {
                    return;
                }
                AuctionBidPriceAreaView auctionBidPriceAreaView6 = auctionBidPriceAreaView2;
                int iIntValue4 = numLIZIZ4.intValue();
                auctionBidPriceAreaView6.getClass();
                if (textView == null) {
                    return;
                }
                textView.setTextColor(iIntValue4);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS539S0200000_14.l1;
        TransmitHandler transmitHandler = eCMallFeed.LJIIZILJ;
        final C586060Mrx c586060Mrx = (C586060Mrx) aLambdaS539S0200000_14.l0;
        AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0Mrz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper = eCMallFeed.LJLJLLL;
                if (eCHybridRecyclerViewPreBindHelper != null) {
                    Integer numLIZ = c586060Mrx.LIZ();
                    eCHybridRecyclerViewPreBindHelper.LIZJ(c586060Mrx.LIZIZ(), numLIZ, c586060Mrx.LIZLLL(), c586060Mrx.LIZJ(), true);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        SimpleSmoothScroller simpleSmoothScroller = new SimpleSmoothScroller(((ECMallFeed) aLambdaS539S0200000_14.l1).LJJJJIZL());
        simpleSmoothScroller.setTargetPosition(0);
        ((VirtualLayoutManager) aLambdaS539S0200000_14.l0).startSmoothScroll(simpleSmoothScroller);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C5643021u.LIZIZ(new ALambdaS539S0200000_14((ECMallFeed) aLambdaS539S0200000_14.l1, (VirtualLayoutManager) aLambdaS539S0200000_14.l0, 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((Function0) aLambdaS539S0200000_14.l1).invoke();
        ((Function0) aLambdaS539S0200000_14.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C0N3M.LIZJ(new ALambdaS539S0200000_14((Function0) aLambdaS539S0200000_14.l1, (Function0<Unit>) aLambdaS539S0200000_14.l0, (Function0<Unit>) 53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS539S0200000_14.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ((ECMallFeedComponent) aLambdaS539S0200000_14.l1).LJIILJJIL();
            ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS539S0200000_14.l1;
            if (!eCMallFeedComponent.C) {
                eCMallFeedComponent.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS539S0200000_14.l1).V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.s7((Map) aLambdaS539S0200000_14.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ECMallFeed) aLambdaS539S0200000_14.l0).LJJJ();
        CommonUtilKt.postFrameCallbackCompat(new ALambdaS845S0100000_14((ECMallFragment) aLambdaS539S0200000_14.l1, 264));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS539S0200000_14.l1).V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.s7((Map) aLambdaS539S0200000_14.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((FeedBackWidget) aLambdaS539S0200000_14.l1).LIZIZ();
        C591650N2i.LIZLLL(((FeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C591650N2i.LIZJ(((FeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "close", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C591650N2i.LIZJ(((FeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "more", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((NegFeedBackWidget) aLambdaS539S0200000_14.l1).LIZ();
        C591650N2i.LIZLLL(((NegFeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C591650N2i.LIZJ(((NegFeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "close", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C591650N2i.LIZJ(((NegFeedBackWidget) aLambdaS539S0200000_14.l1).LIZ, (FeedbackData) aLambdaS539S0200000_14.l0, "more", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        return Integer.valueOf(C585240Mqd.LIZIZ((ECNAMallCardExtra) aLambdaS539S0200000_14.l0, Priority.IMMEDIATE, (C587350Mu2) aLambdaS539S0200000_14.l1, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        QContext qContext = ((AbsShopGroupPresenter) aLambdaS539S0200000_14.l1).getQContext();
        Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(fragment);
        return (ECStoreViewModel) qContext.vmOfFragment(ECStoreViewModel.class, fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS539S0200000_14 aLambdaS539S0200000_14) throws JSONException {
        ((C0NXS) aLambdaS539S0200000_14.l1).S0();
        C0NXS c0nxs = (C0NXS) aLambdaS539S0200000_14.l1;
        C599670NXe c599670NXe = (C599670NXe) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(c599670NXe);
        c0nxs.Y0(c599670NXe);
        ((C0NXS) aLambdaS539S0200000_14.l1).U0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS539S0200000_14 aLambdaS539S0200000_14) throws NumberFormatException {
        IECPlayerView iECPlayerViewS0 = ((ECShopHeaderLivePresenter) aLambdaS539S0200000_14.l1).S0((StoreV3LiveRoomVO) aLambdaS539S0200000_14.l0);
        if (iECPlayerViewS0 != null) {
            return iECPlayerViewS0.getPlayerClient();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECPlayerView iECPlayerViewLLL = ((ECShopLivePreviewPresenter) aLambdaS539S0200000_14.l1).LLL((StoreV3LiveRoomVO) aLambdaS539S0200000_14.l0);
        if (iECPlayerViewLLL != null) {
            return iECPlayerViewLLL.getPlayerClient();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        QContext qContext = ((ECShopPreviewBottomInfoPresenter) aLambdaS539S0200000_14.l1).getQContext();
        Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(fragment);
        return (ECStoreViewModel) qContext.vmOfFragment(ECStoreViewModel.class, fragment);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((ViewOnClickListenerC600370NZw) aLambdaS539S0200000_14.l1);
        Function0 function0 = (Function0) aLambdaS539S0200000_14.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECStoreHybridTabPresenter eCStoreHybridTabPresenter = (ECStoreHybridTabPresenter) aLambdaS539S0200000_14.l1;
        LazyStatusView lazyStatusView = (LazyStatusView) aLambdaS539S0200000_14.l0;
        eCStoreHybridTabPresenter.getClass();
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(eCStoreHybridTabPresenter.getQContext().context(), true)), R.layout.__res_0x7f0d34bf, lazyStatusView, false, 4, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u), new ACListenerS51S0100000_14(eCStoreHybridTabPresenter, 24));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ShopSliceCommonCardPresenter shopSliceCommonCardPresenter = (ShopSliceCommonCardPresenter) aLambdaS539S0200000_14.l1;
        final ECStoreViewModel eCStoreViewModel = shopSliceCommonCardPresenter.b;
        QContext qContext = shopSliceCommonCardPresenter.getQContext();
        final FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        Context context = null;
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            Context context2 = qContext.context();
            if (context2 instanceof FragmentActivity) {
                context = context2;
            }
            fragmentActivityFindFragmentActivity = (FragmentActivity) context;
        }
        final Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        final ShopSliceCommonCardPresenter shopSliceCommonCardPresenter2 = (ShopSliceCommonCardPresenter) aLambdaS539S0200000_14.l1;
        return new C601730Nc8(eCStoreViewModel, fragmentActivityFindFragmentActivity) { // from class: X.0Ngt
            /* JADX WARN: Removed duplicated region for block: B:123:0x0238  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x02ab  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x02c7  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x02cf  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x02d5  */
            /* JADX WARN: Removed duplicated region for block: B:155:0x02dc  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x02f2  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x02fa  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x034a  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x034d  */
            /* JADX WARN: Removed duplicated region for block: B:174:0x0350  */
            /* JADX WARN: Removed duplicated region for block: B:175:0x0353  */
            /* JADX WARN: Removed duplicated region for block: B:176:0x0356  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x0359  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x035c  */
            /* JADX WARN: Removed duplicated region for block: B:179:0x035f  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:210:0x03e0  */
            /* JADX WARN: Removed duplicated region for block: B:212:0x03e4  */
            /* JADX WARN: Removed duplicated region for block: B:220:0x03f8  */
            /* JADX WARN: Removed duplicated region for block: B:222:0x03fc  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
            /* JADX WARN: Removed duplicated region for block: B:230:0x0410  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x0418  */
            /* JADX WARN: Removed duplicated region for block: B:241:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:284:0x052f  */
            /* JADX WARN: Removed duplicated region for block: B:285:0x0532  */
            /* JADX WARN: Removed duplicated region for block: B:286:0x0535  */
            /* JADX WARN: Removed duplicated region for block: B:287:0x0538  */
            /* JADX WARN: Removed duplicated region for block: B:288:0x053b  */
            /* JADX WARN: Removed duplicated region for block: B:289:0x053e  */
            /* JADX WARN: Removed duplicated region for block: B:290:0x0541  */
            /* JADX WARN: Removed duplicated region for block: B:291:0x0544  */
            /* JADX WARN: Removed duplicated region for block: B:292:0x0547  */
            /* JADX WARN: Removed duplicated region for block: B:293:0x054a  */
            /* JADX WARN: Removed duplicated region for block: B:302:0x0571  */
            /* JADX WARN: Removed duplicated region for block: B:305:0x0584  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x011e  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0128  */
            @Override // X.C601730Nc8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.bytedance.android.ecom.arch.slice.action.IAction r31, android.view.View r32) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1414
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C604680Ngt.LIZ(com.bytedance.android.ecom.arch.slice.action.IAction, android.view.View):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int i = 0;
        int i2 = 0;
        do {
            SlcTemplateViewInfo slcTemplateViewInfoLIZ = ((C597900NQj) aLambdaS539S0200000_14.l0).LIZ(SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK);
            if (slcTemplateViewInfoLIZ != null) {
                ((StorePreloadLifecycle) aLambdaS539S0200000_14.l1).LIZIZ.add(slcTemplateViewInfoLIZ);
            }
            i2++;
        } while (i2 < 10);
        do {
            SlcTemplateViewInfo slcTemplateViewInfoLIZIZ = ((C597900NQj) aLambdaS539S0200000_14.l0).LIZIZ(SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK);
            if (slcTemplateViewInfoLIZIZ != null) {
                ((StorePreloadLifecycle) aLambdaS539S0200000_14.l1).LIZ.add(slcTemplateViewInfoLIZIZ);
            }
            i++;
        } while (i < 8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Long l;
        for (InterfaceC604450NgW interfaceC604450NgW : (List) aLambdaS539S0200000_14.l1) {
            if (interfaceC604450NgW != null) {
                interfaceC604450NgW.release();
            }
        }
        IECTabKitDebugService.Companion.getClass();
        IECTabKitDebugService iECTabKitDebugServiceLIZ = C604440NgV.LIZ();
        if (iECTabKitDebugServiceLIZ != null) {
            C603250Nea c603250Nea = (C603250Nea) aLambdaS539S0200000_14.l0;
            if (c603250Nea != null) {
                l = c603250Nea.E;
            } else {
                l = null;
            }
            iECTabKitDebugServiceLIZ.clearLogBox(l);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((SSRFetchCallbackDelegate) aLambdaS539S0200000_14.l1).LIZIZ.put("t_tab_ssr_render_start", Long.valueOf(System.currentTimeMillis()));
        ((SSRFetchCallbackDelegate) aLambdaS539S0200000_14.l1).LIZ.onSSRRender((SSRModel) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ECStoreViewModel) aLambdaS539S0200000_14.l1).l.setValue(LoadStatus.InitializeError);
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(((ECStoreViewModel) aLambdaS539S0200000_14.l1).f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJI((Throwable) aLambdaS539S0200000_14.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C0NOU c0nou = (C0NOU) aLambdaS539S0200000_14.l1;
        QUIManager qUIManager = c0nou.s;
        Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0nou.itemView, R.id.hb_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        WindowExtensionLynxModule windowExtensionLynxModule = new WindowExtensionLynxModule(fragment, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ((C0NOU) aLambdaS539S0200000_14.l1).o2());
        Context contextRequireContext = ((Fragment) aLambdaS539S0200000_14.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0NMK.LIZ(qUIManager, windowExtensionLynxModule, contextRequireContext, (Fragment) aLambdaS539S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(((ECWindowRootPresenter) aLambdaS539S0200000_14.l1).getQContext().context(), true)), R.layout.__res_0x7f0d349a, (WindowLazyStatusView) aLambdaS539S0200000_14.l0, false, 4, null);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.g5q);
        ((ECWindowRootPresenter) aLambdaS539S0200000_14.l1).getClass();
        imageView.setImageResource(R.drawable.__res_0x7f081ad8);
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((C606480Njn) aLambdaS539S0200000_14.l1).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(context, true), R.layout.__res_0x7f0d0f2c, null, false);
        C321390Cc2.LIZIZ(viewInflate, null, null, new ALambdaS487S0200000_14((C606480Njn) aLambdaS539S0200000_14.l1, (WindowLazyStatusView) aLambdaS539S0200000_14.l0, 84));
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ((ECWindowViewModel) aLambdaS539S0200000_14.l1).doEventAction("ec_window_first_tab", TuplesKt.to("count", String.valueOf(((WindowTabInfoProvider) aLambdaS539S0200000_14.l0).cardCount())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZ;
        C608740NnR c608740NnR;
        WindowCouponTagPopEvent windowCouponTagPopEvent = new WindowCouponTagPopEvent("coupon_popup_click");
        C504530Jjk<C608740NnR> fansCouponSceneParam = ((WindowFollowCouponTagView) ((View) aLambdaS539S0200000_14.l0)).getFansCouponSceneParam();
        if (fansCouponSceneParam != null && (c608740NnR = fansCouponSceneParam.LIZIZ) != null) {
            strLIZ = c608740NnR.LIZ();
        } else {
            strLIZ = null;
        }
        windowCouponTagPopEvent.setCouponId(strLIZ);
        windowCouponTagPopEvent.with(((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().f7344O);
        windowCouponTagPopEvent.post(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZ;
        C608740NnR c608740NnR;
        WindowCouponTagPopEvent windowCouponTagPopEvent = new WindowCouponTagPopEvent("coupon_popup_show");
        C504530Jjk<C608740NnR> fansCouponSceneParam = ((WindowFollowCouponTagView) ((View) aLambdaS539S0200000_14.l0)).getFansCouponSceneParam();
        if (fansCouponSceneParam != null && (c608740NnR = fansCouponSceneParam.LIZIZ) != null) {
            strLIZ = c608740NnR.LIZ();
        } else {
            strLIZ = null;
        }
        windowCouponTagPopEvent.setCouponId(strLIZ);
        windowCouponTagPopEvent.with(((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().f7344O);
        windowCouponTagPopEvent.post(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECWindowProductCardTagInfoElementPresenter eCWindowProductCardTagInfoElementPresenter = (ECWindowProductCardTagInfoElementPresenter) aLambdaS539S0200000_14.l1;
        int i = ((C613840Nvf) aLambdaS539S0200000_14.l0).LIZJ;
        Context contextRequireContext = eCWindowProductCardTagInfoElementPresenter.getFragment().requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewInflate = LayoutInflater.from(PluginResourcesKt.pluginContext(contextRequireContext, true)).inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView");
        return (ECDraweeView) viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECWindowProductCardTagInfoElementPresenter eCWindowProductCardTagInfoElementPresenter = (ECWindowProductCardTagInfoElementPresenter) aLambdaS539S0200000_14.l1;
        int i = ((C613840Nvf) aLambdaS539S0200000_14.l0).LIZJ;
        Context contextRequireContext = eCWindowProductCardTagInfoElementPresenter.getFragment().requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewInflate = LayoutInflater.from(PluginResourcesKt.pluginContext(contextRequireContext, true)).inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZ;
        C608740NnR c608740NnR;
        WindowCouponTagPopEvent windowCouponTagPopEvent = new WindowCouponTagPopEvent("coupon_popup_click");
        C504530Jjk<C608740NnR> fansCouponSceneParam = ((WindowFollowCouponTagView) ((View) aLambdaS539S0200000_14.l0)).getFansCouponSceneParam();
        if (fansCouponSceneParam != null && (c608740NnR = fansCouponSceneParam.LIZIZ) != null) {
            strLIZ = c608740NnR.LIZ();
        } else {
            strLIZ = null;
        }
        windowCouponTagPopEvent.setCouponId(strLIZ);
        windowCouponTagPopEvent.with(((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().f7344O);
        windowCouponTagPopEvent.post(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZ;
        C608740NnR c608740NnR;
        WindowCouponTagPopEvent windowCouponTagPopEvent = new WindowCouponTagPopEvent("coupon_popup_show");
        C504530Jjk<C608740NnR> fansCouponSceneParam = ((WindowFollowCouponTagView) ((View) aLambdaS539S0200000_14.l0)).getFansCouponSceneParam();
        if (fansCouponSceneParam != null && (c608740NnR = fansCouponSceneParam.LIZIZ) != null) {
            strLIZ = c608740NnR.LIZ();
        } else {
            strLIZ = null;
        }
        windowCouponTagPopEvent.setCouponId(strLIZ);
        windowCouponTagPopEvent.with(((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().f7344O);
        windowCouponTagPopEvent.post(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        TextView textView = new TextView((Context) aLambdaS539S0200000_14.l0);
        WindowFollowCouponTagView windowFollowCouponTagView = (WindowFollowCouponTagView) aLambdaS539S0200000_14.l1;
        textView.setGravity(16);
        textView.setBackgroundColor(windowFollowCouponTagView.a.LIZLLL);
        textView.setTextSize(1, windowFollowCouponTagView.a.LIZJ);
        textView.setTextColor(-112278);
        textView.setId(WindowFollowCouponTagView.p);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView$couponActionDescView$2.invoke()");
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        TextView textView = new TextView((Context) aLambdaS539S0200000_14.l0);
        WindowFollowCouponTagView windowFollowCouponTagView = (WindowFollowCouponTagView) aLambdaS539S0200000_14.l1;
        textView.setGravity(16);
        textView.setBackgroundColor(windowFollowCouponTagView.a.LIZLLL);
        textView.setTextSize(1, windowFollowCouponTagView.a.LIZJ);
        textView.setTextColor(-112278);
        textView.setId(WindowFollowCouponTagView.o);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView$couponDescTagView$2.invoke()");
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (!Intrinsics.areEqual((C585330Mqm) aLambdaS539S0200000_14.l0, ((MCTFrameLayerViewComponent) aLambdaS539S0200000_14.l1).h)) {
            MCTFrameLayerViewComponent mCTFrameLayerViewComponent = (MCTFrameLayerViewComponent) aLambdaS539S0200000_14.l1;
            C585330Mqm c585330Mqm = (C585330Mqm) aLambdaS539S0200000_14.l0;
            mCTFrameLayerViewComponent.h = c585330Mqm;
            Iterator<C0N66> it = mCTFrameLayerViewComponent.i.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c585330Mqm);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        MallCategoryTabLayout.ViewHolder viewHolder;
        int iFindFirstCompletelyVisibleItemPosition = ((MallCategoryTabLayout.TabLayoutManager) aLambdaS539S0200000_14.l0).findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = ((MallCategoryTabLayout.TabLayoutManager) aLambdaS539S0200000_14.l0).findLastCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((MallCategoryTabLayout) aLambdaS539S0200000_14.l1).getRecyclerView().findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof MallCategoryTabLayout.ViewHolder) && (viewHolder = (MallCategoryTabLayout.ViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                    viewHolder.j2();
                }
                if (iFindFirstCompletelyVisibleItemPosition == iFindLastCompletelyVisibleItemPosition) {
                    break;
                }
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        BDXWebViewPreloadTask bDXWebViewPreloadTask = (BDXWebViewPreloadTask) aLambdaS539S0200000_14.l1;
        Context context = (Context) aLambdaS539S0200000_14.l0;
        bDXWebViewPreloadTask.getClass();
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(IWebKitService.class);
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
        if (iWebPreCreateService != null) {
            iWebPreCreateService.submitPreCreateWebView(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECUIPromotionV2 eCUIPromotionV2;
        InstantBargainSuccess bargainSuccess;
        C0OP6 c0op6 = ((PromotionParams) aLambdaS539S0200000_14.l0).a;
        PromotionBargainPrice price = null;
        if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null) {
            C0OV0 c0ov0 = ((ContentView) aLambdaS539S0200000_14.l1).c;
            if (c0ov0 != null && (bargainSuccess = c0ov0.LIZIZ.getBargainSuccess()) != null) {
                price = bargainSuccess.getPrice();
            }
            eCUIPromotionV2.setBargainPrice(price);
        }
        ILivePromotionCard iLivePromotionCard = ((ContentView) aLambdaS539S0200000_14.l1).d;
        if (iLivePromotionCard != null) {
            iLivePromotionCard.LLLIL((PromotionParams) aLambdaS539S0200000_14.l0, UpdateType.ROLL_PRICE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS539S0200000_14.l0;
        if (eCUIPromotion.reservationInfo != null) {
            ListItemButtonModule listItemButtonModule = (ListItemButtonModule) aLambdaS539S0200000_14.l1;
            listItemButtonModule.LJI(false, false);
            listItemButtonModule.e.setText(eCUIPromotion.reservationInfo.buttonLabel.get("transparent"));
            listItemButtonModule.d.setImageResource(R.drawable.__res_0x7f081a83);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridNetworkTask.ChunkObserver chunkObserver = (ECHybridNetworkTask.ChunkObserver) aLambdaS539S0200000_14.l1;
        ECHybridNetworkTask.CallbackList callbackList = chunkObserver.LIZLLL;
        String str = chunkObserver.LIZ;
        Throwable th = (Throwable) aLambdaS539S0200000_14.l0;
        if (th == null) {
            th = new Throwable("ChunkObserver#onFailed()");
        }
        ECHybridNetworkTask.ChunkObserver chunkObserver2 = (ECHybridNetworkTask.ChunkObserver) aLambdaS539S0200000_14.l1;
        callbackList.LJ(str, th, chunkObserver2.LIZIZ, chunkObserver2.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final PromotionListEventActionImpl promotionListEventActionImpl;
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS539S0200000_14.l1).a;
        if (livePromotionCardArgs != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
            final PromotionParams promotionParams = ((PromotionCardItem) aLambdaS539S0200000_14.l0).a.b;
            Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
            AsyncTaskKt.asyncEventWithoutLibra("ECAskExplainEntranceEvent", new Runnable() { // from class: X.0OJh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String buttonStatus;
                    PromotionParams promotionParams2 = promotionParams;
                    C0OP6 c0op6 = promotionParams2.a;
                    PromotionListEventActionImpl promotionListEventActionImpl2 = promotionListEventActionImpl;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_explain_apply_entrance_show", promotionParams2);
                    ECUIAskExplainInfo askExplainInfo = c0op6.getAskExplainInfo();
                    if (askExplainInfo != null) {
                        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
                        buttonStatus = askExplainInfo.getButtonStatus((ECUIPromotion) c0op6);
                    } else {
                        buttonStatus = null;
                    }
                    c622230OLy.LIZJ("button_status", buttonStatus);
                    promotionListEventActionImpl2.LJIIJ(c622230OLy, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Disposable disposableSubscribe;
        EntryController entryController = (EntryController) aLambdaS539S0200000_14.l1;
        Observable<Boolean> observableObserveCurrentUserLogin = ECUserService.INSTANCE.observeCurrentUserLogin();
        if (observableObserveCurrentUserLogin != null) {
            disposableSubscribe = observableObserveCurrentUserLogin.subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS500S0200000_27((EntryController) aLambdaS539S0200000_14.l1, (EntryController) aLambdaS539S0200000_14.l0, (Map<String, String>) 3), 2));
        } else {
            disposableSubscribe = null;
        }
        entryController.LLIILZL(disposableSubscribe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((AuctionV2CardPresenter) aLambdaS539S0200000_14.l1).U((ECAuctionInfo) aLambdaS539S0200000_14.l0)) {
            ((AuctionV2CardPresenter) aLambdaS539S0200000_14.l1).X((ECAuctionInfo) aLambdaS539S0200000_14.l0);
            ((AuctionV2CardPresenter) aLambdaS539S0200000_14.l1).W((ECAuctionInfo) aLambdaS539S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((ECMallFeedSplitRenderConfig) ECMallFeedSplitRenderHelper.LIZ.getValue()).getSecondaryDataPostImmediately()) {
            AsyncStackHandler.postAtFrontOfQueue(((ECMallFeed) aLambdaS539S0200000_14.l1).LJIIZILJ, (Runnable) aLambdaS539S0200000_14.l0);
        } else {
            ((ECMallFeed) aLambdaS539S0200000_14.l1).LJIIZILJ.post((Runnable) aLambdaS539S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        List<ECNAMallCardExtra> list = (List) aLambdaS539S0200000_14.l0;
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS539S0200000_14.l1;
        for (ECNAMallCardExtra eCNAMallCardExtra : list) {
            DataEngineWrapper dataEngineWrapper = eCMallFeed.LIZLLL;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJJIJLIJ(eCNAMallCardExtra);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZIZ();
        String str = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZ;
        Throwable th = (Throwable) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(th);
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS539S0200000_14.l1;
        callbackListLIZIZ.LJ(str, th, eCHybridNetworkTask.LIZIZ, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        List<ECNAMallCardExtra> list = (List) aLambdaS539S0200000_14.l0;
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS539S0200000_14.l1;
        for (ECNAMallCardExtra eCNAMallCardExtra : list) {
            DataEngineWrapper dataEngineWrapper = eCMallFragment.b1;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJJIJLIJ(eCNAMallCardExtra);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZIZ();
        String str = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZ;
        Throwable th = (Throwable) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(th);
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS539S0200000_14.l1;
        callbackListLIZIZ.LJ(str, th, eCHybridNetworkTask.LIZIZ, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        BaseViewHolder baseViewHolder = ((FeedBackWidget) aLambdaS539S0200000_14.l1).LIZ;
        FeedbackData feedbackData = (FeedbackData) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        ToolsKt.LJIJJLI(baseViewHolder, "click_ecom_similar", "c9582.d1455", C591650N2i.LIZIZ(baseViewHolder, feedbackData), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECMallFlexibleNativeCard eCMallFlexibleNativeCard = (ECMallFlexibleNativeCard) aLambdaS539S0200000_14.l1;
        BaseComponent baseComponentLIZ = LayoutFactory.LIZ(eCMallFlexibleNativeCard.p, (LayoutItem) aLambdaS539S0200000_14.l0, eCMallFlexibleNativeCard.r);
        if (baseComponentLIZ != null) {
            ECMallFlexibleNativeCard eCMallFlexibleNativeCard2 = (ECMallFlexibleNativeCard) aLambdaS539S0200000_14.l1;
            eCMallFlexibleNativeCard2.s = baseComponentLIZ;
            eCMallFlexibleNativeCard2.o2(baseComponentLIZ);
            eCMallFlexibleNativeCard2.v = true;
            if (eCMallFlexibleNativeCard2.w) {
                eCMallFlexibleNativeCard2.m2();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridNetworkTask.CallbackList callbackListLIZIZ = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZIZ();
        String str = ((ECHybridNetworkTask) aLambdaS539S0200000_14.l1).LIZ;
        Throwable th = (Throwable) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(th);
        ECHybridNetworkTask eCHybridNetworkTask = (ECHybridNetworkTask) aLambdaS539S0200000_14.l1;
        callbackListLIZIZ.LJ(str, th, eCHybridNetworkTask.LIZIZ, eCHybridNetworkTask.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Object obj;
        Map<String, Object> params = ((ECJs2NativeEvent) aLambdaS539S0200000_14.l0).getParams();
        Object obj2 = null;
        if (params != null) {
            obj = params.get("show");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
            ((C0N5J) aLambdaS539S0200000_14.l1).e.playAnimation();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ToolVO searchCart;
        List<ToolVO> list = (List) ((Ref.ObjectRef) aLambdaS539S0200000_14.l0).element;
        if (list != null) {
            ToolAreaComponent toolAreaComponent = (ToolAreaComponent) aLambdaS539S0200000_14.l1;
            ToolListAdapter toolListAdapter = toolAreaComponent.LJFF;
            HeaderCardData headerCardData = (HeaderCardData) toolAreaComponent.LIZJ;
            if (headerCardData != null) {
                searchCart = headerCardData.getSearchCart();
            } else {
                searchCart = null;
            }
            toolListAdapter.LLLLL(list, searchCart);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = ((C590830Mze) aLambdaS539S0200000_14.l0).c;
        String name = ((ToolVO) aLambdaS539S0200000_14.l1).getName();
        if (name == null) {
            name = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.event.mallClickToolItem", str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tool_name", name)), false, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        PreCreateLynxViewTask preCreateLynxViewTask = (PreCreateLynxViewTask) aLambdaS539S0200000_14.l1;
        List<C0NAV> list = preCreateLynxViewTask.LJ;
        KitViewCacheService kitViewCacheService = (KitViewCacheService) aLambdaS539S0200000_14.l0;
        for (C0NAV c0nav : list) {
            ECKitViewCacheParams eCKitViewCacheParamsLIZLLL = preCreateLynxViewTask.LIZLLL(c0nav.LIZIZ, c0nav.LIZ);
            if (eCKitViewCacheParamsLIZLLL != null) {
                preCreateLynxViewTask.LJ(eCKitViewCacheParamsLIZLLL, kitViewCacheService);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final PreCreateLynxViewTask preCreateLynxViewTask = (PreCreateLynxViewTask) aLambdaS539S0200000_14.l1;
        if (preCreateLynxViewTask.LJFF) {
            TransmitHandler transmitHandler = C501530Jeu.LIZ;
            C501530Jeu.LIZIZ(new ALambdaS539S0200000_14(preCreateLynxViewTask, (KitViewCacheService) aLambdaS539S0200000_14.l0, 78));
        } else {
            List<C0NAV> list = preCreateLynxViewTask.LJ;
            final KitViewCacheService kitViewCacheService = (KitViewCacheService) aLambdaS539S0200000_14.l0;
            for (final C0NAV c0nav : list) {
                preCreateLynxViewTask.LIZLLL.LJI.submit(new Runnable() { // from class: X.0NAa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreCreateLynxViewTask preCreateLynxViewTask2 = preCreateLynxViewTask;
                        C0NAV c0nav2 = c0nav;
                        ECKitViewCacheParams eCKitViewCacheParamsLIZLLL = preCreateLynxViewTask2.LIZLLL(c0nav2.LIZIZ, c0nav2.LIZ);
                        if (eCKitViewCacheParamsLIZLLL != null) {
                            preCreateLynxViewTask.LJ(eCKitViewCacheParamsLIZLLL, kitViewCacheService);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        List list = (List) aLambdaS539S0200000_14.l0;
        HybridFetchDefault hybridFetchDefault = (HybridFetchDefault) aLambdaS539S0200000_14.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hybridFetchDefault.LJIILIIL().LIZ((String) it.next(), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final C0NAN c0nan = (C0NAN) aLambdaS539S0200000_14.l1;
        if (c0nan.LJFF) {
            TransmitHandler transmitHandler = C501530Jeu.LIZ;
            C501530Jeu.LIZIZ(new ALambdaS539S0200000_14(c0nan, (Context) aLambdaS539S0200000_14.l0, 80));
        } else {
            ExecutorService executorService = c0nan.LIZLLL.LJI;
            final Context context = (Context) aLambdaS539S0200000_14.l0;
            executorService.submit(new Runnable() { // from class: X.0NAO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0NAN c0nan2 = c0nan;
                    List<C0NAV> list = c0nan2.LJ;
                    Context context2 = context;
                    for (C0NAV c0nav : list) {
                        Lazy lazy = ECLynxAnnieXService.LIZ;
                        Pair pairLJII = ECLynxAnnieXService.LJII(c0nan2.LIZLLL(c0nav.LIZIZ, context2, c0nav.LIZ));
                        if (pairLJII != null) {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C0NB9 c0nb9 = c0nan2.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start save lynx view cache, itemType=");
                            sb.append(c0nav.LIZIZ);
                            ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
                            ECLynxAnnieXService.LJIIIIZZ(context2, c0nan2.LIZLLL.LIZIZ, pairLJII);
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECStoreDataFutureManager eCStoreDataFutureManager = (ECStoreDataFutureManager) aLambdaS539S0200000_14.l1;
        Object obj = eCStoreDataFutureManager.LIZLLL;
        ECStoreParam eCStoreParam = (ECStoreParam) aLambdaS539S0200000_14.l0;
        synchronized (obj) {
            FutureObserver<ECShopHeadInfoBlock> futureObserver = eCStoreDataFutureManager.LIZJ;
            if (futureObserver != null) {
                eCStoreDataFutureManager.LIZ.LIZIZ(eCStoreParam, 0, "/sws/home/info/").subscribeOn(Schedulers.io()).subscribe(futureObserver);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECStoreDataFutureManager eCStoreDataFutureManager = (ECStoreDataFutureManager) aLambdaS539S0200000_14.l1;
        Object obj = eCStoreDataFutureManager.LJI;
        ECStoreParam eCStoreParam = (ECStoreParam) aLambdaS539S0200000_14.l0;
        synchronized (obj) {
            FutureObserver<ECStoreHomeTabResponseTabkit> futureObserver = eCStoreDataFutureManager.LJFF;
            if (futureObserver != null) {
                eCStoreDataFutureManager.LIZ.LIZ(eCStoreParam, 0, "/shop/bff/tab/").subscribeOn(Schedulers.io()).subscribe(futureObserver);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((Fragment) aLambdaS539S0200000_14.l0) == null) {
            return (ECStoreViewModel) ECQuickUtilKt.vmOfActivitySafe(((ECShopFloatCartEntryPresenterV2) aLambdaS539S0200000_14.l1).getQContext(), ECStoreViewModel.class);
        }
        return (ECStoreViewModel) ((ECShopFloatCartEntryPresenterV2) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(ECStoreViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((Fragment) aLambdaS539S0200000_14.l0) == null) {
            return (ECStoreViewModel) ECQuickUtilKt.vmOfActivitySafe(((ECShopFloatLiveIndicatorPresenter) aLambdaS539S0200000_14.l1).getQContext(), ECStoreViewModel.class);
        }
        return (ECStoreViewModel) ((ECShopFloatLiveIndicatorPresenter) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(ECStoreViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((Fragment) aLambdaS539S0200000_14.l0) == null) {
            return (ECStoreViewModel) ECQuickUtilKt.vmOfActivitySafe(((ECStoreFloatGoTopPresenterV2) aLambdaS539S0200000_14.l1).getQContext(), ECStoreViewModel.class);
        }
        return (ECStoreViewModel) ((ECStoreFloatGoTopPresenterV2) aLambdaS539S0200000_14.l1).getQContext().vmOfFragment(ECStoreViewModel.class, (Fragment) aLambdaS539S0200000_14.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (!((ECHybridRecyclerView) aLambdaS539S0200000_14.l1).LJJJLL((BaseViewHolder) ((RecyclerView.ViewHolder) aLambdaS539S0200000_14.l0))) {
            ECHybridRecyclerView eCHybridRecyclerView = (ECHybridRecyclerView) aLambdaS539S0200000_14.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add card to waitingTriggerShowChildren, cardIndex = ");
            sb.append(((RecyclerView.ViewHolder) aLambdaS539S0200000_14.l0).getAdapterPosition());
            StringBuilderCache.release(sb);
            eCHybridRecyclerView.getClass();
            Set<View> set = ((ECHybridRecyclerView) aLambdaS539S0200000_14.l1).I;
            View itemView = ((RecyclerView.ViewHolder) aLambdaS539S0200000_14.l0).itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            set.add(itemView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Fragment fragment = (Fragment) aLambdaS539S0200000_14.l0;
        final ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2 = (ShopSlicedProductCardPresenterV2) aLambdaS539S0200000_14.l1;
        linkedHashMap.put(SliceActionType.PRODUCT_ADD_CART, new AddProductActionHandler(new InterfaceC605490NiC() { // from class: com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2$productActionHandler$2$actionHandlerMap$1$1
            @Override // X.InterfaceC605490NiC
            public final Function1<Integer, Unit> LIZIZ() {
                return new ALambdaS898S0100000_14(shopSlicedProductCardPresenterV2, 324);
            }

            @Override // X.InterfaceC605490NiC
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return new ALambdaS1001S0100000_14(shopSlicedProductCardPresenterV2, 11);
            }

            @Override // X.InterfaceC605490NiC
            public final String LIZ() {
                ECStoreParam eCStoreParam;
                StoreAccountParam storeAccountParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) != null && (storeAccountParam = eCStoreParam.getStoreAccountParam()) != null) {
                    return storeAccountParam.getSecUserId();
                }
                return null;
            }

            @Override // X.InterfaceC605490NiC
            public final String LIZJ() {
                ECStoreParam eCStoreParam;
                StoreAccountParam storeAccountParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) != null && (storeAccountParam = eCStoreParam.getStoreAccountParam()) != null) {
                    return storeAccountParam.getUserId();
                }
                return null;
            }

            @Override // X.InterfaceC605490NiC
            public final boolean isClickable() {
                ECStoreParam eCStoreParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                boolean z = false;
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) != null && eCStoreParam.isPreview()) {
                    z = true;
                }
                return !z;
            }

            @Override // X.InterfaceC605490NiC
            public final String LJI() {
                String storeSourcePage;
                String storeSourceMethod;
                String storeGroupType;
                String enterFrom;
                String tempId;
                String materialId;
                String str;
                String str2;
                ECStoreParam eCStoreParam;
                String entranceLocation;
                ECStoreParam eCStoreParam2;
                C602430NdG<LayoutTypes> c602430NdG;
                LayoutTypes value;
                ECStoreParam eCStoreParam3;
                ProductBasicRequestParam productBasicRequestParam;
                ECStoreParam eCStoreParam4;
                ECStoreParam eCStoreParam5;
                ECStoreParam eCStoreParam6;
                ECStoreParam eCStoreParam7;
                ECStoreParam eCStoreParam8;
                ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV22 = shopSlicedProductCardPresenterV2;
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[9];
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV22.LLJZ();
                String shareContent = null;
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam8 = eCShopHybridProductViewModelLLJZ.f) != null) {
                    storeSourcePage = eCStoreParam8.getStoreSourcePage();
                } else {
                    storeSourcePage = null;
                }
                String str3 = "";
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ2 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ2 == null || (eCStoreParam7 = eCShopHybridProductViewModelLLJZ2.f) == null || (storeSourceMethod = eCStoreParam7.getStoreSourceMethod()) == null) {
                    storeSourceMethod = "";
                }
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ3 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ3 == null || (eCStoreParam6 = eCShopHybridProductViewModelLLJZ3.f) == null || (storeGroupType = eCStoreParam6.getStoreGroupType()) == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ4 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ4 == null || (eCStoreParam5 = eCShopHybridProductViewModelLLJZ4.f) == null || (enterFrom = eCStoreParam5.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("enter_from", enterFrom);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ5 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ5 == null || (eCStoreParam4 = eCShopHybridProductViewModelLLJZ5.f) == null || (tempId = eCStoreParam4.getTempId()) == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ6 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ6 == null || (eCStoreParam3 = eCShopHybridProductViewModelLLJZ6.f) == null || (productBasicRequestParam = eCStoreParam3.getProductBasicRequestParam()) == null || (materialId = productBasicRequestParam.getMaterialId()) == null) {
                    materialId = "";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("customer_id", materialId);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ7 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ7 != null && (c602430NdG = eCShopHybridProductViewModelLLJZ7.k) != null && (value = c602430NdG.getValue()) != null && C597980NQr.LIZ[value.ordinal()] == 1) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_form", str);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ8 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ8 != null && eCShopHybridProductViewModelLLJZ8.bl1()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("is_discount_selected", str2);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ9 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ9 != null && (eCStoreParam2 = eCShopHybridProductViewModelLLJZ9.f) != null) {
                    shareContent = eCStoreParam2.getShareContent();
                }
                if (Intrinsics.areEqual(shareContent, "shop")) {
                    str3 = "share_alert";
                } else {
                    ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ10 = shopSlicedProductCardPresenterV22.LLJZ();
                    if (eCShopHybridProductViewModelLLJZ10 != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ10.f) != null && (entranceLocation = eCStoreParam.getEntranceLocation()) != null) {
                        str3 = entranceLocation;
                    }
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("product_source_page", str3);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        }, new InterfaceC605570NiK<ShopSlcProductItemV2>() { // from class: X.0Nh2
            @Override // X.InterfaceC605570NiK
            public final void LIZ(InterfaceC597130NNk item) {
                String str;
                String pageName;
                ECStoreParam eCStoreParam;
                ProductBasicRequestParam productBasicRequestParam;
                ECStoreParam eCStoreParam2;
                String str2;
                String str3;
                String shareContent;
                String entranceLocation;
                String strValueOf;
                ECStoreParam eCStoreParam3;
                String storeSourcePage;
                String storeSourceMethod;
                ECStoreParam eCStoreParam4;
                String storeGroupType;
                ECStoreParam eCStoreParam5;
                ECStoreParam eCStoreParam6;
                ECStoreParam eCStoreParam7;
                C602430NdG<LayoutTypes> c602430NdG;
                LayoutTypes value;
                Intrinsics.checkNotNullParameter(item, "item");
                ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV22 = shopSlicedProductCardPresenterV2;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV22.LLJZ();
                ShopSlcProductItemV2 shopSlcProductItemV2 = null;
                if (eCShopHybridProductViewModelLLJZ != null) {
                    str = eCShopHybridProductViewModelLLJZ.f7258t;
                } else {
                    str = null;
                }
                if (str == null || !(!StringsKt__StringsKt.isBlank(str))) {
                    ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ2 = shopSlicedProductCardPresenterV22.LLJZ();
                    if (eCShopHybridProductViewModelLLJZ2 != null && (eCStoreParam2 = eCShopHybridProductViewModelLLJZ2.f) != null) {
                        pageName = eCStoreParam2.getPageName();
                    } else {
                        pageName = null;
                    }
                    if (Intrinsics.areEqual(pageName, "classification_secondary_page")) {
                        str = "classification";
                    } else {
                        ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ3 = shopSlicedProductCardPresenterV22.LLJZ();
                        if (eCShopHybridProductViewModelLLJZ3 != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ3.f) != null && (productBasicRequestParam = eCStoreParam.getProductBasicRequestParam()) != null && productBasicRequestParam.isCustom()) {
                            str = "featured";
                        } else {
                            str = "products";
                        }
                    }
                }
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[10];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_type", "shop");
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", str);
                ShopSlcProductItemV2 shopSlcProductItemV22 = shopSlicedProductCardPresenterV22.i;
                if (shopSlcProductItemV22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                    shopSlcProductItemV22 = null;
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", shopSlicedProductCardPresenterV22.LLJLLL(shopSlcProductItemV22));
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ4 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ4 != null && (c602430NdG = eCShopHybridProductViewModelLLJZ4.k) != null && (value = c602430NdG.getValue()) != null && C597980NQr.LIZ[value.ordinal()] == 1) {
                    str2 = "single_product";
                } else {
                    str2 = "double_product";
                }
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("product_form", str2);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ5 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ5 != null && eCShopHybridProductViewModelLLJZ5.bl1()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("is_discount_selected", str3);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ6 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ6 != null && (eCStoreParam7 = eCShopHybridProductViewModelLLJZ6.f) != null) {
                    shareContent = eCStoreParam7.getShareContent();
                } else {
                    shareContent = null;
                }
                if (Intrinsics.areEqual(shareContent, "shop")) {
                    strValueOf = "share_alert";
                } else {
                    ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ7 = shopSlicedProductCardPresenterV22.LLJZ();
                    if (eCShopHybridProductViewModelLLJZ7 != null && (eCStoreParam3 = eCShopHybridProductViewModelLLJZ7.f) != null) {
                        entranceLocation = eCStoreParam3.getEntranceLocation();
                    } else {
                        entranceLocation = null;
                    }
                    strValueOf = String.valueOf(entranceLocation);
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_source_page", strValueOf);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ8 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ8 != null && (eCStoreParam6 = eCShopHybridProductViewModelLLJZ8.f) != null) {
                    storeSourcePage = eCStoreParam6.getStoreSourcePage();
                } else {
                    storeSourcePage = null;
                }
                String str4 = "";
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ9 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ9 == null || (eCStoreParam5 = eCShopHybridProductViewModelLLJZ9.f) == null || (storeSourceMethod = eCStoreParam5.getStoreSourceMethod()) == null) {
                    storeSourceMethod = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ10 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ10 != null && (eCStoreParam4 = eCShopHybridProductViewModelLLJZ10.f) != null && (storeGroupType = eCStoreParam4.getStoreGroupType()) != null) {
                    str4 = storeGroupType;
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", str4);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ11 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ11 != null) {
                    ShopSlcProductItemV2 shopSlcProductItemV23 = shopSlicedProductCardPresenterV22.i;
                    if (shopSlcProductItemV23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                        shopSlcProductItemV23 = null;
                    }
                    eCShopHybridProductViewModelLLJZ11.doEventAction("click_add_to_cart", C604860NhB.LIZJ(shopSlcProductItemV23), TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), TuplesKt.to("bst_group_type", "product"));
                }
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ12 = shopSlicedProductCardPresenterV22.LLJZ();
                if (eCShopHybridProductViewModelLLJZ12 != null) {
                    ShopSlcProductItemV2 shopSlcProductItemV24 = shopSlicedProductCardPresenterV22.i;
                    if (shopSlcProductItemV24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                    } else {
                        shopSlcProductItemV2 = shopSlcProductItemV24;
                    }
                    eCShopHybridProductViewModelLLJZ12.doEventAction("add_to_cart_click", shopSlicedProductCardPresenterV22.LLJLILLLLZIIL("click_product", shopSlcProductItemV2), new Pair[0]);
                }
                ECBaseHostService.INSTANCE.getClientAiService();
            }
        }, fragment));
        linkedHashMap.put(SliceActionType.OPEN_PRODUCT_DETAIL, new C604690Ngu(fragment, shopSlicedProductCardPresenterV2.c, shopSlicedProductCardPresenterV2.LLJZ()));
        linkedHashMap.put(SliceActionType.PRODUCT_SUBSCRIBE, new ProductSubscribeActionHandler(new InterfaceC605340Nhx() { // from class: X.0Ngz
            @Override // X.InterfaceC605340Nhx
            public final Map<String, Object> LIZ() {
                C0NOD c0nodTl1;
                ECStoreViewModel eCStoreViewModel = shopSlicedProductCardPresenterV2.c;
                if (eCStoreViewModel != null && (c0nodTl1 = eCStoreViewModel.tl1()) != null) {
                    return c0nodTl1.LIZ();
                }
                return null;
            }

            @Override // X.InterfaceC605340Nhx
            public final String LIZLLL() {
                String secShopId;
                ECStoreParam eCStoreParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) != null) {
                    secShopId = eCStoreParam.getSecShopId();
                } else {
                    secShopId = null;
                }
                return C337620D5h.LJIIIZ(secShopId);
            }

            @Override // X.InterfaceC605340Nhx
            public final String getPassThroughApi() {
                ECStoreParam eCStoreParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) != null) {
                    return (String) eCStoreParam.getPassThroughParam("pass_through_api");
                }
                return null;
            }

            @Override // X.InterfaceC605340Nhx
            public final String getShopId() {
                ECStoreParam eCStoreParam;
                String shopId;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ == null || (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) == null || (shopId = eCStoreParam.getShopId()) == null) {
                    return "";
                }
                return shopId;
            }

            @Override // X.InterfaceC605340Nhx
            public final boolean isClickable() {
                ECStoreParam eCStoreParam;
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ == null || (eCStoreParam = eCShopHybridProductViewModelLLJZ.f) == null || !(!eCStoreParam.isPreview())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC605340Nhx
            public final void LIZJ(Map<String, ? extends Object> dataCtx) {
                Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
                SlcTemplateViewInfo slcTemplateViewInfo = shopSlicedProductCardPresenterV2.a;
                if (slcTemplateViewInfo != null) {
                    slcTemplateViewInfo.bindData(dataCtx, null);
                }
            }

            @Override // X.InterfaceC605340Nhx
            public final void LIZIZ(Map map) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = shopSlicedProductCardPresenterV2.LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null) {
                    eCShopHybridProductViewModelLLJZ.doEventAction("click_ecom_element", map, new Pair[0]);
                }
            }
        }, fragment));
        final ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV22 = (ShopSlicedProductCardPresenterV2) aLambdaS539S0200000_14.l1;
        return new InterfaceC604800Nh5() { // from class: X.0Nh0
            @Override // X.InterfaceC604800Nh5
            public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZIZ(SliceActionType sliceActionType, StoreV2ProductItemVO storeV2ProductItemVO, View view, Map<String, ? extends Object> map) {
                C605430Ni6.LIZ(sliceActionType, storeV2ProductItemVO, view);
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
            }

            @Override // X.InterfaceC604800Nh5
            public final void LIZLLL(SliceActionType actionType, ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map) {
                Map<String, ? extends Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(target, "target");
                C605430Ni6.LIZIZ(actionType, item, target);
                if (actionType == SliceActionType.OPEN_PRODUCT_DETAIL) {
                    ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV23 = shopSlicedProductCardPresenterV22;
                    mapEmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_params", MapsKt__MapsKt.plus(shopSlicedProductCardPresenterV23.e, shopSlicedProductCardPresenterV23.f)));
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                InterfaceC604800Nh5 interfaceC604800Nh5 = linkedHashMap.get(actionType);
                if (interfaceC604800Nh5 != null) {
                    interfaceC604800Nh5.LIZ(item, target, map, mapEmptyMap);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String secShopId;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[fetchInfoArea]secShopId:");
        ECStoreParam eCStoreParam = ((StoreLogLifecycle) aLambdaS539S0200000_14.l1).LIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        sb.append(secShopId);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[fetchInfoArea]statusCode:");
        sb2.append(((ECShopHeadInfoBlock) aLambdaS539S0200000_14.l0).getStatusCode());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Object objCreateFailure;
        StoreLynxResourcePreloadLifecycle storeLynxResourcePreloadLifecycle = (StoreLynxResourcePreloadLifecycle) aLambdaS539S0200000_14.l1;
        ECStoreParam eCStoreParam = (ECStoreParam) aLambdaS539S0200000_14.l0;
        storeLynxResourcePreloadLifecycle.getClass();
        try {
            objCreateFailure = (ResPreloadConfig) GsonHelper.get().fromJson(ECStoreSettings.LIZJ(), ResPreloadConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.sto11", "preur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String string = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ResPreloadConfig resPreloadConfig = (ResPreloadConfig) objCreateFailure;
        if (resPreloadConfig != null) {
            String entranceLocation = eCStoreParam.getEntranceLocation();
            Integer tabId = eCStoreParam.getTabId();
            if (tabId != null) {
                string = tabId.toString();
            }
            List<String> matchValue = resPreloadConfig.getMatchValue(entranceLocation, string);
            if (matchValue != null) {
                for (String str : matchValue) {
                    ECLiveHybridUtil.INSTANCE.getClass();
                    ECLiveHybridUtil.LJFF(str, true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate;
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate2;
        C604470NgY c604470NgY = (C604470NgY) aLambdaS539S0200000_14.l1;
        ISSRFetchCallback iSSRFetchCallback = (ISSRFetchCallback) aLambdaS539S0200000_14.l0;
        synchronized (c604470NgY) {
            c604470NgY.LIZIZ = new SSRFetchCallbackDelegate(iSSRFetchCallback, c604470NgY.LIZ.getTimingData());
            SSRModel sSRModel = c604470NgY.LIZ;
            Intrinsics.checkNotNullParameter(sSRModel, "<this>");
            if (sSRModel.getSsrData() != null && (sSRFetchCallbackDelegate2 = c604470NgY.LIZIZ) != null) {
                sSRFetchCallbackDelegate2.onSSRRender(c604470NgY.LIZ);
            }
            if (C603570Nf6.LIZJ(c604470NgY.LIZ, false)) {
                SSRFetchCallbackDelegate sSRFetchCallbackDelegate3 = c604470NgY.LIZIZ;
                if (sSRFetchCallbackDelegate3 != null) {
                    sSRFetchCallbackDelegate3.onSSRHydrate(c604470NgY.LIZ);
                }
            } else if (C603570Nf6.LIZIZ(c604470NgY.LIZ) && (sSRFetchCallbackDelegate = c604470NgY.LIZIZ) != null) {
                sSRFetchCallbackDelegate.onFailed(c604470NgY.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(((ECWindowDialogStyleRootPresenter) aLambdaS539S0200000_14.l1).getQContext().context(), true)), R.layout.__res_0x7f0d0f2c, (WindowLazyStatusView) aLambdaS539S0200000_14.l0, false, 4, null);
        ViewGroup.LayoutParams layoutParams = view$default.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8r)).setImageResource(R.drawable.__res_0x7f081b9c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u), new ACListenerS40S0100000_2((ECWindowDialogStyleRootPresenter) aLambdaS539S0200000_14.l1, 969));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(((ECWindowRootPresenter) aLambdaS539S0200000_14.l1).getQContext().context(), true)), R.layout.__res_0x7f0d0f2c, (WindowLazyStatusView) aLambdaS539S0200000_14.l0, false, 4, null);
        ViewGroup.LayoutParams layoutParams = view$default.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8r)).setImageResource(R.drawable.__res_0x7f081b9c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u), new ACListenerS40S0100000_2((ECWindowRootPresenter) aLambdaS539S0200000_14.l1, 970));
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECWindowViewModel eCWindowViewModelLLJZ = ((ECWindowHotSaleProductGroupPresenter) aLambdaS539S0200000_14.l1).LLJZ();
        PageFinder pageFinderVia = PageFinder.via(((ECWindowHotSaleProductGroupPresenter) aLambdaS539S0200000_14.l1).getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCWindowViewModelLLJZ.doAnyEventActionWithBtm("a1.b7635.c68164.d22909", pageFinderVia, "show_store_entrance", MapsKt__MapsKt.mapOf(TuplesKt.to("author_id", ((ECWindowHotSaleProductGroupPresenter) aLambdaS539S0200000_14.l1).LLJZ().i.getAuthorId()), TuplesKt.to("entrance_location", "store_page_product_card"), TuplesKt.to("enter_from", "store_page_product_card"), TuplesKt.to("store_type", "shop"), TuplesKt.to("product_id", ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).a)), new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String str;
        ECShopSeckillInfoAndTagsElementPresenterNew eCShopSeckillInfoAndTagsElementPresenterNew = (ECShopSeckillInfoAndTagsElementPresenterNew) aLambdaS539S0200000_14.l1;
        StoreV2ProductItemVO storeV2ProductItemVO = (StoreV2ProductItemVO) aLambdaS539S0200000_14.l0;
        eCShopSeckillInfoAndTagsElementPresenterNew.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        if (eCShopSeckillInfoAndTagsElementPresenterNew.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            str = "a1.b6269.c2429.d00357";
        } else {
            str = "a1.b6269.c2429.d3147";
        }
        sb.append(str);
        sb.append("_i");
        sb.append(storeV2ProductItemVO.w);
        String strRelease = StringBuilderCache.release(sb);
        PageFinder pageFinderVia = PageFinder.via(eCShopSeckillInfoAndTagsElementPresenterNew.getFragment());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        return btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, bcmParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ContextWrapper contextWrapper;
        Context context = (Context) aLambdaS539S0200000_14.l0;
        Context baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if ((baseContext instanceof IMainActivity) && (baseContext instanceof FragmentActivity) && ((ECLiveBoxForLynx) aLambdaS539S0200000_14.l1).getObserveMainTabChange()) {
            ECLiveBoxForLynx eCLiveBoxForLynx = (ECLiveBoxForLynx) aLambdaS539S0200000_14.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) baseContext;
            AbstractC21647719h2.w.getClass();
            eCLiveBoxForLynx.o = C565630M0g.LIZ(fragmentActivity);
            ECLiveBoxForLynx eCLiveBoxForLynx2 = (ECLiveBoxForLynx) aLambdaS539S0200000_14.l1;
            AbstractC21647719h2 abstractC21647719h2 = eCLiveBoxForLynx2.o;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Cl1(fragmentActivity, eCLiveBoxForLynx2.n);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HorizonSortBarAdapter]sortType:");
        sb.append(((C0NR5) aLambdaS539S0200000_14.l0).b);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[HorizonSortBarAdapter]secShopId:");
        sb2.append(((ECStoreSortBarBasePresenter) aLambdaS539S0200000_14.l1).LLJLILLLLZIIL().LJIIIIZZ());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HorizonSortBarAdapter]sortType:");
        sb.append(((C0NRE) aLambdaS539S0200000_14.l0).b);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[HorizonSortBarAdapter]secShopId:");
        String secShopId = ((WindowSearchResultOrderTypePresenter) ((ECWindowSortBarBasePresenter) aLambdaS539S0200000_14.l1)).f.LIZ.LLJL().Yk1().getSecShopId();
        if (secShopId == null) {
            secShopId = "";
        }
        sb2.append(secShopId);
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String str;
        PageFinder pageFinderVia = PageFinder.via(((PlaybackPromotionListHeadPresenter) aLambdaS539S0200000_14.l1).getFragment());
        int iLIZ = ((C619130OAa) aLambdaS539S0200000_14.l0).LIZ();
        if (iLIZ != 1 && iLIZ != 2) {
            if (iLIZ != 3) {
                if (iLIZ != 4) {
                    str = null;
                } else {
                    str = "a1.b351259.c649203.d697984";
                }
            } else {
                str = "a1.b351259.c649203.d463214";
            }
        } else {
            str = "a1.b351259.c649203.d614470";
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(pageFinderVia, str);
        FragmentActivity activity = ((PlaybackPromotionListHeadPresenter) aLambdaS539S0200000_14.l1).getFragment().getActivity();
        if (activity != null) {
            ECRouterService.INSTANCE.openAllSchema(BtmUtilsKt.LIZIZ(((C619130OAa) aLambdaS539S0200000_14.l0).LIZJ(), btmModelLIZLLL), activity);
        }
        C0OG0 c0og0 = C0OG0.LIZ;
        C0OG0.LJIIIIZZ(((PlaybackPromotionListHeadPresenter) aLambdaS539S0200000_14.l1).getView(), (C619130OAa) aLambdaS539S0200000_14.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Context context = ((PlaybackPromotionListHeadPresenter) aLambdaS539S0200000_14.l1).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zLIZLLL = ((C619130OAa) aLambdaS539S0200000_14.l0).LIZLLL();
        ALambdaS539S0200000_14 aLambdaS539S0200000_142 = new ALambdaS539S0200000_14((PlaybackPromotionListHeadPresenter) aLambdaS539S0200000_14.l1, (C619130OAa) aLambdaS539S0200000_14.l0, 27);
        if (zLIZLLL) {
            C624970OWm.LIZIZ().checkLawHint(context, 10L, new ALambdaS939S0100000_2(aLambdaS539S0200000_142, (Function0<Unit>) 12));
        } else {
            aLambdaS539S0200000_142.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int iIntValue;
        C335780CzF c335780CzFLIZ;
        Integer numLJ;
        CollectionsKt__MutableCollectionsJVMKt.sort((List) aLambdaS539S0200000_14.l0);
        ArrayList arrayList = new ArrayList();
        String str = C335380Cyb.LJI;
        C335380Cyb c335380Cyb = C335380Cyb.LJII;
        if (c335380Cyb != null && (numLJ = c335380Cyb.LJ()) != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 4;
        }
        List<C0O9Y> list = (List) aLambdaS539S0200000_14.l0;
        PdpPreloadHandle pdpPreloadHandle = (PdpPreloadHandle) aLambdaS539S0200000_14.l1;
        for (C0O9Y c0o9y : list) {
            C0O9Z c0o9z = pdpPreloadHandle.LIZLLL;
            if (c0o9z != null && (c335780CzFLIZ = c0o9z.LIZ(c0o9y.b)) != null && arrayList.size() < iIntValue) {
                arrayList.add(c335780CzFLIZ);
                c0o9y.getClass();
            }
        }
        ((PdpPreloadHandle) aLambdaS539S0200000_14.l1).getClass();
        PdpPreloadHandle pdpPreloadHandle2 = (PdpPreloadHandle) aLambdaS539S0200000_14.l1;
        pdpPreloadHandle2.LIZIZ.LIZ(pdpPreloadHandle2.LIZ, arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridRecyclerView recyclerView;
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed.LJJJ = eCMallFeed.LJJJJLL.LJIIJ(0);
        ECMallFeed eCMallFeed2 = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed2.LJJJI = eCMallFeed2.LJJJJLL.LJIILIIL(0);
        ECMallFeed eCMallFeed3 = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed3.LJJJIL = eCMallFeed3.LJJJJLL.LJIIL(0);
        ((ECMallFeed) aLambdaS539S0200000_14.l1).LJIJ().LIZ();
        ECHybridListEngine eCHybridListEngine = ((ECMallFeed) aLambdaS539S0200000_14.l1).LJJIL;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            recyclerView.LJJJLZIJ();
        }
        Function0 function0 = (Function0) aLambdaS539S0200000_14.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        ECHybridRecyclerView recyclerView;
        ECHybridRecyclerView recyclerView2;
        ((MallRequestEndManager) ((ECMallFeed) aLambdaS539S0200000_14.l1).LJJZZI.getValue()).LIZIZ(((ECMallFeed) aLambdaS539S0200000_14.l1).LJJJJIZL(), (HomePageDTO) aLambdaS539S0200000_14.l0);
        ECHybridListEngine eCHybridListEngine = ((ECMallFeed) aLambdaS539S0200000_14.l1).LJJIL;
        if (eCHybridListEngine != null && (recyclerView2 = eCHybridListEngine.getRecyclerView()) != null) {
            recyclerView2.setFirstScreenEnd(true);
        }
        ECHybridListEngine eCHybridListEngine2 = ((ECMallFeed) aLambdaS539S0200000_14.l1).LJJIL;
        if (eCHybridListEngine2 != null && (recyclerView = eCHybridListEngine2.getRecyclerView()) != null) {
            recyclerView.LJJJLZIJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String string;
        String strOptString;
        C0N4D c0n4d = (C0N4D) aLambdaS539S0200000_14.l1;
        Context context = c0n4d.LIZ.a;
        c0n4d.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("corner_capsule_icon_shown_");
        sb.append(HybridAppInfoService.INSTANCE.getAppId());
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "xbridge-storage", 0);
        if (sharedPreferences != null && sharedPreferences.contains(key) && (string = sharedPreferences.getString(key, null)) != null && string.length() != 0) {
            JSONObject jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string);
            String str = "";
            if (jSONObjectOrNull != null && (strOptString = jSONObjectOrNull.optString("value", "")) != null) {
                str = strOptString;
            }
            if (str.length() > 0) {
                ((Ref.ObjectRef) aLambdaS539S0200000_14.l0).element = GsonProtectorUtils.fromJson(C591350N1e.LIZJ(), str, CartBadgeStorageStruct.class);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        if (((C595080NFn) aLambdaS539S0200000_14.l0).LIZIZ.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            MallDeliveryMonitor mallDeliveryMonitor = (MallDeliveryMonitor) aLambdaS539S0200000_14.l1;
            C595080NFn c595080NFn = (C595080NFn) aLambdaS539S0200000_14.l0;
            String str = c595080NFn.LIZIZ;
            String str2 = c595080NFn.LIZ;
            mallDeliveryMonitor.getClass();
            C5643021u.LIZIZ(new ALambdaS38S2200000_14(jSONObject, str, str2, mallDeliveryMonitor, 3));
            MallDeliveryMonitor mallDeliveryMonitor2 = (MallDeliveryMonitor) aLambdaS539S0200000_14.l1;
            C595080NFn c595080NFn2 = (C595080NFn) aLambdaS539S0200000_14.l0;
            String str3 = c595080NFn2.LIZIZ;
            String str4 = c595080NFn2.LIZ;
            mallDeliveryMonitor2.getClass();
            C5643021u.LIZIZ(new ALambdaS38S2200000_14(mallDeliveryMonitor2, str3, str4, jSONObject, 5));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C0NAN c0nan = (C0NAN) aLambdaS539S0200000_14.l1;
        List<C0NAV> list = c0nan.LJ;
        Context context = (Context) aLambdaS539S0200000_14.l0;
        for (C0NAV c0nav : list) {
            Lazy lazy = ECLynxAnnieXService.LIZ;
            Pair pairLJII = ECLynxAnnieXService.LJII(c0nan.LIZLLL(c0nav.LIZIZ, context, c0nav.LIZ));
            if (pairLJII != null) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C0NB9 c0nb9 = c0nan.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start save lynx view cache, itemType=");
                sb.append(c0nav.LIZIZ);
                ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
                ECLynxAnnieXService.LJIIIIZZ(context, c0nan.LIZLLL.LIZIZ, pairLJII);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int i;
        View viewLIZ;
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            i = R.layout.__res_0x7f0d0ebe;
        } else {
            i = R.layout.__res_0x7f0d0ebd;
        }
        if (((Number) ECShopABSettings.LJIIJ.getValue()).intValue() != 1 && (viewLIZ = C1303170juK.LIZ(i, (Context) aLambdaS539S0200000_14.l0)) != null) {
            ((ECStoreResourcePreloadManager) aLambdaS539S0200000_14.l1).LIZ.put(Integer.valueOf(i), viewLIZ);
        }
        ECStoreResourcePreloadManager eCStoreResourcePreloadManager = (ECStoreResourcePreloadManager) aLambdaS539S0200000_14.l1;
        List<Integer> list = eCStoreResourcePreloadManager.LIZIZ;
        Context context = (Context) aLambdaS539S0200000_14.l0;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View viewLIZ2 = C1303170juK.LIZ(iIntValue, context);
            if (viewLIZ2 != null) {
                eCStoreResourcePreloadManager.LIZ.put(Integer.valueOf(iIntValue), viewLIZ2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Integer numValueOf;
        int iIntValue;
        C598970NUm c598970NUm = (C598970NUm) aLambdaS539S0200000_14.l1;
        Context context = (Context) aLambdaS539S0200000_14.l0;
        c598970NUm.getClass();
        Point pointScreenSize = ECUIExtensionsKt.screenSize(context);
        C0WO6 c0wo6 = new C0WO6(context);
        Integer numValueOf2 = null;
        if (pointScreenSize != null) {
            numValueOf = Integer.valueOf(pointScreenSize.x);
            if (numValueOf != null) {
                numValueOf2 = Integer.valueOf((int) ((numValueOf.intValue() * 18.0f) / 9.0f));
            }
        } else {
            numValueOf = null;
        }
        int iIntValue2 = -1;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0wo6, new FrameLayout.LayoutParams(iIntValue, iIntValue2));
        return c0wo6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        long jLongValue;
        long jLongValue2;
        List<String> listLIZJ;
        NativePrefetch nativePrefetch = (NativePrefetch) aLambdaS539S0200000_14.l1;
        C2004207mP c2004207mP = ((C613940Nvp) aLambdaS539S0200000_14.l0).LJII;
        nativePrefetch.getClass();
        if (c2004207mP != null) {
            try {
                List<C613960Nvr> listLIZIZ = c2004207mP.LIZIZ();
                if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                    for (C613960Nvr c613960Nvr : listLIZIZ) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long lLJ = c613960Nvr.LJ();
                        if (lLJ != null && lLJ.longValue() > 0) {
                            jLongValue = lLJ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long lLIZIZ = c613960Nvr.LIZIZ();
                        if (lLIZIZ != null && lLIZIZ.longValue() > 0) {
                            jLongValue2 = lLIZIZ.longValue();
                        } else {
                            jLongValue2 = Long.MAX_VALUE;
                        }
                        if (jCurrentTimeMillis >= jLongValue && jCurrentTimeMillis <= jLongValue2 && (listLIZJ = c613960Nvr.LIZJ()) != null) {
                            for (String str : listLIZJ) {
                                String strLIZ = c613960Nvr.LIZ();
                                String str2 = "";
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                String strLIZLLL = c613960Nvr.LIZLLL();
                                if (strLIZLLL != null) {
                                    str2 = strLIZLLL;
                                }
                                ImageExtensionsKt.LJJIFFI(null, null, new C1886380z4z(strLIZ, str2), str, null, null, null, null, true);
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat1", "presta3im", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZLLL;
        String queryParameter;
        HashMap map = new HashMap();
        Set<String> queryParameterNames = ((Uri) aLambdaS539S0200000_14.l1).getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Uri uri = (Uri) aLambdaS539S0200000_14.l1;
        for (String str : queryParameterNames) {
            if (str != null && !StringsKt__StringsKt.isBlank(str) && (queryParameter = uri.getQueryParameter(str)) != null && !StringsKt__StringsKt.isBlank(queryParameter) && queryParameter != null) {
                if (Intrinsics.areEqual(str, "material_id")) {
                    queryParameter = StringsKt__StringsJVMKt.replace$default(queryParameter, "_is_custom", "", false, 4, (Object) null);
                }
                map.put(str, queryParameter);
            }
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity((Context) aLambdaS539S0200000_14.l0);
        if (activityFindActivity != null && (strLIZLLL = C608470Nn0.LIZLLL(activityFindActivity)) != null) {
            map.put("entrance_info", strLIZLLL);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS539S0200000_14.l0, new Intent((Context) aLambdaS539S0200000_14.l0, (Class<?>) ECWindowInnerFlowActivity.class).putExtra("ec_shop_inner_flow_key_schema_params", map));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            PageFinder.via((Context) aLambdaS539S0200000_14.l0);
            HashMap map = new HashMap();
            ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel = (ECReplayScrollProductCardViewModel) aLambdaS539S0200000_14.l1;
            String strLJIJJ = C337620D5h.LJIJJ(eCReplayScrollProductCardViewModel.k.reportParams());
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            map.put("reportParams", strLJIJJ);
            map.put("ecomLiveParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eCReplayScrollProductCardViewModel.k.getEcomLiveParams()));
            map.put("room_id", eCReplayScrollProductCardViewModel.e.roomId());
            map.put("author_id", eCReplayScrollProductCardViewModel.e.broadcastId());
            map.put("sec_author_id", eCReplayScrollProductCardViewModel.e.broadcastSecId());
            map.put("BtmItem", eCReplayScrollProductCardViewModel.f.getItemBtm(0));
            map.put("BtmAddCart", eCReplayScrollProductCardViewModel.f.getAddCartBtm(0));
            map.put("BtmButton", eCReplayScrollProductCardViewModel.f.getButtonBtm(0));
            map.put("entranceInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eCReplayScrollProductCardViewModel.g));
            map.put("funType", String.valueOf(eCReplayScrollProductCardViewModel.i));
            map.put("ecomSceneId", eCReplayScrollProductCardViewModel.j);
            map.put("replayId", eCReplayScrollProductCardViewModel.l);
            map.put("replayStartTime", String.valueOf(eCReplayScrollProductCardViewModel.f6822m));
            map.put("pageSize", String.valueOf(eCReplayScrollProductCardViewModel.h));
            eCLocalService.LIZLLL(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            PageFinder.via((Context) aLambdaS539S0200000_14.l0);
            HashMap map = new HashMap();
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) aLambdaS539S0200000_14.l1;
            String strLJIJJ = C337620D5h.LJIJJ(eCScrollProductCardViewModel.k.reportParams());
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            map.put("reportParams", strLJIJJ);
            map.put("ecomLiveParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eCScrollProductCardViewModel.k.getEcomLiveParams()));
            map.put("room_id", eCScrollProductCardViewModel.e.roomId());
            map.put("author_id", eCScrollProductCardViewModel.e.broadcastId());
            map.put("sec_author_id", eCScrollProductCardViewModel.e.broadcastSecId());
            map.put("BtmItem", eCScrollProductCardViewModel.f.getItemBtm(0));
            map.put("BtmAddCart", eCScrollProductCardViewModel.f.getAddCartBtm(0));
            map.put("BtmButton", eCScrollProductCardViewModel.f.getButtonBtm(0));
            map.put("entranceInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eCScrollProductCardViewModel.g));
            map.put("funType", String.valueOf(eCScrollProductCardViewModel.i));
            map.put("ecomSceneId", eCScrollProductCardViewModel.j);
            map.put("replayId", eCScrollProductCardViewModel.l);
            map.put("replayStartTime", String.valueOf(eCScrollProductCardViewModel.f6822m));
            map.put("pageSize", String.valueOf(eCScrollProductCardViewModel.h));
            eCLocalService.LIZLLL(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS539S0200000_14 aLambdaS539S0200000_14) throws JSONException {
        String str;
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed.LJJJ = eCMallFeed.LJJJJLL.LJIIJ(0);
        ECMallFeed eCMallFeed2 = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed2.LJJJI = eCMallFeed2.LJJJJLL.LJIILIIL(0);
        ECMallFeed eCMallFeed3 = (ECMallFeed) aLambdaS539S0200000_14.l1;
        eCMallFeed3.LJJJIL = eCMallFeed3.LJJJJLL.LJIIL(0);
        ((ECMallFeed) aLambdaS539S0200000_14.l1).LJIJ().LIZ();
        JSONObject jSONObject = new JSONObject();
        ECMallFeed eCMallFeed4 = (ECMallFeed) aLambdaS539S0200000_14.l1;
        JSONObject jSONObject2 = (JSONObject) aLambdaS539S0200000_14.l0;
        jSONObject.put("page_name", eCMallFeed4.LIZJ.LIZJ);
        C582430Mm6 c582430Mm6 = eCMallFeed4.LIZJ.LJJIFFI;
        if (c582430Mm6 != null) {
            str = c582430Mm6.LIZ;
        } else {
            str = null;
        }
        jSONObject.put("enter_from", str);
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.opt(next));
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("refresh_product_list", jSONObject, "com.bytedance.android.shopping.mall.feed.ECMallFeed", "com.bytedance.android.shopping.mall.feed.ECMallFeed$FeedLifecycleObserver$onCreate$3$1$1", "invoke", "()V", "0");
        ((ECMallFeed) aLambdaS539S0200000_14.l1).LJJJJLL.LJIJI(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String strLIZLLL;
        String productId;
        String recommendInfo;
        Map<String, Object> abValues;
        String windVaneParams;
        Integer type;
        Extra extra;
        Product product;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJJJI = ((WindVaneComponent) aLambdaS539S0200000_14.l1).LJIIIIZZ.LJJJI();
        WindVaneComponent windVaneComponent = (WindVaneComponent) aLambdaS539S0200000_14.l1;
        FlexibleNativeCardData flexibleNativeCardData = (FlexibleNativeCardData) aLambdaS539S0200000_14.l0;
        windVaneComponent.getClass();
        String ecSceneId = null;
        if (flexibleNativeCardData != null && flexibleNativeCardData.getWindVaneData() != null) {
            strLIZLLL = C591350N1e.LIZLLL(flexibleNativeCardData.getWindVaneData());
        } else {
            strLIZLLL = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (flexibleNativeCardData != null && (product = flexibleNativeCardData.getProduct()) != null) {
            productId = product.getProductId();
        } else {
            productId = null;
        }
        linkedHashMap.put("product_id", productId);
        if (flexibleNativeCardData != null && (extra = flexibleNativeCardData.getExtra()) != null) {
            recommendInfo = extra.getRecommendInfo();
        } else {
            recommendInfo = null;
        }
        linkedHashMap.put("recommend_info", recommendInfo);
        if (flexibleNativeCardData != null) {
            abValues = flexibleNativeCardData.getAbValues();
        } else {
            abValues = null;
        }
        linkedHashMap.put("ab_values", abValues);
        linkedHashMap.put("index", Integer.valueOf(windVaneComponent.LJIIIIZZ.index()));
        linkedHashMap.put("section", Integer.valueOf(windVaneComponent.LJIIIIZZ.LIZIZ()));
        if (flexibleNativeCardData != null) {
            windVaneParams = flexibleNativeCardData.getWindVaneParams();
        } else {
            windVaneParams = null;
        }
        linkedHashMap.put("wind_vane_params", windVaneParams);
        linkedHashMap.put("wind_vane_data", strLIZLLL);
        if (flexibleNativeCardData != null) {
            type = flexibleNativeCardData.getType();
        } else {
            type = null;
        }
        linkedHashMap.put("type", type);
        if (flexibleNativeCardData != null) {
            ecSceneId = flexibleNativeCardData.getEcSceneId();
        }
        linkedHashMap.put("bff_ecom_scene_id", ecSceneId);
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.event.wind_vane_and_instant_recommend", strLJJJI, linkedHashMap, false, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        Object obj;
        List<ChannelVO> list;
        Object obj2;
        Long longOrNull;
        ChannelBaseVH channelBaseVH;
        long jCurrentTimeMillis;
        Object obj3;
        String string;
        Map<String, Object> params = ((ECJs2NativeEvent) aLambdaS539S0200000_14.l0).getParams();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (params != null) {
            obj = params.get("bubbleKey");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "open_subside_highlight_bubble") && (list = ((ChannelAdapter) aLambdaS539S0200000_14.l1).c) != null) {
            Iterator<ChannelVO> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getComponentId(), ChannelCID.SUBSIDE.getValue())) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf != null && numValueOf.intValue() >= 0) {
                Map<String, Object> params2 = ((ECJs2NativeEvent) aLambdaS539S0200000_14.l0).getParams();
                if (params2 != null) {
                    obj2 = params2.get("clickArea");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                Map<String, Object> params3 = ((ECJs2NativeEvent) aLambdaS539S0200000_14.l0).getParams();
                if (params3 != null && (obj3 = params3.get("timestamp")) != null && (string = obj3.toString()) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
                } else {
                    longOrNull = null;
                }
                RecyclerView recyclerView = ((ChannelAdapter) aLambdaS539S0200000_14.l1).d;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(numValueOf.intValue());
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof ChannelBaseVH) && (channelBaseVH = (ChannelBaseVH) viewHolderFindViewHolderForAdapterPosition) != null) {
                    if (longOrNull != null) {
                        jCurrentTimeMillis = longOrNull.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    channelBaseVH.i2(-1, jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trigger_click_source", obj2)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C596920NMp c596920NMp = (C596920NMp) aLambdaS539S0200000_14.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS539S0200000_14.l0;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = c596920NMp.a;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        if (Intrinsics.areEqual(shopAggregatePageProductViewModel.Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new C097G(context, ECShopEmptyPageType.CLASSIFICATION, true);
        }
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(c596920NMp.getQContext().context(), true)), R.layout.__res_0x7f0d34ca, viewGroup, false, 4, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, layoutParams);
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = c596920NMp.a;
        if (shopAggregatePageProductViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel3 = null;
        }
        if (shopAggregatePageProductViewModel3.Zk1().getStoreNaviParam().getShopProductCount() != null) {
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = c596920NMp.a;
            if (shopAggregatePageProductViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                shopAggregatePageProductViewModel2 = shopAggregatePageProductViewModel4;
            }
            Integer shopProductCount = shopAggregatePageProductViewModel2.Zk1().getStoreNaviParam().getShopProductCount();
            if (shopProductCount == null || shopProductCount.intValue() != 0) {
                return view$default;
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8s)).setText(PluginResourcesKt.string(c596920NMp.getQContext().context(), R.string.__res_0x7f1182e4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u).setVisibility(8);
        return view$default;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        C598100NRd c598100NRd;
        int size;
        Object next;
        ECHybridListDTO eCHybridListDTO;
        Object next2;
        ECHybridListVO eCHybridListVO;
        ECStoreViewModel eCStoreViewModel = (ECStoreViewModel) aLambdaS539S0200000_14.l1;
        C0NO0 c0no0 = (C0NO0) aLambdaS539S0200000_14.l0;
        Intrinsics.checkNotNull(c0no0);
        eCStoreViewModel.getClass();
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreViewModel.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LIZLLL();
        }
        if (c0no0.LIZ == 0 && (c598100NRd = c0no0.LIZIZ) != null) {
            List<C598120NRf> list = c598100NRd.LIZIZ;
            List<ECHybridListSectionDTO> sections = null;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((C598120NRf) next2).LJIIIIZZ()) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C598120NRf c598120NRf = (C598120NRf) next2;
                if (c598120NRf != null && (eCHybridListVO = c598120NRf.LJJIJIIJIL) != null) {
                    C0NO3 c0no3 = SliceConfig.Companion;
                    Map<String, String> extra = eCHybridListVO.getExtra();
                    c0no3.getClass();
                    SliceConfig sliceConfigLIZ = C0NO3.LIZ(extra);
                    if (sliceConfigLIZ != null && sliceConfigLIZ.getConfigs() != null) {
                        eCStoreViewModel.tl1().LJI(sliceConfigLIZ.getConfigs());
                    }
                }
            }
            eCStoreViewModel.l.setValue(LoadStatus.InitializeSuccess);
            C598100NRd c598100NRd2 = c0no0.LIZIZ;
            if (eCStoreViewModel.f7288m.getValue() != null) {
                eCStoreViewModel.Gl1(c598100NRd2);
            } else {
                eCStoreViewModel.y4 = c598100NRd2;
            }
            List<C598120NRf> list2 = c0no0.LIZIZ.LIZIZ;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((C598120NRf) next).LJIIIIZZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C598120NRf c598120NRf2 = (C598120NRf) next;
                if (c598120NRf2 != null && (eCHybridListDTO = c598120NRf2.LJJIJIIJI) != null) {
                    sections = eCHybridListDTO.getSections();
                }
            }
            int i = 0;
            if (sections != null) {
                Iterator<T> it3 = sections.iterator();
                i = 0;
                while (it3.hasNext()) {
                    ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it3.next()).getItems();
                    if (items != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<ECHybridListItemDTO> it4 = items.iterator();
                        while (it4.hasNext()) {
                            ECHybridListItemDTO next3 = it4.next();
                            if (ShopHybridTabExtKt.LIZLLL(next3)) {
                                arrayList.add(next3);
                            }
                        }
                        size = arrayList.size();
                    } else {
                        size = 0;
                    }
                    i += size;
                }
            }
            eCStoreViewModel.V2.setValue(Integer.valueOf(i));
        } else {
            eCStoreViewModel.l.setValue(LoadStatus.InitializeError);
        }
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJ() == 1 || ECShopABSettings.LJIIJ() == 100) {
            ForceDoFrameMessage.INSTANCE.forceDoFrame();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int i = ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).f;
        if (i == 1) {
            ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().doEventAction("window_tag_show", TuplesKt.to("entrance_location", "store_page_product_card"), TuplesKt.to("enter_from", "store_page_product_card"), TuplesKt.to("product_id", ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).a), TuplesKt.to("tag_type", "101"));
        } else if (i == 2) {
            ECWindowViewModel eCWindowViewModelLLLFFI = ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI();
            PageFinder pageFinderVia = PageFinder.via(((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("author_id", ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().i.getAuthorId());
            pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
            pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
            String storeSourcePage = ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().i.getStoreSourcePage();
            String str = "";
            if (storeSourcePage == null) {
                storeSourcePage = "";
            }
            pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage);
            String storeSourceMethod = ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().i.getStoreSourceMethod();
            if (storeSourceMethod == null) {
                storeSourceMethod = "";
            }
            pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod);
            String storeGroupType = ((ECWindowProductCardGroupPresenterBase) aLambdaS539S0200000_14.l1).LLLFFI().i.getStoreGroupType();
            if (storeGroupType != null) {
                str = storeGroupType;
            }
            pairArr[5] = TuplesKt.to("store_group_type", str);
            pairArr[6] = TuplesKt.to("store_type", "shop");
            pairArr[7] = TuplesKt.to("product_id", ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).a);
            eCWindowViewModelLLLFFI.doAnyEventActionWithBtm("a1.b7635.c68164.d22909", pageFinderVia, "show_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int i = ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).f;
        if (i == 1) {
            ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().doEventAction("window_tag_show", TuplesKt.to("entrance_location", "store_page_product_card"), TuplesKt.to("enter_from", "store_page_product_card"), TuplesKt.to("product_id", ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).a), TuplesKt.to("tag_type", "101"));
        } else if (i == 2) {
            ECWindowViewModel eCWindowViewModelLLL = ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL();
            PageFinder pageFinderVia = PageFinder.via(((C608450Nmy) aLambdaS539S0200000_14.l1).getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("author_id", ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().i.getAuthorId());
            pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
            pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
            String storeSourcePage = ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().i.getStoreSourcePage();
            String str = "";
            if (storeSourcePage == null) {
                storeSourcePage = "";
            }
            pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage);
            String storeSourceMethod = ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().i.getStoreSourceMethod();
            if (storeSourceMethod == null) {
                storeSourceMethod = "";
            }
            pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod);
            String storeGroupType = ((C608450Nmy) aLambdaS539S0200000_14.l1).LLL().i.getStoreGroupType();
            if (storeGroupType != null) {
                str = storeGroupType;
            }
            pairArr[5] = TuplesKt.to("store_group_type", str);
            pairArr[6] = TuplesKt.to("store_type", "shop");
            pairArr[7] = TuplesKt.to("product_id", ((WindowV2ProductItemVO) aLambdaS539S0200000_14.l0).a);
            eCWindowViewModelLLL.doAnyEventActionWithBtm("a1.b7635.c68164.d22909", pageFinderVia, "show_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v28, types: [X.040d] */
    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        String string;
        String string2;
        C1BYR c1byr;
        String string3;
        final String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPinTopComponent pinTopGuideBenefitListener onShowGuideBenefit: ");
        sb.append((Map) aLambdaS539S0200000_14.l0);
        String message = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(message, "message");
        C594800NEl.LIZ(message);
        final C594780NEj c594780NEj = (C594780NEj) aLambdaS539S0200000_14.l1;
        Map map = (Map) aLambdaS539S0200000_14.l0;
        if (map == null) {
            c594780NEj.getClass();
            C594800NEl.LIZIZ("MallPinTopComponent tryShowPinTopComponent params is null.");
        } else {
            final Context context = c594780NEj.LIZ.H4().getContext();
            if (context == null) {
                C594800NEl.LIZIZ("MallPinTopComponent tryShowPinTopComponent context is null.");
            } else {
                boolean zAreEqual = Intrinsics.areEqual(map.get("isDefaultStyle"), (Object) 1);
                c594780NEj.LIZIZ = zAreEqual;
                if (zAreEqual) {
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://p6.douyinpic.com/obj/aweme-server-static-resource/20240313_common_pintop_snackbar_mall.webp"));
                    c1byr = new C1BYR("确定", "将商城频道前移，方便使用", urlModel, (C10696040d) null, 24);
                } else {
                    Object obj = map.get("componentTitle");
                    String str2 = "";
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    Object obj2 = map.get("couponAmount");
                    if (obj2 != null && (string3 = obj2.toString()) != null) {
                        str2 = string3;
                    }
                    Object obj3 = map.get("couponTitle");
                    String string4 = null;
                    if (obj3 != null) {
                        string2 = obj3.toString();
                    } else {
                        string2 = null;
                    }
                    Object obj4 = map.get("couponSubTitle");
                    if (obj4 != null) {
                        string4 = obj4.toString();
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06081f);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06087b);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "将商城频道前移 立得");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, 1, 17);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), 1, 3, 17);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 3, 10, 17);
                    spannableStringBuilder.append((CharSequence) string);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 17);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) "￥");
                    spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(C047S.LIZ(21)), 0, 1, 17);
                    spannableStringBuilder2.append((CharSequence) str2);
                    spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(C047S.LIZ(40)), 1, spannableStringBuilder2.length(), 17);
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), 0, spannableStringBuilder2.length(), 17);
                    ?? r3 = new FrameLayout(context) { // from class: X.040d
                        public final TextView a;
                        public final TextView b;
                        public final TextView c;

                        public final void setAmount(CharSequence charSequence) {
                            TextView textView = this.c;
                            if (textView != null) {
                                textView.setText(charSequence);
                            }
                        }

                        public final void setSubTitle(String str3) {
                            TextView textView = this.b;
                            if (textView != null) {
                                textView.setText(str3);
                            }
                        }

                        public final void setTitle(String str3) {
                            TextView textView = this.a;
                            if (textView != null) {
                                textView.setText(str3);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d077f, this, true);
                            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ws__res_0x7f0a9525);
                            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xok);
                            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yb6);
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pin14.MallPinTopComplexStyleView", "com_ss_android_ugc_aweme_commerce_sdk_mall_pintop_MallPinTopComplexStyleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    r3.setTitle(string2);
                    r3.setAmount(spannableStringBuilder2);
                    r3.setSubTitle(string4);
                    c1byr = new C1BYR("确定调整", spannableStringBuilder, (UrlModel) null, (C10696040d) r3, 20);
                }
                if (c594780NEj.LIZIZ) {
                    str = (String) c594780NEj.LIZJ.getValue();
                } else {
                    str = "mall_channel_richpin_top";
                }
                InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
                if (pinTopAbility != null) {
                    pinTopAbility.Mo0(new C1013230cMg(str, "homepage_mall", new InterfaceC2208541BPd() { // from class: X.0NEk
                        @Override // X.InterfaceC2208541BPd
                        public final void onSuccess() {
                            InterfaceC584220Moz interfaceC584220MozLIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MallPinTopComponent tryShowPinTopComponent onSuccess isDefaultStyle=");
                            sb2.append(c594780NEj.LIZIZ);
                            sb2.append(" componentId=");
                            sb2.append(str);
                            String message2 = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(message2, "message");
                            C594800NEl.LIZ(message2);
                            C594780NEj c594780NEj2 = c594780NEj;
                            if (!c594780NEj2.LIZIZ && (interfaceC584220MozLIZIZ = c594780NEj2.LIZIZ()) != null) {
                                interfaceC584220MozLIZIZ.el(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scene_id", "ecom_top_guide_bar_done_benefit")));
                            }
                        }

                        @Override // X.InterfaceC2208541BPd
                        public final void LJ(PinTopFailedReason reason, String str3) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MallPinTopComponent tryShowPinTopComponent onFailed componentId=");
                            sb2.append(str);
                            sb2.append(": ");
                            sb2.append(reason);
                            sb2.append(" strategyType: ");
                            sb2.append(str3);
                            String message2 = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(message2, "message");
                            C594800NEl.LIZ(message2);
                        }
                    }, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("trigger_type", MiPushCommandMessage.KEY_REASON)), c1byr, 8));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS539S0200000_14 aLambdaS539S0200000_14) throws JSONException {
        ExplainPlaybackRequest explainPlaybackRequest;
        String authorId;
        String roomId;
        String roomId2;
        String authorId2;
        String secAuthorId;
        C620530OFk c620530OFk = ((ExplainPlaybackCardPresenter) aLambdaS539S0200000_14.l1).LLJJL().h;
        LiveRoomParams liveRoomParamsLJJJIL = null;
        if (c620530OFk != null) {
            explainPlaybackRequest = c620530OFk.LIZ;
        } else {
            explainPlaybackRequest = null;
        }
        JSONObject jSONObjectLIZJ = C620250OEi.LIZJ(((ExplainPlaybackCardPresenter) aLambdaS539S0200000_14.l1).LLJJL().j);
        if (jSONObjectLIZJ == null) {
            jSONObjectLIZJ = new JSONObject();
        }
        if (explainPlaybackRequest != null) {
            authorId = explainPlaybackRequest.getAuthorId();
        } else {
            authorId = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(authorId);
        if (strTakeIfNotEmpty != null) {
            jSONObjectLIZJ.put("anchor_id", strTakeIfNotEmpty);
        }
        if (explainPlaybackRequest != null) {
            roomId = explainPlaybackRequest.getRoomId();
        } else {
            roomId = null;
        }
        C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(roomId, null);
        if (c0ov6LIZLLL.LJJI()) {
            liveRoomParamsLJJJIL = c0ov6LIZLLL.LJJJIL();
        }
        String str = "";
        if (liveRoomParamsLJJJIL == null) {
            BaseParams baseParams = BaseParams.INSTANCE;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LiveRoomParams.class);
            if (explainPlaybackRequest == null || (roomId2 = explainPlaybackRequest.getRoomId()) == null) {
                roomId2 = "";
            }
            if (explainPlaybackRequest == null || (authorId2 = explainPlaybackRequest.getAuthorId()) == null) {
                authorId2 = "";
            }
            if (explainPlaybackRequest == null || (secAuthorId = explainPlaybackRequest.getSecAuthorId()) == null) {
                secAuthorId = "";
            }
            liveRoomParamsLJJJIL = (LiveRoomParams) baseParams.buildParams(orCreateKotlinClass, new LiveRoomParams.Factory(roomId2, authorId2, secAuthorId, ((ExplainPlaybackCardPresenter) aLambdaS539S0200000_14.l1).LLJJL().l, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()));
        }
        String str2 = null;
        Object[] objArr = 0;
        LiveRoomParams liveRoomParamsCopy = liveRoomParamsLJJJIL.copy(liveRoomParamsLJJJIL.roomId, liveRoomParamsLJJJIL.roomUniqueKey, liveRoomParamsLJJJIL.authorId, liveRoomParamsLJJJIL.secAuthorId, liveRoomParamsLJJJIL.screenType, ((ExplainPlaybackCardPresenter) aLambdaS539S0200000_14.l1).LLJJL().l, liveRoomParamsLJJJIL.reportParams, liveRoomParamsLJJJIL.ecomLiveParams, liveRoomParamsLJJJIL.passThroughLogData, liveRoomParamsLJJJIL.hourlyPurchaseShopId, liveRoomParamsLJJJIL.shouldShowAddressNotice, liveRoomParamsLJJJIL.hasShowNoticeInShop, liveRoomParamsLJJJIL.isHourArrivedRoom, liveRoomParamsLJJJIL.roomType, liveRoomParamsLJJJIL.displayRoomId, liveRoomParamsLJJJIL.displayAnchorId, liveRoomParamsLJJJIL.displaySecAnchorId, liveRoomParamsLJJJIL.displayReportParams, liveRoomParamsLJJJIL.roomInfo, liveRoomParamsLJJJIL.multiRoomData, liveRoomParamsLJJJIL.instantType);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PageParams.class);
        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) aLambdaS539S0200000_14.l0));
        EcomEntranceForm.ReplayPopupCard replayPopupCard = EcomEntranceForm.ReplayPopupCard.INSTANCE;
        C624010OSu c624010OSu = C624010OSu.LIZIZ;
        if (((ExplainPlaybackCardPresenter) aLambdaS539S0200000_14.l1).LLJJL().cl1()) {
            str = "live_button";
        }
        return (PageParams) liveRoomParamsCopy.buildParams(orCreateKotlinClass2, new PageParams.Factory(str2, pageId, replayPopupCard, c624010OSu, str, jSONObjectLIZJ, objArr == true ? 1 : 0, 64));
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS539S0200000_14 aLambdaS539S0200000_14) {
        int iIntValue;
        Impression impression;
        List<ECCommonCard> items;
        List<ECCommonCard> listLJ;
        String productId;
        Integer type;
        ECProductStruct product;
        List<ECCommonCard> items2;
        List<ECCommonCard> listLJ2;
        String productId2;
        Integer type2;
        ECProductStruct product2;
        List<ECCommonCard> items3;
        List<ECCommonCard> listLJ3;
        String roomId;
        Integer type3;
        ECLiveStruct live;
        Integer hSpan;
        ArrayList arrayList = new ArrayList();
        List<ChannelVO> list = (List) aLambdaS539S0200000_14.l0;
        C0N5N c0n5n = (C0N5N) aLambdaS539S0200000_14.l1;
        for (ChannelVO channelVO : list) {
            c0n5n.getClass();
            String componentId = channelVO.getComponentId();
            if (componentId != null && Intrinsics.areEqual(channelVO.isChannelStatic(), Boolean.FALSE) && !Intrinsics.areEqual(componentId, ChannelCID.DAY_DAY_BUY.getValue())) {
                ChannelVO.Layout layout = channelVO.getLayout();
                if (layout != null && (hSpan = layout.getHSpan()) != null) {
                    iIntValue = hSpan.intValue();
                } else {
                    iIntValue = 0;
                }
                ArrayList arrayList2 = new ArrayList();
                if (Intrinsics.areEqual(componentId, ChannelCID.LIVE_SQUARE.getValue())) {
                    ChannelVO.Data data = channelVO.getData();
                    if (data != null && (items3 = data.getItems()) != null && (listLJ3 = C0N3M.LJ(0, iIntValue, items3)) != null) {
                        for (ECCommonCard eCCommonCard : listLJ3) {
                            if (eCCommonCard != null && (live = eCCommonCard.getLive()) != null) {
                                roomId = live.getRoomId();
                            } else {
                                roomId = null;
                                if (eCCommonCard == null) {
                                    type3 = null;
                                }
                                arrayList2.add(new Impression.ImpressionItem(roomId, type3));
                            }
                            type3 = eCCommonCard.getType();
                            arrayList2.add(new Impression.ImpressionItem(roomId, type3));
                        }
                    }
                    impression = new Impression(componentId, arrayList2);
                } else if (Intrinsics.areEqual(componentId, ChannelCID.SUBSIDE.getValue())) {
                    ChannelVO.Data data2 = channelVO.getData();
                    if (data2 != null && (items2 = data2.getItems()) != null && (listLJ2 = C0N3M.LJ(0, iIntValue, items2)) != null) {
                        for (ECCommonCard eCCommonCard2 : listLJ2) {
                            if (eCCommonCard2 != null && (product2 = eCCommonCard2.getProduct()) != null) {
                                productId2 = product2.getProductId();
                            } else {
                                productId2 = null;
                                if (eCCommonCard2 == null) {
                                    type2 = null;
                                }
                                arrayList2.add(new Impression.ImpressionItem(productId2, type2));
                            }
                            type2 = eCCommonCard2.getType();
                            arrayList2.add(new Impression.ImpressionItem(productId2, type2));
                        }
                    }
                    impression = new Impression(componentId, arrayList2);
                } else {
                    ChannelVO.Data data3 = channelVO.getData();
                    if (data3 != null && (items = data3.getItems()) != null && (listLJ = C0N3M.LJ(0, iIntValue, items)) != null) {
                        for (ECCommonCard eCCommonCard3 : listLJ) {
                            if (eCCommonCard3 != null && (product = eCCommonCard3.getProduct()) != null) {
                                productId = product.getProductId();
                            } else {
                                productId = null;
                                if (eCCommonCard3 == null) {
                                    type = null;
                                }
                                arrayList2.add(new Impression.ImpressionItem(productId, type));
                            }
                            type = eCCommonCard3.getType();
                            arrayList2.add(new Impression.ImpressionItem(productId, type));
                        }
                    }
                    impression = new Impression(componentId, arrayList2);
                }
                arrayList.add(impression);
            }
        }
        C0N5P c0n5p = ImpressAPI.LIZ;
        String pageName = ((C0N5N) aLambdaS539S0200000_14.l1).LIZ.d;
        c0n5p.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ((ImpressAPI) C591800N2x.LIZIZ.create("https://ecom.snssdk.com", ImpressAPI.class, null)).postActivityListImpression(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("Content-Type", "application/json")), new ImpressionRequestBody(arrayList), pageName).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS539S0200000_14(List list, List<? extends InterfaceC604450NgW> list2, C603250Nea c603250Nea) {
        super(0);
        this.$t = c603250Nea;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopSeckillInfoAndTagsElementPresenterNew eCShopSeckillInfoAndTagsElementPresenterNew, StoreV2ProductItemVO storeV2ProductItemVO, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopSeckillInfoAndTagsElementPresenterNew;
        this.l0 = storeV2ProductItemVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C608700NnN c608700NnN, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c608700NnN;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(FeedBackWidget feedBackWidget, FeedbackData feedbackData, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBackWidget;
        this.l0 = feedbackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECShopPreviewBottomInfoPresenter eCShopPreviewBottomInfoPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCShopPreviewBottomInfoPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(ECWindowProductExtModuleElementPresenter eCWindowProductExtModuleElementPresenter, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCWindowProductExtModuleElementPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(OpenPanel openPanel, WindowManager.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = openPanel;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS539S0200000_14(C606480Njn c606480Njn, WindowLazyStatusView windowLazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c606480Njn;
        this.l0 = windowLazyStatusView;
    }
}
