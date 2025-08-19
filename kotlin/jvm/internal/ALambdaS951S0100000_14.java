package kotlin.jvm.internal;

import X.C0NJY;
import X.C0NL6;
import X.C0NPE;
import X.C0O32;
import X.C0OG0;
import X.C0OG1;
import X.C0OHA;
import X.C0OK7;
import X.C0OM5;
import X.C0ONW;
import X.C0ONZ;
import X.C0OOH;
import X.C0OP6;
import X.C0OP7;
import X.C0OQC;
import X.C0ORO;
import X.C0OUB;
import X.C0OV0;
import X.C0OV6;
import X.C1365450lWm;
import X.C1886380z4z;
import X.C2214481Bf1;
import X.C2345001Gk3;
import X.C337620D5h;
import X.C496101pk;
import X.C524400Kah;
import X.C589700Mxp;
import X.C591700N2n;
import X.C593050N7s;
import X.C595960NIx;
import X.C606080Nj9;
import X.C608470Nn0;
import X.C612440NtP;
import X.C619530OBo;
import X.C620570OFo;
import X.C621580OJl;
import X.C622230OLy;
import X.C622520ONb;
import X.C622530ONc;
import X.C623780ORx;
import X.C624240OTr;
import X.C625110OXa;
import X.InterfaceC618620O8b;
import X.InterfaceC622650ONo;
import X.InterfaceC624060OSz;
import X.InterfaceC624370OUe;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.live.lynx.ui.replay.ReplayVideoLynxView;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.cutprice.CutPriceFragment;
import com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.ECFlagShipReputationView;
import com.bytedance.android.livesdk.livecommerce.playback.card.ExplainPlaybackCardPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.presenter.ListItemGroupPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.KMPAuctionHeaderV2ViewManager;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionV2CardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExplainCardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.StatusPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.CustomExplainCardShowStrategy;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.NegFeedBackComponent;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveBigCard;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardModel;
import com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModelDeprecated;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated;
import com.bytedance.android.window.shop.home.tabcard.WindowTabCardGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLive;
import com.bytedance.ies.ugc.aweme.hunter.component.photo.HunterPhotoAlbum;
import com.bytedance.ies.ugc.aweme.hunter.component.video.HunterVideo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.lynx.evaluation.LynxCommentEvaluationCard;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.container.LynxEntMixPlayer;
import com.ss.android.ugc.aweme.lynx.LynxLongVideoPlayer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.LynxSearchHorizontalV2;
import com.ss.android.ugc.aweme.xsearch.live.LynxSearchLive;
import com.ss.android.ugc.aweme.xsearch.livereplay.LynxSearchLiveReplay;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchEntMixVideoForLynx;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideo;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchLongVideoV2;
import com.ss.android.ugc.aweme.xsearch.music.LynxSearchMusic;
import com.ss.android.ugc.aweme.xsearch.photosalbum.LynxSearchPhotosAlbum;
import com.ss.android.ugc.aweme.xsearch.program.LynxSearchVS;
import com.ss.android.ugc.aweme.xsearch.video.LynxSearchVideo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS951S0100000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(C0O32 c0o32, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0o32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(InterfaceC618620O8b interfaceC618620O8b, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC618620O8b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(C0OK7 c0ok7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0ok7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(C0OP6 c0op6, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0op6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(C0ORO c0oro, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0oro;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(Uri.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(PageParams pageParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = pageParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(UrlBuilderV2 urlBuilderV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = urlBuilderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECBaseBridgeMethod eCBaseBridgeMethod, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCBaseBridgeMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ReplayVideoLynxView replayVideoLynxView, int i) {
        super(2);
        this.$t = i;
        this.l0 = replayVideoLynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(CutPriceFragment cutPriceFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutPriceFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECFlagShipReputationView eCFlagShipReputationView, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCFlagShipReputationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ExplainPlaybackCardPresenter explainPlaybackCardPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainPlaybackCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ListItemImageAreaModule listItemImageAreaModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = listItemImageAreaModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ListItemGroupPresenter listItemGroupPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = listItemGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(PromotionCardImageComponent promotionCardImageComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = promotionCardImageComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(KMPAuctionHeaderV2ViewManager kMPAuctionHeaderV2ViewManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = kMPAuctionHeaderV2ViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ExplainCardViewModel explainCardViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ExplainCardRemoteDataSource explainCardRemoteDataSource, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardRemoteDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(AboveCardPresenter aboveCardPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = aboveCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ExplainCardPresenter explainCardPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(StatusPresenter statusPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = statusPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(CustomExplainCardShowStrategy customExplainCardShowStrategy, int i) {
        super(2);
        this.$t = i;
        this.l0 = customExplainCardShowStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECMallFeed eCMallFeed, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCMallFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(NegFeedBackComponent negFeedBackComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = negFeedBackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(NativeLiveBigCard nativeLiveBigCard, int i) {
        super(2);
        this.$t = i;
        this.l0 = nativeLiveBigCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(NativeLiveCard nativeLiveCard, int i) {
        super(2);
        this.$t = i;
        this.l0 = nativeLiveCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(NativeVideoCard nativeVideoCard, int i) {
        super(2);
        this.$t = i;
        this.l0 = nativeVideoCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECMFTopBarComponent eCMFTopBarComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCMFTopBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(WindowHeaderBubbleItemPresenter windowHeaderBubbleItemPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowHeaderBubbleItemPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECWindowTabPresenter eCWindowTabPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCWindowTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCWindowTabPresenterDeprecated;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(HunterLive hunterLive, int i) {
        super(2);
        this.$t = i;
        this.l0 = hunterLive;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(HunterPhotoAlbum hunterPhotoAlbum, int i) {
        super(2);
        this.$t = i;
        this.l0 = hunterPhotoAlbum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(HunterVideo hunterVideo, int i) {
        super(2);
        this.$t = i;
        this.l0 = hunterVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(MallCategoryTabLogicComponent mallCategoryTabLogicComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = mallCategoryTabLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxEntMixPlayer lynxEntMixPlayer, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxEntMixPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxLongVideoPlayer lynxLongVideoPlayer, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxLongVideoPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchLive lynxSearchLive, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchLive;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchLiveReplay lynxSearchLiveReplay, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchLiveReplay;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchEntMixVideoForLynx lynxSearchEntMixVideoForLynx, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchEntMixVideoForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchLongVideo lynxSearchLongVideo, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchLongVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchLongVideoV2 lynxSearchLongVideoV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchLongVideoV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchMusic lynxSearchMusic, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchPhotosAlbum lynxSearchPhotosAlbum, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchPhotosAlbum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchVS lynxSearchVS, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchVS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchVideo lynxSearchVideo, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS951S0100000_14(Function2 function2, Function2<? super ECUIPromotion, ? super Integer, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxSearchHorizontalV2 lynxSearchHorizontalV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxSearchHorizontalV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(WindowTabCardGroup windowTabCardGroup, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowTabCardGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LynxCommentEvaluationCard lynxCommentEvaluationCard, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxCommentEvaluationCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(LiveRoomParams liveRoomParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveRoomParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(ECWindowHybridTabPresenter eCWindowHybridTabPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCWindowHybridTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(AuctionV2CardPresenter auctionV2CardPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = auctionV2CardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(MallCategoryTabLayout mallCategoryTabLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = mallCategoryTabLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS951S0100000_14(RelatedCardWidgetController relatedCardWidgetController, int i) {
        super(2);
        this.$t = i;
        this.l0 = relatedCardWidgetController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        C0ONW model = (C0ONW) obj;
        ECHotAtmosphere eCHotAtmosphere = (ECHotAtmosphere) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC622650ONo interfaceC622650ONo = ((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).b;
        if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJII(eCHotAtmosphere);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        InterfaceC624370OUe roomInfo = (InterfaceC624370OUe) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        return ((ExplainCardRemoteDataSource) aLambdaS951S0100000_14.l0).LIZJ(roomInfo, true, false, true, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        Context ctx = (Context) obj;
        String url = (String) obj2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        String strBuild = ((UrlBuilderV2) aLambdaS951S0100000_14.l0).build();
        TransmitHandler transmitHandler = C0OP7.LIZ;
        C625110OXa.LIZIZ(ctx, strBuild);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        ECUIPromotion promotion = (ECUIPromotion) obj;
        ECHotAtmosphere hotAtmosphere = (ECHotAtmosphere) obj2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(hotAtmosphere, "hotAtmosphere");
        promotion.setHotAtmosphere(hotAtmosphere);
        ((AboveCardPresenter) aLambdaS951S0100000_14.l0).V(promotion);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String schema = (String) obj;
        String scene = (String) obj2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ((NegFeedBackComponent) aLambdaS951S0100000_14.l0).LJIIIIZZ.LJJIL(schema, scene);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (((Number) obj2).intValue() == 0) {
            ((ECMFTopBarComponent) aLambdaS951S0100000_14.l0).LJIILLIIL().LJ = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        Fragment fragment = (Fragment) obj;
        C606080Nj9 cache = (C606080Nj9) obj2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cache, "cache");
        return (C0NL6) ((Function2) aLambdaS951S0100000_14.l0).invoke(fragment, cache);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((WindowHeaderBubbleItemPresenter) aLambdaS951S0100000_14.l0).LLJLLL(eventName, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        boolean z;
        String str = (String) obj2;
        if (((C0OP6) aLambdaS951S0100000_14.l0).isInsuranceProduct() && C337620D5h.LIZJ(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((ECFlagShipReputationView) aLambdaS951S0100000_14.l0).b.getLayoutParams().width = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        C0OV0 cutPriceVO = (C0OV0) obj;
        ILivePromotionCard promotionCardListener = (ILivePromotionCard) obj2;
        Intrinsics.checkNotNullParameter(cutPriceVO, "cutPriceVO");
        Intrinsics.checkNotNullParameter(promotionCardListener, "promotionCardListener");
        CutPriceFragment cutPriceFragment = (CutPriceFragment) aLambdaS951S0100000_14.l0;
        ContentView contentView = cutPriceFragment.contentView;
        if (contentView != null) {
            contentView.LIZ(cutPriceVO, promotionCardListener, new ALambdaS833S0100000_2(cutPriceFragment, 120));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        final PromotionListEventActionImpl promotionListEventActionImpl;
        C621580OJl promotionParams = (C621580OJl) obj;
        final ECHotAtmosphere eCHotAtmosphere = (ECHotAtmosphere) obj2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        LivePromotionCardArgs livePromotionCardArgs = ((ListItemImageAreaModule) aLambdaS951S0100000_14.l0).a;
        if (livePromotionCardArgs != null && (promotionListEventActionImpl = livePromotionCardArgs.LJII) != null) {
            final PromotionParams promotionParams2 = promotionParams.b;
            Intrinsics.checkNotNullParameter(promotionParams2, "promotionParams");
            C0OP6 c0op6 = promotionParams2.a;
            Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
            final ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
            AsyncTaskKt.asyncEventWithoutLibra("recordHotAtmosphereEvent", new Runnable() { // from class: X.0OMg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int hotAtmosphereSaleNum;
                    String hotSaleTypeStr;
                    PromotionListEventActionImpl promotionListEventActionImpl2 = promotionListEventActionImpl;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_show_hot_sale", promotionParams2);
                    ECHotAtmosphere eCHotAtmosphere2 = eCHotAtmosphere;
                    if (eCHotAtmosphere2 != null) {
                        hotAtmosphereSaleNum = eCHotAtmosphere2.getNumInt();
                    } else {
                        hotAtmosphereSaleNum = eCUIPromotion.getHotAtmosphereSaleNum();
                    }
                    c622230OLy.LIZ(hotAtmosphereSaleNum, "hot_sale_num");
                    ECHotAtmosphere eCHotAtmosphere3 = eCHotAtmosphere;
                    if (eCHotAtmosphere3 == null || (hotSaleTypeStr = eCHotAtmosphere3.getTypeStr()) == null) {
                        hotSaleTypeStr = eCUIPromotion.getHotSaleTypeStr();
                    }
                    c622230OLy.LIZJ("hot_sale_type", hotSaleTypeStr);
                    c622230OLy.LIZJ("product_id", eCUIPromotion.getProductId());
                    promotionListEventActionImpl2.LJIIJ(c622230OLy, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int i = 2;
        if (!((ListItemGroupPresenter) aLambdaS951S0100000_14.l0).a.getContainerHandler().getDecision(Decision.DISPLAY_TWO_LINE_TITLE) && (iIntValue >= 2 || zBooleanValue)) {
            i = 1;
        }
        ((TextView) ((ListItemGroupPresenter) aLambdaS951S0100000_14.l0).getQuery().find(R.id.tv_title).view()).setMaxLines(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        InterfaceC624060OSz callback = (InterfaceC624060OSz) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function1<Long, Unit> function1LIZ = callback.LIZ();
        if (function1LIZ != null) {
            function1LIZ.invoke(Long.valueOf(((JSONObject) aLambdaS951S0100000_14.l0).optLong("price", -1L)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ECUIPromotion uiPromotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        C623780ORx.LIZ.put(Integer.valueOf(iIntValue), uiPromotion);
        ((Bundle) aLambdaS951S0100000_14.l0).putInt("bundle_key_explain_card_preview_ui_promotion", iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String str;
        ECUIPromotion promotion = (ECUIPromotion) obj;
        ECHotAtmosphere hotAtmosphere = (ECHotAtmosphere) obj2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(hotAtmosphere, "hotAtmosphere");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AboveCardPresenterV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hotAtmosphereUpdateAction ");
        ECHotAtmosphere hotAtmosphere2 = promotion.getHotAtmosphere();
        if (hotAtmosphere2 != null) {
            str = hotAtmosphere2.num;
        } else {
            str = null;
        }
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        promotion.setHotAtmosphere(hotAtmosphere);
        ((C0ORO) aLambdaS951S0100000_14.l0).V(promotion);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        C0OP6 promotion = (C0OP6) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if ((promotion instanceof ECUIPromotion) && promotion != null) {
            ((Function2) aLambdaS951S0100000_14.l0).invoke(promotion, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        C0OP6 promotion = (C0OP6) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if ((promotion instanceof ECUIPromotion) && promotion != null) {
            ((Function2) aLambdaS951S0100000_14.l0).invoke(promotion, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String itemId;
        View view = (View) obj;
        ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (eCHybridListItemVO != null) {
            itemId = eCHybridListItemVO.getItemId();
        } else {
            itemId = null;
        }
        if (Intrinsics.areEqual(itemId, "category_tab_section")) {
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = ((ECMallFeed) aLambdaS951S0100000_14.l0).LJJJJLL;
            eCMallFavoriteSectionHelper.getClass();
            if (eCMallFavoriteSectionHelper.LJIIIZ == null) {
                eCMallFavoriteSectionHelper.LJIIIZ = view;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((RecyclerView) obj, "<unused var>");
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS951S0100000_14.l0;
        if (eCMallFeed.LJIIZILJ().LIZLLL()) {
            if (iIntValue == 0) {
                eCMallFeed.LJJLIIIJLJLI();
            } else if (eCMallFeed.LJIIZILJ().LJ()) {
                eCMallFeed.LJIJ().LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        if (bitmap != null) {
            NativeLiveCard nativeLiveCard = (NativeLiveCard) aLambdaS951S0100000_14.l0;
            Object value = nativeLiveCard.W.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ImageView) value).setImageBitmap(bitmap);
            Object value2 = nativeLiveCard.W.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            C589700Mxp.LJIILJJIL((View) value2);
            if (!nativeLiveCard.V2) {
                nativeLiveCard.s2();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        VideoCardModel.ElementStyle elementStyle;
        Float feedCardRatio;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        VideoCardModel videoCardModel = ((NativeVideoCard) aLambdaS951S0100000_14.l0).f7185X;
        if (videoCardModel != null && (elementStyle = videoCardModel.getElementStyle()) != null && (feedCardRatio = elementStyle.getFeedCardRatio()) != null) {
            NativeVideoCard nativeVideoCard = (NativeVideoCard) aLambdaS951S0100000_14.l0;
            float fFloatValue = feedCardRatio.floatValue();
            float f = iIntValue;
            if (Math.abs((f / iIntValue2) - fFloatValue) > 1.0E-4f) {
                nativeVideoCard.G2((int) (f / fFloatValue));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS951S0100000_14 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            java.lang.Object r0 = r3.l0
            com.bytedance.android.ec.common.api.jump.model.PageParams r0 = (com.bytedance.android.ec.common.api.jump.model.PageParams) r0
            r2 = 0
            if (r0 == 0) goto L2d
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm r1 = r0.getEcomEntranceForm()
        Lb:
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm$ReplayPopupCard r0 = com.bytedance.android.ec.common.api.jump.EcomEntranceForm.ReplayPopupCard.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2b
            java.lang.Object r0 = r3.l0
            com.bytedance.android.ec.common.api.jump.model.PageParams r0 = (com.bytedance.android.ec.common.api.jump.model.PageParams) r0
            if (r0 == 0) goto L1d
            com.bytedance.android.ec.common.api.jump.EcomEntranceForm r2 = r0.getEcomEntranceForm()
        L1d:
            X.0OIT r0 = X.C0OIT.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L2b
            r0 = 0
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2b:
            r0 = 1
            goto L26
        L2d:
            r1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS951S0100000_14.invoke$4(kotlin.jvm.internal.ALambdaS951S0100000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        Map map = (Map) obj;
        final IDLXBridgeMethod.Callback callback = (IDLXBridgeMethod.Callback) obj2;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ECBaseBridgeMethod) aLambdaS951S0100000_14.l0).handle(new JSONObject(map), new ECBaseBridgeMethod.IReturn() { // from class: X.0Nfe
            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onFailed(int i, String str) {
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onSuccess(Object obj3, int i, String str) {
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onRawSuccess(JSONObject jSONObject) {
                Map<String, String> map2;
                if (jSONObject != null && (map2 = StringExtensionsKt.toMap(jSONObject)) != null) {
                    callback.invoke(map2);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onSuccess(Object obj3) {
                JSONObject jSONObject;
                Map<String, String> map2;
                if ((obj3 instanceof JSONObject) && (jSONObject = (JSONObject) obj3) != null && (map2 = StringExtensionsKt.toMap(jSONObject)) != null) {
                    callback.invoke(map2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        Fragment fragment = (Fragment) obj;
        C606080Nj9 cache = (C606080Nj9) obj2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cache, "cache");
        C0NL6 c0nl6 = (C0NL6) ((Function2) aLambdaS951S0100000_14.l0).invoke(fragment, cache);
        Set<Integer> set = C595960NIx.LIZ;
        View itemView = c0nl6.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams = new C619530OBo(-1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
        return c0nl6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        WindowLynxHolder second;
        View view;
        C0NJY lynxVo = (C0NJY) obj;
        ECLynxCardEvent event = (ECLynxCardEvent) obj2;
        Intrinsics.checkNotNullParameter(lynxVo, "lynxVo");
        Intrinsics.checkNotNullParameter(event, "event");
        Pair<C0NPE, WindowLynxHolder> pairRemove = ((WindowTabCardGroup) aLambdaS951S0100000_14.l0).LJI.remove(Integer.valueOf(lynxVo.a));
        if (pairRemove != null && (second = pairRemove.getSecond()) != null && (view = second.itemView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((WindowTabCardGroup) aLambdaS951S0100000_14.l0).LIZIZ, view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String errMsg = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomcsPluginInstallStateMethod 插件加载失败，errMsg:");
        sb.append(errMsg);
        sb.append("，回调lynx");
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        ((C0O32) aLambdaS951S0100000_14.l0).finishWithFailure(new Throwable(errMsg));
        ((C0O32) aLambdaS951S0100000_14.l0).getClass();
        C0O32.LJIIIIZZ(-1, errMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String tabId;
        Function1<? super String, Unit> function1;
        int iIntValue = ((Number) obj).intValue();
        MallCategoryTab data = (MallCategoryTab) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((ArrayList) ((MallCategoryTabLayout) aLambdaS951S0100000_14.l0).p).size() > iIntValue && (tabId = data.getTabId()) != null && (function1 = ((MallCategoryTabLayout) aLambdaS951S0100000_14.l0).n) != null) {
            function1.invoke(tabId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String btm = (String) obj;
        String btmPageId = (String) obj2;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(btmPageId);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, null);
        if (strCreateJumpSourceBtmToken != null) {
            ((UrlBuilderV2) aLambdaS951S0100000_14.l0).addOrReplaceParam("source_btm_token", strCreateJumpSourceBtmToken);
            return strCreateJumpSourceBtmToken;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String btm = (String) obj;
        String btmPageId = (String) obj2;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
        Uri.Builder builder = (Uri.Builder) aLambdaS951S0100000_14.l0;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(btmPageId);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return builder.appendQueryParameter("source_btm_token", btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "stop", "ended", "error", "timeupdate", "paidStatusUpdate", "paidTrialCountDown"}).contains(event)) {
            EventEmitter eventEmitter = ((ReplayVideoLynxView) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((ReplayVideoLynxView) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        LinearLayout.LayoutParams layoutParams;
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        ((C0OK7) aLambdaS951S0100000_14.l0).b.setAdjustMode(0);
        ViewGroup.LayoutParams layoutParams2 = ((C0OK7) aLambdaS951S0100000_14.l0).b.getLayoutParams();
        C0OK7 c0ok7 = (C0OK7) aLambdaS951S0100000_14.l0;
        layoutParams2.width = UtilityKotlinExtentionsKt.LIZJ(Long.valueOf(jLongValue));
        layoutParams2.height = UtilityKotlinExtentionsKt.LIZJ(Long.valueOf(jLongValue2));
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 16;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0ok7.b, layoutParams2);
        return layoutParams2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0040 A[PHI: r1
      0x0040: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v5 java.lang.String), (r1v5 java.lang.String) binds: [B:3:0x0023, B:5:0x0038, B:7:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS951S0100000_14 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            java.lang.String r3 = (java.lang.String) r3
            X.0OSz r4 = (X.InterfaceC624060OSz) r4
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.Context r4 = r4.context()
            java.lang.Object r2 = r2.l0
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r1 = "response"
            java.lang.String r0 = "{}"
            java.lang.String r0 = r2.optString(r1, r0)
            org.json.JSONObject r3 = X.C337620D5h.LJIJI(r0)
            r1 = 0
            if (r3 == 0) goto L40
            java.lang.String r1 = "status_code"
            r0 = -1
            int r0 = r3.optInt(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "status_msg"
            java.lang.String r0 = ""
            java.lang.String r1 = r3.optString(r1, r0)
            if (r2 == 0) goto L40
            int r0 = r2.intValue()
            if (r0 == 0) goto L43
        L40:
            X.C0OP7.LJIILLIIL(r4, r1)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS951S0100000_14.invoke$18(kotlin.jvm.internal.ALambdaS951S0100000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS951S0100000_14 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.lang.String r7 = (java.lang.String) r7
            com.bytedance.android.btm.api.model.BtmModel r8 = (com.bytedance.android.btm.api.model.BtmModel) r8
            java.lang.String r0 = "clickArea"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel) r0
            X.0OV6 r0 = r0.g
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel) r0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.model.promotion.ECUIPromotion> r0 = r0.j
            r5 = 0
            if (r0 == 0) goto L66
            java.lang.Object r3 = r0.getValue()
            if (r3 == 0) goto L67
            int r0 = r3.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L2c:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            kotlin.jvm.internal.ALambdaS951S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS951S0100000_14
            r0 = 20
            r1.<init>(r4, r0)
            com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZLLL(r2, r3, r1)
            java.lang.String r0 = "bundle_key_click_area"
            r4.putString(r0, r7)
            if (r8 == 0) goto L48
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            java.lang.String r5 = r0.createJumpSourceBtmToken(r8)
        L48:
            java.lang.String r0 = "source_btm_token"
            r4.putString(r0, r5)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = (com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel) r0
            X.0OV6 r0 = r0.g
            X.0OWP r3 = r0.LJIILJJIL()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "explain_card"
            java.lang.String r0 = "ecommerce_info_card"
            r3.LIZIZ(r1, r4, r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L66:
            r3 = r5
        L67:
            r2 = r5
            goto L2c
        L69:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS951S0100000_14.invoke$21(kotlin.jvm.internal.ALambdaS951S0100000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        PromotionParams promotionParamsYk1;
        IBottomRightCardBtmInfo iBottomRightCardBtmInfo;
        ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) obj;
        ECUIPromotion uiPromotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        ExplainCardViewModel explainCardViewModel = ((AuctionV2CardPresenter) aLambdaS951S0100000_14.l0).b;
        String itemBtm = null;
        if (explainCardViewModel != null) {
            promotionParamsYk1 = explainCardViewModel.Yk1(uiPromotion);
        } else {
            promotionParamsYk1 = null;
        }
        C622230OLy c622230OLy = new C622230OLy("livesdk_popup_card_close", BaseParamsKt.orEmpty(promotionParamsYk1));
        c622230OLy.LIZJ("ecom_entrance_form", C0OQC.LIZIZ.getValue());
        c622230OLy.LIZJ("click_area", "button");
        c622230OLy.LIZLLL(uiPromotion.getEventParams());
        ExplainCardViewModel explainCardViewModel2 = ((AuctionV2CardPresenter) aLambdaS951S0100000_14.l0).b;
        if (explainCardViewModel2 != null && (iBottomRightCardBtmInfo = explainCardViewModel2.f) != null) {
            itemBtm = iBottomRightCardBtmInfo.getItemBtm();
        }
        c622230OLy.LJII(itemBtm);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        final Map<String, ? extends Map<String, String>> mapInvoke;
        final C0OV6 c0ov6LIZLLL;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0;
        long jLongValue = ((Number) obj).longValue();
        final ECUIPromotion promotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ExplainCardViewModel explainCardViewModel = ((ExplainCardPresenter) aLambdaS951S0100000_14.l0).b;
        if (explainCardViewModel != null && explainCardViewModel.gl1()) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            ExplainCardViewModel explainCardViewModel2 = ((ExplainCardPresenter) aLambdaS951S0100000_14.l0).b;
            if (explainCardViewModel2 != null && (function0 = explainCardViewModel2.i) != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            ExplainCardViewModel explainCardViewModel3 = ((ExplainCardPresenter) aLambdaS951S0100000_14.l0).b;
            if (explainCardViewModel3 != null) {
                c0ov6LIZLLL = explainCardViewModel3.g;
            } else {
                c0ov6LIZLLL = null;
            }
            if (!ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
            }
            C0OM5.LIZ("ExplainShowDurationEvent", new Runnable() { // from class: X.0OJ1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(c0ov6LIZLLL) { // from class: X.0OJ0
                        {
                            LIZLLL("page_name", "live_list");
                            LIZLLL("source_page", C622130OLo.LJIILLIIL());
                            LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                            LIZLLL("group_id", C622130OLo.LJIIJJI("group_id"));
                            LIZLLL("carrier_source", C622130OLo.LJFF());
                            LIZLLL("source_method", C622130OLo.LJI());
                            LIZLLL("enter_from_merge", C622130OLo.LJFF());
                            LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
                            LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
                        }
                    };
                    abstractC621950OKw.LIZLLL("product_id", promotion.getProductId());
                    abstractC621950OKw.LIZLLL("commodity_id", promotion.getPromotionId());
                    abstractC621950OKw.LIZLLL("duration", String.valueOf(jCurrentTimeMillis));
                    abstractC621950OKw.LIZLLL("ecom_entrance_form", "live_popup_card");
                    abstractC621950OKw.LJIIIZ(mapInvoke);
                    abstractC621950OKw.LJII();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        IStrategyService strategyService;
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (((RelatedCardWidgetController) aLambdaS951S0100000_14.l0).LJIIL.j.getValue() == null) {
            onAnimEnd.invoke();
        } else if (((RelatedCardWidgetController) aLambdaS951S0100000_14.l0).LJIIL.gl1()) {
            final RelatedCardWidgetController relatedCardWidgetController = (RelatedCardWidgetController) aLambdaS951S0100000_14.l0;
            Runnable runnable = new Runnable() { // from class: X.0OWw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (relatedCardWidgetController.LJIIIIZZ()) {
                        onAnimEnd.invoke();
                    } else {
                        C1365450lWm.LIZ(view, relatedCardWidgetController.LJI, onAnimEnd);
                    }
                }
            };
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                strategyService.getDecision("ecom_disable_explain_card_anim", -1, new ALambdaS92S0400000_14(onAnimEnd, (Function0<Unit>) aLambdaS951S0100000_14.l0, (RelatedCardWidgetController) view, (View) runnable, (Runnable) 7), new ALambdaS845S0100000_14(runnable, 214));
            } else {
                runnable.run();
            }
        } else {
            C1365450lWm.LIZIZ(view, onAnimEnd);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion uiPromotion = (ECUIPromotion) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        if (iIntValue == 3 && ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_POP_RECV_REFRESH() == 1 && !((CustomExplainCardShowStrategy) aLambdaS951S0100000_14.l0).LJIJI()) {
            ((CustomExplainCardShowStrategy) aLambdaS951S0100000_14.l0).LJIJJ("recv card data from POP_HIDE sceneType, try show card.");
            ExplainCardViewModel explainCardViewModelLIZJ = ((CustomExplainCardShowStrategy) aLambdaS951S0100000_14.l0).LIZJ.LIZJ();
            if (explainCardViewModelLIZJ != null && (qLiveData = explainCardViewModelLIZJ.j) != null) {
                qLiveData.postValue(null);
            }
            ((CustomExplainCardShowStrategy) aLambdaS951S0100000_14.l0).LIZJ.LJIIJ(uiPromotion, false, "refresh_msg_addition", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String displayRoomId;
        LiveRoomParams liveRoomParams;
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        LiveRoomParams liveRoomParams2 = (LiveRoomParams) aLambdaS951S0100000_14.l0;
        String roomUniqueKey = null;
        if (liveRoomParams2 != null) {
            displayRoomId = liveRoomParams2.getDisplayRoomId();
        } else {
            displayRoomId = null;
        }
        LiveRoomParams liveRoomParams3 = (LiveRoomParams) aLambdaS951S0100000_14.l0;
        if (liveRoomParams3 != null) {
            roomUniqueKey = liveRoomParams3.getRoomUniqueKey();
        }
        C624240OTr c624240OTrLJJJ = ControllerCenter.LIZJ(displayRoomId, roomUniqueKey).LJJJ();
        if (c624240OTrLJJJ.LJJI() && (liveRoomParams = (LiveRoomParams) aLambdaS951S0100000_14.l0) != null && liveRoomParams.isDisplayRoom()) {
            String promotionId = skuParams.getPromotionId();
            String commodityType = skuParams.getCommodityType();
            String sourcePage = skuParams.getSourcePage();
            if (sourcePage == null) {
                sourcePage = skuParams.getEventParams().get("source_page");
            }
            c624240OTrLJJJ.LJJIJLIJ(promotionId, commodityType, jLongValue, sourcePage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String pageId = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        if (Intrinsics.areEqual(pageId, "errorRequest")) {
            ((InterfaceC618620O8b) aLambdaS951S0100000_14.l0).onFailed("request error or pageData is null");
        } else {
            InterfaceC618620O8b interfaceC618620O8b = (InterfaceC618620O8b) aLambdaS951S0100000_14.l0;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageId", pageId);
                if (str != null && str.length() != 0) {
                    Gson gson = C496101pk.LIZ;
                    jSONObject.put("pageData", C496101pk.LIZ.fromJson(str, JsonObject.class));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.act6.ActionRegister$performAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            interfaceC618620O8b.LIZ(jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String str;
        String type = (String) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != 113751) {
            if (iHashCode != 3443508) {
                if (iHashCode == 96784904 && type.equals("error")) {
                    Object obj3 = null;
                    if (map != null) {
                        obj3 = map.get("msg");
                    }
                    if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                        str = "";
                    }
                    C591700N2n.LIZJ((NativeLiveBigCard) aLambdaS951S0100000_14.l0, 2, -1, str, 0, 8);
                }
            } else if (type.equals("play")) {
                NativeLiveBigCard nativeLiveBigCard = (NativeLiveBigCard) aLambdaS951S0100000_14.l0;
                System.currentTimeMillis();
                nativeLiveBigCard.getClass();
            }
        } else if (type.equals("sei")) {
            NativeLiveBigCard nativeLiveBigCard2 = (NativeLiveBigCard) aLambdaS951S0100000_14.l0;
            if (nativeLiveBigCard2.f7177O) {
                nativeLiveBigCard2.f7177O = false;
                nativeLiveBigCard2.E = System.currentTimeMillis();
                C591700N2n.LIZJ((NativeLiveBigCard) aLambdaS951S0100000_14.l0, 1, 0, null, 0, 14);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        EventEmitter eventEmitter = ((HunterLive) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((HunterLive) aLambdaS951S0100000_14.l0).getSign(), event);
        for (Map.Entry entry : data.entrySet()) {
            lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
        }
        eventEmitter.sendCustomEvent(lynxDetailEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        EventEmitter eventEmitter = ((HunterPhotoAlbum) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((HunterPhotoAlbum) aLambdaS951S0100000_14.l0).getSign(), event);
        for (Map.Entry entry : data.entrySet()) {
            lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
        }
        eventEmitter.sendCustomEvent(lynxDetailEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        EventEmitter eventEmitter = ((HunterVideo) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((HunterVideo) aLambdaS951S0100000_14.l0).getSign(), event);
        for (Map.Entry entry : data.entrySet()) {
            lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
        }
        eventEmitter.sendCustomEvent(lynxDetailEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Set<String> set = ((LynxCommentEvaluationCard) aLambdaS951S0100000_14.l0).a;
        if (set != null && set.contains(event)) {
            Lazy<Set<String>> lazy = LynxCommentEvaluationCard.b;
            if (LynxCommentEvaluationCard.b.getValue().contains(event)) {
                EventEmitter eventEmitter = ((LynxCommentEvaluationCard) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxCommentEvaluationCard) aLambdaS951S0100000_14.l0).getSign(), event);
                for (Map.Entry entry : data.entrySet()) {
                    lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
                }
                eventEmitter.sendCustomEvent(lynxDetailEvent);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        C593050N7s c593050N7s;
        String tabId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!((MallCategoryTabLogicComponent) aLambdaS951S0100000_14.l0).c.containsKey(tabId)) {
            ((MallCategoryTabLogicComponent) aLambdaS951S0100000_14.l0).c.put(tabId, new C593050N7s());
        }
        if (iIntValue != 0) {
            if (iIntValue == 1 && (c593050N7s = ((MallCategoryTabLogicComponent) aLambdaS951S0100000_14.l0).c.get(tabId)) != null) {
                c593050N7s.LIZIZ = 1;
            }
        } else {
            C593050N7s c593050N7s2 = ((MallCategoryTabLogicComponent) aLambdaS951S0100000_14.l0).c.get(tabId);
            if (c593050N7s2 != null) {
                c593050N7s2.LIZ = 1;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxEntMixPlayer.a;
        if (LynxEntMixPlayer.a.getValue().contains(event)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify event:");
            sb.append(event);
            sb.append(" data:");
            sb.append(data);
            ALog.d("ent-mix-player", StringBuilderCache.release(sb));
            EventEmitter eventEmitter = ((LynxEntMixPlayer) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxEntMixPlayer) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxLongVideoPlayer.a;
        if (LynxLongVideoPlayer.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxLongVideoPlayer) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxLongVideoPlayer) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"displayCellWithIndex", "clickCellWithIndex", "scrollToBounce"}).contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchHorizontalV2) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchHorizontalV2) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "stop", "ended", "error", "loading", "paidStatusUpdate"}).contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchLive) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchLive) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "stop", "ended", "error", "timeupdate", "paidstatusupdate"}).contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchLiveReplay) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchLiveReplay) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event:");
        sb.append(event);
        sb.append("  data:");
        sb.append(data);
        ALog.d("LynxSearchEntMixVideoForLynx", StringBuilderCache.release(sb));
        Lazy<Set<String>> lazy = LynxSearchEntMixVideoForLynx.b;
        if (LynxSearchEntMixVideoForLynx.b.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchEntMixVideoForLynx) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchEntMixVideoForLynx) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxSearchLongVideo.a;
        if (LynxSearchLongVideo.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchLongVideo) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchLongVideo) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxSearchLongVideoV2.a;
        if (LynxSearchLongVideoV2.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchLongVideoV2) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchLongVideoV2) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxSearchMusic.a;
        if (LynxSearchMusic.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchMusic) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchMusic) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxSearchPhotosAlbum.a;
        if (LynxSearchPhotosAlbum.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchPhotosAlbum) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchPhotosAlbum) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "stop", "ended", "error", "timeupdate", "paidstatusupdate"}).contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchVS) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchVS) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String event = (String) obj;
        Map data = (Map) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy<Set<String>> lazy = LynxSearchVideo.a;
        if (LynxSearchVideo.a.getValue().contains(event)) {
            EventEmitter eventEmitter = ((LynxSearchVideo) aLambdaS951S0100000_14.l0).getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(((LynxSearchVideo) aLambdaS951S0100000_14.l0).getSign(), event);
            for (Map.Entry entry : data.entrySet()) {
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        View addView = (View) obj;
        Intrinsics.checkNotNullParameter(addView, "addView");
        Intrinsics.checkNotNullParameter((Pair) obj2, "<destruct>");
        return Boolean.valueOf(C2345001Gk3.LIZ((Context) aLambdaS951S0100000_14.l0, C0OOH.LIZ(addView), new float[]{((Number) r15.getFirst()).intValue(), ((Number) r15.getSecond()).intValue()}, null, null, 0L, null, null, null, false, null, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        C0OHA c0ohaLIZ;
        HashMap<String, String> map;
        String eventName = (String) obj;
        Map<String, String> reportParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        C0OG0 c0og0 = C0OG0.LIZ;
        ECUIPromotion eCUIPromotion = ((ExplainPlaybackCardPresenter) aLambdaS951S0100000_14.l0).i;
        HashMap map2 = new HashMap();
        map2.put("card_status", "2");
        map2.put("ecom_entrance_form", "replay_popup_card");
        if (eCUIPromotion != null) {
            String realPrice = eCUIPromotion.getRealPrice();
            if (realPrice != null) {
                map2.put("real_price", realPrice);
            }
            String costPrice = eCUIPromotion.getCostPrice();
            if (costPrice != null) {
                map2.put("cost_price", costPrice);
            }
        }
        C0OG1 c0og1 = C0OG0.LIZLLL.LIZ;
        if (c0og1 != null && (c0ohaLIZ = c0og1.LIZ(eventName)) != null) {
            C620570OFo c620570OFo = C0OG0.LIZIZ;
            if (c620570OFo != null && (map = c620570OFo.LIZ) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    c0ohaLIZ.LIZ(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                c0ohaLIZ.LIZ((String) entry2.getKey(), (String) entry2.getValue());
            }
            c0ohaLIZ.LJ(reportParams);
            c0ohaLIZ.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        boolean z;
        String num;
        ECAuctionDigitalAtmosphere digital;
        ECAuctionAtmosphereData data;
        C0OUB c0oub;
        String str;
        String str2;
        AbsBaseParams absBaseParams;
        ECAuctionAtmosphere info = (ECAuctionAtmosphere) obj;
        AuctionHotAtmosphereView contentView = (AuctionHotAtmosphereView) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        KMPAuctionHeaderV2ViewManager kMPAuctionHeaderV2ViewManager = (KMPAuctionHeaderV2ViewManager) aLambdaS951S0100000_14.l0;
        boolean z2 = true;
        String num2 = null;
        if (kMPAuctionHeaderV2ViewManager.H4 == null) {
            contentView.i = true;
            Object service = kMPAuctionHeaderV2ViewManager.getTemplateContext().getRenderContext().getService("ec_live_room_api");
            if (service instanceof C0OUB) {
                c0oub = (C0OUB) service;
            } else {
                c0oub = null;
            }
            if (c0oub != null) {
                str = c0oub.LIZ;
                str2 = c0oub.LIZIZ;
            } else {
                str = null;
                str2 = null;
            }
            C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(str, str2);
            Object service2 = ((KMPAuctionHeaderV2ViewManager) aLambdaS951S0100000_14.l0).getTemplateContext().getRenderContext().getService("ec_live_promotion_params");
            if (service2 instanceof PromotionParams) {
                absBaseParams = (AbsBaseParams) service2;
            } else {
                absBaseParams = null;
            }
            ((KMPAuctionHeaderV2ViewManager) aLambdaS951S0100000_14.l0).H4 = new KMPAuctionHeaderV2ViewManager.AtmosphereHelper(c0ov6LIZLLL.LJJJJJL(), c0ov6LIZLLL.LJJIIZI(), contentView, BaseParamsKt.orEmpty(absBaseParams));
        }
        KMPAuctionHeaderV2ViewManager.AtmosphereHelper atmosphereHelper = ((KMPAuctionHeaderV2ViewManager) aLambdaS951S0100000_14.l0).H4;
        if (atmosphereHelper == null) {
            return null;
        }
        ECAuctionDigitalAtmosphere digital2 = info.getDigital();
        ECAuctionCountdownAtmosphere countDown = info.getCountDown();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AuctionV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show auction atmosphere, has digital=");
        if (digital2 != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", has count down=");
        if (countDown == null) {
            z2 = false;
        }
        sb.append(z2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (digital2 == null) {
            if (countDown != null) {
                atmosphereHelper.LIZJ.setVisibility(4);
                atmosphereHelper.LIZIZ(countDown);
            } else {
                atmosphereHelper.LIZJ.setVisibility(4);
            }
        } else if (countDown == null) {
            atmosphereHelper.LIZJ(digital2);
        } else {
            ECAuctionAtmosphere eCAuctionAtmosphere = atmosphereHelper.LJFF;
            if (eCAuctionAtmosphere != null && (digital = eCAuctionAtmosphere.getDigital()) != null && (data = digital.getData()) != null) {
                num = data.getNum();
            } else {
                num = null;
            }
            ECAuctionAtmosphereData data2 = digital2.getData();
            if (data2 != null) {
                num2 = data2.getNum();
            }
            if (!Intrinsics.areEqual(num, num2)) {
                atmosphereHelper.LIZJ(digital2);
            }
            atmosphereHelper.LIZIZ(countDown);
        }
        atmosphereHelper.LJFF = info;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        final Map<String, ? extends Map<String, String>> mapInvoke;
        final C0OV6 c0ov6LIZLLL;
        C0OV6 c0ov6LIZLLL2;
        Function0<? extends Map<String, ? extends Map<String, String>>> function0;
        final ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) obj;
        final ECUIPromotion uiPromotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        ExplainCardViewModel explainCardViewModel = ((StatusPresenter) aLambdaS951S0100000_14.l0).b;
        if (explainCardViewModel != null && explainCardViewModel.gl1()) {
            ExplainCardViewModel explainCardViewModel2 = ((StatusPresenter) aLambdaS951S0100000_14.l0).b;
            String strLJJIIZI = null;
            if (explainCardViewModel2 != null && (function0 = explainCardViewModel2.i) != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            ExplainCardViewModel explainCardViewModel3 = ((StatusPresenter) aLambdaS951S0100000_14.l0).b;
            if (explainCardViewModel3 != null) {
                c0ov6LIZLLL = explainCardViewModel3.g;
            } else {
                c0ov6LIZLLL = null;
            }
            String strRoomId = liveRoomInfo.roomId();
            if (c0ov6LIZLLL == null) {
                c0ov6LIZLLL2 = ControllerCenter.LIZLLL(null, null);
            } else {
                c0ov6LIZLLL2 = c0ov6LIZLLL;
            }
            final boolean zLIZIZ = C0OM5.LIZIZ(c0ov6LIZLLL2, strRoomId);
            if (!ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() && (c0ov6LIZLLL == null || !c0ov6LIZLLL.LJIL())) {
                String strRoomId2 = liveRoomInfo.roomId();
                if (c0ov6LIZLLL != null) {
                    strLJJIIZI = c0ov6LIZLLL.LJJIIZI();
                }
                c0ov6LIZLLL = ControllerCenter.LIZLLL(strRoomId2, strLJJIIZI);
            }
            C0OM5.LIZ("ExplainClosePopupCardEvent", new Runnable() { // from class: X.0OMD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    final C0OV6 c0ov6 = c0ov6LIZLLL;
                    ECEventV3 eCEventV3 = new ECEventV3(c0ov6) { // from class: X.0OME
                    };
                    eCEventV3.LIZLLL("room_id", liveRoomInfo.roomId());
                    eCEventV3.LIZLLL("anchor_id", liveRoomInfo.broadcastId());
                    eCEventV3.LIZLLL("product_label", uiPromotion.getEventLabel());
                    eCEventV3.LIZLLL("commodity_id", uiPromotion.getPromotionId());
                    eCEventV3.LIZLLL("commodity_type", uiPromotion.getEventItemType());
                    eCEventV3.LIZLLL("is_groupbuying", uiPromotion.getIsGroupBuying());
                    if (zLIZIZ) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eCEventV3.LIZLLL("screen_type", str);
                    eCEventV3.LJIIIZ(mapInvoke);
                    eCEventV3.LJII();
                }
            });
            C2214481Bf1.LIZ.getClass();
            C2214481Bf1.LIZ("Live").LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("promotion_id", uiPromotion.getPromotionId())), "explain_card", "explain_card_close");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        LiveCardModel.Experiment experiment;
        LiveCardModel liveCardModel;
        LiveCardModel liveCardModel2;
        int iLIZLLL;
        LiveCardModel.ElementStyle elementStyle;
        CommonModel$LayoutStyle infoLayout;
        Integer height;
        LiveCardModel.ElementStyle elementStyle2;
        LiveCardModel.ElementStyle elementStyle3;
        LiveCardModel.ElementStyle elementStyle4;
        Float feedCardRatio;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LiveCardModel liveCardModel3 = ((NativeLiveCard) aLambdaS951S0100000_14.l0).C2;
        if (liveCardModel3 != null && (elementStyle4 = liveCardModel3.getElementStyle()) != null && (feedCardRatio = elementStyle4.getFeedCardRatio()) != null) {
            NativeLiveCard nativeLiveCard = (NativeLiveCard) aLambdaS951S0100000_14.l0;
            float fFloatValue = feedCardRatio.floatValue();
            float f = iIntValue;
            if (Math.abs((f / iIntValue2) - fFloatValue) > 1.0E-4f) {
                nativeLiveCard.Z2((int) (f / fFloatValue));
            }
        }
        LiveCardModel liveCardModel4 = ((NativeLiveCard) aLambdaS951S0100000_14.l0).C2;
        if (liveCardModel4 != null && (experiment = liveCardModel4.getExperiment()) != null && experiment.getLiveCardEnlargePlayArea() && (((liveCardModel = ((NativeLiveCard) aLambdaS951S0100000_14.l0).C2) == null || (elementStyle3 = liveCardModel.getElementStyle()) == null || elementStyle3.getHeight() == null) && ((liveCardModel2 = ((NativeLiveCard) aLambdaS951S0100000_14.l0).C2) == null || (elementStyle2 = liveCardModel2.getElementStyle()) == null || elementStyle2.getFeedCardRatio() == null))) {
            LiveCardModel liveCardModel5 = ((NativeLiveCard) aLambdaS951S0100000_14.l0).C2;
            if (liveCardModel5 != null && (elementStyle = liveCardModel5.getElementStyle()) != null && (infoLayout = elementStyle.getInfoLayout()) != null && (height = infoLayout.getHeight()) != null) {
                iLIZLLL = height.intValue();
            } else {
                iLIZLLL = C589700Mxp.LIZLLL(32);
            }
            double d = iIntValue / 0.8028169014d;
            float f2 = iLIZLLL;
            NativeLiveCard nativeLiveCard2 = (NativeLiveCard) aLambdaS951S0100000_14.l0;
            int i = (int) (d + (f2 * nativeLiveCard2.H3));
            if (i != iIntValue2) {
                nativeLiveCard2.Z2(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectLIZJ;
        String name = (String) obj;
        Map<String, String> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = ((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJZIJLIL();
        Pair<String, String>[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("store_type", "window");
        pairArr[1] = TuplesKt.to("author_id", ((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJLLL().i.getAuthorId());
        pairArr[2] = TuplesKt.to("store_type", "window");
        pairArr[3] = TuplesKt.to("store_source_page", ((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJLLL().i.getStoreSourcePage());
        pairArr[4] = TuplesKt.to("store_source_method", ((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJLLL().i.getStoreSourceMethod());
        pairArr[5] = TuplesKt.to("store_group_type", ((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJLLL().i.getStoreGroupType());
        pairArr[6] = TuplesKt.to("follow_status", String.valueOf(((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).LLJLLL().i.getFollowStatus()));
        pairArr[7] = TuplesKt.to("tab_name", "100");
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(((ECWindowHybridTabPresenter) aLambdaS951S0100000_14.l0).getView().getContext());
        if (activityFindActivity != null && (jSONObjectLIZJ = C608470Nn0.LIZJ(activityFindActivity)) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        pairArr[8] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        windowHybridTabViewModelLLJZIJLIL.doEventAction(name, map, pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectLIZJ;
        String name = (String) obj;
        Map<String, String> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = ((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLILLLLZIIL();
        Pair<String, String>[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("store_type", "window");
        pairArr[1] = TuplesKt.to("author_id", ((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLIL().i.getAuthorId());
        pairArr[2] = TuplesKt.to("store_type", "window");
        pairArr[3] = TuplesKt.to("store_source_page", ((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLIL().i.getStoreSourcePage());
        pairArr[4] = TuplesKt.to("store_source_method", ((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLIL().i.getStoreSourceMethod());
        pairArr[5] = TuplesKt.to("store_group_type", ((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLIL().i.getStoreGroupType());
        pairArr[6] = TuplesKt.to("follow_status", String.valueOf(((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).LLJLIL().i.getFollowStatus()));
        pairArr[7] = TuplesKt.to("tab_name", "100");
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(((ECWindowTabPresenter) aLambdaS951S0100000_14.l0).getView().getContext());
        if (activityFindActivity != null && (jSONObjectLIZJ = C608470Nn0.LIZJ(activityFindActivity)) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        pairArr[8] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        windowTabViewModelLLJLILLLLZIIL.doEventAction(name, map, pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectLIZJ;
        String name = (String) obj;
        Map<String, String> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        WindowTabViewModelDeprecated windowTabViewModelDeprecatedLLJLILLLLZIIL = ((ECWindowTabPresenterDeprecated) aLambdaS951S0100000_14.l0).LLJLILLLLZIIL();
        Pair<String, String>[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("store_type", "window");
        pairArr[1] = TuplesKt.to("author_id", ((ECWindowTabPresenterDeprecated) aLambdaS951S0100000_14.l0).LLJLIL().i.getAuthorId());
        pairArr[2] = TuplesKt.to("follow_status", String.valueOf(((ECWindowTabPresenterDeprecated) aLambdaS951S0100000_14.l0).LLJLIL().i.getFollowStatus()));
        pairArr[3] = TuplesKt.to("tab_name", "100");
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(((ECWindowTabPresenterDeprecated) aLambdaS951S0100000_14.l0).getView().getContext());
        if (activityFindActivity != null && (jSONObjectLIZJ = C608470Nn0.LIZJ(activityFindActivity)) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        pairArr[4] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        windowTabViewModelDeprecatedLLJLILLLLZIIL.doEventAction(name, map, pairArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [X.0ONZ] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS951S0100000_14 aLambdaS951S0100000_14, Object obj, Object obj2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        InterfaceC622650ONo interfaceC622650ONo;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2;
        String str;
        C0ONW model = (C0ONW) obj;
        List<C622520ONb> iconList = (List) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(iconList, "iconList");
        final PromotionCardImageComponent promotionCardImageComponent = (PromotionCardImageComponent) aLambdaS951S0100000_14.l0;
        for (final C622520ONb c622520ONb : iconList) {
            String strLIZLLL = c622520ONb.LIZLLL();
            if (strLIZLLL != null) {
                promotionCardImageComponent.g.setVisibility(0);
                promotionCardImageComponent.g.setText(strLIZLLL);
                ECFontHelper.LIZ.getClass();
                Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
                if (typefaceLIZIZ != null) {
                    promotionCardImageComponent.g.setTypeface(typefaceLIZIZ);
                }
            } else {
                promotionCardImageComponent.g.setVisibility(8);
            }
            C622530ONc c622530ONcLIZIZ = c622520ONb.LIZIZ();
            if (c622530ONcLIZIZ != null) {
                promotionCardImageComponent.f.setVisibility(0);
                UtilityKotlinExtentionsKt.LIZLLL(c622530ONcLIZIZ.LIZJ(), c622530ONcLIZIZ.LIZ(), new ALambdaS590S0200000_14(model, promotionCardImageComponent, 8));
                List<String> listLIZIZ = c622530ONcLIZIZ.LIZIZ();
                if (listLIZIZ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                    ECDraweeView eCDraweeView = promotionCardImageComponent.f;
                    C1886380z4z.LJII.getClass();
                    ImageHelper.LJ(eCDraweeView, str, C612440NtP.LIZIZ("ec_live_promotion_list_flicker_image"), null, null, 120);
                }
            } else {
                promotionCardImageComponent.f.setVisibility(8);
            }
            Long lLIZ = c622520ONb.LIZ();
            if (lLIZ != null) {
                if (lLIZ.longValue() > 0 && model.LIZIZ == UpdateType.UPDATE_EXPOSE) {
                    promotionCardImageComponent.getClass();
                    Long lLIZ2 = c622520ONb.LIZ();
                    if (lLIZ2 != null) {
                        long jLongValue = lLIZ2.longValue();
                        if (promotionCardImageComponent.q == null) {
                            promotionCardImageComponent.q = new Runnable() { // from class: X.0ONZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final PromotionCardImageComponent promotionCardImageComponent2 = promotionCardImageComponent;
                                    ECDraweeView eCDraweeView2 = promotionCardImageComponent2.f;
                                    UIConfigHelper.LIZ(eCDraweeView2, eCDraweeView2, new Runnable() { // from class: X.0ONY
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            List<C622520ONb> listLJFF;
                                            C0ONV c0onv;
                                            promotionCardImageComponent2.f.setVisibility(8);
                                            PromotionCardImageComponent promotionCardImageComponent3 = promotionCardImageComponent2;
                                            C0ONW c0onw = promotionCardImageComponent3.c;
                                            if (c0onw != null && (c0onv = c0onw.LIZ) != null) {
                                                listLJFF = c0onv.LJFF();
                                            } else {
                                                listLJFF = null;
                                            }
                                            UtilityKotlinExtentionsKt.LIZLLL(c0onw, listLJFF, new ALambdaS951S0100000_14(promotionCardImageComponent3, 14));
                                        }
                                    });
                                    promotionCardImageComponent.r.invoke(c622520ONb);
                                }
                            };
                        }
                        C0ONZ c0onz = promotionCardImageComponent.q;
                        if (c0onz != null) {
                            Lazy lazy = UIUtils.LIZ;
                            UIUtils.LIZIZ().postDelayed(c0onz, jLongValue * 1000);
                        }
                        InterfaceC622650ONo interfaceC622650ONo2 = promotionCardImageComponent.b;
                        if (interfaceC622650ONo2 != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo2.LIZIZ()) != null) {
                            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJIIJ(false);
                        }
                    }
                }
            } else if (c622520ONb.LIZJ() != null && (interfaceC622650ONo = promotionCardImageComponent.b) != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2 = interfaceC622650ONo.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2.LJIIJ(true);
            }
        }
        IPromotionUIConfig.Style styleLIZ = model.LIZJ.LIZ(PromotionCardModuleName.ImageAreaIndex);
        if (styleLIZ != null) {
            UIConfigHelper.LIZLLL(((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).g, styleLIZ);
        }
        IPromotionUIConfig.Style styleLIZ2 = model.LIZJ.LIZ(PromotionCardModuleName.ImageAreaStatusTag);
        if (styleLIZ2 != null) {
            UIConfigHelper.LIZLLL(((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).f, styleLIZ2);
        }
        IPromotionUIConfig.Style styleLIZ3 = model.LIZJ.LIZ(PromotionCardModuleName.ImageAreaExplainingBarTip);
        if (styleLIZ3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).d, R.id._1_x_res_0x7f0ab78d)) != null) {
            UIConfigHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, styleLIZ3);
        }
        IPromotionUIConfig.Style styleLIZ4 = model.LIZJ.LIZ(PromotionCardModuleName.ImageAreaExplainingBar);
        if (styleLIZ4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).d, R.id.h3o)) != null) {
            UIConfigHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, styleLIZ4);
        }
        IPromotionUIConfig.Style styleLIZ5 = model.LIZJ.LIZ(PromotionCardModuleName.ImageAreaExplainingBarAnim);
        if (styleLIZ5 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PromotionCardImageComponent) aLambdaS951S0100000_14.l0).d, R.id.h3n);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                UIConfigHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, styleLIZ5);
            }
            return styleLIZ5;
        }
        return null;
    }
}
