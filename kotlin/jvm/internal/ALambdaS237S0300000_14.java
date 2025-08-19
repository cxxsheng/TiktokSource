package kotlin.jvm.internal;

import X.AbstractC10715040w;
import X.AbstractC615760Nyl;
import X.AbstractC620810OGm;
import X.AbstractViewOnClickListenerC324150CgU;
import X.C04FM;
import X.C0E5M;
import X.C0JYE;
import X.C0NAA;
import X.C0NAP;
import X.C0NR5;
import X.C0NRE;
import X.C0NS3;
import X.C0NS4;
import X.C0NSU;
import X.C0NT0;
import X.C0NT1;
import X.C0NX8;
import X.C0NY8;
import X.C0NYC;
import X.C0NZ9;
import X.C0OAI;
import X.C0OAM;
import X.C0OAW;
import X.C0OEQ;
import X.C0OES;
import X.C0OEU;
import X.C0OF1;
import X.C0OFQ;
import X.C0OG0;
import X.C0OGK;
import X.C0OGL;
import X.C0OGW;
import X.C0OHB;
import X.C0OHG;
import X.C0OHL;
import X.C0OHN;
import X.C0OJ3;
import X.C0OJ6;
import X.C0OJU;
import X.C0OKL;
import X.C0OKM;
import X.C0OKN;
import X.C0OP7;
import X.C0OTZ;
import X.C0OXB;
import X.C0OXC;
import X.C10712040t;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C502460JgP;
import X.C587130Mtg;
import X.C591440N1n;
import X.C591650N2i;
import X.C591710N2o;
import X.C591790N2w;
import X.C597300NOb;
import X.C598280NRv;
import X.C598360NSd;
import X.C599670NXe;
import X.C599750NXm;
import X.C599920NYd;
import X.C599980NYj;
import X.C599990NYk;
import X.C606450Njk;
import X.C607120Nkp;
import X.C607250Nl2;
import X.C607310Nl8;
import X.C608280Nmh;
import X.C611280NrX;
import X.C611310Nra;
import X.C619400OBb;
import X.C620210OEe;
import X.C620270OEk;
import X.C620720OGd;
import X.C620800OGl;
import X.C620830OGo;
import X.C620920OGx;
import X.C621410OIu;
import X.C621730OKa;
import X.C622090OLk;
import X.C622130OLo;
import X.C622230OLy;
import X.C624820OVx;
import X.InterfaceC1702306eo;
import X.InterfaceC338530D8u;
import X.InterfaceC607050Nki;
import X.InterfaceC624370OUe;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.paging.PositionalDataSource;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.live.api.commerce.event.ECHideAllLiveDialogFragmentEvent;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.live.ECElementBlockGroup;
import com.bytedance.android.ec.model.live.ECJump;
import com.bytedance.android.ec.model.live.TrackInfo;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.ReplayCard;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.PromotionPriceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.store.monitor.ErrorDomain;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.search.repository.vo.SearchProductListResponseVO;
import com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductListResponseDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV3SearchResponseExpDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource;
import com.bytedance.android.ec.window.base.search.repository.vo.WindowSearchProductListResponseVO;
import com.bytedance.android.ec.window.base.shop.ECWindowSortBarBasePresenter;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderTagWidget;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.presenter.ECSimpleProductCardPresenter;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECContainerUIPresenter;
import com.bytedance.android.livesdk.livecommerce.livereplay.repository.NetState;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.playback.bottomliving.ExplainPlaybackBottomLivingPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListRequest;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListExplainBarPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.PromotionCardLoadOptUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.DefaultCardShowStrategy;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.multitab.RefreshResult;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackModel;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregateFilterBarPresenter;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeActivityResponse;
import com.bytedance.android.shopping.store.home.entity.ShopMarketingScene;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO;
import com.bytedance.android.shopping.store.repository.dto.StoreV3SearchResponseExpDTO;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource;
import com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.ec.widget.button.ECButton;
import com.bytedance.android.window.shop.holder.WindowProductVideoHangingHolder;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModelDeprecated;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.dto.WindowFollowCommitDTO;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageAnnieComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchTypeSelectPop;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS237S0300000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(C0NAA c0naa, MallPreloadTaskManager mallPreloadTaskManager, C0NAP c0nap, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0naa;
        this.l2 = mallPreloadTaskManager;
        this.l1 = c0nap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(C0NS3 c0ns3, C0NS3<AbstractC10715040w> c0ns32, C598360NSd c598360NSd, PositionalDataSource.LoadRangeParams loadRangeParams) {
        super(1);
        this.$t = loadRangeParams;
        this.l0 = c0ns3;
        this.l2 = c0ns32;
        this.l1 = c598360NSd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(C0NS4 c0ns4, C0NS4<C04FM> c0ns42, WindowSearchProductListDataSource windowSearchProductListDataSource, PositionalDataSource.LoadRangeParams loadRangeParams) {
        super(1);
        this.$t = loadRangeParams;
        this.l0 = c0ns4;
        this.l2 = c0ns42;
        this.l1 = windowSearchProductListDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(C611280NrX c611280NrX, BaseTabViewModel baseTabViewModel, WindowProductVideoHangingHolder windowProductVideoHangingHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = c611280NrX;
        this.l0 = baseTabViewModel;
        this.l2 = windowProductVideoHangingHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(C0OAM c0oam, ECPromotionEntry eCPromotionEntry, C0OJ6 c0oj6, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0oam;
        this.l0 = eCPromotionEntry;
        this.l1 = c0oj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(C620720OGd c620720OGd, C620720OGd c620720OGd2, AbstractC620810OGm<Integer, C620830OGo> abstractC620810OGm, C620800OGl<Integer> c620800OGl) {
        super(1);
        this.$t = c620800OGl;
        this.l2 = c620720OGd;
        this.l0 = c620720OGd2;
        this.l1 = abstractC620810OGm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(C0OHB c0ohb, ECContainerUIPresenter eCContainerUIPresenter, LinearLayoutManager linearLayoutManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0ohb;
        this.l2 = eCContainerUIPresenter;
        this.l1 = linearLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(C0OKM c0okm, C0OKN c0okn, ECPromotionListFooterView eCPromotionListFooterView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0okm;
        this.l1 = c0okn;
        this.l2 = eCPromotionListFooterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(FrameLayout frameLayout, TextView textView, ExplainPlaybackBottomLivingPresenter explainPlaybackBottomLivingPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = frameLayout;
        this.l1 = textView;
        this.l2 = explainPlaybackBottomLivingPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(DataResolver dataResolver, DataResolver dataResolver2, Pair<? extends List<? extends LayoutHelper>, ? extends List<? extends LayoutHelper>> pair, ArrayList<ECHybridListItemVO> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = dataResolver;
        this.l0 = dataResolver2;
        this.l1 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECJump eCJump, ECCustomizedElementView eCCustomizedElementView, ECElementBlockGroup eCElementBlockGroup, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCJump;
        this.l2 = eCCustomizedElementView;
        this.l0 = eCElementBlockGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ExplainPlaybackVideoInfo explainPlaybackVideoInfo2, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
        super(1);
        this.$t = list;
        this.l0 = explainPlaybackVideoInfo;
        this.l2 = explainPlaybackVideoInfo2;
        this.l1 = eCReplayVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECUIPromotion eCUIPromotion, ListItemImageAreaModule listItemImageAreaModule, PromotionCardItem promotionCardItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCUIPromotion;
        this.l2 = listItemImageAreaModule;
        this.l1 = promotionCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ECUIPromotion eCUIPromotion, ECUIPromotion eCUIPromotion2, DefaultCardShowStrategy defaultCardShowStrategy, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = eCUIPromotion;
        this.l2 = eCUIPromotion2;
        this.l0 = defaultCardShowStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ECUIPromotion eCUIPromotion, ECUIPromotion eCUIPromotion2, Ref.ObjectRef<String> objectRef, PriceView priceView) {
        super(1);
        this.$t = priceView;
        this.l1 = eCUIPromotion;
        this.l2 = eCUIPromotion2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ListHeaderTagWidget listHeaderTagWidget, ECRitTag eCRitTag, C0OAW c0oaw, int i) {
        super(1);
        this.$t = i;
        this.l1 = listHeaderTagWidget;
        this.l0 = eCRitTag;
        this.l2 = c0oaw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECContainerUIPresenter eCContainerUIPresenter, C0OHB c0ohb, LinearLayoutManager linearLayoutManager, int i) {
        super(1);
        this.$t = i;
        this.l2 = eCContainerUIPresenter;
        this.l0 = c0ohb;
        this.l1 = linearLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel, C620830OGo c620830OGo, ECSimpleProductCardPresenter eCSimpleProductCardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = absECScrollProductCardBaseVideModel;
        this.l0 = c620830OGo;
        this.l2 = eCSimpleProductCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ListItemImageAreaModule listItemImageAreaModule, ECUIPromotion eCUIPromotion, PromotionCardItem promotionCardItem, int i) {
        super(1);
        this.$t = i;
        this.l2 = listItemImageAreaModule;
        this.l0 = eCUIPromotion;
        this.l1 = promotionCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(PromotionCardLoadOptUtils promotionCardLoadOptUtils, PromotionCardLoadOptUtils promotionCardLoadOptUtils2, Map<String, String> map, InterfaceC624370OUe interfaceC624370OUe) {
        super(1);
        this.$t = interfaceC624370OUe;
        this.l2 = promotionCardLoadOptUtils;
        this.l1 = promotionCardLoadOptUtils2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(MallPreloadTaskManager mallPreloadTaskManager, C0NAP c0nap, C0NAA c0naa, int i) {
        super(1);
        this.$t = i;
        this.l2 = mallPreloadTaskManager;
        this.l1 = c0nap;
        this.l0 = c0naa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper, ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper2, ECHybridListEngine eCHybridListEngine, Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = eCMallFavoriteSectionHelper;
        this.l0 = eCMallFavoriteSectionHelper2;
        this.l1 = eCHybridListEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECStoreParam eCStoreParam, Context context, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCStoreParam;
        this.l0 = context;
        this.l2 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECStoreParam eCStoreParam, Uri uri, TabKitCompactActivity tabKitCompactActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCStoreParam;
        this.l1 = uri;
        this.l2 = tabKitCompactActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ShopMarketingScene shopMarketingScene, ShopMarketingScene shopMarketingScene2, Function1<? super C599670NXe, Unit> function1, ECStoreViewModel eCStoreViewModel) {
        super(1);
        this.$t = eCStoreViewModel;
        this.l1 = shopMarketingScene;
        this.l0 = shopMarketingScene2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(ShopFeedLynxCardDataSource shopFeedLynxCardDataSource, ShopFeedLynxCardDataSource shopFeedLynxCardDataSource2, C0NSU<AbstractC615760Nyl> c0nsu, PositionalDataSource.LoadInitialParams loadInitialParams) {
        super(1);
        this.$t = loadInitialParams;
        this.l2 = shopFeedLynxCardDataSource;
        this.l0 = shopFeedLynxCardDataSource2;
        this.l1 = c0nsu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(TabKitCompactActivity tabKitCompactActivity, ECStoreParam eCStoreParam, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l2 = tabKitCompactActivity;
        this.l0 = eCStoreParam;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ECButton eCButton, LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, ECUIPromotion eCUIPromotion, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCButton;
        this.l2 = livePromotionListExplainBarPresenter;
        this.l1 = eCUIPromotion;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS237S0300000_14(com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 47 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.<init>(com.bytedance.android.window.shop.holder.presenter.WindowHeaderFollowAboutPresenter, android.view.View, android.view.View, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(WindowChildCategoryVO.ChildCategoryVO childCategoryVO, WindowChildCategoryVO.ChildCategoryVO childCategoryVO2, Function2<? super WindowChildCategoryVO.ChildCategoryVO, ? super Boolean, Unit> function2, C608280Nmh c608280Nmh) {
        super(1);
        this.$t = c608280Nmh;
        this.l1 = childCategoryVO;
        this.l0 = childCategoryVO2;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(List list, List<C0NR5> list2, ECStoreSortBarBasePresenter eCStoreSortBarBasePresenter, RecyclerView recyclerView) {
        super(1);
        this.$t = recyclerView;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = eCStoreSortBarBasePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(List list, List<C0NRE> list2, ECWindowSortBarBasePresenter eCWindowSortBarBasePresenter, RecyclerView recyclerView) {
        super(1);
        this.$t = recyclerView;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = eCWindowSortBarBasePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(List list, List<C597300NOb> list2, ShopAggregateFilterBarPresenter shopAggregateFilterBarPresenter, RecyclerView recyclerView) {
        super(1);
        this.$t = recyclerView;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = shopAggregateFilterBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(List list, List<C0OES> list2, PoiSearchTypeSelectPop poiSearchTypeSelectPop, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = poiSearchTypeSelectPop;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(Function1 function1, Function1<? super ECUIPromotion, Unit> function12, C0OXC c0oxc, C0OXB c0oxb) {
        super(1);
        this.$t = c0oxb;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = c0oxc;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS237S0300000_14(kotlin.jvm.functions.Function3 r3, kotlin.jvm.functions.Function3<? super android.view.View, ? super com.ss.android.ugc.aweme.kiwi.util.Query, ? super com.ss.android.ugc.aweme.kiwi.util.Query, kotlin.Unit> r4, com.ss.android.ugc.aweme.kiwi.util.Query r5, com.ss.android.ugc.aweme.kiwi.util.Query r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 26 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.<init>(kotlin.jvm.functions.Function3, com.ss.android.ugc.aweme.kiwi.util.Query, com.ss.android.ugc.aweme.kiwi.util.Query, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, ECMTHybridPageAnnieComponent eCMTHybridPageAnnieComponent, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = eCMTHybridPageAnnieComponent;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        C0OHN it = (C0OHN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ECContainerUIPresenter) aLambdaS237S0300000_14.l2).T((C0OHB) aLambdaS237S0300000_14.l0, it, (LinearLayoutManager) aLambdaS237S0300000_14.l1, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function3) aLambdaS237S0300000_14.l1).invoke(it, (Query) aLambdaS237S0300000_14.l0, (Query) aLambdaS237S0300000_14.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function3) aLambdaS237S0300000_14.l0).invoke(it, (Query) aLambdaS237S0300000_14.l1, (Query) aLambdaS237S0300000_14.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        C587130Mtg jobResult = (C587130Mtg) obj;
        Intrinsics.checkNotNullParameter(jobResult, "jobResult");
        ECHybridExtensionsKt.LIZIZ(new ALambdaS133S0400000_14(jobResult, (C587130Mtg) aLambdaS237S0300000_14.l2, (ECMallFavoriteSectionHelper) aLambdaS237S0300000_14.l0, (ECHybridListEngine) aLambdaS237S0300000_14.l1, (Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit>) 5));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(((ECUIPromotion) aLambdaS237S0300000_14.l1).campaign.price)));
        it.setSuffixText((String) ((Ref.ObjectRef) aLambdaS237S0300000_14.l2).element);
        it.setPrefixText(((PriceView) aLambdaS237S0300000_14.l0).getContext().getResources().getString(R.string.__res_0x7f1127af));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0OF1.LIZ(setState, false, false, new C0OFQ((ExplainPlaybackVideoInfo) aLambdaS237S0300000_14.l0, (ECReplayVideo) aLambdaS237S0300000_14.l2, 0, (List) aLambdaS237S0300000_14.l1), null, null, null, null, null, null, null, null, null, null, null, null, false, 65531);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0OF1.LIZ(setState, false, false, null, null, null, null, null, null, null, null, null, null, null, new C0OFQ((ExplainPlaybackVideoInfo) aLambdaS237S0300000_14.l0, (ECReplayVideo) aLambdaS237S0300000_14.l2, 0, (List) aLambdaS237S0300000_14.l1), null, false, 57343);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        WindowV2ProductListResponseDTO windowV2ProductListResponseDTO = (WindowV2ProductListResponseDTO) obj;
        if (windowV2ProductListResponseDTO.getStatusCode() != 0) {
            ((C0NS4) aLambdaS237S0300000_14.l0).LIZIZ.postValue(WindowLoadStatus.LoadMoreError);
        } else {
            C0NT0 c0nt0 = WindowV2ProductListResponseVO.Companion;
            Intrinsics.checkNotNull(windowV2ProductListResponseDTO);
            c0nt0.getClass();
            ((WindowSearchProductListDataSource) aLambdaS237S0300000_14.l2).LJIILJJIL(C0NT0.LIZ(windowV2ProductListResponseDTO, true), (PositionalDataSource.LoadRangeParams) aLambdaS237S0300000_14.l1, (C0NS4) aLambdaS237S0300000_14.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ECUIAskExplainInfo askExplainInfo = ((ECUIPromotion) aLambdaS237S0300000_14.l0).getAskExplainInfo();
        if (askExplainInfo != null) {
            askExplainInfo.askExplainSuccess(jLongValue);
        }
        ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).LIZJ((PromotionCardItem) aLambdaS237S0300000_14.l1, true, jLongValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).j, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        ((Function1) aLambdaS237S0300000_14.l0).invoke((ECUIPromotion) obj);
        C2346411GmK c2346411GmK = ((C0OXC) aLambdaS237S0300000_14.l2).LJ;
        if (c2346411GmK != null && (interfaceC1702306eoEl1 = c2346411GmK.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
            C0OXB c0oxb = (C0OXB) aLambdaS237S0300000_14.l1;
            value.LIZJ(c0oxb.LIZIZ, c0oxb.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        ((ECUIPromotion) aLambdaS237S0300000_14.l1).setCampaign((ECUICampaign) obj);
        ((DefaultCardShowStrategy) aLambdaS237S0300000_14.l2).LIZIZ.LJFF((ECUIPromotion) aLambdaS237S0300000_14.l1);
        ((Function1) aLambdaS237S0300000_14.l0).invoke((ECUIPromotion) aLambdaS237S0300000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        UIUtils.displayToast(((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).getQContext().context(), R.string.__res_0x7f112905);
        View view = (View) aLambdaS237S0300000_14.l1;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = (View) aLambdaS237S0300000_14.l0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((WindowChildCategoryVO.ChildCategoryVO) aLambdaS237S0300000_14.l1).setSelected(!r1.getSelected());
        Function2 function2 = (Function2) aLambdaS237S0300000_14.l0;
        WindowChildCategoryVO.ChildCategoryVO childCategoryVO = (WindowChildCategoryVO.ChildCategoryVO) aLambdaS237S0300000_14.l1;
        function2.invoke(childCategoryVO, Boolean.valueOf(childCategoryVO.getSelected()));
        ((C608280Nmh) aLambdaS237S0300000_14.l2).LIZ((WindowChildCategoryVO.ChildCategoryVO) aLambdaS237S0300000_14.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Function1 function1;
        ((Boolean) obj).booleanValue();
        if (((MallHomeFragment) aLambdaS237S0300000_14.l2).isAdded() && RefreshType.BOTTOM_TAP == ((RefreshType) aLambdaS237S0300000_14.l1) && (function1 = (Function1) aLambdaS237S0300000_14.l0) != null) {
            function1.invoke(RefreshResult.SUCCESS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel = (AbsECScrollProductCardBaseVideModel) aLambdaS237S0300000_14.l1;
        if (absECScrollProductCardBaseVideModel != null) {
            absECScrollProductCardBaseVideModel.Zk1();
        }
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel2 = (AbsECScrollProductCardBaseVideModel) aLambdaS237S0300000_14.l1;
        if (absECScrollProductCardBaseVideModel2 != null) {
            C2330211G3c.LIZLLL(absECScrollProductCardBaseVideModel2, new C0OHL((C620830OGo) aLambdaS237S0300000_14.l0, ((ECSimpleProductCardPresenter) aLambdaS237S0300000_14.l2).getView()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        int iIndexOf;
        List<? extends LayoutHelper> newLayoutHelpers = (List) obj;
        Intrinsics.checkNotNullParameter(newLayoutHelpers, "newLayoutHelpers");
        ((DataResolver) aLambdaS237S0300000_14.l2).LIZ(newLayoutHelpers);
        if ((!((Collection) ((Pair) aLambdaS237S0300000_14.l0).getSecond()).isEmpty()) && (iIndexOf = newLayoutHelpers.indexOf(CollectionsKt___CollectionsKt.last((List) ((Pair) aLambdaS237S0300000_14.l0).getSecond())) + 1) > 0) {
            int size = newLayoutHelpers.size();
            for (iIndexOf = newLayoutHelpers.indexOf(CollectionsKt___CollectionsKt.last((List) ((Pair) aLambdaS237S0300000_14.l0).getSecond())) + 1; iIndexOf < size; iIndexOf++) {
                if (newLayoutHelpers.get(iIndexOf) instanceof C619400OBb) {
                    DataResolver dataResolver = (DataResolver) aLambdaS237S0300000_14.l2;
                    LayoutHelper layoutHelper = newLayoutHelpers.get(iIndexOf);
                    Intrinsics.checkNotNull(layoutHelper, "null cannot be cast to non-null type com.bytedance.android.ec.vlayout.layout.StaggeredGridLayoutHelper");
                    dataResolver.LJIILIIL((C619400OBb) layoutHelper, ((ArrayList) aLambdaS237S0300000_14.l1).size());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        List<ReplayCard> productReplayCards;
        ExplainReplayResponse explainReplayResponse = (ExplainReplayResponse) obj;
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("request_end");
        }
        if (explainReplayResponse == null) {
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "response is null", null, 2, null);
        } else {
            ReplayCards replayCards = explainReplayResponse.getReplayCards();
            if (replayCards != null && (productReplayCards = replayCards.getProductReplayCards()) != null && !productReplayCards.isEmpty()) {
                ((C620720OGd) aLambdaS237S0300000_14.l2).LJII.nc(NetState.SUCCESS);
                ((AbstractC620810OGm) aLambdaS237S0300000_14.l0).LIZ(Integer.valueOf(((Number) ((C620800OGl) aLambdaS237S0300000_14.l1).LIZ).intValue() + 1), ((C620720OGd) aLambdaS237S0300000_14.l2).LJIJ(explainReplayResponse.getServerTime(), productReplayCards, false));
            } else {
                ((C620720OGd) aLambdaS237S0300000_14.l2).LJII.nc(NetState.LOAD_MORE_ERROR);
                ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadMore response.replayCards is null or empty", null, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        boolean z;
        String str;
        String str2;
        final C620270OEk c620270OEk = (C620270OEk) obj;
        if (c620270OEk != null && (str2 = c620270OEk.LIZIZ) != null && str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && c620270OEk != null && (str = c620270OEk.LIZ) != null && str.length() > 0) {
            C620210OEe.LIZIZ("ExplainPlaybackBottomLivingPresenter", "topRightButtonEntity show");
            ((FrameLayout) aLambdaS237S0300000_14.l0).setVisibility(0);
            ((TextView) aLambdaS237S0300000_14.l1).setText(c620270OEk.LIZ);
            FrameLayout frameLayout = (FrameLayout) aLambdaS237S0300000_14.l0;
            final ExplainPlaybackBottomLivingPresenter explainPlaybackBottomLivingPresenter = (ExplainPlaybackBottomLivingPresenter) aLambdaS237S0300000_14.l2;
            final FrameLayout frameLayout2 = (FrameLayout) aLambdaS237S0300000_14.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0OEj
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    int i;
                    String string;
                    Intrinsics.checkNotNullParameter(v, "v");
                    Activity activity = PluginHelper.getActivity(explainPlaybackBottomLivingPresenter.getQContext().context());
                    if (activity != null) {
                        C620270OEk c620270OEk2 = c620270OEk;
                        FrameLayout frameLayout3 = frameLayout2;
                        ExplainPlaybackBottomLivingPresenter explainPlaybackBottomLivingPresenter2 = explainPlaybackBottomLivingPresenter;
                        String str3 = c620270OEk2.LIZIZ;
                        String str4 = "";
                        if (str3 == null) {
                            str3 = "";
                        }
                        EventBusWrapper.post(new ECHideAllLiveDialogFragmentEvent(C620250OEi.LIZIZ(Uri.parse(str3).getQueryParameter("room_id"))));
                        ECRouterService.INSTANCE.openAllSchema(BtmUtilsKt.LIZIZ(c620270OEk2.LIZIZ, BtmUtilsKt.LIZLLL(PageFinder.via((View) frameLayout3), "a1.b3390.c936328.d421880")), activity);
                        C0OG0 c0og0 = C0OG0.LIZ;
                        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = explainPlaybackBottomLivingPresenter2.b;
                        if (explainPlaybackVideoViewModel != null) {
                            i = explainPlaybackVideoViewModel.d;
                        } else {
                            i = 0;
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via((View) frameLayout3));
                        HashMap map = new HashMap();
                        if (numValueOf != null && (string = numValueOf.toString()) != null) {
                            str4 = string;
                        }
                        map.put("duration", str4);
                        C0OG0.LIZJ("livesdk_explain_replay_tolive_click", "a1.b3390.c936328.d421880", pageId, map);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 3);
                }
            });
            C0OG0 c0og0 = C0OG0.LIZ;
            C0OG0.LJIIJ("a1.b3390.c936328.d421880", BtmSDK.INSTANCE.getPageId(PageFinder.via((View) aLambdaS237S0300000_14.l0)), 1);
        } else {
            C620210OEe.LIZIZ("ExplainPlaybackBottomLivingPresenter", "bottomLivingButtonEntity hide");
            ((FrameLayout) aLambdaS237S0300000_14.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJIIIZ = TuplesKt.to((C620800OGl) aLambdaS237S0300000_14.l1, (AbstractC620810OGm) aLambdaS237S0300000_14.l0);
        ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJFF.al1(false, PlaybackPromotionListDataSource.LoadState.ERROR);
        ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playback list ");
        sb.append(((Number) ((C620800OGl) aLambdaS237S0300000_14.l1).LIZ).intValue() + 1);
        sb.append(" response error: ");
        sb.append(((Throwable) obj).getMessage());
        ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        String strAppendIndexIfInList;
        PromotionListEventActionImpl promotionListEventActionImpl;
        IPromotionJumpDispatcher iPromotionJumpDispatcher;
        LivePromotionCardArgument.BtmInfo btmInfo;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).a;
        if (livePromotionCardArgs != null && (btmInfo = livePromotionCardArgs.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule$updateExplainPlaybackOrRequestExplainInfo$2$btmModel$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((LivePromotionCardArgument.BtmInfo) obj2).getPlaybackBtm();
                }
            }, ((ECUIPromotion) aLambdaS237S0300000_14.l0).getIronIndex());
        } else {
            strAppendIndexIfInList = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).j), strAppendIndexIfInList);
        ListItemImageAreaModule listItemImageAreaModule = (ListItemImageAreaModule) aLambdaS237S0300000_14.l2;
        LivePromotionCardArgs livePromotionCardArgs2 = listItemImageAreaModule.a;
        if (livePromotionCardArgs2 != null && (iPromotionJumpDispatcher = livePromotionCardArgs2.LJI) != null) {
            PromotionCardItem promotionCardItem = (PromotionCardItem) aLambdaS237S0300000_14.l1;
            Context context = listItemImageAreaModule.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iPromotionJumpDispatcher.LJI(context, promotionCardItem.a.b, btmModelLIZLLL, null);
        }
        LivePromotionCardArgs livePromotionCardArgs3 = ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).a;
        if (livePromotionCardArgs3 != null && (promotionListEventActionImpl = livePromotionCardArgs3.LJII) != null) {
            promotionListEventActionImpl.LIZIZ(((PromotionCardItem) aLambdaS237S0300000_14.l1).a.b, null);
        }
        ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).LIZIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        final PromotionListEventActionImpl promotionListEventActionImpl;
        IPromotionJumpDispatcher iPromotionJumpDispatcher;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ListItemImageAreaModule listItemImageAreaModule = (ListItemImageAreaModule) aLambdaS237S0300000_14.l2;
        LivePromotionCardArgs livePromotionCardArgs = listItemImageAreaModule.a;
        if (livePromotionCardArgs != null && (iPromotionJumpDispatcher = livePromotionCardArgs.LJI) != null) {
            PromotionCardItem promotionCardItem = (PromotionCardItem) aLambdaS237S0300000_14.l1;
            ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS237S0300000_14.l0;
            Context context = listItemImageAreaModule.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iPromotionJumpDispatcher.askExplain(context, promotionCardItem.a.b, new ALambdaS237S0300000_14(eCUIPromotion, listItemImageAreaModule, promotionCardItem, 21));
        }
        LivePromotionCardArgs livePromotionCardArgs2 = ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).a;
        if (livePromotionCardArgs2 != null && (promotionListEventActionImpl = livePromotionCardArgs2.LJII) != null) {
            final PromotionParams promotionParams = ((PromotionCardItem) aLambdaS237S0300000_14.l1).a.b;
            Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
            AsyncTaskKt.asyncEventWithoutLibra("ECAskExplainEntranceEvent", new Runnable() { // from class: X.0OJg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String buttonStatus;
                    PromotionListEventActionImpl promotionListEventActionImpl2 = promotionListEventActionImpl;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_explain_apply_entrance_click", promotionParams);
                    ECUIAskExplainInfo askExplainInfo = promotionParams.a.getAskExplainInfo();
                    if (askExplainInfo != null) {
                        C0OP6 c0op6 = promotionParams.a;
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
        ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECButton eCButton = (ECButton) aLambdaS237S0300000_14.l0;
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) eCButton), "a1.b0715.c9204.d353231");
        PromotionParams promotionParams = (PromotionParams) ((LivePromotionListExplainBarPresenter) aLambdaS237S0300000_14.l2).LLJJL().hl1().buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory((ECUIPromotion) aLambdaS237S0300000_14.l1));
        IPromotionJumpDispatcher iPromotionJumpDispatcher = ((LivePromotionListExplainBarPresenter) aLambdaS237S0300000_14.l2).LLJJL().q;
        if (iPromotionJumpDispatcher != null) {
            iPromotionJumpDispatcher.LIZJ(promotionParams, "button", true, "a1.b0715.c9204.d353231", null, eCButton, false);
        }
        IPromotionJumpDispatcher iPromotionJumpDispatcher2 = ((LivePromotionListExplainBarPresenter) aLambdaS237S0300000_14.l2).LLJJL().q;
        if (iPromotionJumpDispatcher2 != null) {
            iPromotionJumpDispatcher2.LJII(((LivePromotionListExplainBarPresenter) aLambdaS237S0300000_14.l2).getQContext().context(), "button", promotionParams, btmModelLIZLLL, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        ((C0OXB) aLambdaS237S0300000_14.l2).LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        C0OXB c0oxb = (C0OXB) aLambdaS237S0300000_14.l2;
        c0oxb.LIZ = false;
        ECUIPromotion eCUIPromotionLJI = C0OP7.LJI(C0OP7.LIZJ((ECCurrentPromotion) obj), Boolean.TRUE);
        if (eCUIPromotionLJI != null) {
            Map map = (Map) aLambdaS237S0300000_14.l1;
            InterfaceC624370OUe interfaceC624370OUe = (InterfaceC624370OUe) aLambdaS237S0300000_14.l0;
            JSONObject extraTransmissibleLogParams = eCUIPromotionLJI.getExtraTransmissibleLogParams();
            if (extraTransmissibleLogParams != null) {
                extraTransmissibleLogParams.put("ecom_scene_id", C0OTZ.LIZJ(map));
                extraTransmissibleLogParams.put("anchor_id", interfaceC624370OUe.broadcastId());
                extraTransmissibleLogParams.put("room_id", interfaceC624370OUe.roomId());
            }
            boolean z = C0OXB.LJIIIZ;
            C624820OVx.LIZ(eCUIPromotionLJI);
        } else {
            eCUIPromotionLJI = null;
        }
        c0oxb.LIZLLL = eCUIPromotionLJI;
        ((C0OXB) aLambdaS237S0300000_14.l2).LJ = true;
        final Function1<? super ECUIPromotion, Unit> function1 = ((C0OXB) aLambdaS237S0300000_14.l2).LJI;
        if (function1 != null) {
            final C0OXB c0oxb2 = (C0OXB) aLambdaS237S0300000_14.l2;
            AsyncStackHandler.postAtFrontOfQueue(UtilityKotlinExtentionsKt.LIZIZ, new Runnable() { // from class: X.0OtX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(c0oxb2.LIZLLL);
                }
            });
        }
        ((C0OXB) aLambdaS237S0300000_14.l2).LJI = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        ((PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2).LJFF = Long.valueOf(SystemClock.elapsedRealtime());
        ((PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2).LIZLLL = false;
        PromotionCardLoadOptUtils promotionCardLoadOptUtils = (PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2;
        ECUIPromotion eCUIPromotionLJI = C0OP7.LJI(C0OP7.LIZJ((ECCurrentPromotion) obj), Boolean.TRUE);
        if (eCUIPromotionLJI != null) {
            Map map = (Map) aLambdaS237S0300000_14.l1;
            InterfaceC624370OUe interfaceC624370OUe = (InterfaceC624370OUe) aLambdaS237S0300000_14.l0;
            JSONObject extraTransmissibleLogParams = eCUIPromotionLJI.getExtraTransmissibleLogParams();
            if (extraTransmissibleLogParams != null) {
                extraTransmissibleLogParams.put("ecom_scene_id", C0OTZ.LIZJ(map));
                extraTransmissibleLogParams.put("anchor_id", interfaceC624370OUe.broadcastId());
                extraTransmissibleLogParams.put("room_id", interfaceC624370OUe.roomId());
            }
            HashMap<String, PromotionCardLoadOptUtils> map2 = PromotionCardLoadOptUtils.LJIILIIL;
            PromotionCardLoadOptUtils.Companion.LIZJ(eCUIPromotionLJI);
        } else {
            eCUIPromotionLJI = null;
        }
        promotionCardLoadOptUtils.LJI = eCUIPromotionLJI;
        ((PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2).LJII = true;
        final Function1<? super ECUIPromotion, Unit> function1 = ((PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2).LJIIIZ;
        if (function1 != null) {
            final PromotionCardLoadOptUtils promotionCardLoadOptUtils2 = (PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2;
            AsyncStackHandler.postAtFrontOfQueue(UtilityKotlinExtentionsKt.LIZIZ, new Runnable() { // from class: X.0Otb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(promotionCardLoadOptUtils2.LJI);
                }
            });
        }
        ((PromotionCardLoadOptUtils) aLambdaS237S0300000_14.l2).LJIIIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) obj;
        if (commerceBaseResponse.getStatusCode() != 0) {
            ((C0NS4) aLambdaS237S0300000_14.l0).LIZIZ.postValue(WindowLoadStatus.LoadMoreError);
        } else {
            WindowV2ProductListResponseVO windowV2ProductListResponseVOLIZ = null;
            if (commerceBaseResponse instanceof WindowV2ProductListResponseDTO) {
                WindowV2ProductListResponseVO.Companion.getClass();
                windowV2ProductListResponseVOLIZ = C0NT0.LIZ((WindowV2ProductListResponseDTO) commerceBaseResponse, false);
            } else if (commerceBaseResponse instanceof WindowV3SearchResponseExpDTO) {
                WindowSearchProductListResponseVO.Companion.getClass();
                windowV2ProductListResponseVOLIZ = C0NT1.LIZ((WindowV3SearchResponseExpDTO) commerceBaseResponse);
            }
            if (commerceBaseResponse instanceof WindowV3SearchResponseExpDTO) {
                WindowSearchProductListDataSource windowSearchProductListDataSource = (WindowSearchProductListDataSource) aLambdaS237S0300000_14.l2;
                WindowV3SearchResponseExpDTO response = (WindowV3SearchResponseExpDTO) commerceBaseResponse;
                windowSearchProductListDataSource.getClass();
                Intrinsics.checkNotNullParameter(response, "response");
                response.getLogPb();
                windowSearchProductListDataSource.LIZLLL.setLogPb(response.getLogPb());
            }
            if (windowV2ProductListResponseVOLIZ != null) {
                ((WindowSearchProductListDataSource) aLambdaS237S0300000_14.l2).LJIILJJIL(windowV2ProductListResponseVOLIZ, (PositionalDataSource.LoadRangeParams) aLambdaS237S0300000_14.l1, (C0NS4) aLambdaS237S0300000_14.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Float width;
        Bitmap bitmap = (Bitmap) obj;
        ProductTextWithImage productTextWithImage = (ProductTextWithImage) aLambdaS237S0300000_14.l2;
        productTextWithImage.k = true;
        productTextWithImage.h = bitmap;
        if (bitmap != null) {
            ProductStyle style = ((ProductTextWithImage.Companion.TagUIParams) aLambdaS237S0300000_14.l1).getStyle();
            Float height = null;
            if (style != null) {
                width = style.getWidth();
            } else {
                width = null;
            }
            ProductStyle style2 = ((ProductTextWithImage.Companion.TagUIParams) aLambdaS237S0300000_14.l1).getStyle();
            if (style2 != null) {
                height = style2.getHeight();
            }
            ProductTextWithImage productTextWithImage2 = (ProductTextWithImage) aLambdaS237S0300000_14.l2;
            if (width != null && height != null) {
                productTextWithImage2.h = productTextWithImage2.LJJ(bitmap, width.floatValue(), height.floatValue());
            }
        }
        ((ProductTextWithImage) aLambdaS237S0300000_14.l2).LJJI((ProductTextWithImage.Companion.TextWithIconConfig) aLambdaS237S0300000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Float width;
        Bitmap bitmap = (Bitmap) obj;
        ((ProductTextWithImage) aLambdaS237S0300000_14.l2).i = bitmap;
        if (bitmap != null) {
            ProductStyle style = ((ProductTextWithImage.Companion.TagUIParams) aLambdaS237S0300000_14.l1).getStyle();
            Float height = null;
            if (style != null) {
                width = style.getWidth();
            } else {
                width = null;
            }
            ProductStyle style2 = ((ProductTextWithImage.Companion.TagUIParams) aLambdaS237S0300000_14.l1).getStyle();
            if (style2 != null) {
                height = style2.getHeight();
            }
            ProductTextWithImage productTextWithImage = (ProductTextWithImage) aLambdaS237S0300000_14.l2;
            if (width != null && height != null) {
                productTextWithImage.i = productTextWithImage.LJJ(bitmap, width.floatValue(), height.floatValue());
            }
        }
        ((ProductTextWithImage) aLambdaS237S0300000_14.l2).LJJI((ProductTextWithImage.Companion.TextWithIconConfig) aLambdaS237S0300000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        QModel model = (QModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof C597300NOb) {
            C597300NOb c597300NOb = (C597300NOb) model;
            if (!c597300NOb.c) {
                for (C597300NOb c597300NOb2 : (List) aLambdaS237S0300000_14.l0) {
                    c597300NOb2.c = Intrinsics.areEqual(c597300NOb2.LIZ(), c597300NOb.LIZ());
                }
                ((ShopAggregateFilterBarPresenter) aLambdaS237S0300000_14.l2).LLJJL(c597300NOb, "click");
                ((ShopAggregatePageProductViewModel) ((ShopAggregateFilterBarPresenter) aLambdaS237S0300000_14.l2).b.getValue()).u.setValue(0);
                RecyclerView.Adapter adapter = ((RecyclerView) aLambdaS237S0300000_14.l1).getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) ((ShopAggregateFilterBarPresenter) aLambdaS237S0300000_14.l2).b.getValue();
                shopAggregatePageProductViewModel.c.setSelectParams(c597300NOb.LIZ());
                shopAggregatePageProductViewModel.refresh();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LoginUtil.INSTANCE.checkLogin(it, ((ECStoreParam) aLambdaS237S0300000_14.l1).getEntranceLocation(), ((ECStoreParam) aLambdaS237S0300000_14.l1).getEnterMethod(), new ALambdaS133S0400000_14((Context) aLambdaS237S0300000_14.l0, (Uri) aLambdaS237S0300000_14.l2, (ECStoreParam) aLambdaS237S0300000_14.l1, it, 7), new ALambdaS539S0200000_14((Context) aLambdaS237S0300000_14.l0, (Uri) aLambdaS237S0300000_14.l2, 112));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        TabKitCompactActivity tabKitCompactActivity = (TabKitCompactActivity) aLambdaS237S0300000_14.l2;
        ECStoreParam storeParam = (ECStoreParam) aLambdaS237S0300000_14.l0;
        Uri uri = (Uri) aLambdaS237S0300000_14.l1;
        tabKitCompactActivity.getClass();
        int i = C0NYC.r;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NYC c0nyc = new C0NYC();
        c0nyc.setArguments(C599920NYd.LIZ(storeParam, uri));
        FragmentTransaction fragmentTransactionBeginTransaction = tabKitCompactActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R.id.zwa, c0nyc, "tabkit_fragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        tabKitCompactActivity.a = c0nyc;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Function1 function1;
        ECStoreHomeActivityResponse eCStoreHomeActivityResponse = (ECStoreHomeActivityResponse) obj;
        if (eCStoreHomeActivityResponse.getStatusCode() == 0) {
            Intrinsics.checkNotNull(eCStoreHomeActivityResponse);
            C599670NXe c599670NXeLIZ = C599750NXm.LIZ(eCStoreHomeActivityResponse);
            ShopMarketingScene shopMarketingScene = (ShopMarketingScene) aLambdaS237S0300000_14.l1;
            if (shopMarketingScene == ShopMarketingScene.CART_UPDATE) {
                ECShopCartInfo eCShopCartInfoLIZ = C0NX8.LIZ(c599670NXeLIZ);
                if (eCShopCartInfoLIZ != null) {
                    ((ECStoreViewModel) aLambdaS237S0300000_14.l2).v.setValue(eCShopCartInfoLIZ);
                    ECLiveHybridUtil.LJIIIIZZ("ecom.shop.dynamic_popup.remote_coupon_update", new JSONObject());
                }
            } else if (shopMarketingScene == ShopMarketingScene.VIEW_UPDATE && (function1 = (Function1) aLambdaS237S0300000_14.l0) != null) {
                function1.invoke(c599670NXeLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C611280NrX c611280NrX = (C611280NrX) aLambdaS237S0300000_14.l1;
        ((BaseTabViewModel) aLambdaS237S0300000_14.l0).bl1(new ALambdaS288S0300000_14(c611280NrX.e, c611280NrX.d, c611280NrX, 33));
        WindowProductVideoHangingHolder windowProductVideoHangingHolder = (WindowProductVideoHangingHolder) aLambdaS237S0300000_14.l2;
        C611280NrX c611280NrX2 = (C611280NrX) aLambdaS237S0300000_14.l1;
        C611310Nra c611310Nra = c611280NrX2.d;
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) aLambdaS237S0300000_14.l0;
        ECWindowViewModel eCWindowViewModelLLJJL = c611280NrX2.LLJJL();
        Fragment fragment = ((C611280NrX) aLambdaS237S0300000_14.l1).getFragment();
        windowProductVideoHangingHolder.getClass();
        WindowProductVideoHangingHolder.s2(c611310Nra, false, baseTabViewModel, eCWindowViewModelLLJJL, fragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        WindowV2ProductItemVO windowV2ProductItemVO;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C611280NrX c611280NrX = (C611280NrX) aLambdaS237S0300000_14.l1;
        BaseTabViewModel baseTabViewModel = (BaseTabViewModel) aLambdaS237S0300000_14.l0;
        C611310Nra c611310Nra = c611280NrX.d;
        if ((c611310Nra instanceof C611310Nra) && c611310Nra != null && (windowV2ProductItemVO = c611310Nra.k) != null) {
            baseTabViewModel.bl1(new ALambdaS288S0300000_14(c611280NrX, baseTabViewModel, windowV2ProductItemVO, 34));
        }
        WindowProductVideoHangingHolder windowProductVideoHangingHolder = (WindowProductVideoHangingHolder) aLambdaS237S0300000_14.l2;
        C611280NrX c611280NrX2 = (C611280NrX) aLambdaS237S0300000_14.l1;
        C611310Nra c611310Nra2 = c611280NrX2.d;
        BaseTabViewModel baseTabViewModel2 = (BaseTabViewModel) aLambdaS237S0300000_14.l0;
        ECWindowViewModel eCWindowViewModelLLJJL = c611280NrX2.LLJJL();
        Fragment fragment = ((C611280NrX) aLambdaS237S0300000_14.l1).getFragment();
        windowProductVideoHangingHolder.getClass();
        WindowProductVideoHangingHolder.s2(c611310Nra2, true, baseTabViewModel2, eCWindowViewModelLLJJL, fragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        String str;
        ShopWindowDataSourceConfig config = (ShopWindowDataSourceConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        WindowTabViewModelDeprecated windowTabViewModelDeprecated = (WindowTabViewModelDeprecated) aLambdaS237S0300000_14.l2;
        String str2 = windowTabViewModelDeprecated.g;
        Long l = windowTabViewModelDeprecated.e;
        Boolean bool = windowTabViewModelDeprecated.f;
        WindowLayoutType windowLayoutType = (WindowLayoutType) aLambdaS237S0300000_14.l1;
        WindowNavigationParam windowNavigationParam = (WindowNavigationParam) aLambdaS237S0300000_14.l0;
        if (windowNavigationParam != null) {
            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
            String str3 = windowTabViewModelDeprecated.h;
            c607310Nl8.getClass();
            str = (String) C607310Nl8.LIZ(windowNavigationParam, str3);
        } else {
            str = null;
        }
        if (config instanceof C607120Nkp) {
            C607120Nkp c607120Nkp = (C607120Nkp) config;
            c607120Nkp.LIZLLL = windowLayoutType;
            c607120Nkp.LJ = false;
            c607120Nkp.LIZIZ().setForceInsertInfo(str);
            c607120Nkp.LIZIZ().setTargetCategory(str2);
            c607120Nkp.LIZIZ().setSortType(l);
            c607120Nkp.LIZIZ().setSort(C502460JgP.LIZ(bool));
        } else if (config instanceof C607250Nl2) {
            ((InterfaceC607050Nki) config.LIZIZ()).setForceInsertInfo(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        String lynxHeightRealUrl;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = ((ListHeaderTagWidget) aLambdaS237S0300000_14.l1).getContext();
        String urlDoc = ((ECRitTag) aLambdaS237S0300000_14.l0).getUrlDoc();
        if (context != null && urlDoc != null && !StringsKt__StringsKt.isBlank(urlDoc) && (lynxHeightRealUrl = ECLiveHybridUtil.INSTANCE.getLynxHeightRealUrl(context, urlDoc)) != null) {
            ECLiveHybridUtil.LIZLLL(context, lynxHeightRealUrl, null, false, false);
        }
        C621410OIu.LIZLLL(((C0OAW) aLambdaS237S0300000_14.l2).LIZIZ, ((ECRitTag) aLambdaS237S0300000_14.l0).getTrackTag(), ((ECRitTag) aLambdaS237S0300000_14.l0).getEventParam(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        final IECBulletService iECBulletService = (IECBulletService) obj;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS237S0300000_14.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ((ECMTHybridPageAnnieComponent) aLambdaS237S0300000_14.l2).getClass();
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ((ECMTHybridPageAnnieComponent) aLambdaS237S0300000_14.l2).LJFF(iECBulletService, (Map) aLambdaS237S0300000_14.l1);
            } else {
                final ECMTHybridPageAnnieComponent eCMTHybridPageAnnieComponent = (ECMTHybridPageAnnieComponent) aLambdaS237S0300000_14.l2;
                FrameLayout frameLayout = eCMTHybridPageAnnieComponent.e;
                if (frameLayout != null) {
                    final Map map = (Map) aLambdaS237S0300000_14.l1;
                    TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0N8n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            eCMTHybridPageAnnieComponent.LJFF(iECBulletService, map);
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        int size = ((List) aLambdaS237S0300000_14.l0).size();
        for (int i = 0; i < size; i++) {
            C0OES c0oes = (C0OES) ((List) aLambdaS237S0300000_14.l0).get(i);
            if (i == iIntValue) {
                z = true;
            } else {
                z = false;
            }
            c0oes.LIZJ = z;
        }
        C0OEU c0oeu = ((PoiSearchTypeSelectPop) aLambdaS237S0300000_14.l2).LIZJ;
        if (c0oeu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c0oeu = null;
        }
        c0oeu.notifyDataSetChanged();
        ((Function2) aLambdaS237S0300000_14.l1).invoke(Integer.valueOf(((C0OES) ((List) aLambdaS237S0300000_14.l0).get(iIntValue)).LIZIZ), ((C0OES) ((List) aLambdaS237S0300000_14.l0).get(iIntValue)).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        boolean zBooleanValue;
        C622090OLk c622090OLk;
        View entryView = (View) obj;
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        C0OAM c0oam = (C0OAM) aLambdaS237S0300000_14.l2;
        ECPromotionEntry eCPromotionEntry = (ECPromotionEntry) aLambdaS237S0300000_14.l0;
        C0OJ6 c0oj6 = (C0OJ6) aLambdaS237S0300000_14.l1;
        C0OAI c0oai = c0oam.c;
        if (c0oai != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oai);
        }
        Context context = c0oam.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Map<String, String> map = c0oam.e;
        Boolean showDisclaimer = eCPromotionEntry.getShowDisclaimer();
        if (showDisclaimer != null) {
            zBooleanValue = showDisclaimer.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ListHeaderJumpDispatcher.LIZ(context, c0oj6, eCPromotionEntry, null, map, zBooleanValue);
        int type = eCPromotionEntry.getType();
        String trackName = eCPromotionEntry.getTrackName();
        if (trackName == null) {
            trackName = "";
        }
        Map<String, String> trackParams = eCPromotionEntry.getTrackParams();
        String url = eCPromotionEntry.getUrl();
        Map<String, String> map2 = c0oam.e;
        if (c0oj6 != null) {
            c622090OLk = c0oj6.f;
        } else {
            c622090OLk = null;
        }
        C621410OIu.LIZ(type, trackName, trackParams, url, map2, c622090OLk);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS237S0300000_14 r7, java.lang.Object r8) {
        /*
            X.0NR5 r8 = (X.C0NR5) r8
            java.lang.String r0 = "sortType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.c
            if (r0 == 0) goto L47
            boolean r0 = r8.d
            if (r0 == 0) goto L9e
            boolean r0 = r8.d
            if (r0 == 0) goto L44
            int r0 = r8.e
            if (r0 != 0) goto L56
        L17:
            r0 = 1
        L18:
            r8.e = r0
            java.lang.Object r1 = r7.l0
            java.util.List r1 = (java.util.List) r1
            boolean r0 = r8.c
            r0 = r0 ^ 1
            if (r0 == 0) goto L58
            if (r1 == 0) goto L58
            java.util.Iterator r6 = r1.iterator()
        L2a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r5 = r6.next()
            X.0NR5 r5 = (X.C0NR5) r5
            long r3 = r5.a
            long r1 = r8.a
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L42
            r0 = 1
        L3f:
            r5.c = r0
            goto L2a
        L42:
            r0 = 0
            goto L3f
        L44:
            int r0 = r8.e
            goto L18
        L47:
            long r0 = r8.a
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "3"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
            goto L17
        L56:
            r0 = 0
            goto L18
        L58:
            java.lang.Object r0 = r7.l2
            com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter r0 = (com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter) r0
            X.0NRl r0 = r0.LLJL()
            r0.LIZ(r8)
            java.lang.Object r0 = r7.l1
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            if (r0 == 0) goto L70
            r0.notifyDataSetChanged()
        L70:
            java.lang.Object r0 = r7.l2
            com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter r0 = (com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter) r0
            X.0NRk r2 = r0.LLJLILLLLZIIL()
            long r0 = r8.a
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            int r0 = r8.e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJI(r0, r1)
            kotlin.Lazy<com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager> r0 = com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager.LIZIZ
            com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager r3 = X.C0NRZ.LIZ()
            kotlin.jvm.internal.ALambdaS539S0200000_14 r2 = new kotlin.jvm.internal.ALambdaS539S0200000_14
            java.lang.Object r1 = r7.l2
            com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter r1 = (com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter) r1
            r0 = 17
            r2.<init>(r8, r1, r0)
            r3.getClass()
            com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager.LIZIZ(r2)
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.invoke$1(kotlin.jvm.internal.ALambdaS237S0300000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        boolean z;
        int i;
        int i2;
        int i3;
        C0OHG c0ohg;
        C0OHG c0ohg2;
        final C0OHG it = (C0OHG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZIZ) {
            int i4 = it.LIZ;
            C0OHB c0ohb = (C0OHB) aLambdaS237S0300000_14.l0;
            if (c0ohb != null && (c0ohg2 = c0ohb.e) != null) {
                i2 = c0ohg2.LIZ;
            } else {
                i2 = 0;
            }
            int iAbs = Math.abs(i4 - i2);
            int i5 = 3;
            if (iAbs >= 3) {
                int i6 = it.LIZ;
                C0OHB c0ohb2 = (C0OHB) aLambdaS237S0300000_14.l0;
                if (c0ohb2 != null && (c0ohg = c0ohb2.e) != null) {
                    i3 = c0ohg.LIZ;
                } else {
                    i3 = 0;
                }
                if (i6 <= i3) {
                    i5 = -3;
                }
                ((ECContainerUIPresenter) aLambdaS237S0300000_14.l2).T(c0ohb2, new C0OHN(i6 - i5, false), (LinearLayoutManager) aLambdaS237S0300000_14.l1, 0);
            }
        }
        C0OHB c0ohb3 = (C0OHB) aLambdaS237S0300000_14.l0;
        if (c0ohb3 != null) {
            C0OHG c0ohg3 = c0ohb3.e;
            c0ohb3.e = it;
            int itemCount = c0ohb3.getItemCount();
            int i7 = c0ohg3.LIZ;
            if (i7 >= 0 && i7 < itemCount) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c0ohb3.LLLLLJIL(i7, null);
            }
            if (it.LIZJ && (i = it.LIZ) >= 0 && i < itemCount) {
                c0ohb3.LLLLLJIL(i, null);
            }
        }
        if (C0OEQ.LIZIZ(((ECContainerUIPresenter) aLambdaS237S0300000_14.l2).a)) {
            View view = ((ECContainerUIPresenter) aLambdaS237S0300000_14.l2).getQuery().view();
            final ECContainerUIPresenter eCContainerUIPresenter = (ECContainerUIPresenter) aLambdaS237S0300000_14.l2;
            final C0OHB c0ohb4 = (C0OHB) aLambdaS237S0300000_14.l0;
            final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) aLambdaS237S0300000_14.l1;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0OHH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECContainerUIPresenter eCContainerUIPresenter2 = eCContainerUIPresenter;
                    C0OHB c0ohb5 = c0ohb4;
                    C0OHG c0ohg4 = it;
                    eCContainerUIPresenter2.T(c0ohb5, new C0OHN(c0ohg4.LIZ, c0ohg4.LIZLLL), linearLayoutManager, (int) UtilityKotlinExtentionsKt.LIZIZ(20));
                }
            }, 100L);
        } else {
            View view2 = ((ECContainerUIPresenter) aLambdaS237S0300000_14.l2).getQuery().view();
            final ECContainerUIPresenter eCContainerUIPresenter2 = (ECContainerUIPresenter) aLambdaS237S0300000_14.l2;
            final C0OHB c0ohb5 = (C0OHB) aLambdaS237S0300000_14.l0;
            final LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) aLambdaS237S0300000_14.l1;
            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0OHJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECContainerUIPresenter eCContainerUIPresenter3 = eCContainerUIPresenter2;
                    C0OHB c0ohb6 = c0ohb5;
                    C0OHG c0ohg4 = it;
                    eCContainerUIPresenter3.T(c0ohb6, new C0OHN(c0ohg4.LIZ, c0ohg4.LIZLLL), linearLayoutManager2, 0);
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        String strAppendIndexIfInList;
        IPromotionJumpDispatcher iPromotionJumpDispatcher;
        PromotionListEventActionImpl promotionListEventActionImpl;
        LivePromotionCardArgument.BtmInfo btmInfo;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).a;
        if (livePromotionCardArgs != null && (btmInfo = livePromotionCardArgs.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule$update3DModelStatus$1$btmModel$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((LivePromotionCardArgument.BtmInfo) obj2).LJIIIIZZ;
                }
            }, ((ECUIPromotion) aLambdaS237S0300000_14.l0).getIronIndex());
        } else {
            strAppendIndexIfInList = null;
        }
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).j), strAppendIndexIfInList);
        ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS237S0300000_14.l0;
        if (eCUIPromotion.bottomBanner != null && eCUIPromotion.isOnExplain()) {
            LivePromotionCardArgs livePromotionCardArgs2 = ((ListItemImageAreaModule) aLambdaS237S0300000_14.l2).a;
            if (livePromotionCardArgs2 != null && (promotionListEventActionImpl = livePromotionCardArgs2.LJII) != null) {
                promotionListEventActionImpl.LIZJ(((PromotionCardItem) aLambdaS237S0300000_14.l1).a.b, null);
            }
            boolean z = !((ECUIPromotion) aLambdaS237S0300000_14.l0).bottomBanner.isSampleRoom();
            ListItemImageAreaModule listItemImageAreaModule = (ListItemImageAreaModule) aLambdaS237S0300000_14.l2;
            LivePromotionCardArgs livePromotionCardArgs3 = listItemImageAreaModule.a;
            if (livePromotionCardArgs3 != null && (iPromotionJumpDispatcher = livePromotionCardArgs3.LJI) != null) {
                Context context = listItemImageAreaModule.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iPromotionJumpDispatcher.open3DGoodPage(context, ((ECUIPromotion) aLambdaS237S0300000_14.l0).bottomBanner.getJumpUrl(), btmModelLIZLLL, z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        String strLJIIIIZZ;
        Map<String, String> eventParams;
        PromotionPriceInfo promotionPriceInfo = (PromotionPriceInfo) obj;
        if (promotionPriceInfo != null) {
            ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS237S0300000_14.l1;
            Long regularPrice = promotionPriceInfo.getRegularPrice();
            String str = null;
            if (regularPrice != null) {
                strLJIIIIZZ = C0OP7.LJIIIIZZ(regularPrice.longValue());
            } else {
                strLJIIIIZZ = null;
            }
            eCUIPromotion.marketPrice = strLJIIIIZZ;
            ((ECUIPromotion) aLambdaS237S0300000_14.l1).price = C0OP7.LJIIIIZZ(promotionPriceInfo.getMinPrice());
            ((ECUIPromotion) aLambdaS237S0300000_14.l1).minPriceStr = promotionPriceInfo.getMinPriceStr();
            ((ECUIPromotion) aLambdaS237S0300000_14.l1).maxPrice = C0OP7.LJIIIIZZ(promotionPriceInfo.getMaxPrice());
            ((ECUIPromotion) aLambdaS237S0300000_14.l1).priceHeader = promotionPriceInfo.getPriceHeader();
            ECUIPromotion eCUIPromotion2 = (ECUIPromotion) aLambdaS237S0300000_14.l1;
            Map<String, String> extra = promotionPriceInfo.getExtra();
            if (extra != null) {
                str = extra.get("has_discount_price");
            }
            eCUIPromotion2.setHasDiscountPrice(str);
            Map<String, String> updatedEventParam = promotionPriceInfo.getUpdatedEventParam();
            if (updatedEventParam != null && (eventParams = ((ECUIPromotion) aLambdaS237S0300000_14.l1).getEventParams()) != null) {
                eventParams.putAll(updatedEventParam);
            }
            ((DefaultCardShowStrategy) aLambdaS237S0300000_14.l2).LIZIZ.LJFF((ECUIPromotion) aLambdaS237S0300000_14.l1);
            ((Function1) aLambdaS237S0300000_14.l0).invoke((ECUIPromotion) aLambdaS237S0300000_14.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        int iIntValue;
        C591710N2o c591710N2o;
        LiveCardData liveCardData;
        IDataResolver iDataResolver;
        C0JYE c0jye;
        FeedbackData.Item feedbackDataItem = (FeedbackData.Item) obj;
        Intrinsics.checkNotNullParameter(feedbackDataItem, "feedbackDataItem");
        C591440N1n.LIZIZ.showToast(((FeedBackWidget) aLambdaS237S0300000_14.l2).LIZ.itemView.getContext(), ((FeedbackModel) aLambdaS237S0300000_14.l1).LJFF);
        C591650N2i.LIZJ(((FeedBackWidget) aLambdaS237S0300000_14.l2).LIZ, (FeedbackData) aLambdaS237S0300000_14.l0, "feedback", feedbackDataItem);
        FeedBackWidget feedBackWidget = (FeedBackWidget) aLambdaS237S0300000_14.l2;
        BaseViewHolder baseViewHolder = feedBackWidget.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("itemType", Integer.valueOf(feedBackWidget.LIZIZ));
        linkedHashMap.put("itemId", feedBackWidget.LIZJ);
        Integer type = feedbackDataItem.getType();
        int iIntValue2 = 0;
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("type", Integer.valueOf(iIntValue));
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (c0jye = (C0JYE) abilityManager.getAbility(C0JYE.class)) != null) {
            c0jye.LIZ(linkedHashMap);
        }
        feedBackWidget.LIZIZ();
        AbilityManager abilityManager2 = baseViewHolder.getAbilityManager();
        if (abilityManager2 != null && (iDataResolver = (IDataResolver) abilityManager2.getAbility(IDataResolver.class)) != null) {
            iDataResolver.removeItemAtPosition(baseViewHolder.getAdapterPosition());
        }
        BaseViewHolder baseViewHolder2 = ((FeedBackWidget) aLambdaS237S0300000_14.l2).LIZ;
        if ((baseViewHolder2 instanceof C591710N2o) && (c591710N2o = (C591710N2o) baseViewHolder2) != null && (liveCardData = c591710N2o.y) != null && Intrinsics.areEqual(liveCardData.isAd(), Boolean.TRUE)) {
            Integer type2 = feedbackDataItem.getType();
            if (type2 != null) {
                iIntValue2 = type2.intValue();
            }
            String text = feedbackDataItem.getText();
            if (text == null) {
                text = "";
            }
            C591790N2w.LJ(c591710N2o, iIntValue2, text, "shop_live_ad");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        int iIntValue;
        ECMallFlexibleNativeCard eCMallFlexibleNativeCard;
        IDataResolver iDataResolver;
        C0JYE c0jye;
        FeedbackData.Item feedbackDataItem = (FeedbackData.Item) obj;
        Intrinsics.checkNotNullParameter(feedbackDataItem, "feedbackDataItem");
        C591440N1n.LIZIZ.showToast(((NegFeedBackWidget) aLambdaS237S0300000_14.l2).LIZ.itemView.getContext(), ((FeedbackModel) aLambdaS237S0300000_14.l1).LJFF);
        C591650N2i.LIZJ(((NegFeedBackWidget) aLambdaS237S0300000_14.l2).LIZ, (FeedbackData) aLambdaS237S0300000_14.l0, "feedback", feedbackDataItem);
        NegFeedBackWidget negFeedBackWidget = (NegFeedBackWidget) aLambdaS237S0300000_14.l2;
        BaseViewHolder baseViewHolder = negFeedBackWidget.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("item_type", Integer.valueOf(negFeedBackWidget.LIZIZ));
        linkedHashMap.put("item_id", negFeedBackWidget.LIZLLL);
        Integer type = feedbackDataItem.getType();
        int iIntValue2 = 0;
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("type", Integer.valueOf(iIntValue));
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (c0jye = (C0JYE) abilityManager.getAbility(C0JYE.class)) != null) {
            c0jye.LIZ(linkedHashMap);
        }
        negFeedBackWidget.LIZ();
        AbilityManager abilityManager2 = baseViewHolder.getAbilityManager();
        if (abilityManager2 != null && (iDataResolver = (IDataResolver) abilityManager2.getAbility(IDataResolver.class)) != null) {
            iDataResolver.removeItemAtPosition(baseViewHolder.getAdapterPosition());
        }
        BaseViewHolder baseViewHolder2 = ((NegFeedBackWidget) aLambdaS237S0300000_14.l2).LIZ;
        if ((baseViewHolder2 instanceof ECMallFlexibleNativeCard) && (eCMallFlexibleNativeCard = (ECMallFlexibleNativeCard) baseViewHolder2) != null && eCMallFlexibleNativeCard.y) {
            Integer type2 = feedbackDataItem.getType();
            if (type2 != null) {
                iIntValue2 = type2.intValue();
            }
            String text = feedbackDataItem.getText();
            if (text == null) {
                text = "";
            }
            C591790N2w.LJ(eCMallFlexibleNativeCard, iIntValue2, text, "shop_product_ad");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS237S0300000_14 r18, java.lang.Object r19) {
        /*
            r0 = r19
            com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO r0 = (com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO) r0
            java.lang.String r8 = r0.getBundleVersion()
            r3 = r18
            java.lang.Object r0 = r3.l0
            X.0NAA r0 = (X.C0NAA) r0
            java.lang.String r14 = r0.LIZIZ()
            if (r14 == 0) goto L48
            java.lang.Object r2 = r3.l2
            com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager r2 = (com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager) r2
            r11 = 0
            if (r8 == 0) goto L98
            int r0 = r8.length()
            if (r0 == 0) goto L98
            r2.getClass()
            java.lang.String r9 = "."
            java.lang.String r10 = ""
            r12 = 4
            r13 = 0
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L77
            long r6 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r15 = "."
            java.lang.String r16 = ""
            r18 = 4
            r19 = 0
            r17 = r11
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> L77
            long r4 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L77
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 < 0) goto L98
        L48:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            java.lang.Object r0 = r3.l2
            com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager r0 = (com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager) r0
            X.0NB9 r4 = r0.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadWithConfigInternal, check geckoVersion success, timestamp = "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r4, r0)
            java.lang.Object r2 = r3.l2
            com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager r2 = (com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager) r2
            java.lang.Object r1 = r3.l1
            X.0NAP r1 = (X.C0NAP) r1
            java.lang.Object r0 = r3.l0
            X.0NAA r0 = (X.C0NAA) r0
            r2.LJIIIZ(r1, r0)
            goto Lc6
        L77:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.ho.pre1.mal26"
            java.lang.String r0 = "vergecve"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NB9 r3 = X.C0NB9.LIZIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "verifyGeckoVersion fail:"
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r3, r0)
        L98:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NB9 r4 = r2.LIZ
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadWithConfigInternal, check geckoVersion failed, timestamp = "
            r3.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r3.append(r0)
            java.lang.String r0 = ", minVersion = "
            r3.append(r0)
            r3.append(r14)
            java.lang.String r0 = ", geckoVersion = "
            r3.append(r0)
            r3.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r4, r0)
            r2.LJIIIIZZ()
        Lc6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.invoke$35(kotlin.jvm.internal.ALambdaS237S0300000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        StoreV3SearchResponseExpDTO storeV3SearchResponseExpDTO = (StoreV3SearchResponseExpDTO) obj;
        if (storeV3SearchResponseExpDTO.getStatusCode() != 0) {
            ((C0NS3) aLambdaS237S0300000_14.l0).LIZIZ();
        } else {
            C598280NRv c598280NRv = SearchProductListResponseVO.Companion;
            Intrinsics.checkNotNull(storeV3SearchResponseExpDTO);
            c598280NRv.getClass();
            StoreV2ProductListResponseVO storeV2ProductListResponseVOLIZ = C598280NRv.LIZ(storeV3SearchResponseExpDTO);
            C598360NSd c598360NSd = (C598360NSd) aLambdaS237S0300000_14.l2;
            c598360NSd.getClass();
            storeV3SearchResponseExpDTO.getLogPb();
            c598360NSd.LIZLLL.setLogPb(storeV3SearchResponseExpDTO.getLogPb());
            C598360NSd c598360NSd2 = (C598360NSd) aLambdaS237S0300000_14.l2;
            C0NS3 c0ns3 = (C0NS3) aLambdaS237S0300000_14.l0;
            Function1<StoreV2ProductListResponseVO, Unit> function1 = c598360NSd2.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(storeV2ProductListResponseVOLIZ);
            }
            if (c598360NSd2.LJIIJ) {
                c0ns3.LIZ(c598360NSd2.LJIILLIIL(storeV2ProductListResponseVOLIZ.getRecommendProducts(), true));
            } else {
                ArrayList arrayList = new ArrayList();
                if (!storeV2ProductListResponseVOLIZ.getProducts().isEmpty()) {
                    arrayList.addAll(c598360NSd2.LJIILLIIL(storeV2ProductListResponseVOLIZ.getProducts(), false));
                }
                if (!storeV2ProductListResponseVOLIZ.getRecommendProducts().isEmpty()) {
                    c598360NSd2.LJIIJ = true;
                    c598360NSd2.LJIIIZ = new C10712040t(false, storeV2ProductListResponseVOLIZ.getProducts().isEmpty());
                    arrayList.addAll(c598360NSd2.LJIILLIIL(storeV2ProductListResponseVOLIZ.getRecommendProducts(), true));
                }
                c0ns3.LIZ(arrayList);
            }
            c598360NSd2.LJIIJJI.setHasMore(storeV2ProductListResponseVOLIZ.getHasMore());
            c598360NSd2.LJIIJJI.setCursor(Long.valueOf(storeV2ProductListResponseVOLIZ.getCursor()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        ECShopProductListBffResponseDTO eCShopProductListBffResponseDTO = (ECShopProductListBffResponseDTO) obj;
        if (eCShopProductListBffResponseDTO.getStatusCode() != 0) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(((ShopFeedLynxCardDataSource) aLambdaS237S0300000_14.l2).LJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadInitial onNetError, code:");
            sb.append(eCShopProductListBffResponseDTO.getStatusCode());
            sb.append(" msg: ");
            sb.append(eCShopProductListBffResponseDTO.getStatusMsg());
            eCLoggerTag.d(StringBuilderCache.release(sb));
            C0NSU c0nsu = (C0NSU) aLambdaS237S0300000_14.l0;
            ErrorDomain.NET.getCode();
            eCShopProductListBffResponseDTO.getStatusCode();
            eCShopProductListBffResponseDTO.getStatusMsg();
            c0nsu.LIZIZ();
        } else {
            ShopFeedLynxCardDataSource shopFeedLynxCardDataSource = (ShopFeedLynxCardDataSource) aLambdaS237S0300000_14.l2;
            Intrinsics.checkNotNull(eCShopProductListBffResponseDTO);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) shopFeedLynxCardDataSource.LJIILL(eCShopProductListBffResponseDTO));
            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag(((ShopFeedLynxCardDataSource) aLambdaS237S0300000_14.l2).LJI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoadInitial lynxData size: ");
            sb2.append(mutableList.size());
            eCLoggerTag2.d(StringBuilderCache.release(sb2));
            ShopFeedLynxCardDataSource shopFeedLynxCardDataSource2 = (ShopFeedLynxCardDataSource) aLambdaS237S0300000_14.l2;
            shopFeedLynxCardDataSource2.LJ.LIZLLL = eCShopProductListBffResponseDTO.getPaginationParams();
            shopFeedLynxCardDataSource2.LJ.LIZ = eCShopProductListBffResponseDTO.getHasMore();
            if (!mutableList.isEmpty()) {
                C0NSU c0nsu2 = (C0NSU) aLambdaS237S0300000_14.l0;
                c0nsu2.getClass();
                c0nsu2.LIZ.LIZ(0, mutableList);
            } else {
                ShopFeedLynxCardDataSource shopFeedLynxCardDataSource3 = (ShopFeedLynxCardDataSource) aLambdaS237S0300000_14.l2;
                if (shopFeedLynxCardDataSource3.LJ.LIZ) {
                    shopFeedLynxCardDataSource3.LJIIJ((PositionalDataSource.LoadInitialParams) aLambdaS237S0300000_14.l1, (C0NSU) aLambdaS237S0300000_14.l0);
                } else {
                    ((C0NSU) aLambdaS237S0300000_14.l0).LIZ(0, new ArrayList());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.ALambdaS237S0300000_14 r9, java.lang.Object r10) {
        /*
            com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse r10 = (com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse) r10
            com.bytedance.android.shopping.store.hybrid.entity.PreLoadShopInfo r0 = r10.getShopInfo()
            if (r0 == 0) goto Lf9
            java.lang.Integer r2 = r0.getShopType()
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.WHITE_BRAND
            int r1 = r0.getType()
            if (r2 == 0) goto Lf9
            int r0 = r2.intValue()
            if (r0 != r1) goto Lf9
            r0 = 1
        L1b:
            java.lang.String r3 = "storeParam"
            if (r0 == 0) goto L9f
            boolean r0 = X.C0NV6.LIZJ
            if (r0 == 0) goto L9f
            java.lang.Object r1 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r1 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r1
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.WHITE_BRAND
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setShopType(r0)
            java.lang.Object r2 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r2 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r2
            java.lang.Object r1 = r9.l1
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Class<X.0NYG> r0 = X.C0NYG.class
            X.0NeX r2 = X.C599930NYe.LIZ(r2, r1, r0)
            com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase r2 = (com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase) r2
        L44:
            java.lang.String r8 = "tabkit_fragment"
            r7 = 2131404954(0x7f0aa89a, float:1.843089E38)
            java.lang.String r6 = "beginTransaction(...)"
            if (r2 == 0) goto L6b
            java.lang.Object r0 = r9.l2
            com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity r0 = (com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity) r0
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r0.add(r7, r2, r8)
            r0.commitNowAllowingStateLoss()
            java.lang.Object r0 = r9.l2
            com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity r0 = (com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity) r0
            r0.a = r2
        L68:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6b:
            java.lang.Object r5 = r9.l2
            com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity r5 = (com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity) r5
            java.lang.Object r4 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r4 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r4
            java.lang.Object r2 = r9.l1
            android.net.Uri r2 = (android.net.Uri) r2
            r5.getClass()
            int r0 = X.C0NYC.r
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            X.0NYC r1 = new X.0NYC
            r1.<init>()
            android.os.Bundle r0 = X.C599920NYd.LIZ(r4, r2)
            r1.setArguments(r0)
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r0.add(r7, r1, r8)
            r0.commitNowAllowingStateLoss()
            r5.a = r1
            goto L68
        L9f:
            com.bytedance.android.shopping.store.hybrid.entity.PreLoadShopInfo r0 = r10.getShopInfo()
            if (r0 == 0) goto Lde
            java.lang.Integer r2 = r0.getShopType()
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.RED_MAN
            int r1 = r0.getType()
            if (r2 == 0) goto Lde
            int r0 = r2.intValue()
            if (r0 != r1) goto Lde
            boolean r0 = X.C0NV6.LIZ
            if (r0 == 0) goto Lde
            java.lang.Object r1 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r1 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r1
            com.bytedance.android.shopping.store.home.api.ShopType r0 = com.bytedance.android.shopping.store.home.api.ShopType.RED_MAN
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setShopType(r0)
            java.lang.Object r2 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r2 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r2
            java.lang.Object r1 = r9.l1
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Class<X.0NYF> r0 = X.C0NYF.class
            X.0NeX r2 = X.C599930NYe.LIZ(r2, r1, r0)
            com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase r2 = (com.bytedance.android.shopping.store.home.ECStoreTabKitFragmentBase) r2
            goto L44
        Lde:
            int r0 = X.C0NYC.r
            java.lang.Object r1 = r9.l0
            com.bytedance.android.shopping.store.home.api.ECStoreParam r1 = (com.bytedance.android.shopping.store.home.api.ECStoreParam) r1
            java.lang.Object r0 = r9.l1
            android.net.Uri r0 = (android.net.Uri) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            X.0NYC r2 = new X.0NYC
            r2.<init>()
            android.os.Bundle r0 = X.C599920NYd.LIZ(r1, r0)
            r2.setArguments(r0)
            goto L44
        Lf9:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.invoke$42(kotlin.jvm.internal.ALambdaS237S0300000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (((ECJump) aLambdaS237S0300000_14.l1).getShowSmallWindow()) {
            ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14((ECCustomizedElementView) aLambdaS237S0300000_14.l2, 58));
        }
        ((ECCustomizedElementView) aLambdaS237S0300000_14.l2).getClass();
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(((ECJump) aLambdaS237S0300000_14.l1).getLinkUrl());
        if (strTakeIfNotEmpty != null) {
            ECElementBlockGroup eCElementBlockGroup = (ECElementBlockGroup) aLambdaS237S0300000_14.l0;
            ECCustomizedElementView eCCustomizedElementView = (ECCustomizedElementView) aLambdaS237S0300000_14.l2;
            BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) eCCustomizedElementView), eCElementBlockGroup.getBtm());
            Context context = eCCustomizedElementView.getContext();
            String strLIZIZ = BtmUtilsKt.LIZIZ(strTakeIfNotEmpty, btmModelLIZLLL);
            TransmitHandler transmitHandler = C0OP7.LIZ;
            LoginUtil.INSTANCE.checkLogin(context, new C0OJ3(context, strLIZIZ));
        }
        TrackInfo clickTrackInfo = ((ECElementBlockGroup) aLambdaS237S0300000_14.l0).getClickTrackInfo();
        if (clickTrackInfo != null) {
            ECElementBlockGroup eCElementBlockGroup2 = (ECElementBlockGroup) aLambdaS237S0300000_14.l0;
            ECCustomizedElementView eCCustomizedElementView2 = (ECCustomizedElementView) aLambdaS237S0300000_14.l2;
            if (clickTrackInfo.getTrackName() != null) {
                C0OJU c0oju = new C0OJU(clickTrackInfo.getTrackName());
                c0oju.LJ(clickTrackInfo.getTrackParams());
                c0oju.LJIIIIZZ(eCElementBlockGroup2.getBtm(), BtmSDK.INSTANCE.getPageId(PageFinder.via((View) eCCustomizedElementView2)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        boolean z;
        C0OGL c0ogl = (C0OGL) obj;
        ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).getClass();
        if (c0ogl != null && c0ogl.statusCode == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PlaybackPromotionListDataSource playbackPromotionListDataSource = (PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2;
            playbackPromotionListDataSource.LJIIIZ = null;
            C0OGK c0ogk = playbackPromotionListDataSource.LJFF;
            ((PlaybackPromotionListRequest) c0ogk.g.getValue()).setOffset(c0ogl.LIZ());
            ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJFF.al1(false, PlaybackPromotionListDataSource.LoadState.SUCCESS);
            List<ECPromotion> promotions = c0ogl.getPromotions();
            if (promotions == null) {
                promotions = CollectionsKt__CollectionsKt.emptyList();
            }
            if (promotions.isEmpty()) {
                PlaybackPromotionListDataSource playbackPromotionListDataSource2 = (PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2;
                int i = playbackPromotionListDataSource2.LJIIJ;
                playbackPromotionListDataSource2.LJIIJ = i + 1;
                if (i > 15) {
                    playbackPromotionListDataSource2.LJIIIZ = null;
                    playbackPromotionListDataSource2.LJFF.al1(false, PlaybackPromotionListDataSource.LoadState.END);
                } else {
                    C620800OGl c620800OGl = new C620800OGl(((C620800OGl) aLambdaS237S0300000_14.l1).LIZ, playbackPromotionListDataSource2.LJII.getLimit());
                    final AbstractC620810OGm abstractC620810OGm = (AbstractC620810OGm) aLambdaS237S0300000_14.l0;
                    final C620800OGl c620800OGl2 = (C620800OGl) aLambdaS237S0300000_14.l1;
                    playbackPromotionListDataSource2.LJIILJJIL(new AbstractC620810OGm<Integer, C0OGW>() { // from class: X.0OGS
                        @Override // X.AbstractC620810OGm
                        public final void LIZ(Object obj2, List data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            abstractC620810OGm.LIZ(Integer.valueOf(c620800OGl2.LIZ.intValue() + 1), data);
                        }
                    }, c620800OGl);
                    ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJIIIZ = TuplesKt.to((C620800OGl) aLambdaS237S0300000_14.l1, (AbstractC620810OGm) aLambdaS237S0300000_14.l0);
                }
            } else {
                PlaybackPromotionListDataSource playbackPromotionListDataSource3 = (PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2;
                playbackPromotionListDataSource3.LJIIJ = 0;
                ((AbstractC620810OGm) aLambdaS237S0300000_14.l0).LIZ(Integer.valueOf(((Number) ((C620800OGl) aLambdaS237S0300000_14.l1).LIZ).intValue() + 1), playbackPromotionListDataSource3.LJIJI(c0ogl.getServerTime(), promotions));
            }
        } else {
            ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJIIIZ = TuplesKt.to((C620800OGl) aLambdaS237S0300000_14.l1, (AbstractC620810OGm) aLambdaS237S0300000_14.l0);
            ((PlaybackPromotionListDataSource) aLambdaS237S0300000_14.l2).LJFF.al1(false, PlaybackPromotionListDataSource.LoadState.ERROR);
            ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playback list ");
            sb.append(((Number) ((C620800OGl) aLambdaS237S0300000_14.l1).LIZ).intValue() + 1);
            sb.append(" response empty");
            ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        TrackInfo trackInfoLIZJ = ((C0OKM) aLambdaS237S0300000_14.l0).LIZJ();
        String str = "";
        if (trackInfoLIZJ != null) {
            C0OKN c0okn = (C0OKN) aLambdaS237S0300000_14.l1;
            if (trackInfoLIZJ.getTrackName() != null) {
                String trackName = trackInfoLIZJ.getTrackName();
                if (trackName == null) {
                    trackName = "";
                }
                AbsBaseParams absBaseParamsLJJIII = c0okn.LJJIII();
                if (absBaseParamsLJJIII == null) {
                    absBaseParamsLJJIII = BaseParams.INSTANCE;
                }
                C622230OLy c622230OLy = new C622230OLy(trackName, absBaseParamsLJJIII);
                c622230OLy.LIZLLL(trackInfoLIZJ.getTrackParams());
                c622230OLy.LJII("a1.b0715.c9204.d242353");
            }
        }
        C0OKL c0oklLJFF = ((C0OKM) aLambdaS237S0300000_14.l0).LJFF();
        if (c0oklLJFF != null) {
            ECPromotionListFooterView eCPromotionListFooterView = (ECPromotionListFooterView) aLambdaS237S0300000_14.l2;
            C0OKN c0okn2 = (C0OKN) aLambdaS237S0300000_14.l1;
            eCPromotionListFooterView.getClass();
            BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) eCPromotionListFooterView), "a1.b0715.c9204.d242353");
            if (c0oklLJFF.LIZLLL()) {
                ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(eCPromotionListFooterView, 60));
            }
            int iLIZ = c0oklLJFF.LIZ();
            if (iLIZ != 1) {
                String strLIZIZ = null;
                if (iLIZ != 2) {
                    if (iLIZ != 3) {
                        Context context = eCPromotionListFooterView.getContext();
                        String strLIZIZ2 = c0oklLJFF.LIZIZ();
                        if (strLIZIZ2 != null) {
                            strLIZIZ = BtmUtilsKt.LIZIZ(strLIZIZ2, btmModelLIZLLL);
                        }
                        TransmitHandler transmitHandler = C0OP7.LIZ;
                        LoginUtil.INSTANCE.checkLogin(context, new C0OJ3(context, strLIZIZ));
                    } else {
                        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(c0oklLJFF.LIZIZ());
                        BtmUtilsKt.LIZJ(urlBuilderV2, btmModelLIZLLL);
                        String strBuild = urlBuilderV2.build();
                        Context context2 = eCPromotionListFooterView.getContext();
                        TransmitHandler transmitHandler2 = C0OP7.LIZ;
                        LoginUtil.INSTANCE.checkLogin(context2, new C0OJ3(context2, strBuild));
                    }
                } else {
                    Context context3 = eCPromotionListFooterView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    String roomId = c0okn2.getRoomId();
                    String strLJJIIZI = c0okn2.LIZIZ().LJJIIZI();
                    String strLIZIZ3 = c0oklLJFF.LIZIZ();
                    if (strLIZIZ3 != null) {
                        strLIZIZ = BtmUtilsKt.LIZIZ(strLIZIZ3, btmModelLIZLLL);
                    }
                    C621730OKa.LIZ(context3, roomId, strLJJIIZI, strLIZIZ, c0oklLJFF.LIZJ(), null, eCPromotionListFooterView.i, null, null, 416);
                }
            } else {
                UrlBuilderV2 urlBuilderV22 = new UrlBuilderV2(c0oklLJFF.LIZIZ());
                String roomId2 = c0okn2.getRoomId();
                if (roomId2 == null) {
                    roomId2 = "";
                }
                urlBuilderV22.addOrReplaceParam("pre_room_id", roomId2);
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(urlBuilderV22.getMMap().get("entrance_info"));
                if (jSONObjectOrNull == null) {
                    jSONObjectOrNull = new JSONObject();
                }
                String strLJIILIIL = C622130OLo.LJIILIIL();
                if (strLJIILIIL != null) {
                    jSONObjectOrNull.put("request_id", strLJIILIIL);
                }
                jSONObjectOrNull.put("chnid", C622130OLo.LJFF());
                Map<String, String> mapLJJJJLL = C2344151Gig.LIZJ(c0okn2.LIZIZ(), c0okn2.getRoomId()).LJJJJLL();
                ECEventUtilsV2.LIZ.getClass();
                jSONObjectOrNull.put("live_guide_store", ECEventUtilsV2.LIZLLL(mapLJJJJLL));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                urlBuilderV22.addOrReplaceParam("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                BtmUtilsKt.LIZJ(urlBuilderV22, btmModelLIZLLL);
                String strBuild2 = urlBuilderV22.build();
                Context context4 = eCPromotionListFooterView.getContext();
                TransmitHandler transmitHandler3 = C0OP7.LIZ;
                LoginUtil.INSTANCE.checkLogin(context4, new C0OJ3(context4, strBuild2));
            }
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            int iLIZ2 = c0oklLJFF.LIZ();
            if (iLIZ2 != 1) {
                if (iLIZ2 != 2) {
                    if (iLIZ2 == 3) {
                        str = "search";
                    }
                } else {
                    str = "mall";
                }
            } else {
                str = "shop";
            }
            c2214471Bf0LIZ.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("banner_type", str)), "good_list", "bottom_banner");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS237S0300000_14 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.invoke$4(kotlin.jvm.internal.ALambdaS237S0300000_14, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS237S0300000_14 aLambdaS237S0300000_14, Object obj) throws JSONException {
        String strLIZIZ;
        final String strLIZLLL;
        String strLIZJ;
        String strLIZIZ2;
        String string;
        String strLIZLLL2;
        WindowFollowCommitDTO windowFollowCommitDTO = (WindowFollowCommitDTO) obj;
        int i = 0;
        if (windowFollowCommitDTO.getStatusCode() != 0) {
            String statusMsg = windowFollowCommitDTO.getStatusMsg();
            if (statusMsg != null && statusMsg.length() != 0) {
                UIUtils.displayToast(((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).getQContext().context(), windowFollowCommitDTO.getStatusMsg());
            } else {
                UIUtils.displayToast(((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).getQContext().context(), R.string.__res_0x7f112905);
            }
            View view = (View) aLambdaS237S0300000_14.l0;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = (View) aLambdaS237S0300000_14.l1;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = (View) aLambdaS237S0300000_14.l0;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = (View) aLambdaS237S0300000_14.l1;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            ((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).LLJJL().i.setFollowStatus(1);
            ((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).LLJZ(true);
            WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter = (WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2;
            windowHeaderFollowAboutPresenter.getClass();
            EventBusWrapper.post(new C606450Njk(windowHeaderFollowAboutPresenter.LLJJL().i.getSecAuthorId(), null, null, null));
            Intrinsics.checkNotNull(windowFollowCommitDTO);
            final C599990NYk c599990NYkLIZ = C599980NYj.LIZ(windowFollowCommitDTO);
            if (c599990NYkLIZ.LIZ != null) {
                final Context context = ((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).getQContext().context();
                final ECWindowDialogFragment eCWindowDialogFragment = (ECWindowDialogFragment) ((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).s.getValue();
                C0NY8 c0ny8 = c599990NYkLIZ.LIZ;
                if (c0ny8 != null) {
                    strLIZIZ = c0ny8.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                final JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strLIZIZ);
                C0NY8 c0ny82 = c599990NYkLIZ.LIZ;
                if (c0ny82 != null) {
                    strLIZLLL = c0ny82.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C0NZ9 c0nz9 = new C0NZ9(context, eCWindowDialogFragment, jSONObjectOrNull, strLIZLLL) { // from class: X.0NZG
                    @Override // X.C0NZF
                    public final void LIZ(JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C0NZ9, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.C0NZF
                    public final void LIZIZ(JSONObject params) {
                        String strLIZLLL3;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C0NY8 c0ny83 = c599990NYkLIZ.LIZ;
                        if (c0ny83 != null) {
                            strLIZLLL3 = c0ny83.LIZLLL();
                        } else {
                            strLIZLLL3 = null;
                        }
                        C0NZB.LIZ(strLIZLLL3);
                    }

                    @Override // X.C0NZ9, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowHeaderFollowAboutPresenter$doFollowCommit$1$1", "com_bytedance_android_window_shop_holder_presenter_WindowHeaderFollowAboutPresenter$doFollowCommit$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                C0NY8 c0ny83 = c599990NYkLIZ.LIZ;
                if (c0ny83 != null) {
                    strLIZJ = c0ny83.LIZJ();
                } else {
                    strLIZJ = null;
                }
                Pair[] pairArr = new Pair[3];
                C0NY8 c0ny84 = c599990NYkLIZ.LIZ;
                if (c0ny84 != null) {
                    strLIZIZ2 = c0ny84.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                pairArr[0] = TuplesKt.to("data", strLIZIZ2);
                WindowHeaderFollowAboutPresenter windowHeaderFollowAboutPresenter2 = (WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2;
                Pair[] pairArr2 = new Pair[16];
                pairArr2[0] = TuplesKt.to("kol_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getAuthorId());
                pairArr2[1] = TuplesKt.to("sec_kol_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getSecAuthorId());
                pairArr2[2] = TuplesKt.to("entrance_location", windowHeaderFollowAboutPresenter2.LLJJL().i.getEntranceLocation());
                pairArr2[3] = TuplesKt.to("enter_from", windowHeaderFollowAboutPresenter2.LLJJL().i.getEntranceLocation());
                if (windowHeaderFollowAboutPresenter2.LLJJL().i.getBrandTag() != null) {
                    i = 1;
                }
                pairArr2[4] = TuplesKt.to("brand_verified", Integer.valueOf(i));
                Integer followStatus = windowHeaderFollowAboutPresenter2.LLJJL().i.getFollowStatus();
                if (followStatus != null) {
                    string = followStatus.toString();
                } else {
                    string = null;
                }
                Object obj2 = "";
                if (string == null) {
                    string = "";
                }
                pairArr2[5] = TuplesKt.to("follow_status", string);
                String tempId = windowHeaderFollowAboutPresenter2.LLJJL().i.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                pairArr2[6] = TuplesKt.to("temp_id", tempId);
                String searchParams = windowHeaderFollowAboutPresenter2.LLJJL().i.getSearchParams();
                if (searchParams == null) {
                    searchParams = "";
                }
                pairArr2[7] = TuplesKt.to("search_params", searchParams);
                String storeSourcePage = windowHeaderFollowAboutPresenter2.LLJJL().i.getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                pairArr2[8] = TuplesKt.to("store_source_page", storeSourcePage);
                String storeSourceMethod = windowHeaderFollowAboutPresenter2.LLJJL().i.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                pairArr2[9] = TuplesKt.to("store_source_method", storeSourceMethod);
                String storeGroupType = windowHeaderFollowAboutPresenter2.LLJJL().i.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                pairArr2[10] = TuplesKt.to("store_group_type", storeGroupType);
                Object passThroughParam = windowHeaderFollowAboutPresenter2.LLJJL().i.getPassThroughParam("pass_through_api");
                if (passThroughParam != null) {
                    obj2 = passThroughParam;
                }
                pairArr2[11] = TuplesKt.to("pass_through_api", obj2);
                pairArr2[12] = TuplesKt.to("author_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getAuthorId());
                pairArr2[13] = TuplesKt.to("sec_author_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getSecAuthorId());
                pairArr2[14] = TuplesKt.to("store_type", "window");
                JSONObject jSONObject = new JSONObject();
                if (windowHeaderFollowAboutPresenter2.LLJJL().i.isEcShare()) {
                    jSONObject.put("is_ec_shopping", 1);
                    jSONObject.put("share_content", windowHeaderFollowAboutPresenter2.LLJJL().i.getShareContent());
                    jSONObject.put("share_object", windowHeaderFollowAboutPresenter2.LLJJL().i.getShareObject());
                }
                if (Intrinsics.areEqual(windowHeaderFollowAboutPresenter2.LLJJL().i.getShareContent(), "shop")) {
                    jSONObject.put("entrance_location", windowHeaderFollowAboutPresenter2.LLJJL().i.getEntranceLocation());
                }
                jSONObject.put("pre_product_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getPreProductId());
                jSONObject.put("pre_group_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getPreGroupId());
                jSONObject.put("pre_room_id", windowHeaderFollowAboutPresenter2.LLJJL().i.getPreRoomId());
                pairArr2[15] = TuplesKt.to("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                pairArr[1] = TuplesKt.to("metaInfo", MapsKt__MapsKt.mutableMapOf(pairArr2));
                C0NY8 c0ny85 = c599990NYkLIZ.LIZ;
                if (c0ny85 != null) {
                    strLIZLLL2 = c0ny85.LIZLLL();
                } else {
                    strLIZLLL2 = null;
                }
                pairArr[2] = TuplesKt.to("name", strLIZLLL2);
                c0nz9.LIZJ(strLIZJ, MapsKt__MapsKt.mapOf(pairArr), null);
            } else {
                UIUtils.displayToast(((WindowHeaderFollowAboutPresenter) aLambdaS237S0300000_14.l2).getQContext().context(), R.string.__res_0x7f1128e1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02af A[PHI: r8
      0x02af: PHI (r8v1 java.util.Map<java.lang.Integer, java.lang.String>) = (r8v0 java.util.Map<java.lang.Integer, java.lang.String>), (r8v3 java.util.Map<java.lang.Integer, java.lang.String>) binds: [B:71:0x0260, B:83:0x02ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v43, types: [com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager$startPreRenderTemplate$1$5] */
    /* JADX WARN: Type inference failed for: r2v45, types: [com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager$startPreRenderTemplate$1$4] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.bytedance.lynx.hybrid.param.HybridSchemaParam, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.ALambdaS237S0300000_14 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS237S0300000_14.invoke$36(kotlin.jvm.internal.ALambdaS237S0300000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(WindowTabViewModelDeprecated windowTabViewModelDeprecated, WindowTabViewModelDeprecated windowTabViewModelDeprecated2, WindowLayoutType windowLayoutType, WindowNavigationParam<String> windowNavigationParam) {
        super(1);
        this.$t = windowNavigationParam;
        this.l2 = windowTabViewModelDeprecated;
        this.l1 = windowTabViewModelDeprecated2;
        this.l0 = windowLayoutType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(FeedBackWidget feedBackWidget, FeedbackModel feedbackModel, FeedbackData feedbackData, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedBackWidget;
        this.l1 = feedbackModel;
        this.l0 = feedbackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ListItemImageAreaModule listItemImageAreaModule, PromotionCardItem promotionCardItem, ECUIPromotion eCUIPromotion, int i) {
        super(1);
        this.$t = i;
        this.l2 = listItemImageAreaModule;
        this.l1 = promotionCardItem;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(C0OXB c0oxb, C0OXB c0oxb2, Map<String, String> map, InterfaceC624370OUe interfaceC624370OUe) {
        super(1);
        this.$t = interfaceC624370OUe;
        this.l2 = c0oxb;
        this.l1 = c0oxb2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(ProductTextWithImage productTextWithImage, ProductTextWithImage.Companion.TagUIParams tagUIParams, ProductTextWithImage.Companion.TextWithIconConfig textWithIconConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = productTextWithImage;
        this.l1 = tagUIParams;
        this.l0 = textWithIconConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S0300000_14(NegFeedBackWidget negFeedBackWidget, FeedbackModel feedbackModel, FeedbackData feedbackData, int i) {
        super(1);
        this.$t = i;
        this.l2 = negFeedBackWidget;
        this.l1 = feedbackModel;
        this.l0 = feedbackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(MallHomeFragment mallHomeFragment, MallHomeFragment mallHomeFragment2, RefreshType refreshType, Function1<? super RefreshResult, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = mallHomeFragment;
        this.l1 = mallHomeFragment2;
        this.l0 = refreshType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS237S0300000_14(PlaybackPromotionListDataSource playbackPromotionListDataSource, PlaybackPromotionListDataSource playbackPromotionListDataSource2, C620800OGl<Integer> c620800OGl, AbstractC620810OGm<Integer, C0OGW> abstractC620810OGm) {
        super(1);
        this.$t = abstractC620810OGm;
        this.l2 = playbackPromotionListDataSource;
        this.l1 = playbackPromotionListDataSource2;
        this.l0 = c620800OGl;
    }
}
