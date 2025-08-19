package kotlin.jvm.internal;

import X.AbstractC20195513tO;
import X.AbstractC202437142u;
import X.AnonymousClass0123;
import X.AnonymousClass1417;
import X.AnonymousClass1421;
import X.AnonymousClass1422;
import X.AnonymousClass1424;
import X.AnonymousClass1477;
import X.C020Q;
import X.C03W1;
import X.C03WC;
import X.C08D0;
import X.C09DR;
import X.C0G0D;
import X.C0ITX;
import X.C0LML;
import X.C0LWJ;
import X.C0M82;
import X.C0MDZ;
import X.C0ME2;
import X.C0YTX;
import X.C1005190c9i;
import X.C1008460cEz;
import X.C1025120cfr;
import X.C1027390cjW;
import X.C1030290coC;
import X.C105Y;
import X.C1067640dmR;
import X.C1077100e1h;
import X.C1115400f1T;
import X.C1231170i2C;
import X.C1231190i2E;
import X.C1318760kJT;
import X.C1324120kS7;
import X.C134O;
import X.C135U;
import X.C135X;
import X.C137A;
import X.C137B;
import X.C138D;
import X.C13DU;
import X.C13GW;
import X.C13H0;
import X.C13NO;
import X.C13TW;
import X.C13ZW;
import X.C140P;
import X.C141A;
import X.C141G;
import X.C141T;
import X.C141Y;
import X.C142S;
import X.C145T;
import X.C149I;
import X.C149P;
import X.C149R;
import X.C14AO;
import X.C14AS;
import X.C14BG;
import X.C14BI;
import X.C14H3;
import X.C14HE;
import X.C14IJ;
import X.C14IN;
import X.C14K2;
import X.C14K7;
import X.C14M8;
import X.C14MU;
import X.C153700bc;
import X.C1681580tkf;
import X.C1919740zwn;
import X.C19315810an;
import X.C19914612pB;
import X.C19948512ue;
import X.C199947135a;
import X.C1ADF;
import X.C1ADX;
import X.C1B63;
import X.C1BCM;
import X.C1BTA;
import X.C1EWD;
import X.C20025413Gv;
import X.C20080413ap;
import X.C20091713ce;
import X.C20106213ez;
import X.C20108113fI;
import X.C20136513js;
import X.C20136713ju;
import X.C20139813kP;
import X.C20140813kZ;
import X.C20183213rP;
import X.C20188813sJ;
import X.C20192713sw;
import X.C20193213t1;
import X.C20193613t5;
import X.C20198313tq;
import X.C20198813tv;
import X.C20201113uI;
import X.C20206113v6;
import X.C20218513x6;
import X.C20234613zh;
import X.C202365140a;
import X.C202377140m;
import X.C202380140p;
import X.C202385140u;
import X.C202393141c;
import X.C202396141f;
import X.C202436142t;
import X.C202480144l;
import X.C202558147l;
import X.C202600149b;
import X.C202603149e;
import X.C20292414Ln;
import X.C20295314Mq;
import X.C20295714Mu;
import X.C20296014Mx;
import X.C20296114My;
import X.C20296214Mz;
import X.C20779816Cz;
import X.C2125008Eb;
import X.C2128408Fj;
import X.C2193441AmB;
import X.C395500FVx;
import X.C403450Fl6;
import X.C412200FzD;
import X.C439101gY;
import X.C539701wm;
import X.C547260LRp;
import X.C552020Le9;
import X.C554370Lhw;
import X.C556270Ll0;
import X.C780680Ud5;
import X.C816080Vt5;
import X.InterfaceC1052670dOI;
import X.InterfaceC1054920dRv;
import X.InterfaceC1091230eOU;
import X.InterfaceC1685040tqF;
import X.InterfaceC19925112qs;
import X.InterfaceC200055139e;
import X.InterfaceC20076613aD;
import X.InterfaceC20134313jW;
import X.InterfaceC20137713k4;
import X.InterfaceC20197313tg;
import X.InterfaceC202595148w;
import X.InterfaceC202605149g;
import X.InterfaceC20295814Mv;
import X.InterfaceC410620Fwf;
import X.InterfaceC893803Un;
import X.InterfaceC927910a94;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS104S0200000_4;
import Y.ACallableS33S0201000_40;
import Y.ACallableS392S0100000_4;
import Y.AConsumerS127S0100000_40;
import Y.AObjectS177S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutInnerCacheManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponseKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.CoverLoadComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter.CardClickInterceptor;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.FeedPreloadPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.TopDividerPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pythia.predict.PowerSubScorePredictManager;
import com.bytedance.pythia.predict.PredictManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusTagComponent;
import com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdHandler;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.RewardDrawGuidanceShowAb;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedGuidePresenter;
import com.ss.android.ugc.aweme.ad.video.AdVideoBrandUIPresenter;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayHeadsetOptConfig;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendPlayableHolder;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolBottomPanelStyle;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model.KolFeedModel;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model.KolFeedVideoViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayInfo;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.commercialize.utils.AdBcmUtilServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common_interaction_bar.BottomActionBarModule;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel;
import com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV4;
import com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService;
import com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineFeedParam;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeBottomPresenter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor.OfflineModeLoadMoreMonitor;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheSafeCheckIntervalRequestExp;
import com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck;
import com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskChecker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidCheckUIOptComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowLaunchInfoRecordComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowLaunchInfoRecordComponent$registerPlayerEvents$1;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowLiveConsumeComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageBcmComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageFeedComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageLastViewComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.LoadMoreMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedLiveReserveNoTimePresenter;
import com.ss.android.ugc.aweme.feed.recommend.component.FamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.FooterListContainer;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.template.SkyLightCenterView;
import com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed_cache_center.FeedCacheCenterSafetyCheckTask;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel;
import com.ss.android.ugc.aweme.feedliveshare.operators.LongVideoOperator;
import com.ss.android.ugc.aweme.feedliveshare.screen.data.ActivityFeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.follow.api.FollowFeedIndicatorApi;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.groot.questionnaire.QuestionHandler;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent;
import com.ss.android.ugc.aweme.homepage.tablandback.TabLandBackCloseReason;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.listen.IListenAwemeService;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.guide.component.FirstListenAwemeGuideComponent;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.AddToProfileApi;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.adpter.ListenAwemePageAdapter;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeCompilationActionPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeActivityV2;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeListActivity;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeRefreshLayout;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeSeekBar;
import com.ss.android.ugc.aweme.listen.views.ListenAwemeAppGroundHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveGiftPreDownloadComponent;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AppendLaterListenDisplayInfo;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.video.channel.inner.ug.MLVInnerUgDynamicInsertComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.PadLayoutManagerComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertTriggerTiming;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.openauthorize.AuthJumpThirdActivity;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.player.dasp.signal.DaspBackgroundSignal;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.ColdBootAsyncControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.PrerenderControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.recycler.MultipleSessionRecycler;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.ss.android.ugc.aweme.search.common.aliencard.ECSearchAlienCardComponent;
import com.ss.android.ugc.aweme.search.common.aliencard.mob.PitayaInsertResultMobEvent;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.simkit.impl.bitrateselector.Filter;
import com.ss.android.ugc.aweme.simkit.impl.bitrateselector.FilterGroup;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.sticker.api.SubscribeCountResponse;
import com.ss.android.ugc.aweme.sticker.response.LiveNoticeSubscribeResponse;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAppendPlaylistViewModel;
import com.ss.android.ugc.aweme.ug.guide.LottieGuide;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import com.ss.ugc.clientai.aiservice.ohr.OHRService$notifyPredictResult$1;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ALambdaS924S0100000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS924S0100000_40(C13GW c13gw, C13GW<C13H0> c13gw2) {
        super(1);
        this.$t = c13gw2;
        this.l0 = c13gw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C13TW c13tw, int i) {
        super(1);
        this.$t = i;
        this.l0 = c13tw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(InterfaceC20134313jW interfaceC20134313jW, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC20134313jW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20183213rP c20183213rP, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20183213rP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20198313tq c20198313tq, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20198313tq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20206113v6 c20206113v6, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20206113v6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C202365140a c202365140a, int i) {
        super(1);
        this.$t = i;
        this.l0 = c202365140a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C202385140u c202385140u, int i) {
        super(1);
        this.$t = i;
        this.l0 = c202385140u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AnonymousClass1417 anonymousClass1417, int i) {
        super(1);
        this.$t = i;
        this.l0 = anonymousClass1417;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C202396141f c202396141f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c202396141f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AnonymousClass1424 anonymousClass1424, int i) {
        super(1);
        this.$t = i;
        this.l0 = anonymousClass1424;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C202480144l c202480144l, int i) {
        super(1);
        this.$t = i;
        this.l0 = c202480144l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(InterfaceC202595148w interfaceC202595148w, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC202595148w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C14BI c14bi, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14bi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C14H3 c14h3, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14h3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C14K2 c14k2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14k2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20292414Ln c20292414Ln, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20292414Ln;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20295314Mq c20295314Mq, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20295314Mq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C20779816Cz c20779816Cz, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20779816Cz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C2193441AmB c2193441AmB, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2193441AmB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(HangoutFeedRequestParam hangoutFeedRequestParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = hangoutFeedRequestParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(CoverLoadComponent coverLoadComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = coverLoadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(CardClickInterceptor cardClickInterceptor, int i) {
        super(1);
        this.$t = i;
        this.l0 = cardClickInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(BackHotGuidePresenter backHotGuidePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = backHotGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedPreloadPresenter feedPreloadPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedPreloadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PageReportPresenter pageReportPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = pageReportPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(TopDividerPresenter topDividerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = topDividerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PowerSubScorePredictManager powerSubScorePredictManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = powerSubScorePredictManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PredictManager predictManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = predictManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AdBonusTagComponent adBonusTagComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = adBonusTagComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PlayletAdHandler playletAdHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = playletAdHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AdDetailFeedGuidePresenter adDetailFeedGuidePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = adDetailFeedGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedLiveBottomAnnouncePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(VideoPlayerPresenter videoPlayerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPlayerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C2RecommendPlayableHolder c2RecommendPlayableHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2RecommendPlayableHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(KolFeedFragment kolFeedFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = kolFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(KolFeedVideoViewModel kolFeedVideoViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = kolFeedVideoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(EcomFollowStoreFragment ecomFollowStoreFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = ecomFollowStoreFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(BottomActionBarModule bottomActionBarModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = bottomActionBarModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedCreateMusicPlaylistFragmentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(OfflineModeCacheVideoManager.CacheLoader cacheLoader, int i) {
        super(1);
        this.$t = i;
        this.l0 = cacheLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(OfflineModeBottomPresenter offlineModeBottomPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = offlineModeBottomPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(BitRate bitRate, int i) {
        super(1);
        this.$t = i;
        this.l0 = bitRate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowAidCheckUIOptComponent followAidCheckUIOptComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followAidCheckUIOptComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowFeedAidCacheRecallReportComponent followFeedAidCacheRecallReportComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followFeedAidCacheRecallReportComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowFeedDetectUpdateComponent followFeedDetectUpdateComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followFeedDetectUpdateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowLaunchInfoRecordComponent followLaunchInfoRecordComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followLaunchInfoRecordComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowLiveConsumeComponent followLiveConsumeComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followLiveConsumeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowPageBcmComponent followPageBcmComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followPageBcmComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowPageFeedComponent followPageFeedComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followPageFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowPageLastViewComponent followPageLastViewComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followPageLastViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowPageSkylightComponent followPageSkylightComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = followPageSkylightComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(TabLandGuideModule tabLandGuideModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = tabLandGuideModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = tabLandGuideVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedBottomMaskPresenter feedBottomMaskPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedBottomMaskPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FamiliarRecommendTagHandler familiarRecommendTagHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = familiarRecommendTagHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FamiliarRecommendUsersDialog familiarRecommendUsersDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = familiarRecommendUsersDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowSkyLightLiveBiz followSkyLightLiveBiz, int i) {
        super(1);
        this.$t = i;
        this.l0 = followSkyLightLiveBiz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FollowSkyLightUnreadBiz followSkyLightUnreadBiz, int i) {
        super(1);
        this.$t = i;
        this.l0 = followSkyLightUnreadBiz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FooterListContainer footerListContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = footerListContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS924S0100000_40(BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet, BaseDataFlowViewModel<T, K>.EnableReserveStatusSet enableReserveStatusSet2) {
        super(1);
        this.$t = enableReserveStatusSet2;
        this.l0 = enableReserveStatusSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LongVideoOperator longVideoOperator, int i) {
        super(1);
        this.$t = i;
        this.l0 = longVideoOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedShareFragment feedShareFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedShareFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedShareFragmentPanel feedShareFragmentPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedShareFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2FeedQuestionnaireComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(MPFTabLandBackComponent mPFTabLandBackComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mPFTabLandBackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenFeedCompilationItem listenFeedCompilationItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenFeedCompilationItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FirstListenAwemeGuideComponent firstListenAwemeGuideComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = firstListenAwemeGuideComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ProfileGuideComponent profileGuideComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = profileGuideComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenAwemePageAdapter listenAwemePageAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemePageAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenAwemeCompilationActionPresenter listenAwemeCompilationActionPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemeCompilationActionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = lACompilationBaseScrollPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LABaseSeekBarPresenter lABaseSeekBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = lABaseSeekBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenAwemeFragment listenAwemeFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemeFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenAwemeListActivity listenAwemeListActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemeListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ListenAwemeAppGroundHelper listenAwemeAppGroundHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = listenAwemeAppGroundHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LiveGiftPreDownloadComponent liveGiftPreDownloadComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveGiftPreDownloadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AppendLaterListenDisplayInfo appendLaterListenDisplayInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = appendLaterListenDisplayInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(MLVInnerUgDynamicInsertComponent mLVInnerUgDynamicInsertComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mLVInnerUgDynamicInsertComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LoadCacheComponent loadCacheComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PadLayoutManagerComponent padLayoutManagerComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = padLayoutManagerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(DynamicInsertComponent dynamicInsertComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = dynamicInsertComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AuthJumpThirdActivity authJumpThirdActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = authJumpThirdActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AuthSilentViewModel authSilentViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = authSilentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(DaspBackgroundSignal daspBackgroundSignal, int i) {
        super(1);
        this.$t = i;
        this.l0 = daspBackgroundSignal;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ColdBootAsyncControl coldBootAsyncControl, int i) {
        super(1);
        this.$t = i;
        this.l0 = coldBootAsyncControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PrerenderControl prerenderControl, int i) {
        super(1);
        this.$t = i;
        this.l0 = prerenderControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(MultipleSessionRecycler multipleSessionRecycler, int i) {
        super(1);
        this.$t = i;
        this.l0 = multipleSessionRecycler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(ECSearchAlienCardComponent eCSearchAlienCardComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCSearchAlienCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(Filter filter, int i) {
        super(1);
        this.$t = i;
        this.l0 = filter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(NotificationAdapterV2 notificationAdapterV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = notificationAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(TrendsDetailAppendPlaylistViewModel trendsDetailAppendPlaylistViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = trendsDetailAppendPlaylistViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(BarrageMaskData barrageMaskData, int i) {
        super(1);
        this.$t = i;
        this.l0 = barrageMaskData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(PrepareData prepareData, int i) {
        super(1);
        this.$t = i;
        this.l0 = prepareData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(SimBitRate simBitRate, int i) {
        super(1);
        this.$t = i;
        this.l0 = simBitRate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(OHRService$notifyPredictResult$1 oHRService$notifyPredictResult$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = oHRService$notifyPredictResult$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS924S0100000_40(Observable observable, Observable<Object> observable2) {
        super(1);
        this.$t = observable2;
        this.l0 = observable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(List list, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS924S0100000_40(Function1 function1, Function1<? super C14AO, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedLiveReserveNoTimePresenter feedLiveReserveNoTimePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedLiveReserveNoTimePresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (obj instanceof String) {
            ((List) aLambdaS924S0100000_40.l0).add(obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = (FamiliarRecommendUsersDialog) aLambdaS924S0100000_40.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = (FamiliarRecommendUsersDialog) aLambdaS924S0100000_40.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = (FamiliarRecommendUsersDialog) aLambdaS924S0100000_40.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = (FamiliarRecommendUsersDialog) aLambdaS924S0100000_40.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            ((AnonymousClass1424) aLambdaS924S0100000_40.l0).LIZ(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJJIFFI(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((AnonymousClass1417) aLambdaS924S0100000_40.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FooterListContainer footerListContainer = (FooterListContainer) aLambdaS924S0100000_40.l0;
        footerListContainer.LIZ(footerListContainer.LIZLLL, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aLambdaS924S0100000_40.l0).LLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FeedPreloadPresenter) aLambdaS924S0100000_40.l0).LLJZIJLIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1091230eOU it = (InterfaceC1091230eOU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedShareFragmentPanel) aLambdaS924S0100000_40.l0).V2 = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((InterfaceC202595148w) aLambdaS924S0100000_40.l0).LIZ(null, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FeedPreloadPresenter) aLambdaS924S0100000_40.l0).LLLFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC20197313tg interfaceC20197313tg = ((LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0).r;
        if (interfaceC20197313tg != null) {
            interfaceC20197313tg.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).vV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).vV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((C2193441AmB) aLambdaS924S0100000_40.l0).e.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PrepareData) aLambdaS924S0100000_40.l0).LJLL = 2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PrepareData) aLambdaS924S0100000_40.l0).LJLL = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PrepareData) aLambdaS924S0100000_40.l0).LJLL = 2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PrepareData) aLambdaS924S0100000_40.l0).LJLL = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((ColdBootAsyncControl) aLambdaS924S0100000_40.l0).LJIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((TrendsDetailAppendPlaylistViewModel) aLambdaS924S0100000_40.l0).Zk1(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((LottieGuide) aLambdaS924S0100000_40.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PlayletAdHandler) aLambdaS924S0100000_40.l0).LJI((C1919740zwn) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((KolFeedModel) aLambdaS924S0100000_40.l0).handleException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = (EcomFollowStoreFragment) aLambdaS924S0100000_40.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((BottomActionBarModule) aLambdaS924S0100000_40.l0).a.LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((BottomActionBarModule) aLambdaS924S0100000_40.l0).a.LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((BottomActionBarModule) aLambdaS924S0100000_40.l0).a.LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowFeedAidCacheRecallReportComponent) aLambdaS924S0100000_40.l0).LJIIZILJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).LJIJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowPageSkylightComponent) aLambdaS924S0100000_40.l0).LJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((C20206113v6) aLambdaS924S0100000_40.l0).LIZJ.onNext((Integer) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((C20206113v6) aLambdaS924S0100000_40.l0).LIZLLL.onNext((Integer) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(InterfaceC20076613aD interfaceC20076613aD, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC20076613aD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC20295814Mv interfaceC20295814Mv;
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.Refreshing && (interfaceC20295814Mv = ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIJZLJL().e) != null) {
            interfaceC20295814Mv.a8();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((InterfaceC20134313jW) aLambdaS924S0100000_40.l0).LJFF(BlockType.LoadMore, true);
        Disposable disposable = LoadMoreMonitor.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Triple<Integer, Integer, Integer> triple = (Triple) obj;
        MultiSegmentMaskView multiSegmentMaskViewLJJL = ((FeedBottomMaskPresenter) aLambdaS924S0100000_40.l0).LJJL();
        if (multiSegmentMaskViewLJJL != null) {
            if (!Intrinsics.areEqual(multiSegmentMaskViewLJJL.f, triple)) {
                multiSegmentMaskViewLJJL.invalidate();
            }
            multiSegmentMaskViewLJJL.f = triple;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJIJJ()) {
            ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJJIFFI(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = ((C202396141f) aLambdaS924S0100000_40.l0).LIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).getClass();
        if (C1115400f1T.LIZIZ()) {
            ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((AnonymousClass1417) aLambdaS924S0100000_40.l0).LJIILIIL(null);
        if (zBooleanValue) {
            C141G.LIZ("load more end --- fetch other biz data success");
        } else {
            C141G.LIZ("load more end --- fetch other biz data failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C202385140u c202385140u = (C202385140u) aLambdaS924S0100000_40.l0;
        if (c202385140u.a.LJ() && !C153700bc.LIZ) {
            c202385140u.a.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C14K7 c14k7 = ((C14K2) aLambdaS924S0100000_40.l0).LJIIZILJ;
        if (c14k7 != null) {
            c14k7.LIZ(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ActivityFeedItemList activityFeedItemList = (ActivityFeedItemList) obj;
        ((InterfaceC202595148w) aLambdaS924S0100000_40.l0).LIZ(activityFeedItemList.getItems(), activityFeedItemList.getEvent(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        View viewLLII;
        if (((Boolean) obj).booleanValue() && (viewLLII = ((MPFTabLandBackComponent) aLambdaS924S0100000_40.l0).LLII()) != null) {
            ((MPFTabLandBackComponent) aLambdaS924S0100000_40.l0).LLI(viewLLII, TabLandBackCloseReason.INVISIBLE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.LIZJ((Bundle) aLambdaS924S0100000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ListenAwemeCompilationActionPresenter listenAwemeCompilationActionPresenter = (ListenAwemeCompilationActionPresenter) aLambdaS924S0100000_40.l0;
        listenAwemeCompilationActionPresenter.k = 0L;
        listenAwemeCompilationActionPresenter.d0(listenAwemeCompilationActionPresenter.getView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.RefreshSuccess) {
            View view = ((TopDividerPresenter) aLambdaS924S0100000_40.l0).h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("divider");
                view = null;
            }
            ViewExtensionsKt.makeGone(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).uV();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ListenAwemeRefreshLayout listenAwemeRefreshLayout;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && (listenAwemeRefreshLayout = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).f) != null) {
            listenAwemeRefreshLayout.finishRefresh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ListenAwemeRefreshLayout listenAwemeRefreshLayout;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && (listenAwemeRefreshLayout = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).f) != null) {
            listenAwemeRefreshLayout.finishRefresh();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C2Feed c2Feed;
        if (((Boolean) obj).booleanValue() && (c2Feed = ((ListenAwemeListActivity) aLambdaS924S0100000_40.l0).c) != null) {
            c2Feed.doLoadError(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C1ADX c1adx = (C1ADX) obj;
        if (c1adx.LIZ() == RequestType.REFRESH) {
            ((C20295314Mq) aLambdaS924S0100000_40.l0).LLJZIJLIL();
        }
        if (!(c1adx instanceof C1ADF)) {
            ((C20295314Mq) aLambdaS924S0100000_40.l0).LLLFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            LiveOuterService.LLLLLLIL().syncAssetsList();
            ((LiveGiftPreDownloadComponent) aLambdaS924S0100000_40.l0).r = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (!Intrinsics.areEqual((Activity) obj, ((MLVInnerUgDynamicInsertComponent) aLambdaS924S0100000_40.l0).a.getActivityP())) {
            ((MLVInnerUgDynamicInsertComponent) aLambdaS924S0100000_40.l0).k = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C547260LRp it = (C547260LRp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DynamicInsertComponent dynamicInsertComponent = (DynamicInsertComponent) aLambdaS924S0100000_40.l0;
        if (!dynamicInsertComponent.d) {
            dynamicInsertComponent.LJJIJL(DynamicInsertTriggerTiming.FIRST_REFRESH);
            ((DynamicInsertComponent) aLambdaS924S0100000_40.l0).d = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.RefreshSuccess || status == RefreshStatus.RefreshFinish) {
            ((DynamicInsertComponent) aLambdaS924S0100000_40.l0).LJJIJL(DynamicInsertTriggerTiming.REFRESH_FINISH);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        AuthJumpThirdActivity.STATUS it = (AuthJumpThirdActivity.STATUS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AuthJumpThirdActivity) aLambdaS924S0100000_40.l0).confirmedQrCodeUrl(it.getValue(), ((AuthJumpThirdActivity) aLambdaS924S0100000_40.l0).getToken());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        AuthInfoV4Response authInfoV4Response = (AuthInfoV4Response) obj;
        Intrinsics.checkNotNullParameter(authInfoV4Response, "authInfoV4Response");
        ((AuthSilentViewModel) aLambdaS924S0100000_40.l0).i.postValue(authInfoV4Response);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Observable) aLambdaS924S0100000_40.l0).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(95), 66));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DaspBackgroundSignal daspBackgroundSignal = (DaspBackgroundSignal) aLambdaS924S0100000_40.l0;
        String strValueOf = String.valueOf(zBooleanValue);
        daspBackgroundSignal.getClass();
        C138D.LIZ("background", "bool", strValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((PrerenderControl) aLambdaS924S0100000_40.l0).LIZIZ = null;
        C20108113fI.LIZ("PrerenderControl", new ALambdaS870S0100000_39((PlaySessionV3) obj, 522));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no prerender session : ");
        sb.append(((PrerenderControl) aLambdaS924S0100000_40.l0).LIZIZ);
        C20108113fI.LIZIZ("PrerenderControl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        PrerenderControl prerenderControl = (PrerenderControl) aLambdaS924S0100000_40.l0;
        prerenderControl.LIZ.LIZ(prerenderControl.LIZIZ);
        ((PrerenderControl) aLambdaS924S0100000_40.l0).LIZIZ = (PlaySessionV3) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C20108113fI.LIZ("MultipleSessionRecycler", new ALambdaS870S0100000_39((PlaySessionV3) obj, 524));
        C20108113fI.LIZ("MultipleSessionRecycler", new ALambdaS871S0100000_40((MultipleSessionRecycler) aLambdaS924S0100000_40.l0, 229));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        PlaySessionV3 it = (PlaySessionV3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C20080413ap.LIZ(it, (PrepareData) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = ((NotificationAdapterV2) aLambdaS924S0100000_40.l0).z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        PlayletAdHandler playletAdHandler = (PlayletAdHandler) aLambdaS924S0100000_40.l0;
        if (num != null && num.intValue() == 1008611) {
            z = true;
        } else {
            z = false;
        }
        playletAdHandler.LJIIJ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((TrendsDetailAppendPlaylistViewModel) aLambdaS924S0100000_40.l0).Zk1(false);
        ((TrendsDetailAppendPlaylistViewModel) aLambdaS924S0100000_40.l0).f.postValue("目前无网络可用，请重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((BitRate) obj, (BitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((SimBitRate) obj, (SimBitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC200055139e it = (InterfaceC200055139e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(((OHRService$notifyPredictResult$1) aLambdaS924S0100000_40.l0).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).f == 0) {
            ((LiveData) ((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).c.getValue()).postValue(KolBottomPanelStyle.NONE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FeedCreateMusicPlaylistFragmentViewModel) aLambdaS924S0100000_40.l0).f.postValue(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        C1077100e1h.LIZ(textView, ((AppendLaterListenDisplayInfo) aLambdaS924S0100000_40.l0).getDefaultText(), null, 0, 0, 28);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C2CardContext it = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CardClickInterceptor) aLambdaS924S0100000_40.l0).LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        cacheLoader.LJIJI = true;
        cacheLoader.LJIILIIL = 2;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, true, false);
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LJJIIJ = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C2CardContext cardContext = (C2CardContext) obj;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        ((CardClickInterceptor) aLambdaS924S0100000_40.l0).LIZ(cardContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0).LIZJ.set(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(feedItemList);
        cacheLoader.LJJIJIIJIL(feedItemList, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((InterfaceC20134313jW) aLambdaS924S0100000_40.l0).LJFF(BlockType.LoadMore, true);
        Disposable disposable = com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.LoadMoreMonitor.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((InterfaceC20134313jW) aLambdaS924S0100000_40.l0).LJFF(BlockType.LoadMore, true);
        Disposable disposable = OfflineModeLoadMoreMonitor.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((BitRate) obj, (BitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((BitRate) obj, (BitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((BitRate) obj, (BitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((BitRate) obj, (BitRate) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.O0((BarrageMaskData) aLambdaS924S0100000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C202365140a it = (C202365140a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, (C202365140a) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C202365140a it = (C202365140a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, (C202365140a) aLambdaS924S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0).getClass();
        FollowFeedDetectUpdateComponent.LJIL(1, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FollowFeedDetectUpdateComponent followFeedDetectUpdateComponent = (FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0;
        followFeedDetectUpdateComponent.f = false;
        followFeedDetectUpdateComponent.g = false;
        followFeedDetectUpdateComponent.h = false;
        followFeedDetectUpdateComponent.i = false;
        followFeedDetectUpdateComponent.LJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Pair pair = (Pair) obj;
        C202380140p c202380140p = ((FollowPageFeedComponent) aLambdaS924S0100000_40.l0).f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        c202380140p.K9(((Boolean) pair.getFirst()).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        AnonymousClass1417 anonymousClass1417 = ((FollowPageSkylightComponent) aLambdaS924S0100000_40.l0).f9921m;
        if (anonymousClass1417 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass1417 = null;
        }
        anonymousClass1417.LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        AnonymousClass1417 anonymousClass1417 = ((FollowPageSkylightComponent) aLambdaS924S0100000_40.l0).f9921m;
        if (anonymousClass1417 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass1417 = null;
        }
        anonymousClass1417.LJIIJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(AdVideoBrandUIPresenter adVideoBrandUIPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = adVideoBrandUIPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        HangoutFeedListResponse it = (HangoutFeedListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HangoutFeedRequestParam) aLambdaS924S0100000_40.l0).updateResponseCnt(it.getCount());
        return HangoutFeedListResponseKt.LIZ(it, 0, AFLambdaS353S0000000_1.get$arr$(32), 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ALog.i(((TabLandGuideModule) aLambdaS924S0100000_40.l0).c, "because ECVideoViewHolder show, we hide ");
            ViewGroup viewGroupLJIL = ((TabLandGuideModule) aLambdaS924S0100000_40.l0).LJIL();
            Intrinsics.checkNotNullExpressionValue(viewGroupLJIL, "access$getItemViewContainer(...)");
            if (viewGroupLJIL.getVisibility() == 0) {
                ((TabLandGuideModule) aLambdaS924S0100000_40.l0).nc1(false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String str = (String) obj;
        if (str != null) {
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = (TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage tabs changelistener, tab = ");
            sb.append(str);
            tabLandGuideVideoViewHolder.LJLLI(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(str, ((TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0).w4) && ((TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0).o4.getVisibility() == 0) {
                ((TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0).LJLLILLLL(false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ALog.i("TabLandGuideVideoViewHolder", "because ECVideoViewHolder show, we hide ");
            ViewGroup viewGroup = ((TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0).o4;
            Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getItemViewContainer$p(...)");
            if (viewGroup.getVisibility() == 0) {
                ((TabLandGuideVideoViewHolder) aLambdaS924S0100000_40.l0).LJLLILLLL(false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.RefreshSuccess) {
            C539701wm c539701wm = (C539701wm) ((CardClickInterceptor) aLambdaS924S0100000_40.l0).LJ.getValue();
            c539701wm.getClass();
            c539701wm.a.remove("group_card_clicked");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean value;
        C395500FVx<Boolean> c395500FVx;
        C20292414Ln c20292414Ln = (C20292414Ln) aLambdaS924S0100000_40.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableUseUnread observe ");
        sb.append((Boolean) obj);
        C105Y.LIZ(c20292414Ln, StringBuilderCache.release(sb));
        C20292414Ln c20292414Ln2 = (C20292414Ln) aLambdaS924S0100000_40.l0;
        StaggeredFeedRequestVM staggeredFeedRequestVM = c20292414Ln2.L;
        if (staggeredFeedRequestVM != null && (c395500FVx = staggeredFeedRequestVM.k) != null) {
            value = c395500FVx.getValue();
        } else {
            value = null;
        }
        c20292414Ln2.A.LIZ.LIZ = !C0G0D.LIZLLL(value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        long j;
        Pair pair = (Pair) obj;
        final FollowSkyLightUnreadBiz followSkyLightUnreadBiz = (FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
        if (zBooleanValue) {
            if (followSkyLightUnreadBiz.LJI) {
                Runnable runnable = new Runnable() { // from class: X.142G
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        followSkyLightUnreadBiz.LJJI();
                    }
                };
                if (zBooleanValue2) {
                    j = 700;
                } else {
                    j = 500;
                }
                ThreadUtils.LIZJ(j, runnable);
            }
        } else {
            followSkyLightUnreadBiz.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZIZ.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZJ.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZJ.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZIZ.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJFF.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZLLL.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LIZLLL.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJFF.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJI.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJ.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJ.setValue(bool);
        } else {
            ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS924S0100000_40.l0).LJI.setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Aweme aweme = (Aweme) obj;
        LongVideoOperator longVideoOperator = (LongVideoOperator) aLambdaS924S0100000_40.l0;
        FeedShareHostRecommendModel feedShareHostRecommendModel = longVideoOperator.LJFF;
        feedShareHostRecommendModel.mIsLoading = false;
        if (aweme != null) {
            feedShareHostRecommendModel.LJJ(aweme);
            longVideoOperator.LJ.onSuccess();
        }
        if (((LongVideoOperator) aLambdaS924S0100000_40.l0).LJIIIIZZ() || aweme == null) {
            ((LongVideoOperator) aLambdaS924S0100000_40.l0).LJIIIZ(4, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedShareHostRecommendModel feedShareHostRecommendModel = ((LongVideoOperator) aLambdaS924S0100000_40.l0).LJFF;
        feedShareHostRecommendModel.mIsLoading = false;
        feedShareHostRecommendModel.LJJ((Aweme) obj);
        ((LongVideoOperator) aLambdaS924S0100000_40.l0).LJ.onSuccess();
        if (((LongVideoOperator) aLambdaS924S0100000_40.l0).LJIIIIZZ()) {
            ((LongVideoOperator) aLambdaS924S0100000_40.l0).LJIIIZ(4, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Integer num;
        Integer num2;
        BizMsgSynchronizer bizMsgSynchronizer;
        C403450Fl6 c403450Fl6 = (C403450Fl6) obj;
        ((FeedShareFragment) aLambdaS924S0100000_40.l0).TV().getClass();
        if (c403450Fl6 != null && (num = c403450Fl6.LIZ) != null && num.intValue() == 1 && (num2 = c403450Fl6.LIZIZ) != null && num2.intValue() == 2 && (bizMsgSynchronizer = AnonymousClass1477.f4143m) != null) {
            bizMsgSynchronizer.LJIIJ(new C202558147l(null, null, Boolean.TRUE, 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        CustomizedUISeekBar customizedUISeekBar;
        CustomizedUISeekBar customizedUISeekBar2;
        if (((Boolean) obj).booleanValue()) {
            C1681580tkf c1681580tkf = ((FeedShareFragment) aLambdaS924S0100000_40.l0).y.LIZIZ;
            if (c1681580tkf != null && (customizedUISeekBar2 = c1681580tkf.a) != null) {
                C2128408Fj.LIZ(customizedUISeekBar2.getAlpha(), 0.0f, customizedUISeekBar2);
            }
        } else {
            C1681580tkf c1681580tkf2 = ((FeedShareFragment) aLambdaS924S0100000_40.l0).y.LIZIZ;
            if (c1681580tkf2 != null && (customizedUISeekBar = c1681580tkf2.a) != null) {
                C2128408Fj.LIZ(0.0f, 1.0f, customizedUISeekBar);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent = (C2FeedQuestionnaireComponent) aLambdaS924S0100000_40.l0;
        c2FeedQuestionnaireComponent.b = zBooleanValue;
        if (zBooleanValue) {
            c2FeedQuestionnaireComponent.c = System.currentTimeMillis();
            C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent2 = (C2FeedQuestionnaireComponent) aLambdaS924S0100000_40.l0;
            if (c2FeedQuestionnaireComponent2.e != null) {
                long j = c2FeedQuestionnaireComponent2.d;
                if (j >= 0) {
                    Lazy lazy = QuestionHandler.LIZ;
                    ((Handler) QuestionHandler.LIZ.getValue()).postDelayed(new C13DU(c2FeedQuestionnaireComponent2), j);
                }
            }
        } else {
            c2FeedQuestionnaireComponent.c = 0L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Aweme aweme;
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.RefreshFinish) {
            C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent = (C2FeedQuestionnaireComponent) aLambdaS924S0100000_40.l0;
            c2FeedQuestionnaireComponent.f = false;
            if (c2FeedQuestionnaireComponent.g && (aweme = c2FeedQuestionnaireComponent.e) != null) {
                c2FeedQuestionnaireComponent.LJJIIJZLJL(aweme);
            }
        } else {
            ((C2FeedQuestionnaireComponent) aLambdaS924S0100000_40.l0).f = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        build.LJIILJJIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        build.LJIILJJIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJI();
        ((C13TW) aLambdaS924S0100000_40.l0).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) aLambdaS924S0100000_40.l0).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) ((InterfaceC20076613aD) aLambdaS924S0100000_40.l0)).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        build.LJIILJJIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJI();
        ((C13TW) aLambdaS924S0100000_40.l0).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) aLambdaS924S0100000_40.l0).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJI();
        ((C13TW) aLambdaS924S0100000_40.l0).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) aLambdaS924S0100000_40.l0).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$155(kotlin.jvm.internal.ALambdaS924S0100000_40 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet r6 = (com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet) r6
            java.lang.Object r6 = r5.l0
            com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem r6 = (com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem) r6
            io.reactivex.SingleEmitter<java.lang.Boolean> r5 = r6.g
            if (r5 == 0) goto L2a
            java.lang.Long r4 = r6.h
            r3 = 0
            if (r4 == 0) goto L2d
            long r1 = r4.longValue()
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r6.i
            if (r0 == 0) goto L2d
            boolean r1 = r0.Ql1(r1)
            r0 = 1
            if (r1 != r0) goto L2d
            long r0 = r4.longValue()
            r6.LIZJ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.onSuccess(r0)
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.onSuccess(r1)
            io.reactivex.SingleEmitter<java.lang.Boolean> r0 = r6.g
            if (r0 == 0) goto L39
            r0.onSuccess(r1)
        L39:
            r6.g = r3
            r6.h = r3
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$155(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ProfileGuideComponent profileGuideComponent = (ProfileGuideComponent) aLambdaS924S0100000_40.l0;
        profileGuideComponent.e = (AddToProfileApi.Response) obj;
        Lazy<Keva> lazy = ProfileGuideComponent.f;
        int i = C20192713sw.LIZ().getInt("enter_time", 0) + 1;
        C20192713sw.LIZ().storeInt("enter_time", i);
        if (i == 3) {
            profileGuideComponent.LJIIIIZZ(ProfileGuideComponent.GuideEntrance.THIRD_TIME);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).getClass();
        } else {
            ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).getClass();
            Lazy<Keva> lazy = ProfileGuideComponent.f;
            boolean z = C20192713sw.LIZ().getBoolean("first_entered_background_back", true);
            C20192713sw.LIZ().storeBoolean("first_entered_background_back", false);
            if (z) {
                ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).LJIIIIZZ(ProfileGuideComponent.GuideEntrance.FIRST_BACK);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE)) {
            LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = (LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0;
            if (lACompilationBaseScrollPresenter.f10981m == 0) {
                lACompilationBaseScrollPresenter.f10981m = -1;
                C0YTX c0ytx = (C0YTX) lACompilationBaseScrollPresenter.u.getValue();
                if (c0ytx != null && (mutableLiveData = c0ytx.b) != null) {
                    mutableLiveData.setValue(Integer.valueOf(((LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0).f10981m));
                }
                ((LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0).e0(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE)) {
            LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = (LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0;
            if (lACompilationBaseScrollPresenter.f10981m == 1) {
                lACompilationBaseScrollPresenter.f10981m = -1;
                C0YTX c0ytx = (C0YTX) lACompilationBaseScrollPresenter.u.getValue();
                if (c0ytx != null && (mutableLiveData = c0ytx.b) != null) {
                    mutableLiveData.setValue(Integer.valueOf(((LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0).f10981m));
                }
                ((LACompilationBaseScrollPresenter) aLambdaS924S0100000_40.l0).e0(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ListenAwemeSeekBar listenAwemeSeekBar = ((LABaseSeekBarPresenter) aLambdaS924S0100000_40.l0).q;
            if (listenAwemeSeekBar != null) {
                listenAwemeSeekBar.setEnabled(false);
            }
            ((LABaseSeekBarPresenter) aLambdaS924S0100000_40.l0).o0(true, false);
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ListenAwemeSeekBar listenAwemeSeekBar2 = ((LABaseSeekBarPresenter) aLambdaS924S0100000_40.l0).q;
            if (listenAwemeSeekBar2 != null) {
                listenAwemeSeekBar2.setEnabled(true);
            }
            ((LABaseSeekBarPresenter) aLambdaS924S0100000_40.l0).k0();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C0ME2 event = (C0ME2) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (((DynamicInsertComponent) aLambdaS924S0100000_40.l0).c && (!event.LIZ.isEmpty())) {
            ((DynamicInsertComponent) aLambdaS924S0100000_40.l0).LJJIJL(DynamicInsertTriggerTiming.NEW_RESPONSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(final ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        final C134O result = (C134O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C137A c137a = ((PowerSubScorePredictManager) aLambdaS924S0100000_40.l0).LIZIZ;
        if (c137a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        C0ITX.LIZ(c137a.LIZIZ, new Runnable() { // from class: X.137E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fFloatValue;
                PowerSubScorePredictManager powerSubScorePredictManager = (PowerSubScorePredictManager) this.a.l0;
                C134O c134o = result;
                powerSubScorePredictManager.getClass();
                int i = c134o.LIZ;
                if (i == 0) {
                    float f = c134o.LIZIZ;
                    float fAverageOfFloat = 0.0f;
                    if (f > 0.0f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("power score, updateValues: value=");
                        sb.append(f);
                        sb.append('}');
                        StringBuilderCache.release(sb);
                        powerSubScorePredictManager.LJFF = f;
                        float size = powerSubScorePredictManager.LJI.size() * powerSubScorePredictManager.LJII;
                        powerSubScorePredictManager.LJI.add(Float.valueOf(f));
                        int size2 = powerSubScorePredictManager.LJI.size();
                        C137A c137a2 = powerSubScorePredictManager.LIZIZ;
                        if (c137a2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (size2 > c137a2.LIZJ) {
                            Float fRemoveFirst = powerSubScorePredictManager.LJI.removeFirst();
                            Intrinsics.checkNotNullExpressionValue(fRemoveFirst, "historyValues.removeFirst()");
                            fFloatValue = fRemoveFirst.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        C137A c137a3 = powerSubScorePredictManager.LIZIZ;
                        if (c137a3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (c137a3.LJ > 0) {
                            int size3 = powerSubScorePredictManager.LJI.size();
                            if (size3 > 0) {
                                fAverageOfFloat = ((size + f) - fFloatValue) / size3;
                            }
                        } else {
                            LinkedList<Float> linkedList = powerSubScorePredictManager.LJI;
                            C137A c137a4 = powerSubScorePredictManager.LIZIZ;
                            if (c137a4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(CollectionsKt___CollectionsKt.take(linkedList, c137a4.LIZJ));
                        }
                        powerSubScorePredictManager.LJII = fAverageOfFloat;
                        float f2 = powerSubScorePredictManager.LJIIIIZZ;
                        int i2 = powerSubScorePredictManager.LJIIJJI;
                        float f3 = (f2 * i2) + f;
                        int i3 = i2 + 1;
                        powerSubScorePredictManager.LJIIJJI = i3;
                        powerSubScorePredictManager.LJIIIIZZ = f3 / i3;
                        C137A c137a5 = powerSubScorePredictManager.LIZIZ;
                        if (c137a5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (i3 >= c137a5.LIZLLL * 2) {
                            if (powerSubScorePredictManager.LJIIJ > 1.0E-4f) {
                                int i4 = powerSubScorePredictManager.LJIIJJI;
                                C137A c137a6 = powerSubScorePredictManager.LIZIZ;
                                if (c137a6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                int i5 = i4 - c137a6.LIZLLL;
                                float f4 = powerSubScorePredictManager.LJIIIIZZ * powerSubScorePredictManager.LJIIJJI;
                                float f5 = powerSubScorePredictManager.LJIIJ;
                                if (powerSubScorePredictManager.LIZIZ == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                powerSubScorePredictManager.LJIIIIZZ = (f4 - (f5 * r0.LIZLLL)) / i5;
                            }
                            int i6 = powerSubScorePredictManager.LJIIJJI;
                            C137A c137a7 = powerSubScorePredictManager.LIZIZ;
                            if (c137a7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            powerSubScorePredictManager.LJIIJJI = i6 - c137a7.LIZLLL;
                            powerSubScorePredictManager.LJIIJ = powerSubScorePredictManager.LJIIIIZZ;
                        }
                        powerSubScorePredictManager.LIZ().storeFloat("power_instant_value", powerSubScorePredictManager.LJFF);
                        LinkedList<Float> linkedList2 = powerSubScorePredictManager.LJI;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList2, 10));
                        Iterator<Float> it = linkedList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(String.valueOf(it.next().floatValue()));
                        }
                        Keva kevaLIZ = powerSubScorePredictManager.LIZ();
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array != null) {
                            kevaLIZ.storeStringArray("power_recently_pool", (String[]) array);
                            powerSubScorePredictManager.LIZ().storeFloat("power_recently_value", powerSubScorePredictManager.LJII);
                            powerSubScorePredictManager.LIZ().storeFloat("power_stable_value_v2", powerSubScorePredictManager.LJIIIIZZ);
                            powerSubScorePredictManager.LIZ().storeFloat("power_old_stable_value_v2", powerSubScorePredictManager.LJIIJ);
                            powerSubScorePredictManager.LIZ().storeInt("power_stable_combined_count_v2", powerSubScorePredictManager.LJIIJJI);
                            C134M c134m = new C134M(powerSubScorePredictManager.LJFF, powerSubScorePredictManager.LJII, powerSubScorePredictManager.LJIIIZ);
                            powerSubScorePredictManager.LIZLLL = c134m;
                            C137H c137h = powerSubScorePredictManager.LIZ;
                            if (c137h != null) {
                                Intrinsics.checkNotNull(c134m);
                                c137h.LIZIZ(c134m);
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                C137H c137h2 = powerSubScorePredictManager.LIZ;
                if (c137h2 != null) {
                    c137h2.LIZ(i);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(final ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        final C134O result = (C134O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C137B c137b = ((PredictManager) aLambdaS924S0100000_40.l0).LIZIZ;
        if (c137b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        C0ITX.LIZ(c137b.LIZIZ, new Runnable() { // from class: X.137F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fFloatValue;
                PredictManager predictManager = (PredictManager) this.a.l0;
                C134O c134o = result;
                predictManager.getClass();
                int i = c134o.LIZ;
                if (i == 0) {
                    float f = c134o.LIZIZ;
                    float fAverageOfFloat = 0.0f;
                    if (f > 0.0f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateValues: value=");
                        sb.append(f);
                        sb.append(", calType:");
                        C137B c137b2 = predictManager.LIZIZ;
                        if (c137b2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        sb.append(c137b2.LJ);
                        StringBuilderCache.release(sb);
                        predictManager.LJFF = f;
                        float size = predictManager.LJI.size() * predictManager.LJII;
                        predictManager.LJI.add(Float.valueOf(f));
                        int size2 = predictManager.LJI.size();
                        C137B c137b3 = predictManager.LIZIZ;
                        if (c137b3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (size2 > c137b3.LIZJ) {
                            Float fRemoveFirst = predictManager.LJI.removeFirst();
                            Intrinsics.checkNotNullExpressionValue(fRemoveFirst, "historyValues.removeFirst()");
                            fFloatValue = fRemoveFirst.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        C137B c137b4 = predictManager.LIZIZ;
                        if (c137b4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (c137b4.LJ > 0) {
                            int size3 = predictManager.LJI.size();
                            if (size3 > 0) {
                                fAverageOfFloat = ((size + f) - fFloatValue) / size3;
                            }
                        } else {
                            LinkedList<Float> linkedList = predictManager.LJI;
                            C137B c137b5 = predictManager.LIZIZ;
                            if (c137b5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(CollectionsKt___CollectionsKt.take(linkedList, c137b5.LIZJ));
                        }
                        predictManager.LJII = fAverageOfFloat;
                        float f2 = predictManager.LJIIIIZZ;
                        int i2 = predictManager.LJIIJJI;
                        float f3 = (f2 * i2) + f;
                        int i3 = i2 + 1;
                        predictManager.LJIIJJI = i3;
                        predictManager.LJIIIIZZ = f3 / i3;
                        C137B c137b6 = predictManager.LIZIZ;
                        if (c137b6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                        }
                        if (i3 >= c137b6.LIZLLL * 2) {
                            if (predictManager.LJIIJ > 1.0E-4f) {
                                int i4 = predictManager.LJIIJJI;
                                C137B c137b7 = predictManager.LIZIZ;
                                if (c137b7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                int i5 = i4 - c137b7.LIZLLL;
                                float f4 = predictManager.LJIIIIZZ * predictManager.LJIIJJI;
                                float f5 = predictManager.LJIIJ;
                                if (predictManager.LIZIZ == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                predictManager.LJIIIIZZ = (f4 - (f5 * r0.LIZLLL)) / i5;
                            }
                            int i6 = predictManager.LJIIJJI;
                            C137B c137b8 = predictManager.LIZIZ;
                            if (c137b8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            predictManager.LJIIJJI = i6 - c137b8.LIZLLL;
                            predictManager.LJIIJ = predictManager.LJIIIIZZ;
                        }
                        predictManager.LIZ().storeFloat("instant_value", predictManager.LJFF);
                        LinkedList<Float> linkedList2 = predictManager.LJI;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList2, 10));
                        Iterator<Float> it = linkedList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(String.valueOf(it.next().floatValue()));
                        }
                        Keva kevaLIZ = predictManager.LIZ();
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array != null) {
                            kevaLIZ.storeStringArray("recently_pool", (String[]) array);
                            predictManager.LIZ().storeFloat("recently_value", predictManager.LJII);
                            predictManager.LIZ().storeFloat("stable_value_v2", predictManager.LJIIIIZZ);
                            predictManager.LIZ().storeFloat("old_stable_value_v2", predictManager.LJIIJ);
                            predictManager.LIZ().storeInt("stable_combined_count_v2", predictManager.LJIIJJI);
                            C987680bhT c987680bhT = new C987680bhT(new C134M(predictManager.LJFF, predictManager.LJII, predictManager.LJIIIZ));
                            predictManager.LIZLLL = c987680bhT;
                            C137G c137g = predictManager.LIZ;
                            if (c137g != null) {
                                Intrinsics.checkNotNull(c987680bhT);
                                c137g.LIZIZ(c987680bhT);
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                C137G c137g2 = predictManager.LIZ;
                if (c137g2 != null) {
                    c137g2.LIZ(i);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        C20779816Cz c20779816Cz = (C20779816Cz) aLambdaS924S0100000_40.l0;
        c20779816Cz.k = false;
        List<InterfaceC410620Fwf> list = c20779816Cz.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    if (th instanceof Exception) {
                        exc = (Exception) th;
                    } else {
                        exc = null;
                    }
                    interfaceC410620Fwf.onFailed(exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        AdBonusTagComponent adBonusTagComponent = (AdBonusTagComponent) aLambdaS924S0100000_40.l0;
        adBonusTagComponent.getClass();
        AdOpenUtilsService.LIZ().LJIIIIZZ(adBonusTagComponent.a.getAweme(), "homepage_hot");
        CommercializeFeedDependImpl.LJFF().LIZLLL(adBonusTagComponent.a.getContext(), adBonusTagComponent.a.getAweme(), adBonusTagComponent.a.LIZLLL(), iIntValue, adBonusTagComponent.a.LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C439101gY c439101gY = (C439101gY) obj;
        if (c439101gY.LIZJ() == 0) {
            ((C14BI) aLambdaS924S0100000_40.l0).a.postValue(c439101gY);
        } else {
            PitayaInsertResultMobEvent pitayaInsertResultMobEvent = new PitayaInsertResultMobEvent();
            pitayaInsertResultMobEvent.LJJI("error_code", "102");
            pitayaInsertResultMobEvent.post();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zContains;
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> forbiddenGears = ((Filter) aLambdaS924S0100000_40.l0).getForbiddenGears();
        if (forbiddenGears != null) {
            zContains = forbiddenGears.contains(String.valueOf(it.getQualityType()));
        } else {
            zContains = false;
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zContains;
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> allowGears = ((Filter) aLambdaS924S0100000_40.l0).getAllowGears();
        if (allowGears != null) {
            zContains = allowGears.contains(String.valueOf(it.getQualityType()));
        } else {
            zContains = true;
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<FilterGroup> forbiddenGroup = ((Filter) aLambdaS924S0100000_40.l0).getForbiddenGroup();
        boolean zIsMatch = false;
        if (forbiddenGroup != null) {
            for (FilterGroup filterGroup : forbiddenGroup) {
                if (!zIsMatch) {
                    zIsMatch = filterGroup.isMatch(it);
                }
            }
        }
        return Boolean.valueOf(!zIsMatch);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$218(kotlin.jvm.internal.ALambdaS924S0100000_40 r3, java.lang.Object r4) {
        /*
            X.13NO r4 = (X.C13NO) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.simkit.impl.bitrateselector.Filter r0 = (com.ss.android.ugc.aweme.simkit.impl.bitrateselector.Filter) r0
            java.util.List r0 = r0.getAllowGroup()
            r3 = 0
            if (r0 == 0) goto L3a
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.simkit.impl.bitrateselector.FilterGroup r1 = (com.ss.android.ugc.aweme.simkit.impl.bitrateselector.FilterGroup) r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L16
            boolean r0 = r1.isMatch(r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            goto L16
        L33:
            if (r3 == 0) goto L3a
            boolean r0 = r3.booleanValue()
            goto L3b
        L3a:
            r0 = 1
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$218(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            if (!RewardDrawGuidanceShowAb.INSTANCE.getValue()) {
                ((AdDetailFeedGuidePresenter) aLambdaS924S0100000_40.l0).U();
            }
        } else {
            C20188813sJ c20188813sJ = ((AdDetailFeedGuidePresenter) aLambdaS924S0100000_40.l0).a;
            if (c20188813sJ != null) {
                c20188813sJ.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = ((AdVideoBrandUIPresenter) aLambdaS924S0100000_40.l0).d;
            if (view != null) {
                C145T.LIZIZ(view);
            }
        } else {
            View view2 = ((AdVideoBrandUIPresenter) aLambdaS924S0100000_40.l0).d;
            if (view2 != null) {
                C145T.LIZ(view2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bf9).show();
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        HangoutInnerCacheManager.LJ = false;
        ((HangoutFeedRequestParam) aLambdaS924S0100000_40.l0).updateRequestEndTime();
        HangoutFeedRequestParam requestParam = (HangoutFeedRequestParam) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Task.callInBackground(new ACallableS33S0201000_40(1, requestParam, (Throwable) obj, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C1EWD.LIZ("liveAppointmentReserveNums", (Throwable) obj);
        DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bf9).show();
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C14IN it = (C14IN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C09DR c09drLIZIZ = ((VideoPlayerPresenter) aLambdaS924S0100000_40.l0).LIZIZ();
        if (c09drLIZIZ != null && c09drLIZIZ.isPlaying()) {
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aLambdaS924S0100000_40.l0;
            videoPlayerPresenter.r = true;
            C09DR c09drLIZIZ2 = videoPlayerPresenter.LIZIZ();
            if (c09drLIZIZ2 != null) {
                c09drLIZIZ2.pause();
            }
            ((VideoPlayerPresenter) aLambdaS924S0100000_40.l0).LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJJJL(0);
        build.setMute(true);
        build.setSpeed(1.0f);
        build.setLoop(true);
        if (!((C2RecommendPlayableHolder) aLambdaS924S0100000_40.l0).H) {
            build.LJIILJJIL(true);
        } else {
            build.LJJIIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ECKolVideoListResponse eCKolVideoListResponse = (ECKolVideoListResponse) obj;
        if (eCKolVideoListResponse != null) {
            FeedItemList feedItemList = new FeedItemList();
            feedItemList.setItems(eCKolVideoListResponse.LIZLLL());
            feedItemList.status_code = eCKolVideoListResponse.getStatusCode();
            feedItemList.setHasMore(eCKolVideoListResponse.LIZ() ? 1 : 0);
            C1008460cEz.LIZIZ().LIZ(((KolFeedModel) aLambdaS924S0100000_40.l0).mHandler, new ACallableS392S0100000_4(feedItemList, 8), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        HangoutFeedListResponse it = (HangoutFeedListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setReqParam((HangoutFeedRequestParam) aLambdaS924S0100000_40.l0);
        it.setSourceType(((HangoutFeedRequestParam) aLambdaS924S0100000_40.l0).getSourceType());
        it.setLocalTime(System.currentTimeMillis());
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FeedItemList feedItemList = (FeedItemList) obj;
        OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        if (cacheLoader.LJJIIJ == 1) {
            Intrinsics.checkNotNull(feedItemList);
            cacheLoader.LJJIJIIJIL(feedItemList, false, false);
        } else {
            Intrinsics.checkNotNull(feedItemList);
            cacheLoader.LJJIJIIJIL(feedItemList, true, false);
        }
        OfflineModeCacheVideoManager.CacheLoader cacheLoader2 = (OfflineModeCacheVideoManager.CacheLoader) aLambdaS924S0100000_40.l0;
        cacheLoader2.LJJIIJ++;
        cacheLoader2.LJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            RelativeLayout relativeLayout = ((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).g;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
        } else {
            RelativeLayout relativeLayout2 = ((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).g;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C202365140a it = (C202365140a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        FeedCreateStatisticsHelper feedCreateStatisticsHelper = FeedCreateStatisticsHelper.LIZ;
        Fragment fragment = (Fragment) aLambdaS924S0100000_40.l0;
        feedCreateStatisticsHelper.getClass();
        sb.append(FeedCreateStatisticsHelper.LIZIZ(fragment));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).LJIJ(true);
        FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate = ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).e;
        if (followFeedLastReadViewDelegate != null) {
            followFeedLastReadViewDelegate.LIZIZ(false);
        }
        FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate2 = ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).e;
        if (followFeedLastReadViewDelegate2 != null) {
            followFeedLastReadViewDelegate2.LJFF = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean z = true;
        FollowSkylightRefreshStatusAndAction followSkylightRefreshStatusAndAction = new FollowSkylightRefreshStatusAndAction(1);
        if (((Triple) obj).getThird() != RefreshTrigger.BY_OTHER_GROUP) {
            z = false;
        }
        followSkylightRefreshStatusAndAction.forceForbiddenShowSkylight = z;
        FollowPageSkylightComponent followPageSkylightComponent = (FollowPageSkylightComponent) aLambdaS924S0100000_40.l0;
        followPageSkylightComponent.q.LJ(followPageSkylightComponent.LJIILIIL(), followSkylightRefreshStatusAndAction, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(OfflineModeUIExt offlineModeUIExt, int i) {
        super(1);
        this.$t = i;
        this.l0 = offlineModeUIExt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String str = (String) obj;
        if (str != null) {
            TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aLambdaS924S0100000_40.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage tabs changelistener tab = ");
            sb.append(str);
            tabLandGuideModule.LJJII(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(str, ((TabLandGuideModule) aLambdaS924S0100000_40.l0).q) && ((TabLandGuideModule) aLambdaS924S0100000_40.l0).LJIL().getVisibility() == 0) {
                ((TabLandGuideModule) aLambdaS924S0100000_40.l0).nc1(false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        long jLongValue;
        Long l;
        BaseResponse baseResponse = (BaseResponse) obj;
        ArrayList<Long> value = FeedLiveReserveNoTimePresenter.Q.getValue();
        Aweme awemeLJJIJLIJ = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (l = awemeLJJIJLIJ.authorUserId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        value.add(Long.valueOf(jLongValue));
        if (baseResponse.status_code == 0) {
            ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJJJLL();
            LiveAppointmentDetail liveAppointmentDetailLJJL = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJL();
            if (liveAppointmentDetailLJJL != null) {
                liveAppointmentDetailLJJL.status = 1L;
            }
            ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJJJLI();
            DmtToast.makeNeutralToast(((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bfc).show();
        }
        ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        LifecycleOwner lifecycleOwner;
        C1025120cfr c1025120cfr;
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        if (((Boolean) ViewLeakFixV4.LIZ.getValue()).booleanValue()) {
            FamiliarRecommendTagHandler familiarRecommendTagHandler = (FamiliarRecommendTagHandler) aLambdaS924S0100000_40.l0;
            VideoItemParams videoItemParams = familiarRecommendTagHandler.LJIIJ;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                build.LIZ = c1025120cfr;
            } else {
                Object obj2 = familiarRecommendTagHandler.LIZ;
                if (obj2 instanceof LifecycleOwner) {
                    lifecycleOwner = (LifecycleOwner) obj2;
                } else {
                    lifecycleOwner = null;
                }
                build.LIZ = lifecycleOwner;
            }
        } else {
            Object obj3 = ((FamiliarRecommendTagHandler) aLambdaS924S0100000_40.l0).LIZ;
            if (obj3 instanceof LifecycleOwner) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                build.LIZ = (LifecycleOwner) obj3;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Disposable disposableSubscribe;
        AnonymousClass1422 anonymousClass1422;
        AnonymousClass1422 anonymousClass14222;
        FollowSkyLightLiveBiz followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS924S0100000_40.l0;
        C202396141f c202396141f = followSkyLightLiveBiz.LIZ;
        boolean zLIZ = false;
        if (c202396141f == null || (anonymousClass14222 = c202396141f.LIZJ) == null || !anonymousClass14222.LIZ()) {
            Map map = MapsKt__MapsKt.toMap(followSkyLightLiveBiz.LJI);
            if (!map.isEmpty()) {
                C202396141f c202396141f2 = followSkyLightLiveBiz.LIZ;
                if (c202396141f2 != null && (anonymousClass1422 = c202396141f2.LIZJ) != null) {
                    zLIZ = anonymousClass1422.LIZ();
                }
                C141A c141a = new C141A(new FollowSkylightRefreshStatusAndAction(8), null, null, zLIZ, null, 0L, 222);
                Observable<C141T> observableLJIIJJI = followSkyLightLiveBiz.LJIIJJI(c141a);
                if (observableLJIIJJI != null && (disposableSubscribe = observableLJIIJJI.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS263S0300000_40(followSkyLightLiveBiz, (FollowSkyLightLiveBiz) c141a, (C141A) map, (Map<String, AnonymousClass1421>) 10), 45), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(343), 45))) != null) {
                    followSkyLightLiveBiz.LJ.add(disposableSubscribe);
                }
            }
            ((LinkedHashMap) followSkyLightLiveBiz.LJI).clear();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$124(kotlin.jvm.internal.ALambdaS924S0100000_40 r5, java.lang.Object r6) {
        /*
            X.141T r6 = (X.C141T) r6
            java.lang.Object r4 = r6.LIZIZ
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp r4 = (com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp) r4
            java.lang.Throwable r0 = r4.h
            if (r0 != 0) goto L50
            boolean r0 = X.AnonymousClass1428.LIZIZ(r4)
            if (r0 == 0) goto L45
            java.lang.Object r3 = r5.l0
            com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz r3 = (com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz) r3
            X.141Y r2 = new X.141Y
            r2.<init>()
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz r1 = (com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz) r1
            r0 = 12
            r2.LIZ = r0
            boolean r0 = r1.LJIJJ()
            if (r0 == 0) goto L43
            boolean r0 = r1.LJIJJLI(r4)
            if (r0 == 0) goto L43
            boolean r0 = r1.LJI
            if (r0 != 0) goto L43
            r0 = 1
        L36:
            r4.i = r0
            r2.LIZJ = r4
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            r3.LIZJ = r0
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            r0 = 0
            goto L36
        L45:
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz r1 = (com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz) r1
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.LIZJ = r0
            goto L40
        L50:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz r0 = (com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz) r0
            r0.getClass()
            boolean r0 = X.C1115400f1T.LIZIZ()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz r1 = (com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz) r1
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.LIZJ = r0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$124(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C202480144l c202480144l = (C202480144l) aLambdaS924S0100000_40.l0;
        IRoomEventHub eventHub = c202480144l.i.getEventHub();
        if (Intrinsics.areEqual(eventHub.getFirstFrame().getValue(), Boolean.TRUE)) {
            c202480144l.onRenderFirstFrameEvent();
        }
        eventHub.getFirstFrame().observe(it, new AObjectS177S0100000_40(c202480144l, 54));
        eventHub.getPlayPrepared().observe(it, new AObjectS177S0100000_40(c202480144l, 55));
        eventHub.getVideoSizeChanged().observe(it, new AObjectS177S0100000_40(c202480144l, 56));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String aid = ((PlayingItemInfo) obj).LIZ.getAweme().getAid();
        if (aid != null) {
            Lazy<Keva> lazy = ProfileGuideComponent.f;
            ProfileGuideComponent.g.add(aid);
        }
        ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).getClass();
        if (ProfileGuideComponent.g.size() >= 10 && ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).LIZIZ().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            ((ProfileGuideComponent) aLambdaS924S0100000_40.l0).LJIIIIZZ(ProfileGuideComponent.GuideEntrance.TEN_VV);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C0MDZ.LIZ[status.ordinal()];
        if (i != 1) {
            if (i == 2) {
                PageReportPresenter pageReportPresenter = (PageReportPresenter) aLambdaS924S0100000_40.l0;
                if (pageReportPresenter.f7683m) {
                    pageReportPresenter.f7683m = false;
                    C1BTA.LIZIZ.LJFF("homepage_hangout", false, false);
                }
            }
        } else {
            ((C20295714Mu) ((PageReportPresenter) aLambdaS924S0100000_40.l0).j.getValue()).f = System.currentTimeMillis();
            PageReportPresenter pageReportPresenter2 = (PageReportPresenter) aLambdaS924S0100000_40.l0;
            if (pageReportPresenter2.f7683m) {
                pageReportPresenter2.f7683m = false;
                C1BTA.LIZIZ.LJFF("homepage_hangout", false, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (!BgPlayHeadsetOptConfig.LIZ() && ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).xV().LJI()) {
                ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).xV().LJIIJJI();
            }
        } else if (((ListenAwemeFragment) aLambdaS924S0100000_40.l0).xV().LJII()) {
            ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).xV().LJIIIZ("HeadsetStateDetector");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        RefreshState state;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE)) {
            ListenAwemeRefreshLayout listenAwemeRefreshLayout = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).f;
            if (listenAwemeRefreshLayout != null) {
                state = listenAwemeRefreshLayout.getState();
            } else {
                state = null;
            }
            if (state == RefreshState.Loading) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ListenAwemeFragment listenAwemeFragment = (ListenAwemeFragment) aLambdaS924S0100000_40.l0;
                long j = jElapsedRealtime - listenAwemeFragment.p;
                String str = listenAwemeFragment.zV().a.a;
                String str2 = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).zV().a.s;
                if (str2 == null) {
                    str2 = "";
                }
                C20139813kP.LJIIL(j, str, str2, "load_more", "immersive");
            }
            ListenAwemeRefreshLayout listenAwemeRefreshLayout2 = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).f;
            if (listenAwemeRefreshLayout2 != null) {
                listenAwemeRefreshLayout2.finishLoadMore();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean z;
        PlayingItemInfo playingItemInfo = (PlayingItemInfo) obj;
        if (playingItemInfo != null) {
            if (playingItemInfo.LIZJ != PlayingItemInfo.UpdateReason.COMPILATION_CHANGED) {
                PlayMethod playMethod = playingItemInfo.LIZIZ;
                boolean z2 = false;
                if (playMethod != PlayMethod.CLICK && playMethod != PlayMethod.AUTO) {
                    z = true;
                } else {
                    z = false;
                }
                ListenAwemePageAdapter listenAwemePageAdapter = ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).B;
                if (listenAwemePageAdapter != null) {
                    C20140813kZ item = playingItemInfo.LIZ;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Iterator<? extends C20140813kZ> it = listenAwemePageAdapter.d.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next(), item)) {
                                break;
                            }
                            i++;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        ViewPager2 viewPager2 = listenAwemePageAdapter.a;
                        if (z && !AppMonitor.INSTANCE.isAppBackground()) {
                            z2 = true;
                        }
                        viewPager2.setCurrentItem(iIntValue, z2);
                    }
                }
            }
            ((ListenAwemeFragment) aLambdaS924S0100000_40.l0).zV().x++;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Activity activity = (Activity) obj;
        if ((activity instanceof ListenAwemeActivityV2) && Intrinsics.areEqual(activity, ((ListenAwemeAppGroundHelper) aLambdaS924S0100000_40.l0).LIZ) && Intrinsics.areEqual(((ListenAwemeAppGroundHelper) aLambdaS924S0100000_40.l0).LJI.getValue(), Boolean.FALSE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Listen aweme activity resumed ");
            sb.append(activity);
            ALog.d("ListenAwemeAppGroundHelper", StringBuilderCache.release(sb));
            ((ListenAwemeAppGroundHelper) aLambdaS924S0100000_40.l0).LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C14MU event = (C14MU) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 1) {
            ((LoadCacheComponent) aLambdaS924S0100000_40.l0).getClass();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                LightenImageRequestBuilder lightenImageRequestBuilder = event.LIZIZ;
                lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilder.LJJJJI = "ml_first_feed_cache";
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C1B63 c1b63;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        C1B63 c1b632;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager2;
        C0M82 it = (C0M82) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PadLayoutManagerComponent) aLambdaS924S0100000_40.l0).b = it.LIZ;
        if (IPadUIService.LIZ.getInstance().LJ().LJIIIIZZ()) {
            C552020Le9 viewContext = ((PadLayoutManagerComponent) aLambdaS924S0100000_40.l0).LJIILIIL().getViewContext();
            if (viewContext != null && (c1b632 = viewContext.LIZ) != null && (recyclerView2 = c1b632.getRecyclerView()) != null && (layoutManager2 = recyclerView2.getLayoutManager()) != null) {
                layoutManager2.scrollToPosition(((PadLayoutManagerComponent) aLambdaS924S0100000_40.l0).b);
            }
        } else {
            C552020Le9 viewContext2 = ((PadLayoutManagerComponent) aLambdaS924S0100000_40.l0).LJIILIIL().getViewContext();
            if (viewContext2 != null && (c1b63 = viewContext2.LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                layoutManager.scrollToPosition(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        List<Aweme> list = (List) obj;
        HangoutInnerCacheManager.LJ = false;
        Intrinsics.checkNotNull(list);
        for (Aweme aweme : list) {
            HangoutClientExtra hangoutClientExtra = aweme.getHangoutClientExtra();
            if (hangoutClientExtra != null) {
                hangoutClientExtra.LJII(HangoutClientExtra.CacheType.INNER_CACHE_UNCONSUMED);
            }
            HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
            HangoutInnerCacheManager.LIZ().add(aweme);
        }
        ((HangoutFeedRequestParam) aLambdaS924S0100000_40.l0).updateRequestEndTime();
        HangoutFeedRequestParam requestParam = (HangoutFeedRequestParam) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Task.callInBackground(new ACallableS33S0201000_40(0, requestParam, (Throwable) null, 1));
        HangoutInnerCacheManager hangoutInnerCacheManager2 = HangoutInnerCacheManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request: cacheSize=");
        sb.append(HangoutInnerCacheManager.LIZ().size());
        C105Y.LIZ(hangoutInnerCacheManager2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String aid;
        Integer numValueOf;
        int iLJIIIZ;
        C20106213ez c20106213ez;
        C14IJ it = (C14IJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        Aweme aweme = ((VideoPlayerPresenter) aLambdaS924S0100000_40.l0).getAweme();
        Integer numValueOf2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aLambdaS924S0100000_40.l0;
            C09DR c09drLIZIZ = videoPlayerPresenter.LIZIZ();
            if (c09drLIZIZ != null) {
                numValueOf = Integer.valueOf((int) c09drLIZIZ.getCurrentPosition());
            } else {
                numValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePlayPosition   currentPos: ");
            sb.append(numValueOf);
            sb.append(", targetPos: ");
            Aweme aweme2 = videoPlayerPresenter.getAweme();
            if (aweme2 != null) {
                numValueOf2 = Integer.valueOf(C1BCM.LJIIIZ(aweme2));
            }
            sb.append(numValueOf2);
            StringBuilderCache.release(sb);
            Aweme aweme3 = videoPlayerPresenter.getAweme();
            if (aweme3 != null && (iLJIIIZ = C1BCM.LJIIIZ(aweme3)) >= 0 && (c20106213ez = videoPlayerPresenter.j) != null) {
                c20106213ez.LJJJJL(iLJIIIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC202605149g interfaceC202605149g;
        InterfaceC202605149g interfaceC202605149g2;
        Boolean bool = (Boolean) obj;
        C149I c149i = ((KolFeedFragment) aLambdaS924S0100000_40.l0).A;
        if (c149i != null) {
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            C202600149b c202600149b = c149i.LJFF;
            if (c202600149b != null) {
                int size = c202600149b.c.size();
                if (zBooleanValue) {
                    if (!(!c202600149b.c.isEmpty()) || (interfaceC202605149g2 = (InterfaceC202605149g) CollectionsKt___CollectionsKt.lastOrNull((List) c202600149b.c)) == null || !Intrinsics.areEqual(interfaceC202605149g2.isLoading(), Boolean.TRUE)) {
                        c202600149b.c.add(new InterfaceC202605149g() { // from class: X.149T
                            @Override // X.InterfaceC202605149g
                            public final Boolean isLoading() {
                                return Boolean.TRUE;
                            }
                        });
                        c202600149b.notifyItemInserted(size);
                    }
                } else if (!c202600149b.c.isEmpty() && (interfaceC202605149g = (InterfaceC202605149g) CollectionsKt___CollectionsKt.lastOrNull((List) c202600149b.c)) != null && Intrinsics.areEqual(interfaceC202605149g.isLoading(), Boolean.TRUE)) {
                    CollectionsKt__MutableCollectionsKt.removeLast(c202600149b.c);
                    c202600149b.notifyItemRemoved(size - 1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String videoId;
        String awemeId;
        VideoPlayInfo videoInfo = (VideoPlayInfo) obj;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Video video = new Video();
        C20183213rP c20183213rP = (C20183213rP) aLambdaS924S0100000_40.l0;
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        if (c20183213rP.LIZIZ && (awemeId = videoInfo.getAwemeId()) != null && awemeId.length() > 0) {
            videoId = videoInfo.getAwemeId();
        } else {
            videoId = videoInfo.getVideoId();
        }
        videoUrlModel.setSourceId(videoId);
        videoUrlModel.setH265(false);
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(videoInfo.getPlayUrl());
        if (C1027390cjW.LIZ(videoInfo.getBackupUrl())) {
            listMutableListOf.add(videoInfo.getBackupUrl());
        }
        videoUrlModel.setUrlList(listMutableListOf);
        videoUrlModel.setUrlKey(DigestUtils.md5Hex(videoInfo.getPlayUrl()));
        videoUrlModel.setUri(videoInfo.getPlayUrl());
        video.setRationAndSourceId(videoInfo.getPlayUrl());
        video.setPlayAddr(videoUrlModel);
        return video;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String message;
        C20296014Mx event = (C20296014Mx) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = event.LIZJ;
            Aweme aweme = event.LIZLLL;
            ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIJIIJI(i, aweme, false);
            C20295714Mu c20295714MuLJJIIJZLJL = ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIJZLJL();
            Integer numValueOf = Integer.valueOf(i);
            String strValueOf = String.valueOf(event.LIZIZ);
            Integer numValueOf2 = Integer.valueOf(((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIJ());
            Integer numValueOf3 = Integer.valueOf(((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIZI(aweme, null));
            FeedScene feedScene = ((CoverLoadComponent) aLambdaS924S0100000_40.l0).b;
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Throwable th = event.LJFF;
            if (th == null || (message = th.getMessage()) == null) {
                message = "";
            }
            c20295714MuLJJIIJZLJL.a21(new C14M8(strValueOf, numValueOf2, numValueOf3, null, null, 1, 1, feedScene, lValueOf, message), aweme, numValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.13jr] */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        final FollowFeed followFeed;
        Aweme aweme;
        List<FollowFeed> items = ((FollowFeedListWrapper) obj).b.getItems();
        if (items != null && (followFeed = (FollowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && followFeed.isAidLocal()) {
            if (C202377140m.LJIILIIL && (aweme = followFeed.getAweme()) != null) {
                aweme.putOtherParams("cache_feed_skip_video_play_check", Boolean.TRUE);
            }
            ((FollowAidCheckUIOptComponent) aLambdaS924S0100000_40.l0).getClass();
            final FollowAidCheckUIOptComponent followAidCheckUIOptComponent = (FollowAidCheckUIOptComponent) aLambdaS924S0100000_40.l0;
            final Aweme aweme2 = followFeed.getAweme();
            final FollowAidCheckUIOptComponent followAidCheckUIOptComponent2 = (FollowAidCheckUIOptComponent) aLambdaS924S0100000_40.l0;
            final ?? r3 = new InterfaceC19925112qs() { // from class: X.13jr
                @Override // X.InterfaceC19925112qs
                public final void LIZ(String aid) {
                    String aid2;
                    String aid3;
                    String aid4;
                    int size;
                    InterfaceC20137713k4 interfaceC20137713k4GZ0;
                    FollowFeedDataContextImpl dataContext;
                    FollowFeedDataContextImpl dataContext2;
                    FollowFeedDataContextImpl dataContext3;
                    C20205913v4 c20205913v4LIZLLL;
                    C20205913v4 c20205913v4LIZLLL2;
                    FollowFeedDataContextImpl dataContext4;
                    FollowFeedDataContextImpl dataContext5;
                    String aid5;
                    String aid6;
                    C20206113v6 c20206113v6LIZJ;
                    PublishSubject publishSubjectLJ;
                    Observable<T> observableFilter;
                    Maybe maybeFirstElement;
                    Disposable disposableSubscribe;
                    C20234613zh feedContext;
                    FeedViewPagerContext feedViewPagerContext;
                    FollowFeedDataContextImpl dataContext6;
                    FollowFeedList followFeedListLIZJ;
                    List<FollowFeed> items2;
                    C20234613zh feedContext2;
                    IFeedDataContext iFeedDataContextFeedDataContext;
                    Aweme currentItem;
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    Aweme aweme3 = followFeed.getAweme();
                    String aid7 = null;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid, aid2)) {
                        FollowAidCheckUIOptComponent followAidCheckUIOptComponent3 = followAidCheckUIOptComponent2;
                        FollowFeed followFeed2 = followFeed;
                        InterfaceC20137713k4 interfaceC20137713k4GZ02 = followAidCheckUIOptComponent3.gZ0();
                        if (interfaceC20137713k4GZ02 != null && (feedContext2 = interfaceC20137713k4GZ02.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext2.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                            aid3 = currentItem.getAid();
                        } else {
                            aid3 = null;
                        }
                        Aweme aweme4 = followFeed2.getAweme();
                        if (aweme4 != null) {
                            aid7 = aweme4.getAid();
                        }
                        boolean zAreEqual = Intrinsics.areEqual(aid7, aid3);
                        String str = "";
                        if (zAreEqual) {
                            FragmentActivity fragmentActivityLJIILIIL = followAidCheckUIOptComponent3.LJIILIIL();
                            if (fragmentActivityLJIILIIL != null) {
                                EzHomePage ezHomePage = EzHomePage.INSTANCE;
                                IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
                                if (iMFPageAbility != null && iMFPageAbility.mM()) {
                                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityLJIILIIL, "内容非公开，正为您推荐新内容", null, null, 0, false, null, false, 252, null);
                                }
                                InterfaceC20137713k4 interfaceC20137713k4GZ03 = followAidCheckUIOptComponent3.gZ0();
                                if (interfaceC20137713k4GZ03 != null && (dataContext6 = interfaceC20137713k4GZ03.getDataContext()) != null && (followFeedListLIZJ = dataContext6.LIZJ()) != null && (items2 = followFeedListLIZJ.getItems()) != null) {
                                    size = items2.size();
                                } else {
                                    size = 0;
                                }
                                if (size >= 2) {
                                    IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                                    if (iMFPageAbility2 != null && iMFPageAbility2.mM() && !C202377140m.LJIILJJIL) {
                                        InterfaceC20137713k4 interfaceC20137713k4GZ04 = followAidCheckUIOptComponent3.gZ0();
                                        if (interfaceC20137713k4GZ04 != null && (feedContext = interfaceC20137713k4GZ04.getFeedContext()) != null && (feedViewPagerContext = feedContext.feedViewPagerContext()) != null) {
                                            feedViewPagerContext.moveViewPagerToNext(true);
                                        }
                                        InterfaceC20137713k4 interfaceC20137713k4GZ05 = followAidCheckUIOptComponent3.gZ0();
                                        if (interfaceC20137713k4GZ05 != null && (c20206113v6LIZJ = interfaceC20137713k4GZ05.LIZJ()) != null && (publishSubjectLJ = c20206113v6LIZJ.LJ()) != null && (observableFilter = publishSubjectLJ.filter(new Predicate(AFLambdaS358S0000000_6.get$arr$(277)) { // from class: X.13KK
                                            public final /* synthetic */ Function1 a;

                                            {
                                                Intrinsics.checkNotNullParameter(function, "function");
                                                this.a = function;
                                            }

                                            @Override // io.reactivex.functions.Predicate
                                            public final /* synthetic */ boolean test(Object obj2) {
                                                return ((Boolean) this.a.invoke(obj2)).booleanValue();
                                            }
                                        })) != 0 && (maybeFirstElement = observableFilter.firstElement()) != null && (disposableSubscribe = maybeFirstElement.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS477S0200000_4(followAidCheckUIOptComponent3, followFeed2, 27), 30))) != null) {
                                            followAidCheckUIOptComponent3.d.add(disposableSubscribe);
                                            return;
                                        }
                                        return;
                                    }
                                    Aweme aweme5 = followFeed2.getAweme();
                                    if (aweme5 != null && (aid6 = aweme5.getAid()) != null) {
                                        str = aid6;
                                    }
                                    followAidCheckUIOptComponent3.LJIIZILJ(str);
                                    return;
                                }
                                Aweme aweme6 = followFeed2.getAweme();
                                if (aweme6 != null && (aid5 = aweme6.getAid()) != null) {
                                    str = aid5;
                                }
                                followAidCheckUIOptComponent3.LJIIZILJ(str);
                                InterfaceC20137713k4 interfaceC20137713k4GZ06 = followAidCheckUIOptComponent3.gZ0();
                                if (interfaceC20137713k4GZ06 != null && (dataContext5 = interfaceC20137713k4GZ06.getDataContext()) != null) {
                                    dataContext5.LJIIJJI();
                                }
                                InterfaceC20137713k4 interfaceC20137713k4GZ07 = followAidCheckUIOptComponent3.gZ0();
                                if (interfaceC20137713k4GZ07 != null && (dataContext3 = interfaceC20137713k4GZ07.getDataContext()) != null && dataContext3.LJIIIIZZ()) {
                                    InterfaceC20137713k4 interfaceC20137713k4GZ08 = followAidCheckUIOptComponent3.gZ0();
                                    if (interfaceC20137713k4GZ08 != null && (dataContext4 = interfaceC20137713k4GZ08.getDataContext()) != null) {
                                        dataContext4.LJIIL();
                                    }
                                    InterfaceC20137713k4 interfaceC20137713k4GZ09 = followAidCheckUIOptComponent3.gZ0();
                                    if (interfaceC20137713k4GZ09 != null && (c20205913v4LIZLLL2 = interfaceC20137713k4GZ09.LIZLLL()) != null) {
                                        c20205913v4LIZLLL2.LIZ();
                                    }
                                    InterfaceC20137713k4 interfaceC20137713k4GZ010 = followAidCheckUIOptComponent3.gZ0();
                                    if (interfaceC20137713k4GZ010 == null || (c20205913v4LIZLLL = interfaceC20137713k4GZ010.LIZLLL()) == null) {
                                        return;
                                    }
                                    c20205913v4LIZLLL.LIZIZ();
                                    return;
                                }
                                InterfaceC20137713k4 interfaceC20137713k4GZ011 = followAidCheckUIOptComponent3.gZ0();
                                if ((interfaceC20137713k4GZ011 != null && (dataContext2 = interfaceC20137713k4GZ011.getDataContext()) != null && !dataContext2.LJFF()) || (interfaceC20137713k4GZ0 = followAidCheckUIOptComponent3.gZ0()) == null || (dataContext = interfaceC20137713k4GZ0.getDataContext()) == null) {
                                    return;
                                }
                                dataContext.LJIILIIL(RefreshTrigger.BY_AID_UI_OPT);
                                return;
                            }
                            return;
                        }
                        Aweme aweme7 = followFeed2.getAweme();
                        if (aweme7 != null && (aid4 = aweme7.getAid()) != null) {
                            str = aid4;
                        }
                        followAidCheckUIOptComponent3.LJIIZILJ(str);
                    }
                }
            };
            followAidCheckUIOptComponent.getClass();
            if (aweme2 != null) {
                Task taskCallInBackground = Task.callInBackground(new ACallableS104S0200000_4(followAidCheckUIOptComponent, aweme2, 3));
                Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
                Intrinsics.checkNotNullExpressionValue(taskCallInBackground.continueWith(new Continuation() { // from class: X.12qr
                    @Override // bolts.Continuation
                    public final TContinuationResult then(Task<List<? extends C08D0>> task) {
                        FollowFeedDataContextImpl dataContext;
                        FollowFeedList followFeedListLIZJ;
                        List<FollowFeed> items2;
                        Intrinsics.checkNotNull(task);
                        List<? extends C08D0> result = task.getResult();
                        if (result != null) {
                            boolean z = true;
                            if (!result.isEmpty()) {
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(result, 10));
                                Iterator<T> it = result.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C08D0) it.next()).LIZ());
                                }
                                String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                                if (str != null) {
                                    FollowColdStartOptManager.LIZ.getClass();
                                    ThreadPoolHelper.getIOExecutor().submit(new RunnableC1294210jfs(false, str));
                                    r3.LIZ(str);
                                }
                                String aid = aweme2.getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                InterfaceC20137713k4 interfaceC20137713k4GZ0 = followAidCheckUIOptComponent.gZ0();
                                if (interfaceC20137713k4GZ0 == null || (dataContext = interfaceC20137713k4GZ0.getDataContext()) == null || (followFeedListLIZJ = dataContext.LIZJ()) == null || (items2 = followFeedListLIZJ.getItems()) == null || items2.size() < 2) {
                                    z = false;
                                }
                                C1106460en3.LIZ("aid_ui_opt", aid, z);
                            }
                        }
                        return (TContinuationResult) Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR), "continueWith(...)");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C20296214Mz event = (C20296214Mz) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ) {
            int i = event.LIZJ;
            Aweme aweme = event.LIZLLL;
            C105Y.LIZIZ((CoverLoadComponent) aLambdaS924S0100000_40.l0, new ALambdaS184S0101000_40(i, aweme, 0));
            View view = event.LIZ;
            if (view != null) {
                CoverLoadComponent coverLoadComponent = (CoverLoadComponent) aLambdaS924S0100000_40.l0;
                Boolean bool = Boolean.FALSE;
                coverLoadComponent.getClass();
                view.setTag(R.id.cws, bool);
            }
            ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIJZLJL().bl0(aweme, Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C20136713ju c20136713ju = (C20136713ju) obj;
        if (c20136713ju.LIZLLL()) {
            ((FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0).getClass();
            FollowFeedDetectUpdateComponent.LJIL(1, 2);
        } else if (!c20136713ju.LIZ()) {
            ((FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0).getClass();
            FollowFeedDetectUpdateComponent.LJIL(1, 3);
        } else if (((FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0).f) {
            FollowFeedDetectUpdateComponent.LJIL(1, 1);
        } else {
            FollowFeedDetectUpdateComponent.LJIL(1, 0);
            FollowFeedDetectUpdateComponent followFeedDetectUpdateComponent = (FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0;
            followFeedDetectUpdateComponent.e = false;
            followFeedDetectUpdateComponent.LJIIZILJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        FollowFeedListWrapper followFeedListWrapper = (FollowFeedListWrapper) obj;
        ((FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0).LJJ();
        FollowFeedDetectUpdateComponent followFeedDetectUpdateComponent = (FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0;
        if (followFeedDetectUpdateComponent.i) {
            int i = 0;
            followFeedDetectUpdateComponent.i = false;
            Intrinsics.checkNotNull(followFeedListWrapper);
            followFeedDetectUpdateComponent.getClass();
            List<FollowFeed> items = followFeedListWrapper.b.getItems();
            if (items != null) {
                Iterator<FollowFeed> it = items.iterator();
                while (it.hasNext()) {
                    if (it.next().isFromSort()) {
                        i++;
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("new_data_count", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_detect_update_new_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "mobDetectUpdateNewData", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedListWrapper;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        String aid;
        List<FollowFeed> items = ((FollowFeedListWrapper) obj).b.getItems();
        if (items != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (aweme = baseFlowFeed.getAweme()) != null && (aid = aweme.getAid()) != null) {
            FollowLaunchInfoRecordComponent followLaunchInfoRecordComponent = (FollowLaunchInfoRecordComponent) aLambdaS924S0100000_40.l0;
            followLaunchInfoRecordComponent.getClass();
            if (aid.length() != 0) {
                followLaunchInfoRecordComponent.g = aid;
                C20091713ce c20091713ce = C20091713ce.LJIJI;
                c20091713ce.LIZIZ.LIZJ(aid, followLaunchInfoRecordComponent.e);
                c20091713ce.LIZJ.LIZJ(aid, followLaunchInfoRecordComponent.f);
                followLaunchInfoRecordComponent.h = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FollowLaunchInfoRecordComponent$registerPlayerEvents$1(followLaunchInfoRecordComponent, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        FollowFeedDataContextImpl dataContext;
        FollowFeedList followFeedListLIZJ;
        List<FollowFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Integer num = (Integer) obj;
        final FollowLiveConsumeComponent followLiveConsumeComponent = (FollowLiveConsumeComponent) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        followLiveConsumeComponent.getClass();
        if (C142S.LIZ.length() != 0 && !C142S.LJFF) {
            C140P c140p = (C140P) followLiveConsumeComponent.LJIIJ(C140P.class);
            if (c140p != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (dataContext = interfaceC20137713k4GZ0.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null && (items = followFeedListLIZJ.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, iIntValue)) != null && (aweme = baseFlowFeed.getAweme()) != null && aweme.getAwemeType() == 101) {
                PthreadTimer pthreadTimer = new PthreadTimer("FollowLiveConsumeComponent");
                followLiveConsumeComponent.d = pthreadTimer;
                pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.13jy
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        long jLongValue;
                        Long lAu0;
                        FollowLiveConsumeComponent followLiveConsumeComponent2 = followLiveConsumeComponent;
                        long j = followLiveConsumeComponent2.e + 1000;
                        followLiveConsumeComponent2.e = j;
                        if (j > PageSessionHandleDelay.DEFAULT) {
                            if (!C142S.LJFF) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C140P c140p2 = (C140P) followLiveConsumeComponent2.LJIIJ(C140P.class);
                                if (c140p2 != null && (lAu0 = c140p2.Au0()) != null) {
                                    jLongValue = lAu0.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("last_dot_time", jCurrentTimeMillis - jLongValue);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("consume_follow_yellow_dot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.pioneer.component.FollowLiveConsumeComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowLiveConsumeComponent", "mobConsumeLive", "()V", "0");
                                C142S.LJFF = true;
                            }
                            PthreadTimer pthreadTimer2 = followLiveConsumeComponent2.d;
                            if (pthreadTimer2 != null) {
                                pthreadTimer2.cancel();
                            }
                            followLiveConsumeComponent2.d = null;
                            followLiveConsumeComponent2.e = 0L;
                        }
                    }
                }, 0L, 1000L);
            } else {
                PthreadTimer pthreadTimer2 = followLiveConsumeComponent.d;
                if (pthreadTimer2 != null) {
                    pthreadTimer2.cancel();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        C20206113v6 c20206113v6LIZJ;
        C20234613zh c20234613zhLIZIZ;
        Aweme currentAweme;
        Integer num = (Integer) obj;
        FollowPageBcmComponent followPageBcmComponent = (FollowPageBcmComponent) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(num);
        num.intValue();
        followPageBcmComponent.getClass();
        C140P c140p = (C140P) followPageBcmComponent.LJIIJ(C140P.class);
        View view = null;
        if (c140p != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (c20206113v6LIZJ = interfaceC20137713k4GZ0.LIZJ()) != null && (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) != null && (currentAweme = c20234613zhLIZIZ.getCurrentAweme()) != null) {
            BcmParams bcmParamsLIZ = AdBcmUtilServiceImpl.LIZIZ().LIZ(currentAweme);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Fragment fragment = followPageBcmComponent.b;
            if (fragment != null) {
                view = fragment.getView();
            }
            btmSDK.setBcmPageParams(PageFinder.via(view), bcmParamsLIZ, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(FeedCacheCenterSafetyCheckTask feedCacheCenterSafetyCheckTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedCacheCenterSafetyCheckTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws Resources.NotFoundException {
        String string;
        long jLongValue;
        String string2;
        Resources resources;
        Resources resources2;
        SubscribeCountResponse subscribeCountResponse = (SubscribeCountResponse) obj;
        if (subscribeCountResponse.status_code == 0) {
            Context contextP = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
            if (contextP != null && (resources2 = contextP.getResources()) != null) {
                string = resources2.getString(R.string.__res_0x7f111c75, ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJJJZ(subscribeCountResponse.LJJLIIIJLJLI()));
            } else {
                string = null;
            }
            DmtToast.makeNeutralToast(((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), string).show();
            TextView textViewLJJJLL = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJJLL();
            if (textViewLJJJLL != null) {
                Context contextP2 = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
                if (contextP2 != null && (resources = contextP2.getResources()) != null) {
                    string2 = resources.getString(R.string.__res_0x7f111c76, ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJJJZ(subscribeCountResponse.LJJLIIIJLJLI()));
                } else {
                    string2 = null;
                }
                textViewLJJJLL.setText(string2);
            }
            Aweme awemeLJJIJLIJ = ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                Long lLJJLIIIJLJLI = subscribeCountResponse.LJJLIIIJLJLI();
                if (lLJJLIIIJLJLI != null) {
                    jLongValue = lLJJLIIIJLJLI.longValue();
                } else {
                    jLongValue = 0;
                }
                awemeLJJIJLIJ.liveAppointmentReserveNums = jLongValue;
            }
        }
        ((FeedLiveReserveNoTimePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws Resources.NotFoundException {
        String string;
        String string2;
        Resources resources;
        Resources resources2;
        LiveNoticeSubscribeResponse liveNoticeSubscribeResponse = (LiveNoticeSubscribeResponse) obj;
        if (liveNoticeSubscribeResponse.status_code == 0) {
            if (C2125008Eb.LIZ(((C14H3) aLambdaS924S0100000_40.l0).LJJIJLIJ())) {
                Context contextP = ((C14H3) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
                if (contextP != null && (resources2 = contextP.getResources()) != null) {
                    string = resources2.getString(R.string.__res_0x7f111c75, ((C14H3) aLambdaS924S0100000_40.l0).LJJJJZ(Long.valueOf(liveNoticeSubscribeResponse.getReservationCount())));
                } else {
                    string = null;
                }
                DmtToast.makeNeutralToast(((C14H3) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), string).show();
                TextView textViewLJJJLL = ((C14H3) aLambdaS924S0100000_40.l0).LJJJLL();
                if (textViewLJJJLL != null) {
                    Context contextP2 = ((C14H3) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
                    if (contextP2 != null && (resources = contextP2.getResources()) != null) {
                        string2 = resources.getString(R.string.__res_0x7f111c74, ((C14H3) aLambdaS924S0100000_40.l0).LJJJJZ(Long.valueOf(liveNoticeSubscribeResponse.getReservationCount())));
                    } else {
                        string2 = null;
                    }
                    textViewLJJJLL.setText(string2);
                }
            } else if (liveNoticeSubscribeResponse.getReservationStatus() == 1) {
                DmtToast.makeNeutralToast(((C14H3) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bfc).show();
                ((C14H3) aLambdaS924S0100000_40.l0).LJJJJLI();
                ((C14H3) aLambdaS924S0100000_40.l0).LJJJJLL();
            }
            LiveAppointmentDetail liveAppointmentDetailLJJL = ((C14H3) aLambdaS924S0100000_40.l0).LJJL();
            if (liveAppointmentDetailLJJL != null) {
                liveAppointmentDetailLJJL.status = liveNoticeSubscribeResponse.getReservationStatus();
            }
            Aweme awemeLJJIJLIJ = ((C14H3) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                awemeLJJIJLIJ.liveAppointmentReserveNums = liveNoticeSubscribeResponse.getReservationCount();
            }
        }
        ((C14H3) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        AbstractC202437142u abstractC202437142u;
        C202436142t c202436142t;
        SkyLightCenterView skyLightCenterView;
        View topRightTagView;
        Object next;
        SkylightUnreadResp skylightUnreadResp;
        Object next2;
        SkylightUnreadResp skylightUnreadRespLJJLIIIJLJLI;
        AnonymousClass1422 anonymousClass1422;
        SkylightUnreadResp skylightUnreadResp2;
        AnonymousClass1422 anonymousClass14222;
        List listLJ;
        Object next3;
        if (((Boolean) obj).booleanValue()) {
            if (!((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJJI()) {
                ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LJI = true;
            }
        } else {
            C202396141f c202396141f = ((FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0).LIZ;
            if (c202396141f != null && (anonymousClass14222 = c202396141f.LIZJ) != null && (listLJ = anonymousClass14222.LJ(C202393141c.LJFF)) != null) {
                Iterator it = listLJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (((RecyclerView.ViewHolder) next3).getAdapterPosition() != -1) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                abstractC202437142u = (AbstractC202437142u) next3;
            } else {
                abstractC202437142u = null;
            }
            if ((abstractC202437142u instanceof C202436142t) && (c202436142t = (C202436142t) abstractC202437142u) != null && (skyLightCenterView = c202436142t.o) != null && (topRightTagView = skyLightCenterView.getTopRightTagView()) != null && ViewExtensionsKt.isVisibile(topRightTagView)) {
                FollowSkyLightUnreadBiz followSkyLightUnreadBiz = (FollowSkyLightUnreadBiz) aLambdaS924S0100000_40.l0;
                Iterator<T> it2 = followSkyLightUnreadBiz.LIZJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((C141Y) next).LIZIZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C141Y c141y = (C141Y) next;
                if (c141y != null && (skylightUnreadResp = c141y.LIZJ) != null && skylightUnreadResp.i) {
                    C141Y c141y2 = new C141Y();
                    c141y2.LIZ = 12;
                    Iterator<T> it3 = followSkyLightUnreadBiz.LIZJ.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (((C141Y) next2).LIZIZ()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    C141Y c141y3 = (C141Y) next2;
                    if (c141y3 != null && (skylightUnreadResp2 = c141y3.LIZJ) != null) {
                        skylightUnreadRespLJJLIIIJLJLI = SkylightUnreadResp.LJJLIIIJLJLI(skylightUnreadResp2);
                        skylightUnreadRespLJJLIIIJLJLI.i = false;
                    } else {
                        skylightUnreadRespLJJLIIIJLJLI = null;
                    }
                    c141y2.LIZJ = skylightUnreadRespLJJLIIIJLJLI;
                    followSkyLightUnreadBiz.LIZJ = CollectionsKt__CollectionsJVMKt.listOf(c141y2);
                    C202396141f c202396141f2 = followSkyLightUnreadBiz.LIZ;
                    if (c202396141f2 != null && (anonymousClass1422 = c202396141f2.LIZJ) != null) {
                        anonymousClass1422.LIZLLL(followSkyLightUnreadBiz, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        List<C1231190i2E> toSubmit = (List) obj;
        if (toSubmit != null && !toSubmit.isEmpty()) {
            C20198313tq c20198313tq = (C20198313tq) aLambdaS924S0100000_40.l0;
            if (!c20198313tq.d) {
                c20198313tq.d = true;
                Lazy lazy = ListenAwemeKVUtils.LIZ;
                if (System.currentTimeMillis() - ((Number) ListenAwemeKVUtils.LIZIZ("skylight_show_frequency_start_time", 0L)).longValue() > C20198813tv.LIZ().LIZJ() * 3600 * 1000) {
                    ListenAwemeKVUtils.LIZJ(0, "skylight_show_frequency_count_limit");
                }
                if (((Number) ListenAwemeKVUtils.LIZIZ("skylight_show_frequency_count_limit_app_lifecycle", 0)).intValue() < C20198813tv.LIZ().LIZIZ()) {
                    if (((Number) ListenAwemeKVUtils.LIZIZ("skylight_show_frequency_count_limit", 0)).intValue() < C20198813tv.LIZ().LIZ()) {
                        ((C20198313tq) aLambdaS924S0100000_40.l0).c.postValue(Boolean.TRUE);
                        ListenAwemeKVUtils.LIZJ(Integer.valueOf(((Number) ListenAwemeKVUtils.LIZIZ("skylight_show_frequency_count_limit_app_lifecycle", 0)).intValue() + 1), "skylight_show_frequency_count_limit_app_lifecycle");
                        int iIntValue = ((Number) ListenAwemeKVUtils.LIZIZ("skylight_show_frequency_count_limit", 0)).intValue();
                        if (iIntValue == 0) {
                            ListenAwemeKVUtils.LIZJ(Long.valueOf(System.currentTimeMillis()), "skylight_show_frequency_start_time");
                        }
                        ListenAwemeKVUtils.LIZJ(Integer.valueOf(iIntValue + 1), "skylight_show_frequency_count_limit");
                    } else {
                        C020Q.LIZ("frequency");
                    }
                } else {
                    C020Q.LIZ("app_lifecycle");
                }
            }
            C1231170i2C c1231170i2C = (C1231170i2C) ((C20198313tq) aLambdaS924S0100000_40.l0).k.getValue();
            c1231170i2C.getClass();
            Intrinsics.checkNotNullParameter(toSubmit, "toSubmit");
            c1231170i2C.b = c1231170i2C.c;
            c1231170i2C.c = toSubmit;
            DiffUtil.calculateDiff(c1231170i2C.d).dispatchUpdatesTo(c1231170i2C);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        List<C20140813kZ> listNl1;
        ArrayList arrayList;
        boolean z;
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        List<C20140813kZ> listNl12;
        if (((Boolean) obj).booleanValue()) {
            ListenAwemeListActivity listenAwemeListActivity = (ListenAwemeListActivity) aLambdaS924S0100000_40.l0;
            C2Feed c2Feed = listenAwemeListActivity.c;
            int i = 0;
            int i2 = 1;
            if (c2Feed != null) {
                AbstractC20195513tO abstractC20195513tO = listenAwemeListActivity.b;
                if (abstractC20195513tO != null && (listNl12 = abstractC20195513tO.nl1()) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listNl12, 10));
                    Iterator it = ((ArrayList) listNl12).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1324120kS7((C20140813kZ) it.next()));
                    }
                } else {
                    arrayList = null;
                }
                AbstractC20195513tO abstractC20195513tO2 = ((ListenAwemeListActivity) aLambdaS924S0100000_40.l0).b;
                if (abstractC20195513tO2 != null && (enableReserveStatusSet = abstractC20195513tO2.w) != null && enableReserveStatusSet.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                C2Feed.feed$default(c2Feed, arrayList, z, false, false, 0, 28, null);
            }
            ListenAwemeListActivity listenAwemeListActivity2 = (ListenAwemeListActivity) aLambdaS924S0100000_40.l0;
            if (!listenAwemeListActivity2.j) {
                listenAwemeListActivity2.j = true;
                String modelName = listenAwemeListActivity2.a;
                String groupId = listenAwemeListActivity2.f;
                String authorId = listenAwemeListActivity2.g;
                AbstractC20195513tO abstractC20195513tO3 = listenAwemeListActivity2.b;
                if (abstractC20195513tO3 != null && (listNl1 = abstractC20195513tO3.nl1()) != null) {
                    if (((ArrayList) listNl1).size() <= 0) {
                        i = 1;
                    }
                    i2 = i;
                }
                Intrinsics.checkNotNullParameter(modelName, "modelName");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(authorId, "authorId");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("model_name", modelName);
                eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                eventMapBuilderNewBuilder.appendParam("author_id", authorId);
                eventMapBuilderNewBuilder.appendParam("is_empty", i2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_listen_model_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "enterListenModelPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$179(kotlin.jvm.internal.ALambdaS924S0100000_40 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$179(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        String strCurrentSelectTab;
        List<String> list;
        String str;
        Boolean bool = (Boolean) obj;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        int i = 0;
        if (topTabAbility != null && (strCurrentSelectTab = topTabAbility.currentSelectTab(false)) != null && (list = ((C135U) aLambdaS924S0100000_40.l0).f4073m) != null && list.contains(strCurrentSelectTab)) {
            if (((C135U) aLambdaS924S0100000_40.l0).o) {
                C135X c135x = C135X.a;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                if (!C135X.d) {
                    MLCommonService.Companion.getClass();
                    C03W1.LIZ.addCommonEventListener("app_background", c135x);
                    C135X.d = true;
                }
                if (zBooleanValue) {
                    C135X.b++;
                } else {
                    if (C135X.b != 0) {
                        i = C135X.c + 1;
                    }
                    C135X.c = i;
                }
            }
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(strCurrentSelectTab, "enterType");
            if (bool.booleanValue()) {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.onNotifyCommonEvent("smart_task_page_open", c19948512ue);
            } else {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.onNotifyCommonEvent("smart_task_page_close", c19948512ue);
            }
            if (((C135U) aLambdaS924S0100000_40.l0).p) {
                PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask(((C135U) aLambdaS924S0100000_40.l0).q, null, new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ml.impl.user_activity.SmartUserActivityForIncentiveServiceImpl$doInitWhenEnable$1$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                        Integer numValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("success: ");
                        sb.append(z);
                        sb.append(", error: ");
                        JSONObject params = null;
                        if (pTYError != null) {
                            numValueOf = Integer.valueOf(pTYError.getCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", output: ");
                        if (pTYTaskData != null) {
                            params = pTYTaskData.getParams();
                        }
                        sb.append(params);
                        StringBuilderCache.release(sb);
                    }
                });
                PitayaFeatureCenterService.Companion.getClass();
                IPitayaFeatureCenterService iPitayaFeatureCenterService = C199947135a.LIZ;
                if (bool.booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                iPitayaFeatureCenterService.onTaskPageStatusChanged(str, strCurrentSelectTab);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        JsonArray asJsonArray;
        String asString;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        JsonObject it = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = "";
        String asString2 = null;
        if (AdSearchPitayaReRankClientAB.LIZIZ().LIZLLL() && (jsonElement = it.get("request_json")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("async_get_ad")) != null && jsonElement2.getAsBoolean()) {
            Lazy lazy = SearchTraceUtils.LIZ;
            SearchTraceUtils.LIZ("can_request_async", (C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ, "", null);
            ((C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ).LJIIJJI = true;
            return new JsonArray();
        }
        JsonElement jsonElement3 = it.get("function_name");
        if (jsonElement3 != null) {
            asString2 = jsonElement3.getAsString();
        }
        if (Intrinsics.areEqual(asString2, "adjust_aweme_list")) {
            try {
                JsonElement jsonElement4 = it.get("sa_history_info");
                if (jsonElement4 != null && (asString = jsonElement4.getAsString()) != null) {
                    str = asString;
                }
                C20025413Gv.LIZIZ = str;
                ((C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ).LJIIIZ = (C780680Ud5) C1005190c9i.LIZ().fromJson((JsonElement) it, C780680Ud5.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.sea.ha.PitayaRequestHandler$handle$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = SearchTraceUtils.LIZ;
                SearchTraceUtils.LIZJ((C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ, String.valueOf(e.getMessage()));
            }
            JsonElement jsonElement5 = it.get("result_json");
            if (jsonElement5 != null && (asJsonArray = jsonElement5.getAsJsonArray()) != null) {
                return asJsonArray;
            }
            return new JsonArray();
        }
        return new JsonArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        List itemList = (List) obj;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Lazy lazy = SearchTraceUtils.LIZ;
        C13H0 c13h0 = (C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ((C13H0) ((C13GW) aLambdaS924S0100000_40.l0).LIZ).LJIIL));
        StringBuilder sb = new StringBuilder("[");
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        pairArr[1] = TuplesKt.to("return_item_list", string);
        SearchTraceUtils.LIZ("request_success_async", c13h0, "", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws Resources.NotFoundException {
        String string;
        String string2;
        long jLongValue;
        Resources resources;
        Resources resources2;
        SubscribeCountResponse subscribeCountResponse = (SubscribeCountResponse) obj;
        if (subscribeCountResponse.status_code == 0) {
            Context contextP = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
            if (contextP != null && (resources2 = contextP.getResources()) != null) {
                string = resources2.getString(R.string.__res_0x7f111c75, ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJLIIIJ(subscribeCountResponse.LJJLIIIJLJLI()));
            } else {
                string = null;
            }
            DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), string).show();
            FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter = (FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0;
            Context contextP2 = feedLiveBottomAnnouncePresenter.LJJIZ().mFeedContext.getContextP();
            if (contextP2 != null && (resources = contextP2.getResources()) != null) {
                string2 = resources.getString(R.string.__res_0x7f111c76, ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJLIIIJ(subscribeCountResponse.LJJLIIIJLJLI()));
            } else {
                string2 = null;
            }
            feedLiveBottomAnnouncePresenter.LJJLIL(string2);
            Aweme awemeLJJIJLIJ = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                Long lLJJLIIIJLJLI = subscribeCountResponse.LJJLIIIJLJLI();
                if (lLJJLIIIJLJLI != null) {
                    jLongValue = lLJJLIIIJLJLI.longValue();
                } else {
                    jLongValue = 0;
                }
                awemeLJJIJLIJ.liveAppointmentReserveNums = jLongValue;
            }
        }
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        long jLongValue;
        Long l;
        BaseResponse baseResponse = (BaseResponse) obj;
        ArrayList<Long> value = FeedLiveReserveNoTimePresenter.Q.getValue();
        Aweme awemeLJJIJLIJ = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (l = awemeLJJIJLIJ.authorUserId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        value.add(Long.valueOf(jLongValue));
        if (baseResponse.status_code == 0) {
            FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter = (FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0;
            feedLiveBottomAnnouncePresenter.getClass();
            C556270Ll0.LIZ(feedLiveBottomAnnouncePresenter.getView(), new ALambdaS871S0100000_40(feedLiveBottomAnnouncePresenter, 63));
            Aweme awemeLJJIJLIJ2 = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                awemeLJJIJLIJ2.hasSubscribe = Boolean.TRUE;
            }
            ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJL();
            DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bfc).show();
        } else {
            DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bf8).show();
        }
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C202603149e c202603149e;
        String str;
        UrlModel avatarMedium;
        long diggCount;
        int duration;
        UrlModel cover;
        List<String> urlList;
        List list = (List) obj;
        C149I c149i = ((KolFeedFragment) aLambdaS924S0100000_40.l0).A;
        if (c149i != null) {
            Intrinsics.checkNotNull(list);
            Intrinsics.checkNotNullParameter(list, "list");
            C202600149b c202600149b = c149i.LJFF;
            if (c202600149b != null) {
                int size = c202600149b.c.size();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Aweme aweme = (Aweme) it.next();
                    Intrinsics.checkNotNullParameter(aweme, "<this>");
                    String aid = aweme.getAid();
                    int awemeType = aweme.getAwemeType();
                    Video video = aweme.getVideo();
                    String nickname = null;
                    if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                    } else {
                        str = null;
                    }
                    String desc = aweme.getDesc();
                    User author = aweme.getAuthor();
                    if (author != null) {
                        avatarMedium = author.getAvatarMedium();
                    } else {
                        avatarMedium = null;
                    }
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        nickname = author2.getNickname();
                    }
                    if (aweme.getUserDigg() == 0) {
                        z = false;
                    }
                    AwemeStatistics statistics = aweme.getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        duration = video2.getDuration();
                    } else {
                        duration = 0;
                    }
                    arrayList.add(new C202603149e(aid, awemeType, str, desc, avatarMedium, nickname, z, diggCount, duration, aweme.getAuthorUid(), C19315810an.LIZIZ(aweme.getAuthor())));
                }
                if (size == 0 && (c202603149e = (C202603149e) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
                    c202603149e.LJIIJJI = true;
                }
                c202600149b.c.addAll(arrayList);
                c202600149b.notifyItemInserted(size);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        int i;
        View view;
        View view2;
        FragmentManager childFragmentManager;
        KolBottomPanelStyle kolBottomPanelStyle = (KolBottomPanelStyle) obj;
        if (kolBottomPanelStyle == null) {
            i = -1;
        } else {
            i = C149P.LIZ[kolBottomPanelStyle.ordinal()];
        }
        boolean z = false;
        if (i == 1) {
            final KolFeedFragment kolFeedFragment = (KolFeedFragment) aLambdaS924S0100000_40.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (kolFeedFragment.y == null) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                Fragment fragmentP = kolFeedFragment.SV().getFragmentP();
                if (fragmentP != null) {
                    view2 = fragmentP.getView();
                } else {
                    view2 = null;
                }
                Fragment fragmentP2 = kolFeedFragment.SV().getFragmentP();
                if (fragmentP2 != null) {
                    childFragmentManager = fragmentP2.getChildFragmentManager();
                } else {
                    childFragmentManager = null;
                }
                kolFeedFragment.y = commentServiceLLLL.LJIIIIZZ(view2, childFragmentManager, kolFeedFragment.SV().getFeedParamP().getEventType(), "", new InterfaceC1054920dRv() { // from class: X.149O
                    @Override // X.InterfaceC1054920dRv
                    public final Object Em() {
                        return null;
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final VideoCommentPageParam ZA() {
                        return null;
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final void a9(int i2) {
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final boolean fB() {
                        return true;
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final AbstractC1054300dQv getPublishService() {
                        return null;
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final Comment getReplyComment() {
                        return null;
                    }

                    @Override // X.InterfaceC1054920dRv, X.InterfaceC2238708j8
                    public void onInternalEvent(C21629419e5 c21629419e5) {
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final BravoInputConfig vb() {
                        return null;
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final CommentRoot<?> LJIIJJI() {
                        return C1050820dLJ.LIZ(kolFeedFragment.SV().getCurrentAweme());
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final String getEventType() {
                        return kolFeedFragment.SV().getFeedParamP().getEventType();
                    }

                    @Override // X.InterfaceC1054920dRv
                    public final FeedParam h8() {
                        return kolFeedFragment.SV().getFeedParamP();
                    }
                }, new InterfaceC1052670dOI() { // from class: X.149V
                    @Override // X.InterfaceC1052670dOI
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1052670dOI
                    public final void LIZIZ() {
                    }
                });
            }
            Fragment fragmentP3 = kolFeedFragment.SV().getFragmentP();
            if (fragmentP3 != null && (view = fragmentP3.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
            }
            int i2 = C14HE.LJIJ;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
            C0LML c0lml = kolFeedFragment.y;
            if (c0lml != null) {
                c0lml.pK(true);
            }
            ((KolFeedFragment) aLambdaS924S0100000_40.l0).UV(false);
            C149I c149i = ((KolFeedFragment) aLambdaS924S0100000_40.l0).A;
            if (c149i != null) {
                c149i.LIZLLL(KolBottomPanelStyle.NONE);
            }
        } else {
            KolFeedFragment kolFeedFragment2 = (KolFeedFragment) aLambdaS924S0100000_40.l0;
            if (kolBottomPanelStyle != KolBottomPanelStyle.NONE) {
                z = true;
            }
            kolFeedFragment2.UV(z);
            C149I c149i2 = ((KolFeedFragment) aLambdaS924S0100000_40.l0).A;
            if (c149i2 != null) {
                Intrinsics.checkNotNull(kolBottomPanelStyle);
                c149i2.LIZLLL(kolBottomPanelStyle);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ECKolVideoListResponse it = (ECKolVideoListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).f == 0) {
            List<Aweme> listLIZLLL = it.LIZLLL();
            if (listLIZLLL != null) {
                KolFeedVideoViewModel kolFeedVideoViewModel = (KolFeedVideoViewModel) aLambdaS924S0100000_40.l0;
                if (listLIZLLL.size() == 1) {
                    ((LiveData) kolFeedVideoViewModel.c.getValue()).postValue(KolBottomPanelStyle.COMMENT);
                } else {
                    ((LiveData) kolFeedVideoViewModel.d.getValue()).postValue(it);
                    ((LiveData) kolFeedVideoViewModel.c.getValue()).postValue(KolBottomPanelStyle.HORIZONTAL_BAR);
                }
                ((LiveData) kolFeedVideoViewModel.b.getValue()).postValue(Boolean.FALSE);
                ((LiveData) kolFeedVideoViewModel.a.getValue()).postValue(listLIZLLL);
            }
        } else {
            List<Aweme> listLIZLLL2 = it.LIZLLL();
            if (listLIZLLL2 != null) {
                KolFeedVideoViewModel kolFeedVideoViewModel2 = (KolFeedVideoViewModel) aLambdaS924S0100000_40.l0;
                ((LiveData) kolFeedVideoViewModel2.b.getValue()).postValue(Boolean.FALSE);
                ((LiveData) kolFeedVideoViewModel2.a.getValue()).postValue(listLIZLLL2);
            }
        }
        ((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).f++;
        ((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).e = it.LIZ();
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadDataObservable finish, currentPage: ");
        sb.append(((KolFeedVideoViewModel) aLambdaS924S0100000_40.l0).f);
        eCALogService.logINFO("KolFeedVideoViewModel", StringBuilderCache.release(sb));
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 3) {
                DmtToast.makeNeutralToast(((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).getQContext().context(), "目前无网络可用", 1).show();
                OfflineModeBottomPresenter offlineModeBottomPresenter = (OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0;
                offlineModeBottomPresenter.f = false;
                offlineModeBottomPresenter.e.getValue().d.setValue(-1);
                OfflineReportEvent.LJFF(5);
                OfflineModeCacheVideoManager.LIZ().LJIIIZ(true);
            } else if (num != null) {
                if (num.intValue() == 2) {
                    OfflineModeBottomPresenter offlineModeBottomPresenter2 = (OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0;
                    if (!offlineModeBottomPresenter2.f) {
                        OfflineModeSettingDialog offlineModeSettingDialog = offlineModeBottomPresenter2.d;
                        if (offlineModeSettingDialog != null) {
                            offlineModeSettingDialog.flowChangeToPauseView();
                        }
                        OfflineModeSettingDialog offlineModeSettingDialog2 = ((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).d;
                        if (offlineModeSettingDialog2 != null) {
                            offlineModeSettingDialog2.showNotWifiAlert(true);
                        }
                        OfflineModeBottomPresenter offlineModeBottomPresenter3 = (OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0;
                        offlineModeBottomPresenter3.f = true;
                        offlineModeBottomPresenter3.e.getValue().d.setValue(-1);
                        OfflineReportEvent.LJFF(4);
                    }
                } else if (num.intValue() == 4) {
                    ((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).f = false;
                    OfflineModeCacheVideoManager.LIZ().LJIIJJI();
                    OfflineModeSettingDialog offlineModeSettingDialog3 = ((OfflineModeBottomPresenter) aLambdaS924S0100000_40.l0).d;
                    if (offlineModeSettingDialog3 != null) {
                        offlineModeSettingDialog3.updateCacheButtonView();
                    }
                    OfflineReportEvent.LJI(5);
                    OfflineModeCacheVideoManager.LIZ().LJIIIZ(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        Integer num = (Integer) obj;
        if (OfflineModeCacheVideoManager.LIZ().LJJII() && num != null) {
            if (num.intValue() == 2 && OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 3) {
                OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                ((OfflineFeedParam) ((OfflineModeUIExt) aLambdaS924S0100000_40.l0).getFeedParam()).setEmptyList(1);
                OfflineModeCacheVideoManager.LIZ().LJFF(false, true);
            } else if (num.intValue() == 1) {
                OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                OfflineModeCacheVideoManager.LIZ().LJJ();
            } else if (num.intValue() == 3) {
                OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                OfflineModeCacheVideoManager.LIZ().LJFF(true, false);
            } else if (num.intValue() == 4 && OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 3) {
                OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                OfflineModeCacheVideoManager.LIZ().LIZLLL(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        boolean zIsAd;
        Long l;
        String strRelease;
        String str;
        float fFloatValue = ((Number) obj).floatValue();
        boolean z = false;
        C14AO c14ao = new C14AO(0);
        c14ao.LIZ = false;
        c14ao.LIZIZ = Boolean.TRUE;
        c14ao.LJIIJ = fFloatValue;
        Aweme aweme = DynamicLightCheck.LJ;
        if (aweme != null) {
            zIsAd = aweme.isAd();
        } else {
            zIsAd = false;
        }
        float fLIZ = C14AS.LIZ(fFloatValue, zIsAd);
        c14ao.LJ = fLIZ;
        C14AO c14ao2 = DynamicLightCheck.LIZLLL;
        String str2 = null;
        if (c14ao2 != null) {
            l = c14ao2.LIZJ;
        } else {
            l = null;
        }
        c14ao.LIZJ = l;
        Map<String, C14AO> map = VideoMaskChecker.LIZ;
        if (fLIZ < PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LIZLLL()) {
            z = true;
            C14AO c14ao3 = DynamicLightCheck.LIZLLL;
            if (c14ao3 != null) {
                str = c14ao3.LJI;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                C14AO c14ao4 = DynamicLightCheck.LIZLLL;
                if (c14ao4 != null) {
                    str2 = c14ao4.LJI;
                }
                sb.append(str2);
                sb.append(",AlphaLessThanThreshold");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "AlphaLessThanThreshold";
            }
        } else {
            C14AO c14ao5 = DynamicLightCheck.LIZLLL;
            if (c14ao5 == null || (strRelease = c14ao5.LJI) == null) {
                strRelease = "";
            }
        }
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c14ao.LJI = strRelease;
        c14ao.LIZLLL = z;
        Function1 function1 = (Function1) aLambdaS924S0100000_40.l0;
        if (function1 != null) {
            function1.invoke(c14ao);
        }
        DynamicLightCheck.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        InterfaceC20137713k4 interfaceC20137713k4LJIJJLI;
        FollowFeedDataContextImpl dataContext;
        FollowFeedList followFeedListLIZJ;
        List<FollowFeed> items;
        int currentPosition;
        C20234613zh feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Integer num = (Integer) obj;
        FollowFeedDetectUpdateComponent followFeedDetectUpdateComponent = (FollowFeedDetectUpdateComponent) aLambdaS924S0100000_40.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (followFeedDetectUpdateComponent.e && (interfaceC20137713k4LJIJJLI = followFeedDetectUpdateComponent.LJIJJLI()) != null && (dataContext = interfaceC20137713k4LJIJJLI.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null && (items = followFeedListLIZJ.getItems()) != null) {
            int iLJIJ = FollowFeedDetectUpdateComponent.LJIJ(items);
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI2 = followFeedDetectUpdateComponent.LJIJJLI();
            if (interfaceC20137713k4LJIJJLI2 != null && (feedContext = interfaceC20137713k4LJIJJLI2.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null) {
                currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            if (iLJIJ <= currentPosition) {
                followFeedDetectUpdateComponent.f = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - followFeedDetectUpdateComponent.d;
            if (jCurrentTimeMillis >= C20136513js.LIZLLL && !followFeedDetectUpdateComponent.g && C20136513js.LIZIZ && iLJIJ > iIntValue && iLJIJ <= iIntValue + 3) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_manual_detect_update", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("interval_time", String.valueOf(jCurrentTimeMillis))), "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "onPageSelected", "(I)V", "0");
                followFeedDetectUpdateComponent.g = true;
                FollowFeedIndicatorApi.LIZ.getClass();
                Disposable disposableSubscribe = RxExtKt.LIZ(C412200FzD.LIZ().reportReachEnd(3)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(followFeedDetectUpdateComponent, 81), 33), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(followFeedDetectUpdateComponent, 82), 33));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C03WC.LIZIZ(disposableSubscribe, followFeedDetectUpdateComponent.b);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        C20296114My event = (C20296114My) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = event.LIZJ;
            Aweme aweme = event.LIZLLL;
            ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIJIIJI(i, aweme, true);
            View view = event.LIZ;
            if (view != null) {
                CoverLoadComponent coverLoadComponent = (CoverLoadComponent) aLambdaS924S0100000_40.l0;
                Boolean bool = Boolean.TRUE;
                coverLoadComponent.getClass();
                view.setTag(R.id.cws, bool);
            }
            ImageInfo imageInfo = event.LJFF;
            if (imageInfo == null) {
                imageInfo = new ImageInfo(0, 0, 1);
            }
            ((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIJZLJL().XF0(new C14M8(String.valueOf(event.LIZIZ), Integer.valueOf(((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIJ()), Integer.valueOf(((CoverLoadComponent) aLambdaS924S0100000_40.l0).LJJIIZI(aweme, null)), Integer.valueOf(imageInfo.getWidth()), Integer.valueOf(imageInfo.getHeight()), Integer.valueOf(imageInfo.LIZJ), 0, ((CoverLoadComponent) aLambdaS924S0100000_40.l0).b, Long.valueOf(jCurrentTimeMillis)), aweme, Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$96(kotlin.jvm.internal.ALambdaS924S0100000_40 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$96(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(LottieGuide lottieGuide, int i) {
        super(1);
        this.$t = i;
        this.l0 = lottieGuide;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        ((FeedCacheCenterSafetyCheckTask) aLambdaS924S0100000_40.l0).getClass();
        ArrayList arrayList = new ArrayList();
        if (FeedDisasterRecoveryExperiment.LIZJ) {
            Iterator it = FeedCacheCenterService.LIZIZ().LJ("safeCheck:availableIds").iterator();
            while (it.hasNext()) {
                arrayList.add(new C20201113uI((String) it.next(), 0, 0, 0, null, null));
            }
        }
        if (((Boolean) FeedCacheSafeCheckIntervalRequestExp.LIZ.getValue()).booleanValue()) {
            FeedCacheLoader.LIZ.getClass();
            Iterator it2 = FeedCacheLoader.LJ().iterator();
            while (it2.hasNext()) {
                arrayList.add(new C20201113uI((String) it2.next(), 0, 0, 0, null, null));
            }
        }
        if (!arrayList.isEmpty()) {
            SafetyControlManager.LIZ.getClass();
            ArrayList<C08D0> arrayListLIZIZ = SafetyControlManager.LJ("feed_disaster_recovery", arrayList).LIZIZ();
            if (arrayListLIZIZ != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<C08D0> it3 = arrayListLIZIZ.iterator();
                while (it3.hasNext()) {
                    C08D0 next = it3.next();
                    C08D0 c08d0 = next;
                    String strLIZ = c08d0.LIZ();
                    if (strLIZ != null && strLIZ.length() != 0 && c08d0.LIZIZ()) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((C08D0) it4.next()).LIZJ());
                }
                if (!arrayList3.isEmpty()) {
                    CrashlyticsWrapper.log("FeedCacheCenterSafetyCheckTask", "doCheckTask() clearCache");
                    if (FeedDisasterRecoveryExperiment.LIZJ) {
                        FeedCacheCenterService.LIZIZ().LJI("safeCheck:clearById", arrayList3);
                    }
                    if (((Boolean) FeedCacheSafeCheckIntervalRequestExp.LIZ.getValue()).booleanValue()) {
                        FeedCacheLoader.LIZ.getClass();
                        FeedCacheLoader.LIZIZ(arrayList3);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        if (!((ArrayList) ((C554370Lhw) obj).LIZIZ).isEmpty()) {
            final FirstListenAwemeGuideComponent firstListenAwemeGuideComponent = (FirstListenAwemeGuideComponent) aLambdaS924S0100000_40.l0;
            firstListenAwemeGuideComponent.getClass();
            C20193213t1.LIZ(firstListenAwemeGuideComponent);
            ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
            Intrinsics.checkNotNullExpressionValue(firstListenAwemeGuideComponent.LIZIZ().requireContext(), "requireContext(...)");
            if (!iLocalTestService.LIZLLL() && firstListenAwemeGuideComponent.LIZIZ().isAdded()) {
                final Fragment fragmentLIZIZ = firstListenAwemeGuideComponent.LIZIZ();
                if (firstListenAwemeGuideComponent.f) {
                    firstListenAwemeGuideComponent.LJII();
                } else {
                    firstListenAwemeGuideComponent.f = true;
                    Keva repo = Keva.getRepo("listen_guide_keva");
                    if (repo.getBoolean("listen_bottom_guide_has_shown_key", false)) {
                        firstListenAwemeGuideComponent.LJII();
                    } else {
                        repo.storeBoolean("listen_bottom_guide_has_shown_key", true);
                        if (AnonymousClass0123.LIZ("describe_guide")) {
                            firstListenAwemeGuideComponent.LJI(fragmentLIZIZ.getView());
                        } else {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Context contextRequireContext = fragmentLIZIZ.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextRequireContext, null, null, false, false, 30, null);
                            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 3018));
                            View viewInflate = LayoutInflater.from(fragmentLIZIZ.requireContext()).inflate(R.layout.__res_0x7f0d21ab, (ViewGroup) null);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.oy6), new ACListenerS40S0100000_2(objectRef, 3017));
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ozb);
                            Context contextRequireContext2 = fragmentLIZIZ.requireContext();
                            IListenAwemeService iListenAwemeService = C816080Vt5.LIZ;
                            textView.setText(contextRequireContext2.getString(R.string.__res_0x7f1150f2, iListenAwemeService.getListenAwemeTitle()));
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.oza);
                            if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                                textView2.setText(fragmentLIZIZ.requireContext().getString(R.string.__res_0x7f1150f6, iListenAwemeService.getListenAwemeTitle()));
                            } else {
                                textView2.setText(fragmentLIZIZ.requireContext().getString(R.string.__res_0x7f1150f5, iListenAwemeService.getListenAwemeTitle()));
                            }
                            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                            builder.header(basicPanelDefaultHeader);
                            Intrinsics.checkNotNull(viewInflate);
                            builder.content(viewInflate);
                            builder.useToneBg(false);
                            builder.maxPanelHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 294, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: X.13tH
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    firstListenAwemeGuideComponent.LJI(fragmentLIZIZ.getView());
                                }
                            };
                            builder.getClass();
                            builder.LJIIJJI = onDismissListener;
                            ?? Build = builder.build();
                            objectRef.element = Build;
                            Build.show(firstListenAwemeGuideComponent.LIZIZ().getChildFragmentManager(), "");
                            ListenAwemeFragmentVM vm = firstListenAwemeGuideComponent.a.LIZ();
                            Intrinsics.checkNotNullParameter(vm, "vm");
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            C20139813kP.LJIIIIZZ(eventMapBuilder, vm);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_explain_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenExplainShow", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
                            C20193213t1.LIZIZ(firstListenAwemeGuideComponent);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$160(kotlin.jvm.internal.ALambdaS924S0100000_40 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$160(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$212(kotlin.jvm.internal.ALambdaS924S0100000_40 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$212(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws JSONException {
        List<Aweme> listLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        List<Aweme> listLIZ2;
        int iLIZLLL;
        String str;
        List<Aweme> awemeList;
        Integer numValueOf3;
        FeedEventCardClientData feedEventCardClientData;
        String strLJ;
        C439101gY c439101gY = (C439101gY) obj;
        ECSearchAlienCardComponent eCSearchAlienCardComponent = (ECSearchAlienCardComponent) aLambdaS924S0100000_40.l0;
        eCSearchAlienCardComponent.getClass();
        if (c439101gY != null && (listLIZ = c439101gY.LIZ()) != null && (numValueOf = Integer.valueOf(listLIZ.size())) != null && numValueOf.intValue() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertAlienCard: current index = ");
            sb.append(eCSearchAlienCardComponent.LJJLIL());
            sb.append(" offset = ");
            C14BG c14bg = eCSearchAlienCardComponent.f12041m;
            if (c14bg != null) {
                numValueOf2 = Integer.valueOf(c14bg.LIZLLL());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            Logger.d("ECSearchAlienCard", StringBuilderCache.release(sb));
            if (c439101gY != null && (listLIZ2 = c439101gY.LIZ()) != null) {
                eCSearchAlienCardComponent.l = listLIZ2;
                int iLJJLIL = eCSearchAlienCardComponent.LJJLIL();
                C14BG c14bg2 = eCSearchAlienCardComponent.f12041m;
                if (c14bg2 != null) {
                    iLIZLLL = c14bg2.LIZLLL();
                } else {
                    iLIZLLL = 1;
                }
                eCSearchAlienCardComponent.k = iLJJLIL + iLIZLLL;
                int i = 0;
                for (Object obj2 : listLIZ2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj2;
                    int i3 = eCSearchAlienCardComponent.k + i;
                    FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                    if (feedEventCardInfo != null) {
                        str = feedEventCardInfo.feData;
                    } else {
                        str = null;
                    }
                    String str2 = "";
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("cache_key");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        JSONObject jSONObject2 = new JSONObject();
                        C14BG c14bg3 = eCSearchAlienCardComponent.f12041m;
                        if (c14bg3 != null && (strLJ = c14bg3.LJ()) != null) {
                            str2 = strLJ;
                        }
                        jSONObject2.put("pitaya_trace_id", str2);
                        jSONObject2.put("rank", i3);
                        jSONObject2.put("aweme_id", aweme.getAid());
                        jSONObject2.put("enter_from", "general_search");
                        jSONObject2.put("sub_enter_from", "general_search_inner");
                        jSONObject.put("logExtraDict", jSONObject2);
                        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo2 != null) {
                            feedEventCardInfo2.feData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        str2 = strOptString;
                    }
                    FeedEventCardInfo feedEventCardInfo3 = aweme.feedEventCardInfo;
                    if (feedEventCardInfo3 != null && (feedEventCardClientData = feedEventCardInfo3.clientData) != null) {
                        awemeList = feedEventCardClientData.getAwemeList();
                    } else {
                        awemeList = null;
                    }
                    if (str2.length() > 0 && awemeList != null && !awemeList.isEmpty()) {
                        HunterDataManager.INSTANCE.relateAwemesForKey(awemeList, str2);
                    }
                    InsertResult insertResultLJIIJJI = eCSearchAlienCardComponent.a.feedDataContext().LJIIJJI("search", aweme, i3);
                    if (insertResultLJIIJJI != null && insertResultLJIIJJI.getStatusCode() == 0) {
                        ECSearchAlienCardComponent.LJJZ(eCSearchAlienCardComponent, c439101gY, "success", null, aweme.getAid(), 4);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("insert card failed, status code = ");
                        if (insertResultLJIIJJI != null) {
                            numValueOf3 = Integer.valueOf(insertResultLJIIJJI.getStatusCode());
                        } else {
                            numValueOf3 = null;
                        }
                        sb2.append(numValueOf3);
                        Logger.e("ECSearchAlienCard", StringBuilderCache.release(sb2));
                        ECSearchAlienCardComponent.LJJZ(eCSearchAlienCardComponent, c439101gY, "failed", "104", null, 8);
                    }
                    i = i2;
                }
            }
        } else {
            ECSearchAlienCardComponent.LJJZ(eCSearchAlienCardComponent, c439101gY, "failed", "103", null, 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws Resources.NotFoundException {
        Boolean bool;
        String string;
        String string2;
        Resources resources;
        Resources resources2;
        LiveNoticeSubscribeResponse liveNoticeSubscribeResponse = (LiveNoticeSubscribeResponse) obj;
        if (liveNoticeSubscribeResponse.status_code == 0) {
            if (C2125008Eb.LIZ(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ())) {
                Context contextP = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
                if (contextP != null && (resources2 = contextP.getResources()) != null) {
                    string = resources2.getString(R.string.__res_0x7f111c75, ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJLIIIJ(Long.valueOf(liveNoticeSubscribeResponse.getReservationCount())));
                } else {
                    string = null;
                }
                DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), string).show();
                Context contextP2 = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP();
                if (contextP2 != null && (resources = contextP2.getResources()) != null) {
                    string2 = resources.getString(R.string.__res_0x7f111c74, ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJLIIIJ(Long.valueOf(liveNoticeSubscribeResponse.getReservationCount())));
                } else {
                    string2 = null;
                }
                FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter = (FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).A);
                sb.append(" | ");
                sb.append(string2);
                feedLiveBottomAnnouncePresenter.LJJLIL(StringBuilderCache.release(sb));
            } else if (liveNoticeSubscribeResponse.getReservationStatus() == 1) {
                DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bfc).show();
                ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJL();
                FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter2 = (FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0;
                feedLiveBottomAnnouncePresenter2.getClass();
                C556270Ll0.LIZ(feedLiveBottomAnnouncePresenter2.getView(), new ALambdaS871S0100000_40(feedLiveBottomAnnouncePresenter2, 63));
            }
            Aweme awemeLJJIJLIJ = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                if (liveNoticeSubscribeResponse.getReservationStatus() == 1) {
                    bool = Boolean.TRUE;
                } else {
                    bool = Boolean.FALSE;
                }
                awemeLJJIJLIJ.hasSubscribe = bool;
            }
            Aweme awemeLJJIJLIJ2 = ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                awemeLJJIJLIJ2.liveAppointmentReserveNums = liveNoticeSubscribeResponse.getReservationCount();
            }
        } else {
            DmtToast.makeNeutralToast(((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).LJJIZ().mFeedContext.getContextP(), R.string.__res_0x7f111bf8).show();
        }
        ((FeedLiveBottomAnnouncePresenter) aLambdaS924S0100000_40.l0).E = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) throws Resources.NotFoundException {
        Aweme aweme;
        UrlModel avatarMedium;
        Aweme aweme2;
        UrlModel avatarMedium2;
        Aweme aweme3;
        UrlModel avatarMedium3;
        User author;
        User author2;
        ECKolVideoListResponse data = (ECKolVideoListResponse) obj;
        C149I c149i = ((KolFeedFragment) aLambdaS924S0100000_40.l0).A;
        if (c149i != null) {
            Intrinsics.checkNotNull(data);
            Intrinsics.checkNotNullParameter(data, "data");
            long jLIZJ = data.LIZJ();
            if (jLIZJ > 99) {
                Locale locale = Locale.getDefault();
                String string = c149i.LIZ.getContext().getResources().getString(R.string.__res_0x7f1117f5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(locale, string, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                Locale locale2 = Locale.getDefault();
                String string2 = c149i.LIZ.getContext().getResources().getString(R.string.__res_0x7f1117f5);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(locale2, string2, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView = c149i.LIZJ;
                if (textView != null) {
                    textView.setText(str);
                }
                DmtTextView dmtTextView = c149i.LJIILL;
                if (dmtTextView != null) {
                    dmtTextView.setText(str2);
                }
            } else {
                Locale locale3 = Locale.getDefault();
                String string3 = c149i.LIZ.getContext().getResources().getString(R.string.__res_0x7f1117f4);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String str3 = String.format(locale3, string3, Arrays.copyOf(new Object[]{Long.valueOf(jLIZJ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                Locale locale4 = Locale.getDefault();
                String string4 = c149i.LIZ.getContext().getResources().getString(R.string.__res_0x7f1117f4);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String str4 = String.format(locale4, string4, Arrays.copyOf(new Object[]{Long.valueOf(jLIZJ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                TextView textView2 = c149i.LIZJ;
                if (textView2 != null) {
                    textView2.setText(str3);
                }
                DmtTextView dmtTextView2 = c149i.LJIILL;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(str4);
                }
            }
            List<Aweme> listLIZLLL = data.LIZLLL();
            if (listLIZLLL != null) {
                aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, 0);
            } else {
                aweme = null;
            }
            SimpleDraweeView simpleDraweeView = c149i.LJIIL;
            if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                avatarMedium = author2.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            FrescoHelper.LIZJ(simpleDraweeView, avatarMedium);
            SimpleDraweeView simpleDraweeView2 = c149i.LJIIL;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setVisibility(0);
            }
            List<Aweme> listLIZLLL2 = data.LIZLLL();
            if (listLIZLLL2 != null) {
                aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL2, 1);
            } else {
                aweme2 = null;
            }
            SimpleDraweeView simpleDraweeView3 = c149i.LJIILIIL;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                avatarMedium2 = author.getAvatarMedium();
            } else {
                avatarMedium2 = null;
            }
            FrescoHelper.LIZJ(simpleDraweeView3, avatarMedium2);
            SimpleDraweeView simpleDraweeView4 = c149i.LJIILIIL;
            if (simpleDraweeView4 != null) {
                simpleDraweeView4.setVisibility(0);
            }
            List<Aweme> listLIZLLL3 = data.LIZLLL();
            if (listLIZLLL3 != null && (aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL3, 2)) != null) {
                SimpleDraweeView simpleDraweeView5 = c149i.LJIILJJIL;
                User author3 = aweme3.getAuthor();
                if (author3 != null) {
                    avatarMedium3 = author3.getAvatarMedium();
                } else {
                    avatarMedium3 = null;
                }
                FrescoHelper.LIZJ(simpleDraweeView5, avatarMedium3);
                SimpleDraweeView simpleDraweeView6 = c149i.LJIILJJIL;
                if (simpleDraweeView6 != null) {
                    simpleDraweeView6.setVisibility(0);
                }
            } else {
                SimpleDraweeView simpleDraweeView7 = c149i.LJIILJJIL;
                if (simpleDraweeView7 != null) {
                    simpleDraweeView7.setVisibility(8);
                }
            }
            Context context = c149i.LIZ.getContext();
            int i = (int) jLIZJ;
            if (context != null) {
                C149R c149r = new C149R();
                c149r.LJ = Integer.valueOf(i);
                C1067640dmR.LIZIZ(c149r, context, null);
            }
        }
        final KolFeedFragment kolFeedFragment = (KolFeedFragment) aLambdaS924S0100000_40.l0;
        FrameLayout frameLayout = kolFeedFragment.z;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.149L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C149I c149i2 = kolFeedFragment.A;
                    if (c149i2 != null) {
                        c149i2.LIZ.setVisibility(0);
                    }
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS924S0100000_40 aLambdaS924S0100000_40, Object obj) {
        List<FollowFeed> items;
        int size;
        FollowFeed followFeed;
        int iIntValue;
        int i;
        FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Integer numValueOf;
        FollowFeedDataContextImpl dataContext;
        FollowFeedList followFeedListLIZJ;
        Integer num;
        FollowFeedDataContextImpl dataContext2;
        FollowFeedList followFeedListLIZJ2;
        Integer num2 = (Integer) obj;
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).LJIIZILJ();
        List<FollowFeed> items2 = null;
        if (interfaceC20137713k4LJIIZILJ != null && (dataContext2 = interfaceC20137713k4LJIIZILJ.getDataContext()) != null && (followFeedListLIZJ2 = dataContext2.LIZJ()) != null) {
            items = followFeedListLIZJ2.getItems();
        } else {
            items = null;
        }
        if (num2.intValue() >= 1) {
            int iIntValue2 = num2.intValue();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            if (iIntValue2 < size && items != null) {
                Intrinsics.checkNotNull(num2);
                FollowFeed followFeed2 = items.get(num2.intValue());
                if (followFeed2 != null && !followFeed2.isFromSort() && (followFeed = items.get(num2.intValue() - 1)) != null && followFeed.isFromSort()) {
                    Intrinsics.checkNotNull(num2);
                    int iIntValue3 = num2.intValue();
                    C1318760kJT c1318760kJT = ((FollowPageLastViewComponent) aLambdaS924S0100000_40.l0).d;
                    if (c1318760kJT != null && (num = (Integer) c1318760kJT.get("key_last_read_Index", 0)) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (iIntValue3 == iIntValue) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                    eventMapBuilderNewBuilder.appendParam("is_accurate", i);
                    eventMapBuilderNewBuilder.appendParam("new_position", iIntValue3);
                    eventMapBuilderNewBuilder.appendParam("old_position", iIntValue);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_reach_end_position", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "mobLastViewPosition", "(III)V", ProfileManager.VERSION);
                    FollowPageLastViewComponent followPageLastViewComponent = (FollowPageLastViewComponent) aLambdaS924S0100000_40.l0;
                    int iIntValue4 = num2.intValue();
                    followPageLastViewComponent.getClass();
                    InterfaceC927910a94 interfaceC927910a94 = (InterfaceC927910a94) followPageLastViewComponent.LJIIJ(InterfaceC927910a94.class);
                    if (interfaceC927910a94 != null && !interfaceC927910a94.isSkylightShowing() && (followFeedLastReadViewDelegate = followPageLastViewComponent.e) != null && !followFeedLastReadViewDelegate.LIZJ) {
                        if (C1030290coC.LIZ()) {
                            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ2 = followPageLastViewComponent.LJIIZILJ();
                            if (interfaceC20137713k4LJIIZILJ2 != null && (dataContext = interfaceC20137713k4LJIIZILJ2.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null) {
                                items2 = followFeedListLIZJ.getItems();
                            }
                            String str = C20218513x6.LIZ;
                            if (items2 != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items2, iIntValue4)) != null && (aweme = baseFlowFeed.getAweme()) != null && (numValueOf = Integer.valueOf(aweme.getAwemeType())) != null && numValueOf.intValue() == 5001) {
                                C19914612pB.LIZIZ();
                            } else {
                                FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate2 = followPageLastViewComponent.e;
                                if (followFeedLastReadViewDelegate2 != null) {
                                    FollowFeedLastReadViewDelegate.LIZJ(followFeedLastReadViewDelegate2);
                                }
                            }
                        } else {
                            FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate3 = followPageLastViewComponent.e;
                            if (followFeedLastReadViewDelegate3 != null) {
                                FollowFeedLastReadViewDelegate.LIZJ(followFeedLastReadViewDelegate3);
                            }
                        }
                        TrackerAttributionWrapper.LIZLLL("homepage_follow_reach_old_feed", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageLastViewComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageLastViewComponent", "showLastReadView", "(I)V", "0");
                        C1318760kJT c1318760kJT2 = followPageLastViewComponent.d;
                        if (c1318760kJT2 != null) {
                            c1318760kJT2.bl1(0, "key_last_read_Index");
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(KolFeedModel kolFeedModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = kolFeedModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$105(kotlin.jvm.internal.ALambdaS924S0100000_40 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS924S0100000_40.invoke$105(kotlin.jvm.internal.ALambdaS924S0100000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS924S0100000_40(C135U c135u, int i) {
        super(1);
        this.$t = i;
        this.l0 = c135u;
    }
}
