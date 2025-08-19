package kotlin.jvm.internal;

import X.C084G;
import X.C0D83;
import X.C0NMK;
import X.C0NO8;
import X.C0NOU;
import X.C0NOW;
import X.C0NPE;
import X.C0NXQ;
import X.C0OAI;
import X.C0OAM;
import X.C0OG0;
import X.C0OG4;
import X.C0OGK;
import X.C0OJ6;
import X.C0OJ7;
import X.C0OOI;
import X.C0OP6;
import X.C0OSP;
import X.C0OT7;
import X.C0OTT;
import X.C291470BNu;
import X.C321390Cc2;
import X.C337620D5h;
import X.C357980Dtx;
import X.C358020Du1;
import X.C358040Du3;
import X.C589660Mxl;
import X.C591350N1e;
import X.C592310N4w;
import X.C595080NFn;
import X.C597200NNr;
import X.C599390NWc;
import X.C600390NZy;
import X.C600710NaU;
import X.C600760NaZ;
import X.C603250Nea;
import X.C604410NgS;
import X.C608240Nmd;
import X.C608410Nmu;
import X.C610250Nps;
import X.C611280NrX;
import X.C611310Nra;
import X.C620530OFk;
import X.C621440OIx;
import X.C622130OLo;
import X.InterfaceC604450NgW;
import X.InterfaceC607050Nki;
import X.InterfaceC607160Nkt;
import X.RunnableC409101bi;
import X.RunnableC604420NgT;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.TextViewExtKt;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.core.widget.ECAuctionStatusLayout;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkFetcher;
import com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.utils.quick.GenericUniqueModule;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.bytedance.android.livesdk.livecommerce.ability.LiveAtomicAbilityCenter;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.IronListHeaderInfoLayout;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryLayout;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.ECPromotionListHeaderLayout;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.avatar.ECPromotionListShopAvatarView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.info.ECPromotionListShopInfoLayout;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.BubbleLayout;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEnhancedSearchEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionHeaderStoreEntranceType;
import com.bytedance.android.livesdk.livecommerce.playback.list.top.PlaybackPromotionListHeadPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionCardPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.ligo.api.ILigoService;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.api.p011default.DefaultLigoViewManager;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.store.adapter.ShopGenericHolder$initMgrOnceHelper$2$1;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.lifecycle.StoreLogLifecycle;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.holder.ShopWindowGenericHolder$initMgrOnceHelper$2$1;
import com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.WindowEventContext;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotsaleRecommendPCGPresenter;
import com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.router.ECWindowRouter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.ShoppingMallWholePageFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS288S0300000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(C589660Mxl c589660Mxl, C589660Mxl c589660Mxl2, Map.Entry<String, Pair<ECHybridNetworkVO, String>> entry, ECHybridNetworkVO eCHybridNetworkVO) {
        super(0);
        this.$t = eCHybridNetworkVO;
        this.l2 = c589660Mxl;
        this.l0 = c589660Mxl2;
        this.l1 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(C0NOU c0nou, C0NOU<C0NPE> c0nou2, View view, Fragment fragment) {
        super(0);
        this.$t = fragment;
        this.l2 = c0nou;
        this.l1 = c0nou2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(C611280NrX c611280NrX, BaseTabViewModel baseTabViewModel, WindowV2ProductItemVO windowV2ProductItemVO, int i) {
        super(0);
        this.$t = i;
        this.l2 = c611280NrX;
        this.l1 = baseTabViewModel;
        this.l0 = windowV2ProductItemVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(C0OJ7 c0oj7, ECPromotionListHeaderLayout eCPromotionListHeaderLayout, C0OJ6 c0oj6, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0oj7;
        this.l2 = eCPromotionListHeaderLayout;
        this.l1 = c0oj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECNetImageView eCNetImageView, ECUIPromotion eCUIPromotion, Query query, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCNetImageView;
        this.l0 = eCUIPromotion;
        this.l1 = query;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECLynxCard eCLynxCard, C610250Nps c610250Nps, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCLynxCard;
        this.l2 = c610250Nps;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(CommerceBaseResponse commerceBaseResponse, ECStorePerfMonitor eCStorePerfMonitor, ECStoreParam eCStoreParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceBaseResponse;
        this.l2 = eCStorePerfMonitor;
        this.l1 = eCStoreParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(WindowV2ProductItemVO windowV2ProductItemVO, ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1 eCWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1, ECWindowHotsaleRecommendPCGPresenter eCWindowHotsaleRecommendPCGPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowV2ProductItemVO;
        this.l1 = eCWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1;
        this.l2 = eCWindowHotsaleRecommendPCGPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(LiveAtomicAbilityCenter liveAtomicAbilityCenter, LiveAtomicAbilityCenter liveAtomicAbilityCenter2, Context context, C0OSP<T> c0osp) {
        super(0);
        this.$t = c0osp;
        this.l2 = liveAtomicAbilityCenter;
        this.l1 = liveAtomicAbilityCenter2;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(PromotionJumpDispatcher promotionJumpDispatcher, Context context, BtmModel btmModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = promotionJumpDispatcher;
        this.l1 = context;
        this.l0 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(IronListHeaderEntryLayout ironListHeaderEntryLayout, IronListHeaderEntryLayout ironListHeaderEntryLayout2, List<ECPromotionEntry> list, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = ironListHeaderEntryLayout;
        this.l0 = ironListHeaderEntryLayout2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECPromotionListShopInfoLayout eCPromotionListShopInfoLayout, IronListHeaderInfoLayout ironListHeaderInfoLayout, C0OJ6 c0oj6, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCPromotionListShopInfoLayout;
        this.l0 = ironListHeaderInfoLayout;
        this.l1 = c0oj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECPromotionListShopInfoLayout eCPromotionListShopInfoLayout, ECPromotionListShopAvatarView eCPromotionListShopAvatarView, C0OJ6 c0oj6, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCPromotionListShopInfoLayout;
        this.l0 = eCPromotionListShopAvatarView;
        this.l1 = c0oj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(PlaybackPromotionListHeadPresenter playbackPromotionListHeadPresenter, C0OG4 c0og4, BtmModel btmModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = playbackPromotionListHeadPresenter;
        this.l0 = c0og4;
        this.l1 = btmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(LivePromotionCard livePromotionCard, PromotionParams promotionParams, C0OP6 c0op6, int i) {
        super(0);
        this.$t = i;
        this.l2 = livePromotionCard;
        this.l1 = promotionParams;
        this.l0 = c0op6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(PromotionListEventActionImpl promotionListEventActionImpl, PromotionParams promotionParams, C0OP6 c0op6, int i) {
        super(0);
        this.$t = i;
        this.l2 = promotionListEventActionImpl;
        this.l1 = promotionParams;
        this.l0 = c0op6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(LivePromotionCardV2 livePromotionCardV2, PromotionParams promotionParams, C0OP6 c0op6, int i) {
        super(0);
        this.$t = i;
        this.l2 = livePromotionCardV2;
        this.l1 = promotionParams;
        this.l0 = c0op6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECMallFeedComponent eCMallFeedComponent, HomePageDTO homePageDTO, ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCMallFeedComponent;
        this.l0 = homePageDTO;
        this.l1 = eCMallFeedImagePrefetchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(ECMallFeedComponent eCMallFeedComponent, ECMallFeedComponent eCMallFeedComponent2, Map<String, ? extends Object> map, Set<String> set) {
        super(0);
        this.$t = set;
        this.l2 = eCMallFeedComponent;
        this.l1 = eCMallFeedComponent2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(MallDeliveryMonitor mallDeliveryMonitor, MallDeliveryMonitor.MallDeliveryLifecycleCallback mallDeliveryLifecycleCallback, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = mallDeliveryMonitor;
        this.l2 = mallDeliveryLifecycleCallback;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECShopTopBarBackPresenterV2 eCShopTopBarBackPresenterV2, View view, C600760NaZ c600760NaZ, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCShopTopBarBackPresenterV2;
        this.l0 = view;
        this.l1 = c600760NaZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2, ShopSlcProductItemV2 shopSlcProductItemV2, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = shopSlicedProductCardPresenterV2;
        this.l1 = shopSlcProductItemV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECWindowViewModel eCWindowViewModel, WindowTabInfoProvider windowTabInfoProvider, InterfaceC607050Nki interfaceC607050Nki, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCWindowViewModel;
        this.l0 = windowTabInfoProvider;
        this.l1 = interfaceC607050Nki;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECWindowRouter eCWindowRouter, Uri uri, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = eCWindowRouter;
        this.l1 = uri;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(MallSloganLoadingComponent mallSloganLoadingComponent, View view, View.OnClickListener onClickListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = mallSloganLoadingComponent;
        this.l1 = view;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Object obj, Object obj2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<List<ToolVO>> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l1 = obj;
        this.l2 = obj2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(Throwable th, StoreLogLifecycle storeLogLifecycle, CommerceBaseResponse commerceBaseResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = th;
        this.l2 = storeLogLifecycle;
        this.l0 = commerceBaseResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(List list, List<String> list2, HybridFetchDefault hybridFetchDefault, List<String> list3) {
        super(0);
        this.$t = list3;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = hybridFetchDefault;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Map map, Map<String, String> map2, Context context, BtmModel btmModel) {
        super(0);
        this.$t = btmModel;
        this.l2 = map;
        this.l1 = map2;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Set set, Set<String> set2, Map<String, ? extends Object> map, ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment) {
        super(0);
        this.$t = shoppingMallBottomEntranceFragment;
        this.l0 = set;
        this.l1 = set2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Set set, Set<String> set2, Map<String, ? extends Object> map, ShoppingMallEntranceFragment shoppingMallEntranceFragment) {
        super(0);
        this.$t = shoppingMallEntranceFragment;
        this.l0 = set;
        this.l1 = set2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Set set, Set<String> set2, Map<String, ? extends Object> map, MHFMiddleware mHFMiddleware) {
        super(0);
        this.$t = mHFMiddleware;
        this.l0 = set;
        this.l1 = set2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Set set, Set<String> set2, Map<String, ? extends Object> map, ShoppingMallWholePageFragment shoppingMallWholePageFragment) {
        super(0);
        this.$t = shoppingMallWholePageFragment;
        this.l0 = set;
        this.l1 = set2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Function2 function2, Function2<? super HomePageDTO, ? super ECHybridNetworkVO, Unit> function22, HomePageDTO homePageDTO, ECHybridNetworkVO eCHybridNetworkVO) {
        super(0);
        this.$t = eCHybridNetworkVO;
        this.l0 = function2;
        this.l1 = function22;
        this.l2 = homePageDTO;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        final PromotionListEventActionImpl promotionListEventActionImpl = (PromotionListEventActionImpl) aLambdaS288S0300000_14.l2;
        final PromotionParams promotionParams = (PromotionParams) aLambdaS288S0300000_14.l1;
        final C0OP6 c0op6 = (C0OP6) aLambdaS288S0300000_14.l0;
        AsyncTaskKt.asyncEventWithoutLibra("showFindSimilarEvent", new Runnable() { // from class: X.0OMs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PromotionListEventActionImpl promotionListEventActionImpl2 = promotionListEventActionImpl;
                C622230OLy c622230OLy = new C622230OLy("livesdk_show_invalid_product", promotionParams);
                c622230OLy.LIZJ("button_text", EComABUtils.getSimilarConfig().getTitle());
                c622230OLy.LIZLLL(c0op6.getEventParams());
                promotionListEventActionImpl2.LJIIJ(c622230OLy, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ECLiveImageUtils.loadImage((ECNetImageView) aLambdaS288S0300000_14.l2, ((ECUIPromotion) aLambdaS288S0300000_14.l0).transparentBottonIcon, 0);
        ((Query) aLambdaS288S0300000_14.l1).clickListener(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ((ECMallFeedComponent) aLambdaS288S0300000_14.l2).c.updateGlobalProps((Map) aLambdaS288S0300000_14.l1, (Set) aLambdaS288S0300000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        DataEngineWrapper dataEngineWrapper = ((ECMallFeedComponent) aLambdaS288S0300000_14.l2).r;
        if (dataEngineWrapper != null) {
            DataEngineWrapper.LJJIL(dataEngineWrapper, (HomePageDTO) aLambdaS288S0300000_14.l0, ((ECMallFeedImagePrefetchConfig) aLambdaS288S0300000_14.l1).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        Function2 function2 = (Function2) aLambdaS288S0300000_14.l0;
        if (function2 != null) {
            function2.invoke((HomePageDTO) aLambdaS288S0300000_14.l1, (ECHybridNetworkVO) aLambdaS288S0300000_14.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS288S0300000_14.l2).V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.s7((Map) aLambdaS288S0300000_14.l1, (Set) aLambdaS288S0300000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ((LiveAtomicAbilityCenter) aLambdaS288S0300000_14.l2).LIZ((Context) aLambdaS288S0300000_14.l1, (C0OSP) aLambdaS288S0300000_14.l0, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        IDispatcherListener iDispatcherListener = ((PromotionJumpDispatcher) aLambdaS288S0300000_14.l2).LIZJ;
        boolean z = false;
        if (iDispatcherListener != null && iDispatcherListener.LJII((Context) aLambdaS288S0300000_14.l1, (BtmModel) aLambdaS288S0300000_14.l0, true)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ((ECWindowRouter) aLambdaS288S0300000_14.l2).LIZ((Context) aLambdaS288S0300000_14.l0, (Uri) aLambdaS288S0300000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ((MallSloganLoadingComponent) aLambdaS288S0300000_14.l2).LIZIZ().LIZJ((View.OnClickListener) aLambdaS288S0300000_14.l0, (View) aLambdaS288S0300000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ECPromotionListShopInfoLayout eCPromotionListShopInfoLayout = (ECPromotionListShopInfoLayout) aLambdaS288S0300000_14.l2;
        IronListHeaderInfoLayout ironListHeaderInfoLayout = (IronListHeaderInfoLayout) aLambdaS288S0300000_14.l0;
        C0OJ6 c0oj6 = (C0OJ6) aLambdaS288S0300000_14.l1;
        c0oj6.getClass();
        String value = PromotionHeaderStoreEntranceType.DEFAULT.getValue();
        eCPromotionListShopInfoLayout.getClass();
        ECPromotionListShopInfoLayout.E1(ironListHeaderInfoLayout, c0oj6, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ECPromotionListShopInfoLayout eCPromotionListShopInfoLayout = (ECPromotionListShopInfoLayout) aLambdaS288S0300000_14.l2;
        ECPromotionListShopAvatarView eCPromotionListShopAvatarView = (ECPromotionListShopAvatarView) aLambdaS288S0300000_14.l0;
        C0OJ6 c0oj6 = (C0OJ6) aLambdaS288S0300000_14.l1;
        c0oj6.getClass();
        String value = PromotionHeaderStoreEntranceType.DEFAULT.getValue();
        eCPromotionListShopInfoLayout.getClass();
        ECPromotionListShopInfoLayout.E1(eCPromotionListShopAvatarView, c0oj6, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridMainApiPreferredCallback#onSuccess()@");
        sb.append(((C589660Mxl) aLambdaS288S0300000_14.l2).hashCode());
        sb.append(", dispatch Callback#onSuccess() for non-main api after main api dispatched, apiKey = ");
        sb.append((String) ((Map.Entry) aLambdaS288S0300000_14.l0).getKey());
        sb.append(", requestVO = ");
        sb.append((ECHybridNetworkVO) aLambdaS288S0300000_14.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        List<String> list = (List) aLambdaS288S0300000_14.l1;
        HybridFetchDefault hybridFetchDefault = (HybridFetchDefault) aLambdaS288S0300000_14.l2;
        List list2 = (List) aLambdaS288S0300000_14.l0;
        for (String str : list) {
            ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = hybridFetchDefault.LJIILIIL();
            boolean z = false;
            if (list2 != null && list2.contains(str)) {
                z = true;
            }
            eCHybridNetworkFetcherLJIILIIL.LIZ(str, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        if (((ECAuctionStatusLayout) aLambdaS288S0300000_14.l1).updateAuctionStateIfNeed((ECPromotionAuctionInfo) aLambdaS288S0300000_14.l0)) {
            ((AuctionCardPresenter) aLambdaS288S0300000_14.l2).W((ECPromotionAuctionInfo) aLambdaS288S0300000_14.l0);
            ((AuctionCardPresenter) aLambdaS288S0300000_14.l2).U((ECPromotionAuctionInfo) aLambdaS288S0300000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        try {
            ((ToolListAdapter) aLambdaS288S0300000_14.l2).LLLLLIL((List) aLambdaS288S0300000_14.l1, (ToolVO) aLambdaS288S0300000_14.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolListAdapter$setToolItemList$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        QUIManager qUIManager = ((C0NOW) aLambdaS288S0300000_14.l2).b;
        GenericUniqueModule genericUniqueModule = new GenericUniqueModule((View) aLambdaS288S0300000_14.l1, (Fragment) aLambdaS288S0300000_14.l0, new ShopGenericHolder$initMgrOnceHelper$2$1((C0NOW) aLambdaS288S0300000_14.l2));
        Context contextRequireContext = ((Fragment) aLambdaS288S0300000_14.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0NO8.LIZ(qUIManager, genericUniqueModule, contextRequireContext, (Fragment) aLambdaS288S0300000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2 = (ShopSlicedProductCardPresenterV2) aLambdaS288S0300000_14.l2;
        View view = (View) aLambdaS288S0300000_14.l0;
        shopSlicedProductCardPresenterV2.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLLJLIL = shopSlicedProductCardPresenterV2.LLJLIL();
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        return btmSDK.createJumpSourceBtmToken(strLLJLIL, pageFinderVia, bcmParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        C358020Du1 c358020Du1;
        C358040Du3 c358040Du3LIZIZ = C357980Dtx.LIZIZ((CommerceBaseResponse) aLambdaS288S0300000_14.l0);
        ECStorePerfMonitor eCStorePerfMonitor = (ECStorePerfMonitor) aLambdaS288S0300000_14.l2;
        C599390NWc c599390NWc = eCStorePerfMonitor.LJIIIZ;
        if (c358040Du3LIZIZ != null) {
            c358020Du1 = c358040Du3LIZIZ.LIZIZ;
        } else {
            c358020Du1 = null;
        }
        c599390NWc.LJJII = c358020Du1;
        if (c358040Du3LIZIZ != null) {
            ECStorePerfMonitor.LJJJJJ(eCStorePerfMonitor, c358040Du3LIZIZ, null, (ECStoreParam) aLambdaS288S0300000_14.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, X.0NgS] */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS288S0300000_14.l1;
        ?? c604410NgS = new C604410NgS(new WeakReference((C603250Nea) aLambdaS288S0300000_14.l0), (ViewGroup) aLambdaS288S0300000_14.l2);
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        RunnableC604420NgT runnable = c604410NgS.LIZ;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        CommonUtils.LIZ.postDelayed(new RunnableC409101bi(runnable), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        objectRef.element = c604410NgS;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        QUIManager qUIManager = ((C0NOU) aLambdaS288S0300000_14.l2).s;
        WindowGenericUniqueModule windowGenericUniqueModule = new WindowGenericUniqueModule((View) aLambdaS288S0300000_14.l1, (Fragment) aLambdaS288S0300000_14.l0, new ShopWindowGenericHolder$initMgrOnceHelper$2$1((C0NOU) aLambdaS288S0300000_14.l2));
        Context contextRequireContext = ((Fragment) aLambdaS288S0300000_14.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0NMK.LIZ(qUIManager, windowGenericUniqueModule, contextRequireContext, (Fragment) aLambdaS288S0300000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        C611310Nra c611310Nra;
        WindowProductVideoHangingHolder windowProductVideoHangingHolder = (WindowProductVideoHangingHolder) aLambdaS288S0300000_14.l1;
        QModel qModel = (QModel) aLambdaS288S0300000_14.l0;
        if (qModel instanceof C611310Nra) {
            c611310Nra = (C611310Nra) qModel;
        } else {
            c611310Nra = null;
        }
        WindowEventContext windowEventContext = ((C611280NrX) aLambdaS288S0300000_14.l2).LLJJL().f7344O;
        windowProductVideoHangingHolder.getClass();
        WindowProductVideoHangingHolder.t2("video_click", c611310Nra, windowEventContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        C611310Nra c611310Nra;
        WindowProductVideoHangingHolder windowProductVideoHangingHolder = (WindowProductVideoHangingHolder) aLambdaS288S0300000_14.l1;
        QModel qModel = (QModel) aLambdaS288S0300000_14.l0;
        if (qModel instanceof C611310Nra) {
            c611310Nra = (C611310Nra) qModel;
        } else {
            c611310Nra = null;
        }
        WindowEventContext windowEventContext = ((C611280NrX) aLambdaS288S0300000_14.l2).LLJJL().f7344O;
        windowProductVideoHangingHolder.getClass();
        WindowProductVideoHangingHolder.t2("video_show", c611310Nra, windowEventContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(((MHFMiddleware) aLambdaS288S0300000_14.l2).LIZLLL());
        Set set = (Set) aLambdaS288S0300000_14.l0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(it.next());
            }
        }
        Map map = (Map) aLambdaS288S0300000_14.l1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        MHFMiddleware mHFMiddleware = (MHFMiddleware) aLambdaS288S0300000_14.l2;
        mHFMiddleware.getClass();
        mHFMiddleware.LJIILL = linkedHashMap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(((ShoppingMallWholePageFragment) aLambdaS288S0300000_14.l2).getQueryMap());
        Set set = (Set) aLambdaS288S0300000_14.l0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(it.next());
            }
        }
        Map map = (Map) aLambdaS288S0300000_14.l1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ShoppingMallWholePageFragment shoppingMallWholePageFragment = (ShoppingMallWholePageFragment) aLambdaS288S0300000_14.l2;
        shoppingMallWholePageFragment.getClass();
        shoppingMallWholePageFragment.l = linkedHashMap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        LifecycleOwner lifecycleOwnerFindFragmentByTag;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        ILigoService iLigoService = (ILigoService) ECSdk.INSTANCE.getService(ILigoService.class);
        if (iLigoService != null) {
            LivePromotionCardArgsV2 livePromotionCardArgsV2 = (LivePromotionCardArgsV2) aLambdaS288S0300000_14.l2;
            Context context = (Context) aLambdaS288S0300000_14.l1;
            livePromotionCardArgsV2.getClass();
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (lifecycleOwnerFindFragmentByTag = supportFragmentManager.findFragmentByTag("live_promotion_fragment")) == null) {
                ComponentCallbacks2 activity = PluginHelper.getActivity(context);
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                lifecycleOwnerFindFragmentByTag = (LifecycleOwner) activity;
            }
            ILigoViewManager iLigoViewManagerLIZ = iLigoService.LIZ(lifecycleOwnerFindFragmentByTag, ((ILivePromotionCardContainerHandler) aLambdaS288S0300000_14.l0).LJI(ILivePromotionCardContainerHandler.ContainerPriority.LigoInitDataMap), ((LivePromotionCardArgsV2) aLambdaS288S0300000_14.l2).LJII, new ALambdaS845S0100000_14((ILivePromotionCardContainerHandler) aLambdaS288S0300000_14.l0, 167), new ALambdaS845S0100000_14((ILivePromotionCardContainerHandler) aLambdaS288S0300000_14.l0, 168));
            if (iLigoViewManagerLIZ != null) {
                return iLigoViewManagerLIZ;
            }
        }
        return new DefaultLigoViewManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        Object obj = aLambdaS288S0300000_14.l1;
        if (obj != null) {
            ((Ref.ObjectRef) aLambdaS288S0300000_14.l2).element = ECHybridGsonUtilKt.toJSONString(obj);
        }
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS288S0300000_14.l2).element).length() > 0) {
            ((Ref.ObjectRef) aLambdaS288S0300000_14.l0).element = GsonProtectorUtils.fromJson(C591350N1e.LIZJ(), (String) ((Ref.ObjectRef) aLambdaS288S0300000_14.l2).element, new C592310N4w(List.class, new Type[]{ToolVO.class}));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        if (((MallDeliveryMonitor) aLambdaS288S0300000_14.l1).LIZLLL(((MallDeliveryMonitor.MallDeliveryLifecycleCallback) aLambdaS288S0300000_14.l2).a) != null) {
            ((MallDeliveryMonitor) aLambdaS288S0300000_14.l1).LJFF(((MallDeliveryMonitor.MallDeliveryLifecycleCallback) aLambdaS288S0300000_14.l2).a, "view_appeared_time");
            ((MallDeliveryMonitor) aLambdaS288S0300000_14.l1).LJIIIZ(((MallDeliveryMonitor.MallDeliveryLifecycleCallback) aLambdaS288S0300000_14.l2).a, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("delivery_secondary_page_name", ((Activity) aLambdaS288S0300000_14.l0).getClass().getName())));
            ((MallDeliveryMonitor) aLambdaS288S0300000_14.l1).LJIIIIZZ(new C595080NFn("view_appeared", ((MallDeliveryMonitor.MallDeliveryLifecycleCallback) aLambdaS288S0300000_14.l2).a));
            ((MallDeliveryMonitor.MallDeliveryLifecycleCallback) aLambdaS288S0300000_14.l2).d.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        long jLongValue;
        long jLongValue2;
        ViewGroup viewGroup;
        final ECShopTopBarBackPresenterV2 eCShopTopBarBackPresenterV2 = (ECShopTopBarBackPresenterV2) aLambdaS288S0300000_14.l2;
        View view = (View) aLambdaS288S0300000_14.l0;
        C600760NaZ c600760NaZ = (C600760NaZ) aLambdaS288S0300000_14.l1;
        eCShopTopBarBackPresenterV2.getClass();
        Long l = c600760NaZ.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 3;
        }
        Long l2 = c600760NaZ.LIZJ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = PageSessionHandleDelay.DEFAULT;
        }
        String str = c600760NaZ.LIZIZ;
        if (str == null) {
            str = "";
        }
        final long longForUid = ECSPService.INSTANCE.getLongForUid("sp_key_share_guide_bubble_show_count", 0L);
        if (longForUid < jLongValue && str.length() > 0) {
            View viewK0 = eCShopTopBarBackPresenterV2.K0();
            if (viewK0 instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewK0;
            } else {
                viewGroup = null;
            }
            C600710NaU.LIZ.LIZ(eCShopTopBarBackPresenterV2.i0()).LIZ(C600390NZy.b, new C0D83(eCShopTopBarBackPresenterV2.getQContext().context(), eCShopTopBarBackPresenterV2.i0(), view, viewGroup, str, jLongValue2, new Function0<Unit>() { // from class: com.bytedance.android.shopping.store.home.presenter.ECShopTopBarBackPresenterV2$tryShowShareGuideBubbleNow$shareGuidBubbleView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C600760NaZ c600760NaZ2;
                    ECSPService.INSTANCE.setLongForUid("sp_key_share_guide_bubble_show_count", longForUid + 1);
                    C0NXQ value = eCShopTopBarBackPresenterV2.d0().f7288m.getValue();
                    if (value != null && (c600760NaZ2 = value.LJIIIZ) != null) {
                        c600760NaZ2.LJI = true;
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String str;
        ShopSlicedProductCardPresenter shopSlicedProductCardPresenter = (ShopSlicedProductCardPresenter) aLambdaS288S0300000_14.l2;
        C597200NNr c597200NNr = (C597200NNr) aLambdaS288S0300000_14.l1;
        View view = (View) aLambdaS288S0300000_14.l0;
        shopSlicedProductCardPresenter.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        int i = c597200NNr.x;
        StringBuilder sb = StringBuilderCache.get();
        if (shopSlicedProductCardPresenter.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            str = "a1.b6269.c2429.d00357";
        } else {
            str = "a1.b6269.c2429.d3147";
        }
        sb.append(str);
        sb.append("_i");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        return btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, bcmParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        Map map;
        ECLynxCard eCLynxCard = (ECLynxCard) aLambdaS288S0300000_14.l1;
        C610250Nps c610250Nps = (C610250Nps) aLambdaS288S0300000_14.l2;
        Boolean bool = (Boolean) aLambdaS288S0300000_14.l0;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_id", c610250Nps.LIZ), TuplesKt.to("event_name", c610250Nps.LIZIZ));
        mapMutableMapOf.put("event_param", c610250Nps.LIZJ);
        if (bool != null) {
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("blocked", bool));
            Object obj = mapMutableMapOf.get("event_param");
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                mapMutableMapOf2.putAll(map);
            }
            mapMutableMapOf.put("event_param", mapMutableMapOf2);
        }
        eCLynxCard.sendEventByMap("ecom.window.page_event.dispatch", mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String str;
        BaseWindowTabViewModel baseWindowTabViewModel;
        ECWindowViewModel eCWindowViewModelLLJJL = ((C611280NrX) aLambdaS288S0300000_14.l2).LLJJL();
        ECWindowViewModel eCWindowViewModelLLJJL2 = ((C611280NrX) aLambdaS288S0300000_14.l2).LLJJL();
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) aLambdaS288S0300000_14.l1;
        WindowV2ProductItemVO windowV2ProductItemVO = (WindowV2ProductItemVO) aLambdaS288S0300000_14.l0;
        WindowLayoutType windowLayoutType = WindowLayoutType.SINGLECOLUMN;
        String strLIZ = null;
        if (!(baseTabViewModel instanceof BaseWindowTabViewModel) || (baseWindowTabViewModel = (BaseWindowTabViewModel) baseTabViewModel) == null || (str = baseWindowTabViewModel.f) == null) {
            str = "";
        }
        String str2 = ((C611280NrX) aLambdaS288S0300000_14.l2).LLJJL().K;
        if (str2 != null) {
            strLIZ = C337620D5h.LIZ(str2, new ALambdaS898S0100000_14((WindowV2ProductItemVO) aLambdaS288S0300000_14.l0, 413));
        }
        eCWindowViewModelLLJJL.doEventAction("click_product", C608410Nmu.LIZ(eCWindowViewModelLLJJL2, baseTabViewModel, windowV2ProductItemVO, windowLayoutType, str, strLIZ), new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        Integer num = (Integer) ((WindowV2ProductItemVO) aLambdaS288S0300000_14.l0).C.LIZ(C608240Nmd.LJJIFFI);
        if (num != null && num.intValue() == 1) {
            ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1 eCWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1 = (ECWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1) aLambdaS288S0300000_14.l1;
            if (!eCWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1.LIZ) {
                eCWindowHotsaleRecommendPCGPresenter$behaviorAdapter$1.LIZ = true;
                ECWindowViewModel reporter = ((ECWindowHotsaleRecommendPCGPresenter) aLambdaS288S0300000_14.l2).LLJZ();
                ECWindowParam shopParam = ((ECWindowHotsaleRecommendPCGPresenter) aLambdaS288S0300000_14.l2).LLJZ().i;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                WindowTabEventReporter.LJFF(reporter, shopParam, null, "live_top_recommend_list_show");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(((ShoppingMallBottomEntranceFragment) aLambdaS288S0300000_14.l2).getQueryMap());
        Set set = (Set) aLambdaS288S0300000_14.l0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(it.next());
            }
        }
        Map map = (Map) aLambdaS288S0300000_14.l1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment = (ShoppingMallBottomEntranceFragment) aLambdaS288S0300000_14.l2;
        shoppingMallBottomEntranceFragment.getClass();
        shoppingMallBottomEntranceFragment.l = linkedHashMap;
        MallRecommendInfoHelper mallRecommendInfoHelperRV = ((ShoppingMallBottomEntranceFragment) aLambdaS288S0300000_14.l2).RV();
        Map<String, ? extends Object> queryMap = ((ShoppingMallBottomEntranceFragment) aLambdaS288S0300000_14.l2).l;
        mallRecommendInfoHelperRV.getClass();
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        mallRecommendInfoHelperRV.LIZ = queryMap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(((ShoppingMallEntranceFragment) aLambdaS288S0300000_14.l2).getQueryMap());
        Set set = (Set) aLambdaS288S0300000_14.l0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(it.next());
            }
        }
        Map map = (Map) aLambdaS288S0300000_14.l1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ShoppingMallEntranceFragment shoppingMallEntranceFragment = (ShoppingMallEntranceFragment) aLambdaS288S0300000_14.l2;
        shoppingMallEntranceFragment.getClass();
        shoppingMallEntranceFragment.l = linkedHashMap;
        MallRecommendInfoHelper mallRecommendInfoHelperRV = ((ShoppingMallEntranceFragment) aLambdaS288S0300000_14.l2).RV();
        Map<String, ? extends Object> queryMap = ((ShoppingMallEntranceFragment) aLambdaS288S0300000_14.l2).l;
        mallRecommendInfoHelperRV.getClass();
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        mallRecommendInfoHelperRV.LIZ = queryMap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String schema;
        C621440OIx c621440OIx = new C621440OIx(false);
        c621440OIx.LIZLLL("search_entrance_style", "input");
        c621440OIx.LIZLLL("click_area", "box");
        c621440OIx.LIZIZ(0, "list_top_display_status");
        ECPromotionEnhancedSearchEntry eCPromotionEnhancedSearchEntry = ((C0OJ7) aLambdaS288S0300000_14.l0).LJIIJJI;
        if (eCPromotionEnhancedSearchEntry != null) {
            schema = eCPromotionEnhancedSearchEntry.getSchema();
        } else {
            schema = null;
        }
        c621440OIx.LJIIJJI(schema);
        ECPromotionListHeaderLayout eCPromotionListHeaderLayout = (ECPromotionListHeaderLayout) aLambdaS288S0300000_14.l2;
        C0OJ6 c0oj6 = (C0OJ6) aLambdaS288S0300000_14.l1;
        eCPromotionListHeaderLayout.getClass();
        if (ECPromotionListHeaderLayout.E1(c0oj6)) {
            c621440OIx.LIZLLL("page_name", "live_instant_store");
        }
        c621440OIx.LJIIIIZZ("a1.b0715.c9204.d70073", BtmSDK.INSTANCE.getPageId(PageFinder.via((View) aLambdaS288S0300000_14.l2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String roomId;
        String roomUniqueKey;
        LivePromotionCard livePromotionCard = (LivePromotionCard) aLambdaS288S0300000_14.l2;
        livePromotionCard.d = false;
        LivePromotionCardArgs livePromotionCardArgs = livePromotionCard.a;
        PromotionListEventActionImpl promotionListEventActionImpl = livePromotionCardArgs.LJII;
        PromotionParams promotionParams = (PromotionParams) aLambdaS288S0300000_14.l1;
        LivePromotionCardArgument.BtmInfo btmInfo = livePromotionCardArgs.getBtmInfo();
        if (btmInfo != null) {
            btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$onPreDraw$1$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getItemBtm();
                }
            }, ((C0OP6) aLambdaS288S0300000_14.l0).getIronIndex());
        }
        promotionListEventActionImpl.getClass();
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        C0OP6 c0op6 = promotionParams.a;
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
        C0OTT c0ottLIZ = C0OOI.LIZ();
        String strAppendIndexIfInList = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        c0ottLIZ.sendEvent("product_show", new C0OT7(roomId, roomUniqueKey, c0op6, 1));
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$onPreDraw$1$1$stepperBtm$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LivePromotionCardArgument.BtmInfo) obj).getStepperBtm();
            }
        };
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard$onPreDraw$1$1$addCartBtm$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LivePromotionCardArgument.BtmInfo) obj).getAddCartBtm();
            }
        };
        if (!((C0OP6) aLambdaS288S0300000_14.l0).shouldShowStepper()) {
            propertyReference1Impl = propertyReference1Impl2;
        }
        LivePromotionCardArgs livePromotionCardArgs2 = ((LivePromotionCard) aLambdaS288S0300000_14.l2).a;
        PromotionListEventActionImpl promotionListEventActionImpl2 = livePromotionCardArgs2.LJII;
        PromotionParams promotionParams2 = (PromotionParams) aLambdaS288S0300000_14.l1;
        LivePromotionCardArgument.BtmInfo btmInfo2 = livePromotionCardArgs2.getBtmInfo();
        if (btmInfo2 != null) {
            strAppendIndexIfInList = btmInfo2.appendIndexIfInList(propertyReference1Impl, ((C0OP6) aLambdaS288S0300000_14.l0).getIronIndex());
        }
        promotionListEventActionImpl2.LJ(promotionParams2, false, strAppendIndexIfInList, "");
        AsyncTaskKt.asyncEventWithoutLibra("", new Runnable() { // from class: X.0O45
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IECUserTrackerMarketingService marketingService;
                IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                    marketingService.postAction("live_visit_product_in_room", PostActionType.DO, "live");
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String roomId;
        String roomUniqueKey;
        LivePromotionCardV2 livePromotionCardV2 = (LivePromotionCardV2) aLambdaS288S0300000_14.l2;
        livePromotionCardV2.d = false;
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = livePromotionCardV2.a;
        PromotionListEventActionImplV2 promotionListEventActionImplV2 = livePromotionCardArgsV2.LJIIIZ;
        PromotionParams promotionParams = (PromotionParams) aLambdaS288S0300000_14.l1;
        LivePromotionCardArgument.BtmInfo btmInfo = livePromotionCardArgsV2.getBtmInfo();
        if (btmInfo != null) {
            btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$onPreDraw$1$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getItemBtm();
                }
            }, ((C0OP6) aLambdaS288S0300000_14.l0).getIronIndex());
        }
        promotionListEventActionImplV2.getClass();
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        C0OP6 c0op6 = promotionParams.a;
        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
        C0OTT c0ottLIZ = C0OOI.LIZ();
        String strAppendIndexIfInList = null;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
            roomUniqueKey = null;
        }
        c0ottLIZ.sendEvent("product_show", new C0OT7(roomId, roomUniqueKey, c0op6, 1));
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$onPreDraw$1$1$stepperBtm$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LivePromotionCardArgument.BtmInfo) obj).getStepperBtm();
            }
        };
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$onPreDraw$1$1$addCartBtm$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LivePromotionCardArgument.BtmInfo) obj).getAddCartBtm();
            }
        };
        if (!((C0OP6) aLambdaS288S0300000_14.l0).shouldShowStepper()) {
            propertyReference1Impl = propertyReference1Impl2;
        }
        LivePromotionCardArgsV2 livePromotionCardArgsV22 = ((LivePromotionCardV2) aLambdaS288S0300000_14.l2).a;
        PromotionListEventActionImplV2 promotionListEventActionImplV22 = livePromotionCardArgsV22.LJIIIZ;
        PromotionParams promotionParams2 = (PromotionParams) aLambdaS288S0300000_14.l1;
        LivePromotionCardArgument.BtmInfo btmInfo2 = livePromotionCardArgsV22.getBtmInfo();
        if (btmInfo2 != null) {
            strAppendIndexIfInList = btmInfo2.appendIndexIfInList(propertyReference1Impl, ((C0OP6) aLambdaS288S0300000_14.l0).getIronIndex());
        }
        promotionListEventActionImplV22.LJ(promotionParams2, false, strAppendIndexIfInList, "");
        AsyncTaskKt.asyncEventWithoutLibra("", new Runnable() { // from class: X.0O46
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IECUserTrackerMarketingService marketingService;
                IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                    marketingService.postAction("live_visit_product_in_room", PostActionType.DO, "live");
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String secShopId;
        String secShopId2;
        Integer numValueOf = null;
        if (((Throwable) aLambdaS288S0300000_14.l1) != null) {
            ECLogService eCLogService = ECLogService.INSTANCE;
            ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchTabArea]error secShopId:");
            ECStoreParam eCStoreParam = ((StoreLogLifecycle) aLambdaS288S0300000_14.l2).LIZ;
            if (eCStoreParam != null) {
                secShopId2 = eCStoreParam.getSecShopId();
            } else {
                secShopId2 = null;
            }
            sb.append(secShopId2);
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[fetchTabArea]error message:");
            sb2.append(((Throwable) aLambdaS288S0300000_14.l1).getMessage());
            ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
        } else {
            ECLogService eCLogService2 = ECLogService.INSTANCE;
            ECLogService.ECLogger eCLoggerTag3 = eCLogService2.tag("SHOP");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[fetchTabArea]secShopId:");
            ECStoreParam eCStoreParam2 = ((StoreLogLifecycle) aLambdaS288S0300000_14.l2).LIZ;
            if (eCStoreParam2 != null) {
                secShopId = eCStoreParam2.getSecShopId();
            } else {
                secShopId = null;
            }
            sb3.append(secShopId);
            eCLoggerTag3.i(StringBuilderCache.release(sb3));
            ECLogService.ECLogger eCLoggerTag4 = eCLogService2.tag("SHOP");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[fetchTabArea]statusCode:");
            CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) aLambdaS288S0300000_14.l0;
            if (commerceBaseResponse != null) {
                numValueOf = Integer.valueOf(commerceBaseResponse.getStatusCode());
            }
            sb4.append(numValueOf);
            eCLoggerTag4.i(StringBuilderCache.release(sb4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        String str;
        String str2;
        String str3;
        Map map = (Map) aLambdaS288S0300000_14.l2;
        String str4 = "";
        if (map == null || (str = (String) map.get("anchor_id")) == null) {
            str = "";
        }
        Map map2 = (Map) aLambdaS288S0300000_14.l2;
        if (map2 == null || (str2 = (String) map2.get("anchor_sec_id")) == null) {
            str2 = "";
        }
        String strLJII = C622130OLo.LJII();
        if (strLJII != null) {
            str4 = strLJII;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default("aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fpublic_reputation%3Fsec_author_id%3Dsec_author_id_placeholder%26dynamic%3D1%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff%26enter_from%3Denter_from_placeholder&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fmodule_name%3Dpage_public_reputation%26channel%3Dfe_lyon_public_reputation%26bundle%3Dindex.js%26dynamic%3D1%26sec_author_id%3Dsec_author_id_placeholder%26follow_status%3Dfollow_status_placeholder%26author_id%3Dauthor_uid_placeholder%26hide_nav_bar%3D1%26enter_form%3Denter_from_placeholder%26status_font_dark%3D1%26status_bar_color%3Dffffff%26loading_bgcolor%3Dffffff", "enter_from_placeholder", "live", false, 4, (Object) null), "author_uid_placeholder", str, false, 4, (Object) null), "sec_author_id_placeholder", str2, false, 4, (Object) null), "follow_status_placeholder", str4, false, 4, (Object) null);
        Map map3 = (Map) aLambdaS288S0300000_14.l2;
        if (map3 != null) {
            str3 = (String) map3.get("room_id");
        } else {
            str3 = null;
        }
        String strLIZ = C622130OLo.LIZ(C622130OLo.LIZ(C622130OLo.LIZ(C622130OLo.LIZ(strReplace$default, "room_id", str3), "group_id", C622130OLo.LJIIJJI("group_id")), "enter_method", C622130OLo.LJI()), "enter_from_merge", C622130OLo.LJFF());
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = (Context) aLambdaS288S0300000_14.l1;
        Intrinsics.checkNotNull(strLIZ);
        eCRouterService.openSchema(context, BtmUtilsKt.LIZIZ(strLIZ, (BtmModel) aLambdaS288S0300000_14.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS288S0300000_14 aLambdaS288S0300000_14) throws JSONException {
        LogExtraData logExtraData;
        String eComEntranceForm;
        String enterMethod;
        String sourcePage;
        PlaybackPromotionListHeadPresenter playbackPromotionListHeadPresenter = (PlaybackPromotionListHeadPresenter) aLambdaS288S0300000_14.l2;
        C0OG4 c0og4 = (C0OG4) aLambdaS288S0300000_14.l0;
        BtmModel btmModel = (BtmModel) aLambdaS288S0300000_14.l1;
        playbackPromotionListHeadPresenter.getClass();
        String str = c0og4.LJ;
        if (str != null && str.length() != 0) {
            C620530OFk c620530OFk = ((C0OGK) playbackPromotionListHeadPresenter.a.getValue()).d.LJ;
            if (c620530OFk != null) {
                logExtraData = c620530OFk.LIZLLL;
            } else {
                logExtraData = null;
            }
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(c0og4.LJ);
            String str2 = "";
            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                eComEntranceForm = "";
            }
            urlBuilderV2.addOrReplaceParam("store_source_page", eComEntranceForm);
            if (logExtraData == null || (enterMethod = logExtraData.getEnterMethod()) == null) {
                enterMethod = "";
            }
            urlBuilderV2.addOrReplaceParam("store_source_method", enterMethod);
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV2.getMMap().get("entrance_info"));
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = new JSONObject();
            }
            if (logExtraData != null && (sourcePage = logExtraData.getSourcePage()) != null) {
                str2 = sourcePage;
            }
            jSONObjectOrNull.put("chnid", str2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            urlBuilderV2.addOrReplaceParam("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            FragmentActivity activity = playbackPromotionListHeadPresenter.getFragment().getActivity();
            if (activity != null) {
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                BtmUtilsKt.LIZJ(urlBuilderV2, btmModel);
                eCRouterService.openAllSchema(urlBuilderV2.toString(), activity);
            }
            C0OG0 c0og0 = C0OG0.LIZ;
            C0OG0.LJIIJJI(btmModel, c0og4.LIZ, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS288S0300000_14 aLambdaS288S0300000_14) throws JSONException {
        String str;
        Long sortType;
        Integer sort;
        String clickedProducts;
        String targetCategory;
        InterfaceC607160Nkt interfaceC607160Nkt;
        InterfaceC607160Nkt interfaceC607160Nkt2;
        InterfaceC607160Nkt interfaceC607160Nkt3;
        InterfaceC607160Nkt interfaceC607160Nkt4;
        InterfaceC607160Nkt interfaceC607160Nkt5;
        ECWindowViewModel eCWindowViewModel = (ECWindowViewModel) aLambdaS288S0300000_14.l2;
        Pair<String, String>[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("error_code", String.valueOf(((WindowTabInfoProvider) aLambdaS288S0300000_14.l0).getWindowStatusCode()));
        pairArr[1] = TuplesKt.to(MiPushMessage.KEY_DESC, ((WindowTabInfoProvider) aLambdaS288S0300000_14.l0).msg());
        pairArr[2] = TuplesKt.to("count", String.valueOf(((WindowTabInfoProvider) aLambdaS288S0300000_14.l0).cardCount()));
        if (((InterfaceC607050Nki) aLambdaS288S0300000_14.l1).isFirstEnter()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_first", str);
        JSONObject jSONObject = new JSONObject();
        InterfaceC607050Nki interfaceC607050Nki = (InterfaceC607050Nki) aLambdaS288S0300000_14.l1;
        jSONObject.put("sec_author_id", interfaceC607050Nki.getSecAuthorId());
        jSONObject.put("target_tab_type", interfaceC607050Nki.getTabType());
        jSONObject.put("cursor", interfaceC607050Nki.getPageNum());
        jSONObject.put("size", interfaceC607050Nki.getPageSize());
        jSONObject.put("pass_through_api", interfaceC607050Nki.getPassThroughApi());
        boolean z = interfaceC607050Nki instanceof InterfaceC607160Nkt;
        String targetSubCategory = null;
        if (z && (interfaceC607160Nkt5 = (InterfaceC607160Nkt) interfaceC607050Nki) != null) {
            sortType = interfaceC607160Nkt5.getSortType();
        } else {
            sortType = null;
        }
        jSONObject.put("sort_type", sortType);
        if (z && (interfaceC607160Nkt4 = (InterfaceC607160Nkt) interfaceC607050Nki) != null) {
            sort = interfaceC607160Nkt4.getSort();
        } else {
            sort = null;
        }
        jSONObject.put("sort", sort);
        jSONObject.put("common_pass_through", interfaceC607050Nki.getCommonPassThroughParam());
        jSONObject.put("is_first_enter", interfaceC607050Nki.isFirstEnter());
        if (z && (interfaceC607160Nkt3 = (InterfaceC607160Nkt) interfaceC607050Nki) != null) {
            clickedProducts = interfaceC607160Nkt3.getClickedProducts();
        } else {
            clickedProducts = null;
        }
        jSONObject.put("click_products", clickedProducts);
        if (z && (interfaceC607160Nkt2 = (InterfaceC607160Nkt) interfaceC607050Nki) != null) {
            targetCategory = interfaceC607160Nkt2.getTargetCategory();
        } else {
            targetCategory = null;
        }
        jSONObject.put("target_category", targetCategory);
        jSONObject.put("force_insert_info", interfaceC607050Nki.getForceInsertInfo());
        if (z && (interfaceC607160Nkt = (InterfaceC607160Nkt) interfaceC607050Nki) != null) {
            targetSubCategory = interfaceC607160Nkt.getTargetSubCategory();
        }
        jSONObject.put("target_sub_category", targetSubCategory);
        pairArr[4] = TuplesKt.to("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        eCWindowViewModel.doEventAction("ec_window_tab_response", pairArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS288S0300000_14 r17) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS288S0300000_14.invoke$22(kotlin.jvm.internal.ALambdaS288S0300000_14):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS288S0300000_14 aLambdaS288S0300000_14) {
        View viewInflate;
        int iValueOf;
        int iLIZJ;
        String str;
        ViewGroup viewGroup;
        String title;
        String icon;
        C084G iconSize;
        C084G iconSize2;
        ViewGroup viewGroup2;
        Context contextPluginContext;
        IronListHeaderEntryLayout ironListHeaderEntryLayout = (IronListHeaderEntryLayout) aLambdaS288S0300000_14.l2;
        List<ECPromotionEntry> list = (List) aLambdaS288S0300000_14.l0;
        Map<String, String> map = (Map) aLambdaS288S0300000_14.l1;
        Context context = ironListHeaderEntryLayout.getContext();
        AttributeSet attributeSet = null;
        if (context != null && (contextPluginContext = PluginResourcesKt.pluginContext(context, true)) != null) {
            viewInflate = PluginResourcesKt.inflate(contextPluginContext, R.layout.__res_0x7f0d0ea4, ironListHeaderEntryLayout, false);
        } else {
            viewInflate = null;
        }
        Context context2 = ironListHeaderEntryLayout.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        C0OAI c0oai = new C0OAI((Activity) context2);
        Context context3 = ironListHeaderEntryLayout.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
        int iColor = PluginResourcesKt.color(context3, R.color.__res_0x7f061a1c);
        c0oai.LJIIL = iColor;
        BubbleLayout bubbleLayout = c0oai.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setBgColor(iColor);
        }
        Context context4 = ironListHeaderEntryLayout.getContext();
        Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
        int iColor2 = PluginResourcesKt.color(context4, R.color.__res_0x7f061a1c);
        BubbleLayout bubbleLayout2 = c0oai.LIZ;
        if (bubbleLayout2 != null) {
            bubbleLayout2.setBorderColor(iColor2);
        }
        c0oai.LJIILLIIL = null;
        c0oai.LJI = ECDisplayUtils.LIZJ(ironListHeaderEntryLayout.getContext());
        c0oai.LJIILIIL = false;
        BubbleLayout bubbleLayout3 = c0oai.LIZ;
        if (bubbleLayout3 != null) {
            bubbleLayout3.setNeedPath(false);
        }
        c0oai.LJ(viewInflate);
        int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(108L);
        int size = (list.size() * UtilityKotlinExtentionsKt.LIZJ(44L)) + UtilityKotlinExtentionsKt.LIZJ(10);
        int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(2);
        int i = -1;
        if (c0oai.LIZLLL) {
            c0oai.LJ = iLIZJ2;
            int i2 = iLIZJ3 + size;
            c0oai.LJFF = i2;
            c0oai.setWidth(iLIZJ2);
            c0oai.setHeight(i2);
            BubbleLayout.y = iLIZJ2;
            BubbleLayout.z = size;
        } else {
            c0oai.LJ = iLIZJ2;
            c0oai.LJFF = iLIZJ3 + size;
            c0oai.setWidth(-1);
            c0oai.setHeight(-1);
            BubbleLayout.y = iLIZJ2;
            BubbleLayout.z = size;
        }
        c0oai.LJIJ = 200L;
        c0oai.LJIJI = 200L;
        c0oai.LJIILJJIL = 0L;
        c0oai.setOutsideTouchable(true);
        c0oai.setFocusable(true);
        boolean z = true;
        for (ECPromotionEntry entry : list) {
            if (!z) {
                View view = new View(ironListHeaderEntryLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(i, UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(0.5d))));
                view.setBackgroundResource(R.color.__res_0x7f061a30);
                if (viewInflate != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ht2)) != null) {
                    viewGroup2.addView(view);
                }
            }
            C0OAM c0oam = new C0OAM(ironListHeaderEntryLayout.getContext());
            C0OJ6 c0oj6 = ironListHeaderEntryLayout.c;
            Intrinsics.checkNotNullParameter(entry, "entry");
            c0oam.d = entry;
            c0oam.e = map;
            c0oam.c = c0oai;
            if (c0oam.b == null) {
                Context context5 = c0oam.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                ECDraweeView eCDraweeView = new ECDraweeView(context5, attributeSet, 0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(eCDraweeView.getWidth(), eCDraweeView.getHeight());
                C291470BNu.LIZJ(eCDraweeView, 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                c0oam.b = eCDraweeView;
                c0oam.addView(eCDraweeView);
            }
            ECPromotionEntry eCPromotionEntry = c0oam.d;
            if (eCPromotionEntry != null && (iconSize2 = eCPromotionEntry.getIconSize()) != null) {
                iValueOf = Integer.valueOf(iconSize2.LIZ());
            } else {
                iValueOf = 18;
            }
            int iLIZJ4 = UtilityKotlinExtentionsKt.LIZJ(iValueOf);
            ECPromotionEntry eCPromotionEntry2 = c0oam.d;
            if (eCPromotionEntry2 != null && (iconSize = eCPromotionEntry2.getIconSize()) != null) {
                iLIZJ = iconSize.LIZJ();
            } else {
                iLIZJ = 18;
            }
            int iLIZJ5 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iLIZJ));
            ECPromotionEntry eCPromotionEntry3 = c0oam.d;
            if (eCPromotionEntry3 != null && (icon = eCPromotionEntry3.getIcon()) != null) {
                ECFrescoHelper.bindImageResize(c0oam.b, icon, iLIZJ5, iLIZJ4);
            }
            if (c0oam.a == null) {
                TextView textView = new TextView(c0oam.getContext());
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(18));
                layoutParams2.setMargins(UtilityKotlinExtentionsKt.LIZJ(6), 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                textView.setGravity(16);
                Context context6 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView.setTextColor(PluginResourcesKt.color(context6, R.color.__res_0x7f061a5a));
                TextViewExtKt.setTextSizeInDip(textView, 13.0f);
                c0oam.a = textView;
                c0oam.addView(textView);
            }
            TextView textView2 = c0oam.a;
            if (textView2 != null) {
                ECPromotionEntry eCPromotionEntry4 = c0oam.d;
                if (eCPromotionEntry4 == null || (title = eCPromotionEntry4.getTitle()) == null) {
                    title = "";
                }
                textView2.setText(title);
            }
            if (entry.getType() != 7) {
                str = "bind_key_live_promotion_list";
            } else {
                str = null;
            }
            attributeSet = null;
            C321390Cc2.LIZIZ(c0oam, null, str, new ALambdaS237S0300000_14(c0oam, entry, c0oj6, 6));
            if (viewInflate != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ht2)) != null) {
                viewGroup.addView(c0oam);
            }
            z = false;
            i = -1;
        }
        return c0oai;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(WindowProductVideoHangingHolder windowProductVideoHangingHolder, QModel qModel, C611280NrX c611280NrX, int i) {
        super(0);
        this.$t = i;
        this.l1 = windowProductVideoHangingHolder;
        this.l0 = qModel;
        this.l2 = c611280NrX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ECAuctionStatusLayout eCAuctionStatusLayout, ECPromotionAuctionInfo eCPromotionAuctionInfo, AuctionCardPresenter auctionCardPresenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCAuctionStatusLayout;
        this.l0 = eCPromotionAuctionInfo;
        this.l2 = auctionCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC604450NgW> objectRef2, C603250Nea c603250Nea, ViewGroup viewGroup) {
        super(0);
        this.$t = viewGroup;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = c603250Nea;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(ECMallFragment eCMallFragment, ECMallFragment eCMallFragment2, Map<String, ? extends Object> map, Set<String> set) {
        super(0);
        this.$t = set;
        this.l2 = eCMallFragment;
        this.l1 = eCMallFragment2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(ShopSlicedProductCardPresenter shopSlicedProductCardPresenter, C597200NNr c597200NNr, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = shopSlicedProductCardPresenter;
        this.l1 = c597200NNr;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(C0NOW c0now, C0NOW<QModel> c0now2, View view, Fragment fragment) {
        super(0);
        this.$t = fragment;
        this.l2 = c0now;
        this.l1 = c0now2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS288S0300000_14(LivePromotionCardArgsV2 livePromotionCardArgsV2, Context context, ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler, int i) {
        super(0);
        this.$t = i;
        this.l2 = livePromotionCardArgsV2;
        this.l1 = context;
        this.l0 = iLivePromotionCardContainerHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS288S0300000_14(ToolListAdapter toolListAdapter, ToolListAdapter toolListAdapter2, List<ToolVO> list, ToolVO toolVO) {
        super(0);
        this.$t = toolVO;
        this.l2 = toolListAdapter;
        this.l1 = toolListAdapter2;
        this.l0 = list;
    }
}
