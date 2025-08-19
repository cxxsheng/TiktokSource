package kotlin.jvm.internal;

import X.AbstractC1676830td0;
import X.AbstractC1680200tiR;
import X.C01VX;
import X.C01ZO;
import X.C05VC;
import X.C09DR;
import X.C09HI;
import X.C0ME3;
import X.C0OD5;
import X.C0ODC;
import X.C0W7K;
import X.C0YXE;
import X.C1025120cfr;
import X.C1028270ckw;
import X.C1080410e72;
import X.C1121950fC2;
import X.C1355650lGy;
import X.C1366190lXy;
import X.C13S7;
import X.C13YK;
import X.C1400160mQl;
import X.C1561810qdU;
import X.C1603160riB;
import X.C1655810t56;
import X.C1658050t8i;
import X.C1658250t92;
import X.C1658270t94;
import X.C1667410tNo;
import X.C1669080tQV;
import X.C1671240tTz;
import X.C1673790tY6;
import X.C1676140tbt;
import X.C1676970tdE;
import X.C1677800teZ;
import X.C1680210tiS;
import X.C1680220tiT;
import X.C1680230tiU;
import X.C1680240tiV;
import X.C1681930tlE;
import X.C1682790tmc;
import X.C1682970tmu;
import X.C1683250tnM;
import X.C1683300tnR;
import X.C1683340tnV;
import X.C1683440tnf;
import X.C1683700to5;
import X.C1684210tou;
import X.C1684220tov;
import X.C1685860trZ;
import X.C1686610tsm;
import X.C1686710tsw;
import X.C1686890ttE;
import X.C1687180tth;
import X.C1687660tuT;
import X.C1687790tug;
import X.C1688510tvq;
import X.C1688550tvu;
import X.C1688600tvz;
import X.C1688730twC;
import X.C1688740twD;
import X.C1689490txQ;
import X.C1690690tzM;
import X.C1691500u0f;
import X.C1692490u2G;
import X.C1692750u2g;
import X.C1692860u2r;
import X.C1692890u2u;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693360u3f;
import X.C1694290u5A;
import X.C1694300u5B;
import X.C1694330u5E;
import X.C1694610u5g;
import X.C1695730u7U;
import X.C1695870u7i;
import X.C1697090u9g;
import X.C1697760uAl;
import X.C1698890uCa;
import X.C1699010uCm;
import X.C1699040uCp;
import X.C1699090uCu;
import X.C1699630uDm;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1700380uEz;
import X.C1700480uF9;
import X.C1700530uFE;
import X.C1700610uFM;
import X.C1701930uHU;
import X.C19336810eB;
import X.C1972707hK;
import X.C19NQ;
import X.C1B3A;
import X.C1B52;
import X.C1BCM;
import X.C1BGD;
import X.C1BGE;
import X.C2002107m4;
import X.C20073913Zm;
import X.C20123013hh;
import X.C202495145a;
import X.C2034307rG;
import X.C21331418Td;
import X.C21629419e5;
import X.C21629519e6;
import X.C2178271A6s;
import X.C2203401B5j;
import X.C2226908hE;
import X.C2232008i3;
import X.C2337008yz;
import X.C2337208z1;
import X.C2383509Fm;
import X.C2384211IEu;
import X.C281310Ata;
import X.C281320Atb;
import X.C410370FwG;
import X.C500540JdJ;
import X.C503100JhR;
import X.C554420Li1;
import X.C556810Lls;
import X.C774070UHy;
import X.C774080UHz;
import X.C783410UhU;
import X.C834430Wha;
import X.C841900Wtd;
import X.InterfaceC1384330m1E;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684010toa;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1688850twO;
import X.InterfaceC1692830u2o;
import X.InterfaceC1700550uFG;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC2205021BBp;
import X.InterfaceC2238708j8;
import X.InterfaceC409980Fvd;
import X.InterfaceC850420XHp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ProgressBar;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.SweepGiftHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.SlidesProgressPresenter;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.PadResizePresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.StickerTagPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.ad.service.VideoLuminanceService;
import com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bigcard.component.RecUserBigCardFetchCardComponent;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowCardViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.util.FullProductFlowConstant;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.JingxuanAllScenePlayExp;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.MLClickPreRenderSuperResolutionSettings;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaPlayletViewHolder;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.PlayletState;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAbility;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPSpeedControlAbilityModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailDataExtension;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoSpeedPlayMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.panel.LvFeedEpisodeComponent;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.theater.banner.video.BannerVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerTrailerPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lynx.LongVideoPlayerCore;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialogHolder;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.view.RecommendMixListViewHolder;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PlayletIAATaskComponent;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewRouteExp;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire;
import com.ss.android.ugc.aweme.ml.video.channel.event.VideoJumpComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLClickPreLoadVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoInnerPageRebuildSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.MLVInnerComponentExtension;
import com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailMobExt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.QuestionnairePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLSmallCardDetailAnim;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.RouteInnerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.event.RouteType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.ml.video.channel.router.MLChannelSmallCardSharePlayer;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.o.oplayer.client.render.DRenderAbility;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.o.pip.experiment.OPiPCoverOptExperiments;
import com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow;
import com.ss.android.ugc.aweme.o.pip.utils.OPiPKevaUtil;
import com.ss.android.ugc.aweme.payment.ability.PaymentDataRefreshAbility;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideUIConfig;
import com.ss.android.ugc.aweme.payment.autolock.IAPAutoUnlockComponent;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.TagType;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter;
import com.ss.android.ugc.aweme.playlet.common.SeriesTabEnum;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.pocket.PlayletStatus;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$3$1;
import com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SelectUGBarInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0100001_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS506S0200000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C556810Lls c556810Lls, MixListDialogHolder mixListDialogHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c556810Lls;
        this.l1 = mixListDialogHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1355650lGy c1355650lGy, C1683700to5 c1683700to5, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1355650lGy;
        this.l1 = c1683700to5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1658050t8i c1658050t8i, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1658050t8i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1673790tY6 c1673790tY6, LokiComponent lokiComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1673790tY6;
        this.l1 = lokiComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(C1676140tbt c1676140tbt, C1676140tbt c1676140tbt2, Observer<Object> observer) {
        super(1);
        this.$t = observer;
        this.l1 = c1676140tbt;
        this.l0 = c1676140tbt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1682970tmu c1682970tmu, RenderType renderType, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1682970tmu;
        this.l0 = renderType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1687180tth c1687180tth, C1B52 c1b52, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1687180tth;
        this.l1 = c1b52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1688600tvz c1688600tvz, VideoJumpComponent videoJumpComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1688600tvz;
        this.l1 = videoJumpComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1692750u2g c1692750u2g, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1692750u2g;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1698890uCa c1698890uCa, SeriesStructV2 seriesStructV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1698890uCa;
        this.l0 = seriesStructV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1699010uCm c1699010uCm, MixStruct mixStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1699010uCm;
        this.l0 = mixStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(C1699650uDo c1699650uDo, CompilationFlow compilationFlow, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1699650uDo;
        this.l0 = compilationFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(InterfaceC1700550uFG interfaceC1700550uFG, C1700530uFE c1700530uFE, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1700550uFG;
        this.l1 = c1700530uFE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(Activity activity, C1699090uCu c1699090uCu, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c1699090uCu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(View view, MLChannelStaticCardModel mLChannelStaticCardModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = mLChannelStaticCardModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(FragmentActivity fragmentActivity, IAPAutoUnlockComponent iAPAutoUnlockComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = iAPAutoUnlockComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(SlidesProgressPresenter slidesProgressPresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = slidesProgressPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PadResizePresenter padResizePresenter, CommonHorizonStruct commonHorizonStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = padResizePresenter;
        this.l0 = commonHorizonStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(StickerTagPresenter stickerTagPresenter, CommonHorizonStruct commonHorizonStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = stickerTagPresenter;
        this.l0 = commonHorizonStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(VideoLuminanceService videoLuminanceService, VideoLuminanceService videoLuminanceService2, Function1<? super Float, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = videoLuminanceService;
        this.l0 = videoLuminanceService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(BaseFeedStoryListPlayerView baseFeedStoryListPlayerView, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseFeedStoryListPlayerView;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(FeedAggregatedPlayerView feedAggregatedPlayerView, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedAggregatedPlayerView;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(RecUserBigCardFetchCardComponent recUserBigCardFetchCardComponent, C1676970tdE c1676970tdE, int i) {
        super(1);
        this.$t = i;
        this.l1 = recUserBigCardFetchCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(FullProductFlowCardViewHolder fullProductFlowCardViewHolder, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(1);
        this.$t = i;
        this.l1 = fullProductFlowCardViewHolder;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(Observer observer, Observer<Boolean> observer2, C19NQ c19nq) {
        super(1);
        this.$t = c19nq;
        this.l0 = observer;
        this.l1 = observer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(BaseStoryProgressPresenter baseStoryProgressPresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseStoryProgressPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(MediaPlayletViewHolder mediaPlayletViewHolder, SeriesStructV2 seriesStructV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaPlayletViewHolder;
        this.l0 = seriesStructV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(MediaPlayletListViewModel mediaPlayletListViewModel, SeriesStructV2 seriesStructV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaPlayletListViewModel;
        this.l0 = seriesStructV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(VideoSnapshotAbility videoSnapshotAbility, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoSnapshotAbility;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(DetailPagePanelParams detailPagePanelParams, DetailPagePanelParams detailPagePanelParams2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = detailPagePanelParams;
        this.l0 = detailPagePanelParams2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(Aweme aweme, InterfaceC1688850twO interfaceC1688850twO, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = interfaceC1688850twO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(Aweme aweme, AlienCardTemplateComponent alienCardTemplateComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = alienCardTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(Aweme aweme, RecommendMixListViewHolder recommendMixListViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = recommendMixListViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(Aweme aweme, AbsChargeFeedComponent absChargeFeedComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = absChargeFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(CleanModePresenter cleanModePresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = cleanModePresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(KeepBgPlayComponent keepBgPlayComponent, C1671240tTz c1671240tTz, int i) {
        super(1);
        this.$t = i;
        this.l0 = keepBgPlayComponent;
        this.l1 = c1671240tTz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(QuestionAnswerDetailBottomSheet questionAnswerDetailBottomSheet, C05VC c05vc, int i) {
        super(1);
        this.$t = i;
        this.l1 = questionAnswerDetailBottomSheet;
        this.l0 = c05vc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(OVideoSpeedPlayMobPresenter oVideoSpeedPlayMobPresenter, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = oVideoSpeedPlayMobPresenter;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter, C1683300tnR c1683300tnR, int i) {
        super(1);
        this.$t = i;
        this.l0 = landscapePiPBgPlayPresenter;
        this.l1 = c1683300tnR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LandscapePiPPresenter landscapePiPPresenter, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapePiPPresenter;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter, C1683340tnV c1683340tnV, int i) {
        super(1);
        this.$t = i;
        this.l0 = landscapeKeepBgPlayPresenter;
        this.l1 = c1683340tnV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LvFeedEpisodeComponent lvFeedEpisodeComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = lvFeedEpisodeComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(BannerVideoPresenter bannerVideoPresenter, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = bannerVideoPresenter;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(BannerTrailerPresenterV2 bannerTrailerPresenterV2, BannerTrailerPresenterV2 bannerTrailerPresenterV22, HashMap<String, Object> map) {
        super(1);
        this.$t = map;
        this.l1 = bannerTrailerPresenterV2;
        this.l0 = bannerTrailerPresenterV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(RecommendVideoPresenterV2 recommendVideoPresenterV2, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendVideoPresenterV2;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(TheaterFeedViewModel theaterFeedViewModel, LoadType loadType, int i) {
        super(1);
        this.$t = i;
        this.l1 = theaterFeedViewModel;
        this.l0 = loadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(EntVideoPlayer entVideoPlayer, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = entVideoPlayer;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LongVideoPlayerCore longVideoPlayerCore, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = longVideoPlayerCore;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(MixListDialogHolder mixListDialogHolder, C556810Lls c556810Lls, int i) {
        super(1);
        this.$t = i;
        this.l1 = mixListDialogHolder;
        this.l0 = c556810Lls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(CompilationDialogFragment compilationDialogFragment, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = compilationDialogFragment;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(SegmentPresenter segmentPresenter, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = segmentPresenter;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PlayletIAATaskComponent playletIAATaskComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletIAATaskComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PlayableVideoCardHolder playableVideoCardHolder, MLChannelPlayableCardModel mLChannelPlayableCardModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = playableVideoCardHolder;
        this.l0 = mLChannelPlayableCardModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(VideoJumpComponent videoJumpComponent, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoJumpComponent;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(QuestionnairePresenter questionnairePresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = questionnairePresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(RouteInnerPresenter routeInnerPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = routeInnerPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(DRenderAbility dRenderAbility, InterfaceC20093313cu interfaceC20093313cu, int i) {
        super(1);
        this.$t = i;
        this.l1 = dRenderAbility;
        this.l0 = interfaceC20093313cu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(DRenderAbility dRenderAbility, InterfaceC20176913qO interfaceC20176913qO, int i) {
        super(1);
        this.$t = i;
        this.l1 = dRenderAbility;
        this.l0 = interfaceC20176913qO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(DRenderAbility dRenderAbility, DRenderAbility dRenderAbility2, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = dRenderAbility;
        this.l0 = dRenderAbility2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(DClientConfig.BuilderDSL builderDSL, InterfaceC2205021BBp interfaceC2205021BBp, int i) {
        super(1);
        this.$t = i;
        this.l1 = builderDSL;
        this.l0 = interfaceC2205021BBp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(DClientConfig.BuilderDSL builderDSL, VideoPlayerPresenter videoPlayerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = builderDSL;
        this.l1 = videoPlayerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(OFullScreenPresenter oFullScreenPresenter, C1683440tnf c1683440tnf, int i) {
        super(1);
        this.$t = i;
        this.l1 = oFullScreenPresenter;
        this.l0 = c1683440tnf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(OPiPService oPiPService, C1683250tnM c1683250tnM, int i) {
        super(1);
        this.$t = i;
        this.l1 = oPiPService;
        this.l0 = c1683250tnM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PaymentDataRefreshAbility paymentDataRefreshAbility, C1692860u2r c1692860u2r, int i) {
        super(1);
        this.$t = i;
        this.l1 = paymentDataRefreshAbility;
        this.l0 = c1692860u2r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(AbsChargeFeedComponent absChargeFeedComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = absChargeFeedComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(AbsPaymentRefreshComponent absPaymentRefreshComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = absPaymentRefreshComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PinchSubtitlePresenter pinchSubtitlePresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = pinchSubtitlePresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(SeriesViewModel seriesViewModel, SeriesViewModel seriesViewModel2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = seriesViewModel;
        this.l0 = seriesViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(AnnieXPocketRegister annieXPocketRegister, SeriesViewModel seriesViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = annieXPocketRegister;
        this.l0 = seriesViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PlayletPlayIAAPageTask playletPlayIAAPageTask, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletPlayIAAPageTask;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(PlayletPlayIAAPageTask playletPlayIAAPageTask, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletPlayIAAPageTask;
        this.l0 = aweme;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C1603160riB c1603160riB = ((SweepGiftHelper) aLambdaS506S0200000_33.l1).LIZ;
        Intrinsics.checkNotNull(bitmap);
        c1603160riB.LIZ(bitmap);
        ((SweepGiftHelper) aLambdaS506S0200000_33.l1).LIZ.LIZJ((Function0) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        List<Runnable> list = ((VideoSnapshotAbility) aLambdaS506S0200000_33.l1).LJI;
        Runnable runnable = (Runnable) aLambdaS506S0200000_33.l0;
        Intrinsics.checkNotNull(runnable);
        ((ArrayList) list).add(runnable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C2CardContext it = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1677800teZ.LIZIZ((DetailPagePanelParams) aLambdaS506S0200000_33.l1, it, (HashMap) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C2CardContext it = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1677800teZ.LIZ((DetailPagePanelParams) aLambdaS506S0200000_33.l1, it, (HashMap) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((CleanModePresenter) aLambdaS506S0200000_33.l1).c0((View) aLambdaS506S0200000_33.l0, ((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((Observer) aLambdaS506S0200000_33.l0).onChanged(Boolean.valueOf(((C19NQ) aLambdaS506S0200000_33.l1).LLJZ().Bl1()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        if (((C1676140tbt) aLambdaS506S0200000_33.l1).getQuery().isVisible()) {
            ((Observer) aLambdaS506S0200000_33.l0).onChanged(obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Throwable th = (Throwable) obj;
        C2178271A6s.LJ("enter_compilation_list", th, null, null, 0, null, null, 124);
        ((CompilationFlow) aLambdaS506S0200000_33.l1).B = false;
        ((Function1) aLambdaS506S0200000_33.l0).invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        if (!BaseDataFlowViewModel.this.q) {
            ((MixListDialogHolder) aLambdaS506S0200000_33.l1).LJII.LIZIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompilationDialogFragment) aLambdaS506S0200000_33.l1).openDownloadPage((Context) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SegmentPresenter) aLambdaS506S0200000_33.l1).LJ(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SegmentPresenter) aLambdaS506S0200000_33.l1).LJ(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        float fFloatValue;
        Float f = (Float) obj;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = ((VideoLuminanceService) aLambdaS506S0200000_33.l1).LIZIZ;
        }
        ((Function1) aLambdaS506S0200000_33.l0).invoke(Float.valueOf(fFloatValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoSurfaceHolder videoSurfaceHolder = ((DRenderAbility) aLambdaS506S0200000_33.l1).g;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJ((InterfaceC20176913qO) aLambdaS506S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoSurfaceHolder videoSurfaceHolder = ((DRenderAbility) aLambdaS506S0200000_33.l1).g;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIIIZZ((InterfaceC20093313cu) aLambdaS506S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        View view;
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoSurfaceHolder videoSurfaceHolder = ((DRenderAbility) aLambdaS506S0200000_33.l1).g;
        if (videoSurfaceHolder != null) {
            view = videoSurfaceHolder.getView();
        } else {
            view = null;
        }
        C0ODC.LIZIZ(view, (Function1) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoSurfaceHolder videoSurfaceHolder = ((DRenderAbility) aLambdaS506S0200000_33.l1).g;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJII((InterfaceC20176913qO) aLambdaS506S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final OFullScreenPresenter oFullScreenPresenter = (OFullScreenPresenter) aLambdaS506S0200000_33.l1;
        final C1683440tnf c1683440tnf = (C1683440tnf) aLambdaS506S0200000_33.l0;
        TimonTransmit.android_view_View_post(it, new Runnable() { // from class: X.0tra
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Animator animator;
                Animator animator2;
                C1683440tnf c1683440tnfLIZ;
                float fIntValue;
                int i;
                OFullScreenPresenter oFullScreenPresenter2 = oFullScreenPresenter;
                ViewGroup viewGroup = it;
                C1683440tnf c1683440tnf2 = c1683440tnf;
                InterfaceC1684060tof interfaceC1684060tof = oFullScreenPresenter2.c;
                int i2 = 0;
                if (interfaceC1684060tof != null && (c1683440tnfLIZ = interfaceC1684060tof.LIZ()) != null) {
                    if (Integer.valueOf(c1683440tnf2.LIZIZ).intValue() > 0) {
                        fIntValue = r1.intValue() / c1683440tnf2.LIZ;
                    } else {
                        fIntValue = 0.0f;
                    }
                    float f = c1683440tnfLIZ.LIZJ;
                    if (f > fIntValue) {
                        i = c1683440tnf2.LIZIZ;
                    } else {
                        i = (int) (c1683440tnf2.LIZ * f);
                    }
                    oFullScreenPresenter2.d = i / viewGroup.getWidth();
                }
                final OFullScreenPresenter oFullScreenPresenter3 = oFullScreenPresenter;
                final C1683440tnf c1683440tnf3 = c1683440tnf;
                final View[] viewArr = {oFullScreenPresenter3.getQuery().find(R.id.sm7).viewNullable(), oFullScreenPresenter.getQuery().find(R.id.smr).viewNullable()};
                if (oFullScreenPresenter3.b != null) {
                    Animator animator3 = oFullScreenPresenter3.g;
                    if (animator3 != null && animator3.isRunning() && (animator2 = oFullScreenPresenter3.g) != null) {
                        animator2.cancel();
                    }
                    Animator animator4 = oFullScreenPresenter3.h;
                    if (animator4 != null && animator4.isRunning() && (animator = oFullScreenPresenter3.h) != null) {
                        animator.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    oFullScreenPresenter3.b.getClass();
                    valueAnimatorOfFloat.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter$enterLandscape$1$1
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationCancel(animation);
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 494));
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 495));
                            }
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter$enterLandscape$1$2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            float animatedFraction = it2.getAnimatedFraction();
                            float f2 = 1;
                            float f3 = f2 - ((f2 - oFullScreenPresenter3.d) * animatedFraction);
                            for (View view : viewArr) {
                                if (view != null) {
                                    view.setScaleX(f3);
                                    view.setScaleY(f3);
                                    view.setRotation(90.0f * animatedFraction);
                                }
                            }
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS25S0100001_33(c1683440tnf3, animatedFraction, 0));
                            }
                        }
                    });
                    oFullScreenPresenter3.g = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                } else {
                    do {
                        View view = viewArr[i2];
                        if (view != null) {
                            view.setScaleX(oFullScreenPresenter3.d);
                            view.setScaleY(oFullScreenPresenter3.d);
                            view.setRotation(90.0f);
                        }
                        i2++;
                    } while (i2 < 2);
                }
                C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                if (c1685860trZ != null) {
                    c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 496));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        final ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final OFullScreenPresenter oFullScreenPresenter = (OFullScreenPresenter) aLambdaS506S0200000_33.l1;
        final C1683440tnf c1683440tnf = (C1683440tnf) aLambdaS506S0200000_33.l0;
        TimonTransmit.android_view_View_post(it, new Runnable() { // from class: X.0trb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Animator animator;
                Animator animator2;
                C1683440tnf c1683440tnfLIZ;
                int i;
                OFullScreenPresenter oFullScreenPresenter2 = oFullScreenPresenter;
                ViewGroup viewGroup = it;
                C1683440tnf c1683440tnf2 = c1683440tnf;
                InterfaceC1684060tof interfaceC1684060tof = oFullScreenPresenter2.c;
                if (interfaceC1684060tof != null && (c1683440tnfLIZ = interfaceC1684060tof.LIZ()) != null) {
                    float f = c1683440tnf2.LIZJ;
                    float f2 = c1683440tnfLIZ.LIZJ;
                    if (f2 > f) {
                        i = c1683440tnf2.LIZ;
                    } else {
                        i = (int) (c1683440tnf2.LIZIZ * f2);
                    }
                    oFullScreenPresenter2.e = i / viewGroup.getWidth();
                }
                final OFullScreenPresenter oFullScreenPresenter3 = oFullScreenPresenter;
                final C1683440tnf c1683440tnf3 = c1683440tnf;
                int i2 = 0;
                final View[] viewArr = {oFullScreenPresenter3.getQuery().find(R.id.sm7).viewNullable(), oFullScreenPresenter.getQuery().find(R.id.smr).viewNullable()};
                if (oFullScreenPresenter3.b != null) {
                    Animator animator3 = oFullScreenPresenter3.g;
                    if (animator3 != null && animator3.isRunning() && (animator2 = oFullScreenPresenter3.g) != null) {
                        animator2.cancel();
                    }
                    Animator animator4 = oFullScreenPresenter3.h;
                    if (animator4 != null && animator4.isRunning() && (animator = oFullScreenPresenter3.h) != null) {
                        animator.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    oFullScreenPresenter3.b.getClass();
                    valueAnimatorOfFloat.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter$enterPortrait$1$1
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationCancel(animation);
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 497));
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 498));
                            }
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter$enterPortrait$1$2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                            float animatedFraction = it2.getAnimatedFraction();
                            float f3 = 1;
                            float f4 = f3 - ((f3 - oFullScreenPresenter3.e) * animatedFraction);
                            for (View view : viewArr) {
                                if (view != null) {
                                    view.setScaleX(f4);
                                    view.setScaleY(f4);
                                }
                            }
                            C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                            if (c1685860trZ != null) {
                                c1685860trZ.LLJJ(new ALambdaS25S0100001_33(c1683440tnf3, animatedFraction, 1));
                            }
                        }
                    });
                    oFullScreenPresenter3.g = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                } else {
                    do {
                        View view = viewArr[i2];
                        if (view != null) {
                            view.setScaleX(oFullScreenPresenter3.e);
                            view.setScaleY(oFullScreenPresenter3.e);
                        }
                        i2++;
                    } while (i2 < 2);
                }
                C1685860trZ c1685860trZ = oFullScreenPresenter3.f;
                if (c1685860trZ != null) {
                    c1685860trZ.LLJJ(new ALambdaS917S0100000_33(c1683440tnf3, 499));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((AbsPaymentRefreshComponent) aLambdaS506S0200000_33.l1).j.LJ((Aweme) aLambdaS506S0200000_33.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((PlayletPlayIAAPageTask) aLambdaS506S0200000_33.l1).LIZLLL((Aweme) aLambdaS506S0200000_33.l0, ((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((PlayletPlayIAAPageTask) aLambdaS506S0200000_33.l1).LIZLLL((Aweme) aLambdaS506S0200000_33.l0, ((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C19336810eB.LIZ(aweme);
        StringBuilderCache.get().append("fetchCard: scene=");
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IECInflowFullProductCard iECInflowFullProductCard = ((FullProductFlowCardViewHolder) aLambdaS506S0200000_33.l1).b;
        if (iECInflowFullProductCard != null) {
            Lazy lazy = FullProductFlowConstant.LIZ;
            iECInflowFullProductCard.setProductCardHeightAndStatus(FullProductFlowConstant.LIZ(((InterfaceC1659530tB6) aLambdaS506S0200000_33.l0).getActivityP()), zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("error_code", ((C1673790tY6) aLambdaS506S0200000_33.l0).LIZ);
        it.put("error_msg", ((C1673790tY6) aLambdaS506S0200000_33.l0).LIZJ);
        ((LokiComponent) aLambdaS506S0200000_33.l1).LJJLIIIJJIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        AnnieXLynxView annieXLynxView = (AnnieXLynxView) obj;
        MobTracker.INSTANCE.getClass();
        Map mutableMap = null;
        Map mapLJII = MobTracker.LJII(null, "playlet", false);
        if (mapLJII != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(mapLJII);
        }
        HashMap<String, String> logParam = ((PocketVideoListDialog) aLambdaS506S0200000_33.l1).getLogParam();
        if (logParam != null && mutableMap != null) {
            mutableMap.putAll(logParam);
        }
        if (annieXLynxView != null) {
            annieXLynxView.updateData(FormatExtensionKtKt.toJSONString(mutableMap));
            ((PocketVideoListDialog) aLambdaS506S0200000_33.l1).onFirstScreen((SeriesTabEnum) aLambdaS506S0200000_33.l0, annieXLynxView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        C1682970tmu c1682970tmu = (C1682970tmu) aLambdaS506S0200000_33.l1;
        if (c1682970tmu.q) {
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = c1682970tmu.f;
            int mAwemeIndex = c1682970tmu.getMAwemeIndex();
            hunterDataManager.getClass();
            ISimPlayer iSimPlayerLIZLLL = HunterDataManager.LIZLLL(mAwemeIndex, str);
            generalConfig.LJFF = iSimPlayerLIZLLL;
            ((C1682970tmu) aLambdaS506S0200000_33.l1).x = iSimPlayerLIZLLL;
        }
        generalConfig.LJI = (RenderType) aLambdaS506S0200000_33.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String str;
        HunterContainerView hunterContainerView = (HunterContainerView) obj;
        Aweme aweme = (Aweme) aLambdaS506S0200000_33.l0;
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        ((AlienCardTemplateComponent) aLambdaS506S0200000_33.l1).LJLLJ(str, "onPreCreateView", hunterContainerView, aweme);
        AbstractC1676830td0 abstractC1676830td0 = ((AlienCardTemplateComponent) aLambdaS506S0200000_33.l1).k.get(str);
        if (abstractC1676830td0 != null) {
            abstractC1676830td0.onPreCreateView(hunterContainerView, (Aweme) aLambdaS506S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Map<String, String> mapLJII;
        EventMapBuilder builder = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Aweme aweme = (Aweme) aLambdaS506S0200000_33.l0;
        if (aweme != null && C1697090u9g.LJIIJJI(aweme) && (mapLJII = C1697090u9g.LJII(((InterfaceC1688850twO) aLambdaS506S0200000_33.l1).getEventType(), "click_landscape", null, (Aweme) aLambdaS506S0200000_33.l0, null, Boolean.FALSE)) != null) {
            builder.appendParam(mapLJII);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        AwemeListResp awemeListResp = (AwemeListResp) obj;
        List<Aweme> awemeList = awemeListResp.getAwemeList();
        if (awemeList != null && !awemeList.isEmpty()) {
            InterfaceC850420XHp shareModel = ((LvFeedEpisodeComponent) aLambdaS506S0200000_33.l1).getShareModel();
            String strLJIIZILJ = C1695730u7U.LJIIZILJ((Aweme) aLambdaS506S0200000_33.l0);
            Intrinsics.checkNotNull(awemeListResp);
            shareModel.jK(strLJIIZILJ, awemeListResp);
        } else {
            ALog.e("LvFeedEpisodeComponent", "preloadNextAwemeList success, but awemeList is empty");
        }
        ((LvFeedEpisodeComponent) aLambdaS506S0200000_33.l1).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        InterfaceC1685040tqF buildUrl = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(buildUrl, "$this$buildUrl");
        buildUrl.setMute(((BannerTrailerPresenterV2) aLambdaS506S0200000_33.l1).k.a.getValue().booleanValue());
        buildUrl.setLoop(true);
        buildUrl.setSubTag("theater_banner");
        buildUrl.LJJIFFI((HashMap) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ImageUrlStruct urlStruct;
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CommonHorizonStruct commonHorizonStruct = (CommonHorizonStruct) aLambdaS506S0200000_33.l0;
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            ((PadResizePresenter) aLambdaS506S0200000_33.l1).LJIIIZ(urlStruct.width, urlStruct.height);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        if (!BaseDataFlowViewModel.this.q) {
            ((MixListDialogHolder) aLambdaS506S0200000_33.l1).LJII.LIZIZ(false);
        }
        if (!BaseDataFlowViewModel.this.r) {
            ((MixListDialogHolder) aLambdaS506S0200000_33.l1).LJII.setEnableRefresh(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((StickerTagPresenter) aLambdaS506S0200000_33.l1).LJIIJJI()) {
            ((StickerTagPresenter) aLambdaS506S0200000_33.l1).LJIIJ((CommonHorizonStruct) aLambdaS506S0200000_33.l0);
            ((StickerTagPresenter) aLambdaS506S0200000_33.l1).LJIIIZ((CommonHorizonStruct) aLambdaS506S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        long j;
        C1699650uDo mix = (C1699650uDo) obj;
        Intrinsics.checkNotNullParameter(mix, "mix");
        C1699630uDm c1699630uDm = mix.LIZJ;
        String str = c1699630uDm.LIZ;
        MixVideoParam mixVideoParam = ((CompilationInnerPageFragment) aLambdaS506S0200000_33.l1).P0;
        if (mixVideoParam != null) {
            j = mixVideoParam.enterEpisode;
        } else {
            j = 1;
        }
        return new CompilationFlow(str, null, j, (List) aLambdaS506S0200000_33.l0, c1699630uDm, 0 == true ? 1 : 0, 34);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Intrinsics.checkNotNullParameter((C1687790tug) obj, "<unused var>");
        ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS506S0200000_33.l0, R.id.c5v);
        if (progressBar != null) {
            progressBar.setProgress(((MLChannelStaticCardModel) aLambdaS506S0200000_33.l1).b);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        C1686710tsw it = (C1686710tsw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0YXE c0yxeP2 = ((PlayableVideoCardHolder) aLambdaS506S0200000_33.l1).p2();
        if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.a) != null) {
            qArchLiveData.postValue(Boolean.valueOf(((MLChannelPlayableCardModel) aLambdaS506S0200000_33.l0).b));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C2034307rG result = (C2034307rG) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((InterfaceC1700550uFG) aLambdaS506S0200000_33.l0).LIZIZ();
        ((C1700530uFE) aLambdaS506S0200000_33.l1).j.wM(new C1700610uFM(result.LIZ, result.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC1700550uFG) aLambdaS506S0200000_33.l0).LIZIZ();
        ((C1700530uFE) aLambdaS506S0200000_33.l1).j.wM(new C1700610uFM(null, 0L));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        PlayletStatus playletStatus = (PlayletStatus) obj;
        if (playletStatus == PlayletStatus.OFFLINE || playletStatus == PlayletStatus.BLACKLISTED) {
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aLambdaS506S0200000_33.l1;
            View view = (View) aLambdaS506S0200000_33.l0;
            Intrinsics.checkNotNull(playletStatus);
            List<Aweme> listLLLJL = seriesVideoPlayDetailPageFragment.u.LLLJL();
            if ((listLLLJL == null || listLLLJL.size() <= 0) && seriesVideoPlayDetailPageFragment.c != null && seriesVideoPlayDetailPageFragment.getActivity() != null) {
                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS307S0300000_33(playletStatus, seriesVideoPlayDetailPageFragment, view, 12));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        SeriesStructV2 seriesStructV2 = (SeriesStructV2) obj;
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aLambdaS506S0200000_33.l1;
        seriesVideoPlayDetailPageFragment.b1 = seriesStructV2;
        if (seriesVideoPlayDetailPageFragment.g1 == null && seriesStructV2 != null && seriesStructV2.seriesInteractive != null) {
            seriesVideoPlayDetailPageFragment.g1 = seriesStructV2;
        }
        seriesVideoPlayDetailPageFragment.JW(seriesStructV2);
        ((SeriesVideoPlayDetailPageFragment) aLambdaS506S0200000_33.l1).KW((View) aLambdaS506S0200000_33.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        boolean z;
        Aweme aweme = (Aweme) obj;
        String aid2 = aweme.getAid();
        FeedParam feedParam = ((SeriesViewModel) aLambdaS506S0200000_33.l1).x;
        if (feedParam != null) {
            aid = feedParam.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && !Intrinsics.areEqual(aweme.getSeriesId(), ((Ref.ObjectRef) aLambdaS506S0200000_33.l0).element)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        generalConfig.LIZIZ = R.id.cz6;
        generalConfig.LJI = RenderType.FIT_CROP;
        ((DClientConfig.BuilderDSL) aLambdaS506S0200000_33.l0).LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(56));
        ((DClientConfig.BuilderDSL) aLambdaS506S0200000_33.l0).LJ(AFLambdaS391S0000000_33.get$arr$(57));
        String value = ((VideoPlayerPresenter) aLambdaS506S0200000_33.l1).getPageContext().getScene().getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        generalConfig.LJIIIZ = value;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        generalConfig.LIZIZ = R.id.cz6;
        generalConfig.LJI = RenderType.FIT_CROP;
        ((DClientConfig.BuilderDSL) aLambdaS506S0200000_33.l1).LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(60));
        ((DClientConfig.BuilderDSL) aLambdaS506S0200000_33.l1).LJ(AFLambdaS391S0000000_33.get$arr$(61));
        String value = ((InterfaceC2205021BBp) aLambdaS506S0200000_33.l0).getScene().getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        generalConfig.LJIIIZ = value;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ISimPlayer iSimPlayerLJI;
        String aid;
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        VideoItemParams videoItemParams = ((IFeedViewHolder) aLambdaS506S0200000_33.l1).getVideoItemParams();
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || (iSimPlayerLJI = feedPlayerContext.LJIIJJI()) == null) {
            iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        }
        generalConfig.LJFF = iSimPlayerLJI;
        Aweme aweme = (Aweme) aLambdaS506S0200000_33.l0;
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        generalConfig.LJII = aid;
        Aweme aweme2 = (Aweme) aLambdaS506S0200000_33.l0;
        if (aweme2 != null) {
            desc = aweme2.getDesc();
        }
        generalConfig.LJIIIIZZ = desc;
        VideoItemParams videoItemParams2 = ((IFeedViewHolder) aLambdaS506S0200000_33.l1).getVideoItemParams();
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "default";
        }
        generalConfig.LJIIIZ = eventType;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QuestionAnswerDetailViewModel detailModel = ((QuestionAnswerDetailBottomSheet) aLambdaS506S0200000_33.l1).getDetailModel();
        if (detailModel != null) {
            Context context = ((C05VC) aLambdaS506S0200000_33.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = ((QuestionAnswerDetailBottomSheet) aLambdaS506S0200000_33.l1).enterFrom;
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setAid(it.getAid());
            detailFeedParam.setEnterFrom("wenda_detail");
            detailFeedParam.setPreviousPage(str);
            HashMap<String, String> logExtra = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
            logExtra.put("enter_from", detailFeedParam.getEnterFrom());
            HashMap<String, String> logExtra2 = detailFeedParam.logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra2, "logExtra");
            logExtra2.put("previous_page", detailFeedParam.getPreviousPage());
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.dataExtension(QuestionAnswerDetailDataExtension.class, detailModel);
            detailFeedRouterBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C09DR player;
        Pair pair = (Pair) obj;
        InterfaceC1684230tow interfaceC1684230tow = ((OVideoSpeedPlayMobPresenter) aLambdaS506S0200000_33.l1).h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && player.LLIZLLLIL(((LandscapeFeedItem) aLambdaS506S0200000_33.l0).getId())) {
            ((OVideoSpeedPlayMobPresenter) aLambdaS506S0200000_33.l1).LLLIILIL();
            ((OVideoSpeedPlayMobPresenter) aLambdaS506S0200000_33.l1).v = System.currentTimeMillis();
        }
        ((OVideoSpeedPlayMobPresenter) aLambdaS506S0200000_33.l1).w = ((Number) pair.getFirst()).floatValue();
        ((OVideoSpeedPlayMobPresenter) aLambdaS506S0200000_33.l1).x = ((Number) pair.getSecond()).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        ((LandscapePiPPresenter) aLambdaS506S0200000_33.l1).U().K.setValue(Boolean.FALSE);
        LandscapeActivityVM landscapeActivityVMV = ((LandscapePiPPresenter) aLambdaS506S0200000_33.l1).V();
        Aweme aweme = ((LandscapeFeedItem) aLambdaS506S0200000_33.l0).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        landscapeActivityVMV.getClass();
        landscapeActivityVMV.w4.remove(aid);
        AbstractDialog abstractDialog = ((LandscapePiPPresenter) aLambdaS506S0200000_33.l1).o;
        if (abstractDialog != null) {
            abstractDialog.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        int iLongValue;
        EpisodeInfoStructNew episodeInfoStruct;
        String str;
        InterfaceC1685040tqF buildDashStr = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(buildDashStr, "$this$buildDashStr");
        buildDashStr.setMute(((BannerVideoPresenter) aLambdaS506S0200000_33.l1).k.a.getValue().booleanValue());
        Long l = (Long) aLambdaS506S0200000_33.l0;
        if (l != null) {
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 0;
        }
        buildDashStr.LJJJJL(iLongValue);
        buildDashStr.setLoop(true);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "theater_banner");
        BlockItem blockItem = ((BannerVideoPresenter) aLambdaS506S0200000_33.l1).f11137m;
        String albumId = null;
        if (blockItem != null) {
            albumId = blockItem.getAlbumId();
        }
        String str2 = "";
        if (albumId == null) {
            albumId = "";
        }
        pairArr[1] = TuplesKt.to("album_id", albumId);
        BlockItem blockItem2 = ((BannerVideoPresenter) aLambdaS506S0200000_33.l1).f11137m;
        if (blockItem2 != null && (episodeInfoStruct = blockItem2.getEpisodeInfoStruct()) != null && (str = episodeInfoStruct.episodeId) != null) {
            str2 = str;
        }
        pairArr[2] = TuplesKt.to("episode_id", str2);
        buildDashStr.LJJIFFI(MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String str;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJJL(((LongVideoPlayerCore) aLambdaS506S0200000_33.l1).getDataProvider().LIZJ);
        build.setLoop(((LongVideoPlayerCore) aLambdaS506S0200000_33.l1).getDataProvider().LJFF);
        if (C1693080u3D.LIZLLL((Aweme) aLambdaS506S0200000_33.l0)) {
            str = "long_video_iap";
        } else if (C1693080u3D.LJIIJ((Aweme) aLambdaS506S0200000_33.l0)) {
            str = "long_video_iaa";
        } else {
            str = "long_video";
        }
        build.setTag(str);
        build.setSubTag(((LongVideoPlayerCore) aLambdaS506S0200000_33.l1).getSubTag());
        build.LJIILJJIL(true);
        build.LJJIFFI(C1695730u7U.LJIILL((Aweme) aLambdaS506S0200000_33.l0, "homepage_card"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        LinearLayoutManager linearLayoutManager;
        Aweme value = ((MixListDialogHolder) aLambdaS506S0200000_33.l1).LIZ().c.getValue();
        if (value != null && (mixInfo = value.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            long j = mixStatisStruct.currentEpisode;
            C556810Lls c556810Lls = (C556810Lls) aLambdaS506S0200000_33.l0;
            MixListDialogHolder mixListDialogHolder = (MixListDialogHolder) aLambdaS506S0200000_33.l1;
            Integer numJl1 = c556810Lls.Jl1(j);
            if (numJl1 != null) {
                int iIntValue = numJl1.intValue();
                RecyclerView.LayoutManager layoutManager = mixListDialogHolder.LJFF.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(Math.max(iIntValue, 0), 0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, ((Aweme) aLambdaS506S0200000_33.l0).getAid())) {
            RecommendMixListViewHolder recommendMixListViewHolder = (RecommendMixListViewHolder) aLambdaS506S0200000_33.l1;
            View view = recommendMixListViewHolder.a;
            if (recommendMixListViewHolder.d.LJII) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06001d);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF");
            }
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        } else {
            ((RecommendMixListViewHolder) aLambdaS506S0200000_33.l1).a.setBackgroundColor(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((PlayletIAATaskComponent) aLambdaS506S0200000_33.l1).h;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        ((PlayletIAATaskComponent) aLambdaS506S0200000_33.l1).h = null;
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ad charge success ");
            sb.append(((Aweme) aLambdaS506S0200000_33.l0).getAid());
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ad charge fail ");
            sb2.append(((Aweme) aLambdaS506S0200000_33.l0).getAid());
            StringBuilderCache.release(sb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        RelatedVideoPlaySharedInfo lastAwemePlayInfo = (RelatedVideoPlaySharedInfo) obj;
        Intrinsics.checkNotNullParameter(lastAwemePlayInfo, "lastAwemePlayInfo");
        String aid = lastAwemePlayInfo.getAid();
        if (aid != null) {
            if (Intrinsics.areEqual(aid, ((C1688600tvz) aLambdaS506S0200000_33.l0).LIZ.getAid())) {
                ((VideoJumpComponent) aLambdaS506S0200000_33.l1).LJJ(((C1688600tvz) aLambdaS506S0200000_33.l0).LIZ);
            }
            Long position = lastAwemePlayInfo.getPosition();
            if (position != null) {
                ((VideoJumpComponent) aLambdaS506S0200000_33.l1).LJIIIIZZ().wM(new C1686890ttE(aid, (int) position.longValue()));
                C2203401B5j.LIZIZ("related");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme aweme;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str = (String) obj;
        Aweme aweme2 = ((QuestionnairePresenter) aLambdaS506S0200000_33.l1).getAweme();
        String aid = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, str) && (aweme = ((QuestionnairePresenter) aLambdaS506S0200000_33.l1).getAweme()) != null && aweme.questionnaire != null) {
            View view = (View) aLambdaS506S0200000_33.l0;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kwc)) != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                View view2 = (View) aLambdaS506S0200000_33.l0;
                if (view2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qjw)) != null) {
                    QuestionnairePresenter questionnairePresenter = (QuestionnairePresenter) aLambdaS506S0200000_33.l1;
                    questionnairePresenter.b = new DoubleColumnQuestionnaire(viewGroup);
                    DoubleColumnQuestionnaire doubleColumnQuestionnaire = questionnairePresenter.b;
                    if (doubleColumnQuestionnaire != null) {
                        doubleColumnQuestionnaire.LIZ(questionnairePresenter.getAweme(), new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C1701930uHU state = (C1701930uHU) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZJ.size() >= 2) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) state.LIZJ);
            if (mutableList.size() >= 3 && (mutableList.get(2) instanceof C1700480uF9) && C2384211IEu.LIZIZ.LJ()) {
                mutableList.remove(2);
            }
            mutableList.add(2, new C1700480uF9(((C1687180tth) aLambdaS506S0200000_33.l0).LIZIZ));
            ((C1B52) aLambdaS506S0200000_33.l1).wM(new C1B3A(mutableList));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ArrayList arrayList = new ArrayList();
        List<InterfaceC1692830u2o> list = ((PaymentDataRefreshAbility) aLambdaS506S0200000_33.l1).LIZ;
        C1692860u2r c1692860u2r = (C1692860u2r) aLambdaS506S0200000_33.l0;
        boolean z = false;
        for (InterfaceC1692830u2o interfaceC1692830u2o : list) {
            arrayList.addAll(interfaceC1692830u2o.LIZIZ(c1692860u2r));
            if (Intrinsics.areEqual(interfaceC1692830u2o.getEnterFrom(), "others_homepage")) {
                z = true;
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.distinct(arrayList));
        if (mutableList.size() > 0) {
            ((PaymentDataRefreshAbility) aLambdaS506S0200000_33.l1).LJIIIIZZ(0, mutableList);
            if (!z) {
                EventBusWrapper.post(new C503100JhR());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        if (Intrinsics.areEqual((String) obj, String.valueOf(((FragmentActivity) aLambdaS506S0200000_33.l0).hashCode()))) {
            Aweme currentAweme = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).getCurrentAweme();
            VideoItemParams videoItemParams = null;
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN);
            C1692890u2u c1692890u2u = (C1692890u2u) ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).n.getValue();
            Aweme currentAweme2 = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).getCurrentAweme();
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS506S0200000_33.l0;
            FeedParam paramP = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).a.getParamP();
            IFeedViewHolder currentViewHolderP = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                videoItemParams = currentViewHolderP.getVideoItemParams();
            }
            c1692890u2u.LIZ(currentAweme2, fragmentActivity, paramP, false, null, null, videoItemParams, AFLambdaS331S0000000_33.get$arr$(669));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        if (Intrinsics.areEqual((String) obj, String.valueOf(((FragmentActivity) aLambdaS506S0200000_33.l0).hashCode()))) {
            Aweme currentAweme = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).getCurrentAweme();
            VideoItemParams videoItemParams = null;
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN);
            C1692890u2u c1692890u2u = (C1692890u2u) ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).n.getValue();
            Aweme currentAweme2 = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).getCurrentAweme();
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS506S0200000_33.l0;
            FeedParam paramP = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).a.getParamP();
            IFeedViewHolder currentViewHolderP = ((IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1).a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                videoItemParams = currentViewHolderP.getVideoItemParams();
            }
            c1692890u2u.LIZ(currentAweme2, fragmentActivity, paramP, false, null, null, videoItemParams, AFLambdaS331S0000000_33.get$arr$(669));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$76(kotlin.jvm.internal.ALambdaS506S0200000_33 r5, java.lang.Object r6) {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.String r1 = "AbsChargeFeedComponent"
            java.lang.String r0 = "request latest privileges error"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZ
            java.lang.Object r4 = r5.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent r0 = (com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent) r0
            X.0tB6 r0 = r0.a
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolderP()
            r5 = 0
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = r0.getVideoItemParams()
        L20:
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable.LIZ()
            if (r0 == 0) goto L6e
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r2 == 0) goto L71
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r2.LJJ()
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getEnterFrom()
            if (r1 != 0) goto L43
        L39:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r2.LJJ()
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.getEventType()
        L43:
            java.lang.String r0 = "enter_from"
            r3.put(r0, r1)
            if (r2 == 0) goto L54
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r2.LJJ()
            if (r0 == 0) goto L54
            java.lang.String r5 = r0.getPreviousPage()
        L54:
            java.lang.String r0 = "previous_page"
            r3.put(r0, r5)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "request_right_status_fail"
            java.util.Map r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LJII(r4, r0)
            r2.putAll(r0)
            java.lang.String r1 = "payment_request_right_status_fail"
            java.lang.String r0 = "monitorRequestRightStatusError"
            X.C1695430u70.LJI(r4, r1, r0, r3, r2)
        L6e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L71:
            r1 = r5
            goto L43
        L73:
            r2 = r5
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$76(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh ui after 1 second, aid=");
        Aweme currentAweme = ((AbsChargeFeedComponent) aLambdaS506S0200000_33.l1).getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", needRefreshUIAid=");
        sb.append(((AbsChargeFeedComponent) aLambdaS506S0200000_33.l1).u);
        ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb));
        ((AbsChargeFeedComponent) aLambdaS506S0200000_33.l1).LLIIIZ((Aweme) aLambdaS506S0200000_33.l0, "delay_refresh");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        Aweme aweme2;
        Boolean bool = (Boolean) obj;
        C1658270t94 c1658270t94 = ((PinchSubtitlePresenter) aLambdaS506S0200000_33.l1).b;
        String aid = null;
        if (c1658270t94 != null && (aweme2 = c1658270t94.LJII) != null) {
            aid = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, C2002107m4.al1(((Fragment) aLambdaS506S0200000_33.l0).getActivity()).getAid())) {
            if (bool.booleanValue()) {
                C1658270t94 c1658270t942 = ((PinchSubtitlePresenter) aLambdaS506S0200000_33.l1).b;
                if (c1658270t942 != null && (aweme = c1658270t942.LJII) != null && (claInfo = aweme.claInfo) != null && (list = claInfo.list) != null && (!list.isEmpty())) {
                    ((PinchSubtitlePresenter) aLambdaS506S0200000_33.l1).LJIJ(true, false);
                }
            } else {
                ((PinchSubtitlePresenter) aLambdaS506S0200000_33.l1).LJIJ(false, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        SeriesFlowDataSet seriesFlowDataSet = (SeriesFlowDataSet) obj;
        if (CollectionUtils.isEmpty(seriesFlowDataSet.LIZIZ)) {
            ALog.d("AnnieXPocketRegister", "监听到episodeDataObservable 数据变化 但数据为空");
        } else {
            ALog.d("AnnieXPocketRegister", "监听到episodeDataObservable 数据变化");
            AnnieXPocketRegister annieXPocketRegister = (AnnieXPocketRegister) aLambdaS506S0200000_33.l1;
            ((SeriesViewModel) aLambdaS506S0200000_33.l0).Ml1();
            annieXPocketRegister.getClass();
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnnieXPocketRegister$observeVMData$3$1((AnnieXPocketRegister) aLambdaS506S0200000_33.l1, seriesFlowDataSet, System.currentTimeMillis(), (SeriesViewModel) aLambdaS506S0200000_33.l0, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Integer statusCode;
        PlayletDetailGuideResponse playletDetailGuideResponse = (PlayletDetailGuideResponse) obj;
        Aweme aweme = playletDetailGuideResponse.getAweme();
        if (playletDetailGuideResponse.getPanelConfig() != null && aweme != null && (statusCode = playletDetailGuideResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
            PlayletPlayIAAPageTask playletPlayIAAPageTask = (PlayletPlayIAAPageTask) aLambdaS506S0200000_33.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) ((Context) aLambdaS506S0200000_33.l0);
            PlayletDetailGuideUIConfig panelConfig = playletDetailGuideResponse.getPanelConfig();
            Intrinsics.checkNotNull(panelConfig);
            DialogFragment dialogFragment = playletPlayIAAPageTask.LJIIIZ;
            if (dialogFragment != null) {
                dialogFragment.dismiss();
            }
            playletPlayIAAPageTask.LJIIIZ = null;
            playletPlayIAAPageTask.LJIIIZ = PaymentUIService.LJIILL().LJ(fragmentActivity, panelConfig, new ALambdaS307S0300000_33(playletPlayIAAPageTask, fragmentActivity, aweme, 13), new ALambdaS558S0200000_33(playletPlayIAAPageTask, aweme, 90));
            C1697090u9g.LJIILJJIL(playletPlayIAAPageTask.LIZIZ, "ce_iaacontent_freeenter_show", playletPlayIAAPageTask.LJ(aweme), aweme, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setLoop(((C1355650lGy) aLambdaS506S0200000_33.l0).LIZ);
        build.LJIJI((int) ((C1355650lGy) aLambdaS506S0200000_33.l0).LIZIZ);
        build.LJJI((int) ((C1355650lGy) aLambdaS506S0200000_33.l0).LIZJ);
        build.setMute(((C1683700to5) aLambdaS506S0200000_33.l1).b.LJFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1683700to5) aLambdaS506S0200000_33.l1).b.LIZJ);
        sb.append("_profile_bg");
        build.setSubTag(StringBuilderCache.release(sb));
        build.LJJIIZ(!((C1683700to5) aLambdaS506S0200000_33.l1).b.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        boolean z;
        String uid;
        String uid2;
        String secUid;
        MediaMixAndNewMixState it = (MediaMixAndNewMixState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = "general_search_aladdin_more";
        if (Intrinsics.areEqual("general_search", it.getEnterFrom()) && Intrinsics.areEqual("general_search_aladdin_more", it.getEnterMethod())) {
            z = true;
        } else {
            z = false;
        }
        C1698890uCa c1698890uCa = (C1698890uCa) aLambdaS506S0200000_33.l1;
        String enterFrom = it.getEnterFrom();
        User user = ((SeriesStructV2) aLambdaS506S0200000_33.l0).author;
        Long lValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        String strH2 = c1698890uCa.h2(enterFrom, uid, z);
        C1698890uCa c1698890uCa2 = (C1698890uCa) aLambdaS506S0200000_33.l1;
        String enterFrom2 = it.getEnterFrom();
        c1698890uCa2.getClass();
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        if (c1698890uCa2.a == 2) {
            str = "homepage_compilation_list";
        } else if (!Intrinsics.areEqual(enterFrom2, "general_search")) {
            str = "favourite";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C1698890uCa) aLambdaS506S0200000_33.l1).itemView.getContext(), "aweme://playlet/detail");
        smartRouteBuildRoute.withParam("playlet_id", ((SeriesStructV2) aLambdaS506S0200000_33.l0).seriesId);
        User user2 = ((SeriesStructV2) aLambdaS506S0200000_33.l0).author;
        if (user2 != null) {
            uid2 = user2.getUid();
        } else {
            uid2 = null;
        }
        smartRouteBuildRoute.withParam("uid", uid2);
        User user3 = ((SeriesStructV2) aLambdaS506S0200000_33.l0).author;
        if (user3 != null) {
            secUid = user3.getSecUid();
        } else {
            secUid = null;
        }
        smartRouteBuildRoute.withParam("sec_uid", secUid);
        smartRouteBuildRoute.withParam("event_type", strH2);
        smartRouteBuildRoute.withParam("enter_method", str);
        SeriesStatsStruct seriesStatsStruct = ((SeriesStructV2) aLambdaS506S0200000_33.l0).stats;
        if (seriesStatsStruct != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        }
        smartRouteBuildRoute.withParam("mix_enter_episode_num", lValueOf);
        smartRouteBuildRoute.open();
        if (z) {
            ((C1698890uCa) aLambdaS506S0200000_33.l1).l2(it.getSearchKeyword());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        PlayletState it = (PlayletState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((MediaPlayletListViewModel) aLambdaS506S0200000_33.l1).f.contains(((SeriesStructV2) aLambdaS506S0200000_33.l0).seriesId)) {
            if (Intrinsics.areEqual("general_search", it.getEnterFrom()) && Intrinsics.areEqual("general_search_aladdin_more", it.getEnterMethod())) {
                String strLLLI = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLI();
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLLLI);
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "search_compilation_page");
                eventMapBuilder.appendParam("token_type", "video_compilation");
                eventMapBuilder.appendParam("search_id", strLLLI);
                eventMapBuilder.appendParam("search_keyword", it.getSearchKeyword());
                eventMapBuilder.appendParam("log_pb", strLIZIZ);
                eventMapBuilder.appendParam("is_aladdin", ProfileManager.VERSION);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel", "com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel$mobShow$1", "invoke", "(Lcom/ss/android/ugc/aweme/favorites/viewmodel/PlayletState;)V", "0");
            }
            Set<String> set = ((MediaPlayletListViewModel) aLambdaS506S0200000_33.l1).f;
            String seriesId = ((SeriesStructV2) aLambdaS506S0200000_33.l0).seriesId;
            Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
            set.add(seriesId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        MutableLiveData<String> mutableLiveData;
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curViewHolder;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVMLIZ;
        MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow;
        C834430Wha c834430Wha;
        AbstractC1680200tiR state = (AbstractC1680200tiR) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        C1680220tiT c1680220tiT = C1680220tiT.LIZ;
        if (Intrinsics.areEqual(state, c1680220tiT)) {
            C834430Wha c834430Wha2 = ((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).j;
            if (c834430Wha2 != null) {
                c834430Wha2.setVisibility(0);
            }
            long jLIZIZ = LPP2FastSpeedConfig.LIZIZ();
            if (Intrinsics.areEqual(state, c1680220tiT) && (c834430Wha = ((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).j) != null) {
                c834430Wha.LIZIZ(jLIZIZ);
            }
            ((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).LJJIFFI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("longPressPanelToFastSpeedFlow: Pressing, ");
            sb.append(jLIZIZ);
            StringBuilderCache.release(sb);
        } else if (Intrinsics.areEqual(state, C1680230tiU.LIZ)) {
            LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule = (LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1;
            if (!lPPSpeedControlAbilityModule.k) {
                lPPSpeedControlAbilityModule.LJJJIL();
            }
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = ((LongPressPanelParams) aLambdaS506S0200000_33.l0).C;
            if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curViewHolder = baseListFragmentPanel.getCurViewHolder()) != null && (videoItemParams = curViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (feedItemFragmentVMLIZ = C783410UhU.LIZ(c1025120cfr)) != null && (mutableSharedFlow = feedItemFragmentVMLIZ.o5) != null) {
                mutableSharedFlow.tryEmit(C1680240tiV.LIZ);
            }
        } else {
            if (Intrinsics.areEqual(state, C1680210tiS.LIZ)) {
                if (!Intrinsics.areEqual(((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).i, C1680240tiV.LIZ)) {
                    LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule2 = (LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1;
                    lPPSpeedControlAbilityModule2.k = true;
                    C834430Wha c834430Wha3 = lPPSpeedControlAbilityModule2.j;
                    if (c834430Wha3 != null) {
                        c834430Wha3.LIZ();
                    }
                    LongPressPanelViewModel longPressPanelViewModelLIZLLL = ((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).LJIJ().LIZLLL();
                    if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                        mutableLiveData.setValue("direct_exit");
                    }
                }
            }
            return Unit.INSTANCE;
        }
        ((LPPSpeedControlAbilityModule) aLambdaS506S0200000_33.l1).i = state;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        C09DR player;
        InterfaceC1684010toa cover;
        Boolean bool = (Boolean) obj;
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = (LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        landscapePiPBgPlayPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("background is :");
        sb.append(bool);
        sb.append(",isBgPlaying = ");
        sb.append(((LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0).V().t4.getValue());
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", StringBuilderCache.release(sb));
        if (((LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0).k0()) {
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = (LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0;
            InterfaceC1684230tow interfaceC1684230towGl1 = landscapePiPBgPlayPresenter2.V().gl1();
            if (interfaceC1684230towGl1 != null) {
                player = interfaceC1684230towGl1.getPlayer();
            } else {
                player = null;
            }
            landscapePiPBgPlayPresenter2.i = player;
            if (bool.booleanValue()) {
                MutableSharedFlow<Boolean> mutableSharedFlow = ((LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0).V().s4;
                Boolean bool2 = Boolean.TRUE;
                mutableSharedFlow.tryEmit(bool2);
                LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter3 = (LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0;
                landscapePiPBgPlayPresenter3.k = true;
                landscapePiPBgPlayPresenter3.V().t4.setValue(bool2);
                ((LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0).k = true;
                ((C1683300tnR) aLambdaS506S0200000_33.l1).LIZ();
            } else {
                LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter4 = (LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0;
                if (landscapePiPBgPlayPresenter4.k) {
                    InterfaceC1684230tow interfaceC1684230towGl12 = landscapePiPBgPlayPresenter4.V().gl1();
                    if (interfaceC1684230towGl12 != null && (cover = interfaceC1684230towGl12.getCover()) != null) {
                        cover.hideCover();
                    }
                    MutableSharedFlow<Boolean> mutableSharedFlow2 = ((LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0).V().s4;
                    Boolean bool3 = Boolean.FALSE;
                    mutableSharedFlow2.tryEmit(bool3);
                    ((C1683300tnR) aLambdaS506S0200000_33.l1).LIZIZ();
                    LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter5 = (LandscapePiPBgPlayPresenter) aLambdaS506S0200000_33.l0;
                    landscapePiPBgPlayPresenter5.k = false;
                    landscapePiPBgPlayPresenter5.V().t4.setValue(bool3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        Aweme aweme;
        String playletFromGroupId;
        String playSlideMethod;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        int iIntValue = ((Number) obj).intValue();
        Aweme aweme6 = null;
        if (iIntValue == TagType.PAID.getValue()) {
            C1692750u2g c1692750u2g = (C1692750u2g) aLambdaS506S0200000_33.l1;
            String str = c1692750u2g.LLJZ().g1;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
            LandscapeFeedItem landscapeFeedItem = c1692750u2g.u;
            if (landscapeFeedItem != null) {
                aweme4 = landscapeFeedItem.getAweme();
            } else {
                aweme4 = null;
            }
            eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme4));
            eventMapBuilderNewBuilder.appendParam("enter_from", c1692750u2g.LLJZ().g1);
            eventMapBuilderNewBuilder.appendParam("previous_page", c1692750u2g.LLJZ().p1);
            eventMapBuilderNewBuilder.appendParam("from_group_id", c1692750u2g.LLJZ().L);
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            LandscapeFeedItem landscapeFeedItem2 = c1692750u2g.u;
            if (landscapeFeedItem2 != null) {
                aweme5 = landscapeFeedItem2.getAweme();
            } else {
                aweme5 = null;
            }
            C1697090u9g.LJIILJJIL(str, "bought_label_show", mapBuilder, aweme5, null);
        }
        if (iIntValue == TagType.AD_CHARGED.getValue()) {
            C1692750u2g c1692750u2g2 = (C1692750u2g) aLambdaS506S0200000_33.l1;
            String str2 = c1692750u2g2.LLJZ().g1;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            C500540JdJ c500540JdJ = C500540JdJ.LIZIZ;
            LandscapeFeedItem landscapeFeedItem3 = c1692750u2g2.u;
            if (landscapeFeedItem3 != null) {
                aweme = landscapeFeedItem3.getAweme();
            } else {
                aweme = null;
            }
            eventMapBuilderNewBuilder2.appendParam(c500540JdJ.LIZIZ(aweme, null));
            eventMapBuilderNewBuilder2.appendParam("enter_from", c1692750u2g2.LLJZ().g1);
            eventMapBuilderNewBuilder2.appendParam("previous_page", c1692750u2g2.LLJZ().p1);
            LandscapeFeedItem landscapeFeedItem4 = c1692750u2g2.u;
            if (landscapeFeedItem4 == null || (aweme3 = landscapeFeedItem4.getAweme()) == null || (playletFromGroupId = aweme3.getPlayletFromGroupId()) == null) {
                playletFromGroupId = c1692750u2g2.LLJZ().L;
            }
            eventMapBuilderNewBuilder2.appendParam("from_group_id", playletFromGroupId);
            LandscapeFeedItem landscapeFeedItem5 = c1692750u2g2.u;
            if (landscapeFeedItem5 != null && (aweme2 = landscapeFeedItem5.getAweme()) != null) {
                playSlideMethod = aweme2.getPlaySlideMethod();
            } else {
                playSlideMethod = null;
            }
            eventMapBuilderNewBuilder2.appendParam("play_video_method", playSlideMethod);
            eventMapBuilderNewBuilder2.appendParam("is_landscape_status", ProfileManager.VERSION);
            eventMapBuilderNewBuilder2.appendParam("ce_watch_status", CeWatchStatus.SUCCESS.getValue());
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            LandscapeFeedItem landscapeFeedItem6 = c1692750u2g2.u;
            if (landscapeFeedItem6 != null) {
                aweme6 = landscapeFeedItem6.getAweme();
            }
            C1697090u9g.LJIILJJIL(str2, "ce_iaa_status_show", mapBuilder2, aweme6, null);
        }
        ((Ref.IntRef) aLambdaS506S0200000_33.l0).element = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String str;
        User user;
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        String curSecUserId = AccountService.LIZLLL().userService().getCurSecUserId();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS506S0200000_33.l0, "aweme://user/profile");
        smartRouteBuildRoute.withParam("sec_uid", curSecUserId);
        smartRouteBuildRoute.withParam("tab_type", 16);
        smartRouteBuildRoute.withParam("collection_to_sub_tab", true);
        smartRouteBuildRoute.withParam("collection_sub_tab_id", 1);
        smartRouteBuildRoute.open();
        ((C1699090uCu) aLambdaS506S0200000_33.l1).getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "compilation_play");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_favourite_hint");
        eventMapBuilderNewBuilder.appendParam("tab_name", "collection");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "mobEnterPersonalHomePage", "()V", "0");
        C1699090uCu c1699090uCu = (C1699090uCu) aLambdaS506S0200000_33.l1;
        c1699090uCu.getClass();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "compilation_play");
        MixStruct mixStruct = c1699090uCu.f3657m;
        String uid = null;
        if (mixStruct != null) {
            str = mixStruct.mixId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder2.appendParam("compilation_id", str);
        MixStruct mixStruct2 = c1699090uCu.f3657m;
        if (mixStruct2 != null && (user = mixStruct2.author) != null) {
            uid = user.getUid();
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_hint", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "mobClickHint", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).q = false;
        ((Ref.IntRef) aLambdaS506S0200000_33.l0).element = ((Number) ((Pair) obj).getSecond()).intValue();
        if (!((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).LJJIIZI(((Ref.IntRef) aLambdaS506S0200000_33.l0).element, true)) {
            BaseFeedStoryListPlayerView baseFeedStoryListPlayerView = (BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1;
            List<Aweme> listMG = baseFeedStoryListPlayerView.j.MG(baseFeedStoryListPlayerView.l);
            ((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).LJJJ();
            ((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).LJJJIL(listMG);
            Aweme aweme = listMG.get(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
            ((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).c.bind(aweme);
            ((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1).LJJII(((Ref.IntRef) aLambdaS506S0200000_33.l0).element, false, false);
            C1658250t92 c1658250t92 = C1658250t92.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkValidStory loadStory size ");
            sb.append(listMG.size());
            sb.append(" currentPosition ");
            sb.append(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
            c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
            BaseFeedStoryListPlayerView.LJJJI((BaseFeedStoryListPlayerView) aLambdaS506S0200000_33.l1, listMG.size(), ((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String string;
        Long lValueOf;
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        C09DR player;
        C1684220tov c1684220tov;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        Bundle bundle = (Bundle) obj;
        if (((Boolean) OPiPCoverOptExperiments.LIZ.getValue()).booleanValue() && (c1684220tov = ((OPiPService) aLambdaS506S0200000_33.l1).LIZLLL) != null && (interfaceC1684120tolLIZJ = c1684220tov.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(((OPiPService) aLambdaS506S0200000_33.l1).LJIIIIZZ);
        }
        OPiPService oPiPService = (OPiPService) aLambdaS506S0200000_33.l1;
        C1683250tnM c1683250tnM = (C1683250tnM) aLambdaS506S0200000_33.l0;
        oPiPService.getClass();
        if (c1683250tnM.LJIJJ) {
            boolean z = C1121950fC2.LIZ;
            C1121950fC2.LIZJ(oPiPService.LJII);
            C1121950fC2.LIZ();
        }
        C1684220tov c1684220tov2 = oPiPService.LIZLLL;
        if (c1684220tov2 != null && (player = c1684220tov2.getPlayer()) != null) {
            player.pause();
        }
        C01VX.LIZ().setAutoAudioFocus(true);
        OFloatWindow oFloatWindow = oPiPService.LIZIZ;
        if (oFloatWindow != null && (view = oFloatWindow.LIZLLL) != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(c1683250tnM.LJIILLIIL)) != null) {
            duration.start();
        }
        Function1<? super Bundle, Unit> function1 = c1683250tnM.LJIJ;
        if (function1 != null) {
            function1.invoke(bundle);
        }
        if (bundle == null || (string = bundle.getString("close_type")) == null) {
            string = "click_in";
        }
        C1669080tQV.LIZJ(c1683250tnM.LJJI, string, c1683250tnM.LJJII);
        OFloatWindow oFloatWindow2 = oPiPService.LIZIZ;
        if (oFloatWindow2 != null) {
            lValueOf = Long.valueOf(oFloatWindow2.LIZIZ());
        } else {
            lValueOf = null;
        }
        C1669080tQV.LIZLLL(lValueOf, c1683250tnM.LJJI);
        OPiPKevaUtil.LIZ().erase("win_close");
        OPiPKevaUtil.LIZ().storeLong("showing_duration", 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        ((FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1).LJIILJJIL = false;
        ((Ref.IntRef) aLambdaS506S0200000_33.l0).element = ((Number) ((Pair) obj).getSecond()).intValue();
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInvalidStory: onLoadStory and checkInvalidStory ");
        sb.append(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        if (((FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1).LLILZIL(((Ref.IntRef) aLambdaS506S0200000_33.l0).element, true)) {
            c1658250t92.log("AggregatedPlayerView", "checkInvalidStory: return");
        } else {
            FeedAggregatedPlayerView feedAggregatedPlayerView = (FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1;
            List<Aweme> listMG = feedAggregatedPlayerView.LJIILL.MG(feedAggregatedPlayerView.LJIIL);
            FeedAggregatedPlayerView feedAggregatedPlayerView2 = (FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1;
            feedAggregatedPlayerView2.LJIILIIL = true;
            feedAggregatedPlayerView2.LLIZLLLIL(listMG);
            Aweme aweme = listMG.get(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
            InterfaceC1384330m1E interfaceC1384330m1EInvoke = ((FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1).LIZJ.invoke();
            if (interfaceC1384330m1EInvoke != null) {
                interfaceC1384330m1EInvoke.LIZ(aweme);
            }
            ((FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1).LJFF(((Ref.IntRef) aLambdaS506S0200000_33.l0).element, false, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkValidStory loadStory size ");
            sb2.append(listMG.size());
            sb2.append(" currentPosition ");
            sb2.append(((Ref.IntRef) aLambdaS506S0200000_33.l0).element);
            c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb2));
            ((FeedAggregatedPlayerView) aLambdaS506S0200000_33.l1).LLIZ(listMG.size(), ((Ref.IntRef) aLambdaS506S0200000_33.l0).element, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) throws JSONException {
        boolean z;
        double d;
        C2337208z1 c2337208z1LIZIZ;
        NextLiveData<C1366190lXy> nextLiveData;
        int i;
        float fFloatValue;
        View currentFocus;
        Float fLIZ;
        C2337208z1 c2337208z1LIZIZ2;
        NextLiveData<C1366190lXy> nextLiveData2;
        C1366190lXy value;
        InterfaceC1657860t8P interfaceC1657860t8P;
        String aid;
        String aid2;
        QLiveData<Boolean> qLiveData;
        C2337008yz c2337008yz = (C2337008yz) obj;
        BaseStoryProgressPresenter baseStoryProgressPresenter = (BaseStoryProgressPresenter) aLambdaS506S0200000_33.l1;
        Intrinsics.checkNotNull(c2337008yz);
        Fragment fragment = (Fragment) aLambdaS506S0200000_33.l0;
        baseStoryProgressPresenter.getClass();
        OSeekbarTrackEvent oSeekbarTrackEvent = c2337008yz.LIZ;
        if (oSeekbarTrackEvent != null) {
            int i2 = C2232008i3.LIZ[oSeekbarTrackEvent.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    z = false;
                }
            } else {
                z = true;
            }
            C1655810t56 c1655810t56 = baseStoryProgressPresenter.f;
            if (c1655810t56 != null && (qLiveData = c1655810t56.E) != null) {
                qLiveData.setValue(Boolean.valueOf(z));
            }
            C1366190lXy value2 = null;
            if (C21629519e6.LJJJIL(baseStoryProgressPresenter.j)) {
                PhotosService photosService = PhotosService.LIZIZ;
                if (photosService.LJIIL(baseStoryProgressPresenter.j)) {
                    ALog.i("slides_clip", "BaseStoryProgressPresenter trackEventInfo setSlidesPhotoPauseLoop");
                    InterfaceC1657860t8P interfaceC1657860t8P2 = baseStoryProgressPresenter.o;
                    if (interfaceC1657860t8P2 != null) {
                        Aweme aweme = baseStoryProgressPresenter.j;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        interfaceC1657860t8P2.rj(aid2, z);
                    }
                }
                if (photosService.LJIJ(baseStoryProgressPresenter.j, true) && (interfaceC1657860t8P = baseStoryProgressPresenter.o) != null) {
                    Aweme aweme2 = baseStoryProgressPresenter.j;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    interfaceC1657860t8P.A61(aid, z);
                }
            }
            if (c2337008yz.LIZ == OSeekbarTrackEvent.START_TOUCH) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C1681930tlE c1681930tlE = baseStoryProgressPresenter.r;
                if (c1681930tlE != null && (c2337208z1LIZIZ2 = c1681930tlE.LIZIZ()) != null && (nextLiveData2 = c2337208z1LIZIZ2.d) != null && (value = nextLiveData2.getValue()) != null) {
                    i = value.LIZ;
                } else {
                    i = 0;
                }
                baseStoryProgressPresenter.s = i;
                C1681930tlE c1681930tlE2 = baseStoryProgressPresenter.r;
                if (c1681930tlE2 != null && (fLIZ = c1681930tlE2.LIZ()) != null) {
                    fFloatValue = fLIZ.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                baseStoryProgressPresenter.f9279t = fFloatValue;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStartTouch Position requestFocus: ");
                sb.append(baseStoryProgressPresenter.s);
                ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    currentFocus = activity.getCurrentFocus();
                } else {
                    currentFocus = null;
                }
                baseStoryProgressPresenter.u = currentFocus;
                C0W7K c0w7k = baseStoryProgressPresenter.q;
                if (c0w7k != null) {
                    C1400160mQl listener = baseStoryProgressPresenter.B;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c0w7k.setFocusable(true);
                    c0w7k.setFocusableInTouchMode(true);
                    c0w7k.b = true;
                    c0w7k.c = listener;
                    c0w7k.requestFocus();
                }
            }
            if (c2337008yz.LIZ == OSeekbarTrackEvent.END_TOUCH) {
                C1681930tlE c1681930tlE3 = baseStoryProgressPresenter.r;
                if (c1681930tlE3 != null && (c2337208z1LIZIZ = c1681930tlE3.LIZIZ()) != null && (nextLiveData = c2337208z1LIZIZ.d) != null) {
                    value2 = nextLiveData.getValue();
                }
                long jE0 = baseStoryProgressPresenter.e0();
                if (jE0 > 0) {
                    double d2 = 100.0f;
                    if (value2 != null) {
                        d = value2.LIZ;
                    } else {
                        d = 0.0d;
                    }
                    C1028270ckw c1028270ckw = new C1028270ckw((d2 * d) / jE0, baseStoryProgressPresenter.j);
                    baseStoryProgressPresenter.i0(c1028270ckw);
                    baseStoryProgressPresenter.f0(c1028270ckw);
                }
                baseStoryProgressPresenter.k0(baseStoryProgressPresenter.r);
                FeedPlayerContext feedPlayerContext = baseStoryProgressPresenter.videoItemParams.mFeedContext.feedPlayerContext();
                if (feedPlayerContext.LJIJI(baseStoryProgressPresenter.j)) {
                    feedPlayerContext.LJIILL(baseStoryProgressPresenter.j, false);
                }
                C0W7K c0w7k2 = baseStoryProgressPresenter.q;
                if (c0w7k2 != null) {
                    c0w7k2.b = false;
                }
                View view = baseStoryProgressPresenter.u;
                if (view != null) {
                    view.requestFocus();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS506S0200000_33 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$16(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS506S0200000_33 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$18(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        EpisodeInfoStructNew episodeInfoStructNew;
        Map<String, String> mapLJII;
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String eventType = ((DetailPagePanelParams) aLambdaS506S0200000_33.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        track.put("enter_from", eventType);
        String aid = ((Aweme) aLambdaS506S0200000_33.l0).getAid();
        String str5 = "";
        if (aid == null) {
            aid = "";
        }
        track.put("group_id", aid);
        String authorUid = ((Aweme) aLambdaS506S0200000_33.l0).getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        track.put("author_id", authorUid);
        track.put("enter_method", ((DetailPagePanelParams) aLambdaS506S0200000_33.l1).d);
        String str6 = ((DetailPagePanelParams) aLambdaS506S0200000_33.l1).n;
        if (str6 == null) {
            str6 = "";
        }
        track.put("process_id", str6);
        if (((Aweme) aLambdaS506S0200000_33.l0).isAd()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        track.put("if_ad", str);
        track.put("item_play_time", String.valueOf(C1667410tNo.LIZJ((Aweme) aLambdaS506S0200000_33.l0)));
        if (C1700380uEz.LIZ((Aweme) aLambdaS506S0200000_33.l0)) {
            str5 = "playlet";
        } else if (C1080410e72.LIZ((Aweme) aLambdaS506S0200000_33.l0)) {
            str5 = "long_video";
        }
        track.put("business_type", str5);
        if (C1700380uEz.LIZ((Aweme) aLambdaS506S0200000_33.l0) && (mapLJII = C1697090u9g.LJII(((DetailPagePanelParams) aLambdaS506S0200000_33.l1).getEventType(), "title_toast_show", MapsKt__MapsKt.emptyMap(), (Aweme) aLambdaS506S0200000_33.l0, null, Boolean.FALSE)) != null) {
            track.putAll(mapLJII);
        }
        if (C1080410e72.LIZ((Aweme) aLambdaS506S0200000_33.l0)) {
            LVideoBriefStruct lVideoBriefStruct = ((Aweme) aLambdaS506S0200000_33.l0).lvideoBrief;
            String str7 = null;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str2 = episodeInfoStructNew.episodeId;
            } else {
                str2 = null;
            }
            track.put("episode_id", String.valueOf(str2));
            LVideoBriefStruct lVideoBriefStruct2 = ((Aweme) aLambdaS506S0200000_33.l0).lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct3 = lVideoBriefStruct2.albumInfo) != null) {
                str3 = albumInfoStruct3.compassId;
            } else {
                str3 = null;
            }
            track.put("ysz_cid", String.valueOf(str3));
            LVideoBriefStruct lVideoBriefStruct3 = ((Aweme) aLambdaS506S0200000_33.l0).lvideoBrief;
            if (lVideoBriefStruct3 != null && (albumInfoStruct2 = lVideoBriefStruct3.albumInfo) != null) {
                str4 = albumInfoStruct2.title;
            } else {
                str4 = null;
            }
            track.put("ysz_name", String.valueOf(str4));
            LVideoBriefStruct lVideoBriefStruct4 = ((Aweme) aLambdaS506S0200000_33.l0).lvideoBrief;
            if (lVideoBriefStruct4 != null && (albumInfoStruct = lVideoBriefStruct4.albumInfo) != null) {
                str7 = albumInfoStruct.albumType;
            }
            track.put("ysz_type", String.valueOf(str7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        boolean zBooleanValue;
        String str;
        Aweme aweme;
        Aweme aweme2;
        long jLongValue;
        int i;
        int duration;
        C2383509Fm c2383509Fm;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct2;
        LVideoHighLight lVideoHighLight2;
        String str2;
        String seriesId;
        Aweme aweme5;
        String authorUid;
        Aweme aweme6;
        long j;
        int duration2;
        MutableStateFlow<Boolean> mutableStateFlow;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        LVTPlayerViewModel lVTPlayerViewModelI0 = ((RecommendVideoPresenterV2) aLambdaS506S0200000_33.l1).i0();
        if (lVTPlayerViewModelI0 != null && (mutableStateFlow = lVTPlayerViewModelI0.a) != null) {
            zBooleanValue = mutableStateFlow.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        build.setMute(zBooleanValue);
        int i2 = 0;
        build.setLoop(false);
        if (((Aweme) aLambdaS506S0200000_33.l0).isCopyRightLongVideo()) {
            if (C1693080u3D.LIZLLL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "long_video_iap";
            } else if (C1693080u3D.LJIIJ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "long_video_iaa";
            } else {
                str = "long_video";
            }
        } else if (((Aweme) aLambdaS506S0200000_33.l0).isSeriesAweme()) {
            if (C1693080u3D.LIZLLL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_iap";
            } else if (C1693080u3D.LIZJ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_iaa";
            } else if (C1691500u0f.LIZIZ.LJIILIIL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_vmember";
            } else if (C1692490u2G.LIZIZ.LJIIIZ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_play_ahead";
            } else {
                str = "playlet";
            }
        } else {
            str = "lvt_other";
        }
        build.setTag(str);
        build.setSubTag("theater_recommend");
        RecommendVideoPresenterV2 recommendVideoPresenterV2 = (RecommendVideoPresenterV2) aLambdaS506S0200000_33.l1;
        Aweme aweme7 = (Aweme) aLambdaS506S0200000_33.l0;
        recommendVideoPresenterV2.getClass();
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        C2383509Fm c2383509Fm2 = recommendVideoPresenterV2.w;
        Aweme aweme8 = null;
        if (c2383509Fm2 != null) {
            aweme = c2383509Fm2.b;
        } else {
            aweme = null;
        }
        String str3 = "";
        if (c1697760uAl.LIZIZ(aweme)) {
            PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme7);
            String aid = aweme7.getAid();
            if (aid == null) {
                aid = "";
            }
            Long lN0 = recommendVideoPresenterV2.n0(aid);
            if (lN0 != null) {
                jLongValue = lN0.longValue();
            } else {
                if (previewConfigLIZIZ != null) {
                    j = previewConfigLIZIZ.startTime;
                } else {
                    j = 0;
                }
                Video video = aweme7.getVideo();
                if (video != null) {
                    duration2 = video.getDuration();
                } else {
                    duration2 = 0;
                }
                if (j <= duration2 && previewConfigLIZIZ != null) {
                    jLongValue = previewConfigLIZIZ.startTime;
                }
            }
            i2 = (int) jLongValue;
        } else {
            C2383509Fm c2383509Fm3 = recommendVideoPresenterV2.w;
            Lazy lazy = RecommendFeedAwemeModelKt.LIZ;
            if (c2383509Fm3 != null) {
                aweme2 = c2383509Fm3.b;
            } else {
                aweme2 = null;
            }
            if (C1695730u7U.LJJIII(aweme2)) {
                String aid2 = aweme7.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                Long lN02 = recommendVideoPresenterV2.n0(aid2);
                if (lN02 != null) {
                    jLongValue = lN02.longValue();
                } else {
                    C2383509Fm c2383509Fm4 = recommendVideoPresenterV2.w;
                    if (c2383509Fm4 != null && (aweme4 = c2383509Fm4.b) != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null && (lVideoHighLight2 = lVideoBriefStruct2.highLightInfo) != null) {
                        i = (int) lVideoHighLight2.startTimeMsec;
                    } else {
                        i = 0;
                    }
                    Video video2 = aweme7.getVideo();
                    if (video2 != null) {
                        duration = video2.getDuration();
                    } else {
                        duration = 0;
                    }
                    if (i <= duration && (c2383509Fm = recommendVideoPresenterV2.w) != null && (aweme3 = c2383509Fm.b) != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (lVideoHighLight = lVideoBriefStruct.highLightInfo) != null) {
                        jLongValue = lVideoHighLight.startTimeMsec;
                    }
                }
                i2 = (int) jLongValue;
            } else {
                String aid3 = aweme7.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                Long lN03 = recommendVideoPresenterV2.n0(aid3);
                if (lN03 != null) {
                    jLongValue = lN03.longValue();
                    i2 = (int) jLongValue;
                }
            }
        }
        build.LJJJJL(i2);
        HashMap<String, Object> mapLJIILL = C1695730u7U.LJIILL((Aweme) aLambdaS506S0200000_33.l0, "theater_feed");
        RecommendVideoPresenterV2 recommendVideoPresenterV22 = (RecommendVideoPresenterV2) aLambdaS506S0200000_33.l1;
        mapLJIILL.put("module", "more_exciting");
        C09HI c09hiK0 = recommendVideoPresenterV22.k0();
        if (c09hiK0 == null || (str2 = c09hiK0.h) == null) {
            str2 = "";
        }
        mapLJIILL.put("previous_page", str2);
        C2383509Fm c2383509Fm5 = recommendVideoPresenterV22.w;
        if (c2383509Fm5 != null) {
            aweme8 = c2383509Fm5.b;
        }
        mapLJIILL.put("is_trailer", Integer.valueOf(c1697760uAl.LIZIZ(aweme8) ? 1 : 0));
        C2383509Fm c2383509Fm6 = recommendVideoPresenterV22.w;
        if (c2383509Fm6 == null || (aweme6 = c2383509Fm6.b) == null || (seriesId = aweme6.getSeriesId()) == null) {
            seriesId = "";
        }
        mapLJIILL.put("playlet_id", seriesId);
        C2383509Fm c2383509Fm7 = recommendVideoPresenterV22.w;
        if (c2383509Fm7 != null && (aweme5 = c2383509Fm7.b) != null && (authorUid = aweme5.getAuthorUid()) != null) {
            str3 = authorUid;
        }
        mapLJIILL.put("author_id", str3);
        build.LJJIFFI(mapLJIILL);
        build.LJIILJJIL(((RecommendVideoPresenterV2) aLambdaS506S0200000_33.l1).x);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        String str;
        String str2;
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<Aweme> list;
        List<String> list2;
        InterfaceC409980Fvd interfaceC409980Fvd = (InterfaceC409980Fvd) obj;
        boolean z = true;
        if (C410370FwG.LIZ(interfaceC409980Fvd.getList())) {
            TheaterFeedViewModel theaterFeedViewModel = (TheaterFeedViewModel) aLambdaS506S0200000_33.l1;
            LoadType loadType = (LoadType) aLambdaS506S0200000_33.l0;
            theaterFeedViewModel.getClass();
            int i = C774080UHz.LIZ[loadType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    theaterFeedViewModel.xl1();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                theaterFeedViewModel.bC0();
            }
        } else {
            ((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).u = interfaceC409980Fvd.getOffset();
            TheaterFeedViewModel theaterFeedViewModel2 = (TheaterFeedViewModel) aLambdaS506S0200000_33.l1;
            String extra = interfaceC409980Fvd.getExtra();
            theaterFeedViewModel2.getClass();
            Intrinsics.checkNotNullParameter(extra, "<set-?>");
            theaterFeedViewModel2.F = extra;
            int i2 = C774070UHy.LIZ[((LoadType) aLambdaS506S0200000_33.l0).ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    ((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).yl1(interfaceC409980Fvd.getList(), interfaceC409980Fvd.getHasMore());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (TextUtils.isEmpty(((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).w)) {
                    List<Aweme> list3 = interfaceC409980Fvd.getList();
                    Aweme aweme = null;
                    if (list3 != null) {
                        TheaterFeedViewModel theaterFeedViewModel3 = (TheaterFeedViewModel) aLambdaS506S0200000_33.l1;
                        for (Object obj2 : list3) {
                            Aweme aweme2 = (Aweme) obj2;
                            if (!Intrinsics.areEqual(aweme2.getAid(), theaterFeedViewModel3.x)) {
                                LVideoBriefStruct lVideoBriefStruct = aweme2.lvideoBrief;
                                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                                    str = episodeInfoStructNew.episodeId;
                                } else {
                                    str = null;
                                }
                                if (!Intrinsics.areEqual(str, theaterFeedViewModel3.A)) {
                                    LVideoBriefStruct lVideoBriefStruct2 = aweme2.lvideoBrief;
                                    if (lVideoBriefStruct2 != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                                        str2 = albumInfoStruct.albumId;
                                    } else {
                                        str2 = null;
                                    }
                                    if (Intrinsics.areEqual(str2, theaterFeedViewModel3.y)) {
                                    }
                                }
                            }
                            aweme = obj2;
                        }
                        aweme = aweme;
                    }
                    FeedParam feedParam = ((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).I;
                    if (feedParam != null) {
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        feedParam.setAid(aid);
                    }
                }
                TheaterFeedViewModel theaterFeedViewModel4 = (TheaterFeedViewModel) aLambdaS506S0200000_33.l1;
                List<Aweme> list4 = interfaceC409980Fvd.getList();
                if (!interfaceC409980Fvd.getHasMore() && ((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).G) {
                    z = false;
                }
                theaterFeedViewModel4.Dl1(list4, z, false);
            }
            if (((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).Gl1() && C410370FwG.LIZ(((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).H) && !((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).K && (list = interfaceC409980Fvd.getList()) != null) {
                TheaterFeedViewModel theaterFeedViewModel5 = (TheaterFeedViewModel) aLambdaS506S0200000_33.l1;
                for (Aweme aweme3 : list) {
                    if (!TextUtils.isEmpty(aweme3.getAid()) && (list2 = theaterFeedViewModel5.H) != null) {
                        String aid2 = aweme3.getAid();
                        Intrinsics.checkNotNull(aid2);
                        ((ArrayList) list2).add(aid2);
                    }
                }
            }
            ((TheaterFeedViewModel) aLambdaS506S0200000_33.l1).Fl1(interfaceC409980Fvd.getList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        HashMap<String, Object> map;
        boolean z;
        int iLongValue;
        int iLongValue2;
        float fFloatValue;
        String str;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Map<String, Object> map2 = ((EntVideoPlayer) aLambdaS506S0200000_33.l1).i;
        if (map2 instanceof HashMap) {
            map = (HashMap) map2;
        } else {
            map = null;
        }
        build.LJJIFFI(map);
        build.LJJJZ();
        boolean z2 = true;
        int iLongValue3 = 0;
        if (((EntVideoPlayer) aLambdaS506S0200000_33.l1).f) {
            z = true;
        } else {
            z = false;
        }
        build.setMute(z);
        if (!((EntVideoPlayer) aLambdaS506S0200000_33.l1).e) {
            z2 = false;
        }
        build.setLoop(z2);
        EntVideoPlayer entVideoPlayer = (EntVideoPlayer) aLambdaS506S0200000_33.l1;
        Integer num = entVideoPlayer.b;
        if (num != null) {
            iLongValue = num.intValue();
        } else {
            Long lLJII = entVideoPlayer.LJII();
            if (lLJII != null) {
                iLongValue = (int) lLJII.longValue();
            } else {
                iLongValue = 0;
            }
        }
        build.LJJJJL(iLongValue);
        Long l = ((EntVideoPlayer) aLambdaS506S0200000_33.l1).c;
        if (l != null) {
            iLongValue2 = (int) l.longValue();
        } else {
            iLongValue2 = 0;
        }
        build.LJIJI(iLongValue2);
        Long l2 = ((EntVideoPlayer) aLambdaS506S0200000_33.l1).d;
        if (l2 != null) {
            iLongValue3 = (int) l2.longValue();
        }
        build.LJJI(iLongValue3);
        Float f = ((EntVideoPlayer) aLambdaS506S0200000_33.l1).g;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        build.setSpeed(fFloatValue);
        if (((Aweme) aLambdaS506S0200000_33.l0).isCopyRightLongVideo()) {
            if (C1693080u3D.LIZLLL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "long_video_iap";
            } else if (C1693080u3D.LJIIJ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "long_video_iaa";
            } else if (C1693080u3D.LJIILIIL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "long_video_vip";
            } else {
                str = "long_video";
            }
        } else if (((Aweme) aLambdaS506S0200000_33.l0).isSeriesAweme()) {
            if (C1693080u3D.LIZLLL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_iap";
            } else if (C1693080u3D.LIZJ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_iaa";
            } else if (C1691500u0f.LIZIZ.LJIILIIL((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_vmember";
            } else if (C1692490u2G.LIZIZ.LJIIIZ((Aweme) aLambdaS506S0200000_33.l0)) {
                str = "playlet_play_ahead";
            } else {
                str = "playlet";
            }
        } else {
            str = "lvt_other";
        }
        build.setTag(str);
        build.setSubTag("ent-mix-player");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS506S0200000_33 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$59(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) throws JSONException {
        final VideoItemParams videoItemParams;
        String str;
        String str2;
        Object objCreateFailure;
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel;
        String str3;
        String str4;
        final C1694300u5B c1694300u5B = (C1694300u5B) obj;
        if (Intrinsics.areEqual(c1694300u5B.LIZ, String.valueOf(((FragmentActivity) aLambdaS506S0200000_33.l0).hashCode()))) {
            IAPAutoUnlockComponent iAPAutoUnlockComponent = (IAPAutoUnlockComponent) aLambdaS506S0200000_33.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS506S0200000_33.l0;
            Intrinsics.checkNotNull(c1694300u5B);
            IFeedViewHolder viewHolderByAwemeId = iAPAutoUnlockComponent.a.getViewHolderByAwemeId(c1694300u5B.LIZIZ.getAid());
            String aid = null;
            if (viewHolderByAwemeId != null) {
                videoItemParams = viewHolderByAwemeId.getVideoItemParams();
            } else {
                videoItemParams = null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("container_id", String.valueOf(fragmentActivity.hashCode()));
            jSONObject.put("series_id", c1694300u5B.LIZIZ.getSeriesId());
            String aid2 = c1694300u5B.LIZIZ.getAid();
            String str5 = "";
            if (aid2 == null) {
                aid2 = "";
            }
            jSONObject.put("aid", aid2);
            jSONObject.put("series_name", C1695870u7i.LIZLLL(c1694300u5B.LIZIZ));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(c1694300u5B.LIZIZ.getSeriesCurrentEpisode());
            jSONObject.put("unlock_episodes", jSONArray);
            EntertainmentProductStruct entertainmentProductStruct = c1694300u5B.LIZIZ.entertainmentProductInfo;
            if (entertainmentProductStruct == null || (str = entertainmentProductStruct.productIdStr) == null) {
                str = "";
            }
            jSONObject.put("product_id", str);
            C1694330u5E c1694330u5E = c1694300u5B.LIZJ.a;
            if (c1694330u5E == null || (str2 = c1694330u5E.LIZ) == null) {
                str2 = "";
            }
            jSONObject.put("order_id", str2);
            EntertainmentProductStruct entertainmentProductStruct2 = c1694300u5B.LIZIZ.entertainmentProductInfo;
            if (entertainmentProductStruct2 != null && (str4 = entertainmentProductStruct2.skuIdStr) != null) {
                str5 = str4;
            }
            jSONObject.put("sku_id", str5);
            try {
                objCreateFailure = C01ZO.LIZIZ(jSONObject);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.aut26.iap", "opsil2pay1sch", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            final Map map = (Map) objCreateFailure;
            Aweme currentAweme = iAPAutoUnlockComponent.getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            }
            if (TextUtils.equals(aid, c1694300u5B.LIZIZ.getAid()) && (iAPAutoUnlockViewModel = iAPAutoUnlockComponent.l) != null && iAPAutoUnlockViewModel.Yk1(c1694300u5B.LIZIZ)) {
                if (DialogShowingManager.Companion.getInstance(fragmentActivity).isPaymentPayDialogShowing(true)) {
                    ALog.i("IAPAutoUnlockComponent", "openSilencePaymentScheme, isPaymentPayDialogShowing, skip");
                    C1694290u5A.LIZ(c1694300u5B.LIZIZ, videoItemParams, "before_open_silence_payment", false, -10001, "payment pay dialog is showing", map);
                } else {
                    C1694330u5E c1694330u5E2 = c1694300u5B.LIZJ.a;
                    if (c1694330u5E2 != null && (str3 = c1694330u5E2.LIZJ) != null) {
                        C281320Atb c281320AtbLIZ = C281310Ata.LIZ(str3);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        c281320AtbLIZ.LIZJ("client_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        final String string = c281320AtbLIZ.LIZLLL().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, string);
                        smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0u5C
                            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                            public final void onSuccess() {
                                super.onSuccess();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openSilencePaymentScheme success, scheme=");
                                sb.append(string);
                                ALog.i("IAPAutoUnlockComponent", StringBuilderCache.release(sb));
                                C1694290u5A.LIZ(c1694300u5B.LIZIZ, videoItemParams, "open_silence_payment", true, 0, "", map);
                            }

                            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                            public final void onFail(String str6, String str7) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openSilencePaymentScheme onFail, url=");
                                sb.append(str6);
                                sb.append(", error=");
                                sb.append(str7);
                                ALog.e("IAPAutoUnlockComponent", StringBuilderCache.release(sb));
                                C1694290u5A.LIZ(c1694300u5B.LIZIZ, videoItemParams, "open_silence_payment", false, -10002, str7, map);
                            }
                        });
                        smartRouteBuildRoute.open();
                    }
                }
            } else {
                ALog.i("IAPAutoUnlockComponent", "openSilencePaymentScheme, payment is cancelled, skip");
                C1694290u5A.LIZ(c1694300u5B.LIZIZ, videoItemParams, "before_open_silence_payment", false, -10000, "slide up or down or leave playlet, payment is cancelled", map);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0302 A[PHI: r14
      0x0302: PHI (r14v1 float) = (r14v0 float), (r14v5 float), (r14v5 float), (r14v5 float) binds: [B:133:0x025a, B:138:0x026a, B:140:0x026e, B:142:0x0276] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS506S0200000_33 r19, java.lang.Object r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$1(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS506S0200000_33 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$27(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS506S0200000_33 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$33(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        LongRange longRange;
        LongRange longRange2;
        long j;
        long j2;
        List listNl1;
        long j3;
        MixStatisStruct mixStatisStruct;
        long j4;
        MixStatisStruct mixStatisStruct2;
        MixStatisStruct mixStatisStruct3;
        MixStatisStruct mixStatisStruct4;
        FlowAwemeSet flowAwemeSet = (FlowAwemeSet) obj;
        if (!(flowAwemeSet.LIZJ.LIZIZ instanceof C554420Li1)) {
            int iIndexOf = ((C1699650uDo) aLambdaS506S0200000_33.l1).LJ.indexOf((CompilationFlow) aLambdaS506S0200000_33.l0);
            boolean z = true;
            if (iIndexOf >= 0 && iIndexOf < ((C1699650uDo) aLambdaS506S0200000_33.l1).LJ.size() && !((ArrayList) flowAwemeSet.LIZIZ).isEmpty()) {
                int i = iIndexOf;
                while (i >= 0) {
                    int i2 = i - 1;
                    CompilationFlow compilationFlow = (CompilationFlow) CollectionsKt___CollectionsKt.getOrNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ, i2);
                    if (compilationFlow == null || compilationFlow.y.getLast() < ((CompilationFlow) aLambdaS506S0200000_33.l0).y.getFirst()) {
                        break;
                    }
                    i = i2;
                }
                int i3 = iIndexOf;
                while (i3 < ((C1699650uDo) aLambdaS506S0200000_33.l1).LJ.size()) {
                    int i4 = i3 + 1;
                    CompilationFlow compilationFlow2 = (CompilationFlow) CollectionsKt___CollectionsKt.getOrNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ, i4);
                    if (compilationFlow2 == null || compilationFlow2.y.getFirst() > ((CompilationFlow) aLambdaS506S0200000_33.l0).y.getLast()) {
                        break;
                    }
                    i3 = i4;
                }
                if (i < i3) {
                    CompilationFlow compilationFlow3 = (CompilationFlow) aLambdaS506S0200000_33.l0;
                    CompilationFlow compilationFlow4 = (CompilationFlow) CollectionsKt___CollectionsKt.getOrNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ, i);
                    if (compilationFlow4 == null || (longRange = compilationFlow4.y) == null) {
                        longRange = ((CompilationFlow) aLambdaS506S0200000_33.l0).y;
                    }
                    long first = longRange.getFirst();
                    CompilationFlow compilationFlow5 = (CompilationFlow) CollectionsKt___CollectionsKt.getOrNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ, i3);
                    if (compilationFlow5 == null || (longRange2 = compilationFlow5.y) == null) {
                        longRange2 = ((CompilationFlow) aLambdaS506S0200000_33.l0).y;
                    }
                    LongRange longRange3 = new LongRange(first, longRange2.getLast());
                    compilationFlow3.getClass();
                    compilationFlow3.y = longRange3;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(((CompilationFlow) aLambdaS506S0200000_33.l0).nl1());
                    MixStruct mixInfo = ((Aweme) CollectionsKt___CollectionsKt.first((List) arrayList)).getMixInfo();
                    if (mixInfo != null && (mixStatisStruct4 = mixInfo.statis) != null) {
                        j = mixStatisStruct4.currentEpisode;
                    } else {
                        j = 1;
                    }
                    MixStruct mixInfo2 = ((Aweme) CollectionsKt___CollectionsKt.last((List) arrayList)).getMixInfo();
                    if (mixInfo2 != null && (mixStatisStruct3 = mixInfo2.statis) != null) {
                        j2 = mixStatisStruct3.currentEpisode;
                    } else {
                        j2 = 1;
                    }
                    BaseDataFlowViewModel<T, K> baseDataFlowViewModel = BaseDataFlowViewModel.this;
                    boolean z2 = baseDataFlowViewModel.q;
                    boolean z3 = baseDataFlowViewModel.r;
                    int i5 = i;
                    while (i5 <= i3) {
                        BaseDataFlowViewModel baseDataFlowViewModel2 = (BaseDataFlowViewModel) CollectionsKt___CollectionsKt.getOrNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ, i5);
                        if (baseDataFlowViewModel2 != null && (listNl1 = baseDataFlowViewModel2.nl1()) != null && (!listNl1.isEmpty()) == z) {
                            if (i5 < iIndexOf) {
                                MixStruct mixInfo3 = ((Aweme) CollectionsKt___CollectionsKt.first(listNl1)).getMixInfo();
                                if (mixInfo3 != null && (mixStatisStruct2 = mixInfo3.statis) != null) {
                                    j4 = mixStatisStruct2.currentEpisode;
                                } else {
                                    j4 = Long.MAX_VALUE;
                                }
                                if (j4 < j) {
                                    arrayList.addAll(0, listNl1);
                                    z3 = BaseDataFlowViewModel.this.r;
                                    j = j4;
                                }
                            } else if (i5 > iIndexOf) {
                                MixStruct mixInfo4 = ((Aweme) CollectionsKt___CollectionsKt.last(listNl1)).getMixInfo();
                                if (mixInfo4 != null && (mixStatisStruct = mixInfo4.statis) != null) {
                                    j3 = mixStatisStruct.currentEpisode;
                                } else {
                                    j3 = 1;
                                }
                                if (j3 > j2) {
                                    arrayList.addAll(listNl1);
                                    z2 = BaseDataFlowViewModel.this.q;
                                    j2 = j3;
                                }
                            }
                        }
                        i5++;
                        z = true;
                    }
                    ((CompilationFlow) aLambdaS506S0200000_33.l0).Dl1(arrayList, z2, z3);
                    int i6 = i3 - i;
                    while (i6 >= 0) {
                        i6--;
                        CompilationFlow compilationFlow6 = ((C1699650uDo) aLambdaS506S0200000_33.l1).LJ.get(i);
                        Intrinsics.checkNotNullExpressionValue(compilationFlow6, "get(...)");
                        if (Intrinsics.areEqual(compilationFlow6, (CompilationFlow) aLambdaS506S0200000_33.l0)) {
                            i++;
                        } else {
                            List<C1699660uDp> list = ((C1699650uDo) aLambdaS506S0200000_33.l1).LJFF.get(compilationFlow6);
                            if (list != null) {
                                CompilationFlow compilationFlow7 = (CompilationFlow) aLambdaS506S0200000_33.l0;
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    ((C1699660uDp) it.next()).LIZ.setValue(compilationFlow7);
                                }
                                List<C1699660uDp> list2 = ((C1699650uDo) aLambdaS506S0200000_33.l1).LJFF.get((CompilationFlow) aLambdaS506S0200000_33.l0);
                                if (list2 != null) {
                                    list2.addAll(list);
                                }
                                Intrinsics.checkNotNull(((C1699650uDo) aLambdaS506S0200000_33.l1).LJ.remove(i));
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[PHI: r6
      0x0096: PHI (r6v8 java.lang.String) = (r6v0 java.lang.String), (r6v9 java.lang.String) binds: [B:43:0x0094, B:41:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cc A[PHI: r6
      0x01cc: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v8 java.lang.String), (r6v8 java.lang.String) binds: [B:43:0x0094, B:45:0x0098, B:47:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$79(kotlin.jvm.internal.ALambdaS506S0200000_33 r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS506S0200000_33.invoke$79(kotlin.jvm.internal.ALambdaS506S0200000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS506S0200000_33 aLambdaS506S0200000_33, Object obj) {
        String aid;
        long jLIZ;
        InterfaceC1684230tow interfaceC1684230towLJ;
        boolean z;
        Aweme aweme;
        SelectUGBarInfo selectUGBarInfo;
        Integer numLIZ;
        String aid2;
        boolean z2;
        InterfaceC1684230tow interfaceC1684230towLJ2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        View renderView;
        InterfaceC1684230tow interfaceC1684230towLJ3;
        String aid3;
        View rootView;
        boolean zBooleanValue;
        String aid4;
        InterfaceC1684230tow interfaceC1684230towLJ4;
        String aid5;
        Aweme aweme2;
        Rect rectLIZLLL;
        int i;
        Rect rectLIZLLL2;
        Aweme aweme3;
        InterfaceC1684230tow interfaceC1684230towLJ5;
        C09DR player;
        String string;
        String urlKey;
        List<String> urlList;
        Video video;
        UrlModel originCover;
        Video video2;
        UrlModel originCover2;
        C1686610tsm it = (C1686610tsm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - RouteInnerPresenter.g >= 500) {
            RouteInnerPresenter.g = jCurrentTimeMillis;
            Context context = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getPageContext().getContext();
            if (context != null && !NetworkUtils.isNetworkAvailable(context)) {
                DuxToast.showText(context, "目前无网络可用");
            } else {
                boolean z3 = MLChannelNewRouteExp.LJIIJ;
                String str = null;
                if (z3) {
                    Aweme aweme4 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                    if (aweme4 != null && (video2 = aweme4.getVideo()) != null && (originCover2 = video2.getOriginCover()) != null) {
                        urlKey = originCover2.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    Aweme aweme5 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                    if (aweme5 != null && (video = aweme5.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
                        urlList = originCover.getUrlList();
                    } else {
                        urlList = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlKey, urlList));
                    lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
                    lightenImageRequestBuilderLoad.loadBitmap();
                }
                PreloadRepository preloadRepository = PreloadRepository.LIZ;
                ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getCardContext().LJFF();
                preloadRepository.getClass();
                if (!PreloadRepository.LJFF) {
                    PreloadRepository.LJFF = true;
                    PreloadRepository.LJI = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("进内流了V2, gotoDetailPage into inner page: ");
                sb.append(((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getCardContext().LJFF());
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("进内流了V2, PreloadRepository.isInclickInnerPage: ");
                sb2.append(PreloadRepository.LJI);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                Aweme aweme6 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                Integer numValueOf = Integer.valueOf(((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getCardContext().LJFF());
                Map<String, Integer> map = C1688550tvu.LIZIZ;
                Aweme aweme7 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                String str2 = "";
                if (aweme7 == null || (aid = aweme7.getAid()) == null) {
                    aid = "";
                }
                Integer num = (Integer) ((LinkedHashMap) map).get(aid);
                if (num != null && (string = num.toString()) != null) {
                    str2 = string;
                }
                C2203401B5j.LIZJ(aweme6, numValueOf, str2);
                QUIManager qUIManager = (QUIManager) ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).a.getValue();
                if (qUIManager != null && (interfaceC1684230towLJ5 = C1684210tou.LJ(qUIManager)) != null && (player = interfaceC1684230towLJ5.getPlayer()) != null) {
                    RouteInnerPresenter routeInnerPresenter = (RouteInnerPresenter) aLambdaS506S0200000_33.l1;
                    C1689490txQ playInfo = player.getPlayInfo();
                    if (playInfo != null) {
                        long currentPosition = playInfo.getCurrentPosition();
                        Aweme aweme8 = routeInnerPresenter.getAweme();
                        if (aweme8 != null) {
                            C1688510tvq.LIZLLL(currentPosition, aweme8);
                        }
                    }
                }
                Aweme aweme9 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                if (aweme9 != null) {
                    jLIZ = C1688510tvq.LIZ(aweme9);
                } else {
                    jLIZ = 0;
                }
                if (MLChannelNewRouteExp.LIZ() && (numLIZ = C1699040uCp.LIZ(((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme())) != null && numLIZ.intValue() == 2) {
                    RouteInnerPresenter routeInnerPresenter2 = (RouteInnerPresenter) aLambdaS506S0200000_33.l1;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(routeInnerPresenter2.getAweme(), "homepage_mediumvideo");
                    String strValueOf = String.valueOf(linkedHashMap.get("id"));
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    C1688740twD.LIZIZ = strValueOf;
                    String strValueOf2 = String.valueOf(linkedHashMap.get("data_type"));
                    Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
                    C1688740twD.LIZ = strValueOf2;
                    C0ME3 pageContext = routeInnerPresenter2.getPageContext();
                    RouteType routeType = RouteType.immersion;
                    routeInnerPresenter2.getCardContext().LJFF();
                    pageContext.M70(new C1687660tuT(routeType, routeInnerPresenter2.getAweme()), IDispatcher.EventType.NONE);
                    DetailFeedParam detailFeedParam = new DetailFeedParam();
                    detailFeedParam.setEnterFrom("homepage_mediumvideo");
                    Aweme aweme10 = routeInnerPresenter2.getAweme();
                    if (aweme10 != null) {
                        aid2 = aweme10.getAid();
                    } else {
                        aid2 = null;
                    }
                    detailFeedParam.setAid(aid2);
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put("ml_channel_enter_aid", detailFeedParam.getAid());
                    map2.put("action_type", "click");
                    map2.put("show_order", String.valueOf(routeInnerPresenter2.getCardContext().LJFF()));
                    map2.putAll(MLVideoCommonMobExtentionsKt.LJFF(routeInnerPresenter2.getAweme(), "homepage_mediumvideo_detail"));
                    detailFeedParam.setFeedParamExtra(map2);
                    detailFeedParam.setReportPlayTimeInDetail(true);
                    detailFeedParam.setPreviousPage("homepage_mediumvideo");
                    if (PreloadSetting.LIZ().LJIIIIZZ()) {
                        if (((Boolean) MLClickPreLoadVideoExperiments.LIZIZ.getValue()).booleanValue()) {
                            Aweme aweme11 = routeInnerPresenter2.getAweme();
                            String enterFrom = detailFeedParam.getEnterFrom();
                            C1688730twC c1688730twC = new C1688730twC();
                            C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
                            if (ResolutionSelectExperiment.LJ(detailFeedParam.getEnterFrom()) && ResolutionSelectExperiment.LIZIZ(routeInnerPresenter2.getAweme())) {
                                c1688730twC.LIZ = ((Boolean) MLClickPreRenderSuperResolutionSettings.LIZ.getValue()).booleanValue();
                                c1688730twC.LIZIZ = OVideoResolutionUtils.LIZIZ();
                            }
                            if (JingxuanAllScenePlayExp.LIZ() || ContinuePlayConditionOpt.LIZ()) {
                                c1688730twC.LIZJ = Integer.valueOf((int) C1693360u3f.LIZJ(routeInnerPresenter2.getAweme(), detailFeedParam.getEnterFrom(), false));
                            }
                            C20073913Zm.LIZLLL(aweme11, enterFrom, c1688730twC);
                        } else {
                            C13S7.LJIIJ(PreloadSetting.LIZ().LJIIZILJ() * 1024, routeInnerPresenter2.getAweme());
                        }
                    }
                    Aweme aweme12 = routeInnerPresenter2.getAweme();
                    if (aweme12 != null) {
                        C13YK.LIZJ(aweme12.getAid());
                    }
                    if (jLIZ > 0) {
                        String str3 = C1693360u3f.LIZ;
                        if (((Number) C1693360u3f.LJ(routeInnerPresenter2.getAweme(), detailFeedParam.getEnterFrom()).getFirst()).longValue() < 0) {
                            C1693360u3f.LJIIJ(detailFeedParam.getEnterFrom(), routeInnerPresenter2.getAweme(), null, jLIZ);
                        }
                    }
                    Context context2 = routeInnerPresenter2.getPageContext().getContext();
                    if (context2 != null) {
                        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context2);
                        detailFeedRouterBuildRoute.dataExtension(MLVideoChannelDetailDataExt.class, routeInnerPresenter2.getAweme());
                        detailFeedRouterBuildRoute.componentExtension(MLVInnerComponentExtension.class);
                        detailFeedRouterBuildRoute.mobExtension(MLVideoChannelDetailMobExt.class);
                        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                        if (!((Boolean) MLChannelSmallCardSharePlayer.LIZ.getValue()).booleanValue() ? !(Intrinsics.areEqual(routeInnerPresenter2.getCardContext().j, CardType.PLAYABLE_NORMAL_VIDEO.getType()) || Intrinsics.areEqual(routeInnerPresenter2.getCardContext().j, CardType.PLAYABLE_COPY_RIGHT_VIDEO.getType())) : !(!Intrinsics.areEqual(routeInnerPresenter2.getCardContext().j, CardType.AUTO_PLAY_NORMAL_VIDEO.getType()) || (aweme3 = routeInnerPresenter2.getAweme()) == null || !C1BCM.LJI(aweme3))) {
                            detailFeedParam.setVideoCurrentPosition(jLIZ);
                        } else {
                            detailFeedRouterBuildRoute.continuePlay(C1690690tzM.LIZJ(), -1L);
                        }
                        detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
                        detailFeedRouterBuildRoute.withParam("fake_cover_transition", false);
                        detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f01023d);
                        if (!Intrinsics.areEqual(routeInnerPresenter2.getCardContext().j, CardType.PLAYABLE_NORMAL_VIDEO.getType()) && !Intrinsics.areEqual(routeInnerPresenter2.getCardContext().j, CardType.PLAYABLE_COPY_RIGHT_VIDEO.getType())) {
                            if (MLChannelNewRouteExp.LJIIIZ) {
                                if (routeInnerPresenter2.c == null) {
                                    SmartRefreshLayout smartRefreshLayout = routeInnerPresenter2.getPageContext().getViewContext().LIZIZ;
                                    if (smartRefreshLayout == null) {
                                        rectLIZLLL2 = new Rect();
                                    } else {
                                        rectLIZLLL2 = ViewUtils.LIZLLL(smartRefreshLayout);
                                        Intrinsics.checkNotNullExpressionValue(rectLIZLLL2, "getViewLocationRectOnScreen(...)");
                                    }
                                    routeInnerPresenter2.c = rectLIZLLL2;
                                }
                                Rect rect = routeInnerPresenter2.c;
                                if (rect != null) {
                                    View rootView2 = routeInnerPresenter2.getRootView();
                                    if (rootView2 == null) {
                                        rectLIZLLL = new Rect();
                                    } else {
                                        rectLIZLLL = ViewUtils.LIZLLL(rootView2);
                                        Intrinsics.checkNotNullExpressionValue(rectLIZLLL, "getViewLocationRectOnScreen(...)");
                                    }
                                    int i2 = rectLIZLLL.top;
                                    int i3 = rect.top;
                                    if (i2 < i3) {
                                        i = i2 - i3;
                                    } else {
                                        int i4 = rectLIZLLL.bottom;
                                        int i5 = rect.bottom;
                                        if (i4 > i5) {
                                            i = i4 - i5;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                    routeInnerPresenter2.e = i;
                                    if (i != 0) {
                                        routeInnerPresenter2.getPageContext().LJIIJ(Boolean.TRUE, "NeedUpdateStaggerView");
                                        routeInnerPresenter2.d = true;
                                    }
                                }
                            }
                            detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
                            if (MLChannelNewRouteExp.LJII) {
                                rootView = routeInnerPresenter2.LIZ();
                            } else {
                                rootView = routeInnerPresenter2.getRootView();
                            }
                            Boolean bool = (Boolean) routeInnerPresenter2.getPageContext().LIZIZ("NeedUpdateStaggerView");
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            detailFeedRouterBuildRoute.withParam("update_stagger_view", zBooleanValue);
                            routeInnerPresenter2.getPageContext().LJIIJ(Boolean.FALSE, "NeedUpdateStaggerView");
                            if (((Boolean) MLChannelNewRouteExp.LJFF.getValue()).booleanValue()) {
                                if (rootView != null && (aweme2 = routeInnerPresenter2.getAweme()) != null) {
                                    detailFeedRouterBuildRoute.animConfig(new C1BGD(aweme2, rootView, false, false, false, false, null, MLChannelNewRouteExp.LJIIJJI, 92));
                                }
                                if (z3) {
                                    detailFeedRouterBuildRoute.animExtension(MLSmallCardDetailAnim.class);
                                }
                            } else {
                                if (rootView != null) {
                                    QUIManager qUIManager2 = (QUIManager) routeInnerPresenter2.a.getValue();
                                    if (qUIManager2 != null) {
                                        interfaceC1684230towLJ4 = C1684210tou.LJ(qUIManager2);
                                    } else {
                                        interfaceC1684230towLJ4 = null;
                                    }
                                    C0OD5 c0od5 = new C0OD5(rootView, interfaceC1684230towLJ4);
                                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                    Aweme aweme13 = routeInnerPresenter2.getAweme();
                                    if (aweme13 != null) {
                                        aid5 = aweme13.getAid();
                                    } else {
                                        aid5 = null;
                                    }
                                    SlidesStaggerScaleAnimStore.LJ(aid5, c0od5, true, true);
                                    detailFeedRouterBuildRoute.withParam("drag_to_exit", true);
                                    detailFeedRouterBuildRoute.withParam("extra_need_in_out_sync", false);
                                }
                                View viewLIZ = routeInnerPresenter2.LIZ();
                                if (viewLIZ != null) {
                                    Aweme aweme14 = routeInnerPresenter2.getAweme();
                                    if (aweme14 != null) {
                                        aid4 = aweme14.getAid();
                                    } else {
                                        aid4 = null;
                                    }
                                    detailFeedRouterBuildRoute.animConfig(new C1BGE(viewLIZ, aid4, false, false, null, 44));
                                }
                            }
                        } else {
                            if (DetailDragExitABV2.LIZ().LIZIZ()) {
                                View viewLIZ2 = routeInnerPresenter2.LIZ();
                                if (viewLIZ2 != null) {
                                    QUIManager qUIManager3 = (QUIManager) routeInnerPresenter2.a.getValue();
                                    if (qUIManager3 != null) {
                                        interfaceC1684230towLJ3 = C1684210tou.LJ(qUIManager3);
                                    } else {
                                        interfaceC1684230towLJ3 = null;
                                    }
                                    C0OD5 c0od52 = new C0OD5(viewLIZ2, interfaceC1684230towLJ3);
                                    LruCache<String, C841900Wtd> lruCache2 = SlidesStaggerScaleAnimStore.LIZ;
                                    Aweme aweme15 = routeInnerPresenter2.getAweme();
                                    if (aweme15 != null) {
                                        aid3 = aweme15.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    z2 = true;
                                    SlidesStaggerScaleAnimStore.LJ(aid3, c0od52, true, true);
                                } else {
                                    z2 = true;
                                }
                                detailFeedRouterBuildRoute.withParam("drag_to_exit", z2);
                            } else {
                                z2 = true;
                            }
                            detailFeedRouterBuildRoute.animExtension(MLVideoLargeDetailAnim.class);
                            detailFeedRouterBuildRoute.withParam("enable_override_exit_anim", z2);
                            QUIManager qUIManager4 = (QUIManager) routeInnerPresenter2.a.getValue();
                            if (qUIManager4 != null && (interfaceC1684230towLJ2 = C1684210tou.LJ(qUIManager4)) != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLJ2.LIZJ()) != null && (renderView = interfaceC1684120tolLIZJ.getRenderView()) != null) {
                                MLVideoLargeDetailAnim.Companion.getClass();
                                C202495145a.LIZ(renderView, z2);
                            }
                        }
                        if (MLChannelNewRouteExp.LJIIIIZZ && routeInnerPresenter2.getPageContext().getFragment().getActivity() != null) {
                            detailFeedRouterBuildRoute.withParam("previous_navigation_bar_color", true);
                        }
                        detailFeedRouterBuildRoute.listener((IDetailFeedListener) routeInnerPresenter2.f.getValue(), null);
                        detailFeedRouterBuildRoute.withParam("EZ_SINGLETON_AUTO_RELEASE", !MLVideoInnerPageRebuildSettings.LIZ());
                        detailFeedRouterBuildRoute.open();
                    }
                } else {
                    final RouteInnerPresenter routeInnerPresenter3 = (RouteInnerPresenter) aLambdaS506S0200000_33.l1;
                    Context context3 = ((View) aLambdaS506S0200000_33.l0).getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    routeInnerPresenter3.getClass();
                    Aweme aweme16 = routeInnerPresenter3.getAweme();
                    View viewLIZ3 = routeInnerPresenter3.LIZ();
                    QUIManager qUIManager5 = (QUIManager) routeInnerPresenter3.a.getValue();
                    if (qUIManager5 != null) {
                        interfaceC1684230towLJ = C1684210tou.LJ(qUIManager5);
                    } else {
                        interfaceC1684230towLJ = null;
                    }
                    if (!((Boolean) MLChannelSmallCardSharePlayer.LIZ.getValue()).booleanValue() ? !(Intrinsics.areEqual(routeInnerPresenter3.getCardContext().j, CardType.PLAYABLE_NORMAL_VIDEO.getType()) || Intrinsics.areEqual(routeInnerPresenter3.getCardContext().j, CardType.PLAYABLE_COPY_RIGHT_VIDEO.getType())) : !(!Intrinsics.areEqual(routeInnerPresenter3.getCardContext().j, CardType.AUTO_PLAY_NORMAL_VIDEO.getType()) || (aweme = routeInnerPresenter3.getAweme()) == null || !C1BCM.LJI(aweme))) {
                        z = false;
                    } else {
                        z = true;
                    }
                    C1699040uCp.LIZIZ(context3, aweme16, jLIZ, null, viewLIZ3, z, new ALambdaS917S0100000_33(routeInnerPresenter3, 435), new ALambdaS917S0100000_33(routeInnerPresenter3, 436), (IDetailFeedListener) routeInnerPresenter3.f.getValue(), new IDetailFeedListener() { // from class: X.0tuU
                        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                        public final void onExit() {
                            IDetailFeedListener.DefaultImpls.onExit(this);
                        }

                        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                        public final void LJLIIL(Aweme aweme17) {
                            IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme17);
                        }

                        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                        public final void O1(DetailDataEvent detailDataEvent) {
                            IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                        public final void LJIIJ(Aweme aweme17) {
                            Intrinsics.checkNotNullParameter(aweme17, "aweme");
                            C2203401B5j.LIZIZ("inflow");
                            routeInnerPresenter3.getPageContext().M70(new C1685440tqt(RouteType.immersion, aweme17.getAid()), IDispatcher.EventType.NONE);
                        }
                    }, interfaceC1684230towLJ, routeInnerPresenter3.getCardContext().LJFF(), 8);
                }
                Aweme aweme17 = ((RouteInnerPresenter) aLambdaS506S0200000_33.l1).getAweme();
                if (aweme17 != null && aweme17.selectUgBar != null && (selectUGBarInfo = aweme17.selectUgBar) != null && selectUGBarInfo.schema != null) {
                    if (selectUGBarInfo != null) {
                        str = selectUGBarInfo.schema;
                    }
                    String queryParameter = Uri.parse(str).getQueryParameter("gecko_preload_position");
                    IHunterPreActiveService.LIZ.getClass();
                    C1561810qdU.LIZIZ.LIZ("mediume_video_card_show", queryParameter, new ArrayList());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(DetailPagePanelParams detailPagePanelParams, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = detailPagePanelParams;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(SweepGiftHelper sweepGiftHelper, SweepGiftHelper sweepGiftHelper2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = sweepGiftHelper;
        this.l0 = sweepGiftHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(PocketVideoListDialog pocketVideoListDialog, PocketVideoListDialog<K, VM> pocketVideoListDialog2, SeriesTabEnum seriesTabEnum) {
        super(1);
        this.$t = seriesTabEnum;
        this.l1 = pocketVideoListDialog;
        this.l0 = pocketVideoListDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule, LongPressPanelParams longPressPanelParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPSpeedControlAbilityModule;
        this.l0 = longPressPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(CompilationInnerPageFragment compilationInnerPageFragment, CompilationInnerPageFragment compilationInnerPageFragment2, List<? extends Aweme> list) {
        super(1);
        this.$t = list;
        this.l1 = compilationInnerPageFragment;
        this.l0 = compilationInnerPageFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS506S0200000_33(CompilationFlow compilationFlow, CompilationFlow compilationFlow2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = compilationFlow;
        this.l0 = compilationFlow2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = seriesVideoPlayDetailPageFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS506S0200000_33(IFeedViewHolder iFeedViewHolder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = iFeedViewHolder;
        this.l0 = aweme;
    }
}
