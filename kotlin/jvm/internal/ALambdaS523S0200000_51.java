package kotlin.jvm.internal;

import X.AbstractC1510460pIf;
import X.C02AM;
import X.C0D2H;
import X.C0E66;
import X.C0OP7;
import X.C1002310c54;
import X.C1061100dbt;
import X.C1080140e6b;
import X.C1358710lLu;
import X.C1484230ocM;
import X.C16EO;
import X.C1919610zwa;
import X.C1E69;
import X.C1GLK;
import X.C1GMQ;
import X.C1GS9;
import X.C1GSN;
import X.C1GSR;
import X.C1GVZ;
import X.C1H2L;
import X.C1HHJ;
import X.C1HHS;
import X.C20300514Oq;
import X.C20591615b5;
import X.C21285618Bn;
import X.C2236861Ca1;
import X.C2238841CdD;
import X.C2282941EHh;
import X.C2321491FnE;
import X.C2336421GQz;
import X.C2339811Gbg;
import X.C2339961Gbv;
import X.C2340041Gc3;
import X.C2340181GcH;
import X.C2340441Gch;
import X.C2340461Gcj;
import X.C2341571GeW;
import X.C2341741Gen;
import X.C2342271Gfe;
import X.C2343671Ghu;
import X.C2344011GiS;
import X.C2344021GiT;
import X.C2344521GjH;
import X.C2345081GkB;
import X.C2345101GkD;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345511Gks;
import X.C2346981GnF;
import X.C2347031GnK;
import X.C2353931GyS;
import X.C2353951GyU;
import X.C2354061Gyf;
import X.C2354121Gyl;
import X.C2361071HNu;
import X.C2384111IEk;
import X.C287070B6w;
import X.C478100IiD;
import X.C621700OJx;
import X.C622090OLk;
import X.C857530Xdk;
import X.C861760XkZ;
import X.InterfaceC1757550vjC;
import X.InterfaceC1902420zUr;
import X.InterfaceC2341641Ged;
import X.InterfaceC2346611Gme;
import X.InterfaceC2360241HKp;
import X.InterfaceC2361011HNo;
import X.ViewOnClickListenerC2360921HNf;
import Y.AConsumerS115S0100000_28;
import android.animation.Animator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.paging.PositionalDataSource;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.model.api.ResponseExtensionKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.chain.trigger.ChainCenter;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerStreamMessage$1;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSPlayerService$createGestureViewManager$manager$1;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageHeaderData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListHintBarPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsPagingDataSource;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsResponse;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.RecordList;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.hunter.background_js.ErrorType;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xelement.video.pro.LynxVideoState;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.lynx.tasm.base.LLog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.experiment.RecommendGifPanelShowConfig;
import com.ss.android.ugc.aweme.comment.experiment.RecommendGifPanelShowConfigSettings;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingAnimationModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.bean.MixListCollectionResponse;
import com.ss.android.ugc.aweme.favorites.bean.PlayletCollectionResponse;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeRefluxController;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.CacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.AutoCollectCouponResponse;
import com.ss.android.ugc.aweme.live.model.CollectCouponResponse;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar.PopTimePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import com.ss.android.ugc.aweme.social.gif.GifScene;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagButtonClickEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ALambdaS523S0200000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(C287070B6w c287070B6w, LivePromotionListViewModel livePromotionListViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c287070B6w;
        this.l0 = livePromotionListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(C478100IiD c478100IiD, C478100IiD c478100IiD2, LinkChain<Object, ?> linkChain) {
        super(1);
        this.$t = linkChain;
        this.l0 = c478100IiD;
        this.l1 = c478100IiD2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(C1358710lLu c1358710lLu, LivePromotionListHintBarPresenter livePromotionListHintBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1358710lLu;
        this.l1 = livePromotionListHintBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(C2336421GQz c2336421GQz, IBDXBridgeContext iBDXBridgeContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2336421GQz;
        this.l0 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(C2341741Gen c2341741Gen, PagedCacheManager pagedCacheManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2341741Gen;
        this.l1 = pagedCacheManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(C2346981GnF c2346981GnF, C2346981GnF c2346981GnF2, List<C2347031GnK> list) {
        super(1);
        this.$t = list;
        this.l1 = c2346981GnF;
        this.l0 = c2346981GnF2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(C2353931GyS c2353931GyS, C2353931GyS c2353931GyS2, Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c2353931GyS;
        this.l1 = c2353931GyS2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(C1HHJ c1hhj, C1080140e6b c1080140e6b, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1hhj;
        this.l0 = c1080140e6b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(InterfaceC2360241HKp interfaceC2360241HKp, ScanSurfaceView scanSurfaceView, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC2360241HKp;
        this.l1 = scanSurfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(InterfaceC2361011HNo interfaceC2361011HNo, GifEmojiListViewModel gifEmojiListViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC2361011HNo;
        this.l1 = gifEmojiListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(Activity activity, GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = generalSearchTopicFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(Context context, ECRoomState eCRoomState, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCRoomState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(Context context, IRoomState iRoomState, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = iRoomState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(PositionalDataSource.LoadInitialCallback loadInitialCallback, PositionalDataSource.LoadInitialCallback<C20591615b5> loadInitialCallback2, AuctionOfferRecordsPagingDataSource auctionOfferRecordsPagingDataSource) {
        super(1);
        this.$t = auctionOfferRecordsPagingDataSource;
        this.l0 = loadInitialCallback;
        this.l1 = loadInitialCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(PositionalDataSource.LoadRangeCallback loadRangeCallback, PositionalDataSource.LoadRangeCallback<C20591615b5> loadRangeCallback2, AuctionOfferRecordsPagingDataSource auctionOfferRecordsPagingDataSource) {
        super(1);
        this.$t = auctionOfferRecordsPagingDataSource;
        this.l0 = loadRangeCallback;
        this.l1 = loadRangeCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(TitleSwitchHelperV2 titleSwitchHelperV2, TitleSwitchHelperV2 titleSwitchHelperV22, List<C621700OJx> list) {
        super(1);
        this.$t = list;
        this.l1 = titleSwitchHelperV2;
        this.l0 = titleSwitchHelperV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(LivePromotionListRepository livePromotionListRepository, LivePromotionListRepository livePromotionListRepository2, InterfaceC1902420zUr<C2345101GkD> interfaceC1902420zUr) {
        super(1);
        this.$t = interfaceC1902420zUr;
        this.l1 = livePromotionListRepository;
        this.l0 = livePromotionListRepository2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(ExplainCardViewModel explainCardViewModel, ExplainCardWidgetController explainCardWidgetController, int i) {
        super(1);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = explainCardWidgetController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(ExplainCardViewModel explainCardViewModel, RelatedCardWidgetController relatedCardWidgetController, int i) {
        super(1);
        this.$t = i;
        this.l0 = explainCardViewModel;
        this.l1 = relatedCardWidgetController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(LynxVideoUI lynxVideoUI, LynxVideoUI lynxVideoUI2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = lynxVideoUI;
        this.l0 = lynxVideoUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(SendAuth$Response sendAuth$Response, AuthHoldFragment authHoldFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = sendAuth$Response;
        this.l1 = authHoldFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper, ECMallColdStartResourcePreloadHelper eCMallColdStartResourcePreloadHelper2, List<ECMarketingAnimationModel> list) {
        super(1);
        this.$t = list;
        this.l1 = eCMallColdStartResourcePreloadHelper;
        this.l0 = eCMallColdStartResourcePreloadHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel, MediaMixAndNewMixState mediaMixAndNewMixState, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaMixAndNewMixListViewModel;
        this.l0 = mediaMixAndNewMixState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(LiveLocalLifeRefluxController liveLocalLifeRefluxController, LiveLocalLifeRefluxController liveLocalLifeRefluxController2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = liveLocalLifeRefluxController;
        this.l0 = liveLocalLifeRefluxController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(CacheManager cacheManager, CacheManager cacheManager2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = cacheManager;
        this.l0 = cacheManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(PagedCacheManager pagedCacheManager, PagedCacheManager pagedCacheManager2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = pagedCacheManager;
        this.l0 = pagedCacheManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(ButtonBuy buttonBuy, TicketInfo ticketInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = buttonBuy;
        this.l0 = ticketInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2, Map<?, ?> map) {
        super(1);
        this.$t = map;
        this.l1 = liveGoodsShelvesViewModel;
        this.l0 = liveGoodsShelvesViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(LandscapeFeedItem landscapeFeedItem, PopTimePresenter popTimePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = landscapeFeedItem;
        this.l1 = popTimePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(ScanSurfaceView scanSurfaceView, LifecycleOwner lifecycleOwner, int i) {
        super(1);
        this.$t = i;
        this.l1 = scanSurfaceView;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(PreviewNleImageRender.RenderHandler renderHandler, PreviewNleImageRender previewNleImageRender, int i) {
        super(1);
        this.$t = i;
        this.l0 = renderHandler;
        this.l1 = previewNleImageRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(PreviewNleImageRender previewNleImageRender, C1GVZ c1gvz, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewNleImageRender;
        this.l0 = c1gvz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(QuickGifWidget quickGifWidget, QuickGifWidget quickGifWidget2, List<? extends GifEmoji> list) {
        super(1);
        this.$t = list;
        this.l1 = quickGifWidget;
        this.l0 = quickGifWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(CharSequence charSequence, GifEmojiListViewModel gifEmojiListViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = charSequence;
        this.l1 = gifEmojiListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(List list, List<? extends GifEmoji> list2, ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf) {
        super(1);
        this.$t = viewOnClickListenerC2360921HNf;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(Function0 function0, Function0<Unit> function02, LivePromotionListPagingDataSource livePromotionListPagingDataSource) {
        super(1);
        this.$t = livePromotionListPagingDataSource;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C1GMQ c1gmq) {
        super(1);
        this.$t = c1gmq;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        IStreamMessage iStreamMessage = (IStreamMessage) obj;
        C2336421GQz c2336421GQz = (C2336421GQz) aLambdaS523S0200000_51.l1;
        Intrinsics.checkNotNull(iStreamMessage);
        String messageMethod = iStreamMessage.getMessageMethod();
        Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
        IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS523S0200000_51.l0;
        c2336421GQz.getClass();
        C2336421GQz.LIZ(iStreamMessage, messageMethod, iBDXBridgeContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onLiveFinished((Context) aLambdaS523S0200000_51.l0, (ECRoomState) aLambdaS523S0200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.LJII((Context) aLambdaS523S0200000_51.l0, (IRoomState) aLambdaS523S0200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ECMallColdStartResourcePreloadHelper) aLambdaS523S0200000_51.l1).LJII((List) aLambdaS523S0200000_51.l0, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ECMallColdStartResourcePreloadHelper) aLambdaS523S0200000_51.l1).LJIIIZ((List) aLambdaS523S0200000_51.l0, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2353951GyU it = (C2353951GyU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS324S0300000_51((Ref.ObjectRef) aLambdaS523S0200000_51.l1, (Ref.ObjectRef<AlertDialog>) aLambdaS523S0200000_51.l0, (C2344021GiT) it, (C2353951GyU) 25));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2353951GyU it = (C2353951GyU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS324S0300000_51((Ref.ObjectRef) aLambdaS523S0200000_51.l1, (Ref.ObjectRef<AlertDialog>) aLambdaS523S0200000_51.l0, (C2344011GiS) it, (C2353951GyU) 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2353951GyU it = (C2353951GyU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS324S0300000_51((Ref.ObjectRef) aLambdaS523S0200000_51.l1, (Ref.ObjectRef<AlertDialog>) aLambdaS523S0200000_51.l0, (C1GMQ) it, (C2353951GyU) 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2353951GyU it = (C2353951GyU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(MediaProcessor.LIZ, new ALambdaS324S0300000_51((Ref.ObjectRef) aLambdaS523S0200000_51.l1, (Ref.ObjectRef<AlertDialog>) aLambdaS523S0200000_51.l0, (C2344011GiS) it, (C2353951GyU) 29));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(super/*X.1H13*/.handleOnTouchEvent((MotionEvent) aLambdaS523S0200000_51.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.LJII((Context) aLambdaS523S0200000_51.l0, (IRoomState) aLambdaS523S0200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        ((Function0) aLambdaS523S0200000_51.l0).invoke();
        LivePromotionListPagingDataSource livePromotionListPagingDataSource = (LivePromotionListPagingDataSource) aLambdaS523S0200000_51.l1;
        livePromotionListPagingDataSource.LJIILL(livePromotionListPagingDataSource.LIZJ.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECUIPromotion value = ((ExplainCardViewModel) aLambdaS523S0200000_51.l0).j.getValue();
        if (value != null) {
            ((ExplainCardWidgetController) aLambdaS523S0200000_51.l1).LIZ(value.getProductId(), value.getPromotionId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECUIPromotion value = ((ExplainCardViewModel) aLambdaS523S0200000_51.l0).j.getValue();
        if (value != null) {
            ((RelatedCardWidgetController) aLambdaS523S0200000_51.l1).LIZ(value.getProductId(), value.getPromotionId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C2282941EHh c2282941EHh = ((EPVideoView) aLambdaS523S0200000_51.l1).a;
        if (bitmap != null) {
            ImageView imageView = c2282941EHh.c;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontCoverImageView");
                imageView = null;
            }
            imageView.setImageBitmap(bitmap);
            ImageView imageView3 = c2282941EHh.c;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontCoverImageView");
            } else {
                imageView2 = imageView3;
            }
            imageView2.setVisibility(0);
        } else {
            c2282941EHh.getClass();
        }
        ((Runnable) aLambdaS523S0200000_51.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2354121Gyl it = (C2354121Gyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediaProcessor.LIZIZ(it, (C2353931GyS) aLambdaS523S0200000_51.l0);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene save_to_album saveStoryPicToAlbum pictureProcessResult: ");
        sb.append(it);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((Function1) aLambdaS523S0200000_51.l1).invoke(new Pair(it, C2354061Gyf.LIZ(it, (C2353931GyS) aLambdaS523S0200000_51.l0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        C2341741Gen c2341741Gen = (C2341741Gen) obj;
        if (c2341741Gen != null && (liveGoodsShelvesResponse = c2341741Gen.e) != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
            ((GoodsShelvesRepository) aLambdaS523S0200000_51.l1).LIZIZ.I.setValue(c2341741Gen);
            liveGoodsShelvesResponse.setDataType(2);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(((GoodsShelvesRepository) aLambdaS523S0200000_51.l1).LIZ);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeViewModelLIZ.A = liveGoodsShelvesResponse.getPerfLog();
            }
            InterfaceC2341641Ged interfaceC2341641Ged = (InterfaceC2341641Ged) aLambdaS523S0200000_51.l0;
            if (interfaceC2341641Ged != null) {
                interfaceC2341641Ged.LIZ(c2341741Gen);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((InterfaceC2360241HKp) aLambdaS523S0200000_51.l0) == null) {
            final ScanSurfaceView scanSurfaceView = (ScanSurfaceView) aLambdaS523S0200000_51.l1;
            execute.asyncServiceWithOutPanel("ScanFragment", new SimpleServiceLoadCallback() { // from class: X.1HL3
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    scanSurfaceView.LIZ(null);
                }
            });
        } else {
            Context context = ((ScanSurfaceView) aLambdaS523S0200000_51.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final ScanSurfaceView scanSurfaceView2 = (ScanSurfaceView) aLambdaS523S0200000_51.l1;
            final InterfaceC2360241HKp interfaceC2360241HKp = (InterfaceC2360241HKp) aLambdaS523S0200000_51.l0;
            execute.asyncService(context, "ScanFragment", new SimpleServiceLoadCallback() { // from class: X.1HL1
                @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    super.onFailed();
                    Function0<Unit> function0 = scanSurfaceView2.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    super.onOK();
                    Function0<Unit> function0 = scanSurfaceView2.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    scanSurfaceView2.LIZ(interfaceC2360241HKp);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PreviewNleImageRender previewNleImageRender = (PreviewNleImageRender) aLambdaS523S0200000_51.l1;
        String str = ((C1GVZ) aLambdaS523S0200000_51.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyTemplate fail result=");
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        Iterator<C1H2L> it = previewNleImageRender.r.iterator();
        while (it.hasNext()) {
            it.next().LIZ(1002, str, strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((PreviewNleImageRender.RenderHandler) aLambdaS523S0200000_51.l0).w = null;
        PreviewNleImageRender previewNleImageRender = (PreviewNleImageRender) aLambdaS523S0200000_51.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRedrawCallback error ");
        sb.append(iIntValue);
        previewNleImageRender.LJJ(1000, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC2361011HNo interfaceC2361011HNo = (InterfaceC2361011HNo) aLambdaS523S0200000_51.l0;
        if (interfaceC2361011HNo != null && !Intrinsics.areEqual(interfaceC2361011HNo, it.getRequestProxy())) {
            ((GifEmojiListViewModel) aLambdaS523S0200000_51.l1).setState(new ALambdaS935S0100000_51((InterfaceC2361011HNo) aLambdaS523S0200000_51.l0, 267));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((List) aLambdaS523S0200000_51.l0).isEmpty()) {
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = (ViewOnClickListenerC2360921HNf) aLambdaS523S0200000_51.l1;
            viewOnClickListenerC2360921HNf.LJIIIIZZ().showEmpty();
            viewOnClickListenerC2360921HNf.LJIIIZ().al1();
        } else {
            ((ViewOnClickListenerC2360921HNf) aLambdaS523S0200000_51.l1).LJIIIIZZ().reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        C2345421Gkj c2345421Gkj;
        LivePromotionPageHeaderData livePromotionPageHeaderData;
        C2345101GkD c2345101GkD = (C2345101GkD) obj;
        if (c2345101GkD != null && c2345101GkD.statusCode == 0) {
            PromotionListController promotionListControllerLJIJJ = ((LivePromotionListRepository) aLambdaS523S0200000_51.l1).LJIJJ();
            if (promotionListControllerLJIJJ != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIJJ.LJJJI()) != null && (c2345421Gkj = livePromotionListCacheCenterLJJJI.LJ) != null && (livePromotionPageHeaderData = c2345421Gkj.LJIIJJI) != null) {
                livePromotionPageHeaderData.setListBanner(c2345101GkD);
            }
            InterfaceC1902420zUr interfaceC1902420zUr = (InterfaceC1902420zUr) aLambdaS523S0200000_51.l0;
            if (interfaceC1902420zUr != null) {
                interfaceC1902420zUr.onSuccess(c2345101GkD);
            }
        } else {
            InterfaceC1902420zUr interfaceC1902420zUr2 = (InterfaceC1902420zUr) aLambdaS523S0200000_51.l0;
            if (interfaceC1902420zUr2 != null) {
                interfaceC1902420zUr2.onError(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        List<InterfaceC1757550vjC> list;
        List<? extends InterfaceC1757550vjC> listFilterNotNull;
        C0E66 c0e66 = (C0E66) obj;
        ChainCenter chainCenter = (ChainCenter) ((ALambdaS324S0300000_51) aLambdaS523S0200000_51.l1).l2;
        EventContext eventContext = (EventContext) aLambdaS523S0200000_51.l0;
        chainCenter.getClass();
        if (c0e66.LIZIZ) {
            YaTaLog.INSTANCE.d("ChainCenter", new ALambdaS870S0100000_39(eventContext, 20));
        } else {
            Map<String, List<InterfaceC1757550vjC>> mapLJ = eventContext.LJIIIIZZ.LJ();
            if (mapLJ != null && (list = mapLJ.get(c0e66.LIZ.getKey())) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null && !listFilterNotNull.isEmpty()) {
                chainCenter.LIZIZ(new C1GLK(eventContext.LJIIIZ.LIZLLL, eventContext), listFilterNotNull);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2345451Gkm c2345451Gkm = (C2345451Gkm) obj;
        if (c2345451Gkm != null && c2345451Gkm.statusCode == 0) {
            C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(c2345451Gkm);
            LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI = ((PromotionListController) aLambdaS523S0200000_51.l1).LJJJI();
            if (livePromotionListCacheCenterLJJJI != null) {
                C2345431Gkk c2345431Gkk = (C2345431Gkk) aLambdaS523S0200000_51.l0;
                TransmitHandler transmitHandler = C0OP7.LIZ;
                livePromotionListCacheCenterLJJJI.LJIIZILJ(c2345431Gkk, c2345421GkjLIZIZ, SystemClock.elapsedRealtime());
                C2345511Gks.LIZ(c2345431Gkk.LIZJ, c2345431Gkk.LJ, Action.SHOP_LIST_DATA_FROM, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_from", ProfileManager.VERSION)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.paging.PositionalDataSource$LoadInitialCallback] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        ?? EmptyList;
        AuctionOfferRecordsResponse auctionOfferRecordsResponse = (AuctionOfferRecordsResponse) obj;
        Intrinsics.checkNotNull(auctionOfferRecordsResponse);
        if (ResponseExtensionKt.isResponseSuccess(auctionOfferRecordsResponse)) {
            ?? r3 = (PositionalDataSource.LoadInitialCallback) aLambdaS523S0200000_51.l0;
            List<RecordList> records = auctionOfferRecordsResponse.getRecords();
            if (records != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(records, 10));
                Iterator it = records.iterator();
                while (it.hasNext()) {
                    EmptyList.add(C2384111IEk.LIZIZ((RecordList) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            r3.LIZ(0, EmptyList);
            ((AuctionOfferRecordsPagingDataSource) aLambdaS523S0200000_51.l1).LJI.postValue(LoadingStatus.SUCCESS);
        } else {
            ((AuctionOfferRecordsPagingDataSource) aLambdaS523S0200000_51.l1).LJI.postValue(LoadingStatus.ERROR);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        ?? EmptyList;
        AuctionOfferRecordsResponse auctionOfferRecordsResponse = (AuctionOfferRecordsResponse) obj;
        Intrinsics.checkNotNull(auctionOfferRecordsResponse);
        if (ResponseExtensionKt.isResponseSuccess(auctionOfferRecordsResponse)) {
            List<RecordList> records = auctionOfferRecordsResponse.getRecords();
            if (records != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(records, 10));
                Iterator it = records.iterator();
                while (it.hasNext()) {
                    EmptyList.add(C2384111IEk.LIZIZ((RecordList) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((PositionalDataSource.LoadRangeCallback) aLambdaS523S0200000_51.l0).LIZ(EmptyList);
            if (EmptyList != 0 && !EmptyList.isEmpty()) {
                ((AuctionOfferRecordsPagingDataSource) aLambdaS523S0200000_51.l1).LJFF.postValue(PagingLoadingStatus.SUCCESS);
            } else {
                ((AuctionOfferRecordsPagingDataSource) aLambdaS523S0200000_51.l1).LJFF.postValue(PagingLoadingStatus.END);
            }
        } else {
            ((AuctionOfferRecordsPagingDataSource) aLambdaS523S0200000_51.l1).LJFF.postValue(PagingLoadingStatus.ERROR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Flow data = (Flow) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        PuppetValue puppetValue = new PuppetValue(data, false);
        C478100IiD c478100IiD = (C478100IiD) aLambdaS523S0200000_51.l0;
        LinkChain linkChain = (LinkChain) aLambdaS523S0200000_51.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CN_LOCK lock:");
        sb.append(c478100IiD.LIZ.hashCode());
        sb.append(" limit:");
        sb.append(c478100IiD.LIZIZ);
        sb.append(" trace:");
        sb.append(linkChain.LJ);
        String name = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(name, "name");
        puppetValue.LJIIJJI = name;
        puppetValue.LIZJ(linkChain);
        data.LJIIZILJ = null;
        return puppetValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String jsCode = (String) obj;
        Intrinsics.checkNotNullParameter(jsCode, "jsCode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C1GSR c1gsr = ((C1GSN) aLambdaS523S0200000_51.l1).f4894m;
        ALambdaS186S1100000_10 aLambdaS186S1100000_10 = new ALambdaS186S1100000_10(booleanRef, jsCode, 2);
        c1gsr.getClass();
        long jNanoTime = System.nanoTime();
        aLambdaS186S1100000_10.invoke();
        long j = 1000;
        c1gsr.LIZJ.LJIIIIZZ(((System.nanoTime() - jNanoTime) / j) / 1000.0d);
        if (booleanRef.element) {
            C1GSN c1gsn = (C1GSN) aLambdaS523S0200000_51.l1;
            C1GSR c1gsr2 = c1gsn.f4894m;
            ALambdaS175S1200000_51 aLambdaS175S1200000_51 = new ALambdaS175S1200000_51(c1gsn, (C1GSN) aLambdaS523S0200000_51.l0, (Ref.ObjectRef<String>) jsCode, (String) 3);
            c1gsr2.getClass();
            long jNanoTime2 = System.nanoTime();
            aLambdaS175S1200000_51.invoke();
            c1gsr2.LIZJ.LIZ(((System.nanoTime() - jNanoTime2) / j) / 1000.0d);
        } else {
            ((C1GSN) aLambdaS523S0200000_51.l1).LIZ(ErrorType.JS_VERIFY_ERROR, "验签失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((LynxVideoUI) aLambdaS523S0200000_51.l1).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convert url to: ");
        sb.append(it);
        LLog.i(str, StringBuilderCache.release(sb));
        PlayEntity videoEntity = ((LynxVideoUI) aLambdaS523S0200000_51.l1).getVideoEntity();
        if (videoEntity != null) {
            String directUrlUseDataLoader = videoEntity.getDirectUrlUseDataLoader();
            if (directUrlUseDataLoader != null && !StringsKt__StringsKt.isBlank(directUrlUseDataLoader)) {
                videoEntity.setDirectUrlUseDataLoader(it);
            } else {
                String videoUrl = videoEntity.getVideoUrl();
                if (videoUrl != null && !StringsKt__StringsKt.isBlank(videoUrl)) {
                    videoEntity.setVideoUrl(it);
                }
            }
        }
        LynxVideoUI lynxVideoUI = (LynxVideoUI) aLambdaS523S0200000_51.l1;
        lynxVideoUI.mState = LynxVideoState.READY;
        lynxVideoUI.sendEvent("ready", new HashMap());
        Function0 function0 = (Function0) aLambdaS523S0200000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int iHashCode;
        MessageStreamManager it = (MessageStreamManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2336421GQz) aLambdaS523S0200000_51.l1).h.add(((Ref.ObjectRef) aLambdaS523S0200000_51.l0).element);
        String str = ((C2336421GQz) aLambdaS523S0200000_51.l1).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerMessage! key: ");
        sb.append((String) ((Ref.ObjectRef) aLambdaS523S0200000_51.l0).element);
        sb.append(", StreamMessageManager:");
        sb.append(it.hashCode());
        sb.append(" listener：");
        LiveRegisterMessageMethod$registerStreamMessage$1 liveRegisterMessageMethod$registerStreamMessage$1 = ((C2336421GQz) aLambdaS523S0200000_51.l1).g;
        if (liveRegisterMessageMethod$registerStreamMessage$1 != null) {
            iHashCode = liveRegisterMessageMethod$registerStreamMessage$1.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.i(str, StringBuilderCache.release(sb));
        it.addMessageListener((String) ((Ref.ObjectRef) aLambdaS523S0200000_51.l0).element, ((C2336421GQz) aLambdaS523S0200000_51.l1).g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        boolean z;
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<Object> listDl1 = ((MediaMixAndNewMixListViewModel) aLambdaS523S0200000_51.l1).dl1(fmap.LJJLIIIJLJLI());
        if (fmap.getHasMore() == 1) {
            z = true;
        } else {
            z = false;
        }
        return TuplesKt.to(listDl1, new C2361071HNu(fmap.getCursor(), ((C2361071HNu) ((MediaMixAndNewMixState) aLambdaS523S0200000_51.l0).getListState().getPayload()).LIZLLL, z, ((C2361071HNu) ((MediaMixAndNewMixState) aLambdaS523S0200000_51.l0).getListState().getPayload()).LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        boolean z;
        PlayletCollectionResponse fmap = (PlayletCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<Object> listDl1 = ((MediaMixAndNewMixListViewModel) aLambdaS523S0200000_51.l1).dl1(fmap.LJJLIIIJLJLI());
        boolean z2 = ((C2361071HNu) ((MediaMixAndNewMixState) aLambdaS523S0200000_51.l0).getListState().getPayload()).LIZ;
        long j = ((C2361071HNu) ((MediaMixAndNewMixState) aLambdaS523S0200000_51.l0).getListState().getPayload()).LIZIZ;
        if (fmap.getHasMore() == 1) {
            z = true;
        } else {
            z = false;
        }
        return TuplesKt.to(listDl1, new C2361071HNu(j, fmap.getCursor(), z2, z));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        String url;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) throwable;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            url = cronetIOException.url;
            Intrinsics.checkNotNullExpressionValue(url, "url");
        } else {
            cronetInternalErrorCode = -1;
            url = "/data/life/live/agg/card/detail/";
        }
        if (throwable instanceof NullPointerException) {
            cronetInternalErrorCode = -2;
        }
        if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
            C2340181GcH c2340181GcH = C2340181GcH.LIZ;
            if (!c2340181GcH.LIZJ()) {
                if (cronetInternalErrorCode >= 500 && !c2340181GcH.LIZJ()) {
                    c2340181GcH.LIZ();
                }
                ((Map) aLambdaS523S0200000_51.l0).put("from", ProfileManager.VERSION);
                C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, true);
                return Boolean.TRUE;
            }
        }
        C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, false);
        ((CacheManager) aLambdaS523S0200000_51.l1).LJIIIIZZ = false;
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        String url;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) throwable;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            url = cronetIOException.url;
            Intrinsics.checkNotNullExpressionValue(url, "url");
        } else {
            cronetInternalErrorCode = -1;
            url = "/data/life/live/agg/card/detail/";
        }
        if (throwable instanceof NullPointerException) {
            cronetInternalErrorCode = -2;
        }
        if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
            C2340181GcH c2340181GcH = C2340181GcH.LIZ;
            if (!c2340181GcH.LIZJ()) {
                if (cronetInternalErrorCode >= 500 && !c2340181GcH.LIZJ()) {
                    c2340181GcH.LIZ();
                }
                ((Map) aLambdaS523S0200000_51.l0).put("from", ProfileManager.VERSION);
                C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, true);
                return Boolean.TRUE;
            }
        }
        C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, false);
        ((PagedCacheManager) aLambdaS523S0200000_51.l1).LJIIL = false;
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        List<Map<String, Object>> list = (List) obj;
        if (list != null && (!list.isEmpty())) {
            C2341741Gen c2341741Gen = (C2341741Gen) aLambdaS523S0200000_51.l0;
            c2341741Gen.getClass();
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c2341741Gen.i = list;
            ((C2341741Gen) aLambdaS523S0200000_51.l0).LJIIIIZZ();
            PagedCacheManager pagedCacheManager = (PagedCacheManager) aLambdaS523S0200000_51.l1;
            pagedCacheManager.LJIIZILJ = new C2341571GeW((C2341741Gen) aLambdaS523S0200000_51.l0, 0, C1919610zwa.LIZ().LIZIZ(), -1);
            pagedCacheManager.LJIIIIZZ = SystemClock.elapsedRealtime();
            PagedCacheManager pagedCacheManager2 = (PagedCacheManager) aLambdaS523S0200000_51.l1;
            pagedCacheManager2.LIZJ = true;
            C2321491FnE c2321491FnE = pagedCacheManager2.LIZLLL;
            if (c2321491FnE != null) {
                Object syncJsbMethod = pagedCacheManager2.LJIJ.getValue();
                Intrinsics.checkNotNullParameter(syncJsbMethod, "syncJsbMethod");
                List<AbstractC1510460pIf> list2 = c2321491FnE.l;
                if (list2 != null) {
                    list2.remove(syncJsbMethod);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String str;
        String string;
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context context = ((ButtonBuy) aLambdaS523S0200000_51.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        toastUtils.showToast(context, C2340461Gcj.LIZIZ(R.string.__res_0x7f115274), 1);
        ((ButtonBuy) aLambdaS523S0200000_51.l1).LJJ(false);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ButtonBuy) aLambdaS523S0200000_51.l1).j;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aLambdaS523S0200000_51.l0;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340041Gc3.LIZIZ(str, "project_card", "button", "3002", "fail", "error", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2346981GnF c2346981GnF = (C2346981GnF) aLambdaS523S0200000_51.l1;
        c2346981GnF.LIZ((C2347031GnK) ((List) aLambdaS523S0200000_51.l0).get(c2346981GnF.LJII));
        AnimatorUtilsKt.doOnEnd(((C2346981GnF) aLambdaS523S0200000_51.l1).LIZ.animate().alpha(1.0f).setDuration(300L), new ALambdaS935S0100000_51((C2346981GnF) aLambdaS523S0200000_51.l1, 53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String aid;
        Integer num = (Integer) obj;
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = ((LandscapeFeedItem) aLambdaS523S0200000_51.l0).getAweme();
        DuxTextView duxTextView = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid) && !Intrinsics.areEqual(((PopTimePresenter) aLambdaS523S0200000_51.l1).LLJLLL().i.getValue(), Boolean.TRUE)) {
            PopTimePresenter popTimePresenter = (PopTimePresenter) aLambdaS523S0200000_51.l1;
            DuxTextView duxTextView2 = popTimePresenter.g;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeCurrent");
            } else {
                duxTextView = duxTextView2;
            }
            Intrinsics.checkNotNull(num);
            popTimePresenter.LLJZIJLIL(duxTextView, num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        SendAuth$Response it = (SendAuth$Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((SendAuth$Response) aLambdaS523S0200000_51.l0).isSuccess()) {
            IAuthHalfResponseListener iAuthHalfResponseListener = ((AuthHoldFragment) aLambdaS523S0200000_51.l1).e;
            if (iAuthHalfResponseListener != null) {
                iAuthHalfResponseListener.onSuccess((SendAuth$Response) aLambdaS523S0200000_51.l0, "0");
            }
        } else if (((SendAuth$Response) aLambdaS523S0200000_51.l0).isCancel()) {
            IAuthHalfResponseListener iAuthHalfResponseListener2 = ((AuthHoldFragment) aLambdaS523S0200000_51.l1).e;
            if (iAuthHalfResponseListener2 != null) {
                iAuthHalfResponseListener2.onCancel((SendAuth$Response) aLambdaS523S0200000_51.l0, "0");
            }
        } else {
            IAuthHalfResponseListener iAuthHalfResponseListener3 = ((AuthHoldFragment) aLambdaS523S0200000_51.l1).e;
            if (iAuthHalfResponseListener3 != null) {
                iAuthHalfResponseListener3.onError((SendAuth$Response) aLambdaS523S0200000_51.l0, "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Fragment fragment;
        Boolean bool = (Boolean) obj;
        ((ScanSurfaceView) aLambdaS523S0200000_51.l1).f11939m.LIZ("ScanSurfaceView, setAutoOpenCameraBySurfaceDisable");
        IQRCodeScanner iQRCodeScanner = ((ScanSurfaceView) aLambdaS523S0200000_51.l1).b;
        if (iQRCodeScanner != null) {
            Intrinsics.checkNotNull(bool);
            iQRCodeScanner.setAutoOpenCameraBySurfaceDisable(bool.booleanValue());
        }
        if (!((ScanSurfaceView) aLambdaS523S0200000_51.l1).getMIsActivityPaused()) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS523S0200000_51.l0;
            if (!(lifecycleOwner instanceof Fragment) || (fragment = (Fragment) lifecycleOwner) == null || !fragment.isHidden()) {
                if (bool.booleanValue()) {
                    ((ScanSurfaceView) aLambdaS523S0200000_51.l1).closeCamera();
                } else {
                    ((ScanSurfaceView) aLambdaS523S0200000_51.l1).LJI();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual((CharSequence) aLambdaS523S0200000_51.l0, it.getKeyword())) {
            ((GifEmojiListViewModel) aLambdaS523S0200000_51.l1).setState(new ALambdaS935S0100000_51((CharSequence) aLambdaS523S0200000_51.l0, 266));
            GifEmojiListViewModel gifEmojiListViewModel = (GifEmojiListViewModel) aLambdaS523S0200000_51.l1;
            Disposable disposable = gifEmojiListViewModel.d;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            gifEmojiListViewModel.d = ((Observable) gifEmojiListViewModel.b.getValue()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS935S0100000_51(gifEmojiListViewModel, 265), 92));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleSwitchHelperV2 titleSwitchHelperV2 = (TitleSwitchHelperV2) aLambdaS523S0200000_51.l1;
        titleSwitchHelperV2.LIZIZ((C621700OJx) ((List) aLambdaS523S0200000_51.l0).get(titleSwitchHelperV2.LJI), ((TitleSwitchHelperV2) aLambdaS523S0200000_51.l1).LIZIZ.LIZJ());
        AnimatorUtilsKt.doOnEnd(((TitleSwitchHelperV2) aLambdaS523S0200000_51.l1).LIZ.animate().alpha(1.0f).setDuration(300L), new ALambdaS935S0100000_51((TitleSwitchHelperV2) aLambdaS523S0200000_51.l1, 54));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1HHJ c1hhj = (C1HHJ) aLambdaS523S0200000_51.l1;
        C1080140e6b event = (C1080140e6b) aLambdaS523S0200000_51.l0;
        c1hhj.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1080140e6b) {
            c1hhj.LIZJ(event, "button_entrance_click");
            Lazy lazy = BottomActionTracker.LIZ;
            BottomActionTracker.LIZIZ("social_btn", event.LIZ, event.LIZJ, null, null, null, false, false, null);
        } else if (event instanceof C1HHS) {
            c1hhj.LIZIZ((C1HHS) event, "button_entrance_click");
            BottomActionTracker.LIZIZ("social_btn", null, null, null, null, null, false, false, null);
        }
        ((C1HHJ) aLambdaS523S0200000_51.l1).LJFF.LIZJ((C1080140e6b) aLambdaS523S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2344521GjH it = (C2344521GjH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((C1358710lLu) aLambdaS523S0200000_51.l0).LIZIZ() && ((C1358710lLu) aLambdaS523S0200000_51.l0).LIZ() == 2) {
            ECPromotionListHintBannerView eCPromotionListHintBannerView = null;
            if (!it.LIZ.isAllTab()) {
                ECPromotionListHintBannerView eCPromotionListHintBannerView2 = ((LivePromotionListHintBarPresenter) aLambdaS523S0200000_51.l1).e;
                if (eCPromotionListHintBannerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                } else {
                    eCPromotionListHintBannerView = eCPromotionListHintBannerView2;
                }
                eCPromotionListHintBannerView.LIZLLL();
            } else {
                ECPromotionListHintBannerView eCPromotionListHintBannerView3 = ((LivePromotionListHintBarPresenter) aLambdaS523S0200000_51.l1).e;
                if (eCPromotionListHintBannerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                } else {
                    eCPromotionListHintBannerView = eCPromotionListHintBannerView3;
                }
                JSONObject entranceInfo = ((LivePromotionListHintBarPresenter) aLambdaS523S0200000_51.l1).LLJJL().A;
                C622090OLk c622090OLkHl1 = ((LivePromotionListHintBarPresenter) aLambdaS523S0200000_51.l1).LLJJL().hl1();
                eCPromotionListHintBannerView.getClass();
                Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
                C2345081GkB c2345081GkB = eCPromotionListHintBannerView.b;
                if (c2345081GkB != null) {
                    eCPromotionListHintBannerView.LIZIZ(c2345081GkB, entranceInfo, true, true, 0, c622090OLkHl1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        Throwable th = (Throwable) obj;
        CacheManager cacheManager = (CacheManager) aLambdaS523S0200000_51.l1;
        cacheManager.LJIIIIZZ = false;
        String str = "0";
        String str2 = "";
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            CacheManager cacheManager2 = (CacheManager) aLambdaS523S0200000_51.l1;
            String message = cronetIOException.getMessage();
            if (message != null) {
                str2 = message;
            }
            C1GS9 c1gs9 = new C1GS9();
            String str3 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str3 != null) {
                str = str3;
            }
            cacheManager2.LJIILIIL(cronetInternalErrorCode, str2, c1gs9, str);
        } else if (th instanceof LiveLocalLifeApiException) {
            LiveLocalLifeApiException liveLocalLifeApiException = (LiveLocalLifeApiException) th;
            int statusCode = liveLocalLifeApiException.getStatusCode();
            String statusMsg = liveLocalLifeApiException.getStatusMsg();
            if (statusMsg != null) {
                str2 = statusMsg;
            }
            C1GS9 c1gs92 = new C1GS9();
            String str4 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str4 != null) {
                str = str4;
            }
            cacheManager.LJIILIIL(statusCode, str2, c1gs92, str);
        } else if (th instanceof NullPointerException) {
            String message2 = th.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            C1GS9 c1gs93 = new C1GS9();
            String str5 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str5 != null) {
                str = str5;
            }
            cacheManager.LJIILIIL(-2, str2, c1gs93, str);
        } else {
            String message3 = th.getMessage();
            if (message3 != null) {
                str2 = message3;
            }
            C1GS9 c1gs94 = new C1GS9();
            String str6 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str6 != null) {
                str = str6;
            }
            cacheManager.LJIILIIL(-10001, str2, c1gs94, str);
        }
        C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_api_fail"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        Throwable th = (Throwable) obj;
        PagedCacheManager pagedCacheManager = (PagedCacheManager) aLambdaS523S0200000_51.l1;
        pagedCacheManager.LJIIL = false;
        String str = "0";
        String str2 = "";
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            PagedCacheManager pagedCacheManager2 = (PagedCacheManager) aLambdaS523S0200000_51.l1;
            String message = cronetIOException.getMessage();
            if (message != null) {
                str2 = message;
            }
            C1GS9 c1gs9 = new C1GS9();
            String str3 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str3 != null) {
                str = str3;
            }
            pagedCacheManager2.LJIILIIL(cronetInternalErrorCode, str2, c1gs9, str);
        } else if (th instanceof LiveLocalLifeApiException) {
            LiveLocalLifeApiException liveLocalLifeApiException = (LiveLocalLifeApiException) th;
            int statusCode = liveLocalLifeApiException.getStatusCode();
            String statusMsg = liveLocalLifeApiException.getStatusMsg();
            if (statusMsg != null) {
                str2 = statusMsg;
            }
            C1GS9 c1gs92 = new C1GS9();
            String str4 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str4 != null) {
                str = str4;
            }
            pagedCacheManager.LJIILIIL(statusCode, str2, c1gs92, str);
        } else if (th instanceof NullPointerException) {
            String message2 = th.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            C1GS9 c1gs93 = new C1GS9();
            String str5 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str5 != null) {
                str = str5;
            }
            pagedCacheManager.LJIILIIL(-2, str2, c1gs93, str);
        } else {
            String message3 = th.getMessage();
            if (message3 != null) {
                str2 = message3;
            }
            C1GS9 c1gs94 = new C1GS9();
            String str6 = (String) ((Map) aLambdaS523S0200000_51.l0).get("from");
            if (str6 != null) {
                str = str6;
            }
            pagedCacheManager.LJIILIIL(-10001, str2, c1gs94, str);
        }
        C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_api_fail"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String statusMsg;
        String strLIZIZ;
        String str;
        String str2;
        String string;
        Integer statusCode;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            statusMsg = autoCollectCouponResponse.getStatusMsg();
        } else {
            statusMsg = null;
        }
        if (autoCollectCouponResponse != null && (statusCode = autoCollectCouponResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
            ((ButtonBuy) aLambdaS523S0200000_51.l1).LJJ(true);
            str = "success";
        } else {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context context = ((ButtonBuy) aLambdaS523S0200000_51.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getStatusMsg()) == null) {
                strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115274);
            }
            toastUtils.showToast(context, strLIZIZ, 1);
            ((ButtonBuy) aLambdaS523S0200000_51.l1).LJJ(false);
            str = "fail";
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ButtonBuy) aLambdaS523S0200000_51.l1).j;
        if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aLambdaS523S0200000_51.l0;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340041Gc3.LIZIZ(str2, "project_card", "button", "3002", str, statusMsg, linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) throws JSONException {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2339811Gbg c2339811Gbg;
        CollectCouponResponse collectCouponResponse = (CollectCouponResponse) obj;
        if (collectCouponResponse != null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS523S0200000_51.l1;
            Map map = (Map) aLambdaS523S0200000_51.l0;
            liveGoodsShelvesViewModel.getClass();
            if (collectCouponResponse.getLynxData() != null) {
                liveGoodsShelvesViewModel.k.postValue(collectCouponResponse.getLynxData());
            }
            if ((collectCouponResponse.getLynxData() != null || Intrinsics.areEqual(collectCouponResponse.getNoMoreRequest(), Boolean.TRUE)) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveGoodsShelvesViewModel.a)) != null && (c2339811Gbg = liveLocalLifeViewModelLIZ.g) != null && map != null) {
                HashSet<String> hashSet = c2339811Gbg.LIZJ;
                if (hashSet != 0) {
                    Object obj2 = map.get("coupon_id");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    hashSet.add(obj2);
                }
                ArrayList<Object> arrayList = c2339811Gbg.LIZIZ;
                if (arrayList != null) {
                    arrayList.add(map);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", "native");
                jSONObject.put("coupon_collected_list", new ArrayList().add(map));
                EventCenter.enqueueEvent(new Event("POI_LIVE_ENTRY_COUPON_CHANGE_NOTIFICATION", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        C2339811Gbg c2339811Gbg;
        Object obj2;
        Set<String> set;
        Map map;
        Map map2 = (Map) obj;
        if (map2 != null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS523S0200000_51.l1;
            Map map3 = (Map) aLambdaS523S0200000_51.l0;
            liveGoodsShelvesViewModel.getClass();
            Object obj3 = map2.get("lynxData");
            if ((obj3 instanceof HashMap) && obj3 != null) {
                liveGoodsShelvesViewModel.k.postValue(obj3);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveGoodsShelvesViewModel.a);
                if (liveLocalLifeViewModelLIZ != null && (c2339811Gbg = liveLocalLifeViewModelLIZ.g) != null && map3 != null) {
                    Object obj4 = map3.get("collect_base_info");
                    if ((obj4 instanceof Map) && (map = (Map) obj4) != null) {
                        obj2 = map.get("coupon_id");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof String) && obj2 != null && (set = c2339811Gbg.LJI) != null && ((HashSet) set).add(obj2)) {
                        Set<String> set2 = c2339811Gbg.LJI;
                        if (set2 != null) {
                            ((HashSet) set2).add(obj2);
                        }
                        List<Object> list = c2339811Gbg.LJFF;
                        if (list != null) {
                            ((ArrayList) list).add(map3);
                        }
                        HashMap map4 = new HashMap();
                        map4.put("from", "native");
                        map4.put("coupon_collected_list", GsonProtectorUtils.toJson(GsonUtil.getGson(), CollectionsKt__CollectionsKt.arrayListOf(map3)));
                        MsgCenter.a.LJFF(new C2236861Ca1("short_touch_coupon_center_invalid_list", map4, null, 4));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        boolean z;
        int inputSearchExitTimes;
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((QuickGifWidget) aLambdaS523S0200000_51.l1).d.invoke().booleanValue() && !CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        int inputSearchMaxClickTimesBeforeExit = 3;
        if (!((List) aLambdaS523S0200000_51.l0).isEmpty() && !z) {
            final QuickGifWidget quickGifWidget = (QuickGifWidget) aLambdaS523S0200000_51.l1;
            quickGifWidget.LJFF(false);
            quickGifWidget.s = System.currentTimeMillis();
            C1E69 c1e69 = quickGifWidget.n;
            KProperty<?>[] kPropertyArr = QuickGifWidget.w;
            TimonTransmit.android_view_View_post(c1e69.LIZ(quickGifWidget, kPropertyArr[1]), new Runnable() { // from class: X.1HNg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QuickGifWidget quickGifWidget2 = quickGifWidget;
                    ((RecyclerView) quickGifWidget2.n.LIZ(quickGifWidget2, QuickGifWidget.w[1])).scrollToPosition(0);
                }
            });
            if (quickGifWidget.j == GifScene.QUICK_GIF) {
                int i = C1061100dbt.LIZLLL;
                int i2 = C1061100dbt.LIZIZ;
                if (i > i2) {
                    int i3 = i2 + 1;
                    C1061100dbt.LIZIZ = i3;
                    Keva keva = C1061100dbt.LIZ;
                    keva.storeInt("input_search_key_show_without_click_times", i3);
                    int i4 = C1061100dbt.LIZIZ;
                    Lazy lazy = RecommendGifPanelShowConfigSettings.LIZIZ;
                    RecommendGifPanelShowConfig recommendGifPanelShowConfig = (RecommendGifPanelShowConfig) lazy.getValue();
                    if (recommendGifPanelShowConfig != null) {
                        inputSearchMaxClickTimesBeforeExit = recommendGifPanelShowConfig.getInputSearchMaxClickTimesBeforeExit();
                    }
                    if (i4 >= inputSearchMaxClickTimesBeforeExit) {
                        RecommendGifPanelShowConfig recommendGifPanelShowConfig2 = (RecommendGifPanelShowConfig) lazy.getValue();
                        if (recommendGifPanelShowConfig2 != null) {
                            inputSearchExitTimes = recommendGifPanelShowConfig2.getInputSearchExitTimes();
                        } else {
                            inputSearchExitTimes = 5;
                        }
                        C1061100dbt.LIZJ = inputSearchExitTimes;
                        keva.storeInt("input_search_key_cannot_show_times", inputSearchExitTimes);
                    }
                }
                C1061100dbt.LIZLLL = C1061100dbt.LIZIZ;
            }
            ALog.d("gif_recommend_panel_show", "show quick gif container");
            C0D2H.LIZIZ(quickGifWidget.f);
            C0D2H.LIZIZ(quickGifWidget.f12709m.LIZ(quickGifWidget, kPropertyArr[0]));
            QmiHandler.removeCallbacks2(quickGifWidget.p, quickGifWidget.q);
            quickGifWidget.p.postDelayed(quickGifWidget.q, 8000L);
            JediView.DefaultImpls.withState(quickGifWidget, quickGifWidget.LJ(), new ALambdaS932S0100000_48(quickGifWidget, 413));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result empty: ");
            sb.append(((List) aLambdaS523S0200000_51.l0).isEmpty());
            sb.append(",check available failed: ");
            sb.append(z);
            ALog.d("gif_recommend_panel_show", StringBuilderCache.release(sb));
            QuickGifWidget.LIZLLL((QuickGifWidget) aLambdaS523S0200000_51.l1, false, 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) {
        String strLIZJ;
        String strLIZIZ;
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS523S0200000_51.l0, "aweme://favorite");
        smartRouteBuildRoute.withParam("enter_from", ((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getEventType());
        smartRouteBuildRoute.withParam("enter_method", "click_inner_toast");
        smartRouteBuildRoute.withParam("tab_name", "challenge");
        smartRouteBuildRoute.open();
        SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
        searchTagButtonClickEvent.enterFrom(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getEventType());
        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getCurrentAweme()))) {
            strLIZJ = C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getCurrentAweme());
        } else {
            strLIZJ = ((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).V3;
        }
        searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
        searchTagButtonClickEvent.appendCustomParams("btm", "a1128.b7947.c80536");
        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getCurrentAweme()))) {
            strLIZIZ = C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getCurrentAweme());
        } else {
            strLIZIZ = ((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).b4;
        }
        searchTagButtonClickEvent.groupId(strLIZIZ);
        searchTagButtonClickEvent.appendCustomParams("search_keyword", ((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).C3);
        SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
        searchTagButtonClickEvent2.LJIL(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).H3);
        searchTagButtonClickEvent2.LJJ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).o3);
        String strLIZ = C861760XkZ.LIZ(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).getCurrentAweme());
        if (strLIZ == null) {
            strLIZ = ((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).G3;
        }
        searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
        searchTagButtonClickEvent2.rank(((GeneralSearchTopicFragmentPanel) aLambdaS523S0200000_51.l1).P3);
        searchTagButtonClickEvent2.LJIJJLI(true);
        searchTagButtonClickEvent2.appendCustomParams("button_type", "look");
        searchTagButtonClickEvent2.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS523S0200000_51 r12, java.lang.Object r13) {
        /*
            X.1GkD r13 = (X.C2345101GkD) r13
            java.lang.Object r0 = r12.l1
            X.0B6w r0 = (X.C287070B6w) r0
            com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView r5 = r0.LIZIZ
            r4 = 0
            if (r5 != 0) goto L11
            java.lang.String r0 = "hintBannerView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r4
        L11:
            if (r13 == 0) goto Lab
            X.1GkB r6 = r13.b
        L15:
            java.lang.Object r0 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r0
            org.json.JSONObject r7 = r0.A
            X.1Gky r1 = com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory.Companion
            com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory r0 = r0.cl1()
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getUniqueIndex()
        L27:
            r1.getClass()
            boolean r9 = X.C2345571Gky.LIZIZ(r0)
            java.lang.Object r0 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r0
            int r10 = r0.dl1()
            java.lang.Object r0 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r0
            X.0OLk r11 = r0.hl1()
            r5.LJ()
            r8 = 0
            r5.LIZIZ(r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L82
            X.1GkB r0 = r13.b
            if (r0 == 0) goto L87
            int r1 = r0.LIZ
            r0 = 7
            if (r1 != r0) goto L87
            java.lang.Object r2 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r2 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r2
            boolean r0 = r2.G
            if (r0 == 0) goto L85
            X.0OV6 r1 = r2.o
            com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams r0 = r2.gl1()
            java.lang.String r0 = r0.getRoomId()
            X.0OV6 r0 = X.C2344151Gig.LIZJ(r1, r0)
            com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController r0 = r0.LJJIIJ()
            com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController r0 = r0.LJJIJL()
            X.1Gk0 r3 = r0.LJJLIIIJJIZ()
            if (r3 == 0) goto L82
            kotlin.jvm.internal.ALambdaS882S0100000_51 r2 = new kotlin.jvm.internal.ALambdaS882S0100000_51
            java.lang.Object r1 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r1 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r1
            r0 = 106(0x6a, float:1.49E-43)
            r2.<init>(r1, r0)
            r3.LIZLLL(r2, r4, r4)
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            if (r13 == 0) goto L82
        L87:
            X.1GkB r0 = r13.b
            if (r0 == 0) goto L82
            int r1 = r0.LIZ
            r0 = 5
            if (r1 != r0) goto L82
            java.lang.Object r4 = r12.l0
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r4 = (com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel) r4
            X.1Gjs r3 = new X.1Gjs
            kotlin.jvm.internal.ALambdaS882S0100000_51 r2 = new kotlin.jvm.internal.ALambdaS882S0100000_51
            java.lang.Object r1 = r12.l1
            X.0B6w r1 = (X.C287070B6w) r1
            r0 = 107(0x6b, float:1.5E-43)
            r2.<init>(r1, r0)
            r3.<init>(r2)
            X.C2330211G3c.LIZLLL(r4, r3)
            goto L82
        La8:
            r0 = r4
            goto L27
        Lab:
            r6 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS523S0200000_51.invoke$9(kotlin.jvm.internal.ALambdaS523S0200000_51, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS523S0200000_51 aLambdaS523S0200000_51, Object obj) throws NumberFormatException {
        String strLIZ;
        C2339961Gbv c2339961Gbv;
        String strLJJIFFI;
        C02AM c02am = (C02AM) obj;
        LiveLocalLifeRefluxController liveLocalLifeRefluxController = (LiveLocalLifeRefluxController) aLambdaS523S0200000_51.l1;
        Integer numLIZIZ = c02am.LIZIZ();
        String strLIZJ = c02am.LIZJ();
        liveLocalLifeRefluxController.getClass();
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = null;
        if (strLIZJ == null || strLIZJ.length() <= 0) {
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                strLIZJ = "助力成功";
            } else {
                strLIZJ = null;
            }
        }
        Activity activityLIZ = C21285618Bn.LIZ(liveLocalLifeRefluxController.h);
        if (activityLIZ == null) {
            activityLIZ = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (strLIZJ != null && activityLIZ != null) {
            DuxToast.showText(activityLIZ, strLIZJ);
        }
        Integer numLIZIZ2 = c02am.LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 0) {
            String strLIZ2 = c02am.LIZ();
            if (strLIZ2 != null && strLIZ2.length() > 0) {
                LiveLocalLifeRefluxController liveLocalLifeRefluxController2 = (LiveLocalLifeRefluxController) aLambdaS523S0200000_51.l1;
                String strLIZ3 = C2340441Gch.LIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("share_play_task", strLIZ2)));
                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu == null || (strLJJIFFI = c2343671Ghu.LJJIFFI()) == null) {
                    strLJJIFFI = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fdouyin%2Fmp_live_lynx_entry_coupon%2Fcoupon_modal%2Findex%2Ftemplate.js&type=popup&load_taro=0&height_percent=100&width_percent=100&open_animate=0&mask_click_disable=1";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIFFI);
                sb.append("&key_session_id=");
                sb.append(strLIZ3);
                String strRelease = StringBuilderCache.release(sb);
                LiveLocalLifeUtil liveLocalLifeUtil = LiveLocalLifeUtil.LIZ;
                Context contextLJIIIZ = liveLocalLifeRefluxController2.LJIIIZ();
                liveLocalLifeUtil.getClass();
                LiveLocalLifeUtil.LJIIIZ(contextLJIIIZ, strRelease);
            }
        } else {
            String strLIZ4 = c02am.LIZ();
            if (strLIZ4 != null && strLIZ4.length() > 0) {
                LiveLocalLifeRefluxController liveLocalLifeRefluxController3 = (LiveLocalLifeRefluxController) aLambdaS523S0200000_51.l1;
                HashMap map = (HashMap) aLambdaS523S0200000_51.l0;
                Integer numLIZIZ3 = c02am.LIZIZ();
                liveLocalLifeRefluxController3.getClass();
                try {
                    C1484230ocM c1484230ocM = (C1484230ocM) GsonUtil.fromJson(strLIZ4, C1484230ocM.class);
                    if (c1484230ocM != null && (strLIZ = c1484230ocM.LIZ()) != null && strLIZ.length() != 0 && (c2339961Gbv = (C2339961Gbv) GsonUtil.fromJson(strLIZ, C2339961Gbv.class)) != null) {
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveLocalLifeRefluxController3.h);
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
                        }
                        Map mapLJIIZILJ = LiveLocalLifeRefluxController.LJIIZILJ(liveLocalLifeRoomInfoIl1, c2339961Gbv, numLIZIZ3);
                        ((HashMap) mapLJIIZILJ).put("life_share_coupon_ext", GsonUtil.toJson(LiveLocalLifeRefluxController.LJIILLIIL(c2339961Gbv)));
                        C1002310c54.LIZJ("share_coupon_collect_fail_show", mapLJIIZILJ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.con2.liv316", "prcol1fai", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "解析数据异常";
                    }
                    liveLocalLifeRefluxController3.LJIJ(message, map);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS523S0200000_51 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS523S0200000_51.invoke$41(kotlin.jvm.internal.ALambdaS523S0200000_51, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(C2336421GQz c2336421GQz, C2336421GQz c2336421GQz2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c2336421GQz;
        this.l0 = c2336421GQz2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(EPVideoView ePVideoView, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = ePVideoView;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(GoodsShelvesRepository goodsShelvesRepository, InterfaceC2341641Ged interfaceC2341641Ged, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsShelvesRepository;
        this.l0 = interfaceC2341641Ged;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(VSPlayerService$createGestureViewManager$manager$1 vSPlayerService$createGestureViewManager$manager$1, MotionEvent motionEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSPlayerService$createGestureViewManager$manager$1;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C2344021GiT c2344021GiT) {
        super(1);
        this.$t = c2344021GiT;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C2344011GiS c2344011GiS) {
        super(1);
        this.$t = c2344011GiS;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS523S0200000_51(C1GSN c1gsn, C1GSN c1gsn2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c1gsn;
        this.l0 = c1gsn2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(PromotionListController promotionListController, C2345431Gkk c2345431Gkk, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionListController;
        this.l0 = c2345431Gkk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS523S0200000_51(ALambdaS324S0300000_51 aLambdaS324S0300000_51, EventContext eventContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = aLambdaS324S0300000_51;
        this.l0 = eventContext;
    }
}
