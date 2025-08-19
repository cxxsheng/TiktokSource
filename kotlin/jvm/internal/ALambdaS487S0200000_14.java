package kotlin.jvm.internal;

import X.AbstractC10715040w;
import X.AbstractC615760Nyl;
import X.AbstractC620810OGm;
import X.AbstractC623850OSe;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C01IS;
import X.C02AD;
import X.C04FL;
import X.C04FM;
import X.C0A42;
import X.C0ADD;
import X.C0DTW;
import X.C0E4T;
import X.C0LU2;
import X.C0N04;
import X.C0NMQ;
import X.C0NPE;
import X.C0NR2;
import X.C0NR5;
import X.C0NR6;
import X.C0NR7;
import X.C0NS0;
import X.C0NS3;
import X.C0NSU;
import X.C0NSW;
import X.C0NT0;
import X.C0NT1;
import X.C0NU4;
import X.C0NV0;
import X.C0NV3;
import X.C0NVU;
import X.C0NYP;
import X.C0O5T;
import X.C0OAA;
import X.C0OAE;
import X.C0OAZ;
import X.C0OEQ;
import X.C0OFQ;
import X.C0OG0;
import X.C0OGK;
import X.C0OGL;
import X.C0OGW;
import X.C0OHG;
import X.C0OHI;
import X.C0OHO;
import X.C0OIG;
import X.C0OKJ;
import X.C0OKM;
import X.C0OKN;
import X.C0OKP;
import X.C0OOQ;
import X.C0OP6;
import X.C0OP7;
import X.C0OSF;
import X.C0OSP;
import X.C0OUE;
import X.C0OV6;
import X.C0OXB;
import X.C0OXC;
import X.C0OXX;
import X.C0OYD;
import X.C1033470ctK;
import X.C10712040t;
import X.C1104204Dl;
import X.C1886280z4p;
import X.C1886380z4z;
import X.C192000hn;
import X.C2132408Gx;
import X.C2330211G3c;
import X.C2346411GmK;
import X.C320320CaJ;
import X.C321390Cc2;
import X.C337620D5h;
import X.C524400Kah;
import X.C582410Mm4;
import X.C584940Mq9;
import X.C587130Mtg;
import X.C587240Mtr;
import X.C588100MvF;
import X.C588390Mvi;
import X.C589350MxG;
import X.C589360MxH;
import X.C591410N1k;
import X.C591650N2i;
import X.C597150NNm;
import X.C597190NNq;
import X.C597200NNr;
import X.C598020NQv;
import X.C598270NRu;
import X.C598280NRv;
import X.C598290NRw;
import X.C598320NRz;
import X.C598360NSd;
import X.C598440NSl;
import X.C598450NSm;
import X.C598460NSn;
import X.C599500NWn;
import X.C602430NdG;
import X.C603290Nee;
import X.C603400Nep;
import X.C604890NhE;
import X.C604900NhF;
import X.C604950NhK;
import X.C605060NhV;
import X.C605280Nhr;
import X.C606180NjJ;
import X.C606480Njn;
import X.C606570Njw;
import X.C606960NkZ;
import X.C607000Nkd;
import X.C607290Nl6;
import X.C608470Nn0;
import X.C609960NpP;
import X.C610040NpX;
import X.C610750Nqg;
import X.C616090NzI;
import X.C616100NzJ;
import X.C619130OAa;
import X.C620380OEv;
import X.C620800OGl;
import X.C621970OKy;
import X.C622090OLk;
import X.C623220OPt;
import X.C623880OSh;
import X.C624000OSt;
import X.C624470OUo;
import X.C625210OXk;
import X.InterfaceC1702306eo;
import X.InterfaceC20298514Nw;
import X.InterfaceC588280MvX;
import X.InterfaceC590270Myk;
import X.InterfaceC595130NFs;
import X.InterfaceC605340Nhx;
import X.InterfaceC605650NiS;
import X.InterfaceC605730Nia;
import X.InterfaceC605890Niq;
import X.InterfaceC605910Nis;
import X.InterfaceC607050Nki;
import X.InterfaceC607170Nku;
import X.InterfaceC620130ODw;
import X.InterfaceC623520OQx;
import X.InterfaceC623690ORo;
import X.InterfaceC623870OSg;
import X.RunnableC606490Njo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.paging.PageKeyedDataSource;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.live.TrackInfo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCheckResponse;
import com.bytedance.android.ec.model.response.action.ECCheckAction;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.monitor.ErrorCode;
import com.bytedance.android.ec.store.monitor.ErrorDomain;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.dto.StoreV2CartsInfoDTO;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import com.bytedance.android.ec.store.search.repository.vo.SearchProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.window.base.common.param.WindowLogPbDTO;
import com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam;
import com.bytedance.android.ec.window.base.monitor.WindowErrorDomain;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductListResponseDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV3SearchResponseExpDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowSearchSuggestWord;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource;
import com.bytedance.android.ec.window.base.search.repository.vo.WindowSearchProductListResponseVO;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView;
import com.bytedance.android.livesdk.livecommerce.livereplay.module.ECContainerUIModule;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter$onBind$2$1;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter$onBind$2$2;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECTopButtonUIPresenter;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.livesdk.livecommerce.network.response.ECAskExplainResponse;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomCartPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListRequest;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.widget.VideoPlaybackSeekBar;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECPromotionRollPriceView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListExplainBarPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListProductRefreshHandler;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.ExplainCardUIModule;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExplainCardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.PromotionCardLoadOptUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.PromotionCardProductRefreshHandler;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.QueryWithMsgCacheCardShowStrategy;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.feed.ability.ECMallFeedLynxOpenSchema;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallPreloadResourceJsb;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackModel;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.pagecard.PageCard;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.store.aggregate.datasource.ShopAggregatePageProductListDataSource;
import com.bytedance.android.shopping.store.aggregate.datasource.StoreAggregatePageProductListDataSource;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.presenter.ECShopAbilityPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.hybridproduct.actionhandler.ProductSubscribeActionHandler;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO;
import com.bytedance.android.shopping.store.hybridproduct.dto.ShopCouponResponseDTO;
import com.bytedance.android.shopping.store.hybridproduct.dto.SubscribeProductRes;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopGuessLikeCardGroupPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopGuessLikeCardGroupPresenter$adapter$1;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopHorizonSortBarPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter$adapter$1;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.bytedance.android.shopping.store.moments.dto.ItemDTO;
import com.bytedance.android.shopping.store.moments.dto.SectionDTO;
import com.bytedance.android.shopping.store.moments.module.presenter.ECStoreShortVideoPresenterNew;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.bytedance.android.shopping.store.repository.dto.StoreV3SearchResponseExpDTO;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.search.activity.ECShopSearchActivity;
import com.bytedance.android.shopping.store.search.activity.ShopSearchResultActivity;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.store.shopfeed.ECShopFeedActivity;
import com.bytedance.android.shopping.store.shopfeed.ShopFeedParam;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.ui.ec.widget.tools.ECToastUtils;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.presenter.ECWindowSubTabsPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowTopInfoBarPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.android.window.shop.repository.dto.WindowCategoryConfigDTO;
import com.bytedance.android.window.shop.repository.dto.WindowExtensionDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.search.activity.ECWindowSearchActivity;
import com.bytedance.android.window.shop.search.activity.WindowSearchResultActivity;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.ss.android.ecomcs.service.api.IFractionEventListener;
import com.ss.android.ecomcs.service.api.IIMPluginService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.legoImp.task.LiveGiftAssetInitTask;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.shortvideo.dylite.record.stickerdock.DyliteDockBarBubbleHooker;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarMobHelper;
import com.ss.android.ugc.tools.view.anim.Padding;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KMutableProperty1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS487S0200000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(InterfaceC595130NFs interfaceC595130NFs, IFractionEventListener iFractionEventListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC595130NFs;
        this.l0 = iFractionEventListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NS3 c0ns3, C0NS3<StoreV2ProductItemVO> c0ns32, ShopAggregatePageProductListDataSource shopAggregatePageProductListDataSource) {
        super(1);
        this.$t = shopAggregatePageProductListDataSource;
        this.l0 = c0ns3;
        this.l1 = c0ns32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NS3 c0ns3, C0NS3<StoreV2ProductItemVO> c0ns32, StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource) {
        super(1);
        this.$t = storeAggregatePageProductListDataSource;
        this.l0 = c0ns3;
        this.l1 = c0ns32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NS3 c0ns3, C0NS3<AbstractC615760Nyl> c0ns32, ShopFeedLynxCardDataSource shopFeedLynxCardDataSource) {
        super(1);
        this.$t = shopFeedLynxCardDataSource;
        this.l0 = c0ns3;
        this.l1 = c0ns32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NSU c0nsu, C0NSU<StoreV2ProductItemVO> c0nsu2, ShopAggregatePageProductListDataSource shopAggregatePageProductListDataSource) {
        super(1);
        this.$t = shopAggregatePageProductListDataSource;
        this.l0 = c0nsu;
        this.l1 = c0nsu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NSW c0nsw, C0NSW<C04FM> c0nsw2, WindowSearchProductListDataSource windowSearchProductListDataSource) {
        super(1);
        this.$t = windowSearchProductListDataSource;
        this.l0 = c0nsw;
        this.l1 = c0nsw2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C598360NSd c598360NSd, C598360NSd c598360NSd2, C0NSU<AbstractC10715040w> c0nsu) {
        super(1);
        this.$t = c0nsu;
        this.l1 = c598360NSd;
        this.l0 = c598360NSd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(C0NV0 c0nv0, C0NV3 c0nv3, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0nv0;
        this.l0 = c0nv3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(C606480Njn c606480Njn, WindowLazyStatusView windowLazyStatusView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c606480Njn;
        this.l0 = windowLazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(InterfaceC607170Nku interfaceC607170Nku, InterfaceC607170Nku interfaceC607170Nku2, BaseShopWindowDataSource<P, C> baseShopWindowDataSource) {
        super(1);
        this.$t = baseShopWindowDataSource;
        this.l0 = interfaceC607170Nku;
        this.l1 = interfaceC607170Nku2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(InterfaceC623520OQx interfaceC623520OQx, InterfaceC623870OSg interfaceC623870OSg, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC623520OQx;
        this.l1 = interfaceC623870OSg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C1033470ctK c1033470ctK, C1033470ctK c1033470ctK2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c1033470ctK;
        this.l0 = c1033470ctK2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(C2346411GmK c2346411GmK, C0OXC c0oxc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2346411GmK;
        this.l1 = c0oxc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Context context, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Context context, PromotionParams promotionParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = promotionParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Context context, Context context2, Function1<? super Long, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Uri uri, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = uri;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(View view, View view2, KMutableProperty1<ViewGroup.MarginLayoutParams, Integer> kMutableProperty1) {
        super(1);
        this.$t = kMutableProperty1;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Fragment fragment, ECShopAbilityPresenter eCShopAbilityPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = eCShopAbilityPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(RecyclerView.LayoutManager layoutManager, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = layoutManager;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(PromotionParams promotionParams, LiveRoomParams liveRoomParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionParams;
        this.l0 = liveRoomParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECHybridListAdapter eCHybridListAdapter, C589350MxG c589350MxG, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCHybridListAdapter;
        this.l0 = c589350MxG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECHybridListVO eCHybridListVO, ECMallFragment eCMallFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCHybridListVO;
        this.l1 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECHybridRecyclerView eCHybridRecyclerView, InterfaceC590270Myk interfaceC590270Myk, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCHybridRecyclerView;
        this.l0 = interfaceC590270Myk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECUIPromotion eCUIPromotion, PriceView priceView, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCUIPromotion;
        this.l0 = priceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCUIPromotion;
        this.l0 = explainPlaybackVideoInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(WindowSearchProductListDataSource windowSearchProductListDataSource, WindowSearchProductListDataSource windowSearchProductListDataSource2, C0NSW<C04FM> c0nsw) {
        super(1);
        this.$t = c0nsw;
        this.l1 = windowSearchProductListDataSource;
        this.l0 = windowSearchProductListDataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(PromotionJumpDispatcher promotionJumpDispatcher, PromotionParams promotionParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionJumpDispatcher;
        this.l0 = promotionParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECCustomizedElementView.LoopTextView loopTextView, ECCustomizedElementView eCCustomizedElementView, int i) {
        super(1);
        this.$t = i;
        this.l0 = loopTextView;
        this.l1 = eCCustomizedElementView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECCustomizedElementView eCCustomizedElementView, ECCustomizedElementView eCCustomizedElementView2, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCCustomizedElementView;
        this.l1 = eCCustomizedElementView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECPromotionListFooterView eCPromotionListFooterView, C0OKN c0okn, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCPromotionListFooterView;
        this.l0 = c0okn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECScrollProductCardPresenter eCScrollProductCardPresenter, AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCScrollProductCardPresenter;
        this.l0 = absECScrollProductCardBaseVideModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECTopButtonUIPresenter eCTopButtonUIPresenter, AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCTopButtonUIPresenter;
        this.l0 = absECScrollProductCardBaseVideModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ExplainPlaybackAuthorInfoPresenter explainPlaybackAuthorInfoPresenter, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = explainPlaybackAuthorInfoPresenter;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ExplainPlaybackBottomCartPresenter explainPlaybackBottomCartPresenter, BtmModel btmModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = explainPlaybackBottomCartPresenter;
        this.l0 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ExplainPlaybackBottomPresenter explainPlaybackBottomPresenter, VideoPlaybackSeekBar videoPlaybackSeekBar, int i) {
        super(1);
        this.$t = i;
        this.l1 = explainPlaybackBottomPresenter;
        this.l0 = videoPlaybackSeekBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(PlaybackPromotionListDataSource playbackPromotionListDataSource, PlaybackPromotionListDataSource playbackPromotionListDataSource2, PageKeyedDataSource.LoadInitialCallback<Integer, C0OGW> loadInitialCallback) {
        super(1);
        this.$t = loadInitialCallback;
        this.l1 = playbackPromotionListDataSource;
        this.l0 = playbackPromotionListDataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ExplainPlaybackVideoPresenter explainPlaybackVideoPresenter, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = explainPlaybackVideoPresenter;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECPromotionRollPriceView eCPromotionRollPriceView, C0OIG c0oig, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCPromotionRollPriceView;
        this.l0 = c0oig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePromotionListExplainBarPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, ECUIPromotion eCUIPromotion, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePromotionListExplainBarPresenter;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, ECUIPromotionV2 eCUIPromotionV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePromotionListExplainBarPresenter;
        this.l0 = eCUIPromotionV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(LivePromotionListProductRefreshHandler livePromotionListProductRefreshHandler, LivePromotionListProductRefreshHandler livePromotionListProductRefreshHandler2, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = livePromotionListProductRefreshHandler;
        this.l0 = livePromotionListProductRefreshHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ExplainCardViewModel explainCardViewModel, ExplainCardPresenter explainCardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = explainCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(PromotionCardLoadOptUtils promotionCardLoadOptUtils, C2346411GmK c2346411GmK, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionCardLoadOptUtils;
        this.l0 = c2346411GmK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(PromotionCardProductRefreshHandler promotionCardProductRefreshHandler, PromotionCardProductRefreshHandler promotionCardProductRefreshHandler2, Function1<? super C0OP6, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = promotionCardProductRefreshHandler;
        this.l0 = promotionCardProductRefreshHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(QueryWithMsgCacheCardShowStrategy queryWithMsgCacheCardShowStrategy, QueryWithMsgCacheCardShowStrategy queryWithMsgCacheCardShowStrategy2, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = queryWithMsgCacheCardShowStrategy;
        this.l0 = queryWithMsgCacheCardShowStrategy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECMallFeedLynxOpenSchema eCMallFeedLynxOpenSchema, InterfaceC588280MvX interfaceC588280MvX, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCMallFeedLynxOpenSchema;
        this.l0 = interfaceC588280MvX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(NegFeedBackWidget negFeedBackWidget, C591410N1k c591410N1k, int i) {
        super(1);
        this.$t = i;
        this.l1 = negFeedBackWidget;
        this.l0 = c591410N1k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(PageCard pageCard, PageCard pageCard2, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = pageCard;
        this.l0 = pageCard2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ProductSubscribeActionHandler productSubscribeActionHandler, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = productSubscribeActionHandler;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECShopProductListBffResponseDTO eCShopProductListBffResponseDTO, C0NMQ c0nmq, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCShopProductListBffResponseDTO;
        this.l1 = c0nmq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter, ECShopProductCardGroupPresenter$adapter$1 eCShopProductCardGroupPresenter$adapter$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCShopProductCardGroupPresenter;
        this.l1 = eCShopProductCardGroupPresenter$adapter$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECStoreShortVideoPresenterNew eCStoreShortVideoPresenterNew, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCStoreShortVideoPresenterNew;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECStoreMomentViewModel eCStoreMomentViewModel, ECStoreParam eCStoreParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCStoreMomentViewModel;
        this.l0 = eCStoreParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(ShopFeedLynxCardDataSource shopFeedLynxCardDataSource, ShopFeedLynxCardDataSource shopFeedLynxCardDataSource2, C0NSU<AbstractC615760Nyl> c0nsu) {
        super(1);
        this.$t = c0nsu;
        this.l1 = shopFeedLynxCardDataSource;
        this.l0 = shopFeedLynxCardDataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(TabKitHybridTabFragment tabKitHybridTabFragment, TabKitHybridTabFragment tabKitHybridTabFragment2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = tabKitHybridTabFragment;
        this.l0 = tabKitHybridTabFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECWindowSubTabsPresenter eCWindowSubTabsPresenter, WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCWindowSubTabsPresenter;
        this.l0 = windowTabDataListResponseDTODeprecated;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECWindowTopInfoBarPresenter eCWindowTopInfoBarPresenter, C610040NpX c610040NpX, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCWindowTopInfoBarPresenter;
        this.l0 = c610040NpX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECWindowTabPresenter eCWindowTabPresenter, ToolBarView toolBarView, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCWindowTabPresenter;
        this.l0 = toolBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(BaseShopWindowDataSource baseShopWindowDataSource, BaseShopWindowDataSource<P, C> baseShopWindowDataSource2, InterfaceC607170Nku interfaceC607170Nku) {
        super(1);
        this.$t = interfaceC607170Nku;
        this.l1 = baseShopWindowDataSource;
        this.l0 = baseShopWindowDataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(IDLXBridgeMethod.Callback callback, ECMallPreloadResourceJsb eCMallPreloadResourceJsb, int i) {
        super(1);
        this.$t = i;
        this.l0 = callback;
        this.l1 = eCMallPreloadResourceJsb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ImageRequest imageRequest, C1886280z4p c1886280z4p, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageRequest;
        this.l0 = c1886280z4p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ILiveOuterService iLiveOuterService, LiveGiftAssetInitTask liveGiftAssetInitTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLiveOuterService;
        this.l1 = liveGiftAssetInitTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(DyliteDockBarBubbleHooker dyliteDockBarBubbleHooker, DyliteDockBarBubbleHooker dyliteDockBarBubbleHooker2, Pair<String, String> pair) {
        super(1);
        this.$t = pair;
        this.l1 = dyliteDockBarBubbleHooker;
        this.l0 = dyliteDockBarBubbleHooker2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(Padding padding, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = padding;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(WeakReference weakReference, WeakReference<Context> weakReference2, WeakReference<ECMallFeed> weakReference3) {
        super(1);
        this.$t = weakReference3;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(List list, List<C0NR5> list2, ECShopHorizonSortBarPresenter eCShopHorizonSortBarPresenter) {
        super(1);
        this.$t = eCShopHorizonSortBarPresenter;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Map map, Map<String, Object> map2, NativeLiveCard nativeLiveCard) {
        super(1);
        this.$t = nativeLiveCard;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Map map, Map<String, Object> map2, NativeVideoCard nativeVideoCard) {
        super(1);
        this.$t = nativeVideoCard;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super C0OAZ, Unit> function12, C0OAZ c0oaz) {
        super(1);
        this.$t = c0oaz;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super C619130OAa, Unit> function12, C619130OAa c619130OAa) {
        super(1);
        this.$t = c619130OAa;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super ECUIPromotion, Unit> function12, ExplainCardViewModel explainCardViewModel) {
        super(1);
        this.$t = explainCardViewModel;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super ECUIPromotion, Unit> function12, PromotionCardLoadOptUtils promotionCardLoadOptUtils) {
        super(1);
        this.$t = promotionCardLoadOptUtils;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super C587130Mtg, Unit> function12, ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper) {
        super(1);
        this.$t = eCMallFavoriteSectionHelper;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super ECCurrentPromotion, Unit> function12, ECShopHeaderLivePresenter eCShopHeaderLivePresenter) {
        super(1);
        this.$t = eCShopHeaderLivePresenter;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, ECUIPromotion eCUIPromotion) {
        super(1);
        this.$t = eCUIPromotion;
        this.l1 = objectRef;
        this.l0 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws Resources.NotFoundException {
        ((ExplainPlaybackVideoPresenter) aLambdaS487S0200000_14.l1).LLJLIL((C0OFQ) obj, (FrameLayout) aLambdaS487S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((ECCustomizedElementView) aLambdaS487S0200000_14.l0).setBackground(new BitmapDrawable(((ECCustomizedElementView) aLambdaS487S0200000_14.l1).getResources(), bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C0OAZ v = (C0OAZ) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        Function1 function1 = (Function1) aLambdaS487S0200000_14.l1;
        if (function1 != null) {
            function1.invoke((C619130OAa) aLambdaS487S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS487S0200000_14.l0;
        if (function1 != null) {
            function1.invoke((C0OAZ) aLambdaS487S0200000_14.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws Resources.NotFoundException {
        ((ExplainPlaybackVideoPresenter) aLambdaS487S0200000_14.l1).LLJLLL(true);
        ((ExplainPlaybackVideoPresenter) aLambdaS487S0200000_14.l1).LLJLIL((C0OFQ) obj, (FrameLayout) aLambdaS487S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PriceBuilder builder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((ECPromotionRollPriceView) aLambdaS487S0200000_14.l1).LIZJ(builder, (C0OIG) aLambdaS487S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PriceBuilder builder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((ECPromotionRollPriceView) aLambdaS487S0200000_14.l1).LIZJ(builder, (C0OIG) aLambdaS487S0200000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PluginHelper.reportPluginsEnter((C1033470ctK) aLambdaS487S0200000_14.l1, zBooleanValue);
        if (zBooleanValue) {
            ((Function0) aLambdaS487S0200000_14.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        C625210OXk c625210OXk;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        if (eCUIPromotion != null && (c625210OXk = (C625210OXk) aLambdaS487S0200000_14.l1) != null) {
            c625210OXk.LIZ();
        }
        Function1 function1 = (Function1) aLambdaS487S0200000_14.l0;
        if (function1 != null) {
            function1.invoke(eCUIPromotion);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        if (eCUIPromotion != null) {
            PromotionCardProductRefreshHandler promotionCardProductRefreshHandler = (PromotionCardProductRefreshHandler) aLambdaS487S0200000_14.l1;
            Function1 function1 = (Function1) aLambdaS487S0200000_14.l0;
            promotionCardProductRefreshHandler.LIZJ.LJFF(eCUIPromotion);
            if (function1 != null) {
                function1.invoke(eCUIPromotion);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        ((QueryWithMsgCacheCardShowStrategy) aLambdaS487S0200000_14.l1).LJIILLIIL(eCUIPromotion);
        Function1 function1 = (Function1) aLambdaS487S0200000_14.l0;
        if (function1 != null) {
            function1.invoke(eCUIPromotion);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ConcurrentHashMap resultMap = (ConcurrentHashMap) obj;
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        ((IDLXBridgeMethod.Callback) aLambdaS487S0200000_14.l0).invoke(resultMap);
        ((ECMallPreloadResourceJsb) aLambdaS487S0200000_14.l1).getClass();
        ECMallPreloadResourceJsb.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        IECNativeHomeHost iECNativeHomeHost;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((RefreshLayout) aLambdaS487S0200000_14.l0).finishRefresh(zBooleanValue);
        if (!zBooleanValue && (iECNativeHomeHost = ((ECMallFragment) aLambdaS487S0200000_14.l1).V0) != null) {
            iECNativeHomeHost.Jv();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        ((InterfaceC607170Nku) aLambdaS487S0200000_14.l0).onError("");
        ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZLLL.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Throwable th = (Throwable) obj;
        ((InterfaceC607170Nku) aLambdaS487S0200000_14.l0).onError("");
        ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZLLL.LIZIZ = false;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        IECRouterService iECRouterService = (IECRouterService) obj;
        if (iECRouterService != null) {
            IECRouterService.DefaultImpls.open$default(iECRouterService, (Activity) aLambdaS487S0200000_14.l0, (Uri) aLambdaS487S0200000_14.l1, false, false, 8, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        InterfaceC620130ODw it = (InterfaceC620130ODw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ((RecyclerView.LayoutManager) aLambdaS487S0200000_14.l0, (View) aLambdaS487S0200000_14.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C0OKJ it = (C0OKJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZIZ((RecyclerView.LayoutManager) aLambdaS487S0200000_14.l0, (View) aLambdaS487S0200000_14.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        SkuRestoreState restoreState;
        SkuShowAndDismissState skuShowAndDismissState = (SkuShowAndDismissState) obj;
        if (skuShowAndDismissState != null && (restoreState = skuShowAndDismissState.getRestoreState()) != null) {
            ((PromotionJumpDispatcher) aLambdaS487S0200000_14.l1).LIZLLL.updateSkuRestoreStateMap(((PromotionParams) aLambdaS487S0200000_14.l0).a.getPromotionId(), restoreState.getSelectSkuKeys(), restoreState.getProductCount());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C0OXX c0oxxLIZIZ;
        Throwable th = (Throwable) obj;
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS487S0200000_14.l0;
        if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("req_get_fail", th.getMessage(), false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        InterfaceC623870OSg interfaceC623870OSg = (InterfaceC623870OSg) aLambdaS487S0200000_14.l1;
        if (interfaceC623870OSg != null) {
            String URL_LIVE_PROMOTION_LIST_PAGE_GET = C0OYD.LJIIJ;
            Intrinsics.checkNotNullExpressionValue(URL_LIVE_PROMOTION_LIST_PAGE_GET, "URL_LIVE_PROMOTION_LIST_PAGE_GET");
            interfaceC623870OSg.onFailure(URL_LIVE_PROMOTION_LIST_PAGE_GET, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String promotionId;
        C0OHI setState = (C0OHI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0OHG c0ohg = setState.LIZIZ;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS487S0200000_14.l1;
        String fragmentId = null;
        if (eCUIPromotion != null) {
            promotionId = eCUIPromotion.getPromotionId();
        } else {
            promotionId = null;
        }
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo = (ExplainPlaybackVideoInfo) aLambdaS487S0200000_14.l0;
        if (explainPlaybackVideoInfo != null) {
            fragmentId = explainPlaybackVideoInfo.getFragmentId();
        }
        c0ohg.getClass();
        return C0OHI.LIZ(setState, false, new C0OHG(0, false, true, true, 1, promotionId, fragmentId), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECLynxCardHolder holder = (ECLynxCardHolder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ECHybridListAdapter eCHybridListAdapter = (ECHybridListAdapter) aLambdaS487S0200000_14.l1;
        String str = ((C589350MxG) aLambdaS487S0200000_14.l0).LIZ;
        eCHybridListAdapter.getClass();
        String strLLLLL = ECHybridListAdapter.LLLLL(str);
        HashMap<String, Stack<ECLynxCardHolder>> map = ((ECHybridListAdapter) aLambdaS487S0200000_14.l1).h;
        Stack<ECLynxCardHolder> stack = map.get(strLLLLL);
        if (stack != null) {
            stack.add(holder);
        } else {
            Stack<ECLynxCardHolder> stack2 = new Stack<>();
            stack2.add(holder);
            map.put(strLLLLL, stack2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C620380OEv c620380OEv = (C620380OEv) obj;
        if (c620380OEv != null) {
            ExplainPlaybackAuthorInfoPresenter explainPlaybackAuthorInfoPresenter = (ExplainPlaybackAuthorInfoPresenter) aLambdaS487S0200000_14.l1;
            FrameLayout frameLayout = (FrameLayout) aLambdaS487S0200000_14.l0;
            C1104204Dl c1104204Dl = new C1104204Dl(explainPlaybackAuthorInfoPresenter.getQContext().context(), explainPlaybackAuthorInfoPresenter.LLJJL());
            String str = c620380OEv.LIZ;
            if (str != null) {
                c1104204Dl.setTextAndVisible(str);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
            layoutParams.gravity = 8388613;
            frameLayout.addView(c1104204Dl, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((ExplainPlaybackBottomCartPresenter) aLambdaS487S0200000_14.l1).getQuery().gone();
        } else {
            ((ExplainPlaybackBottomCartPresenter) aLambdaS487S0200000_14.l1).getQuery().visible();
            C0OG0 c0og0 = C0OG0.LIZ;
            C0OG0.LJIIIZ((BtmModel) aLambdaS487S0200000_14.l0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            ExplainPlaybackBottomPresenter explainPlaybackBottomPresenter = (ExplainPlaybackBottomPresenter) aLambdaS487S0200000_14.l1;
            VideoPlaybackSeekBar videoPlaybackSeekBar = (VideoPlaybackSeekBar) aLambdaS487S0200000_14.l0;
            ((TextView) explainPlaybackBottomPresenter.getQuery().find(R.id.egy).view()).setText(ExplainPlaybackUtils.LIZJ(num.intValue(), explainPlaybackBottomPresenter.getQContext().context()));
            videoPlaybackSeekBar.setMax(num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setSuffixText((String) ((Ref.ObjectRef) aLambdaS487S0200000_14.l1).element);
        it.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(((ECUIPromotion) aLambdaS487S0200000_14.l0).price)));
        it.setPrefixText(((ECUIPromotion) aLambdaS487S0200000_14.l0).priceHeader);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(((ECUIPromotion) aLambdaS487S0200000_14.l1).campaign.preSaleData.getDepositPrice()));
        it.setPrefixText(((PriceView) aLambdaS487S0200000_14.l0).getContext().getResources().getString(R.string.__res_0x7f1127b1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).g.LIZLLL(new C0OUE((View) aLambdaS487S0200000_14.l0, 1, new ALambdaS201S0101000_14(((Number) obj).intValue(), (LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1, 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).g.LIZLLL(new C0OUE((View) aLambdaS487S0200000_14.l0, 0, new ALambdaS201S0101000_14((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1, ((Number) obj).intValue(), 1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ((C2346411GmK) aLambdaS487S0200000_14.l0).el1().getValue().LJI();
        ((C0OXC) aLambdaS487S0200000_14.l1).LIZJ = false;
        Function1<? super ECUIPromotion, Unit> function1 = ((C0OXC) aLambdaS487S0200000_14.l1).LIZLLL;
        if (function1 != null) {
            function1.invoke(null);
        }
        ((C0OXC) aLambdaS487S0200000_14.l1).LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ExplainCardViewModel) aLambdaS487S0200000_14.l0).f6870t = null;
        ((ExplainCardPresenter) aLambdaS487S0200000_14.l1).c = Long.valueOf(System.currentTimeMillis());
        ((ExplainCardPresenter) aLambdaS487S0200000_14.l1).getQContext().getUiManager().setVisibility(ExplainCardUIModule.class, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECLivePerformanceMonitor value;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ((Function1) aLambdaS487S0200000_14.l0).invoke((ECUIPromotion) obj);
        boolean z = C0OXB.LJIIIZ;
        if (C0OXB.LJIIIZ) {
            PromotionCardLoadOptUtils promotionCardLoadOptUtils = (PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1;
            InterfaceC20298514Nw interfaceC20298514Nw = promotionCardLoadOptUtils.LIZJ;
            C2346411GmK c2346411GmK = promotionCardLoadOptUtils.LJIIJ;
            if (c2346411GmK != null && (interfaceC1702306eoEl1 = c2346411GmK.el1()) != null) {
                value = interfaceC1702306eoEl1.getValue();
            } else {
                value = null;
            }
            interfaceC20298514Nw.LIZ(value, ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJ, ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJFF);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LIZJ.LIZIZ(((C2346411GmK) aLambdaS487S0200000_14.l0).el1().getValue());
        ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LIZLLL = false;
        Function1<? super ECUIPromotion, Unit> function1 = ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJIIIZ;
        if (function1 != null) {
            function1.invoke(null);
        }
        ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJIIIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECHybridListVO origin = (ECHybridListVO) obj;
        Intrinsics.checkNotNullParameter(origin, "origin");
        ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
        ECHybridListVO eCHybridListVOLIZ = (ECHybridListVO) aLambdaS487S0200000_14.l0;
        if (eCHybridListVOLIZ == null) {
            eCHybridListVOLIZ = C582410Mm4.LIZ(((ECMallFragment) aLambdaS487S0200000_14.l1).getContext(), ((ECMallFragment) aLambdaS487S0200000_14.l1).IV());
        }
        companion.getClass();
        ECHybridListDTO.Companion.LIZ(origin, eCHybridListVOLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String actionInfo = (String) obj;
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        ((Map) aLambdaS487S0200000_14.l0).put("action", actionInfo);
        ((Map) aLambdaS487S0200000_14.l0).put("immediate_notify_native_wind_vane_end", 1);
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.requestQueryRecommend", ((NativeLiveCard) aLambdaS487S0200000_14.l1).P2, (Map) aLambdaS487S0200000_14.l0, false, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String actionInfo = (String) obj;
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        ((Map) aLambdaS487S0200000_14.l0).put("action", actionInfo);
        ((Map) aLambdaS487S0200000_14.l0).put("immediate_notify_native_wind_vane_end", 1);
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.requestQueryRecommend", ((NativeVideoCard) aLambdaS487S0200000_14.l1).b1, (Map) aLambdaS487S0200000_14.l0, false, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        PageCard pageCard = (PageCard) aLambdaS487S0200000_14.l1;
        Function0<Unit> function0 = pageCard.LJII;
        if (function0 != null) {
            List list = (List) aLambdaS487S0200000_14.l0;
            function0.invoke();
            pageCard.LJIIL.LIZ(false, false);
            Lazy lazy = ECMallLogUtil.LIZ;
            C589360MxH c589360MxH = C589360MxH.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pagecard asyncGetDynamicParams timeout : ");
            sb.append(list);
            ECMallLogUtil.LIZLLL(c589360MxH, StringBuilderCache.release(sb));
        }
        ((PageCard) aLambdaS487S0200000_14.l1).LJII = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C587130Mtg it = (C587130Mtg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS487S0200000_14.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        C587240Mtr c587240MtrLJIILJJIL = ((ECMallFavoriteSectionHelper) aLambdaS487S0200000_14.l1).LJIILJJIL();
        String requestKey = it.LIZLLL;
        c587240MtrLJIILJJIL.getClass();
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        CompletableDeferred<Object> completableDeferred = c587240MtrLJIILJJIL.LIZ.get(requestKey);
        if (completableDeferred != null) {
            Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        }
        c587240MtrLJIILJJIL.LIZ.remove(requestKey);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECAskExplainResponse eCAskExplainResponse = (ECAskExplainResponse) obj;
        if (eCAskExplainResponse != null && eCAskExplainResponse.statusCode == 0) {
            Context context = (Context) aLambdaS487S0200000_14.l0;
            C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context, R.string.__res_0x7f1128a6));
            ((Function1) aLambdaS487S0200000_14.l1).invoke(Long.valueOf(eCAskExplainResponse.getUserCount()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Throwable th = (Throwable) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(((ShopFeedLynxCardDataSource) aLambdaS487S0200000_14.l1).LJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadInitial nativeError, msg:");
        sb.append(th.getMessage());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C0NSU c0nsu = (C0NSU) aLambdaS487S0200000_14.l0;
        ErrorDomain.NATIVE.getCode();
        ErrorCode.NATIVE_COMMON.getCode();
        th.getMessage();
        c0nsu.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C0OSP<?> c0ospLIZ;
        ECPromotionCheckResponse it = (ECPromotionCheckResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECCheckAction action = it.getAction();
        if (action != null && (c0ospLIZ = C0OSF.LIZ(action)) != null) {
            Context context = (Context) aLambdaS487S0200000_14.l0;
            PromotionParams promotionParams = (PromotionParams) aLambdaS487S0200000_14.l1;
            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
            C623880OSh.LIZ().LIZ().LIZ(context, c0ospLIZ, promotionParams, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String categoryId = (String) obj;
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        ((ECWindowSubTabsPresenter) aLambdaS487S0200000_14.l1).a0().il1();
        return Long.valueOf(C609960NpP.LIZIZ(((ECWindowSubTabsPresenter) aLambdaS487S0200000_14.l1).a0().i.getLifecycleMonitorId(), Intrinsics.areEqual(categoryId, ((WindowTabDataListResponseDTODeprecated) aLambdaS487S0200000_14.l0).getTargetSelectCategoryId())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LoginUtil loginUtil = LoginUtil.INSTANCE;
        String queryParameter = ((Uri) aLambdaS487S0200000_14.l1).getQueryParameter("enter_from");
        if (queryParameter == null) {
            queryParameter = "click_open_url";
        }
        String queryParameter2 = ((Uri) aLambdaS487S0200000_14.l1).getQueryParameter("enter_method");
        if (queryParameter2 == null) {
            queryParameter2 = "open_url";
        }
        loginUtil.checkLogin(activity, queryParameter, queryParameter2, new ALambdaS539S0200000_14((Uri) aLambdaS487S0200000_14.l1, (Context) aLambdaS487S0200000_14.l0, 132));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Throwable th = (Throwable) obj;
        ((InterfaceC607170Nku) aLambdaS487S0200000_14.l0).onError("");
        ((InterfaceC607050Nki) ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZIZ.LIZIZ()).setExtensionCardParam(null);
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        SkuRestoreState restoreState;
        SkuShowAndDismissState skuShowAndDismissState = (SkuShowAndDismissState) obj;
        if (skuShowAndDismissState != null && (restoreState = skuShowAndDismissState.getRestoreState()) != null) {
            ((PromotionJumpDispatcher) aLambdaS487S0200000_14.l1).LIZLLL.updateSkuRestoreStateMap(((PromotionParams) aLambdaS487S0200000_14.l0).a.getPromotionId(), restoreState.getSelectSkuKeys(), restoreState.getProductCount());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        IIMPluginService iIMPluginService = (IIMPluginService) obj;
        if (iIMPluginService == null) {
            C524400Kah.LIZJ("addFractionListener#pluginInstallationFailed");
            InterfaceC595130NFs interfaceC595130NFs = (InterfaceC595130NFs) aLambdaS487S0200000_14.l1;
            if (interfaceC595130NFs != null) {
                interfaceC595130NFs.onFailure();
            }
        } else {
            iIMPluginService.registerFractionEventListener((IFractionEventListener) aLambdaS487S0200000_14.l0);
            InterfaceC595130NFs interfaceC595130NFs2 = (InterfaceC595130NFs) aLambdaS487S0200000_14.l1;
            if (interfaceC595130NFs2 != null) {
                interfaceC595130NFs2.onSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        if (((Boolean) obj).booleanValue() && C192000hn.LIZ) {
            ((ILiveOuterService) aLambdaS487S0200000_14.l0).initGiftResourceCache();
            Disposable disposable = ((LiveGiftAssetInitTask) aLambdaS487S0200000_14.l1).a;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Integer num = (Integer) obj;
        ViewGroup.LayoutParams layoutParams = ((View) aLambdaS487S0200000_14.l1).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            KMutableProperty1 kMutableProperty1 = (KMutableProperty1) aLambdaS487S0200000_14.l0;
            Intrinsics.checkNotNull(num);
            kMutableProperty1.set(layoutParams, num);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aLambdaS487S0200000_14.l1, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        String str;
        C616100NzJ c616100NzJ;
        C621970OKy tryReportImageSetDuration = (C621970OKy) obj;
        Intrinsics.checkNotNullParameter(tryReportImageSetDuration, "$this$tryReportImageSetDuration");
        if (ECAppInfoService.INSTANCE.isLegou()) {
            AtomicBoolean atomicBoolean = C616090NzI.LIZ;
            ImageRequest imageRequest = (ImageRequest) aLambdaS487S0200000_14.l1;
            C1886280z4p c1886280z4p = (C1886280z4p) aLambdaS487S0200000_14.l0;
            long j = 0;
            if (C616090NzI.LJIIJ && imageRequest != null) {
                String string = imageRequest.getSourceUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (c1886280z4p == null || (str = c1886280z4p.LIZIZ) == null) {
                    str = "";
                }
                if (!C616090NzI.LJIIIZ.contains(str)) {
                    str = "ec_na_mall_other";
                }
                ConcurrentHashMap<String, C616100NzJ> concurrentHashMap = C616090NzI.LJFF.get(str);
                if (concurrentHashMap != null && (c616100NzJ = concurrentHashMap.get(string)) != null) {
                    j = c616100NzJ.LIZ;
                }
            }
            JSONObject jSONObject = tryReportImageSetDuration.LIZIZ;
            if (jSONObject != null) {
                jSONObject.put("ec_after_first_screen_duration", j);
            }
        }
        ECMonitorService.Companion.monitorEvent("ecom_set_image_monitor", tryReportImageSetDuration.LIZ, tryReportImageSetDuration.LIZIZ, tryReportImageSetDuration.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String minSupportAppVersion;
        Map<String, ECHybridNetworkDTO> apiKey2NetworkDTOMap;
        ECHybridConfigDTO eCHybridConfigDTO = (ECHybridConfigDTO) obj;
        if (eCHybridConfigDTO != null && (minSupportAppVersion = eCHybridConfigDTO.getMinSupportAppVersion()) != null) {
            ECHybridDataEngine eCHybridDataEngine = (ECHybridDataEngine) aLambdaS487S0200000_14.l1;
            eCHybridDataEngine.LJIIIZ = eCHybridConfigDTO;
            ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = eCHybridDataEngine.LJIIJJI();
            if (eCHybridApiConfigDTOLJIIJJI != null && (apiKey2NetworkDTOMap = eCHybridApiConfigDTOLJIIJJI.getApiKey2NetworkDTOMap()) != null) {
                ((ECHybridDataEngine) aLambdaS487S0200000_14.l1).LJI.LJIIIIZZ(apiKey2NetworkDTOMap);
            }
            if (C02AD.LIZ(((ECHybridDataEngine) aLambdaS487S0200000_14.l1).LIZLLL, minSupportAppVersion) >= 0) {
                ((Function2) aLambdaS487S0200000_14.l0).invoke(Boolean.TRUE, null);
            } else {
                Function2 function2 = (Function2) aLambdaS487S0200000_14.l0;
                Boolean bool = Boolean.FALSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minVersion is: ");
                sb.append(minSupportAppVersion);
                sb.append(", appVersion is: ");
                sb.append(((ECHybridDataEngine) aLambdaS487S0200000_14.l1).LIZLLL);
                function2.invoke(bool, new Throwable(StringBuilderCache.release(sb)));
            }
        } else {
            ((Function2) aLambdaS487S0200000_14.l0).invoke(Boolean.FALSE, new Throwable("illegal gecko data"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PageParams pageParams;
        AbstractC623850OSe abstractC623850OSe;
        String roomId;
        String roomUniqueKey;
        String roomId2;
        String roomUniqueKey2;
        if (!((Boolean) obj).booleanValue() && (pageParams = (PageParams) ((PromotionParams) aLambdaS487S0200000_14.l1).getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class))) != null && (abstractC623850OSe = pageParams.d) != null && Intrinsics.areEqual(abstractC623850OSe, C624000OSt.LIZIZ)) {
            LiveRoomParams liveRoomParams = (LiveRoomParams) aLambdaS487S0200000_14.l0;
            ECLogService.INSTANCE.tag("LiveAddCart").i("clear cart loc for search card add cart");
            if (liveRoomParams != null) {
                roomId = liveRoomParams.getRoomId();
                roomUniqueKey = liveRoomParams.getRoomUniqueKey();
            } else {
                roomId = null;
                roomUniqueKey = null;
            }
            ControllerCenter.LJIIIIZZ(roomId, roomUniqueKey).LLJJIJIIJIL(null);
            if (liveRoomParams != null) {
                roomId2 = liveRoomParams.getRoomId();
                roomUniqueKey2 = liveRoomParams.getRoomUniqueKey();
            } else {
                roomId2 = null;
                roomUniqueKey2 = null;
            }
            ControllerCenter.LJIIIIZZ(roomId2, roomUniqueKey2).LLJJIJIL(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        List<String> listLIZJ;
        Long l = (Long) obj;
        C0ADD c0add = ((ECCustomizedElementView.LoopTextView) aLambdaS487S0200000_14.l0).a;
        if (c0add != null && (listLIZJ = c0add.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            final ECCustomizedElementView.LoopTextView loopTextView = (ECCustomizedElementView.LoopTextView) aLambdaS487S0200000_14.l0;
            ECCustomizedElementView eCCustomizedElementView = (ECCustomizedElementView) aLambdaS487S0200000_14.l1;
            if (l.longValue() >= listLIZJ.size()) {
                Disposable disposable = loopTextView.b;
                if (disposable != null) {
                    InterfaceC623690ORo disposableContext = eCCustomizedElementView.getDisposableContext();
                    Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
                    disposableContext.remove(disposable);
                }
            } else {
                loopTextView.setText((CharSequence) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, (int) l.longValue()));
                if (l.longValue() == listLIZJ.size() - 1) {
                    loopTextView.animate().scaleX(1.2f).scaleY(1.2f).setDuration(200L).withEndAction(new Runnable() { // from class: X.07kN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            loopTextView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
                        }
                    }).start();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        final int i;
        Function3 eCScrollProductCardPresenter$onBind$2$2;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View view = ((ECScrollProductCardPresenter) aLambdaS487S0200000_14.l1).getQuery().find(R.id.wm__res_0x7f0a9433).view();
        C2330211G3c.LIZLLL((AbsECScrollProductCardBaseVideModel) aLambdaS487S0200000_14.l0, new C0OHO(true));
        if (zBooleanValue) {
            i = 8;
            eCScrollProductCardPresenter$onBind$2$2 = new ECScrollProductCardPresenter$onBind$2$1((ECScrollProductCardPresenter) aLambdaS487S0200000_14.l1);
        } else {
            i = 0;
            eCScrollProductCardPresenter$onBind$2$2 = new ECScrollProductCardPresenter$onBind$2$2((ECScrollProductCardPresenter) aLambdaS487S0200000_14.l1);
        }
        final ECScrollProductCardPresenter eCScrollProductCardPresenter = (ECScrollProductCardPresenter) aLambdaS487S0200000_14.l1;
        eCScrollProductCardPresenter$onBind$2$2.invoke(view, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter$onBind$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!zBooleanValue) {
                    eCScrollProductCardPresenter.getQContext().getUiManager().setVisibility(ECContainerUIModule.class, i);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS8S0211000_14(zBooleanValue, (ECScrollProductCardPresenter) aLambdaS487S0200000_14.l1, i, (AbsECScrollProductCardBaseVideModel) aLambdaS487S0200000_14.l0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        int i;
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            i = R.string.__res_0x7f11285f;
            i2 = R.drawable.__res_0x7f0819e1;
        } else {
            i = R.string.__res_0x7f11285e;
            i2 = R.drawable.__res_0x7f0819e0;
        }
        ((ECTopButtonUIPresenter) aLambdaS487S0200000_14.l1).getQuery().find(R.id.tv_text).text(PluginResourcesKt.string(((ECTopButtonUIPresenter) aLambdaS487S0200000_14.l1).getQContext().context(), i));
        ((ECTopButtonUIPresenter) aLambdaS487S0200000_14.l1).getQuery().find(R.id.iv_icon).image(PluginResourcesKt.drawable(((ECTopButtonUIPresenter) aLambdaS487S0200000_14.l1).getQContext().context(), i2));
        ((AbsECScrollProductCardBaseVideModel) aLambdaS487S0200000_14.l0).k.onChangeFold(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            ExplainPlaybackBottomPresenter explainPlaybackBottomPresenter = (ExplainPlaybackBottomPresenter) aLambdaS487S0200000_14.l1;
            num.intValue();
            if ((!explainPlaybackBottomPresenter.b) && num != null) {
                ExplainPlaybackBottomPresenter explainPlaybackBottomPresenter2 = (ExplainPlaybackBottomPresenter) aLambdaS487S0200000_14.l1;
                VideoPlaybackSeekBar videoPlaybackSeekBar = (VideoPlaybackSeekBar) aLambdaS487S0200000_14.l0;
                int iIntValue = num.intValue();
                ((TextView) explainPlaybackBottomPresenter2.getQuery().find(R.id.egx).view()).setText(ExplainPlaybackUtils.LIZJ(iIntValue, explainPlaybackBottomPresenter2.getQContext().context()));
                videoPlaybackSeekBar.setProgress(iIntValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(view), "a1.b0715.c9204.d10885");
        PromotionParams promotionParams = (PromotionParams) ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJJL().hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory((ECUIPromotion) aLambdaS487S0200000_14.l0));
        IPromotionJumpDispatcher iPromotionJumpDispatcher = ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJJL().q;
        if (iPromotionJumpDispatcher != null) {
            iPromotionJumpDispatcher.LIZJ(promotionParams, "blank", true, "a1.b0715.c9204.d10885", null, view, false);
        }
        IPromotionJumpDispatcher iPromotionJumpDispatcher2 = ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJJL().q;
        if (iPromotionJumpDispatcher2 != null) {
            iPromotionJumpDispatcher2.LJII(((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).getQContext().context(), "blank", promotionParams, btmModelLIZLLL, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPrefixText(null);
        String strLJIIIIZZ = C0OP7.LJIIIIZZ(((C623220OPt) aLambdaS487S0200000_14.l0).LIZIZ());
        String str = "";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        it.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(strLJIIIIZZ)));
        StringBuilder sb = (StringBuilder) aLambdaS487S0200000_14.l1;
        String strLIZJ = ((C623220OPt) aLambdaS487S0200000_14.l0).LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        sb.append(str);
        it.setPriceInString(((C623220OPt) aLambdaS487S0200000_14.l0).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C624470OUo c624470OUo = (C624470OUo) obj;
        boolean z = C0OXC.LJFF;
        if (!C0OXC.LJII) {
            ((C2346411GmK) aLambdaS487S0200000_14.l0).el1().getValue().LJI();
            ((C0OXC) aLambdaS487S0200000_14.l1).LIZJ = false;
            ((C0OXC) aLambdaS487S0200000_14.l1).LIZ = C0OP7.LJI(C0OP7.LIZJ(c624470OUo.LIZ), Boolean.TRUE);
            ((C0OXC) aLambdaS487S0200000_14.l1).LIZIZ = true;
            C0OXC c0oxc = (C0OXC) aLambdaS487S0200000_14.l1;
            Function1<? super ECUIPromotion, Unit> function1 = c0oxc.LIZLLL;
            if (function1 != null) {
                function1.invoke(c0oxc.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) obj;
        boolean z = C0OXC.LJFF;
        if (!C0OXC.LJII) {
            ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LIZJ.LIZIZ(((C2346411GmK) aLambdaS487S0200000_14.l0).el1().getValue());
            ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LIZLLL = false;
            ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJI = C0OP7.LJI(C0OP7.LIZJ(eCCurrentPromotion), Boolean.TRUE);
            ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJII = true;
            Function1<? super ECUIPromotion, Unit> function1 = ((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJIIIZ;
            if (function1 != null) {
                function1.invoke(((PromotionCardLoadOptUtils) aLambdaS487S0200000_14.l1).LJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        String str;
        BaseViewHolder holder = (BaseViewHolder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ECLynxCardHolder) {
            C588390Mvi c588390Mvi = ((ECLynxCardHolder) holder).z;
            if (c588390Mvi.LIZ == ECLynxCardHolder.LoadState.FAILED && ((str = c588390Mvi.LIZIZ) == null || StringsKt__StringsKt.isBlank(str))) {
                ((C588100MvF) aLambdaS487S0200000_14.l0).LIZ++;
            }
        }
        if (((C588100MvF) aLambdaS487S0200000_14.l0).LIZ >= 20) {
            ECMallFeed eCMallFeed = ((ECMallFeedComponent) aLambdaS487S0200000_14.l1).n;
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = eCMallFeed.LJJJJLL;
            ECHybridListEngine eCHybridListEngine = eCMallFeed.LJJIL;
            Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
            eCMallFavoriteSectionHelper.getClass();
            ECMallFavoriteSectionHelper.LJJII(eCHybridListEngine, 2, 0);
            ((ECMallFeedComponent) aLambdaS487S0200000_14.l1).E = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Map<String, ? extends Object> map;
        String str;
        boolean z;
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            ECMallFeedLynxOpenSchema eCMallFeedLynxOpenSchema = (ECMallFeedLynxOpenSchema) aLambdaS487S0200000_14.l1;
            InterfaceC588280MvX interfaceC588280MvX = (InterfaceC588280MvX) aLambdaS487S0200000_14.l0;
            Object obj2 = map.get("schema");
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                eCMallFeedLynxOpenSchema.getClass();
                interfaceC588280MvX.LIZIZ(-1);
            } else {
                eCMallFeedLynxOpenSchema.getClass();
                interfaceC588280MvX.LIZIZ(1);
                if (!eCMallFeedLynxOpenSchema.LIZJ.LJI(null, map, "use_white_board").getFirst().booleanValue()) {
                    interfaceC588280MvX.LIZIZ(-1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Map params = (Map) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = (Context) ((WeakReference) aLambdaS487S0200000_14.l0).get();
        ECMallFeed eCMallFeed = (ECMallFeed) ((WeakReference) aLambdaS487S0200000_14.l1).get();
        if (context != null && eCMallFeed != null) {
            C584940Mq9 c584940Mq9 = (C584940Mq9) new WeakReference(new C584940Mq9(context, eCMallFeed)).get();
            if (c584940Mq9 == null) {
                return new LinkedHashMap();
            }
            return new C0N04(c584940Mq9).LJII(null, params);
        }
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        WindowV2ProductListResponseDTO windowV2ProductListResponseDTO = (WindowV2ProductListResponseDTO) obj;
        if (windowV2ProductListResponseDTO.getStatusCode() != 0) {
            C0NSW c0nsw = (C0NSW) aLambdaS487S0200000_14.l0;
            WindowErrorDomain.NET.getCode();
            windowV2ProductListResponseDTO.getStatusCode();
            windowV2ProductListResponseDTO.getStatusMsg();
            c0nsw.LIZIZ.postValue(WindowLoadStatus.InitializeError);
        } else {
            C0NT0 c0nt0 = WindowV2ProductListResponseVO.Companion;
            Intrinsics.checkNotNull(windowV2ProductListResponseDTO);
            c0nt0.getClass();
            WindowV2ProductListResponseVO windowV2ProductListResponseVOLIZ = C0NT0.LIZ(windowV2ProductListResponseDTO, true);
            if (!windowV2ProductListResponseVOLIZ.getProducts().isEmpty()) {
                WindowSearchProductListDataSource windowSearchProductListDataSource = (WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1;
                int i = windowSearchProductListDataSource.LJIIIZ;
                if ((i & 1) == 1 && (i & 2) != 2) {
                    windowSearchProductListDataSource.LJIIIZ = i | 2;
                    windowSearchProductListDataSource.LJIIJ = new C04FL(true, true);
                }
                ((WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1).LJIILL(windowV2ProductListResponseVOLIZ, (C0NSW) aLambdaS487S0200000_14.l0, false);
            } else {
                ((C0NSW) aLambdaS487S0200000_14.l0).LIZ(0, new ArrayList());
            }
            ((WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(Long.valueOf(windowV2ProductListResponseVOLIZ.getCursor()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        StoreV2ProductListResponseDTO storeV2ProductListResponseDTO = (StoreV2ProductListResponseDTO) obj;
        if (storeV2ProductListResponseDTO.getStatusCode() != 0) {
            C0NSU c0nsu = (C0NSU) aLambdaS487S0200000_14.l0;
            ErrorDomain.NET.getCode();
            storeV2ProductListResponseDTO.getStatusCode();
            storeV2ProductListResponseDTO.getStatusMsg();
            c0nsu.LIZIZ();
        } else {
            C598270NRu c598270NRu = StoreV2ProductListResponseVO.Companion;
            Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
            StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ = C598270NRu.LIZ(c598270NRu, storeV2ProductListResponseDTO);
            ((ShopAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
            ((ShopAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIILL(storeV2ProductListResponseVOLIZ, (C0NSU) aLambdaS487S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        StoreV2ProductListResponseDTO storeV2ProductListResponseDTO = (StoreV2ProductListResponseDTO) obj;
        if (storeV2ProductListResponseDTO.getStatusCode() != 0) {
            ((C0NS3) aLambdaS487S0200000_14.l0).LIZIZ();
        } else {
            C598270NRu c598270NRu = StoreV2ProductListResponseVO.Companion;
            Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
            StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ = C598270NRu.LIZ(c598270NRu, storeV2ProductListResponseDTO);
            Function1<StoreV2ProductListResponseVO, Unit> function1 = ((ShopAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIIZ;
            if (function1 != null) {
                function1.invoke(storeV2ProductListResponseVOLIZ);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(storeV2ProductListResponseVOLIZ.getProducts());
            ((C0NS3) aLambdaS487S0200000_14.l0).LIZ(arrayList);
            ((ShopAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setHasMore(storeV2ProductListResponseVOLIZ.getHasMore());
            ((ShopAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) obj;
        if (eCCurrentPromotion.statusCode == 0) {
            List<ECPromotion> promotions = eCCurrentPromotion.promotions;
            Intrinsics.checkNotNullExpressionValue(promotions, "promotions");
            ECShopHeaderLivePresenter eCShopHeaderLivePresenter = (ECShopHeaderLivePresenter) aLambdaS487S0200000_14.l1;
            for (ECPromotion eCPromotion : promotions) {
                eCPromotion.detailUrl = eCShopHeaderLivePresenter.M0(eCPromotion.detailUrl, eCShopHeaderLivePresenter.U0("live_cell_card"));
                eCPromotion.directlyJumpUrl = eCShopHeaderLivePresenter.M0(eCPromotion.directlyJumpUrl, eCShopHeaderLivePresenter.U0("live_cell_card"));
            }
            ((Function1) aLambdaS487S0200000_14.l0).invoke(eCCurrentPromotion);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) obj;
        if (eCCurrentPromotion.statusCode == 0) {
            List<ECPromotion> promotions = eCCurrentPromotion.promotions;
            Intrinsics.checkNotNullExpressionValue(promotions, "promotions");
            ECShopHeaderPreviewGroupPresenter eCShopHeaderPreviewGroupPresenter = (ECShopHeaderPreviewGroupPresenter) aLambdaS487S0200000_14.l1;
            for (ECPromotion eCPromotion : promotions) {
                eCPromotion.detailUrl = eCShopHeaderPreviewGroupPresenter.LLJZ(eCPromotion.detailUrl, eCShopHeaderPreviewGroupPresenter.LLL("live_cell_card"));
                eCPromotion.directlyJumpUrl = eCShopHeaderPreviewGroupPresenter.LLJZ(eCPromotion.directlyJumpUrl, eCShopHeaderPreviewGroupPresenter.LLL("live_cell_card"));
            }
            ((Function1) aLambdaS487S0200000_14.l0).invoke(eCCurrentPromotion);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount;
        String strLIZIZ;
        ((Number) obj).intValue();
        WeakReference<LottieAnimationViewWithPlayCount> weakReference = ((ECShopGuessLikeCardGroupPresenter) aLambdaS487S0200000_14.l0).LLLFFI().u;
        if (weakReference != null && (lottieAnimationViewWithPlayCount = weakReference.get()) != null) {
            ECShopGuessLikeCardGroupPresenter eCShopGuessLikeCardGroupPresenter = (ECShopGuessLikeCardGroupPresenter) aLambdaS487S0200000_14.l0;
            InterfaceC605890Niq interfaceC605890Niq = eCShopGuessLikeCardGroupPresenter.i.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC605730Nia.class));
            if (!(interfaceC605890Niq instanceof InterfaceC605730Nia)) {
                interfaceC605890Niq = null;
            }
            InterfaceC605730Nia interfaceC605730Nia = (InterfaceC605730Nia) interfaceC605890Niq;
            if (interfaceC605730Nia != null && (strLIZIZ = interfaceC605730Nia.LIZIZ()) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCShopGuessLikeCardGroupPresenter.getView(), R.id.y7g);
                int i = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZ(eCShopGuessLikeCardGroupPresenter.getQContext().context(), strLIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, lottieAnimationViewWithPlayCount);
            }
        } else {
            UIUtils.displayToast(((ECShopGuessLikeCardGroupPresenter) aLambdaS487S0200000_14.l0).getQContext().context(), ResUtilKt.getString(R.string.__res_0x7f112941));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount;
        String strLIZIZ;
        ((Number) obj).intValue();
        WeakReference<LottieAnimationViewWithPlayCount> weakReference = ((ECShopProductCardGroupPresenter) aLambdaS487S0200000_14.l0).LLLFFI().u;
        if (weakReference != null && (lottieAnimationViewWithPlayCount = weakReference.get()) != null) {
            ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter = (ECShopProductCardGroupPresenter) aLambdaS487S0200000_14.l0;
            InterfaceC605890Niq interfaceC605890Niq = eCShopProductCardGroupPresenter.i.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC605730Nia.class));
            if (!(interfaceC605890Niq instanceof InterfaceC605730Nia)) {
                interfaceC605890Niq = null;
            }
            InterfaceC605730Nia interfaceC605730Nia = (InterfaceC605730Nia) interfaceC605890Niq;
            if (interfaceC605730Nia != null && (strLIZIZ = interfaceC605730Nia.LIZIZ()) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCShopProductCardGroupPresenter.getView(), R.id.y7g);
                int i = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZ(eCShopProductCardGroupPresenter.getQContext().context(), strLIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, lottieAnimationViewWithPlayCount);
            }
        } else {
            ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter2 = (ECShopProductCardGroupPresenter) aLambdaS487S0200000_14.l0;
            UIUtils.displayToast(eCShopProductCardGroupPresenter2.getQContext().context(), eCShopProductCardGroupPresenter2.getQContext().context().getString(R.string.__res_0x7f112941));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        boolean zBooleanValue;
        ECStoreShortVideoPresenterNew eCStoreShortVideoPresenterNew = (ECStoreShortVideoPresenterNew) aLambdaS487S0200000_14.l1;
        ViewGroup viewGroup = eCStoreShortVideoPresenterNew.h;
        if (viewGroup != null) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS487S0200000_14.l0;
            IECVideoHostService iECVideoHostService = eCStoreShortVideoPresenterNew.d;
            Context context = eCStoreShortVideoPresenterNew.getQContext().context();
            String str = eCStoreShortVideoPresenterNew.u;
            String str2 = eCStoreShortVideoPresenterNew.v;
            Boolean value = eCStoreShortVideoPresenterNew.LLJLILLLLZIIL().d.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = true;
            }
            booleanRef.element = iECVideoHostService.playVideo(context, str, str2, viewGroup, zBooleanValue, true, true, new ALambdaS898S0100000_14(eCStoreShortVideoPresenterNew, 333), null, AVScene.SHOP_DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        ECShopProductListBffResponseDTO eCShopProductListBffResponseDTO = (ECShopProductListBffResponseDTO) obj;
        if (eCShopProductListBffResponseDTO.getStatusCode() != 0) {
            ((C0NS3) aLambdaS487S0200000_14.l0).LIZIZ();
        } else {
            ShopFeedLynxCardDataSource shopFeedLynxCardDataSource = (ShopFeedLynxCardDataSource) aLambdaS487S0200000_14.l1;
            Intrinsics.checkNotNull(eCShopProductListBffResponseDTO);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) shopFeedLynxCardDataSource.LJIILL(eCShopProductListBffResponseDTO));
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(((ShopFeedLynxCardDataSource) aLambdaS487S0200000_14.l1).LJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadRange lynxData size: ");
            sb.append(mutableList.size());
            eCLoggerTag.d(StringBuilderCache.release(sb));
            ShopFeedLynxCardDataSource shopFeedLynxCardDataSource2 = (ShopFeedLynxCardDataSource) aLambdaS487S0200000_14.l1;
            shopFeedLynxCardDataSource2.LJ.LIZLLL = eCShopProductListBffResponseDTO.getPaginationParams();
            shopFeedLynxCardDataSource2.LJ.LIZ = eCShopProductListBffResponseDTO.getHasMore();
            ((C0NS3) aLambdaS487S0200000_14.l0).LIZ(mutableList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECWindowViewModel eCWindowViewModelA0 = ((ECWindowTopInfoBarPresenter) aLambdaS487S0200000_14.l1).a0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C610040NpX) aLambdaS487S0200000_14.l0).LIZJ);
        sb.append("_click");
        eCWindowViewModelA0.doEventAction(StringBuilderCache.release(sb), new Pair[0]);
        ECRouterService.INSTANCE.openSchema(((ECWindowTopInfoBarPresenter) aLambdaS487S0200000_14.l1).getQContext().context(), ((C610040NpX) aLambdaS487S0200000_14.l0).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        WindowLayoutType it = (WindowLayoutType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).LLJLIL().g.LIZIZ = it;
        ((ToolBarView) aLambdaS487S0200000_14.l0).setCurrentLayoutType(it);
        ECShopRecyclerView eCShopRecyclerView = ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).k;
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = null;
        if (eCShopRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView = null;
        }
        int iLJIJJLI = eCShopRecyclerView.LJIJJLI();
        ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).LLJL().LLLLLLJ(it);
        ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).LLL(it);
        ECShopRecyclerView eCShopRecyclerView2 = ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).k;
        if (eCShopRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView2 = null;
        }
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout2 = ((ECWindowTabPresenter) aLambdaS487S0200000_14.l1).l;
        if (eCRecyclerViewPinnableLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
        } else {
            eCRecyclerViewPinnableLayout = eCRecyclerViewPinnableLayout2;
        }
        int pinnedAreaHeight = eCRecyclerViewPinnableLayout.getPinnedAreaHeight();
        StaggeredGridLayoutManager layoutManager = eCShopRecyclerView2.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.scrollToPositionWithOffset(iLJIJJLI, pinnedAreaHeight);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        List<C606960NkZ> mixFullCards;
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "component1(...)");
        WindowTabDataListResponseDTODeprecated windowTabDataListResponseDTODeprecated = (WindowTabDataListResponseDTODeprecated) first;
        List<C0NPE> list = (List) pair.getSecond();
        ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LJ(list);
        C0LU2 c0lu2 = ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZLLL;
        c0lu2.LIZ = windowTabDataListResponseDTODeprecated.getHasMore();
        c0lu2.LIZIZ = false;
        ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZ(windowTabDataListResponseDTODeprecated, list, (InterfaceC607170Nku) aLambdaS487S0200000_14.l0);
        BaseShopWindowDataSource baseShopWindowDataSource = (BaseShopWindowDataSource) aLambdaS487S0200000_14.l1;
        baseShopWindowDataSource.LJFF((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ(), windowTabDataListResponseDTODeprecated);
        if (windowTabDataListResponseDTODeprecated.getHasMore() && ((mixFullCards = windowTabDataListResponseDTODeprecated.getMixFullCards()) == null || mixFullCards.isEmpty())) {
            ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZJ((InterfaceC607170Nku) aLambdaS487S0200000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Integer num = (Integer) obj;
        int i = C0O5T.LIZ[((Padding) aLambdaS487S0200000_14.l0).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        View view = (View) aLambdaS487S0200000_14.l1;
                        Intrinsics.checkNotNull(num);
                        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), num.intValue());
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    View view2 = (View) aLambdaS487S0200000_14.l1;
                    Intrinsics.checkNotNull(num);
                    view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), num.intValue(), view2.getPaddingBottom());
                }
            } else {
                View view3 = (View) aLambdaS487S0200000_14.l1;
                Intrinsics.checkNotNull(num);
                view3.setPadding(view3.getPaddingLeft(), num.intValue(), view3.getPaddingRight(), view3.getPaddingBottom());
            }
        } else {
            View view4 = (View) aLambdaS487S0200000_14.l1;
            Intrinsics.checkNotNull(num);
            view4.setPadding(num.intValue(), view4.getPaddingTop(), view4.getPaddingRight(), view4.getPaddingBottom());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS487S0200000_14 r7, java.lang.Object r8) {
        /*
            X.0OFI r8 = (X.C0OFI) r8
            if (r8 == 0) goto L73
            java.lang.Object r4 = r7.l0
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            java.lang.Object r5 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r5 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r5
            boolean r2 = r8.LIZ
            java.io.Serializable r6 = r8.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isAuthorInfoVisible:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ",userInfo:"
            r1.append(r0)
            if (r6 == 0) goto Lc8
            r0 = 1
        L24:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "ExplainPlaybackAuthorInfoPresenter"
            X.C620210OEe.LIZIZ(r1, r0)
            if (r2 == 0) goto L73
            if (r6 == 0) goto L73
            java.lang.String r0 = "authorInfoView show"
            X.C620210OEe.LIZIZ(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r4)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            r3 = 0
            if (r0 == 0) goto Lc6
            com.bytedance.android.shopping.api.playback.IVideoPlaybackService r2 = r0.getPlaybackService()
            if (r2 == 0) goto Lc6
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.shopping.api.playback.IAuthorInfoView r1 = r2.getAuthorInfoView(r1)
            if (r1 == 0) goto Lc6
            X.0OFH r0 = new X.0OFH
            r0.<init>()
            r1.bind(r6, r0)
        L66:
            r5.b = r1
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L73
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L73
            r4.addView(r1)
        L73:
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r0 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r0
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r5 = r0.LLJJL()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r0 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
            androidx.lifecycle.LifecycleOwner r4 = r0.lifecycleOwner()
            java.lang.Class<X.0OFh> r0 = X.C620500OFh.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            kotlin.jvm.internal.ALambdaS898S0100000_14 r2 = new kotlin.jvm.internal.ALambdaS898S0100000_14
            java.lang.Object r1 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r1 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r1
            r0 = 78
            r2.<init>(r1, r0)
            X.C2330211G3c.LIZJ(r5, r4, r3, r2)
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r0 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r0
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r5 = r0.LLJJL()
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r0 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
            androidx.lifecycle.LifecycleOwner r4 = r0.lifecycleOwner()
            java.lang.Class<X.0OFg> r0 = X.C620490OFg.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            kotlin.jvm.internal.ALambdaS898S0100000_14 r2 = new kotlin.jvm.internal.ALambdaS898S0100000_14
            java.lang.Object r1 = r7.l1
            com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter r1 = (com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter) r1
            r0 = 79
            r2.<init>(r1, r0)
            X.C2330211G3c.LIZJ(r5, r4, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc6:
            r1 = r3
            goto L66
        Lc8:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$19(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        boolean z;
        C0OGL c0ogl = (C0OGL) obj;
        ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).getClass();
        if (c0ogl != null && c0ogl.statusCode == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0OGK c0ogk = ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJFF;
            Intrinsics.checkNotNull(c0ogl);
            c0ogk.Zk1(c0ogl);
            C0OGK c0ogk2 = ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJFF;
            ((PlaybackPromotionListRequest) c0ogk2.g.getValue()).setOffset(c0ogl.LIZ());
            ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJFF.al1(true, PlaybackPromotionListDataSource.LoadState.SUCCESS);
            List<ECPromotion> promotions = c0ogl.getPromotions();
            if (promotions == null) {
                promotions = CollectionsKt__CollectionsKt.emptyList();
            }
            if (promotions.isEmpty()) {
                if (((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJII.getOffset() == -1) {
                    ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJFF.al1(true, PlaybackPromotionListDataSource.LoadState.EMPTY);
                } else {
                    PlaybackPromotionListDataSource playbackPromotionListDataSource = (PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1;
                    C620800OGl c620800OGl = new C620800OGl(0, ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJII.getLimit());
                    final PageKeyedDataSource.LoadInitialCallback loadInitialCallback = (PageKeyedDataSource.LoadInitialCallback) aLambdaS487S0200000_14.l0;
                    playbackPromotionListDataSource.LJIILJJIL(new AbstractC620810OGm<Integer, C0OGW>() { // from class: X.0OGT
                        @Override // X.AbstractC620810OGm
                        public final void LIZ(Object obj2, List data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            loadInitialCallback.LIZ(null, 1, data);
                        }
                    }, c620800OGl);
                }
            } else {
                ((PageKeyedDataSource.LoadInitialCallback) aLambdaS487S0200000_14.l0).LIZ(null, 1, ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJIJI(c0ogl.getServerTime(), promotions));
            }
        } else {
            ((PlaybackPromotionListDataSource) aLambdaS487S0200000_14.l1).LJFF.al1(true, PlaybackPromotionListDataSource.LoadState.ERROR);
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "playback list loadInitial response empty", null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[EDGE_INSN: B:41:0x0071->B:20:0x0071 BREAK  A[LOOP:0: B:8:0x0046->B:19:0x006e]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS487S0200000_14 r7, java.lang.Object r8) {
        /*
            X.0N2j r8 = (X.C591660N2j) r8
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r4 = r8.LIZJ
            java.lang.Object r3 = r7.l1
            com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView r3 = (com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView) r3
            java.lang.Object r2 = r7.l0
            X.0Myk r2 = (X.InterfaceC590270Myk) r2
            com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder r7 = r3.LJJIJIIJI(r4)
            if (r7 == 0) goto L91
            X.0Msq r0 = r3.getLiveStatusConfig()
            java.lang.Boolean r1 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L71
            com.bytedance.android.ec.vlayout.VirtualLayoutManager r0 = r3.getLayoutManager()
            kotlin.Pair r1 = r3.LJJIJ(r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r6 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            r1 = 0
            if (r6 > r5) goto L71
        L46:
            com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder r0 = r3.LJJIJIIJI(r6)
            if (r0 == 0) goto L6c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L6c
            r7.stopVideo()
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r7.getItemData()
            if (r0 == 0) goto L5e
            r0.setAutoPlay(r1)
        L5e:
            com.bytedance.android.ec.hybrid.list.util.SortedListWithPosition r0 = r3.B
            r0.remove(r7)
            r3.LJJJLZIJ()
            r2.LIZIZ(r8)
        L69:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6c:
            if (r6 == r5) goto L71
            int r6 = r6 + 1
            goto L46
        L71:
            boolean r0 = r3.isComputingLayout()
            if (r0 != 0) goto L69
            com.bytedance.android.ec.hybrid.list.ability.AbilityManager r1 = r3.getAbilityManager()
            if (r1 == 0) goto L8a
            java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IDataResolver> r0 = com.bytedance.android.ec.hybrid.list.ability.IDataResolver.class
            java.lang.Object r0 = r1.getAbility(r0)
            com.bytedance.android.ec.hybrid.list.ability.IDataResolver r0 = (com.bytedance.android.ec.hybrid.list.ability.IDataResolver) r0
            if (r0 == 0) goto L8a
            r0.removeItemAtPosition(r4)
        L8a:
            r3.LJJJLZIJ()
            r2.LIZLLL(r8)
            goto L69
        L91:
            boolean r0 = r3.isComputingLayout()
            if (r0 != 0) goto L69
            com.bytedance.android.ec.hybrid.list.ability.AbilityManager r1 = r3.getAbilityManager()
            if (r1 == 0) goto Laa
            java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IDataResolver> r0 = com.bytedance.android.ec.hybrid.list.ability.IDataResolver.class
            java.lang.Object r0 = r1.getAbility(r0)
            com.bytedance.android.ec.hybrid.list.ability.IDataResolver r0 = (com.bytedance.android.ec.hybrid.list.ability.IDataResolver) r0
            if (r0 == 0) goto Laa
            r0.removeItemAtPosition(r4)
        Laa:
            com.bytedance.android.ec.hybrid.list.ability.AbilityManager r1 = r3.getAbilityManager()
            if (r1 == 0) goto Lbd
            java.lang.Class<X.0Myk> r0 = X.InterfaceC590270Myk.class
            java.lang.Object r0 = r1.getAbility(r0)
            X.0Myk r0 = (X.InterfaceC590270Myk) r0
            if (r0 == 0) goto Lbd
            r0.LIZJ()
        Lbd:
            r2.LIZLLL(r8)
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$3(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        C0OXX c0oxxLIZIZ;
        C0A42 c0a42LIZIZ;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(view), "a1.b0715.c9204.d10885");
        PromotionParams promotionParams = (PromotionParams) ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJJL().hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory((ECUIPromotionV2) aLambdaS487S0200000_14.l0));
        C0OXX c0oxxLLJLLL = ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJLLL("blank", btmModelLIZLLL);
        IPromotionJumpDispatcher iPromotionJumpDispatcher = ((LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1).LLJJL().q;
        if (iPromotionJumpDispatcher != null) {
            iPromotionJumpDispatcher.LIZJ(promotionParams, "blank", true, "a1.b0715.c9204.d10885", null, view, true);
        }
        C0OOQ blank = ((ECUIPromotionV2) aLambdaS487S0200000_14.l0).getBlank();
        if (blank != null && (c0a42LIZIZ = blank.LIZIZ()) != null) {
            LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter = (LivePromotionListExplainBarPresenter) aLambdaS487S0200000_14.l1;
            if (c0oxxLLJLLL != null) {
                c0oxxLLJLLL.LIZIZ("check_explain_bar", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZIZ)), null, null);
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher2 = livePromotionListExplainBarPresenter.LLJJL().q;
            if (iPromotionJumpDispatcher2 != null) {
                iPromotionJumpDispatcher2.LIZIZ(0, 0, -1, livePromotionListExplainBarPresenter.getQContext().context(), btmModelLIZLLL, null, promotionParams, c0a42LIZIZ, null, c0oxxLLJLLL, 2, "blank");
            }
        } else if (c0oxxLLJLLL != null && (c0oxxLIZIZ = c0oxxLLJLLL.LIZIZ("check_explain_bar", "action_is_null", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        ECCurrentPromotion eCCurrentPromotion = (ECCurrentPromotion) obj;
        if (eCCurrentPromotion == null) {
            ((Function1) aLambdaS487S0200000_14.l0).invoke(eCCurrentPromotion);
        } else {
            ECUIPromotion eCUIPromotionLJI = C0OP7.LJI(C0OP7.LIZJ(eCCurrentPromotion), Boolean.valueOf(((ExplainCardViewModel) aLambdaS487S0200000_14.l1).gl1()));
            if (eCUIPromotionLJI != null) {
                try {
                    C0OV6 c0ov6 = ((ExplainCardViewModel) aLambdaS487S0200000_14.l1).g;
                    if (c0ov6 != null && c0ov6.LJIL() && ((ExplainCardViewModel) aLambdaS487S0200000_14.l1).gl1()) {
                        if (eCUIPromotionLJI.getExtraTransmissibleLogParams() == null) {
                            eCUIPromotionLJI.setExtraTransmissibleLogParams(new JSONObject());
                        }
                        JSONObject extraTransmissibleLogParams = eCUIPromotionLJI.getExtraTransmissibleLogParams();
                        ExplainCardViewModel explainCardViewModel = (ExplainCardViewModel) aLambdaS487S0200000_14.l1;
                        if (extraTransmissibleLogParams != null) {
                            C0OV6 roomContextController = explainCardViewModel.g;
                            Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
                            extraTransmissibleLogParams.put("ecom_scene_id", ControllerCenter.LIZIZ(roomContextController).LIZ());
                            extraTransmissibleLogParams.put("anchor_id", explainCardViewModel.g.LJJJJI());
                            extraTransmissibleLogParams.put("room_id", explainCardViewModel.g.LJJJJJL());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.ExplainCardViewModel$queryPopPromotion$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            ((Function1) aLambdaS487S0200000_14.l0).invoke(eCUIPromotionLJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        WindowV2ProductListResponseVO windowV2ProductListResponseVOLIZ;
        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) obj;
        if (commerceBaseResponse.getStatusCode() != 0) {
            ((WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1).LJIILLIIL("0");
            C0NSW c0nsw = (C0NSW) aLambdaS487S0200000_14.l0;
            WindowErrorDomain.NET.getCode();
            commerceBaseResponse.getStatusCode();
            commerceBaseResponse.getStatusMsg();
            c0nsw.LIZIZ.postValue(WindowLoadStatus.InitializeError);
        } else {
            String imprId = null;
            if (commerceBaseResponse instanceof WindowV2ProductListResponseDTO) {
                WindowV2ProductListResponseVO.Companion.getClass();
                windowV2ProductListResponseVOLIZ = C0NT0.LIZ((WindowV2ProductListResponseDTO) commerceBaseResponse, false);
            } else if (commerceBaseResponse instanceof WindowV3SearchResponseExpDTO) {
                WindowSearchProductListResponseVO.Companion.getClass();
                windowV2ProductListResponseVOLIZ = C0NT1.LIZ((WindowV3SearchResponseExpDTO) commerceBaseResponse);
            } else {
                windowV2ProductListResponseVOLIZ = null;
            }
            if (commerceBaseResponse instanceof WindowV3SearchResponseExpDTO) {
                WindowSearchProductListDataSource windowSearchProductListDataSource = (WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1;
                WindowV3SearchResponseExpDTO response = (WindowV3SearchResponseExpDTO) commerceBaseResponse;
                windowSearchProductListDataSource.getClass();
                Intrinsics.checkNotNullParameter(response, "response");
                response.getLogPb();
                windowSearchProductListDataSource.LIZLLL.setLogPb(response.getLogPb());
                WindowV2RequestParam windowV2RequestParam = windowSearchProductListDataSource.LIZLLL;
                WindowLogPbDTO logPb = response.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                }
                windowV2RequestParam.setSearchId(imprId);
            }
            ((WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1).LJIILLIIL(ProfileManager.VERSION);
            if (windowV2ProductListResponseVOLIZ != null) {
                WindowSearchProductListDataSource windowSearchProductListDataSource2 = (WindowSearchProductListDataSource) aLambdaS487S0200000_14.l1;
                C0NSW<C04FM> c0nsw2 = (C0NSW) aLambdaS487S0200000_14.l0;
                windowSearchProductListDataSource2.LIZLLL.setCursor(Long.valueOf(windowV2ProductListResponseVOLIZ.getCursor()));
                windowSearchProductListDataSource2.LJIILL(windowV2ProductListResponseVOLIZ, c0nsw2, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        FeedbackData feedbackData = (FeedbackData) obj;
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        FeedbackModel feedbackModelLIZ = C320320CaJ.LIZ(feedbackData, ((NegFeedBackWidget) aLambdaS487S0200000_14.l1).LIZIZ);
        feedbackModelLIZ.LJII = new ALambdaS539S0200000_14((NegFeedBackWidget) aLambdaS487S0200000_14.l1, feedbackData, 64);
        feedbackModelLIZ.LJI = new ALambdaS237S0300000_14((NegFeedBackWidget) aLambdaS487S0200000_14.l1, feedbackModelLIZ, feedbackData, 32);
        feedbackModelLIZ.LJIIIZ = new ALambdaS539S0200000_14((NegFeedBackWidget) aLambdaS487S0200000_14.l1, feedbackData, 65);
        feedbackModelLIZ.LJIIJ = new ALambdaS539S0200000_14((NegFeedBackWidget) aLambdaS487S0200000_14.l1, feedbackData, 66);
        feedbackModelLIZ.LJIIIIZZ = new ALambdaS539S0200000_14((NegFeedBackWidget) aLambdaS487S0200000_14.l1, feedbackData, 67);
        FeedbackView feedbackView = ((NegFeedBackWidget) aLambdaS487S0200000_14.l1).LIZJ;
        if (feedbackView != null) {
            feedbackView.T1(feedbackModelLIZ, ((C591410N1k) aLambdaS487S0200000_14.l0).LIZIZ);
        }
        BaseViewHolder baseViewHolder = ((NegFeedBackWidget) aLambdaS487S0200000_14.l1).LIZ;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ToolsKt.LJIJJLI(baseViewHolder, "show_ecom_dislike", "c9582.d09069", C591650N2i.LIZIZ(baseViewHolder, feedbackData), null);
        if (feedbackModelLIZ.LJ) {
            BaseViewHolder baseViewHolder2 = ((NegFeedBackWidget) aLambdaS487S0200000_14.l1).LIZ;
            Intrinsics.checkNotNullParameter(baseViewHolder2, "<this>");
            ToolsKt.LJIJJLI(baseViewHolder2, "show_ecom_similar", "c9582.d1455", C591650N2i.LIZIZ(baseViewHolder2, feedbackData), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ;
        StoreV2ProductListResponseDTO storeV2ProductListResponseDTO = (StoreV2ProductListResponseDTO) obj;
        if (storeV2ProductListResponseDTO.getStatusCode() != 0) {
            C0NSU c0nsu = (C0NSU) aLambdaS487S0200000_14.l0;
            ErrorDomain.NET.getCode();
            storeV2ProductListResponseDTO.getStatusCode();
            storeV2ProductListResponseDTO.getStatusMsg();
            c0nsu.LIZIZ();
        } else {
            if (((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIIIZZ) {
                C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_classification", "request_end");
            } else {
                C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_live_store", "request_end");
            }
            if (((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIIIZZ) {
                C598270NRu c598270NRu = StoreV2ProductListResponseVO.Companion;
                Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                storeV2ProductListResponseVOLIZ = C598270NRu.LIZIZ(c598270NRu, storeV2ProductListResponseDTO);
            } else {
                C598270NRu c598270NRu2 = StoreV2ProductListResponseVO.Companion;
                Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                storeV2ProductListResponseVOLIZ = C598270NRu.LIZ(c598270NRu2, storeV2ProductListResponseDTO);
            }
            ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
            ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIILL(storeV2ProductListResponseVOLIZ, (C0NSU) aLambdaS487S0200000_14.l0);
            if (((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIIIZZ && !storeV2ProductListResponseVOLIZ.getHasMore()) {
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZJ.postValue(LoadStatus.LoadMoreIn);
            }
            if (((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIIIZZ) {
                C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_classification", "render_start");
            } else {
                C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_live_store", "render_start");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$70(kotlin.jvm.internal.ALambdaS487S0200000_14 r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$70(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) throws JSONException {
        String str;
        ShopCouponResponseDTO shopCouponResponseDTO = (ShopCouponResponseDTO) obj;
        if (shopCouponResponseDTO.getStatusCode() != 0) {
            ECToast.INSTANCE.showToast(((C0NV0) aLambdaS487S0200000_14.l1).getQContext().context(), C337620D5h.LJIIJ(shopCouponResponseDTO.getMessage(), "网络错误"), null);
        } else {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECShopMemberCardPresenter");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyCoupon:");
            sb.append(shopCouponResponseDTO.getStatusCode());
            eCLoggerTag.d(StringBuilderCache.release(sb));
            Map<String, String> extra = shopCouponResponseDTO.getExtra();
            if (extra != null) {
                str = extra.get("special_error_info");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "-1000012")) {
                C0NV0 c0nv0 = (C0NV0) aLambdaS487S0200000_14.l1;
                C0NV3 c0nv3 = (C0NV3) aLambdaS487S0200000_14.l0;
                if (c0nv3 == null) {
                    c0nv0.getClass();
                } else {
                    c0nv0.LLJL(c0nv3);
                }
            } else {
                ECToast.INSTANCE.showToast(((C0NV0) aLambdaS487S0200000_14.l1).getQContext().context(), "领券成功", null);
                ((C0NV0) aLambdaS487S0200000_14.l1).LLJL((C0NV3) aLambdaS487S0200000_14.l0);
                List<C2132408Gx> couponItemList = shopCouponResponseDTO.getCouponItemList();
                if (couponItemList != null) {
                    for (C2132408Gx c2132408Gx : couponItemList) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("coupon_meta_id", c2132408Gx.LIZ());
                            jSONObject.put("coupon_status", "already_get");
                            ECLiveHybridUtil.LJIIIIZZ("ecom.shop.dynamic_popup.coupon_update", jSONObject);
                            ECLiveHybridUtil.LJIIIIZZ("ecom.shop.dynamic_popup.remote_coupon_update", new JSONObject());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopMemberCardPresenter$applyCoupon$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        List<SectionDTO> sections;
        SectionDTO sectionDTO;
        ArrayList<ItemDTO> items;
        ECStoreMomentResponse eCStoreMomentResponse = (ECStoreMomentResponse) obj;
        if (eCStoreMomentResponse.getStatusCode() != 0) {
            ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).f7272m.setValue(LoadStatus.InitializeError);
            ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).l = false;
        } else {
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(((ECStoreParam) aLambdaS487S0200000_14.l0).getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJIILJJIL(((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).b);
            }
            HybridListDTO hybridList = eCStoreMomentResponse.getHybridList();
            if (hybridList != null && (sections = hybridList.getSections()) != null && (!sections.isEmpty()) && (sectionDTO = sections.get(0)) != null && (items = sectionDTO.getItems()) != null && !items.isEmpty()) {
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).f7272m.setValue(LoadStatus.InitializeSuccess);
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).j = eCStoreMomentResponse.getCursor();
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).l = eCStoreMomentResponse.getHasMore();
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).g.setValue(eCStoreMomentResponse);
                ECStoreMomentViewModel eCStoreMomentViewModel = (ECStoreMomentViewModel) aLambdaS487S0200000_14.l1;
                if (!eCStoreMomentViewModel.l) {
                    eCStoreMomentViewModel.f7272m.setValue(LoadStatus.LoadMoreEnd);
                }
            } else if (eCStoreMomentResponse.getHasMore()) {
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).j = eCStoreMomentResponse.getCursor();
                ((ECStoreMomentViewModel) aLambdaS487S0200000_14.l1).Zk1();
            } else {
                ECStoreMomentViewModel eCStoreMomentViewModel2 = (ECStoreMomentViewModel) aLambdaS487S0200000_14.l1;
                eCStoreMomentViewModel2.l = false;
                eCStoreMomentViewModel2.i = true;
                eCStoreMomentViewModel2.f7272m.setValue(LoadStatus.InitializeEmpty);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = (Context) aLambdaS487S0200000_14.l0;
        Uri uri = (Uri) aLambdaS487S0200000_14.l1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intent intent = new Intent(context, (Class<?>) ECShopFeedActivity.class);
        ShopFeedParam shopFeedParam = new ShopFeedParam();
        shopFeedParam.setTabType(Integer.valueOf(C337620D5h.LJIILJJIL(uri.getQueryParameter("tab_type"), TabEnum.SHOP_FLOW_PAGE.getType())));
        String queryParameter = uri.getQueryParameter("sec_shop_id");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        shopFeedParam.setSecShopId(queryParameter);
        String queryParameter2 = uri.getQueryParameter("pass_through_params");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        shopFeedParam.setPassThroughParams(queryParameter2);
        String queryParameter3 = uri.getQueryParameter("pagination_params");
        if (queryParameter3 != null) {
            str = queryParameter3;
        }
        shopFeedParam.setPaginationParams(str);
        shopFeedParam.setPreloadNum(C337620D5h.LJIILJJIL(uri.getQueryParameter("preload_num"), 2));
        Bundle bundle = new Bundle();
        bundle.putSerializable("shop_feed_param", shopFeedParam);
        bundle.putString("source_btm_token", C337620D5h.LJIIIZ(uri.getQueryParameter("source_btm_token")));
        bundle.putLong("router_start_time", jCurrentTimeMillis);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        LynxView lynxView;
        String str;
        LynxView lynxView2;
        IECLiveHybridComponent it = (IECLiveHybridComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TabKitHybridTabFragment tabKitHybridTabFragment = (TabKitHybridTabFragment) aLambdaS487S0200000_14.l1;
        tabKitHybridTabFragment.g = it;
        String str2 = (String) ((Ref.ObjectRef) aLambdaS487S0200000_14.l0).element;
        Unit unit = null;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C01IS.LIZ(tabKitHybridTabFragment.uH().L, "ec_marketing_page_id", linkedHashMap);
            if (!tabKitHybridTabFragment.p && !tabKitHybridTabFragment.o) {
                C01IS.LIZ(tabKitHybridTabFragment.FV(str2), "_native_prefetch_result", linkedHashMap);
            }
            C01IS.LIZ(C603400Nep.LJ(str2), "performance_sampling_rate", linkedHashMap);
            if (tabKitHybridTabFragment.p) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C01IS.LIZ(str, "na_prefetch_sync_update", linkedHashMap);
            View implView = it.getImplView();
            if ((implView instanceof LynxView) && (lynxView2 = (LynxView) implView) != null) {
                lynxView2.updateGlobalProps(linkedHashMap);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab9", "uglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        TabKitHybridTabFragment tabKitHybridTabFragment2 = (TabKitHybridTabFragment) aLambdaS487S0200000_14.l1;
        tabKitHybridTabFragment2.getClass();
        View implView2 = it.getImplView();
        if ((implView2 instanceof LynxView) && (lynxView = (LynxView) implView2) != null) {
            lynxView.addLynxViewClient(tabKitHybridTabFragment2.v);
        }
        C603290Nee c603290Nee = ((TabKitHybridTabFragment) aLambdaS487S0200000_14.l1).uH().D;
        if (c603290Nee != null) {
            c603290Nee.LIZIZ(it);
        }
        C603290Nee c603290Nee2 = ((TabKitHybridTabFragment) aLambdaS487S0200000_14.l1).uH().D;
        if (c603290Nee2 != null) {
            c603290Nee2.LIZ(it, Integer.valueOf(((TabKitHybridTabFragment) aLambdaS487S0200000_14.l1).wV()), ((TabKitHybridTabFragment) aLambdaS487S0200000_14.l1).l);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String str;
        Object next;
        String strLIZIZ;
        String str2;
        String str3;
        ViewGroup viewGroup;
        String str4;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C606480Njn) aLambdaS487S0200000_14.l1).getClass();
        ((WindowLazyStatusView) aLambdaS487S0200000_14.l0).LIZIZ(C606570Njw.LIZ);
        C606480Njn c606480Njn = (C606480Njn) aLambdaS487S0200000_14.l1;
        WindowHybridTabDataListResponseDTO value = c606480Njn.T().g.LIZLLL.getValue();
        if (value != null) {
            Iterator<T> it2 = value.categories().iterator();
            while (true) {
                str = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    String strLIZIZ2 = ((C610750Nqg) next).LIZIZ();
                    BaseWindowTabViewModel baseWindowTabViewModel = (BaseWindowTabViewModel) c606480Njn.e.getValue();
                    if (baseWindowTabViewModel != null) {
                        str4 = baseWindowTabViewModel.f;
                    } else {
                        str4 = null;
                    }
                    if (Intrinsics.areEqual(strLIZIZ2, str4)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C610750Nqg c610750Nqg = (C610750Nqg) next;
            if (c610750Nqg != null) {
                View view = c606480Njn.getView();
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, null);
                }
                WindowCategoryConfigDTO windowCategoryConfigDTOLIZ = c610750Nqg.LIZ();
                if (windowCategoryConfigDTOLIZ != null) {
                    strLIZIZ = windowCategoryConfigDTOLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                String categoryData = value.getCategoryData();
                BaseWindowTabViewModel baseWindowTabViewModel2 = (BaseWindowTabViewModel) c606480Njn.e.getValue();
                if (baseWindowTabViewModel2 != null) {
                    str2 = baseWindowTabViewModel2.f;
                } else {
                    str2 = null;
                }
                BaseWindowTabViewModel baseWindowTabViewModel3 = (BaseWindowTabViewModel) c606480Njn.e.getValue();
                if (baseWindowTabViewModel3 != null) {
                    str3 = baseWindowTabViewModel3.f;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str2, str3)) {
                    str = categoryData;
                }
                if (strLIZIZ != null) {
                    TimonTransmit.android_view_View_post(c606480Njn.getView(), new RunnableC606490Njo(c606480Njn, str, strLIZIZ));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "component1(...)");
        WindowExtensionDataListResponseDTO dto = (WindowExtensionDataListResponseDTO) first;
        List<C0NPE> list = (List) pair.getSecond();
        ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LJ(list);
        ECHybridListVO eCHybridListVO = null;
        if (!list.isEmpty()) {
            ((InterfaceC607170Nku) aLambdaS487S0200000_14.l0).LLIILZL(new C606180NjJ(list, ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZ, eCHybridListVO, 12), ShopWindowVODataType.NORMAL);
        }
        ((InterfaceC607050Nki) ((BaseShopWindowDataSource) aLambdaS487S0200000_14.l1).LIZIZ.LIZIZ()).setExtensionCardParam(null);
        BaseShopWindowDataSource baseShopWindowDataSource = (BaseShopWindowDataSource) aLambdaS487S0200000_14.l1;
        InterfaceC607170Nku callback = (InterfaceC607170Nku) aLambdaS487S0200000_14.l0;
        baseShopWindowDataSource.getClass();
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (dto.getControlInfo() != null) {
            C0LU2 c0lu2 = baseShopWindowDataSource.LIZLLL;
            c0lu2.LIZ = true;
            int iIntValue = 0;
            c0lu2.LIZIZ = false;
            C607000Nkd controlInfo = dto.getControlInfo();
            if (controlInfo != null) {
                C607290Nl6 c607290Nl6 = new C607290Nl6();
                c607290Nl6.LIZ = Intrinsics.areEqual(controlInfo.LIZJ(), Boolean.TRUE);
                c607290Nl6.LIZIZ = controlInfo.LIZIZ();
                c607290Nl6.LIZJ = controlInfo.LIZLLL();
                c607290Nl6.LIZLLL = controlInfo.LIZ();
                if (c607290Nl6.LIZ && c607290Nl6.LIZIZ != null && (str = c607290Nl6.LIZJ) != null) {
                    ((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ()).setPath(str);
                    ((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ()).setCommonPassThroughParam(c607290Nl6.LIZLLL);
                    InterfaceC607050Nki interfaceC607050Nki = (InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ();
                    Integer num = c607290Nl6.LIZIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    interfaceC607050Nki.setPageNum(iIntValue);
                    baseShopWindowDataSource.LIZLLL.LIZ = c607290Nl6.LIZ;
                    callback.LLFII();
                    baseShopWindowDataSource.LIZJ(callback);
                }
            }
        } else {
            callback.LJJIIZ(baseShopWindowDataSource);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        final C0OAE view = (C0OAE) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        final ViewGroup parentView = ((DyliteDockBarBubbleHooker) aLambdaS487S0200000_14.l1).LIZ.LLJJJIL();
        String title = (String) ((Pair) aLambdaS487S0200000_14.l0).getFirst();
        String desc = (String) ((Pair) aLambdaS487S0200000_14.l0).getSecond();
        view.getClass();
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        C0OAA c0oaa = view.LIZJ;
        if (c0oaa != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oaa);
            view.LIZJ = null;
        }
        View viewInflate = LayoutInflater.from(view.LIZ).inflate(R.layout.__res_0x7f0d2c46, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vri)).setText(title);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vrh)).setText(desc);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0OAD
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                C0OAE c0oae = view;
                C0OAA c0oaa2 = c0oae.LIZJ;
                if (c0oaa2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oaa2);
                    c0oae.LIZJ = null;
                }
            }
        });
        view.LIZJ = new C0OAA();
        viewInflate.setVisibility(8);
        C0OAA c0oaa2 = view.LIZJ;
        if (c0oaa2 != null) {
            c0oaa2.setContentView(viewInflate);
        }
        TimonTransmit.android_view_View_post(parentView, new Runnable() { // from class: X.0OAB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0OAE c0oae = view;
                C0OAA c0oaa3 = c0oae.LIZJ;
                if (c0oaa3 != null) {
                    View view2 = parentView;
                    Activity activity = c0oae.LIZ;
                    int iLIZ = (int) C04AB.LIZ(activity, 8.0f);
                    int iLIZ2 = (-view2.getMeasuredHeight()) - ((int) C04AB.LIZ(c0oae.LIZ, 4.0f));
                    int iLIZ3 = (int) C04AB.LIZ(c0oae.LIZ, 158.0f);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    c0oaa3.LJII = activity;
                    c0oaa3.LIZJ = 48;
                    c0oaa3.LIZLLL = 0;
                    c0oaa3.LJ = iLIZ3;
                    TimonTransmit.android_view_View_removeCallbacks(c0oaa3.getContentView(), c0oaa3.LJIIIZ);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                    c0oaa3.LIZ = false;
                    c0oaa3.LJFF = iArr[0] + (view2.getMeasuredWidth() / 2);
                    int i = c0oaa3.LIZLLL;
                    if (i == 0 && c0oaa3.LJ == 0) {
                        c0oaa3.getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
                    } else {
                        c0oaa3.getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(c0oaa3.LJ, 1073741824));
                    }
                    try {
                        if (!activity.isFinishing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0oaa3, view2, 0, iArr[0] + iLIZ, (iArr[1] + iLIZ2) - C706770RhA.LJIILIIL(activity));
                            if (c0oaa3.LJI > 0) {
                                TimonTransmit.android_view_View_postDelayed(c0oaa3.getContentView(), c0oaa3.LJIIIZ, c0oaa3.LJI);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.rec.sti11.eff10", "s", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        DockBarMobHelper.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        final C0OKM c0okm = (C0OKM) obj;
        ((ECPromotionListFooterView) aLambdaS487S0200000_14.l1).l = ((C0OKN) aLambdaS487S0200000_14.l0).LIZJ();
        ((ECPromotionListFooterView) aLambdaS487S0200000_14.l1).P1(c0okm);
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.injectUIInfo((ECPromotionListFooterView) aLambdaS487S0200000_14.l1, c0okm);
        }
        if (c0okm != null) {
            ECPromotionListFooterView eCPromotionListFooterView = (ECPromotionListFooterView) aLambdaS487S0200000_14.l1;
            C0OKN c0okn = (C0OKN) aLambdaS487S0200000_14.l0;
            final C622090OLk c622090OLkLJJIII = c0okn.LJJIII();
            if (!Intrinsics.areEqual(eCPromotionListFooterView.h, c0okm)) {
                eCPromotionListFooterView.h = c0okm;
                TimonTransmit.android_view_View_post(eCPromotionListFooterView, new Runnable() { // from class: X.0OKK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TrackInfo trackInfoLJIIIIZZ = c0okm.LJIIIIZZ();
                        if (trackInfoLJIIIIZZ != null) {
                            AbsBaseParams absBaseParams = c622090OLkLJJIII;
                            if (trackInfoLJIIIIZZ.getTrackName() != null) {
                                String trackName = trackInfoLJIIIIZZ.getTrackName();
                                if (trackName == null) {
                                    trackName = "";
                                }
                                if (absBaseParams == null) {
                                    absBaseParams = BaseParams.INSTANCE;
                                }
                                C622230OLy c622230OLy = new C622230OLy(trackName, absBaseParams);
                                c622230OLy.LIZLLL(trackInfoLJIIIIZZ.getTrackParams());
                                c622230OLy.LJII("a1.b0715.c9204.d242353");
                            }
                        }
                    }
                });
            }
            boolean z2 = false;
            eCPromotionListFooterView.getLeftContent().setVisibility(0);
            eCPromotionListFooterView.getRightContent().setVisibility(0);
            C0OKP c0okpLIZ = c0okm.LIZ();
            if (c0okpLIZ != null) {
                eCPromotionListFooterView.f6817m = c0okpLIZ;
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(c0okpLIZ.LIZ());
                if (strTakeIfNotEmpty != null) {
                    ECDraweeView background = eCPromotionListFooterView.getBackground();
                    Intrinsics.checkNotNullExpressionValue(background, "access$getBackground(...)");
                    ImageHelper.LJ(background, strTakeIfNotEmpty, new C1886380z4z("ec_live", "promotion_list_bottom_background"), null, null, 120);
                } else {
                    ECDraweeView background2 = eCPromotionListFooterView.getBackground();
                    Intrinsics.checkNotNullExpressionValue(background2, "access$getBackground(...)");
                    ImageHelper.LJ(background2, UriUtil.getUriForResourceId(R.drawable.__res_0x7f0818d2).toString(), new C1886380z4z("ec_live", "promotion_list_bottom_background"), null, null, 120);
                }
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(eCPromotionListFooterView);
            Integer numValueOf = Integer.valueOf(c0okm.LJIIIZ());
            if (numValueOf.intValue() >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                numValueOf = null;
            }
            int iIntValue3 = 19;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 19;
            }
            constraintSet.setGoneMargin(R.id.gpf, 3, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue)));
            Integer numValueOf2 = Integer.valueOf(c0okm.LJIIIZ());
            if (numValueOf2.intValue() >= 0) {
                iIntValue3 = numValueOf2.intValue();
            }
            constraintSet.setMargin(R.id.gpf, 3, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue3)));
            View guildMargin = eCPromotionListFooterView.getGuildMargin();
            ViewGroup.LayoutParams layoutParams = eCPromotionListFooterView.getGuildMargin().getLayoutParams();
            Integer numValueOf3 = Integer.valueOf(c0okm.LIZIZ());
            if (numValueOf3.intValue() >= 0) {
                z2 = true;
            }
            if (Boolean.valueOf(z2).booleanValue()) {
                iIntValue2 = numValueOf3.intValue();
            } else {
                iIntValue2 = 32;
            }
            layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guildMargin, layoutParams);
            List<ECCustomizedElement> listLJ = c0okm.LJ();
            if (listLJ != null) {
                ECCustomizedElementView leftContent = eCPromotionListFooterView.getLeftContent();
                Intrinsics.checkNotNullExpressionValue(leftContent, "access$getLeftContent(...)");
                eCPromotionListFooterView.D1(leftContent, listLJ, true);
            }
            List<ECCustomizedElement> listLJII = c0okm.LJII();
            if (listLJII != null) {
                ECCustomizedElementView rightContent = eCPromotionListFooterView.getRightContent();
                Intrinsics.checkNotNullExpressionValue(rightContent, "access$getRightContent(...)");
                eCPromotionListFooterView.D1(rightContent, listLJII, true);
            }
            int iLJI = c0okm.LJI();
            if (iLJI != 2) {
                if (iLJI != 3) {
                    constraintSet.setHorizontalChainStyle(R.id.c_r, 2);
                    constraintSet.setHorizontalBias(R.id.c_r, 0.5f);
                } else {
                    constraintSet.setHorizontalChainStyle(R.id.c_r, 2);
                    constraintSet.setHorizontalBias(R.id.c_r, 0.0f);
                }
            } else {
                constraintSet.setHorizontalChainStyle(R.id.c_r, 1);
                constraintSet.setHorizontalBias(R.id.c_r, 0.5f);
            }
            constraintSet.applyTo(eCPromotionListFooterView);
            if (c0okm.LJFF() != null) {
                ECDraweeView background3 = eCPromotionListFooterView.getBackground();
                Intrinsics.checkNotNullExpressionValue(background3, "access$getBackground(...)");
                C321390Cc2.LIZIZ(background3, null, "bind_key_live_promotion_list", new ALambdaS237S0300000_14(c0okm, c0okn, eCPromotionListFooterView, 8));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCPromotionListFooterView.getBackground(), null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [X.0Nir] */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        Map<String, C605060NhV> successRes;
        String str;
        String str2;
        IECHostService iECHostService;
        InterfaceC605650NiS calendarService;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        Long lValueOf3;
        SubscribeProductRes subscribeProductRes = (SubscribeProductRes) obj;
        if (subscribeProductRes != null && subscribeProductRes.getStatusCode() == 0 && (successRes = subscribeProductRes.getSuccessRes()) != null) {
            C605280Nhr c605280Nhr = ((ProductSubscribeActionHandler) aLambdaS487S0200000_14.l1).LIZLLL;
            String str4 = null;
            if (c605280Nhr != null) {
                str = c605280Nhr.LIZ;
            } else {
                str = null;
            }
            C605060NhV c605060NhV = successRes.get(str);
            if (c605060NhV != null) {
                View view = (View) aLambdaS487S0200000_14.l0;
                ProductSubscribeActionHandler productSubscribeActionHandler = (ProductSubscribeActionHandler) aLambdaS487S0200000_14.l1;
                ECToastUtils.INSTANCE.showToast(view.getContext(), c605060NhV.LIZJ(), Boolean.FALSE);
                C597200NNr c597200NNr = productSubscribeActionHandler.LIZIZ;
                if (c597200NNr != null) {
                    c597200NNr.V.put("product_is_appointed", Boolean.TRUE);
                    InterfaceC605340Nhx interfaceC605340Nhx = productSubscribeActionHandler.LIZ;
                    interfaceC605340Nhx.LIZJ(C597190NNq.LIZ(c597200NNr, interfaceC605340Nhx.LIZ()));
                }
                ShopSlcProductItemV2 shopSlcProductItemV2 = productSubscribeActionHandler.LIZJ;
                if (shopSlcProductItemV2 != null) {
                    shopSlcProductItemV2.d.put("product_is_appointed", Boolean.TRUE);
                    InterfaceC605340Nhx interfaceC605340Nhx2 = productSubscribeActionHandler.LIZ;
                    interfaceC605340Nhx2.LIZJ(C597150NNm.LIZ(shopSlcProductItemV2, interfaceC605340Nhx2.LIZ()));
                }
                Activity activityFindActivity = ECUIExtensionsKt.findActivity(view.getContext());
                if (activityFindActivity != null && (iECHostService = (IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)) != null && (calendarService = iECHostService.getCalendarService()) != 0) {
                    C605280Nhr c605280Nhr2 = productSubscribeActionHandler.LIZLLL;
                    if (c605280Nhr2 != null) {
                        lValueOf = Long.valueOf(c605280Nhr2.LIZJ);
                    } else {
                        lValueOf = null;
                    }
                    long j = 1000;
                    long jLJII = C337620D5h.LJII(lValueOf) * j;
                    C605280Nhr c605280Nhr3 = productSubscribeActionHandler.LIZLLL;
                    if (c605280Nhr3 != null) {
                        lValueOf2 = Long.valueOf(c605280Nhr3.LIZJ);
                    } else {
                        lValueOf2 = null;
                    }
                    long jLJII2 = C337620D5h.LJII(lValueOf2) * j;
                    String strLJIIIZ = C337620D5h.LJIIIZ(c605060NhV.LIZIZ());
                    String strLJIIIZ2 = C337620D5h.LJIIIZ(c605060NhV.LIZ());
                    StringBuilder sb = StringBuilderCache.get();
                    C605280Nhr c605280Nhr4 = productSubscribeActionHandler.LIZLLL;
                    if (c605280Nhr4 != null) {
                        str3 = c605280Nhr4.LIZ;
                    } else {
                        str3 = null;
                    }
                    sb.append(C337620D5h.LJIIIZ(str3));
                    sb.append(':');
                    C605280Nhr c605280Nhr5 = productSubscribeActionHandler.LIZLLL;
                    if (c605280Nhr5 != null) {
                        lValueOf3 = Long.valueOf(c605280Nhr5.LIZJ);
                    } else {
                        lValueOf3 = null;
                    }
                    sb.append(lValueOf3);
                    sb.append("shop");
                    calendarService.LIZ(activityFindActivity, strLJIIIZ, strLJIIIZ2, jLJII, jLJII2, StringBuilderCache.release(sb), new InterfaceC605910Nis() { // from class: X.0Nir
                        @Override // X.InterfaceC605910Nis
                        public final void onResult(boolean z, int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (z) {
                                ECLogService.INSTANCE.tag("productsubscribe").i("addCalendar success");
                                return;
                            }
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("productsubscribe");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("addCalendar failed,errorCode:");
                            sb2.append(i);
                            sb2.append(",msg:");
                            sb2.append(msg);
                            eCLoggerTag.i(StringBuilderCache.release(sb2));
                        }
                    });
                }
                Event event = new Event("ecom.shop.update_product_notify_status", System.currentTimeMillis(), null);
                Pair[] pairArr = new Pair[4];
                C605280Nhr c605280Nhr6 = productSubscribeActionHandler.LIZLLL;
                if (c605280Nhr6 != null) {
                    str4 = c605280Nhr6.LIZ;
                }
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                pairArr[0] = TuplesKt.to("product_id", str4);
                pairArr[1] = TuplesKt.to("from", "product_list");
                pairArr[2] = TuplesKt.to("status", "open");
                pairArr[3] = TuplesKt.to("sec_shop_id", productSubscribeActionHandler.LIZ.LIZLLL());
                event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
                EventCenter.enqueueEvent(event);
                InterfaceC605340Nhx interfaceC605340Nhx3 = productSubscribeActionHandler.LIZ;
                Pair[] pairArr2 = new Pair[2];
                pairArr2[0] = TuplesKt.to("module_name", "101");
                C605280Nhr c605280Nhr7 = productSubscribeActionHandler.LIZLLL;
                if (c605280Nhr7 != null && (str2 = c605280Nhr7.LIZ) != null) {
                    str5 = str2;
                }
                pairArr2[1] = TuplesKt.to("element_id", str5);
                interfaceC605340Nhx3.LIZIZ(MapsKt__MapsKt.mutableMapOf(pairArr2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        String imprId;
        C602430NdG<List<C598460NSn>> c602430NdG;
        C602430NdG<List<C0NR5>> c602430NdG2;
        Object next;
        C602430NdG<String> c602430NdG3;
        C602430NdG<String> c602430NdG4;
        StoreV3SearchResponseExpDTO storeV3SearchResponseExpDTO = (StoreV3SearchResponseExpDTO) obj;
        if (storeV3SearchResponseExpDTO.getStatusCode() != 0) {
            ((C598360NSd) aLambdaS487S0200000_14.l1).LJIILL("0");
            C0NSU c0nsu = (C0NSU) aLambdaS487S0200000_14.l0;
            ErrorDomain.NET.getCode();
            storeV3SearchResponseExpDTO.getStatusCode();
            storeV3SearchResponseExpDTO.getStatusMsg();
            c0nsu.LIZIZ();
        } else {
            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "request_end");
            C598280NRv c598280NRv = SearchProductListResponseVO.Companion;
            Intrinsics.checkNotNull(storeV3SearchResponseExpDTO);
            c598280NRv.getClass();
            StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ = C598280NRv.LIZ(storeV3SearchResponseExpDTO);
            C598360NSd c598360NSd = (C598360NSd) aLambdaS487S0200000_14.l1;
            c598360NSd.getClass();
            storeV3SearchResponseExpDTO.getLogPb();
            c598360NSd.LIZLLL.setLogPb(storeV3SearchResponseExpDTO.getLogPb());
            StoreV2RequestParam storeV2RequestParam = c598360NSd.LJIIJJI;
            LogPbDTO logPb = storeV3SearchResponseExpDTO.getLogPb();
            Long lValueOf = null;
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            storeV2RequestParam.setSearchId(imprId);
            ((C598360NSd) aLambdaS487S0200000_14.l1).LJIILL(ProfileManager.VERSION);
            C598360NSd c598360NSd2 = (C598360NSd) aLambdaS487S0200000_14.l1;
            C0NSU c0nsu2 = (C0NSU) aLambdaS487S0200000_14.l0;
            Function1<StoreV2ProductListResponseVO, Unit> function1 = c598360NSd2.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(storeV2ProductListResponseVOLIZ);
            }
            C602430NdG<List<C598460NSn>> c602430NdG5 = c598360NSd2.LJ;
            if ((c602430NdG5 == null || c602430NdG5.getValue() == null) && (c602430NdG = c598360NSd2.LJ) != null) {
                c602430NdG.LIZ(storeV2ProductListResponseVOLIZ.getGoodTypes());
            }
            C602430NdG<List<C0NR5>> c602430NdG6 = c598360NSd2.LJFF;
            if ((c602430NdG6 == null || c602430NdG6.getValue() == null) && (c602430NdG2 = c598360NSd2.LJFF) != null) {
                c602430NdG2.LIZ(storeV2ProductListResponseVOLIZ.getSortTypes());
            }
            if (C337620D5h.LIZJ(storeV2ProductListResponseVOLIZ.getMaterialTitle()) && (((c602430NdG3 = c598360NSd2.LJI) == null || c602430NdG3.getValue() == null) && (c602430NdG4 = c598360NSd2.LJI) != null)) {
                c602430NdG4.LIZ(storeV2ProductListResponseVOLIZ.getMaterialTitle());
            }
            ArrayList arrayList = new ArrayList();
            if (!storeV2ProductListResponseVOLIZ.getProducts().isEmpty()) {
                arrayList.addAll(c598360NSd2.LJIILLIIL(storeV2ProductListResponseVOLIZ.getProducts(), false));
            }
            if (!storeV2ProductListResponseVOLIZ.getRecommendProducts().isEmpty()) {
                c598360NSd2.LJIIJ = true;
                if (storeV2ProductListResponseVOLIZ.getProducts().isEmpty()) {
                    c598360NSd2.LJIIIZ = new C10712040t(true, true);
                } else {
                    c598360NSd2.LJIIIZ = new C10712040t(false, false);
                }
                arrayList.addAll(c598360NSd2.LJIILLIIL(storeV2ProductListResponseVOLIZ.getRecommendProducts(), true));
            }
            c0nsu2.LIZ(0, arrayList);
            c598360NSd2.LJIIJJI.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
            c598360NSd2.LJIIJJI.setHasMore(storeV2ProductListResponseVOLIZ.getHasMore());
            StoreV2RequestParam storeV2RequestParam2 = c598360NSd2.LJIIJJI;
            List<C598460NSn> goodTypes = storeV2ProductListResponseVOLIZ.getGoodTypes();
            if (goodTypes != null) {
                Iterator<T> it = goodTypes.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C598460NSn) next).LIZIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C598460NSn c598460NSn = (C598460NSn) next;
                if (c598460NSn != null) {
                    lValueOf = Long.valueOf(c598460NSn.LIZ);
                }
            }
            storeV2RequestParam2.setGoodsType(lValueOf);
            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "render_start");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS487S0200000_14 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$86(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2 A[LOOP:1: B:42:0x00ac->B:44:0x00b2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS487S0200000_14 r18, java.lang.Object r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$38(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ;
        Long cursor;
        Long cursor2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ?? EmptyList;
        int iIntValue;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ?? EmptyList2;
        int iIntValue2;
        String strLIZ;
        StoreV2ProductListResponseDTO storeV2ProductListResponseDTO = (StoreV2ProductListResponseDTO) obj;
        if (storeV2ProductListResponseDTO.getStatusCode() != 0) {
            ((C0NS3) aLambdaS487S0200000_14.l0).LIZIZ();
        } else {
            StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
            if (storeAggregatePageProductListDataSource.LJIIL) {
                C0NS0 c0ns0LIZ = null;
                if (storeAggregatePageProductListDataSource.LJIIIIZZ) {
                    Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                    ?? storeV2ProductListResponseVO = new StoreV2ProductListResponseVO();
                    List<C598450NSm> goodTypes = storeV2ProductListResponseDTO.getGoodTypes();
                    if (goodTypes != null) {
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(goodTypes, 10));
                        Iterator it = goodTypes.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(C598440NSl.LIZ((C598450NSm) it.next()));
                        }
                    } else {
                        arrayList3 = null;
                    }
                    storeV2ProductListResponseVO.setGoodTypes(arrayList3);
                    List<C0NR7> sortTypes = storeV2ProductListResponseDTO.getSortTypes();
                    if (sortTypes != null) {
                        arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
                        Iterator it2 = sortTypes.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(C0NR6.LIZ((C0NR7) it2.next()));
                        }
                    } else {
                        arrayList4 = null;
                    }
                    storeV2ProductListResponseVO.setSortTypes(arrayList4);
                    List<C604900NhF> products = storeV2ProductListResponseDTO.getProducts();
                    if (products != null) {
                        EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
                        for (C604900NhF dto : products) {
                            Intrinsics.checkNotNullParameter(dto, "dto");
                            C604890NhE c604890NhE = StoreV2ProductItemVO.R;
                            StoreV2ProductItemVO storeV2ProductItemVO = new StoreV2ProductItemVO() { // from class: X.0NRy
                                public static final /* synthetic */ int S = 0;

                                @Override // com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO, com.ss.android.ugc.aweme.kiwi.model.QModel
                                public final int modelType() {
                                    return 1;
                                }
                            };
                            c604890NhE.getClass();
                            C604890NhE.LIZJ(dto, storeV2ProductItemVO);
                            C604950NhK c604950NhKLJIIJ = dto.LJIIJ();
                            if (c604950NhKLJIIJ != null) {
                                strLIZ = c604950NhKLJIIJ.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            storeV2ProductItemVO.f5325J = C604890NhE.LIZ(strLIZ);
                            EmptyList2.add(storeV2ProductItemVO);
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    storeV2ProductListResponseVO.setProducts(EmptyList2);
                    storeV2ProductListResponseVO.setCursor(storeV2ProductListResponseDTO.getCursor());
                    storeV2ProductListResponseVO.setHasMore(storeV2ProductListResponseDTO.getHasMore());
                    storeV2ProductListResponseVO.setMaterialTitle(storeV2ProductListResponseDTO.getMaterialTitle());
                    StoreV2CartsInfoDTO cartsInfo = storeV2ProductListResponseDTO.getCartsInfo();
                    if (cartsInfo != null) {
                        c0ns0LIZ = C598320NRz.LIZ(cartsInfo);
                    }
                    storeV2ProductListResponseVO.setCartsInfo(c0ns0LIZ);
                    storeV2ProductListResponseVO.setLayoutType(storeV2ProductListResponseDTO.getLayout());
                    Integer recommendModuleType = storeV2ProductListResponseDTO.getRecommendModuleType();
                    if (recommendModuleType != null) {
                        iIntValue2 = recommendModuleType.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    storeV2ProductListResponseVO.setRecommendModuleType(iIntValue2);
                    storeV2ProductListResponseVO.setBottomModuleParams(storeV2ProductListResponseDTO.getBottomModuleParams());
                    storeV2ProductListResponseVO.setInnerflowSchema(storeV2ProductListResponseDTO.getInnerflowSchema());
                    List<C0NR2> selectButtons = storeV2ProductListResponseDTO.getSelectButtons();
                    C598020NQv c598020NQv = new C598020NQv();
                    c598020NQv.a = selectButtons;
                    storeV2ProductListResponseVO.setDiscountFilterButtons(c598020NQv);
                    storeV2ProductListResponseVO.setNextPageParams(storeV2ProductListResponseDTO.getNextPageParams());
                    storeV2ProductListResponseVO.setStyleType(storeV2ProductListResponseDTO.getStyleType());
                    storeV2ProductListResponseVOLIZ = storeV2ProductListResponseVO;
                } else {
                    Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                    ?? storeV2ProductListResponseVO2 = new StoreV2ProductListResponseVO();
                    List<C598450NSm> goodTypes2 = storeV2ProductListResponseDTO.getGoodTypes();
                    if (goodTypes2 != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(goodTypes2, 10));
                        Iterator it3 = goodTypes2.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(C598440NSl.LIZ((C598450NSm) it3.next()));
                        }
                    } else {
                        arrayList = null;
                    }
                    storeV2ProductListResponseVO2.setGoodTypes(arrayList);
                    List<C0NR7> sortTypes2 = storeV2ProductListResponseDTO.getSortTypes();
                    if (sortTypes2 != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes2, 10));
                        Iterator it4 = sortTypes2.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(C0NR6.LIZ((C0NR7) it4.next()));
                        }
                    } else {
                        arrayList2 = null;
                    }
                    storeV2ProductListResponseVO2.setSortTypes(arrayList2);
                    List<C604900NhF> products2 = storeV2ProductListResponseDTO.getProducts();
                    if (products2 != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products2, 10));
                        for (C604900NhF dto2 : products2) {
                            Intrinsics.checkNotNullParameter(dto2, "dto");
                            C604890NhE c604890NhE2 = StoreV2ProductItemVO.R;
                            StoreV2ProductItemVO storeV2ProductItemVO2 = new StoreV2ProductItemVO() { // from class: X.0NRy
                                public static final /* synthetic */ int S = 0;

                                @Override // com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO, com.ss.android.ugc.aweme.kiwi.model.QModel
                                public final int modelType() {
                                    return 1;
                                }
                            };
                            c604890NhE2.getClass();
                            C604890NhE.LIZJ(dto2, storeV2ProductItemVO2);
                            EmptyList.add(storeV2ProductItemVO2);
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    storeV2ProductListResponseVO2.setProducts(EmptyList);
                    storeV2ProductListResponseVO2.setCursor(storeV2ProductListResponseDTO.getCursor());
                    storeV2ProductListResponseVO2.setHasMore(storeV2ProductListResponseDTO.getHasMore());
                    storeV2ProductListResponseVO2.setMaterialTitle(storeV2ProductListResponseDTO.getMaterialTitle());
                    StoreV2CartsInfoDTO cartsInfo2 = storeV2ProductListResponseDTO.getCartsInfo();
                    if (cartsInfo2 != null) {
                        c0ns0LIZ = C598320NRz.LIZ(cartsInfo2);
                    }
                    storeV2ProductListResponseVO2.setCartsInfo(c0ns0LIZ);
                    storeV2ProductListResponseVO2.setLayoutType(storeV2ProductListResponseDTO.getLayout());
                    Integer recommendModuleType2 = storeV2ProductListResponseDTO.getRecommendModuleType();
                    if (recommendModuleType2 != null) {
                        iIntValue = recommendModuleType2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    storeV2ProductListResponseVO2.setRecommendModuleType(iIntValue);
                    storeV2ProductListResponseVO2.setBottomModuleParams(storeV2ProductListResponseDTO.getBottomModuleParams());
                    storeV2ProductListResponseVO2.setInnerflowSchema(storeV2ProductListResponseDTO.getInnerflowSchema());
                    List<C0NR2> selectButtons2 = storeV2ProductListResponseDTO.getSelectButtons();
                    C598020NQv c598020NQv2 = new C598020NQv();
                    c598020NQv2.a = selectButtons2;
                    storeV2ProductListResponseVO2.setDiscountFilterButtons(c598020NQv2);
                    storeV2ProductListResponseVO2.setNextPageParams(storeV2ProductListResponseDTO.getNextPageParams());
                    storeV2ProductListResponseVO2.setStyleType(storeV2ProductListResponseDTO.getStyleType());
                    storeV2ProductListResponseVOLIZ = storeV2ProductListResponseVO2;
                }
            } else if (storeAggregatePageProductListDataSource.LJIIIIZZ) {
                C598270NRu c598270NRu = StoreV2ProductListResponseVO.Companion;
                Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                storeV2ProductListResponseVOLIZ = C598270NRu.LIZIZ(c598270NRu, storeV2ProductListResponseDTO);
            } else {
                C598270NRu c598270NRu2 = StoreV2ProductListResponseVO.Companion;
                Intrinsics.checkNotNull(storeV2ProductListResponseDTO);
                storeV2ProductListResponseVOLIZ = C598270NRu.LIZ(c598270NRu2, storeV2ProductListResponseDTO);
            }
            Function1<StoreV2ProductListResponseVO, Unit> function1 = ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIIJ;
            if (function1 != null) {
                function1.invoke(storeV2ProductListResponseVOLIZ);
            }
            ArrayList arrayList5 = new ArrayList();
            StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource2 = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
            if (storeAggregatePageProductListDataSource2.LJIIIIZZ && storeAggregatePageProductListDataSource2.LJIIL && (cursor2 = storeAggregatePageProductListDataSource2.LIZLLL.getCursor()) != null && cursor2.longValue() == 0 && ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIILJJIL && (!storeV2ProductListResponseVOLIZ.getProducts().isEmpty())) {
                C598290NRw c598290NRw = new C598290NRw();
                String string = ResUtilKt.getString(R.string.__res_0x7f112957);
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                c598290NRw.T = string;
                c598290NRw.U = false;
                arrayList5.add(c598290NRw);
            }
            StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource3 = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
            if (storeAggregatePageProductListDataSource3.LJIIIIZZ && storeAggregatePageProductListDataSource3.LJIIL && (cursor = storeAggregatePageProductListDataSource3.LIZLLL.getCursor()) != null && cursor.longValue() == 0 && !((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LJIILJJIL && storeV2ProductListResponseVOLIZ.getProducts().isEmpty() && !storeV2ProductListResponseVOLIZ.getHasMore()) {
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZJ.postValue(LoadStatus.InitializeEmpty);
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setHasMore(false);
            } else {
                StoreV2RequestParam storeV2RequestParam = ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(storeV2RequestParam.getTabVisitHis());
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(storeV2ProductListResponseVOLIZ.getProducts(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(137), 30, null));
                storeV2RequestParam.setTabVisitHis(StringBuilderCache.release(sb));
                arrayList5.addAll(storeV2ProductListResponseVOLIZ.getProducts());
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setHasMore(storeV2ProductListResponseVOLIZ.getHasMore());
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
                ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setPageParam(storeV2ProductListResponseVOLIZ.getNextPageParams());
                StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource4 = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
                if (storeAggregatePageProductListDataSource4.LJIIIIZZ && !storeAggregatePageProductListDataSource4.LJIIL && !storeV2ProductListResponseVOLIZ.getHasMore()) {
                    StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource5 = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
                    storeAggregatePageProductListDataSource5.LJIIL = true;
                    storeAggregatePageProductListDataSource5.LIZLLL.setHasMore(true);
                    ((StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1).LIZLLL.setCursor(0L);
                    StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource6 = (StoreAggregatePageProductListDataSource) aLambdaS487S0200000_14.l1;
                    storeAggregatePageProductListDataSource6.LIZLLL.setPageParam(storeAggregatePageProductListDataSource6.LJIILIIL);
                }
                ((C0NS3) aLambdaS487S0200000_14.l0).LIZ(arrayList5);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036f A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0389 A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0395 A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c2 A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f7 A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0345 A[Catch: Exception -> 0x03cc, TryCatch #0 {Exception -> 0x03cc, blocks: (B:3:0x0017, B:5:0x003a, B:10:0x0043, B:12:0x005e, B:13:0x0060, B:16:0x0092, B:18:0x00ed, B:24:0x00fe, B:27:0x010f, B:30:0x012a, B:33:0x013b, B:36:0x014c, B:39:0x015d, B:41:0x01a3, B:42:0x01a7, B:44:0x01db, B:45:0x01e8, B:47:0x01ee, B:48:0x0200, B:50:0x0217, B:54:0x021f, B:55:0x0227, B:57:0x022d, B:58:0x0241, B:60:0x0247, B:61:0x024f, B:63:0x0255, B:64:0x0269, B:67:0x027d, B:68:0x0284, B:70:0x028a, B:71:0x02cb, B:72:0x02d4, B:74:0x02e8, B:83:0x02fe, B:86:0x0310, B:89:0x031c, B:92:0x0333, B:94:0x0345, B:98:0x034e, B:100:0x036f, B:104:0x0378, B:106:0x0389, B:107:0x038f, B:109:0x0395, B:110:0x0399, B:111:0x03c2, B:82:0x02f7, B:19:0x00f2), top: B:120:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$64(kotlin.jvm.internal.ALambdaS487S0200000_14 r39, java.lang.Object r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$64(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        int iValueOf;
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context activity = (Context) aLambdaS487S0200000_14.l0;
        Uri uri = (Uri) aLambdaS487S0200000_14.l1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ECShopSearchParam.Companion.getClass();
        String queryParameter = uri.getQueryParameter("uid");
        if (queryParameter == null) {
            queryParameter = C0NU4.LIZ(uri, "kol_id");
        }
        String queryParameter2 = uri.getQueryParameter("sec_uid");
        if (queryParameter2 == null) {
            queryParameter2 = C0NU4.LIZ(uri, "sec_kol_id)");
        }
        ECShopSearchParam eCShopSearchParam = new ECShopSearchParam(queryParameter, queryParameter2, C0NU4.LIZ(uri, "shop_id"), C0NU4.LIZ(uri, "sec_shop_id"));
        eCShopSearchParam.setSearchSuggestWords((List) GsonProtectorUtils.fromJson(new Gson(), C0NU4.LIZ(uri, "search_suggest_words"), new TypeToken<List<? extends SearchSuggestWord>>() { // from class: X.0E4V
        }.getType()));
        eCShopSearchParam.getStoreAccountParam().setUserId(C0NU4.LIZ(uri, "uid"));
        eCShopSearchParam.getStoreAccountParam().setSecUserId(C0NU4.LIZ(uri, "sec_uid"));
        eCShopSearchParam.setStoreHotSearch(Intrinsics.areEqual(C0NU4.LIZ(uri, "is_store_hot_search"), ProfileManager.VERSION));
        eCShopSearchParam.putPassThroughParam("is_store_hot_search", Boolean.valueOf(eCShopSearchParam.isStoreHotSearch()));
        eCShopSearchParam.setSearchKeyword(C0NU4.LIZ(uri, "search_keyword"));
        eCShopSearchParam.setEnterMethod(C0NU4.LIZ(uri, "enter_method"));
        eCShopSearchParam.setEntranceLocation(C0NU4.LIZ(uri, "entrance_location"));
        eCShopSearchParam.setEnterFromSecond(C0NU4.LIZ(uri, "enter_from_second"));
        try {
            iValueOf = Integer.valueOf(Integer.parseInt(C0NU4.LIZ(uri, "follow_status")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sea.ro.ECShopSearchParam$Companion", "gefuri", "java/lang/Exception", ProfileManager.VERSION);
            iValueOf = -1;
        }
        eCShopSearchParam.setFollowStatus(iValueOf);
        eCShopSearchParam.setEnableHideFloatLive(Intrinsics.areEqual(C0NU4.LIZ(uri, "enable_hide_float_live"), ProfileManager.VERSION));
        eCShopSearchParam.putPassThroughParam("enter_from_second", eCShopSearchParam.getEnterFromSecond());
        eCShopSearchParam.putPassThroughParam("shop_id", eCShopSearchParam.getShopId());
        eCShopSearchParam.setSearchParams(C0NU4.LIZ(uri, "search_params"));
        eCShopSearchParam.putPassThroughParam("pass_through_api", C0NU4.LIZ(uri, "pass_through_api"));
        eCShopSearchParam.putPassThroughParam("metaInfo", C0NU4.LIZ(uri, "metaInfo"));
        eCShopSearchParam.setStoreSourcePage(C0NU4.LIZ(uri, "store_source_page"));
        eCShopSearchParam.setStoreSourceMethod(C0NU4.LIZ(uri, "store_source_method"));
        eCShopSearchParam.setStoreGroupType(C0NU4.LIZ(uri, "store_group_type"));
        eCShopSearchParam.setEnterFrom(eCShopSearchParam.getEntranceLocation());
        eCShopSearchParam.setSearchHint(C0NU4.LIZ(uri, "search_hint"));
        eCShopSearchParam.setInitSearchText(C0NU4.LIZ(uri, "init_search_text"));
        eCShopSearchParam.setEntranceInfo(C0NU4.LIZ(uri, "entrance_info"));
        eCShopSearchParam.setTempId(C0NU4.LIZ(uri, "temp_id"));
        eCShopSearchParam.setRoomId(C0NU4.LIZ(uri, "room_id"));
        eCShopSearchParam.setAnchorId(C0NU4.LIZ(uri, "anchor_id"));
        eCShopSearchParam.setTabNameSecond(uri.getQueryParameter("tab_name_second"));
        eCShopSearchParam.setTabLabel(C0NU4.LIZ(uri, "tab_label"));
        eCShopSearchParam.setTabName(uri.getQueryParameter("tab_name"));
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(C0NU4.LIZ(uri, "share_params"));
        boolean z = true;
        if (jSONObjectLJIJI != null && C337620D5h.LIZJ(jSONObjectLJIJI.optString("is_ec_shopping")) && Intrinsics.areEqual(jSONObjectLJIJI.optString("is_ec_shopping"), ProfileManager.VERSION)) {
            eCShopSearchParam.setEcShare(true);
            eCShopSearchParam.setShareContent(jSONObjectLJIJI.optString("share_content"));
            eCShopSearchParam.setShareObject(jSONObjectLJIJI.optString("share_object"));
            if (Intrinsics.areEqual(eCShopSearchParam.getShareContent(), "shop")) {
                eCShopSearchParam.setEntranceLocation("share_alert");
            }
        }
        if (eCShopSearchParam.getSearchKeyword().length() <= 0) {
            z = false;
        }
        if (z) {
            eCShopSearchParam.putPassThroughParam("page_name", eCShopSearchParam.getEnterFromSecond());
            Intent intent = new Intent(activity, (Class<?>) ShopSearchResultActivity.class);
            intent.putExtra("search_param", eCShopSearchParam);
            intent.putExtra("is_from_search_activity", false);
            intent.putExtra("uri", uri.toString());
            intent.putExtra("source_btm_token", uri.getQueryParameter("source_btm_token"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else {
            Intent intent2 = new Intent(activity, (Class<?>) ECShopSearchActivity.class);
            Intrinsics.checkNotNull(eCShopSearchParam, "null cannot be cast to non-null type java.io.Serializable");
            intent2.putExtra("search_param", eCShopSearchParam);
            intent2.putExtra("source_btm_token", uri.getQueryParameter("source_btm_token"));
            C0NYP.LJI(intent2, uri.getQueryParameter("entrance_info"), StringExtensionsKt.toJSONObjectOrNull(uri.getQueryParameter("ec_shop_inner_info")));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS487S0200000_14 aLambdaS487S0200000_14, Object obj) {
        int iValueOf;
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context activity = (Context) aLambdaS487S0200000_14.l0;
        Uri uri = (Uri) aLambdaS487S0200000_14.l1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ECWindowSearchParam.Companion.getClass();
        String queryParameter = uri.getQueryParameter("uid");
        if (queryParameter == null) {
            queryParameter = C0DTW.LIZIZ(uri, "kol_id");
        }
        String queryParameter2 = uri.getQueryParameter("sec_uid");
        if (queryParameter2 == null) {
            queryParameter2 = C0DTW.LIZIZ(uri, "sec_kol_id)");
        }
        ECWindowSearchParam eCWindowSearchParam = new ECWindowSearchParam(queryParameter, queryParameter2, C0DTW.LIZIZ(uri, "shop_id"), C0DTW.LIZIZ(uri, "sec_shop_id"));
        eCWindowSearchParam.setSearchSuggestWords((List) GsonProtectorUtils.fromJson(new Gson(), C0DTW.LIZIZ(uri, "search_suggest_words"), new TypeToken<List<? extends WindowSearchSuggestWord>>() { // from class: X.0Nj0
        }.getType()));
        eCWindowSearchParam.getStoreAccountParam().setUserId(C0DTW.LIZIZ(uri, "uid"));
        eCWindowSearchParam.getStoreAccountParam().setSecUserId(C0DTW.LIZIZ(uri, "sec_uid"));
        eCWindowSearchParam.setStoreHotSearch(Intrinsics.areEqual(C0DTW.LIZIZ(uri, "is_store_hot_search"), ProfileManager.VERSION));
        eCWindowSearchParam.putPassThroughParam("is_store_hot_search", Boolean.valueOf(eCWindowSearchParam.isStoreHotSearch()));
        eCWindowSearchParam.setSearchKeyword(C0DTW.LIZIZ(uri, "search_keyword"));
        eCWindowSearchParam.setEnterMethod(C0DTW.LIZIZ(uri, "enter_method"));
        eCWindowSearchParam.setEntranceLocation(C0DTW.LIZIZ(uri, "entrance_location"));
        eCWindowSearchParam.setEnterFromSecond(C0DTW.LIZIZ(uri, "enter_from_second"));
        try {
            iValueOf = Integer.valueOf(Integer.parseInt(C0DTW.LIZIZ(uri, "follow_status")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.ro.ECWindowSearchParam$Companion", "gefuri", "java/lang/Exception", ProfileManager.VERSION);
            iValueOf = -1;
        }
        eCWindowSearchParam.setFollowStatus(iValueOf);
        eCWindowSearchParam.setEnableHideFloatLive(Intrinsics.areEqual(C0DTW.LIZIZ(uri, "enable_hide_float_live"), ProfileManager.VERSION));
        eCWindowSearchParam.putPassThroughParam("enter_from_second", eCWindowSearchParam.getEnterFromSecond());
        String shopId = eCWindowSearchParam.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        eCWindowSearchParam.putPassThroughParam("shop_id", shopId);
        eCWindowSearchParam.setSearchParams(C0DTW.LIZIZ(uri, "search_params"));
        eCWindowSearchParam.putPassThroughParam("pass_through_api", C0DTW.LIZIZ(uri, "pass_through_api"));
        eCWindowSearchParam.putPassThroughParam("metaInfo", C0DTW.LIZIZ(uri, "metaInfo"));
        eCWindowSearchParam.setStoreSourcePage(C0DTW.LIZIZ(uri, "store_source_page"));
        eCWindowSearchParam.setStoreSourceMethod(C0DTW.LIZIZ(uri, "store_source_method"));
        eCWindowSearchParam.setStoreGroupType(C0DTW.LIZIZ(uri, "store_group_type"));
        eCWindowSearchParam.setEnterFrom(eCWindowSearchParam.getEntranceLocation());
        eCWindowSearchParam.setSearchHint(C0DTW.LIZIZ(uri, "search_hint"));
        eCWindowSearchParam.setEntranceInfo(C0DTW.LIZIZ(uri, "entrance_info"));
        eCWindowSearchParam.setTempId(C0DTW.LIZIZ(uri, "temp_id"));
        eCWindowSearchParam.setRoomId(C0DTW.LIZIZ(uri, "room_id"));
        eCWindowSearchParam.setAnchorId(C0DTW.LIZIZ(uri, "anchor_id"));
        eCWindowSearchParam.setTabNameSecond(uri.getQueryParameter("tab_name_second"));
        eCWindowSearchParam.setTabLabel(C0DTW.LIZIZ(uri, "tab_label"));
        eCWindowSearchParam.setTabName(uri.getQueryParameter("tab_name"));
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(C0DTW.LIZIZ(uri, "share_params"));
        boolean z = true;
        if (jSONObjectLJIJI != null && C337620D5h.LIZJ(jSONObjectLJIJI.optString("is_ec_shopping")) && Intrinsics.areEqual(jSONObjectLJIJI.optString("is_ec_shopping"), ProfileManager.VERSION)) {
            eCWindowSearchParam.setEcShare(true);
            eCWindowSearchParam.setShareContent(jSONObjectLJIJI.optString("share_content"));
            eCWindowSearchParam.setShareObject(jSONObjectLJIJI.optString("share_object"));
            if (Intrinsics.areEqual(eCWindowSearchParam.getShareContent(), "showcase")) {
                eCWindowSearchParam.setEntranceLocation("share_alert");
            }
        }
        if (eCWindowSearchParam.getSearchKeyword().length() <= 0) {
            z = false;
        }
        if (z) {
            eCWindowSearchParam.putPassThroughParam("page_name", eCWindowSearchParam.getEnterFromSecond());
            Intent intent = new Intent(activity, (Class<?>) WindowSearchResultActivity.class);
            intent.putExtra("search_param", eCWindowSearchParam);
            intent.putExtra("is_from_search_activity", false);
            intent.putExtra("uri", uri.toString());
            intent.putExtra("source_btm_token", uri.getQueryParameter("source_btm_token"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else {
            Intent intent2 = new Intent(activity, (Class<?>) ECWindowSearchActivity.class);
            Intrinsics.checkNotNull(eCWindowSearchParam, "null cannot be cast to non-null type java.io.Serializable");
            intent2.putExtra("search_param", eCWindowSearchParam);
            intent2.putExtra("source_btm_token", uri.getQueryParameter("source_btm_token"));
            C608470Nn0.LJFF(intent2, uri.getQueryParameter("entrance_info"), StringExtensionsKt.toJSONObjectOrNull(uri.getQueryParameter("ec_shop_inner_info")));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS487S0200000_14 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS487S0200000_14.invoke$67(kotlin.jvm.internal.ALambdaS487S0200000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(ECShopGuessLikeCardGroupPresenter eCShopGuessLikeCardGroupPresenter, ECShopGuessLikeCardGroupPresenter$adapter$1 eCShopGuessLikeCardGroupPresenter$adapter$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCShopGuessLikeCardGroupPresenter;
        this.l1 = eCShopGuessLikeCardGroupPresenter$adapter$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super ECUIPromotion, Unit> function12, C625210OXk c625210OXk) {
        super(1);
        this.$t = c625210OXk;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function2 function2, Function2<? super Boolean, ? super Throwable, Unit> function22, ECHybridDataEngine eCHybridDataEngine) {
        super(1);
        this.$t = eCHybridDataEngine;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(C588100MvF c588100MvF, ECMallFeedComponent eCMallFeedComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c588100MvF;
        this.l1 = eCMallFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(RefreshLayout refreshLayout, ECMallFragment eCMallFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = refreshLayout;
        this.l1 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS487S0200000_14(C623220OPt c623220OPt, StringBuilder sb, int i) {
        super(1);
        this.$t = i;
        this.l0 = c623220OPt;
        this.l1 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(Function1 function1, Function1<? super ECCurrentPromotion, Unit> function12, ECShopHeaderPreviewGroupPresenter eCShopHeaderPreviewGroupPresenter) {
        super(1);
        this.$t = eCShopHeaderPreviewGroupPresenter;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS487S0200000_14(C0NSU c0nsu, C0NSU<StoreV2ProductItemVO> c0nsu2, StoreAggregatePageProductListDataSource storeAggregatePageProductListDataSource) {
        super(1);
        this.$t = storeAggregatePageProductListDataSource;
        this.l0 = c0nsu;
        this.l1 = c0nsu2;
    }
}
