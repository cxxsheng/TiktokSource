package kotlin.jvm.internal;

import X.AbstractC2228708hW;
import X.AnonymousClass0944;
import X.AnonymousClass0946;
import X.AnonymousClass0976;
import X.AnonymousClass1454;
import X.C03B7;
import X.C08C4;
import X.C092L;
import X.C092P;
import X.C094F;
import X.C097D;
import X.C09C4;
import X.C09CE;
import X.C09DR;
import X.C09DT;
import X.C09HY;
import X.C09I0;
import X.C09I1;
import X.C09I2;
import X.C09I3;
import X.C09I9;
import X.C09KK;
import X.C09LB;
import X.C0DOR;
import X.C0FF8;
import X.C0FQE;
import X.C0QUG;
import X.C1015880cQx;
import X.C1309020k3l;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1333220kgn;
import X.C1671140tTp;
import X.C1679480thH;
import X.C1695430u70;
import X.C1695730u7U;
import X.C16EO;
import X.C1717290ugG;
import X.C1776250wDM;
import X.C1865690yXc;
import X.C1972707hK;
import X.C1G59;
import X.C20848816bT;
import X.C2124608Dx;
import X.C2145808Mb;
import X.C2153308Oy;
import X.C21629519e6;
import X.C2185408aX;
import X.C2227008hF;
import X.C2227108hG;
import X.C2230708hq;
import X.C2264821De1;
import X.C2264901De9;
import X.C2264931DeC;
import X.C2265108nO;
import X.C2271708oS;
import X.C2273308oi;
import X.C2296208sP;
import X.C2303008tV;
import X.C2310708uk;
import X.C2311008un;
import X.C2311308uq;
import X.C2313008v7;
import X.C2315208vT;
import X.C2318408vz;
import X.C2328208xZ;
import X.C2331008y1;
import X.C2331108y2;
import X.C2337008yz;
import X.C2340008zT;
import X.C23482091x;
import X.C2374709Cc;
import X.C2389809Hx;
import X.C2389909Hy;
import X.C382960Et9;
import X.C616740O0v;
import X.C817760Vvn;
import X.C819590Vyk;
import X.InterfaceC1658660t9h;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684230tow;
import X.InterfaceC2209508eQ;
import X.InterfaceC2236608in;
import X.InterfaceC2312308v0;
import X.InterfaceC2312508v2;
import X.InterfaceC2327708xU;
import X.InterfaceC537170KvI;
import X.InterfaceC762920TpX;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.transition.Transition;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.PreviewCustomBgWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.shopping.feed.cardlist.anchor.container.AnchorInflowPageFragment$initBackground$1$2$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.component.FeedStoryComponent;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AnchorTab;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.selectview.SelectTabView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.JsbNetworkApi;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.longvideo.MetaInfo;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeNoticePopupTask;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidCheckUIOptComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component.CastControlComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.seekbar.FeedVideoPlayerModeSeekBarPresenter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler;
import com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoServerColouring;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.friendlist.RelationList;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel.FeedVideoRedPacketLynxPanelAnimPresenter;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.ReadOnceShow;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.ShowUserData;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.SVLandscapeCastUIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.LandscapeFitScreenMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.TipsPresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.guide.LandscapeGuidePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeTitleBarPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapeFullScreenPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.MorePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.PlaybackModePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LoadMoreFooterPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.OLandscapePagerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.physical.OPhysicalEventPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar.LandscapeChapterEntranceControlPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.longervideo.landscape.view.PanelSwitch;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.modules.horizontal.LongVideoFeedLandscapeSeekBarModule;
import com.ss.android.ugc.aweme.longvideo.modules.vertical.bottom.LongVideoFeedVerticalSeekBarModule;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoCleanModeSeekBarPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.PageLoadDynamicUIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterGuideDynamicPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterGuideDynamicPresenter$onBind$2$1;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.model.TitleBlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageLoadUIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository;
import com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refresh$1$1;
import com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository;
import com.ss.android.ugc.aweme.lvideo.theater.view.SkeletonShimmerView;
import com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiGridFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel;
import com.ss.android.ugc.aweme.payment.ability.PaymentDataRefreshAbility;
import com.ss.android.ugc.aweme.payment.api.PaymentApi;
import com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.port.in.imagetemplate.ImageTemplateRecommendData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastFeedControlComponent;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PlayIconPresenter;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenRecommendAlbumModel;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumTailFragmentVM;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.more.speed.play.TeenMoreSpeedPlayViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.more.speed.play.TeenMoreSpeedPlayViewHolderV2;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import com.ss.android.ugc.aweme.teen.profile.author.view.TeenProfileAuthorHeadView;
import com.ss.android.ugc.aweme.teen.profile.author.view.TeenProfileAuthorTitleBar;
import com.ss.android.ugc.aweme.teen.profile.util.ProfileSubscribeAndBlockHelper;
import com.ss.android.ugc.aweme.tools.infini.im.ui.NewSharePanelDialog;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend.InfiniImageTemplateRecommendComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend.InfiniImageTemplateRecommendMonitor;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS477S0200000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C08C4 c08c4, Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = c08c4;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2185408aX c2185408aX, Transition transition, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2185408aX;
        this.l0 = transition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2271708oS c2271708oS, TeenMoreSpeedPlayViewHolder teenMoreSpeedPlayViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2271708oS;
        this.l1 = teenMoreSpeedPlayViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2271708oS c2271708oS, TeenMoreSpeedPlayViewHolderV2 teenMoreSpeedPlayViewHolderV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2271708oS;
        this.l1 = teenMoreSpeedPlayViewHolderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2296208sP c2296208sP, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2296208sP;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2303008tV c2303008tV, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2303008tV;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2310708uk c2310708uk, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2310708uk;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(C2315208vT c2315208vT, C2315208vT c2315208vT2, List<? extends ChapterInfo> list) {
        super(1);
        this.$t = list;
        this.l1 = c2315208vT;
        this.l0 = c2315208vT2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C2340008zT c2340008zT, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2340008zT;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C092L c092l, C2311308uq c2311308uq, int i) {
        super(1);
        this.$t = i;
        this.l1 = c092l;
        this.l0 = c2311308uq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(C0DOR c0dor, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0dor;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC537170KvI;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Context context, Context context2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(View view, UnFoldStrangerBoxUI unFoldStrangerBoxUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = unFoldStrangerBoxUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(View view, TipsPresenter2 tipsPresenter2, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = tipsPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(Fragment fragment, FeedVideoPlayerModeSeekBarPresenter feedVideoPlayerModeSeekBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = feedVideoPlayerModeSeekBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(Fragment fragment, LongVideoCleanModeSeekBarPresenter longVideoCleanModeSeekBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = longVideoCleanModeSeekBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(LiveData liveData, LiveData<Object> liveData2, MediatorLiveData<Pair<Object, Object>> mediatorLiveData) {
        super(1);
        this.$t = mediatorLiveData;
        this.l1 = liveData;
        this.l0 = liveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(PreviewCustomBgWidget previewCustomBgWidget, PreviewCustomBgWidget previewCustomBgWidget2, Function1<? super VoiceLiveTheme, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = previewCustomBgWidget;
        this.l0 = previewCustomBgWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(HSImageView hSImageView, HSImageView hSImageView2, int i) {
        super(1);
        this.$t = i;
        this.l1 = hSImageView;
        this.l0 = hSImageView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(DuxTextView duxTextView, WatchLaterBottomPresenter watchLaterBottomPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxTextView;
        this.l1 = watchLaterBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(BulletContainerView bulletContainerView, BulletContainerView bulletContainerView2, int i) {
        super(1);
        this.$t = i;
        this.l1 = bulletContainerView;
        this.l0 = bulletContainerView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(CubeConfig cubeConfig, CubeConfig cubeConfig2, Ref.ObjectRef<Throwable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = cubeConfig;
        this.l1 = cubeConfig2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Message message, Message message2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = message;
        this.l0 = message2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(SmartRefreshLayout smartRefreshLayout, LoadMoreFooterPresenter loadMoreFooterPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = smartRefreshLayout;
        this.l1 = loadMoreFooterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(FeedStoryComponent feedStoryComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedStoryComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(AvAlbumModel avAlbumModel, C0QUG c0qug, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.l1 = c0qug;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(SelectTabView selectTabView, AnchorTab anchorTab, int i) {
        super(1);
        this.$t = i;
        this.l1 = selectTabView;
        this.l0 = anchorTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(ShopCachalotViewModule shopCachalotViewModule, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = shopCachalotViewModule;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(CertificateTaskViewModel certificateTaskViewModel, CertificateTaskStruct certificateTaskStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = certificateTaskViewModel;
        this.l0 = certificateTaskStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LPPBgPlaySettingsModule lPPBgPlaySettingsModule, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPBgPlaySettingsModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(Aweme aweme, OPhysicalEventPresenter oPhysicalEventPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = oPhysicalEventPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(Aweme aweme, PaymentDataRefreshAbility paymentDataRefreshAbility, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = paymentDataRefreshAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(VideoItemParams videoItemParams, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(MultiDeviceResumeNoticePopupTask.MDRNoticeDialog mDRNoticeDialog, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = mDRNoticeDialog;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(FollowAidCheckUIOptComponent followAidCheckUIOptComponent, FollowFeed followFeed, int i) {
        super(1);
        this.$t = i;
        this.l1 = followAidCheckUIOptComponent;
        this.l0 = followFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(CastControlComponent castControlComponent, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = castControlComponent;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(FollowingGroupDetailAdapter followingGroupDetailAdapter, FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = followingGroupDetailAdapter;
        this.l1 = followingGroupDetailHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(FeedVideoRedPacketLynxPanelAnimPresenter feedVideoRedPacketLynxPanelAnimPresenter, C2153308Oy c2153308Oy, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVideoRedPacketLynxPanelAnimPresenter;
        this.l0 = c2153308Oy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(BasicReadSendStatusUI basicReadSendStatusUI, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = basicReadSendStatusUI;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(QModel qModel, LandscapeGuidePresenter landscapeGuidePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = landscapeGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(SVLandscapeCastUIPresenter sVLandscapeCastUIPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = sVLandscapeCastUIPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(ODanmakuEntrancePresenter2 oDanmakuEntrancePresenter2, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = oDanmakuEntrancePresenter2;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(OLandscapeCastIconPresenter.LongVideoCastPlayerListener longVideoCastPlayerListener, C2311308uq c2311308uq, int i) {
        super(1);
        this.$t = i;
        this.l1 = longVideoCastPlayerListener;
        this.l0 = c2311308uq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeFitScreenMobPresenter landscapeFitScreenMobPresenter, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeFitScreenMobPresenter;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeGuidePresenter landscapeGuidePresenter, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeGuidePresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeTitleBarPresenter landscapeTitleBarPresenter, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeTitleBarPresenter;
        this.l0 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeFullScreenPresenter landscapeFullScreenPresenter, AbstractC2228708hW abstractC2228708hW, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeFullScreenPresenter;
        this.l0 = abstractC2228708hW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapePiPPresenter landscapePiPPresenter, AbstractC2228708hW abstractC2228708hW, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapePiPPresenter;
        this.l0 = abstractC2228708hW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(MorePanelPresenter morePanelPresenter, PanelSwitch panelSwitch, int i) {
        super(1);
        this.$t = i;
        this.l1 = morePanelPresenter;
        this.l0 = panelSwitch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PlaybackModePresenter playbackModePresenter, ConstraintLayout constraintLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = playbackModePresenter;
        this.l0 = constraintLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeBgPlayPresenter landscapeBgPlayPresenter, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeBgPlayPresenter;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapePiPPresenter landscapePiPPresenter, IPadPIPService iPadPIPService, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapePiPPresenter;
        this.l0 = iPadPIPService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter playbackModePresenter, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = playbackModePresenter;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeKeepBgPlayPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(TipsPresenter tipsPresenter, TipsPresenter tipsPresenter2, Queue<Pair<CharSequence, Integer>> queue) {
        super(1);
        this.$t = queue;
        this.l1 = tipsPresenter;
        this.l0 = tipsPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(TipsPresenter tipsPresenter, TipsPresenter tipsPresenter2, Pair<? extends Runnable, Boolean> pair) {
        super(1);
        this.$t = pair;
        this.l1 = tipsPresenter;
        this.l0 = tipsPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(LandscapeChapterEntranceControlPresenter landscapeChapterEntranceControlPresenter, LandscapeChapterEntranceControlPresenter landscapeChapterEntranceControlPresenter2, Function1<? super Long, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = landscapeChapterEntranceControlPresenter;
        this.l0 = landscapeChapterEntranceControlPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(LandscapeChapterEntranceControlPresenter landscapeChapterEntranceControlPresenter, LandscapeChapterEntranceControlPresenter landscapeChapterEntranceControlPresenter2, Ref.ObjectRef<List<ChapterInfo>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = landscapeChapterEntranceControlPresenter;
        this.l0 = landscapeChapterEntranceControlPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LandscapeFeedItem landscapeFeedItem, C2265108nO c2265108nO, int i) {
        super(1);
        this.$t = i;
        this.l0 = landscapeFeedItem;
        this.l1 = c2265108nO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LoadType loadType, C09I3 c09i3, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadType;
        this.l1 = c09i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(LoadType loadType, EntityRepository entityRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadType;
        this.l1 = entityRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PageLoadDynamicUIPresenter pageLoadDynamicUIPresenter, DmtStatusView dmtStatusView, int i) {
        super(1);
        this.$t = i;
        this.l1 = pageLoadDynamicUIPresenter;
        this.l0 = dmtStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = theaterDynamicPageListLoadPresenter;
        this.l0 = doubleBallSwipeRefreshLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PageLoadUIPresenter pageLoadUIPresenter, DmtStatusView dmtStatusView, int i) {
        super(1);
        this.$t = i;
        this.l1 = pageLoadUIPresenter;
        this.l0 = dmtStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(TheaterPageListLoadPresenter theaterPageListLoadPresenter, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = theaterPageListLoadPresenter;
        this.l0 = doubleBallSwipeRefreshLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(LVTheaterPageRepository lVTheaterPageRepository, LVTheaterPageRepository lVTheaterPageRepository2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = lVTheaterPageRepository;
        this.l0 = lVTheaterPageRepository2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PoiCoiGridFlowFeedView poiCoiGridFlowFeedView, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiCoiGridFlowFeedView;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(CommentTabUgcFlowFeedView commentTabUgcFlowFeedView, CommentTabUgcFlowFeedView commentTabUgcFlowFeedView2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = commentTabUgcFlowFeedView;
        this.l0 = commentTabUgcFlowFeedView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(User user, TeenProfileAuthorHeadView teenProfileAuthorHeadView, int i) {
        super(1);
        this.$t = i;
        this.l0 = user;
        this.l1 = teenProfileAuthorHeadView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(User user, TeenProfileAuthorTitleBar teenProfileAuthorTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = user;
        this.l1 = teenProfileAuthorTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(CastFeedControlComponent castFeedControlComponent, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = castFeedControlComponent;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PlayIconPresenter playIconPresenter, DuxImageView duxImageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = playIconPresenter;
        this.l0 = duxImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(TeenClickMoreFragment teenClickMoreFragment, C2273308oi c2273308oi, int i) {
        super(1);
        this.$t = i;
        this.l0 = teenClickMoreFragment;
        this.l1 = c2273308oi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(NewSharePanelDialog newSharePanelDialog, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = newSharePanelDialog;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent, Long l, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniImageTemplateRecommendComponent;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Consumer consumer, Consumer<Throwable> consumer2, C1311310k7S c1311310k7S) {
        super(1);
        this.$t = c1311310k7S;
        this.l0 = consumer;
        this.l1 = consumer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(List list, List<TabInfo> list2, PoiAlbumTagLayout poiAlbumTagLayout) {
        super(1);
        this.$t = poiAlbumTagLayout;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(List list, List<IMUser> list2, CountDownLatch countDownLatch) {
        super(1);
        this.$t = countDownLatch;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Continuation continuation, Continuation<? super AwemeDraft> continuation2, AwemeDraft awemeDraft) {
        super(1);
        this.$t = awemeDraft;
        this.l1 = continuation;
        this.l0 = continuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function0 function0, Function0<Unit> function02, ChooseFavoritesFolderDialog chooseFavoritesFolderDialog) {
        super(1);
        this.$t = chooseFavoritesFolderDialog;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function0 function0, Function0<Unit> function02, ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2) {
        super(1);
        this.$t = chooseFavoritesFolderDialogV2;
        this.l0 = function0;
        this.l1 = function02;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS477S0200000_4(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 6: goto Lf;
                case 94: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function1 function1, Function1<? super IMUser, Unit> function12, IMUser iMUser) {
        super(1);
        this.$t = iMUser;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function1 function1, Function1<? super AnonymousClass0944, Unit> function12, LandscapeFeedItem landscapeFeedItem) {
        super(1);
        this.$t = landscapeFeedItem;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function1 function1, Function1<? super IMUser, Unit> function12, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Function2 function2, Function2<? super Boolean, ? super Boolean, Unit> function22, CinemaMainDataViewModel cinemaMainDataViewModel) {
        super(1);
        this.$t = cinemaMainDataViewModel;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(Ref.BooleanRef booleanRef, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Function1<? super Float, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = floatRef;
        this.l0 = floatRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<List<Integer>> objectRef2, HandlerQueryTypeHandler handlerQueryTypeHandler) {
        super(1);
        this.$t = handlerQueryTypeHandler;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<RecyclerView> objectRef2, OLandscapePagerPresenter oLandscapePagerPresenter) {
        super(1);
        this.$t = oLandscapePagerPresenter;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(CancellableContinuation cancellableContinuation, CancellableContinuation<? super List<? extends IMUser>> cancellableContinuation2, List<? extends IMUser> list) {
        super(1);
        this.$t = list;
        this.l0 = cancellableContinuation;
        this.l1 = cancellableContinuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(Deferred deferred, Deferred<? extends C097D> deferred2, Continuation<? super C097D> continuation) {
        super(1);
        this.$t = continuation;
        this.l1 = deferred;
        this.l0 = deferred2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(JSONObject jSONObject, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(JSONObject jSONObject, OLandscapeCastIconPresenter oLandscapeCastIconPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = oLandscapeCastIconPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(JSONObject jSONObject, JSONObject jSONObject2, Function3<? super HashMap<String, String>, ? super Boolean, ? super JSONObject, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l1 = jSONObject;
        this.l0 = jSONObject2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS477S0200000_4.l1;
        float f = floatRef.element - fFloatValue;
        floatRef.element = f;
        ((Function1) aLambdaS477S0200000_4.l0).invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS477S0200000_4.l1;
        float f = floatRef.element - fFloatValue;
        floatRef.element = f;
        ((Function1) aLambdaS477S0200000_4.l0).invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        PlayIconPresenter playIconPresenter = (PlayIconPresenter) aLambdaS477S0200000_4.l1;
        PlayIconPresenter.LLJJL(playIconPresenter, (DuxImageView) aLambdaS477S0200000_4.l0, ((Number) playIconPresenter.d.getValue()).intValue(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        PlayIconPresenter playIconPresenter = (PlayIconPresenter) aLambdaS477S0200000_4.l1;
        PlayIconPresenter.LLJJL(playIconPresenter, (DuxImageView) aLambdaS477S0200000_4.l0, ((Number) playIconPresenter.c.getValue()).intValue(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Continuation continuation = (Continuation) aLambdaS477S0200000_4.l1;
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS477S0200000_4.l0;
        Result.m1866constructorimpl(awemeDraft);
        continuation.resumeWith(awemeDraft);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2185408aX.LIZIZ((C2185408aX) aLambdaS477S0200000_4.l1, (Transition) aLambdaS477S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS477S0200000_4.l1).invoke();
        ((Function0) aLambdaS477S0200000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String groupId;
        JSONObject jSONObject = (JSONObject) aLambdaS477S0200000_4.l1;
        Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            groupId = "";
        }
        return jSONObject.optString("search_result_id", groupId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((Ref.BooleanRef) aLambdaS477S0200000_4.l1).element = true;
        Runnable runnable = (Runnable) aLambdaS477S0200000_4.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C2374709Cc.LIZ(((CertificateTaskViewModel) aLambdaS477S0200000_4.l1).c, (CertificateTaskStruct) aLambdaS477S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C2374709Cc.LIZ(((CertificateTaskViewModel) aLambdaS477S0200000_4.l1).c, (CertificateTaskStruct) aLambdaS477S0200000_4.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aid;
        FollowAidCheckUIOptComponent followAidCheckUIOptComponent = (FollowAidCheckUIOptComponent) aLambdaS477S0200000_4.l1;
        Aweme aweme = ((FollowFeed) aLambdaS477S0200000_4.l0).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        followAidCheckUIOptComponent.LJIIZILJ(aid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) ((Ref.ObjectRef) aLambdaS477S0200000_4.l0).element).add(it.getSecond());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) ((Ref.ObjectRef) aLambdaS477S0200000_4.l0).element).add(it.getSecond());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            C819590Vyk.LJ((Context) aLambdaS477S0200000_4.l0, th);
        }
        ((Function0) aLambdaS477S0200000_4.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((HSImageView) aLambdaS477S0200000_4.l1).setVisibility(4);
        ((HSImageView) aLambdaS477S0200000_4.l0).setImageBitmap((Bitmap) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) aLambdaS477S0200000_4.l1).addAll(it);
        ((CountDownLatch) aLambdaS477S0200000_4.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ((Function1) aLambdaS477S0200000_4.l1).invoke(iMUser);
        } else {
            ((Function0) aLambdaS477S0200000_4.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            HSImageView hSImageView = (HSImageView) aLambdaS477S0200000_4.l1;
            if (hSImageView != null) {
                hSImageView.setVisibility(4);
            }
            HSImageView hSImageView2 = (HSImageView) aLambdaS477S0200000_4.l0;
            if (hSImageView2 != null) {
                hSImageView2.setImageBitmap(bitmap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function0) aLambdaS477S0200000_4.l0).invoke();
        } else {
            ((Function0) aLambdaS477S0200000_4.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        LandscapeFullScreenPresenter landscapeFullScreenPresenter = (LandscapeFullScreenPresenter) aLambdaS477S0200000_4.l1;
        boolean z = ((C09C4) obj).LIZ;
        landscapeFullScreenPresenter.b = z;
        ((AbstractC2228708hW) aLambdaS477S0200000_4.l0).LIZ(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Boolean bool = (Boolean) obj;
        LandscapePiPPresenter landscapePiPPresenter = (LandscapePiPPresenter) aLambdaS477S0200000_4.l1;
        Intrinsics.checkNotNull(bool);
        landscapePiPPresenter.b = bool.booleanValue();
        ((AbstractC2228708hW) aLambdaS477S0200000_4.l0).LIZ(((LandscapePiPPresenter) aLambdaS477S0200000_4.l1).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TipsPresenter) aLambdaS477S0200000_4.l1).LLLIL();
        ((Runnable) ((Pair) aLambdaS477S0200000_4.l0).getFirst()).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(it, (BulletContainerView) aLambdaS477S0200000_4.l1);
        it.addView((BulletContainerView) aLambdaS477S0200000_4.l0, ((BulletContainerView) aLambdaS477S0200000_4.l1).getLayoutParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function0) aLambdaS477S0200000_4.l0).invoke();
        } else {
            Function0 function0 = (Function0) aLambdaS477S0200000_4.l1;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((PoiCoiGridFlowFeedView) aLambdaS477S0200000_4.l1).LJJJJZI((Aweme) aLambdaS477S0200000_4.l0, UGCMonitor.TYPE_VIDEO);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        C1015880cQx.LIZ(with, (CommentTabUgcFlowFeedView) aLambdaS477S0200000_4.l1, (String) ((Ref.ObjectRef) aLambdaS477S0200000_4.l0).element, false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        pairArr[1] = TuplesKt.to("error_msg", message);
        C1695430u70.LJI(aweme, "payment_pre_request_paid_data_error", ((PaymentDataRefreshAbility) aLambdaS477S0200000_4.l1).LJII, null, MapsKt__MapsKt.mutableMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aid;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: try request ad data error ");
        Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(' ');
        sb.append(th);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < ((List) aLambdaS477S0200000_4.l0).size() && iIntValue >= 0) {
            String tabId = ((TabInfo) ((List) aLambdaS477S0200000_4.l0).get(iIntValue)).getTabId();
            if (tabId == null) {
                tabId = "";
            }
            ((PoiAlbumTagLayout) aLambdaS477S0200000_4.l1).LIZLLL(iIntValue, tabId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        boolean z;
        PlayIconPresenter playIconPresenter = (PlayIconPresenter) aLambdaS477S0200000_4.l1;
        DuxImageView duxImageView = (DuxImageView) aLambdaS477S0200000_4.l0;
        int iIntValue = ((Number) playIconPresenter.c.getValue()).intValue();
        if (((Integer) obj).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        PlayIconPresenter.LLJJL(playIconPresenter, duxImageView, iIntValue, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS477S0200000_4.l0);
        creativeMobEvent.appendParam("primary_category_name", ((C0QUG) aLambdaS477S0200000_4.l1).LIZ);
        creativeMobEvent.appendParam("secondary_category_num", ((C0QUG) aLambdaS477S0200000_4.l1).LIZIZ.size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Object obj2;
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        C2271708oS c2271708oS = (C2271708oS) aLambdaS477S0200000_4.l0;
        if (c2271708oS != null) {
            obj2 = c2271708oS.LIZIZ;
        } else {
            obj2 = null;
        }
        trackModel.LIZJ(obj2, "speed_mode", false, "default");
        trackModel.LIZJ(Integer.valueOf(TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) ((TeenMoreSpeedPlayViewHolder) aLambdaS477S0200000_4.l1).b.getValue()) ? 1 : 0), "pinch_zoom", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Object obj2;
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        C2271708oS c2271708oS = (C2271708oS) aLambdaS477S0200000_4.l0;
        if (c2271708oS != null) {
            obj2 = c2271708oS.LIZIZ;
        } else {
            obj2 = null;
        }
        trackModel.LIZJ(obj2, "speed_mode", false, "default");
        trackModel.LIZJ(Integer.valueOf(TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) ((TeenMoreSpeedPlayViewHolderV2) aLambdaS477S0200000_4.l1).b.getValue()) ? 1 : 0), "pinch_zoom", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        ((Consumer) aLambdaS477S0200000_4.l0).accept(th);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS477S0200000_4.l1).LIZ, th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        ((Consumer) aLambdaS477S0200000_4.l0).accept(th);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1311300k7R.LIZ(0, ((C1311310k7S) aLambdaS477S0200000_4.l1).LIZ, th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC537170KvI) aLambdaS477S0200000_4.l0).onFailed(0, it.getMessage());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConfigMethod getConfigParams, params = ");
        sb.append((JSONObject) aLambdaS477S0200000_4.l1);
        EnsureManager.ensureNotReachHere(it, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C08C4 c08c4 = (C08C4) aLambdaS477S0200000_4.l0;
        if (c08c4 != null) {
            String string = ((Context) aLambdaS477S0200000_4.l1).getString(R.string.__res_0x7f115484);
            SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) c08c4;
            settingAccountAndSafetyActivity.C = true;
            if (!TextUtils.isEmpty(string)) {
                DmtToast.makeNegativeToast(settingAccountAndSafetyActivity, string).show();
            }
            if (settingAccountAndSafetyActivity.A) {
                settingAccountAndSafetyActivity.X3();
            }
            settingAccountAndSafetyActivity.F4();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((DuxTextView) aLambdaS477S0200000_4.l0).setText(((WatchLaterBottomPresenter) aLambdaS477S0200000_4.l1).getView().getResources().getString(R.string.__res_0x7f11b85d, (Integer) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Long l;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SelectTabView selectTabView = (SelectTabView) aLambdaS477S0200000_4.l1;
        Object tag = it.getTag();
        if (tag instanceof Long) {
            l = (Long) tag;
        } else {
            l = null;
        }
        selectTabView.LIZIZ(l);
        InterfaceC2236608in interfaceC2236608in = ((SelectTabView) aLambdaS477S0200000_4.l1).a;
        if (interfaceC2236608in != null) {
            interfaceC2236608in.LIZIZ((AnchorTab) aLambdaS477S0200000_4.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (obj != null && ((LiveData) aLambdaS477S0200000_4.l1).getValue() != null) {
            MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS477S0200000_4.l0;
            Object value = ((LiveData) aLambdaS477S0200000_4.l1).getValue();
            Intrinsics.checkNotNull(value);
            mediatorLiveData.setValue(new Pair(obj, value));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (obj != null && ((LiveData) aLambdaS477S0200000_4.l1).getValue() != null) {
            MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS477S0200000_4.l0;
            Object value = ((LiveData) aLambdaS477S0200000_4.l1).getValue();
            Intrinsics.checkNotNull(value);
            mediatorLiveData.setValue(new Pair(value, obj));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((Function0) aLambdaS477S0200000_4.l0).invoke();
        DmtToast.makeNeutralToast(((ChooseFavoritesFolderDialog) aLambdaS477S0200000_4.l1).getContext(), ((ChooseFavoritesFolderDialog) aLambdaS477S0200000_4.l1).getContext().getString(R.string.__res_0x7f116154)).show();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFavoritesFolder error: ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log(6, "ChooseFavoritesDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((Function0) aLambdaS477S0200000_4.l0).invoke();
        DmtToast.makeNeutralToast(((ChooseFavoritesFolderDialogV2) aLambdaS477S0200000_4.l1).getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116154)).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MultiDeviceResumeNoticePopupTask.MDRNoticeDialog) aLambdaS477S0200000_4.l1).dismiss();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((TextView) aLambdaS477S0200000_4.l0).getContext(), "//setting/player_manager");
        smartRouteBuildRoute.withParam("popup", true);
        smartRouteBuildRoute.open();
        MultiDeviceResumeNoticePopupTask.MDRNoticeDialog mDRNoticeDialog = (MultiDeviceResumeNoticePopupTask.MDRNoticeDialog) aLambdaS477S0200000_4.l1;
        C1679480thH.LJIJI(mDRNoticeDialog.fromDeviceType, mDRNoticeDialog.enterFrom, "setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ((PreviewCustomBgWidget) aLambdaS477S0200000_4.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastBg failed ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("PreviewCustomBgWidget", StringBuilderCache.release(sb));
        ((Function1) aLambdaS477S0200000_4.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((HorizontalVideoServerColouring) aLambdaS477S0200000_4.l1).LIZIZ() && (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(it)) != -16777216) {
            ((HorizontalVideoServerColouring) aLambdaS477S0200000_4.l1).LJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, (Aweme) aLambdaS477S0200000_4.l0);
            ((HorizontalVideoServerColouring) aLambdaS477S0200000_4.l1).e.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String followListShopUrl;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FollowingGroupDetailAdapter) aLambdaS477S0200000_4.l0).A) {
            FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder = (FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS477S0200000_4.l1;
            User user = followingGroupDetailHolder.i;
            if (user != null && (followListShopUrl = user.getFollowListShopUrl()) != null) {
                SmartRouter.buildRoute(followingGroupDetailHolder.itemView.getContext(), followListShopUrl).open();
            }
        } else {
            FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder2 = (FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS477S0200000_4.l1;
            User user2 = followingGroupDetailHolder2.i;
            if (user2 != null) {
                followingGroupDetailHolder2.h2(it, user2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Float f = (Float) obj;
        FeedVideoRedPacketLynxPanelAnimPresenter feedVideoRedPacketLynxPanelAnimPresenter = (FeedVideoRedPacketLynxPanelAnimPresenter) aLambdaS477S0200000_4.l1;
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        C2153308Oy c2153308Oy = (C2153308Oy) aLambdaS477S0200000_4.l0;
        feedVideoRedPacketLynxPanelAnimPresenter.getClass();
        if (Float.isNaN(fFloatValue)) {
            fFloatValue = 0.0f;
        }
        float f2 = c2153308Oy.b;
        float f3 = (1 + fFloatValue) * f2;
        OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) feedVideoRedPacketLynxPanelAnimPresenter.k.getValue();
        if (onShowHeightChangeListener != null) {
            onShowHeightChangeListener.onShowHeightChange(f3, f2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Integer num = (Integer) obj;
        FeedVideoRedPacketLynxPanelAnimPresenter feedVideoRedPacketLynxPanelAnimPresenter = (FeedVideoRedPacketLynxPanelAnimPresenter) aLambdaS477S0200000_4.l1;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        C2153308Oy c2153308Oy = (C2153308Oy) aLambdaS477S0200000_4.l0;
        feedVideoRedPacketLynxPanelAnimPresenter.getClass();
        int i = c2153308Oy.b;
        float f = iIntValue;
        OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) feedVideoRedPacketLynxPanelAnimPresenter.k.getValue();
        if (onShowHeightChangeListener != null) {
            onShowHeightChangeListener.onShowHeightChange(f, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Pair pair = (Pair) obj;
        FeedVideoRedPacketLynxPanelAnimPresenter feedVideoRedPacketLynxPanelAnimPresenter = (FeedVideoRedPacketLynxPanelAnimPresenter) aLambdaS477S0200000_4.l1;
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        InterfaceC2209508eQ interfaceC2209508eQ = (InterfaceC2209508eQ) feedVideoRedPacketLynxPanelAnimPresenter.l.getValue();
        if (interfaceC2209508eQ != null) {
            interfaceC2209508eQ.LIZIZ(fFloatValue, fFloatValue2, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((View) aLambdaS477S0200000_4.l0).setVisibility(0);
            ((UnFoldStrangerBoxLogic) ((UnFoldStrangerBoxUI) aLambdaS477S0200000_4.l1).getLogic()).mob("show");
        } else {
            ((View) aLambdaS477S0200000_4.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C1717290ugG it = (C1717290ugG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach handle msg status ");
        sb.append(it.LIZ);
        sb.append(' ');
        sb.append((BasicReadSendStatusUI) aLambdaS477S0200000_4.l1);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        BasicReadSendStatusUI basicReadSendStatusUI = (BasicReadSendStatusUI) aLambdaS477S0200000_4.l1;
        Message message = it.LIZIZ;
        if (message == null) {
            message = (Message) aLambdaS477S0200000_4.l0;
        }
        basicReadSendStatusUI.LIZJ(message, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th == null) {
            Object completed = ((Deferred) aLambdaS477S0200000_4.l1).getCompleted();
            Continuation continuation = (Continuation) aLambdaS477S0200000_4.l0;
            Result.m1866constructorimpl(completed);
            continuation.resumeWith(completed);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS477S0200000_4.l0;
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th == null) {
            Object completed = ((Deferred) aLambdaS477S0200000_4.l1).getCompleted();
            Continuation continuation = (Continuation) aLambdaS477S0200000_4.l0;
            Result.m1866constructorimpl(completed);
            continuation.resumeWith(completed);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS477S0200000_4.l0;
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Object completed;
        Throwable th = (Throwable) obj;
        if (th == null) {
            Deferred deferred = (Deferred) aLambdaS477S0200000_4.l1;
            if (deferred != null) {
                completed = deferred.getCompleted();
            } else {
                completed = null;
            }
            Continuation continuation = (Continuation) aLambdaS477S0200000_4.l0;
            Result.m1866constructorimpl(completed);
            continuation.resumeWith(completed);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS477S0200000_4.l0;
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th == null) {
            Object completed = ((Deferred) aLambdaS477S0200000_4.l1).getCompleted();
            Continuation continuation = (Continuation) aLambdaS477S0200000_4.l0;
            Result.m1866constructorimpl(completed);
            continuation.resumeWith(completed);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS477S0200000_4.l0;
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) throws JSONException {
        String str;
        if (((Boolean) obj).booleanValue()) {
            JSONObject jSONObject = (JSONObject) aLambdaS477S0200000_4.l0;
            C09C4 value = ((OLandscapeCastIconPresenter) aLambdaS477S0200000_4.l1).LLJLLL().H.getValue();
            if (value != null && value.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_fitscreen", str);
            JSONObject params = (JSONObject) aLambdaS477S0200000_4.l0;
            Intrinsics.checkNotNullParameter(params, "params");
            C23482091x.LIZ("castsdk_mobile_screen_cast_show", params);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        final InterfaceC2312308v0 interfaceC2312308v0 = (InterfaceC2312308v0) obj;
        if (interfaceC2312308v0 instanceof InterfaceC2312508v2) {
            Handler handlerLLLFF = ((C2303008tV) aLambdaS477S0200000_4.l1).LLLFF();
            final C2303008tV c2303008tV = (C2303008tV) aLambdaS477S0200000_4.l1;
            final View view = (View) aLambdaS477S0200000_4.l0;
            handlerLLLFF.postDelayed(new Runnable() { // from class: X.08v1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2303008tV c2303008tV2 = c2303008tV;
                    View view2 = view;
                    String strLIZLLL = ((InterfaceC2312508v2) interfaceC2312308v0).LIZLLL();
                    int iLIZIZ = ((InterfaceC2312508v2) interfaceC2312308v0).LIZIZ();
                    float fLJI = ((InterfaceC2312508v2) interfaceC2312308v0).LJI();
                    c2303008tV2.getClass();
                    DuxPopover.Builder builder = new DuxPopover.Builder(c2303008tV2.getQContext().activity());
                    builder.setBubbleText(strLIZLLL);
                    builder.setArrowOffset(fLJI);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                    builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    builder.setXOffset(iLIZIZ);
                    DuxPopover duxPopoverBuild = builder.build();
                    c2303008tV2.u = duxPopoverBuild;
                    if (duxPopoverBuild != null) {
                        duxPopoverBuild.show(view2, 80, false);
                    }
                }
            }, 300L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (!((Boolean) obj).booleanValue() && C2313008v7.LIZIZ) {
            C2313008v7.LIZIZ = false;
            List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
            C2328208xZ.LIZ(4, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C09CE.LJJ(((LandscapeFeedItem) aLambdaS477S0200000_4.l0).getAweme(), ((LandscapeFeedItem) aLambdaS477S0200000_4.l0).isFirst(), ((C2265108nO) aLambdaS477S0200000_4.l1).LLJZ().g1, "lock", ((C2265108nO) aLambdaS477S0200000_4.l1).LLJLILLLLZIIL());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        DuxSwitch switchTail;
        if (((Boolean) obj).booleanValue()) {
            ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapePiPPresenter) aLambdaS477S0200000_4.l1).b = ((IPadPIPService) aLambdaS477S0200000_4.l0).LIZ();
            MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapePiPPresenter) aLambdaS477S0200000_4.l1).getQuery().viewNullable();
            if (morePanelCommonItemView != null && (switchTail = morePanelCommonItemView.getSwitchTail()) != null) {
                switchTail.setChecked(((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapePiPPresenter) aLambdaS477S0200000_4.l1).b);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Boolean bool = (Boolean) obj;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) aLambdaS477S0200000_4.l0;
        Intrinsics.checkNotNull(bool);
        smartRefreshLayout.LJJI(bool.booleanValue());
        C616740O0v c616740O0v = ((LoadMoreFooterPresenter) aLambdaS477S0200000_4.l1).g;
        if (c616740O0v != null) {
            c616740O0v.setEmpty(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int currentItem;
        ViewPager2 viewPager2;
        RecyclerView recyclerView = (RecyclerView) ((Ref.ObjectRef) aLambdaS477S0200000_4.l0).element;
        if (recyclerView != null) {
            QViewPager2 qViewPager2 = ((OLandscapePagerPresenter) aLambdaS477S0200000_4.l1).h;
            if (qViewPager2 != null && (viewPager2 = qViewPager2.getViewPager2()) != null) {
                currentItem = viewPager2.getCurrentItem();
            } else {
                currentItem = 0;
            }
            recyclerView.scrollToPosition(currentItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2340008zT) aLambdaS477S0200000_4.l1).getQuery().gone();
        } else {
            C2340008zT c2340008zT = (C2340008zT) aLambdaS477S0200000_4.l1;
            if (!c2340008zT.u) {
                c2340008zT.getQuery().visibility(LandscapeDanmakuModuleKt.LIZ((QModel) aLambdaS477S0200000_4.l0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE)) {
            ((TipsPresenter) aLambdaS477S0200000_4.l1).u = Integer.MIN_VALUE;
            Pair pair = (Pair) ((Queue) aLambdaS477S0200000_4.l0).poll();
            if (pair != null) {
                TipsPresenter.LLLILZ((TipsPresenter) aLambdaS477S0200000_4.l1, (CharSequence) pair.getFirst(), ((Number) pair.getSecond()).intValue(), false, null, 0, false, 60);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Float value;
        if (!((Boolean) obj).booleanValue() && (value = ((LandscapeChapterEntranceControlPresenter) aLambdaS477S0200000_4.l1).LLJZIJLIL().d.getValue()) != null) {
            ((Function1) aLambdaS477S0200000_4.l0).invoke(Long.valueOf((long) value.floatValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C2337008yz c2337008yz = (C2337008yz) obj;
        if (Intrinsics.areEqual(C2145808Mb.LIZ((Fragment) aLambdaS477S0200000_4.l0).Zk1().getValue(), Boolean.TRUE)) {
            LongVideoCleanModeSeekBarPresenter longVideoCleanModeSeekBarPresenter = (LongVideoCleanModeSeekBarPresenter) aLambdaS477S0200000_4.l1;
            if (longVideoCleanModeSeekBarPresenter.videoItemParams.isFeedLongVideoCardInLandscape) {
                Intrinsics.checkNotNull(c2337008yz);
                longVideoCleanModeSeekBarPresenter.V(c2337008yz, LongVideoFeedLandscapeSeekBarModule.class);
            } else {
                Intrinsics.checkNotNull(c2337008yz);
                longVideoCleanModeSeekBarPresenter.V(c2337008yz, LongVideoFeedVerticalSeekBarModule.class);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int i;
        PageState pageState = (PageState) obj;
        if (pageState != null && ((i = C09I0.LIZ[pageState.ordinal()]) == 1 || i == 2 || i == 3)) {
            ((TheaterDynamicPageListLoadPresenter) aLambdaS477S0200000_4.l1).LLJL().setData(((TheaterDynamicPageListLoadPresenter) aLambdaS477S0200000_4.l1).LLJJL().f11161m);
        }
        if (pageState != PageState.Refresh) {
            ((DoubleBallSwipeRefreshLayout) aLambdaS477S0200000_4.l0).setRefreshing(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre-create error ");
        sb.append(((CubeConfig) aLambdaS477S0200000_4.l0).getScene());
        ALog.e("Cube", StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS477S0200000_4.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int i;
        PageState pageState = (PageState) obj;
        if (pageState != null && ((i = C09I1.LIZ[pageState.ordinal()]) == 1 || i == 2 || i == 3)) {
            ((TheaterPageListLoadPresenter) aLambdaS477S0200000_4.l1).LLJL().setData(((TheaterPageListLoadPresenter) aLambdaS477S0200000_4.l1).LLJJL().f11160m);
        }
        if (pageState != PageState.Refresh) {
            ((DoubleBallSwipeRefreshLayout) aLambdaS477S0200000_4.l0).setRefreshing(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String imprId;
        RecommendResp it = (RecommendResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS477S0200000_4.l0).invoke(Boolean.TRUE, Boolean.valueOf(it.getHasMore()));
        CinemaMainDataViewModel cinemaMainDataViewModel = (CinemaMainDataViewModel) aLambdaS477S0200000_4.l1;
        int i = it.status_code;
        String str = it.message;
        LogPbBean logPB = it.getLogPB();
        if (logPB != null) {
            imprId = logPB.getImprId();
        } else {
            imprId = null;
        }
        cinemaMainDataViewModel.il1(i, "load_more_highlight", str, imprId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS477S0200000_4.l0;
        Boolean bool = Boolean.FALSE;
        function2.invoke(bool, bool);
        ((CinemaMainDataViewModel) aLambdaS477S0200000_4.l1).il1(-1, "load_more_highlight", it.getMessage(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        IFeedViewHolder currentViewHolder = ((FeedStoryComponent) aLambdaS477S0200000_4.l1).getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.onProgressBarStateChanged(false);
        }
        if (((FeedStoryComponent) aLambdaS477S0200000_4.l1).getContext() != null) {
            DmtToast.makeNeutralToast(((FeedStoryComponent) aLambdaS477S0200000_4.l1).getContext(), R.string.__res_0x7f11540b).show();
        }
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" loadStory  awemeId: ");
        sb.append(((Aweme) aLambdaS477S0200000_4.l0).getAid());
        interfaceC1658660t9hLJIJJLI.log("FeedStoryComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C2124608Dx c2124608Dx = (C2124608Dx) obj;
        Aweme awemeLIZ = c2124608Dx.LIZ();
        String str = "";
        if (awemeLIZ != null) {
            PaymentDataRefreshAbility paymentDataRefreshAbility = (PaymentDataRefreshAbility) aLambdaS477S0200000_4.l1;
            Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
            paymentDataRefreshAbility.LJIIIZ(awemeLIZ);
            LruCache<String, Aweme> lruCache = paymentDataRefreshAbility.LJI;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            lruCache.put(aid, awemeLIZ);
        }
        Aweme awemeLIZ2 = c2124608Dx.LIZ();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("error_code", String.valueOf(c2124608Dx.LIZIZ()));
        String strLIZJ = c2124608Dx.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        pairArr[1] = TuplesKt.to("error_msg", str);
        C1695430u70.LJI(awemeLIZ2, "payment_pre_request_paid_data_success", ((PaymentDataRefreshAbility) aLambdaS477S0200000_4.l1).LJII, null, MapsKt__MapsKt.mutableMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Disposable disposableSubscribe;
        Observable<C2124608Dx> observableSubscribeOn;
        PaymentDataRefreshAbility paymentDataRefreshAbility = (PaymentDataRefreshAbility) aLambdaS477S0200000_4.l1;
        Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
        paymentDataRefreshAbility.getClass();
        PaymentApi.LIZ.getClass();
        PaymentApi paymentApiLIZ = C2318408vz.LIZ();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        Observable<C2124608Dx> observableObserveOn = paymentApiLIZ.queryPaymentAwemeData(aid, 0).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(paymentDataRefreshAbility, aweme, 100), 32), new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(aweme, paymentDataRefreshAbility, 101), 32));
        } else {
            disposableSubscribe = null;
        }
        paymentDataRefreshAbility.LIZLLL = disposableSubscribe;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        List<C382960Et9> listLJJLIIIJLJLI;
        C382960Et9 c382960Et9;
        Set<String> setLIZIZ;
        RelationList relationList = (RelationList) obj;
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS477S0200000_4.l0;
        List list = (List) aLambdaS477S0200000_4.l1;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            IMUser iMUser = (IMUser) obj2;
            if (relationList == null || (listLJJLIIIJLJLI = relationList.LJJLIIIJLJLI()) == null || (c382960Et9 = listLJJLIIIJLJLI.get(0)) == null || (setLIZIZ = c382960Et9.LIZIZ()) == null || !CollectionsKt___CollectionsKt.contains(setLIZIZ, iMUser.getUid())) {
                arrayList.add(obj2);
            }
        }
        Result.m1866constructorimpl(arrayList);
        cancellableContinuation.resumeWith(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Integer numValueOf;
        TeenRecommendAlbumModel teenRecommendAlbumModel = (TeenRecommendAlbumModel) obj;
        if (teenRecommendAlbumModel != null && (numValueOf = Integer.valueOf(teenRecommendAlbumModel.status_code)) != null && numValueOf.intValue() == 0) {
            List<TeenAlbumInfo> albums = teenRecommendAlbumModel.getAlbums();
            if (albums.isEmpty()) {
                ((TeenAlbumTailFragmentVM) aLambdaS477S0200000_4.l1).a.setValue(albums);
                ((TeenAlbumTailFragmentVM) aLambdaS477S0200000_4.l1).b.setValue(-1);
            } else {
                ((TeenAlbumTailFragmentVM) aLambdaS477S0200000_4.l1).a.setValue(albums);
                ((TeenAlbumTailFragmentVM) aLambdaS477S0200000_4.l1).b.setValue(0);
            }
            Function0 function0 = (Function0) aLambdaS477S0200000_4.l0;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            ((TeenAlbumTailFragmentVM) aLambdaS477S0200000_4.l1).b.setValue(-2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aid;
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        C1309020k3l data = ((TeenClickMoreFragment) aLambdaS477S0200000_4.l0).getData();
        String authorUid = null;
        trackModel.LIZJ(data.LIZLLL, "enter_from", false, "default");
        Aweme aweme = data.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        trackModel.LIZJ(aid, "group_id", false, "default");
        Aweme aweme2 = data.LIZIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        trackModel.LIZJ(authorUid, "author_id", false, "default");
        trackModel.LIZJ(data.LJ, "enter_method", false, "default");
        trackModel.LIZJ(Integer.valueOf(TeenQuickExtKt.LJFF((C2273308oi) aLambdaS477S0200000_4.l1)), "is_landscape_status", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        MutableLiveData<C2227008hF> mutableLiveData;
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!ModelExtKt.LJII((User) aLambdaS477S0200000_4.l0) && !ModelExtKt.LJIIIZ((User) aLambdaS477S0200000_4.l0)) {
            Context context = ((TeenProfileAuthorHeadView) aLambdaS477S0200000_4.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2227108hG c2227108hG = ((TeenProfileAuthorHeadView) aLambdaS477S0200000_4.l1).b;
            if (c2227108hG != null && (mutableLiveData2 = c2227108hG.b) != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            ProfileSubscribeAndBlockHelper.LIZ(context, "follow_card_button", value, (User) aLambdaS477S0200000_4.l0, "teen_other_follow_button", null);
        } else {
            C2227108hG c2227108hG2 = ((TeenProfileAuthorHeadView) aLambdaS477S0200000_4.l1).b;
            if (c2227108hG2 != null && (mutableLiveData = c2227108hG2.e) != null) {
                mutableLiveData.setValue(new C2227008hF("follow_card_button"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        MutableLiveData<C2227008hF> mutableLiveData;
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!ModelExtKt.LJII((User) aLambdaS477S0200000_4.l0) && !ModelExtKt.LJIIIZ((User) aLambdaS477S0200000_4.l0)) {
            Context context = ((TeenProfileAuthorTitleBar) aLambdaS477S0200000_4.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2227108hG c2227108hG = ((TeenProfileAuthorTitleBar) aLambdaS477S0200000_4.l1).g;
            if (c2227108hG != null && (mutableLiveData2 = c2227108hG.b) != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            ProfileSubscribeAndBlockHelper.LIZ(context, "follow_small_card_button", value, (User) aLambdaS477S0200000_4.l0, "teen_other_follow_button", null);
        } else {
            C2227108hG c2227108hG2 = ((TeenProfileAuthorTitleBar) aLambdaS477S0200000_4.l1).g;
            if (c2227108hG2 != null && (mutableLiveData = c2227108hG2.e) != null) {
                mutableLiveData.setValue(new C2227008hF("follow_small_card_button"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        MutableLiveData mutableLiveDataXf;
        Integer num = (Integer) obj;
        InterfaceC762920TpX quickSaveApi = ((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getQuickSaveApi();
        if (quickSaveApi != null && (mutableLiveDataXf = quickSaveApi.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
            TextView textView = (TextView) aLambdaS477S0200000_4.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getString(R.string.__res_0x7f112a3a));
            sb.append(num);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        MutableLiveData mutableLiveDataXf;
        Integer num = (Integer) obj;
        InterfaceC762920TpX quickSaveApi = ((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getQuickSaveApi();
        if (quickSaveApi != null && (mutableLiveDataXf = quickSaveApi.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
            TextView textView = (TextView) aLambdaS477S0200000_4.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getString(R.string.__res_0x7f112a3a));
            sb.append(num);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        MutableLiveData mutableLiveDataXf;
        Integer num = (Integer) obj;
        InterfaceC762920TpX quickSaveApi = ((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getQuickSaveApi();
        if (quickSaveApi != null && (mutableLiveDataXf = quickSaveApi.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
            TextView textView = (TextView) aLambdaS477S0200000_4.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((NewSharePanelDialog) aLambdaS477S0200000_4.l1).getString(R.string.__res_0x7f112a3a));
            sb.append(num);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.getFirst()).booleanValue() && !((Boolean) it.getSecond()).booleanValue()) {
            ShopCachalotViewModule shopCachalotViewModule = (ShopCachalotViewModule) aLambdaS477S0200000_4.l1;
            View view = (View) aLambdaS477S0200000_4.l0;
            Intrinsics.checkNotNull(view);
            shopCachalotViewModule.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(0, 0, DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(139));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String eventType;
        FragmentActivity fragmentActivity;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        boolean z = !zBooleanValue;
        FeedParam feedParamLJJ = ((VideoItemParams) aLambdaS477S0200000_4.l1).LJJ();
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        Context context = ((View) aLambdaS477S0200000_4.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        iInterceptVideoPlayLIZJ.LIZIZ(z, eventType, "BookFeedAnchorImpl", fragmentActivity, !C21629519e6.LJJJIL(((VideoItemParams) aLambdaS477S0200000_4.l1).getAweme()), false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        PlaybackMode playbackMode = (PlaybackMode) ((ArrayList) ((LPPBgPlaySettingsModule) aLambdaS477S0200000_4.l1).n).get(((Number) obj).intValue());
        BgPlaybackModeHelper.LJ(playbackMode);
        LongPressPanelCommonItemView longPressPanelCommonItemView = ((LPPBgPlaySettingsModule) aLambdaS477S0200000_4.l1).l;
        if (longPressPanelCommonItemView != null && longPressPanelCommonItemView.getVisibility() == 0) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS477S0200000_4.l0, ((Context) aLambdaS477S0200000_4.l0).getString(playbackMode.getToastResId()), null, null, 0, true, new DuxToastCenterLocation(0, 0), false, 140, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        boolean zBooleanValue;
        List<Long> user_id;
        ShowUserData showUserData = (ShowUserData) CollectionsKt___CollectionsKt.firstOrNull((List) ((ReadOnceShow) obj).getShow_users());
        Boolean boolValueOf = null;
        Long lValueOf = null;
        boolValueOf = null;
        if (showUserData != null && (user_id = showUserData.getUser_id()) != null) {
            String uid = C0FQE.LIZIZ().getUid();
            if (uid != null) {
                lValueOf = Long.valueOf(Long.parseLong(uid));
            }
            boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(user_id, lValueOf));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLocalUserRead ");
        sb.append(boolValueOf);
        sb.append(" when net");
        IMLog.i(StringBuilderCache.release(sb));
        Lazy lazy = IMOnceViewMsgHelper.LIZ;
        Message message = (Message) aLambdaS477S0200000_4.l1;
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IMOnceViewMsgHelper.LJIIIIZZ(message, zBooleanValue);
        Function1 function1 = (Function1) aLambdaS477S0200000_4.l0;
        if (function1 != null) {
            function1.invoke(boolValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aiDoubleAscriptionSecUid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getAiFormatData() != null) {
            ((Function1) aLambdaS477S0200000_4.l1).invoke(iMUser);
        } else {
            C0FF8 c0ff8 = new C0FF8();
            IMUser iMUser2 = (IMUser) aLambdaS477S0200000_4.l0;
            if (iMUser2 == null || (aiDoubleAscriptionSecUid = iMUser2.getAiDoubleAscriptionSecUid()) == null) {
                aiDoubleAscriptionSecUid = "";
            }
            c0ff8.LIZ.LIZIZ = aiDoubleAscriptionSecUid;
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "UserUtil-getInjectIMUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS888S0100000_4((Function1) aLambdaS477S0200000_4.l1, 296));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        List<Aweme> items;
        Aweme aweme;
        Aweme aweme2;
        AlbumInfoStruct albumInfoStruct;
        FeedItemListV2 feedItemListV2 = (FeedItemListV2) obj;
        List<Aweme> items2 = feedItemListV2.getItems();
        boolean z = false;
        if (items2 != null && !items2.isEmpty() && (items = feedItemListV2.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && aweme.getAid() != null) {
            List<Aweme> items3 = feedItemListV2.getItems();
            if (items3 != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items3)) != null) {
                OLandscapeCastIconPresenter.LongVideoCastPlayerListener longVideoCastPlayerListener = (OLandscapeCastIconPresenter.LongVideoCastPlayerListener) aLambdaS477S0200000_4.l1;
                C2311308uq c2311308uq = (C2311308uq) aLambdaS477S0200000_4.l0;
                Video video = aweme2.getVideo();
                if (video != null) {
                    LVideoBriefStruct lVideoBriefStruct = aweme2.lvideoBrief;
                    if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                        z = albumInfoStruct.isDrm;
                    }
                    video.setEnableIntertrustDrm(z);
                }
                longVideoCastPlayerListener.getClass();
                LandscapeFeedItem landscapeFeedItem = new LandscapeFeedItem();
                landscapeFeedItem.setAweme(aweme2);
                landscapeFeedItem.setAutoPlay(c2311308uq.LIZJ);
                OLandscapeCastIconPresenter.this.LLJZIJLIL().w.setValue(landscapeFeedItem);
                C092P.LIZIZ(aweme2, C1695730u7U.LJIJJLI(aweme2));
            }
        } else {
            ALog.e("EpisodeSwitchPresenter", String.valueOf(feedItemListV2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C09DR player;
        if (((Boolean) ((Pair) obj).getSecond()).booleanValue()) {
            InterfaceC1684230tow interfaceC1684230tow = ((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.pause();
            }
            ((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLJ();
            if (((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLIL().isRunning()) {
                ((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLIL().cancel();
                ((View) aLambdaS477S0200000_4.l0).setRotation(0.0f);
            }
            ((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLIL().start();
        } else {
            if (((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLIL().isRunning()) {
                ((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1).LLLIL().cancel();
                ((View) aLambdaS477S0200000_4.l0).setRotation(0.0f);
            }
            OLandscapePlayPausePresenter.LLLJIL((OLandscapePlayPausePresenter) aLambdaS477S0200000_4.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((LandscapeFitScreenMobPresenter) aLambdaS477S0200000_4.l1).V().Bl1()) {
            C09C4 value = ((LandscapeFitScreenMobPresenter) aLambdaS477S0200000_4.l1).U().H.getValue();
            if (value != null && value.LIZ) {
                ((Ref.BooleanRef) aLambdaS477S0200000_4.l0).element = true;
                ((LandscapeFitScreenMobPresenter) aLambdaS477S0200000_4.l1).U().H.setValue(new C09C4(false, true, false, false, "gesture"));
            }
        } else {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS477S0200000_4.l0;
            if (booleanRef.element) {
                booleanRef.element = false;
                ((LandscapeFitScreenMobPresenter) aLambdaS477S0200000_4.l1).U().H.setValue(new C09C4(true, true, false, false, "gesture"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        if (((Number) pair.getFirst()).intValue() >= 0) {
            DuxTextView duxTextView = ((C2315208vT) aLambdaS477S0200000_4.l1).v;
            if (duxTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("章节");
                sb.append(((Number) pair.getFirst()).intValue() + 1);
                sb.append((char) 65306);
                ChapterInfo chapterInfo = (ChapterInfo) pair.getSecond();
                if (chapterInfo != null) {
                    str = chapterInfo.desc;
                } else {
                    str = null;
                }
                sb.append(str);
                duxTextView.setText(StringBuilderCache.release(sb));
            }
        } else {
            DuxTextView duxTextView2 = ((C2315208vT) aLambdaS477S0200000_4.l1).v;
            if (duxTextView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("章节 共");
                sb2.append(((List) aLambdaS477S0200000_4.l0).size());
                sb2.append((char) 27573);
                duxTextView2.setText(StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Boolean bool = (Boolean) obj;
        if (((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).b) {
            if (bool.booleanValue()) {
                List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
                C2328208xZ.LIZ(-1, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
            } else {
                List<InterfaceC2327708xU> list2 = C2328208xZ.LIZ;
                C2328208xZ.LIZ(-2, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                if (((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).LLJZIJLIL().o3.getValue() != null) {
                    ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).LLLILZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Integer num = (Integer) obj;
        if (((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).b && num != null) {
            if (num.intValue() == 0) {
                List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
                C2328208xZ.LIZ(0, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
            } else if (num != null) {
                if (num.intValue() == 20) {
                    List<InterfaceC2327708xU> list2 = C2328208xZ.LIZ;
                    C2328208xZ.LIZ(0, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                    C2328208xZ.LIZ(1, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                } else if (num.intValue() == 30) {
                    List<InterfaceC2327708xU> list3 = C2328208xZ.LIZ;
                    C2328208xZ.LIZ(0, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                    C2328208xZ.LIZ(1, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                    C2328208xZ.LIZ(2, (QModel) aLambdaS477S0200000_4.l0, ((LandscapeGuidePresenter) aLambdaS477S0200000_4.l1).A);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        boolean z = false;
        if (((Boolean) obj).booleanValue()) {
            ((MorePanelPresenter) aLambdaS477S0200000_4.l1).getQuery().find(R.id._2sr_res_0x7f0abaff).gone();
            PanelSwitch panelSwitch = (PanelSwitch) aLambdaS477S0200000_4.l0;
            if (((MorePanelPresenter) aLambdaS477S0200000_4.l1).b.LIZIZ == 1) {
                z = true;
            }
            panelSwitch.setChecked(z);
            ((PanelSwitch) aLambdaS477S0200000_4.l0).setEnabled(true);
        } else {
            ((MorePanelPresenter) aLambdaS477S0200000_4.l1).getQuery().find(R.id._2sr_res_0x7f0abaff).visible();
            ((PanelSwitch) aLambdaS477S0200000_4.l0).setChecked(false);
            ((PanelSwitch) aLambdaS477S0200000_4.l0).setEnabled(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        final com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode = (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode) obj;
        final PlaybackModePresenter playbackModePresenter = (PlaybackModePresenter) aLambdaS477S0200000_4.l1;
        ConstraintLayout constraintLayout = (ConstraintLayout) aLambdaS477S0200000_4.l0;
        Intrinsics.checkNotNull(playbackMode);
        playbackModePresenter.getClass();
        if (constraintLayout != null) {
            TransitionManager.LIZ(constraintLayout);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.clear(R.id.xp_, 1);
            constraintSet.clear(R.id.xp_, 2);
            constraintSet.connect(R.id.xp_, 1, playbackMode.getId(), 1);
            constraintSet.connect(R.id.xp_, 2, playbackMode.getId(), 2);
            if (playbackModePresenter.c) {
                playbackModePresenter.c = false;
            } else {
                AutoTransition autoTransition = new AutoTransition();
                autoTransition.setDuration(200L);
                autoTransition.addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: X.099u
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(androidx.transition.Transition transition) {
                        TextView textView;
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode[] playbackModeArrValues = com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode.values();
                        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode2 = playbackMode;
                        PlaybackModePresenter playbackModePresenter2 = playbackModePresenter;
                        for (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode3 : playbackModeArrValues) {
                            if (playbackMode3.getId() == playbackMode2.getId() && (textView = (TextView) playbackModePresenter2.getQuery().find(playbackMode3.getId()).viewNullable()) != null) {
                                textView.setSelected(true);
                            }
                        }
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionStart(androidx.transition.Transition transition) {
                        TextView textView;
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode[] playbackModeArrValues = com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode.values();
                        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode2 = playbackMode;
                        PlaybackModePresenter playbackModePresenter2 = playbackModePresenter;
                        for (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode3 : playbackModeArrValues) {
                            if (playbackMode3.getId() != playbackMode2.getId() && (textView = (TextView) playbackModePresenter2.getQuery().find(playbackMode3.getId()).viewNullable()) != null) {
                                textView.setSelected(false);
                            }
                        }
                    }
                });
                TransitionManager.beginDelayedTransition(constraintLayout, autoTransition);
            }
            constraintSet.applyTo(constraintLayout);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        PlaybackMode playbackMode = (PlaybackMode) ((ArrayList) ((LandscapeBgPlayPresenter) aLambdaS477S0200000_4.l1).e).get(((Number) obj).intValue());
        BgPlaybackModeHelper.LJ(playbackMode);
        if (KeepBgPlayServiceImpl.LJFF().LIZJ()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = ((FrameLayout) aLambdaS477S0200000_4.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C817760Vvn.LJFF(playbackMode.getToastResId()), null, null, 0, true, null, false, 204, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Ref.IntRef intRef = new Ref.IntRef();
        int fullBackgroundRes = ((C0DOR) aLambdaS477S0200000_4.l1).getFullBackgroundRes(-1.0f);
        intRef.element = fullBackgroundRes;
        ImageView imageView = (ImageView) aLambdaS477S0200000_4.l0;
        if (imageView != null) {
            imageView.setBackgroundResource(fullBackgroundRes);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if (bitmap != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnchorInflowPageFragment$initBackground$1$2$1((ImageView) aLambdaS477S0200000_4.l0, bitmap, intRef, (C0DOR) aLambdaS477S0200000_4.l1, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String str;
        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode value;
        QArchLiveData<com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode> qArchLiveData;
        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode = (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode) ((ArrayList) ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter) aLambdaS477S0200000_4.l1).c).get(((Number) obj).intValue());
        LandscapeActivityVM landscapeActivityVMU = ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter) aLambdaS477S0200000_4.l1).U();
        if (landscapeActivityVMU != null) {
            str = landscapeActivityVMU.g1;
        } else {
            str = null;
        }
        com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter playbackModePresenter = (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter) aLambdaS477S0200000_4.l1;
        LandscapeFeedItem landscapeFeedItem = playbackModePresenter.a;
        LandscapeActivityVM landscapeActivityVMU2 = playbackModePresenter.U();
        if (landscapeActivityVMU2 == null || (qArchLiveData = landscapeActivityVMU2.N) == null || (value = qArchLiveData.getValue()) == null) {
            value = com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode.AUTO_NEXT;
        }
        MobDSLKt.LIZ("landscape_play_mode_click", new ALambdaS38S1300000_4(str, landscapeFeedItem, value, playbackMode, 2));
        LandscapeActivityVM landscapeActivityVMU3 = ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter) aLambdaS477S0200000_4.l1).U();
        if (landscapeActivityVMU3 != null) {
            landscapeActivityVMU3.Pl1(playbackMode);
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context context = ((FrameLayout) aLambdaS477S0200000_4.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C817760Vvn.LJFF(playbackMode.getToastResId()), null, null, 0, true, null, false, 204, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aid;
        Aweme aweme;
        ICastService companion = ICastService.LIZ.getInstance();
        LandscapeFeedItem landscapeFeedItem = ((C2340008zT) aLambdaS477S0200000_4.l1).l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid)) {
            ((C2340008zT) aLambdaS477S0200000_4.l1).getQuery().gone();
        } else {
            C2340008zT c2340008zT = (C2340008zT) aLambdaS477S0200000_4.l1;
            if (!c2340008zT.u) {
                c2340008zT.getQuery().visibility(LandscapeDanmakuModuleKt.LIZ((QModel) aLambdaS477S0200000_4.l0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        Activity activity = (Activity) obj;
        boolean zAreEqual = Intrinsics.areEqual("com.ss.android.ugc.aweme.splash.MainRedirectActivity", activity.getClass().getName());
        if (Intrinsics.areEqual(((LandscapeKeepBgPlayPresenter) aLambdaS477S0200000_4.l1).LLJZ().v4.getValue(), Boolean.TRUE) && !zAreEqual && ((Fragment) aLambdaS477S0200000_4.l0).getActivity() != activity) {
            C09DT c09dt = (C09DT) ((LandscapeKeepBgPlayPresenter) aLambdaS477S0200000_4.l1).getQContext().vmOfManager(C09DT.class);
            if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
            ((LandscapeKeepBgPlayPresenter) aLambdaS477S0200000_4.l1).LLJZ().v4.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        if (((Number) pair.getFirst()).intValue() >= 0) {
            DuxTextView duxTextView = ((LandscapeChapterEntranceControlPresenter) aLambdaS477S0200000_4.l1).u;
            if (duxTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("·  章节");
                sb.append(((Number) pair.getFirst()).intValue() + 1);
                sb.append((char) 65306);
                ChapterInfo chapterInfo = (ChapterInfo) pair.getSecond();
                if (chapterInfo != null) {
                    str = chapterInfo.desc;
                } else {
                    str = null;
                }
                sb.append(str);
                duxTextView.setText(StringBuilderCache.release(sb));
            }
        } else {
            DuxTextView duxTextView2 = ((LandscapeChapterEntranceControlPresenter) aLambdaS477S0200000_4.l1).u;
            if (duxTextView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("·  章节 共");
                sb2.append(((List) ((Ref.ObjectRef) aLambdaS477S0200000_4.l0).element).size());
                sb2.append((char) 27573);
                duxTextView2.setText(StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        AlbumInfoStruct albumInfoStructLJJLIIIJLJLI;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<AlbumInfoStruct> albumList;
        List<EpisodeInfoStructNew> episodeList;
        List<EpisodeInfoStructNew> episodeList2;
        Object next;
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew2;
        MetaInfo metaInfo = (MetaInfo) obj;
        AnonymousClass0944 anonymousClass0944 = new AnonymousClass0944();
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aLambdaS477S0200000_4.l0;
        LVideoBriefStruct lVideoBriefStruct2 = new LVideoBriefStruct();
        AnonymousClass0946 lbmemberInfo = null;
        if (metaInfo != null) {
            albumInfoStructLJJLIIIJLJLI = metaInfo.LJJLIIIJLJLI();
        } else {
            albumInfoStructLJJLIIIJLJLI = null;
        }
        lVideoBriefStruct2.albumInfo = albumInfoStructLJJLIIIJLJLI;
        if (metaInfo != null && (episodeList2 = metaInfo.getEpisodeList()) != null) {
            Iterator<T> it = episodeList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String str2 = ((EpisodeInfoStructNew) next).episodeId;
                    Aweme aweme = landscapeFeedItem.getAweme();
                    if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null) {
                        str = episodeInfoStructNew2.episodeId;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str2, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            episodeInfoStructNew = (EpisodeInfoStructNew) next;
        } else {
            episodeInfoStructNew = null;
        }
        lVideoBriefStruct2.episodeInfo = episodeInfoStructNew;
        anonymousClass0944.a = lVideoBriefStruct2;
        if (metaInfo != null) {
            albumList = metaInfo.getAlbumList();
        } else {
            albumList = null;
        }
        anonymousClass0944.c = albumList;
        if (metaInfo != null) {
            episodeList = metaInfo.getEpisodeList();
        } else {
            episodeList = null;
        }
        anonymousClass0944.b = episodeList;
        if (metaInfo != null) {
            lbmemberInfo = metaInfo.getLbmemberInfo();
        }
        anonymousClass0944.e = lbmemberInfo;
        ((Function1) aLambdaS477S0200000_4.l1).invoke(anonymousClass0944);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        C2337008yz c2337008yz = (C2337008yz) obj;
        if (!((AbsLVFeedPresenter) aLambdaS477S0200000_4.l1).videoItemParams.isFeedLongVideoCardInLandscape && Intrinsics.areEqual(C2145808Mb.LIZ((Fragment) aLambdaS477S0200000_4.l0).Zk1().getValue(), Boolean.FALSE)) {
            if (c2337008yz.LIZ == OSeekbarTrackEvent.START_TOUCH) {
                ViewExtensionsKt.makeGone(((AbsLVFeedPresenter) aLambdaS477S0200000_4.l1).getView());
            } else {
                ViewExtensionsKt.LJIIIIZZ(((AbsLVFeedPresenter) aLambdaS477S0200000_4.l1).getView());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String string;
        if (((PageState) obj) == PageState.Success) {
            Bundle arguments = ((TheaterGuideDynamicPresenter) aLambdaS477S0200000_4.l1).getFragment().getArguments();
            if (arguments != null) {
                string = arguments.getString("show_guidance", "");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                LifecycleOwnerKt.getLifecycleScope(((TheaterGuideDynamicPresenter) aLambdaS477S0200000_4.l1).getFragment()).launchWhenResumed(new TheaterGuideDynamicPresenter$onBind$2$1((C09HY) aLambdaS477S0200000_4.l0, (TheaterGuideDynamicPresenter) aLambdaS477S0200000_4.l1, null));
            } else {
                ((C09LB) ((TheaterGuideDynamicPresenter) aLambdaS477S0200000_4.l1).a.getValue()).e.postValue(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        LoadState loadState;
        BlockListResp result = (BlockListResp) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        LVTheaterPageRepository lVTheaterPageRepository = (LVTheaterPageRepository) aLambdaS477S0200000_4.l1;
        BuildersKt__Builders_commonKt.launch$default(lVTheaterPageRepository.LIZ, null, null, new LVTheaterPageRepository$refresh$1$1(lVTheaterPageRepository, result, null), 3, null);
        Function0 function0 = (Function0) aLambdaS477S0200000_4.l0;
        if (function0 != null) {
            function0.invoke();
        }
        LVTheaterPageRepository lVTheaterPageRepository2 = (LVTheaterPageRepository) aLambdaS477S0200000_4.l1;
        if (lVTheaterPageRepository2.LJIILJJIL == PageEntityType.Page) {
            MutableStateFlow<LoadState> mutableStateFlow = lVTheaterPageRepository2.LJIIIIZZ;
            if (result.getHasMore()) {
                loadState = LoadState.Normal;
            } else {
                loadState = LoadState.Empty;
            }
            mutableStateFlow.setValue(loadState);
        }
        LVTheaterPageRepository lVTheaterPageRepository3 = (LVTheaterPageRepository) aLambdaS477S0200000_4.l1;
        if (lVTheaterPageRepository3.LJIILL != 1 && lVTheaterPageRepository3.LJIILJJIL == PageEntityType.Channel && result.getHasMore()) {
            ((LVTheaterPageRepository) aLambdaS477S0200000_4.l1).LJIIIIZZ.setValue(LoadState.Normal);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS477S0200000_4.l1, R.id.c3__res_0x7f0a1845);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c5a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                AnonymousClass0976.LIZ(aweme, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c58));
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS477S0200000_4.l1, R.id.c3__res_0x7f0a1845);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        long jCurrentTimeMillis;
        Pair pair = (Pair) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pair: ");
        sb.append(((Number) pair.getFirst()).longValue());
        sb.append(", ");
        sb.append((String) pair.getSecond());
        C1G59.LIZLLL(c1776250wDM, "ImageTemplateRecommend", StringBuilderCache.release(sb));
        String str = (String) pair.getSecond();
        if (str != null && str.length() != 0) {
            InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent = (InfiniImageTemplateRecommendComponent) aLambdaS477S0200000_4.l1;
            Long l = (Long) aLambdaS477S0200000_4.l0;
            infiniImageTemplateRecommendComponent.c.postValue(new ImageTemplateRecommendData(true, str, null, 4, null));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - ((Number) pair.getFirst()).longValue();
            if (l != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            } else {
                jCurrentTimeMillis = 0;
            }
            InfiniImageTemplateRecommendMonitor.LIZIZ(true, str, Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis), null, null, 48);
        } else {
            ((InfiniImageTemplateRecommendComponent) aLambdaS477S0200000_4.l1).c.postValue(new ImageTemplateRecommendData(false, "bj_recommend", null, 4, null));
            InfiniImageTemplateRecommendMonitor.LIZIZ(false, null, null, null, -10003, "scan failed, result tab is empty", 14);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        try {
            HashMap map = new HashMap();
            map.put("config_json", ((JSONObject) aLambdaS477S0200000_4.l1).optString("config_json"));
            JSONObject jSONObject = new JSONObject(((JsbNetworkApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(JsbNetworkApi.class)).doPost(-1, "/aweme/v1/open/jsb/list/", new LinkedHashMap(), map, null, null, true).execute().body());
            if (Api.LJI(jSONObject) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("jsb_list")) != null) {
                Function3 function3 = (Function3) aLambdaS477S0200000_4.l0;
                HashMap map2 = new HashMap();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj2 = jSONArrayOptJSONArray.get(i);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj2;
                    map2.put(str, str);
                }
                function3.invoke(map2, Boolean.TRUE, null);
            } else {
                ((Function3) aLambdaS477S0200000_4.l0).invoke(null, Boolean.FALSE, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pla.we.JsbNetworkApiImpl$getConfig$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            ((Function3) aLambdaS477S0200000_4.l0).invoke(null, Boolean.FALSE, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        OSeekbarTrackEvent oSeekbarTrackEvent;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C2337008yz c2337008yz = (C2337008yz) obj;
        if (CleanModeService.INSTANCE.isCleanModeOn((Fragment) aLambdaS477S0200000_4.l0, ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).g.getEventType()) && (oSeekbarTrackEvent = c2337008yz.LIZ) != null) {
            int i = C2230708hq.LIZ[oSeekbarTrackEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).getQuery().LJIIJ(R.id._4hk_res_0x7f0ac5db).LJJIJLIJ(0);
                    ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).getQuery().LJIIJ(R.id.ija).LJJIJLIJ(0);
                    VideoItemParams videoItemParams = ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).g;
                    if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIJJLI(((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).g.getAweme())) {
                        ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).LJJJIL().b.setValue(0);
                    }
                }
            } else {
                ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).getQuery().LJIIJ(R.id._4hk_res_0x7f0ac5db).LJIIL();
                ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).getQuery().LJIIJ(R.id.ija).LJJIJLIJ(4);
                ((FeedVideoPlayerModeSeekBarPresenter) aLambdaS477S0200000_4.l1).LJJJIL().b.setValue(1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        String aid;
        ViewGroup viewGroup;
        Aweme aweme;
        C2264901De9 c2264901De9 = (C2264901De9) obj;
        SVLandscapeCastUIPresenter sVLandscapeCastUIPresenter = (SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1;
        ICastService iCastService = sVLandscapeCastUIPresenter.v;
        LandscapeFeedItem landscapeFeedItem = sVLandscapeCastUIPresenter.l;
        Aweme aweme2 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iCastService.LJIIL(aid)) {
            if (c2264901De9 != null && c2264901De9.LJIIJ) {
                SVLandscapeCastUIPresenter sVLandscapeCastUIPresenter2 = (SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1;
                if (sVLandscapeCastUIPresenter2.u == null) {
                    LandscapeFeedItem landscapeFeedItem2 = sVLandscapeCastUIPresenter2.l;
                    if (landscapeFeedItem2 != null) {
                        aweme2 = landscapeFeedItem2.getAweme();
                    }
                    ((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1).u = ICastService.LIZ.getInstance().LJIILL(C1671140tTp.LIZ(aweme2, new ALambdaS520S0200000_48((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1, c2264901De9, 71)));
                    View view = ((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1).u;
                    if (view != null) {
                        View view2 = (View) aLambdaS477S0200000_4.l0;
                        view.setClickable(false);
                        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                            viewGroup.addView(view);
                        }
                    }
                }
                View view3 = (View) aLambdaS477S0200000_4.l0;
                if (view3 != null) {
                    final SVLandscapeCastUIPresenter sVLandscapeCastUIPresenter3 = (SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1;
                    TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.08yl
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Fragment fragment;
                            QContext qContext = sVLandscapeCastUIPresenter3.getQContext();
                            if (qContext != null && (fragment = qContext.getFragment()) != null && fragment.getFragmentManager() != null) {
                                sVLandscapeCastUIPresenter3.LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 30));
                            }
                        }
                    });
                }
                AnonymousClass1454.LIZIZ.LJIILJJIL(((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1).getQContext().activity(), "video_cast");
                AhaUtil.Companion.getClass();
                C1865690yXc.LIZJ((View) aLambdaS477S0200000_4.l0, 0);
            }
        } else {
            final View view4 = ((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1).u;
            if (view4 != null) {
                final View view5 = (View) aLambdaS477S0200000_4.l0;
                TimonTransmit.android_view_View_postDelayed(view4, new Runnable() { // from class: X.07ll
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup2;
                        View view6 = view5;
                        if ((view6 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view6) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view4);
                        }
                    }
                }, 200L);
            }
            ((SVLandscapeCastUIPresenter) aLambdaS477S0200000_4.l1).u = null;
            AnonymousClass1454.LIZIZ.LJJ("video_cast");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$49(kotlin.jvm.internal.ALambdaS477S0200000_4 r14, java.lang.Object r15) {
        /*
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            java.lang.Object r1 = r14.l1
            com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2 r1 = (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2) r1
            boolean r0 = r1.b
            if (r0 == 0) goto Lb3
            X.08uy r0 = r1.LLJZIJLIL()
            boolean r0 = r0.E
            if (r0 != 0) goto Lb3
            boolean r0 = r15.booleanValue()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r14.l1
            com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2 r0 = (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2) r0
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r0.LLJZ()
            java.lang.String r6 = r0.g1
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r7 = 0
            if (r0 == 0) goto Lbd
            java.lang.String r5 = r0.getAid()
        L31:
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lbb
            java.lang.String r4 = r0.getAuthorUid()
        L3f:
            X.0Ycn r1 = X.C1972707hK.LIZ
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            java.lang.String r0 = X.C16EO.LJJIJ(r0)
            java.lang.String r3 = r1.LIZIZ(r0)
            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r1 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "landscape"
            X.0Wd4 r1 = r1.b0(r0)
            r2 = 1
            if (r1 == 0) goto Lb9
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L71
            java.lang.String r7 = r0.getAid()
        L71:
            boolean r0 = r1.LJFF(r7)
            if (r0 != r2) goto Lb9
            r1 = 1
        L78:
            java.lang.String r7 = "danmaku_landscape_pub_show"
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r0 = "enter_from"
            r8.putString(r0, r6)
            java.lang.String r0 = "group_id"
            r8.putString(r0, r5)
            java.lang.String r0 = "author_id"
            r8.putString(r0, r4)
            java.lang.String r0 = "log_pb"
            r8.putString(r0, r3)
            if (r1 == 0) goto Lb6
            java.lang.String r1 = "on"
        L97:
            java.lang.String r0 = "danmaku_switch_status"
            r8.putString(r0, r1)
            java.lang.String r9 = "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper"
            java.lang.String r10 = "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper"
            java.lang.String r11 = "reportLandscapeDanmakuEntranceShow"
            java.lang.String r12 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r14.l1
            com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2 r0 = (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2) r0
            X.08uy r0 = r0.LLJZIJLIL()
            r0.E = r2
        Lb3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb6:
            java.lang.String r1 = "off"
            goto L97
        Lb9:
            r1 = 0
            goto L78
        Lbb:
            r4 = r7
            goto L3f
        Lbd:
            r5 = r7
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.invoke$49(kotlin.jvm.internal.ALambdaS477S0200000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Integer numValueOf;
        String str;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            ((C2310708uk) aLambdaS477S0200000_4.l1).LLLIL();
        } else if (((C2310708uk) aLambdaS477S0200000_4.l1).LLJZ().U4 > 0.0f || ((C2310708uk) aLambdaS477S0200000_4.l1).LLJZ().V4 > 0.0f) {
            ((C2310708uk) aLambdaS477S0200000_4.l1).LLJZIJLIL().f1299O.postValue(new C2311008un(8, "本片已关闭自动跳过片头/片尾"));
        }
        Aweme aweme = ((LandscapeFeedItem) aLambdaS477S0200000_4.l0).getAweme();
        String str2 = ((C2310708uk) aLambdaS477S0200000_4.l1).LLJZ().g1;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String aid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        if (zBooleanValue) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("skip_status", str);
        eventMapBuilderNewBuilder.appendParam("skip_set_source", "landscape_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_lv_skip", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSkipStaticSwitch", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 2) {
                TimonTransmit.android_view_View_removeCallbacks((View) aLambdaS477S0200000_4.l0, (Runnable) ((TipsPresenter2) aLambdaS477S0200000_4.l1).F.getValue());
                ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLLILZJ(true);
            } else if (num.intValue() == 3) {
                Boolean value = ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLJZIJLIL().L.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    TimonTransmit.android_view_View_removeCallbacks((View) aLambdaS477S0200000_4.l0, (Runnable) ((TipsPresenter2) aLambdaS477S0200000_4.l1).F.getValue());
                } else {
                    ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLLJ(true);
                    ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLJZIJLIL().L.setValue(bool);
                }
                TimonTransmit.android_view_View_postDelayed((View) aLambdaS477S0200000_4.l0, (Runnable) ((TipsPresenter2) aLambdaS477S0200000_4.l1).F.getValue(), 5000L);
            } else if (num.intValue() == 4) {
                Boolean value2 = ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLJZIJLIL().L.getValue();
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(value2, bool2)) {
                    TimonTransmit.android_view_View_removeCallbacks((View) aLambdaS477S0200000_4.l0, (Runnable) ((TipsPresenter2) aLambdaS477S0200000_4.l1).F.getValue());
                } else {
                    ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLLJ(true);
                    ((TipsPresenter2) aLambdaS477S0200000_4.l1).LLJZIJLIL().L.setValue(bool2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.ALambdaS477S0200000_4 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2 r8 = (com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2) r8
            java.lang.Object r0 = r7.l1
            X.092L r0 = (X.C092L) r0
            r0.b0()
            java.util.List r0 = r8.getItems()
            r5 = 0
            if (r0 == 0) goto L98
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L98
            java.util.List r0 = r8.getItems()
            r6 = 0
            if (r0 == 0) goto L98
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L98
            java.util.List r0 = r8.getItems()
            if (r0 == 0) goto L93
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            if (r4 == 0) goto L93
            java.lang.Object r3 = r7.l1
            X.092L r3 = (X.C092L) r3
            java.lang.Object r2 = r7.l0
            X.08uq r2 = (X.C2311308uq) r2
            com.ss.android.ugc.aweme.feed.model.Video r1 = r4.getVideo()
            if (r1 == 0) goto L54
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r4.lvideoBrief
            if (r0 == 0) goto L96
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L96
            boolean r0 = r0.isDrm
        L51:
            r1.setEnableIntertrustDrm(r0)
        L54:
            r3.c0(r4, r2)
            java.lang.String r0 = X.C1695730u7U.LJIJJLI(r4)
            X.C092P.LIZIZ(r4, r0)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r3 = r8.getLogPb()
            if (r3 == 0) goto L68
            java.lang.String r6 = r3.getImprId()
        L68:
            r4.setRequestId(r6)
            com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService r2 = com.ss.android.ugc.aweme.awemeservice.RequestIdService.LJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.getAid()
            r1.append(r0)
            r0 = 65
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = r4.getRequestId()
            r2.LIZJ(r5, r1, r0)
            X.0Ycn r1 = X.C1972707hK.LIZ
            java.lang.String r0 = r4.getRequestId()
            r1.LJII(r3, r0)
        L93:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L96:
            r0 = 0
            goto L51
        L98:
            java.lang.Object r0 = r7.l1
            X.092L r0 = (X.C092L) r0
            r0.i = r5
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r0.V()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.092M> r2 = r0.G
            X.092M r1 = new X.092M
            r0 = 2
            r1.<init>(r0)
            r2.postValue(r1)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = "EpisodeSwitchPresenter"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.invoke$75(kotlin.jvm.internal.ALambdaS477S0200000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int i;
        PageState pageState = (PageState) obj;
        if (pageState == null) {
            i = -1;
        } else {
            i = C2389809Hx.LIZ[pageState.ordinal()];
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    ((DmtStatusView) aLambdaS477S0200000_4.l0).reset(true);
                } else {
                    ((DmtStatusView) aLambdaS477S0200000_4.l0).showError(false);
                }
            } else {
                ((DmtStatusView) aLambdaS477S0200000_4.l0).showEmpty(true);
            }
        } else if (((TheaterDynamicDataVM) ((PageLoadDynamicUIPresenter) aLambdaS477S0200000_4.l1).b.getValue()).f11161m.isEmpty()) {
            ((DmtStatusView) aLambdaS477S0200000_4.l0).showLoading();
            SkeletonShimmerView skeletonShimmerView = ((PageLoadDynamicUIPresenter) aLambdaS477S0200000_4.l1).c;
            if (skeletonShimmerView != null) {
                skeletonShimmerView.setVisibility(0);
            }
        }
        if (!((TheaterDynamicDataVM) ((PageLoadDynamicUIPresenter) aLambdaS477S0200000_4.l1).b.getValue()).f11161m.isEmpty()) {
            ((DmtStatusView) aLambdaS477S0200000_4.l0).reset(true);
            SkeletonShimmerView skeletonShimmerView2 = ((PageLoadDynamicUIPresenter) aLambdaS477S0200000_4.l1).c;
            if (skeletonShimmerView2 != null) {
                skeletonShimmerView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int i;
        PageState pageState = (PageState) obj;
        if (pageState == null) {
            i = -1;
        } else {
            i = C2389909Hy.LIZ[pageState.ordinal()];
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    ((DmtStatusView) aLambdaS477S0200000_4.l0).reset(true);
                } else {
                    ((DmtStatusView) aLambdaS477S0200000_4.l0).showError(false);
                }
            } else {
                ((DmtStatusView) aLambdaS477S0200000_4.l0).showEmpty(true);
            }
        } else if (((TheaterDataVM) ((PageLoadUIPresenter) aLambdaS477S0200000_4.l1).b.getValue()).f11160m.isEmpty()) {
            ((DmtStatusView) aLambdaS477S0200000_4.l0).showLoading();
            SkeletonShimmerView skeletonShimmerView = ((PageLoadUIPresenter) aLambdaS477S0200000_4.l1).c;
            if (skeletonShimmerView != null) {
                skeletonShimmerView.setVisibility(0);
            }
        }
        if (!((TheaterDataVM) ((PageLoadUIPresenter) aLambdaS477S0200000_4.l1).b.getValue()).f11160m.isEmpty()) {
            ((DmtStatusView) aLambdaS477S0200000_4.l0).reset(true);
            SkeletonShimmerView skeletonShimmerView2 = ((PageLoadUIPresenter) aLambdaS477S0200000_4.l1).c;
            if (skeletonShimmerView2 != null) {
                skeletonShimmerView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        List list;
        BlockListResp result = (BlockListResp) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        LogPbBean logPB = result.getLogPB();
        List<BlockBeanInfo> blockList = result.getBlockList();
        if (blockList != null) {
            Iterator<T> it = blockList.iterator();
            while (it.hasNext()) {
                ((BlockBeanInfo) it.next()).setLogPb(logPB);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (((LoadType) aLambdaS477S0200000_4.l0) != LoadType.REFRESH && (list = (List) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(((EntityRepository) aLambdaS477S0200000_4.l1).LIZIZ.getValue())) != null) {
            arrayList.addAll(list);
        }
        List<BlockBeanInfo> blockList2 = result.getBlockList();
        if (blockList2 != null) {
            for (BlockBeanInfo blockBeanInfo : blockList2) {
                if (blockBeanInfo.getBlockType() == BlockStyle.Template.getValue()) {
                    if (!TextUtils.isEmpty(blockBeanInfo.getTitle())) {
                        TitleBlockBeanInfo titleBlockBeanInfo = new TitleBlockBeanInfo();
                        titleBlockBeanInfo.setTitle(blockBeanInfo.getTitle());
                        titleBlockBeanInfo.setBlockId(blockBeanInfo.getBlockId());
                        arrayList.add(titleBlockBeanInfo);
                    }
                    List<BlockItem> items = blockBeanInfo.getItems();
                    if (items != null) {
                        Iterator<T> it2 = items.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next());
                        }
                    }
                } else {
                    arrayList.add(blockBeanInfo);
                }
            }
        }
        ((EntityRepository) aLambdaS477S0200000_4.l1).LIZ.setValue(new C09I9(arrayList));
        ((EntityRepository) aLambdaS477S0200000_4.l1).LJ = result.getOffset();
        ((EntityRepository) aLambdaS477S0200000_4.l1).LIZLLL = result.getHasMore();
        C1333220kgn.LIZ("/aweme/v1/long/video/entity", result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        List mutableList;
        boolean z;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<C09KK> data;
        RecommendResp result = (RecommendResp) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        if (((LoadType) aLambdaS477S0200000_4.l0) == LoadType.REFRESH && (data = result.getData()) != null && !data.isEmpty()) {
            arrayList.add(C09I2.a);
        } else {
            List list = (List) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(((C09I3) aLambdaS477S0200000_4.l1).LIZIZ.getValue());
            if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
                arrayList.addAll(mutableList);
            }
        }
        List<C09KK> data2 = result.getData();
        if (data2 != null) {
            LogPbBean logPB = result.getLogPB();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data2, 10));
            for (C09KK c09kk : data2) {
                Aweme awemeLIZ = c09kk.LIZ();
                if (awemeLIZ != null && (lVideoBriefStruct = awemeLIZ.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.isCollect == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList2.add(new PreviewLVideo(c09kk, logPB, z));
            }
            arrayList.addAll(arrayList2);
        }
        C09I3 c09i3 = (C09I3) aLambdaS477S0200000_4.l1;
        c09i3.LJ++;
        c09i3.LIZLLL = result.getHasMore();
        ((C09I3) aLambdaS477S0200000_4.l1).LIZ.setValue(new C09I9(arrayList));
        C1333220kgn.LIZ("/aweme/v1/long/video/feed", result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Aweme currentAweme;
        Boolean bool = (Boolean) obj;
        CastFeedControlComponent castFeedControlComponent = (CastFeedControlComponent) aLambdaS477S0200000_4.l1;
        if (castFeedControlComponent.h && (currentAweme = castFeedControlComponent.getCurrentAweme()) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(currentAweme);
            ICastService iCastService = C2264821De1.LIZ;
            String enterFrom = ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).getEventType();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            if (!CollectionsKt__CollectionsKt.mutableListOf("homepage_hot", "landscape_mode").contains(enterFrom)) {
                int iIndexOf = ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().v3().indexOf(currentAweme);
                List<Aweme> listV3 = ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().v3();
                int size = listV3.size();
                for (int i = iIndexOf + 1; i < size; i++) {
                    if (((CastFeedControlComponent) aLambdaS477S0200000_4.l1).l.LJIIIIZZ(listV3.get(i)) && ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).l.LJIILLIIL(listV3.get(i))) {
                        arrayList.add(listV3.get(i));
                    }
                }
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("previous_page", ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).getEventType());
            map.put("enter_method", "screen_cast_button_clicked");
            ICastService iCastService2 = C2264821De1.LIZ;
            map.put("has_more", String.valueOf(C2264821De1.LJFF(((CastFeedControlComponent) aLambdaS477S0200000_4.l1).getEventType())));
            map.put("video_current_position", String.valueOf(((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.feedPlayerContext().currentPosition(currentAweme)));
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("has_more", String.valueOf(((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().hasMore()));
            map2.put("search_keyword", ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.getFeedParamP().getSearchKeyword());
            map2.put("search_id", ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).a.getFeedParamP().getSearchId());
            ((CastFeedControlComponent) aLambdaS477S0200000_4.l1).k.LIZIZ(((Fragment) aLambdaS477S0200000_4.l0).getContext(), currentAweme, arrayList, map2, map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$54(kotlin.jvm.internal.ALambdaS477S0200000_4 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.invoke$54(kotlin.jvm.internal.ALambdaS477S0200000_4, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$64(kotlin.jvm.internal.ALambdaS477S0200000_4 r4, java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.invoke$64(kotlin.jvm.internal.ALambdaS477S0200000_4, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        int i;
        String str;
        String authorUid;
        String str2;
        C2331008y1 c2331008y1 = (C2331008y1) obj;
        boolean z = c2331008y1.LIZJ;
        Aweme aweme = (Aweme) aLambdaS477S0200000_4.l0;
        String str3 = ((OPhysicalEventPresenter) aLambdaS477S0200000_4.l1).LLJZ().g1;
        String str4 = ((OPhysicalEventPresenter) aLambdaS477S0200000_4.l1).LLJZ().T1;
        boolean zUl1 = ((OPhysicalEventPresenter) aLambdaS477S0200000_4.l1).LLJZ().ul1(((Aweme) aLambdaS477S0200000_4.l0).getAid());
        C09C4 value = ((OPhysicalEventPresenter) aLambdaS477S0200000_4.l1).LLJLLL().H.getValue();
        boolean z2 = false;
        if (value != null) {
            i = value.LIZ;
        } else {
            i = 0;
        }
        C2331108y2 start = c2331008y1.LIZ;
        C2331108y2 end = c2331008y1.LIZIZ;
        int i2 = ((OPhysicalEventPresenter) aLambdaS477S0200000_4.l1).LLLFFI().a;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        if (z) {
            str = "change_volume";
        } else {
            str = "change_brightness";
        }
        if (end.LIZIZ - start.LIZIZ > 0.0f) {
            z2 = true;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", zUl1 ? 1 : 0);
        if (z2) {
            str2 = "up";
        } else {
            str2 = "down";
        }
        eventMapBuilderNewBuilder.appendParam("adjust_direction", str2);
        eventMapBuilderNewBuilder.appendParam("from_x", Float.valueOf(start.LIZ));
        eventMapBuilderNewBuilder.appendParam("from_y", Float.valueOf(start.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("to_x", Float.valueOf(end.LIZ));
        eventMapBuilderNewBuilder.appendParam("to_y", Float.valueOf(end.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("is_fitscreen", i);
        eventMapBuilderNewBuilder.appendParam("screen_mode_status", C09CE.LJFF(i2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logOChangePhysicalParam", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZLcom/ss/android/ugc/aweme/o/oplayer/modules/physical/OPhysicalParamRecord;Lcom/ss/android/ugc/aweme/o/oplayer/modules/physical/OPhysicalParamRecord;I)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS477S0200000_4 aLambdaS477S0200000_4, Object obj) {
        Object value;
        String aid;
        float fFloatValue;
        C20848816bT c20848816bTLIZ;
        C2264931DeC c2264931DeCLIZLLL;
        C2264931DeC c2264931DeCLJII;
        C2264931DeC c2264931DeCLJIIZILJ;
        C20848816bT c20848816bTLJIIJ;
        Float f;
        C20848816bT c20848816bTLIZ2;
        C2264931DeC c2264931DeCLIZLLL2;
        C2264931DeC c2264931DeCLJII2;
        C2264931DeC c2264931DeCLJIIZILJ2;
        C2264931DeC c2264931DeCLJIIZILJ3;
        C20848816bT c20848816bTLIZ3;
        C2264931DeC c2264931DeCLJII3;
        Aweme aweme;
        int i;
        C20848816bT c20848816bTLIZ4;
        C2264931DeC c2264931DeCLJII4;
        C20848816bT c20848816bTLIZ5;
        C2264931DeC c2264931DeCLJII5;
        C2264931DeC c2264931DeCLJIILLIIL;
        VideoUrlModel playAddr;
        C2264931DeC c2264931DeCLJIILLIIL2;
        String aid2;
        String aid3;
        Object value2;
        C2264931DeC c2264931DeCLJIJJ;
        C2264931DeC c2264931DeCLJIIL;
        C2264931DeC c2264931DeCLJII6;
        C2264901De9 c2264901De9;
        Aweme aweme2;
        String aid4;
        String aid5;
        C2264931DeC c2264931DeCLJII7;
        C2264901De9 c2264901De92;
        List<Aweme> list;
        C2264931DeC c2264931DeCLIZLLL3;
        Integer num = (Integer) obj;
        C094F c094f = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
        String originUri = null;
        if (c094f != null && (c2264931DeCLIZLLL3 = c094f.LIZLLL()) != null) {
            value = c2264931DeCLIZLLL3.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, ((CastControlComponent) aLambdaS477S0200000_4.l1).n) && num != null) {
            if (num.intValue() == 4) {
                ICastSourceImpl castSourceImpl = CastSourceUIManager.INSTANCE.getCastSourceImpl();
                if (castSourceImpl != null && castSourceImpl.canContinuousPlay()) {
                    List<Aweme> listV3 = ((CastControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().v3();
                    CastControlComponent castControlComponent = (CastControlComponent) aLambdaS477S0200000_4.l1;
                    if (castControlComponent.q && (list = castControlComponent.p) != null) {
                        listV3 = list;
                    }
                    C094F c094f2 = castControlComponent.l;
                    if (c094f2 != null && (c2264931DeCLJII7 = c094f2.LJII()) != null && (c2264901De92 = (C2264901De9) c2264931DeCLJII7.getValue()) != null) {
                        aweme = c2264901De92.LIZ;
                    } else {
                        aweme = null;
                    }
                    if (listV3 != null) {
                        int i2 = 0;
                        i = -1;
                        for (Object obj2 : listV3) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Aweme aweme3 = (Aweme) obj2;
                            if (aweme3 != null) {
                                aid4 = aweme3.getAid();
                            } else {
                                aid4 = null;
                            }
                            if (aweme != null) {
                                aid5 = aweme.getAid();
                            } else {
                                aid5 = null;
                            }
                            if (Intrinsics.areEqual(aid4, aid5)) {
                                i = i2;
                            }
                            i2 = i3;
                        }
                    } else {
                        i = -1;
                    }
                    if (i != listV3.size() - 1 && i != -1) {
                        int i4 = i + 1;
                        int size = listV3.size();
                        while (true) {
                            if (i4 < size) {
                                if (i4 > listV3.size() - 1) {
                                    break;
                                }
                                Aweme aweme4 = listV3.get(i4);
                                C1671140tTp.LIZ(aweme4, new ALambdaS270S0300000_48((Fragment) aLambdaS477S0200000_4.l0, (CastControlComponent) aLambdaS477S0200000_4.l1, aweme4, 2));
                                CastControlComponent castControlComponent2 = (CastControlComponent) aLambdaS477S0200000_4.l1;
                                if (castControlComponent2.k.LJIIJ(aweme4, castControlComponent2.getEventType(), false) && ((CastControlComponent) aLambdaS477S0200000_4.l1).k.LJIIIIZZ(aweme4)) {
                                    Aweme currentAweme = ((CastControlComponent) aLambdaS477S0200000_4.l1).getCurrentAweme();
                                    if (currentAweme != null && (aid2 = currentAweme.getAid()) != null) {
                                        C094F c094f3 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                        if (c094f3 != null && (c2264931DeCLJII6 = c094f3.LJII()) != null && (c2264901De9 = (C2264901De9) c2264931DeCLJII6.getValue()) != null && (aweme2 = c2264901De9.LIZ) != null) {
                                            aid3 = aweme2.getAid();
                                        } else {
                                            aid3 = null;
                                        }
                                        if (aid2.equals(aid3) && !((CastControlComponent) aLambdaS477S0200000_4.l1).LJLIL()) {
                                            C094F c094f4 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                            if (c094f4 != null && (c2264931DeCLJIIL = c094f4.LJIIL()) != null) {
                                                value2 = c2264931DeCLJIIL.getValue();
                                            } else {
                                                value2 = null;
                                            }
                                            if (Intrinsics.areEqual(value2, ((CastControlComponent) aLambdaS477S0200000_4.l1).n)) {
                                                C094F c094f5 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                                if (c094f5 != null && (c2264931DeCLJIJJ = c094f5.LJIJJ()) != null) {
                                                    c2264931DeCLJIJJ.setValue(Boolean.TRUE);
                                                }
                                                CastControlComponent castControlComponent3 = (CastControlComponent) aLambdaS477S0200000_4.l1;
                                                if (castControlComponent3.q) {
                                                    ((CastControlComponent) aLambdaS477S0200000_4.l1).LJLJI(aweme4, false);
                                                    ((CastControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().LJFF("none", aweme4, ((CastControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().getCurrentPosition());
                                                } else {
                                                    castControlComponent3.a.feedViewPagerContext().LJIILJJIL(i4);
                                                }
                                            }
                                        }
                                    }
                                    if (aweme4.isCopyRightLongVideo()) {
                                        C094F c094f6 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                        if (c094f6 != null && (c2264931DeCLJIILLIIL2 = c094f6.LJIILLIIL()) != null) {
                                            c2264931DeCLJIILLIIL2.setValue(((CastControlComponent) aLambdaS477S0200000_4.l1).LJL(aweme4));
                                        }
                                    } else {
                                        C094F c094f7 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                        if (c094f7 != null && (c2264931DeCLJIILLIIL = c094f7.LJIILLIIL()) != null) {
                                            Video video = aweme4.getVideo();
                                            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                                                originUri = playAddr.getOriginUri();
                                            }
                                            c2264931DeCLJIILLIIL.setValue(originUri);
                                        }
                                    }
                                    CastControlComponent castControlComponent4 = (CastControlComponent) aLambdaS477S0200000_4.l1;
                                    if (!castControlComponent4.q && i4 == castControlComponent4.a.feedDataContext().getCurrentPosition()) {
                                        ((CastControlComponent) aLambdaS477S0200000_4.l1).LJLJI(aweme4, false);
                                    }
                                } else {
                                    i4++;
                                }
                            } else {
                                C094F c094f8 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                if (c094f8 != null && (c2264931DeCLJII5 = c094f8.LJII()) != null) {
                                    c2264931DeCLJII5.setValue(null);
                                }
                                C094F c094f9 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                                if (c094f9 != null && (c20848816bTLIZ5 = c094f9.LIZ()) != null) {
                                    c20848816bTLIZ5.setValue(null);
                                }
                            }
                        }
                    } else {
                        C094F c094f10 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                        if (c094f10 != null && (c2264931DeCLJII4 = c094f10.LJII()) != null) {
                            c2264931DeCLJII4.setValue(null);
                        }
                        C094F c094f11 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                        if (c094f11 != null && (c20848816bTLIZ4 = c094f11.LIZ()) != null) {
                            c20848816bTLIZ4.setValue(null);
                        }
                    }
                } else {
                    C094F c094f12 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f12 != null && (c2264931DeCLJII3 = c094f12.LJII()) != null) {
                        c2264931DeCLJII3.setValue(null);
                    }
                    C094F c094f13 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f13 != null && (c20848816bTLIZ3 = c094f13.LIZ()) != null) {
                        c20848816bTLIZ3.setValue(null);
                    }
                    C094F c094f14 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f14 != null && (c2264931DeCLJIIZILJ3 = c094f14.LJIIZILJ()) != null) {
                        c2264931DeCLJIIZILJ3.setValue(Boolean.TRUE);
                    }
                    ICastService.LIZ.getInstance().LIZIZ();
                }
            } else if (num.intValue() == 3) {
                CastControlComponent castControlComponent5 = (CastControlComponent) aLambdaS477S0200000_4.l1;
                ICastService iCastService = castControlComponent5.k;
                Aweme currentItem = castControlComponent5.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid = currentItem.getAid();
                } else {
                    aid = null;
                }
                if (iCastService.LJIIL(aid)) {
                    C094F c094f15 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f15 != null && (c2264931DeCLJIIZILJ2 = c094f15.LJIIZILJ()) != null) {
                        c2264931DeCLJIIZILJ2.setValue(Boolean.FALSE);
                    }
                    C094F c094f16 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f16 != null && (c2264931DeCLJII2 = c094f16.LJII()) != null) {
                        c2264931DeCLJII2.setValue(null);
                    }
                    C094F c094f17 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f17 != null && (c2264931DeCLIZLLL2 = c094f17.LIZLLL()) != null) {
                        c2264931DeCLIZLLL2.setValue(null);
                    }
                    C094F c094f18 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f18 != null && (c20848816bTLIZ2 = c094f18.LIZ()) != null) {
                        c20848816bTLIZ2.setValue(null);
                    }
                    FeedPlayerContext feedPlayerContext = ((CastControlComponent) aLambdaS477S0200000_4.l1).a.feedPlayerContext();
                    Aweme currentItem2 = ((CastControlComponent) aLambdaS477S0200000_4.l1).a.feedDataContext().getCurrentItem();
                    C094F c094f19 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f19 != null && (c20848816bTLJIIJ = c094f19.LJIIJ()) != null && (f = (Float) c20848816bTLJIIJ.getValue()) != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    feedPlayerContext.seek(currentItem2, fFloatValue);
                    C094F c094f20 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f20 != null && (c2264931DeCLJIIZILJ = c094f20.LJIIZILJ()) != null) {
                        c2264931DeCLJIIZILJ.setValue(Boolean.FALSE);
                    }
                    C094F c094f21 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f21 != null && (c2264931DeCLJII = c094f21.LJII()) != null) {
                        c2264931DeCLJII.setValue(null);
                    }
                    C094F c094f22 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f22 != null && (c2264931DeCLIZLLL = c094f22.LIZLLL()) != null) {
                        c2264931DeCLIZLLL.setValue(null);
                    }
                    C094F c094f23 = ((CastControlComponent) aLambdaS477S0200000_4.l1).l;
                    if (c094f23 != null && (c20848816bTLIZ = c094f23.LIZ()) != null) {
                        c20848816bTLIZ.setValue(null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$53(kotlin.jvm.internal.ALambdaS477S0200000_4 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS477S0200000_4.invoke$53(kotlin.jvm.internal.ALambdaS477S0200000_4, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(AbsLVFeedPresenter absLVFeedPresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = absLVFeedPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(OLandscapePlayPausePresenter oLandscapePlayPausePresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = oLandscapePlayPausePresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PlayletPlayIAAPageTask playletPlayIAAPageTask, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletPlayIAAPageTask;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(TheaterGuideDynamicPresenter theaterGuideDynamicPresenter, TheaterGuideDynamicPresenter theaterGuideDynamicPresenter2, C09HY<? extends Object, ? extends Object> c09hy) {
        super(1);
        this.$t = c09hy;
        this.l1 = theaterGuideDynamicPresenter;
        this.l0 = theaterGuideDynamicPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(PaymentDataRefreshAbility paymentDataRefreshAbility, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = paymentDataRefreshAbility;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS477S0200000_4(TeenAlbumTailFragmentVM teenAlbumTailFragmentVM, TeenAlbumTailFragmentVM teenAlbumTailFragmentVM2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = teenAlbumTailFragmentVM;
        this.l0 = teenAlbumTailFragmentVM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(View view, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS477S0200000_4(HorizontalVideoServerColouring horizontalVideoServerColouring, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = horizontalVideoServerColouring;
        this.l0 = aweme;
    }
}
