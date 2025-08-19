package kotlin.jvm.internal;

import O.O;
import X.AbstractC20184013rX;
import X.AbstractC21647719h2;
import X.AnonymousClass1417;
import X.AnonymousClass1431;
import X.AnonymousClass1437;
import X.C08NI;
import X.C0IT4;
import X.C0LOC;
import X.C0YTX;
import X.C0YVD;
import X.C0YWY;
import X.C1025120cfr;
import X.C1027790ckA;
import X.C10JK;
import X.C1231210i2G;
import X.C1328480kZ9;
import X.C1348600l5b;
import X.C1351190l9m;
import X.C13A7;
import X.C13AC;
import X.C13EK;
import X.C13FI;
import X.C13FQ;
import X.C13FV;
import X.C13GW;
import X.C13GX;
import X.C13HO;
import X.C13HS;
import X.C13I1;
import X.C13O1;
import X.C13QJ;
import X.C13QO;
import X.C13QS;
import X.C13QU;
import X.C13SN;
import X.C13Y4;
import X.C140P;
import X.C145N;
import X.C146D;
import X.C14B2;
import X.C14BI;
import X.C14BM;
import X.C14BN;
import X.C14BO;
import X.C14C4;
import X.C14D6;
import X.C14EJ;
import X.C14EO;
import X.C14FT;
import X.C14H4;
import X.C14IL;
import X.C14IU;
import X.C14J1;
import X.C1671130tTo;
import X.C1673830tYA;
import X.C1690690tzM;
import X.C1903680zWt;
import X.C19920112q4;
import X.C19920312q6;
import X.C19931312rs;
import X.C1BTA;
import X.C1DG2;
import X.C20021813Fl;
import X.C20027413Hp;
import X.C20033313Jw;
import X.C20055213Sh;
import X.C20101913eI;
import X.C20108013fH;
import X.C20109213fT;
import X.C20112813g3;
import X.C20113213g7;
import X.C20114413gJ;
import X.C20118413gx;
import X.C20132713jG;
import X.C20139813kP;
import X.C20140413kV;
import X.C20182413rH;
import X.C20183113rO;
import X.C20183213rP;
import X.C20184613rd;
import X.C20188513sG;
import X.C20188813sJ;
import X.C20193213t1;
import X.C20194613tF;
import X.C20203513ug;
import X.C20210413vn;
import X.C20210513vo;
import X.C20231013z7;
import X.C20231113z8;
import X.C202386140v;
import X.C202436142t;
import X.C202476144h;
import X.C202500145f;
import X.C202522146b;
import X.C20269114Co;
import X.C20278914Gi;
import X.C20285214It;
import X.C20285714Iy;
import X.C20293114Lu;
import X.C20295714Mu;
import X.C21331418Td;
import X.C2194581Ao1;
import X.C2334661GKf;
import X.C337680D5n;
import X.C383850Eua;
import X.C539701wm;
import X.C565630M0g;
import X.C817760Vvn;
import X.C951690alQ;
import X.HandlerC202524146d;
import X.InterfaceC1022320cbL;
import X.InterfaceC1067880dmp;
import X.InterfaceC1234520i7b;
import X.InterfaceC1324110kS6;
import X.InterfaceC1646010spI;
import X.InterfaceC19929012rV;
import X.InterfaceC20110413ff;
import X.InterfaceC20176913qO;
import X.InterfaceC20207113vG;
import X.InterfaceC202502145h;
import X.InterfaceC20268814Cl;
import X.InterfaceC20284614In;
import X.InterfaceC21562519Ka;
import X.InterfaceC561550LtW;
import X.InterfaceC944980aab;
import X.RunnableC1353450lDQ;
import X.RunnableC20014913Cu;
import Y.ACallableS3S1201000_40;
import Y.AConsumerS127S0100000_40;
import Y.AObjectS177S0100000_40;
import Y.ATListenerS645S0100000_40;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.clientai.ClientAIServiceImpl;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlService;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlServiceKt;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.shopping.api.video.CodecType;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.window.shop.repository.tab.entity.ProductVideoVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.TopViewMaskManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutNotesLandingStyleAB;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.CoverLoadComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutMainComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutQuestionCacheComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutRepoComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.TopSearchBarComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.lynx.HangoutLynxLoadPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter.CardClickInterceptor;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.C2PublishPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.CardExposePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.FeedPreloadPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.InnerCachePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.LandInLabelPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.MobFlushPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.RouteGroupPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.TopDividerPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.WidgetOuterGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.RecentShowItemsPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.VideoPlayUIListenerProxy;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.monitor.VideoPlayPerfMonitor;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView;
import com.bytedance.imc.resource.db.IMCResourceDataBaseHelper;
import com.bytedance.imc.resource.utils.DynamicUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.portrait.api.MutablePortraitProducer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedGuidePresenter;
import com.ss.android.ugc.aweme.ad.video.AdVideoBrandUIPresenter;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.appointment.extend.FeedLiveBottomAnnouncePresenter;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire.QuestionCacheComponent;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECLegacyVideoPlayer;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForNative;
import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayView;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PreloadParseAdapterAB;
import com.ss.android.ugc.aweme.familiar.performance.view.FeedFamiliarAsyncInflater;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter;
import com.ss.android.ugc.aweme.feed.helper.SafetyVideoExpireCacheController;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedGlobalUnwatchHandlerComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedManualResolutionComponent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedVideoBitrateConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button.FeedTabGuideBtnPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure;
import com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggModule;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiPreloadPresenter;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLivePagingManager;
import com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.FollowLiveSkyLightVHPlayManager;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator;
import com.ss.android.ugc.aweme.feedliveshare.operators.LiveFeedOperator;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.view.FsFloatWindowRecyclerview;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray.GrayConfigManager;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.HomepageBottomSkinManagerOp;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MANightClearViewCachesComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MAPlayerComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.guide.action.FavouriteGuide;
import com.ss.android.ugc.aweme.listen.guide.action.PlayModeActionGuide;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.service.MediaSessionController;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.module.root.LACommonPageRootModule;
import com.ss.android.ugc.aweme.listen.v2.module.root.LACompilationPageRootModule;
import com.ss.android.ugc.aweme.listen.v2.module.root.LAMusicCardPageRootModule;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeCompilationPageFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeMusicCardPageFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.ml.train.ByteNNAITrainer;
import com.ss.android.ugc.aweme.ml.train.SmartCommonPreloadTrainServiceImpl;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.LongVideoQuestionCacheComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.RefreshMobComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.core.player.TTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.UniMusicPlayerBizScene;
import com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView;
import com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentUIModule;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.openauthorize.AuthJumpThirdActivity;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.impl.util.EngineDaspParamHelper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.ColdBootAsyncSessionProvider;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider.DefaultSessionCallback;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.AccelerateControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.ColdBootAsyncControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.recycler.MultipleSessionRecycler;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.feed.strategy.AsyncStrategyHandler;
import com.ss.android.ugc.aweme.rank.impl.feed.strategy.SimilarStrategyHandler;
import com.ss.android.ugc.aweme.rank.impl.recommend.AwemeRankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRDataProvider;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene;
import com.ss.android.ugc.aweme.search.common.aliencard.ECSearchAlienCardComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ui.csr.EyeProtectionSettingActivity;
import com.ss.android.ugc.aweme.share.component.MAShareComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.external.ma.MAXBizComponent;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp2;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp3;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp4;
import com.ss.android.ugc.aweme.video.simplayer.KeepState;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.incentive_social.sendgold.refactor.SendGoldPresenterV2;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.ImageError;
import com.ss.android.ugc.playerkit.radar.analyzer.HideCoverTimeoutAnalyzer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.HangoutCard;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.ss.ugc.clientai.train.AITrainManager;
import com.ss.ugc.clientai.train.TrainResult;
import com.ss.ugc.clientai.train.TrainStatus;
import com.ss.ugc.clientai.train.TrainTaskInfo;
import com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ALambdaS871S0100000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C1025120cfr c1025120cfr, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1025120cfr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C1027790ckA c1027790ckA, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1027790ckA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(InterfaceC1067880dmp interfaceC1067880dmp, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1067880dmp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C1348600l5b c1348600l5b, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1348600l5b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C1351190l9m c1351190l9m, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1351190l9m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C13FI c13fi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c13fi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(C13GW c13gw, C13GW<C13FV> c13gw2) {
        super(0);
        this.$t = c13gw2;
        this.l0 = c13gw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C13SN c13sn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c13sn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(InterfaceC20110413ff interfaceC20110413ff, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC20110413ff;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C20182413rH c20182413rH, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20182413rH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AbstractC20184013rX abstractC20184013rX, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC20184013rX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AnonymousClass1417 anonymousClass1417, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1417;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C202436142t c202436142t, int i) {
        super(0);
        this.$t = i;
        this.l0 = c202436142t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C202476144h c202476144h, int i) {
        super(0);
        this.$t = i;
        this.l0 = c202476144h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C145N c145n, int i) {
        super(0);
        this.$t = i;
        this.l0 = c145n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C202500145f c202500145f, int i) {
        super(0);
        this.$t = i;
        this.l0 = c202500145f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C202522146b c202522146b, int i) {
        super(0);
        this.$t = i;
        this.l0 = c202522146b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C14BO c14bo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14bo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C20278914Gi c20278914Gi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20278914Gi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C14H4 c14h4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14h4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C20285714Iy c20285714Iy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20285714Iy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C2194581Ao1 c2194581Ao1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2194581Ao1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(Cursor cursor, int i) {
        super(0);
        this.$t = i;
        this.l0 = cursor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SQLiteDatabase sQLiteDatabase, int i) {
        super(0);
        this.$t = i;
        this.l0 = sQLiteDatabase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ClientAIServiceImpl clientAIServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = clientAIServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(RevenueImageUrlService revenueImageUrlService, int i) {
        super(0);
        this.$t = i;
        this.l0 = revenueImageUrlService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ProductVideoVO productVideoVO, int i) {
        super(0);
        this.$t = i;
        this.l0 = productVideoVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DuxPopover duxPopover, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxPopover;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TopViewMaskManager topViewMaskManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = topViewMaskManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TopViewSdkStyleHelper topViewSdkStyleHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = topViewSdkStyleHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(CoverLoadComponent coverLoadComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = coverLoadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HangoutMainComponent hangoutMainComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hangoutMainComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HangoutQuestionCacheComponent hangoutQuestionCacheComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hangoutQuestionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HangoutRepoComponent hangoutRepoComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = hangoutRepoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TopSearchBarComponent topSearchBarComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = topSearchBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HangoutLynxLoadPresenter hangoutLynxLoadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = hangoutLynxLoadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(CardClickInterceptor cardClickInterceptor, int i) {
        super(0);
        this.$t = i;
        this.l0 = cardClickInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(BackHotGuidePresenter backHotGuidePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = backHotGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C2PublishPresenter c2PublishPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2PublishPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(CardExposePresenter cardExposePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = cardExposePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LandInLabelPresenter landInLabelPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = landInLabelPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MobFlushPresenter mobFlushPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = mobFlushPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(PageReportPresenter pageReportPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageReportPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(RouteGroupPresenter routeGroupPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = routeGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(WidgetOuterGuidePresenter widgetOuterGuidePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = widgetOuterGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(BaseFragmentPresenter baseFragmentPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseFragmentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(CellShowPresenter cellShowPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = cellShowPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(RecentShowItemsPresenter recentShowItemsPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = recentShowItemsPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SimpleVideoView simpleVideoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = simpleVideoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(JsonArray jsonArray, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsonArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MutablePortraitProducer mutablePortraitProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = mutablePortraitProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AdDetailFeedGuidePresenter adDetailFeedGuidePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = adDetailFeedGuidePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AdVideoBrandUIPresenter adVideoBrandUIPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = adVideoBrandUIPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedLiveBottomAnnouncePresenter feedLiveBottomAnnouncePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedLiveBottomAnnouncePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(KeepBgPlayService keepBgPlayService, int i) {
        super(0);
        this.$t = i;
        this.l0 = keepBgPlayService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LPPresenter lPPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lPPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AbsHotStartRefreshComponent absHotStartRefreshComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = absHotStartRefreshComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(QuestionCacheComponent questionCacheComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = questionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECLegacyVideoPlayer eCLegacyVideoPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCLegacyVideoPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECVideoBoxForGift eCVideoBoxForGift, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoBoxForGift;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECVideoBoxForGiftList eCVideoBoxForGiftList, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoBoxForGiftList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECVideoBoxForLynx eCVideoBoxForLynx, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoBoxForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SimVideoBoxForLynx simVideoBoxForLynx, int i) {
        super(0);
        this.$t = i;
        this.l0 = simVideoBoxForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SimVideoBoxForNative simVideoBoxForNative, int i) {
        super(0);
        this.$t = i;
        this.l0 = simVideoBoxForNative;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SimilarAdFeedComponent similarAdFeedComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = similarAdFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DeclarativeVideoPlayBox declarativeVideoPlayBox, int i) {
        super(0);
        this.$t = i;
        this.l0 = declarativeVideoPlayBox;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(IDetailFeedContext iDetailFeedContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = iDetailFeedContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(MVPDataExtension mVPDataExtension, MVPDataExtension<PARAM, T> mVPDataExtension2) {
        super(0);
        this.$t = mVPDataExtension2;
        this.l0 = mVPDataExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedFamiliarAsyncInflater feedFamiliarAsyncInflater, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedFamiliarAsyncInflater;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedBottomBtnTemplatePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedAcceptCocreatePresenter feedAcceptCocreatePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedAcceptCocreatePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SafetyVideoExpireCacheController safetyVideoExpireCacheController, int i) {
        super(0);
        this.$t = i;
        this.l0 = safetyVideoExpireCacheController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FollowFeedGlobalUnwatchHandlerComponent followFeedGlobalUnwatchHandlerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = followFeedGlobalUnwatchHandlerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ChildFragmentVO childFragmentVO, int i) {
        super(0);
        this.$t = i;
        this.l0 = childFragmentVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FollowFeedDataContextImpl followFeedDataContextImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = followFeedDataContextImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedTabGuideBtnPresenter feedTabGuideBtnPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedTabGuideBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TabLandGuideModule tabLandGuideModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = tabLandGuideModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = tabLandGuideVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(BlockSwipeUpProcedure blockSwipeUpProcedure, int i) {
        super(0);
        this.$t = i;
        this.l0 = blockSwipeUpProcedure;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FamiliarCachePreloadServiceImpl familiarCachePreloadServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = familiarCachePreloadServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DiggViewModel diggViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = diggViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(IconDiggModule iconDiggModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = iconDiggModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedBottomMaskPresenter feedBottomMaskPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedBottomMaskPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedPoiPreloadPresenter feedPoiPreloadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedPoiPreloadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FollowSkyLightLiveBiz followSkyLightLiveBiz, int i) {
        super(0);
        this.$t = i;
        this.l0 = followSkyLightLiveBiz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = followLiveSkyLightVHPlayManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(CommonFeedTagManager commonFeedTagManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonFeedTagManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HostRecommendFeedOperator hostRecommendFeedOperator, int i) {
        super(0);
        this.$t = i;
        this.l0 = hostRecommendFeedOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LiveFeedOperator liveFeedOperator, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveFeedOperator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(OperatorSyncNotifier operatorSyncNotifier, int i) {
        super(0);
        this.$t = i;
        this.l0 = operatorSyncNotifier;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedShareFragmentPanel feedShareFragmentPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedShareFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedVoipShareFragment feedVoipShareFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedVoipShareFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FollowRedPointComponentNew followRedPointComponentNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = followRedPointComponentNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(com.ss.android.ugc.aweme.groot.questionnaire.interact.QuestionCacheComponent questionCacheComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = questionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HomepageBottomSkinManagerOp homepageBottomSkinManagerOp, int i) {
        super(0);
        this.$t = i;
        this.l0 = homepageBottomSkinManagerOp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MANightClearViewCachesComponent mANightClearViewCachesComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mANightClearViewCachesComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MAPlayerComponent mAPlayerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAPlayerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MediaSessionController mediaSessionController, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaSessionController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lACompilationBaseScrollPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LABaseSeekBarPresenter lABaseSeekBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lABaseSeekBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ListenAwemeCompilationPageFragment listenAwemeCompilationPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = listenAwemeCompilationPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ListenAwemeFragment listenAwemeFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = listenAwemeFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ListenAwemeMusicCardPageFragment listenAwemeMusicCardPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = listenAwemeMusicCardPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SmartCommonPreloadTrainServiceImpl smartCommonPreloadTrainServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = smartCommonPreloadTrainServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LongVideoQuestionCacheComponent longVideoQuestionCacheComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = longVideoQuestionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(RefreshMobComponent refreshMobComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = refreshMobComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DynamicInsertComponent dynamicInsertComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = dynamicInsertComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TextExtraStruct textExtraStruct, int i) {
        super(0);
        this.$t = i;
        this.l0 = textExtraStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TTMusicPlayer tTMusicPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTMusicPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(UniMusicPlayerBizScene uniMusicPlayerBizScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = uniMusicPlayerBizScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C2FeedPreloader c2FeedPreloader, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2FeedPreloader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(IconCommentUIModule iconCommentUIModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = iconCommentUIModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AuthJumpThirdActivity authJumpThirdActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = authJumpThirdActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AuthInfoV4Response authInfoV4Response, int i) {
        super(0);
        this.$t = i;
        this.l0 = authInfoV4Response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AuthLevelViewModel authLevelViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = authLevelViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(EngineDaspParamHelper engineDaspParamHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = engineDaspParamHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(PlaySessionManagerV3 playSessionManagerV3, int i) {
        super(0);
        this.$t = i;
        this.l0 = playSessionManagerV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DefaultSessionProvider defaultSessionProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultSessionProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AccelerateControl accelerateControl, int i) {
        super(0);
        this.$t = i;
        this.l0 = accelerateControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ColdBootAsyncControl coldBootAsyncControl, int i) {
        super(0);
        this.$t = i;
        this.l0 = coldBootAsyncControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MultipleSessionRecycler multipleSessionRecycler, int i) {
        super(0);
        this.$t = i;
        this.l0 = multipleSessionRecycler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(PlaySessionV3 playSessionV3, int i) {
        super(0);
        this.$t = i;
        this.l0 = playSessionV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveLifePitayaPreloadInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(RankSimpleModel rankSimpleModel, RankSimpleModel<T> rankSimpleModel2) {
        super(0);
        this.$t = rankSimpleModel2;
        this.l0 = rankSimpleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AwemeRankSimpleModel awemeRankSimpleModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeRankSimpleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(RFRScene rFRScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = rFRScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECSearchAlienCardComponent eCSearchAlienCardComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCSearchAlienCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(EyeProtectionSettingActivity eyeProtectionSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = eyeProtectionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MAShareComponent mAShareComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAShareComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(MAXBizComponent mAXBizComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mAXBizComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(UniMusicPlaySession uniMusicPlaySession, int i) {
        super(0);
        this.$t = i;
        this.l0 = uniMusicPlaySession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(DVideoPreloadManager dVideoPreloadManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = dVideoPreloadManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(TTAsyncSimPlayer tTAsyncSimPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTAsyncSimPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(SendGoldPresenterV2 sendGoldPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = sendGoldPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(PrepareData prepareData, int i) {
        super(0);
        this.$t = i;
        this.l0 = prepareData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(HideCoverTimeoutAnalyzer hideCoverTimeoutAnalyzer, int i) {
        super(0);
        this.$t = i;
        this.l0 = hideCoverTimeoutAnalyzer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AITrainManager aITrainManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = aITrainManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ByteLangDeviceExecution byteLangDeviceExecution, int i) {
        super(0);
        this.$t = i;
        this.l0 = byteLangDeviceExecution;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(List list, List<? extends Aweme> list2) {
        super(0);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS871S0100000_40(Ref.ObjectRef objectRef, Ref.ObjectRef<C13O1> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l0 = objectRef;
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
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (FeedFamiliarAsyncInflater) aLambdaS871S0100000_40.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((DiggViewModel) aLambdaS871S0100000_40.l0).h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (FeedVoipShareFragment) aLambdaS871S0100000_40.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((FeedVoipShareFragment) aLambdaS871S0100000_40.l0).K;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (Cursor) aLambdaS871S0100000_40.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((MVPDataExtension) aLambdaS871S0100000_40.l0).createPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return C14B2.LIZ((C2194581Ao1) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((FeedBottomBtnTemplatePresenter) aLambdaS871S0100000_40.l0).q.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aLambdaS871S0100000_40.l0;
        if (!feedBottomBtnTemplatePresenter.f9806t) {
            feedBottomBtnTemplatePresenter.LJJJZ(TriggerStrategy.STAY_TIME);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C140P) ((FollowFeedGlobalUnwatchHandlerComponent) aLambdaS871S0100000_40.l0).LJIIJ(C140P.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((ChildFragmentVO) aLambdaS871S0100000_40.l0).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((ChildFragmentVO) aLambdaS871S0100000_40.l0).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final FollowFeedDataContextImpl followFeedDataContextImpl = (FollowFeedDataContextImpl) aLambdaS871S0100000_40.l0;
        return new InterfaceC1022320cbL<FollowFeedListWrapper>() { // from class: X.13k2
            @Override // X.InterfaceC1022320cbL
            public final void onFail() {
            }

            @Override // X.InterfaceC1022320cbL
            public final void LIZ(int i, final FollowFeedListWrapper response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (i != 1) {
                    if (i == 4) {
                        final FollowFeedDataContextImpl followFeedDataContextImpl2 = followFeedDataContextImpl;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.12qy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                followFeedDataContextImpl2.LIZJ.onNext(response);
                            }
                        });
                        return;
                    }
                    return;
                }
                final FollowFeedDataContextImpl followFeedDataContextImpl3 = followFeedDataContextImpl;
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.13k1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        followFeedDataContextImpl3.LIZIZ.onNext(response);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        DuxPopupNotice duxPopupNotice = ((FeedManualResolutionComponent) aLambdaS871S0100000_40.l0).j;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        FeedManualResolutionComponent feedManualResolutionComponent = (FeedManualResolutionComponent) aLambdaS871S0100000_40.l0;
        C20118413gx.LJ(feedManualResolutionComponent, feedManualResolutionComponent.LJL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((FeedTabGuideBtnPresenter) aLambdaS871S0100000_40.l0).q.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aLambdaS871S0100000_40.l0;
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabLandGuideModule.a, tabLandGuideModule.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aLambdaS871S0100000_40.l0;
        return new Runnable() { // from class: X.13sc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strCurrentShowTab;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_hot") && !((Keva) tabLandGuideModule.f9983m.getValue()).getBoolean("key_guide_bubble_show", false)) {
                    ((Keva) tabLandGuideModule.f9983m.getValue()).storeBoolean("key_guide_bubble_show", true);
                    C1D5G c1d5g = (C1D5G) tabLandGuideModule.n.getValue();
                    if (c1d5g != null) {
                        C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_hot", "点击返回视频", 5);
                        c1022180cb7.LIZJ = 6;
                        c1022180cb7.LIZLLL = true;
                        c1022180cb7.LIZIZ = "hot_mall_guide_back_to_hot_bubble";
                        final TabLandGuideModule tabLandGuideModule2 = tabLandGuideModule;
                        c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$runnable$2$1$2
                            @Override // X.InterfaceC1005100c9Z
                            public final void onDismiss() {
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void onFail(String failMessage) {
                                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void onShow() {
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void LIZ() {
                                TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = tabLandGuideModule2.x;
                                if (tabLandGuideTriggerEventConsumer != null) {
                                    tabLandGuideTriggerEventConsumer.LIZ("homepage_hot", null, AFLambdaS397S0000000_39.get$arr$(211));
                                }
                            }
                        });
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = (TabLandGuideVideoViewHolder) aLambdaS871S0100000_40.l0;
        return new Runnable() { // from class: X.13sd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strCurrentShowTab;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_hot") && !((Keva) tabLandGuideVideoViewHolder.y4.getValue()).getBoolean("key_guide_bubble_show", false)) {
                    ((Keva) tabLandGuideVideoViewHolder.y4.getValue()).storeBoolean("key_guide_bubble_show", true);
                    C1D5G c1d5g = (C1D5G) tabLandGuideVideoViewHolder.x4.getValue();
                    if (c1d5g != null) {
                        C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_hot", "点击返回视频", 5);
                        c1022180cb7.LIZJ = 6;
                        c1022180cb7.LIZLLL = true;
                        c1022180cb7.LIZIZ = "hot_mall_guide_back_to_hot_bubble";
                        final TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = tabLandGuideVideoViewHolder;
                        c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$runnable$2$1$2
                            @Override // X.InterfaceC1005100c9Z
                            public final void onDismiss() {
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void onFail(String failMessage) {
                                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void onShow() {
                            }

                            @Override // X.InterfaceC1005100c9Z
                            public final void LIZ() {
                                TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = tabLandGuideVideoViewHolder2.H4;
                                if (tabLandGuideTriggerEventConsumer != null) {
                                    tabLandGuideTriggerEventConsumer.LIZ("homepage_hot", null, AFLambdaS397S0000000_39.get$arr$(212));
                                }
                            }
                        });
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((FamiliarCachePreloadServiceImpl) aLambdaS871S0100000_40.l0).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new IconDiggPresenter(((IconDiggModule) aLambdaS871S0100000_40.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return Keva.getRepo(((C14H4) aLambdaS871S0100000_40.l0).s);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0).getView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new AObjectS177S0100000_40((FeedPoiPreloadPresenter) aLambdaS871S0100000_40.l0, 48);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final FollowSkyLightLiveBiz followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS871S0100000_40.l0;
        return new C1DG2() { // from class: X.142d
            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
            }

            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                AnonymousClass1422 anonymousClass1422;
                FollowSkyLightLiveBiz followSkyLightLiveBiz2 = followSkyLightLiveBiz;
                followSkyLightLiveBiz2.getClass();
                String str = liveWsMessage.f;
                Intrinsics.checkNotNullExpressionValue(str, "getPayloadEncoding(...)");
                boolean zLIZ = false;
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "json", false, 2, (Object) null)) {
                    try {
                        Gson gson = C0E5W.LIZJ;
                        byte[] bArrLIZ = liveWsMessage.LIZ();
                        Intrinsics.checkNotNullExpressionValue(bArrLIZ, "getPayload(...)");
                        C1490160olv c1490160olv = (C1490160olv) gson.fromJson(new String(bArrLIZ, Charsets.UTF_8), C1490160olv.class);
                        if (c1490160olv != null) {
                            if (!Intrinsics.areEqual(c1490160olv.LIZ(), "follow_top_update")) {
                                CrashlyticsWrapper.log(4, "FollowSkyLightLiveBiz", "high value msg tag not match!");
                                return;
                            }
                            C202396141f c202396141f = followSkyLightLiveBiz2.LIZ;
                            if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                                zLIZ = anonymousClass1422.LIZ();
                            }
                            FollowSkylightRefreshStatusAndAction followSkylightRefreshStatusAndAction = new FollowSkylightRefreshStatusAndAction(10);
                            String strLIZIZ = c1490160olv.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            FollowSkyLightLiveBiz.LJJIFFI(followSkyLightLiveBiz2, new C141A(followSkylightRefreshStatusAndAction, null, null, zLIZ, strLIZIZ, 0L, 158));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.biz.l.fol35", "prhigvams", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "FollowSkyLightLiveBiz", e.getMessage());
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final FollowSkyLightLiveBiz followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS871S0100000_40.l0;
        return new InterfaceC944980aab() { // from class: X.142c
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR payload) {
                C2524109o4 c2524109o4;
                boolean zLIZ;
                long jLongValue;
                AnonymousClass1422 anonymousClass1422;
                Intrinsics.checkNotNullParameter(payload, "payload");
                Object obj = payload.LIZ;
                if ((obj instanceof C2524109o4) && (c2524109o4 = (C2524109o4) obj) != null) {
                    FollowSkyLightLiveBiz followSkyLightLiveBiz2 = followSkyLightLiveBiz;
                    Integer num = c2524109o4.b;
                    if (num != null && num.intValue() == 1) {
                        C202396141f c202396141f = followSkyLightLiveBiz2.LIZ;
                        if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                            zLIZ = anonymousClass1422.LIZ();
                        } else {
                            zLIZ = false;
                        }
                        FollowSkylightRefreshStatusAndAction followSkylightRefreshStatusAndAction = new FollowSkylightRefreshStatusAndAction(10);
                        Long l = c2524109o4.a;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        C141A c141a = new C141A(followSkylightRefreshStatusAndAction, null, null, zLIZ, "high_value_notify_v2", jLongValue, 30);
                        Long l2 = c2524109o4.c;
                        if (l2 != null) {
                            long jLongValue2 = l2.longValue();
                            if (jLongValue2 > 0) {
                                RxUtilKt.LIZIZ(Observable.just(Boolean.TRUE).delay(jLongValue2, TimeUnit.SECONDS).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(followSkyLightLiveBiz2, c141a, 22), 45)), followSkyLightLiveBiz2.LJIJI);
                                return;
                            }
                        }
                        FollowSkyLightLiveBiz.LJJIFFI(followSkyLightLiveBiz2, c141a);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new FollowSkyLightLivePagingManager((FollowSkyLightLiveBiz) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final FollowSkyLightLiveBiz followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS871S0100000_40.l0;
        return new InterfaceC1234520i7b() { // from class: X.142e
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                InterfaceC202425142i interfaceC202425142iLJJJIL;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                String str = otherTabChangeInfo.LIZJ;
                if (str.length() <= 0) {
                    str = "null";
                }
                if (Intrinsics.areEqual(str, "homepage_follow") && followSkyLightLiveBiz.LJIJJ) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (interfaceC202425142iLJJJIL = iLiveOuterServiceLLLLLLIL.LJJJIL()) != null) {
                        interfaceC202425142iLJJJIL.LIZJ((C202419142c) followSkyLightLiveBiz.LJIIZILJ.getValue());
                        interfaceC202425142iLJJJIL.LJFF("follow_top");
                    }
                    followSkyLightLiveBiz.LJIJI.clear();
                    FollowSkyLightLiveBiz followSkyLightLiveBiz2 = followSkyLightLiveBiz;
                    followSkyLightLiveBiz2.LJIJJ = false;
                    followSkyLightLiveBiz2.LJIJJLI = false;
                }
                if (Intrinsics.areEqual(tabId, "homepage_follow")) {
                    FollowSkyLightLiveBiz followSkyLightLiveBiz3 = followSkyLightLiveBiz;
                    if (!followSkyLightLiveBiz3.LJIJJLI) {
                        followSkyLightLiveBiz3.LJJII();
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((AnonymousClass1417) aLambdaS871S0100000_40.l0).LJIILJJIL.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((AnonymousClass1431) aLambdaS871S0100000_40.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C202436142t c202436142t = (C202436142t) aLambdaS871S0100000_40.l0;
        return new FollowLiveSkyLightVHPlayManager(c202436142t.f4130m, c202436142t.o, c202436142t.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new C14FT((CommonFeedTagManager) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((HostRecommendFeedOperator) aLambdaS871S0100000_40.l0).LJIIIZ(4, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((HostRecommendFeedOperator) aLambdaS871S0100000_40.l0).LJIIIZ(4, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((LiveFeedOperator) aLambdaS871S0100000_40.l0).LJIIIZ(4, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((LiveFeedOperator) aLambdaS871S0100000_40.l0).LJIIIZ(4, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final OperatorSyncNotifier operatorSyncNotifier = (OperatorSyncNotifier) aLambdaS871S0100000_40.l0;
        return new Runnable() { // from class: X.148C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                operatorSyncNotifier.LJFF(false, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((FeedShareFragmentPanel) aLambdaS871S0100000_40.l0).LLZL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final GrayConfigManager grayConfigManager = (GrayConfigManager) aLambdaS871S0100000_40.l0;
        return new InterfaceC561550LtW() { // from class: X.14Hg
            @Override // X.InterfaceC561550LtW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC561550LtW
            public final String LIZLLL() {
                return "gray_mode_config";
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZ(final InterfaceC807002yn interfaceC807002yn) {
                final GrayConfigManager grayConfigManager2 = grayConfigManager;
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.14Hf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20281014Hd c20281014Hd;
                        C20281114He c20281114HeLIZ;
                        InterfaceC807002yn interfaceC807002yn2 = interfaceC807002yn;
                        if ((interfaceC807002yn2 instanceof C20281014Hd) && (c20281014Hd = (C20281014Hd) interfaceC807002yn2) != null && (c20281114HeLIZ = c20281014Hd.LIZ(grayConfigManager2.LIZ)) != null && c20281114HeLIZ.LJ()) {
                            grayConfigManager2.LIZJ = c20281114HeLIZ;
                        }
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final HomepageBottomSkinManagerOp homepageBottomSkinManagerOp = (HomepageBottomSkinManagerOp) aLambdaS871S0100000_40.l0;
        return new InterfaceC561550LtW() { // from class: X.14Ha
            @Override // X.InterfaceC561550LtW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC561550LtW
            public final String LIZLLL() {
                return "tabbar_skin_config";
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZ(final InterfaceC807002yn interfaceC807002yn) {
                final HomepageBottomSkinManagerOp homepageBottomSkinManagerOp2 = homepageBottomSkinManagerOp;
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.14HZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20280914Hc c20280914Hc;
                        C14HX c14hxLIZ;
                        InterfaceC807002yn interfaceC807002yn2 = interfaceC807002yn;
                        if ((interfaceC807002yn2 instanceof C20280914Hc) && (c20280914Hc = (C20280914Hc) interfaceC807002yn2) != null && (c14hxLIZ = c20280914Hc.LIZ(homepageBottomSkinManagerOp2.LIZ)) != null && c14hxLIZ.LIZIZ()) {
                            homepageBottomSkinManagerOp2.LIZJ = c14hxLIZ;
                        }
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new AObjectS177S0100000_40((LABaseSeekBarPresenter) aLambdaS871S0100000_40.l0, 64);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new LACompilationPageRootModule((ListenAwemeCompilationPageFragment) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final ListenAwemeFragment listenAwemeFragment = (ListenAwemeFragment) aLambdaS871S0100000_40.l0;
        return new InterfaceC1324110kS6() { // from class: X.13jO
            @Override // X.InterfaceC1324110kS6
            public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1324110kS6
            public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                Aweme aweme;
                long j3;
                PreviewConfig previewConfigLIZIZ;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                C20140813kZ c20140813kZYk1 = listenAwemeFragment.zV().Yk1();
                if (c20140813kZYk1 != null) {
                    aweme = c20140813kZYk1.getAweme();
                } else {
                    aweme = null;
                }
                if (C1693080u3D.LJIJ(aweme) && C1695730u7U.LJJIJIIJI(aweme)) {
                    if (aweme != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
                        j3 = previewConfigLIZIZ.endTime;
                    } else {
                        j3 = 0;
                    }
                    if (j3 < j && listenAwemeFragment.xV().LJIIJ != AudioPlayMode.REPEAT) {
                        listenAwemeFragment.xV().LJIJJLI(PlayMethod.SLIDE_DOWN);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new LAMusicCardPageRootModule((ListenAwemeMusicCardPageFragment) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new LACommonPageRootModule((ListenAwemePageFragment) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aLambdaS871S0100000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aLambdaS871S0100000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new C13A7(((SmartCommonPreloadTrainServiceImpl) aLambdaS871S0100000_40.l0).LJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DynamicInsertComponent) aLambdaS871S0100000_40.l0).LJJIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final TTMusicPlayer tTMusicPlayer = (TTMusicPlayer) aLambdaS871S0100000_40.l0;
        return new C14IU() { // from class: X.14IT
            @Override // X.C14IU
            public final void LJJIFFI() {
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.LJJIFFI();
                }
            }

            @Override // X.C14IU
            public final void LJJII() {
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.LJJII();
                }
            }

            @Override // X.C14IU
            public final void onPlayCompleted() {
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.onPlayCompleted();
                }
            }

            @Override // X.C14IU
            public final void onPrepared() {
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.onPrepared();
                }
            }

            @Override // X.C14IU
            public final void LJJIL(int i) {
                tTMusicPlayer.onPlaySuccessEvent();
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.LJJIL(i);
                }
            }

            @Override // X.C14IU
            public final void LJJIJLIJ(float f, int i) {
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.LJJIJLIJ(f, i);
                }
            }

            @Override // X.C14IU
            public final void LJJIZ(int i, Object obj) {
                tTMusicPlayer.onPlayFailEvent(obj);
                C14IU c14iu = tTMusicPlayer.LJ;
                if (c14iu != null) {
                    c14iu.LJJIZ(i, obj);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final UniMusicPlayerBizScene uniMusicPlayerBizScene = (UniMusicPlayerBizScene) aLambdaS871S0100000_40.l0;
        return new C14J1() { // from class: X.14Id
            @Override // X.C14J1
            public final void LIZ() {
                C14IU c14iu = uniMusicPlayerBizScene.LJ;
                if (c14iu != null) {
                    c14iu.LJJIFFI();
                }
            }

            @Override // X.C14J1
            public final void LJ() {
                C14IU c14iu = uniMusicPlayerBizScene.LJ;
                if (c14iu != null) {
                    c14iu.LJJII();
                }
            }

            @Override // X.C14J1
            public final void onPrepared() {
                C14IU c14iu = uniMusicPlayerBizScene.LJ;
                if (c14iu != null) {
                    c14iu.onPrepared();
                }
            }

            @Override // X.C14J1
            public final void LIZIZ() {
                InterfaceC20284914Iq interfaceC20284914Iq = uniMusicPlayerBizScene.LIZJ;
                if (interfaceC20284914Iq != null) {
                    interfaceC20284914Iq.LIZ();
                }
                C14IU c14iu = uniMusicPlayerBizScene.LJ;
                if (c14iu != null) {
                    c14iu.onPlayCompleted();
                }
            }

            @Override // X.C14J1
            public final void LIZJ() {
                UniMusicPlayerBizScene uniMusicPlayerBizScene2 = uniMusicPlayerBizScene;
                C14IU c14iu = uniMusicPlayerBizScene2.LJ;
                if (c14iu != null) {
                    c14iu.LJJIL(uniMusicPlayerBizScene2.duration());
                }
                UniMusicPlayerBizScene uniMusicPlayerBizScene3 = uniMusicPlayerBizScene;
                InterfaceC20285014Ir interfaceC20285014Ir = uniMusicPlayerBizScene3.LIZLLL;
                if (interfaceC20285014Ir != null) {
                    interfaceC20285014Ir.LIZ(uniMusicPlayerBizScene3.duration());
                }
                uniMusicPlayerBizScene.onRenderStartEvent();
            }

            @Override // X.C14J1
            public final void LJFF(int i) {
                uniMusicPlayerBizScene.onBufferingUpdateEvent(i);
            }

            @Override // X.C14J1
            public final void LIZLLL(int i) {
                int iLJFF = uniMusicPlayerBizScene.LJFF();
                int iDuration = uniMusicPlayerBizScene.duration();
                if (iDuration == 0) {
                    C14IU c14iu = uniMusicPlayerBizScene.LJ;
                    if (c14iu != null) {
                        c14iu.LJJIJLIJ(0.0f, i);
                        return;
                    }
                    return;
                }
                float f = (iLJFF * 1.0f) / iDuration;
                C14IU c14iu2 = uniMusicPlayerBizScene.LJ;
                if (c14iu2 == null) {
                    return;
                }
                c14iu2.LJJIJLIJ(f, i);
            }

            @Override // X.C14J1
            public final void onError(Integer num, String str) {
                uniMusicPlayerBizScene.getClass();
                C14IU c14iu = uniMusicPlayerBizScene.LJ;
                if (c14iu != null) {
                    c14iu.LJJIZ(0, str);
                }
                uniMusicPlayerBizScene.onPlayFailedEvent(num, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C2FeedPreloader) aLambdaS871S0100000_40.l0).LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C2FeedPreloader) aLambdaS871S0100000_40.l0).LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C2FeedPreloader) aLambdaS871S0100000_40.l0).LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C2FeedPreloader) aLambdaS871S0100000_40.l0).LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new IconCommentPresenter(((IconCommentUIModule) aLambdaS871S0100000_40.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        AuthJumpThirdActivity authJumpThirdActivity = (AuthJumpThirdActivity) aLambdaS871S0100000_40.l0;
        authJumpThirdActivity.reqAppLink(authJumpThirdActivity.getClientKey());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new AuthUIHelper((AuthLevelViewModel) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        String json = GsonUtil.toJson(((C20278914Gi) aLambdaS871S0100000_40.l0).LIZJ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PlaySessionManagerV3 playSessionManagerV3 = (PlaySessionManagerV3) aLambdaS871S0100000_40.l0;
        return new DefaultSessionProvider(playSessionManagerV3.LIZ, playSessionManagerV3.LIZIZ, playSessionManagerV3.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((DefaultSessionProvider) aLambdaS871S0100000_40.l0).new DefaultSessionCallback();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return Integer.toHexString(((PlaySessionV3) aLambdaS871S0100000_40.l0).hashCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((PlaySessionV3) aLambdaS871S0100000_40.l0).LJJIII("pause");
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((PlaySessionV3) aLambdaS871S0100000_40.l0).LJJIII("resume");
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((PlaySessionV3) aLambdaS871S0100000_40.l0).LJJIII("resume sourceid");
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((PlaySessionV3) aLambdaS871S0100000_40.l0).LJJIII("stop");
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return C13HS.LIZLLL(((AwemeRankSimpleModel) aLambdaS871S0100000_40.l0).LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new RFRDataProvider(((C13FI) aLambdaS871S0100000_40.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((Runnable) aLambdaS871S0100000_40.l0).run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.101O] */
    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final UniMusicPlaySession uniMusicPlaySession = (UniMusicPlaySession) aLambdaS871S0100000_40.l0;
        return new C20285714Iy(new InterfaceC20284614In() { // from class: X.101O
            @Override // X.InterfaceC20284614In
            public final Context getContext() {
                return uniMusicPlaySession.LIZ.LIZIZ;
            }

            @Override // X.InterfaceC20284614In
            public final Float LIZ() {
                C101L c101l = uniMusicPlaySession.LIZ.LIZLLL;
                if (c101l != null) {
                    return c101l.LIZ;
                }
                return null;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (PageHeaderVM) ((BackHotGuidePresenter) aLambdaS871S0100000_40.l0).LLJLLL(PageHeaderVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws InterruptedException {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LJIIIZ.await(15000L, TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LIZLLL.cancelAll();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LJJZZIII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LIZLLL.clearCache();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LIZLLL.LJJJJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LIZLLL.LJJJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((BackHotGuidePresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.pause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.reset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((C2PublishPresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.resume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.sleep();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((SendGoldPresenterV2) aLambdaS871S0100000_40.l0).q.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((CardExposePresenter) aLambdaS871S0100000_40.l0).g.getViewContext().LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((LandInLabelPresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((MobFlushPresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20295714Mu) ((PageReportPresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20295714Mu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (PageHeaderVM) ((PageReportPresenter) aLambdaS871S0100000_40.l0).LLJLLL(PageHeaderVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((PageReportPresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ((WidgetOuterGuidePresenter) aLambdaS871S0100000_40.l0).LLJLLL(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((BaseFragmentPresenter) aLambdaS871S0100000_40.l0).getQContext().context();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (HangoutPageBridge) CommonUtilsKt.LJJIJ(((CellShowPresenter) aLambdaS871S0100000_40.l0).e, HangoutPageBridge.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (HangoutPageBridge) CommonUtilsKt.LJJIJ(((RecentShowItemsPresenter) aLambdaS871S0100000_40.l0).e, HangoutPageBridge.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        AbstractC20184013rX abstractC20184013rX = (AbstractC20184013rX) aLambdaS871S0100000_40.l0;
        return new VideoPlayUIListenerProxy(abstractC20184013rX, abstractC20184013rX.LJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((SimpleVideoView) aLambdaS871S0100000_40.l0).LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SimpleVideoView simpleVideoView = (SimpleVideoView) aLambdaS871S0100000_40.l0;
        return new C0YWY(simpleVideoView, simpleVideoView.getListenerProxy());
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return VideoSurfaceHolderImpl.LJJIIJ((SimpleVideoView) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final SimpleVideoView simpleVideoView = (SimpleVideoView) aLambdaS871S0100000_40.l0;
        return new InterfaceC20176913qO() { // from class: X.13qL
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                simpleVideoView.getListenerProxy().onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                simpleVideoView.getListenerProxy().onSurfaceTextureUpdated(surfaceTexture);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                onSurfaceTextureUpdated(surfaceTexture);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                simpleVideoView.getListenerProxy().onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                simpleVideoView.getListenerProxy().onSurfaceTextureSizeChanged(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((InterfaceC19929012rV) aLambdaS871S0100000_40.l0).onFailed(100001, "资源位id为空");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        MutablePortraitProducer producer = (MutablePortraitProducer) aLambdaS871S0100000_40.l0;
        Intrinsics.checkNotNullParameter(producer, "producer");
        return new C19931312rs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C20188813sJ c20188813sJ = ((AdDetailFeedGuidePresenter) aLambdaS871S0100000_40.l0).a;
        if (c20188813sJ != null) {
            c20188813sJ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C146D) aLambdaS871S0100000_40.l0).getRootView(), R.id.f6g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C146D) aLambdaS871S0100000_40.l0).getRootView(), R.id.f6f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C146D) aLambdaS871S0100000_40.l0).getRootView(), R.id.f64);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((FeedLiveBottomAnnouncePresenter) aLambdaS871S0100000_40.l0).q.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((KeepBgPlayService) aLambdaS871S0100000_40.l0).LJFF(15000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((KeepBgPlayService) aLambdaS871S0100000_40.l0).LJFF(-15000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC20207113vG interfaceC20207113vG = ((KeepBgPlayService) aLambdaS871S0100000_40.l0).f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.LIZIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC20207113vG interfaceC20207113vG = ((KeepBgPlayService) aLambdaS871S0100000_40.l0).f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.moveToPrevious();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC20207113vG interfaceC20207113vG = ((KeepBgPlayService) aLambdaS871S0100000_40.l0).f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.tryPause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new ATListenerS645S0100000_40((LPPresenter) aLambdaS871S0100000_40.l0, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((ECLegacyVideoPlayer) aLambdaS871S0100000_40.l0).LJ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ECVideoBoxForGift eCVideoBoxForGift = (ECVideoBoxForGift) aLambdaS871S0100000_40.l0;
        if (!eCVideoBoxForGift.g) {
            eCVideoBoxForGift.u = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final ECVideoBoxForGift eCVideoBoxForGift = (ECVideoBoxForGift) aLambdaS871S0100000_40.l0;
        return new TextureView.SurfaceTextureListener() { // from class: X.1442
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4d
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4d
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.B
                    java.lang.String r7 = r0.f
                    r3 = r11
                    r2 = r10
                    r1.LJ(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    r0.getClass()
                    r5 = 0
                    goto L3a
                L4d:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    r0.getClass()
                    r4 = 0
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1442.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4d
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4d
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.B
                    java.lang.String r7 = r0.f
                    r3 = r11
                    r2 = r10
                    r1.LJ(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    r0.getClass()
                    r5 = 0
                    goto L3a
                L4d:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift r0 = r1
                    r0.getClass()
                    r4 = 0
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1442.onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture, int, int):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ECVideoBoxForGiftList eCVideoBoxForGiftList = (ECVideoBoxForGiftList) aLambdaS871S0100000_40.l0;
        if (!eCVideoBoxForGiftList.h) {
            eCVideoBoxForGiftList.y = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final ECVideoBoxForGiftList eCVideoBoxForGiftList = (ECVideoBoxForGiftList) aLambdaS871S0100000_40.l0;
        return new TextureView.SurfaceTextureListener() { // from class: X.143z
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.E
                    java.lang.String r7 = r0.g
                    r3 = r11
                    r2 = r10
                    r1.LJII(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    int r5 = r0.f9071t
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    int r4 = r0.s
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202468143z.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.E
                    java.lang.String r7 = r0.g
                    r3 = r11
                    r2 = r10
                    r1.LJII(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    int r5 = r0.f9071t
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList r0 = r1
                    int r4 = r0.s
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202468143z.onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture, int, int):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ECVideoBoxForLynx eCVideoBoxForLynx = (ECVideoBoxForLynx) aLambdaS871S0100000_40.l0;
        if (!eCVideoBoxForLynx.g) {
            eCVideoBoxForLynx.F = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new TopViewSdkStyleWrapper(((TopViewSdkStyleHelper) aLambdaS871S0100000_40.l0).LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final ECVideoBoxForLynx eCVideoBoxForLynx = (ECVideoBoxForLynx) aLambdaS871S0100000_40.l0;
        return new TextureView.SurfaceTextureListener() { // from class: X.143o
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.L
                    java.lang.String r7 = r0.f
                    r3 = r11
                    r2 = r10
                    r1.LJIIJ(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    int r5 = r0.z
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    int r4 = r0.y
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202457143o.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r9, int r10, int r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    android.net.Uri r0 = r0.b
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r1 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.c
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r4 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r5 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r6 = r0.L
                    java.lang.String r7 = r0.f
                    r3 = r11
                    r2 = r10
                    r1.LJIIJ(r2, r3, r4, r5, r6, r7)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    int r5 = r0.z
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx r0 = r1
                    int r4 = r0.y
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202457143o.onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture, int, int):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SimVideoBoxForLynx simVideoBoxForLynx = (SimVideoBoxForLynx) aLambdaS871S0100000_40.l0;
        if (!simVideoBoxForLynx.f) {
            simVideoBoxForLynx.D = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SimVideoBoxForNative simVideoBoxForNative = (SimVideoBoxForNative) aLambdaS871S0100000_40.l0;
        if (!simVideoBoxForNative.g) {
            simVideoBoxForNative.x = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final VideoPlayView videoPlayView = (VideoPlayView) aLambdaS871S0100000_40.l0;
        return new TextureView.SurfaceTextureListener() { // from class: X.13rQ
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Video video;
                String str;
                Intrinsics.checkNotNullParameter(surface, "surface");
                Aweme aweme = videoPlayView.b;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    VideoPlayView videoPlayView2 = videoPlayView;
                    int width = video.getWidth();
                    int height = video.getHeight();
                    KeepSurfaceTextureView keepSurfaceTextureView = videoPlayView2.d;
                    C20183113rO c20183113rO = videoPlayView2.a;
                    if (c20183113rO != null) {
                        str = c20183113rO.LJ;
                    } else {
                        str = null;
                    }
                    C20184213rZ.LIZ(i, i2, width, height, keepSurfaceTextureView, str);
                }
                videoPlayView.getClass();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Video video;
                String str;
                Intrinsics.checkNotNullParameter(surface, "surface");
                Aweme aweme = videoPlayView.b;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    VideoPlayView videoPlayView2 = videoPlayView;
                    int width = video.getWidth();
                    int height = video.getHeight();
                    KeepSurfaceTextureView keepSurfaceTextureView = videoPlayView2.d;
                    C20183113rO c20183113rO = videoPlayView2.a;
                    if (c20183113rO != null) {
                        str = c20183113rO.LJ;
                    } else {
                        str = null;
                    }
                    C20184213rZ.LIZ(i, i2, width, height, keepSurfaceTextureView, str);
                }
                videoPlayView.getClass();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C146D) aLambdaS871S0100000_40.l0).LJIIIIZZ(0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((Function0) aLambdaS871S0100000_40.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((Function0) aLambdaS871S0100000_40.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((Function0) aLambdaS871S0100000_40.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        DeclarativeVideoPlayBox declarativeVideoPlayBox = (DeclarativeVideoPlayBox) aLambdaS871S0100000_40.l0;
        if (!declarativeVideoPlayBox.i) {
            declarativeVideoPlayBox.H = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final DeclarativeVideoPlayBox declarativeVideoPlayBox = (DeclarativeVideoPlayBox) aLambdaS871S0100000_40.l0;
        return new TextureView.SurfaceTextureListener() { // from class: X.143t
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r7, int r8, int r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    android.net.Uri r0 = r0.c
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r2 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r3 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r4 = r0.N
                    java.lang.String r5 = r0.g
                    r1 = r9
                    r0 = r8
                    X.C20216613wn.LIZ(r0, r1, r2, r3, r4, r5)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    int r3 = r0.w
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    int r2 = r0.v
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202462143t.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // android.view.TextureView.SurfaceTextureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r7, int r8, int r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "surface"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L14
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 != 0) goto L1a
                L14:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    android.net.Uri r0 = r0.c
                    if (r0 == 0) goto L45
                L1a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L4b
                    int r2 = r0.getWidth()
                L2a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.d
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L46
                    int r3 = r0.getHeight()
                L3a:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r4 = r0.N
                    java.lang.String r5 = r0.g
                    r1 = r9
                    r0 = r8
                    X.C20216613wn.LIZ(r0, r1, r2, r3, r4, r5)
                L45:
                    return
                L46:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    int r3 = r0.w
                    goto L3a
                L4b:
                    com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox r0 = r1
                    int r2 = r0.v
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC202462143t.onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture, int, int):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
        final ClientAIServiceImpl clientAIServiceImpl = (ClientAIServiceImpl) aLambdaS871S0100000_40.l0;
        hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$init$2$1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    ECLogService.INSTANCE.tag("ecom_feature_infra").i("init after host setup");
                    ClientAIServiceImpl clientAIServiceImpl2 = clientAIServiceImpl;
                    clientAIServiceImpl2.getClass();
                    ClientAIServiceImpl.LIZJ(AFLambdaS338S0000000_40.get$arr$(3));
                    ClientAIServiceImpl.LIZJ(new ALambdaS871S0100000_40(clientAIServiceImpl2, 2));
                    return;
                }
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom_feature_infra"), "host pitaya init failed!!", null, 2, null);
                ECExceptionMonitor.ensureNotReachHere("host pitaya init failed!!");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ClientAIServiceImpl clientAIServiceImpl = (ClientAIServiceImpl) aLambdaS871S0100000_40.l0;
        clientAIServiceImpl.getClass();
        ClientAIServiceImpl.LIZJ(new ALambdaS871S0100000_40(clientAIServiceImpl, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20295714Mu) CommonUtilsKt.LJJIJIIJI(C20295714Mu.class, ((HangoutMainComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ViewModelProviders.of(((IDetailFeedContext) aLambdaS871S0100000_40.l0).getActivity()).get(C20188513sG.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ViewModelProviders.of(((IDetailFeedContext) aLambdaS871S0100000_40.l0).getActivity()).get(C20188513sG.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        int lruCacheSize;
        if (((SafetyVideoExpireCacheController) aLambdaS871S0100000_40.l0).LIZ.getLruCacheSize() <= 0) {
            lruCacheSize = 1;
        } else {
            lruCacheSize = ((SafetyVideoExpireCacheController) aLambdaS871S0100000_40.l0).LIZ.getLruCacheSize();
        }
        return new RenamedLruCache(lruCacheSize);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C14EO c14eoLIZ = C14EJ.LIZ();
        if (c14eoLIZ != null) {
            C1027790ckA data = (C1027790ckA) aLambdaS871S0100000_40.l0;
            Intrinsics.checkNotNullParameter(data, "data");
            c14eoLIZ.f.setValue(data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (HangoutPageBridge) CommonUtilsKt.LJJIJ(((HangoutMainComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getContext(), HangoutPageBridge.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C14H4) aLambdaS871S0100000_40.l0).getQuery().LJIIJ(R.id.ih2).LJJIJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, ((HangoutMainComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((C14H4) aLambdaS871S0100000_40.l0).getQuery().LJIIJ(R.id.o_a_res_0x7f0a65cc).LJJIJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (MultiSegmentMaskView) ((FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0).getQuery().LJIIJ(R.id.j8a).LJJIJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return new PageReportPresenter(((HangoutMainComponent) aLambdaS871S0100000_40.l0).LJJIIJZLJL(), ((HangoutMainComponent) aLambdaS871S0100000_40.l0).LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SkylightNegativeFeedbackHelper skylightNegativeFeedbackHelper = ((AnonymousClass1431) aLambdaS871S0100000_40.l0).f4132t;
        if (skylightNegativeFeedbackHelper != null) {
            skylightNegativeFeedbackHelper.LIZ(SkylightNegativeFeedbackHelper.UserAction.REFRESH, null, null);
        }
        AnonymousClass1437 anonymousClass1437 = ((AnonymousClass1431) aLambdaS871S0100000_40.l0).h;
        if (anonymousClass1437 != null) {
            anonymousClass1437.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            return iLiveOuterServiceLLLLLLIL.LLIZ(((FollowLiveSkyLightVHPlayManager) aLambdaS871S0100000_40.l0).c);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(((TextExtraStruct) aLambdaS871S0100000_40.l0).getLiveData()), "id"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(((TextExtraStruct) aLambdaS871S0100000_40.l0).getLiveData()), "id"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(((TextExtraStruct) aLambdaS871S0100000_40.l0).getLiveData()), "id"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Object systemService = ((C202476144h) aLambdaS871S0100000_40.l0).g.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final C202522146b c202522146b = (C202522146b) aLambdaS871S0100000_40.l0;
        TransmitHandler transmitHandler = new TransmitHandler(c202522146b) { // from class: X.146d
            public final WeakReference<C202522146b> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                Intrinsics.checkNotNullParameter(c202522146b, "manager");
                this.r = new WeakReference<>(c202522146b);
            }

            public final void LJI(Message msg) {
                int i;
                int i2;
                int i3;
                C202536146p c202536146p;
                C202536146p c202536146p2;
                C202536146p c202536146p3;
                FsFloatWindowRecyclerview fsFloatWindowRecyclerviewLJIIL;
                int i4;
                C202536146p c202536146p4;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 20010) {
                    C202522146b c202522146b2 = this.r.get();
                    int i5 = 0;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (c202522146b2 != null && (fsFloatWindowRecyclerviewLJIIL = c202522146b2.LJIIL()) != null) {
                        Object obj = msg.obj;
                        if ((obj instanceof C202536146p) && (c202536146p4 = (C202536146p) obj) != null) {
                            i4 = c202536146p4.LIZ;
                        } else {
                            i4 = 0;
                        }
                        viewHolderFindViewHolderForAdapterPosition = fsFloatWindowRecyclerviewLJIIL.findViewHolderForAdapterPosition(i4);
                    }
                    Object obj2 = msg.obj;
                    boolean z = obj2 instanceof C202536146p;
                    if (z && (c202536146p3 = (C202536146p) obj2) != null) {
                        i = c202536146p3.LIZ;
                    } else {
                        i = 0;
                    }
                    if (z && (c202536146p2 = (C202536146p) obj2) != null) {
                        i2 = c202536146p2.LIZIZ;
                    } else {
                        i2 = 0;
                    }
                    if (z && (c202536146p = (C202536146p) obj2) != null) {
                        i3 = c202536146p.LIZJ;
                    } else {
                        i3 = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PlayControllerHandler viewHolderDelay, currentPosition: ");
                    sb.append(i);
                    sb.append(", currentTs: ");
                    sb.append(i2);
                    sb.append(", currentPhotoPosition: ");
                    sb.append(i3);
                    C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        C202522146b c202522146b3 = this.r.get();
                        if (c202522146b3 != null) {
                            c202522146b3.LJIJJ(viewHolderFindViewHolderForAdapterPosition, i2, i3);
                        }
                    } else {
                        C202522146b c202522146b4 = this.r.get();
                        if (c202522146b4 != null) {
                            C202522146b c202522146b5 = this.r.get();
                            if (c202522146b5 != null) {
                                i5 = c202522146b5.z;
                            }
                            c202522146b4.LJIJJLI(i5, i);
                        }
                    }
                    this.r.get();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FeedVideoViewManager$mainHandler$2_invoke");
        return (HandlerC202524146d) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, ((HangoutRepoComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Object systemService = ((C202522146b) aLambdaS871S0100000_40.l0).c.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = ((FollowRedPointComponentNew) aLambdaS871S0100000_40.l0).getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (PageHeaderVM) CommonUtilsKt.LJJIJIIJI(PageHeaderVM.class, ((TopSearchBarComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ListenAwemeNewPlayer listenAwemeNewPlayer = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
        if (listenAwemeNewPlayer != null) {
            listenAwemeNewPlayer.LJJII();
        }
        ALog.d("MediaSessionController", "onStop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ViewModel viewModel;
        Fragment fragment = ((LACompilationBaseScrollPresenter) aLambdaS871S0100000_40.l0).getFragment();
        if (fragment != null) {
            viewModel = new ViewModelProvider(fragment).get((Class<ViewModel>) C0YTX.class);
        } else {
            viewModel = null;
        }
        return (C0YTX) viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C0YTX) new ViewModelProvider((ListenAwemeCompilationPageFragment) aLambdaS871S0100000_40.l0).get(C0YTX.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Context contextRequireContext = ((ListenAwemeFragment) aLambdaS871S0100000_40.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new C20140413kV(contextRequireContext, (ListenAwemeFragment) aLambdaS871S0100000_40.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (HangoutPageBridge) CommonUtilsKt.LJJIJ(((TopSearchBarComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getContext(), HangoutPageBridge.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ListenAwemeFragment listenAwemeFragment = (ListenAwemeFragment) aLambdaS871S0100000_40.l0;
        IPlayerManager iPlayerManagerLIZJ = C20194613tF.LIZ;
        if (iPlayerManagerLIZJ == null) {
            iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer = new ListenAwemeNewPlayer(listenAwemeFragment, iPlayerManagerLIZJ);
        C20194613tF.LIZ = null;
        return listenAwemeNewPlayer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC202502145h interfaceC202502145h = ((C202500145f) aLambdaS871S0100000_40.l0).C;
        if (interfaceC202502145h != null) {
            interfaceC202502145h.onHide();
        }
        View view = ((C202500145f) aLambdaS871S0100000_40.l0).B;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC202502145h interfaceC202502145h = ((C202500145f) aLambdaS871S0100000_40.l0).C;
        if (interfaceC202502145h != null) {
            interfaceC202502145h.onShow();
        }
        View view = ((C202500145f) aLambdaS871S0100000_40.l0).B;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, ((TopSearchBarComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PoiFeedVideoView poiFeedVideoView = new PoiFeedVideoView((Context) aLambdaS871S0100000_40.l0, null, 6, 0);
        poiFeedVideoView.setNeedMuted(true);
        poiFeedVideoView.setIdentifier("poi_coi_page");
        poiFeedVideoView.setNeedShowStatusIcon(false);
        poiFeedVideoView.setShowImgIcon(false);
        return poiFeedVideoView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((HangoutPageBridge) CommonUtilsKt.LJJIJ(((HangoutLynxLoadPresenter) aLambdaS871S0100000_40.l0).getPageContext().getContext(), HangoutPageBridge.class)).Zk1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aLambdaS871S0100000_40.l0;
        authLevelViewModel.k.postValue(CollectionsKt___CollectionsKt.joinToString$default(authLevelViewModel.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20295714Mu) CommonUtilsKt.LJJIJIIJI(C20295714Mu.class, ((CardClickInterceptor) aLambdaS871S0100000_40.l0).LIZ.getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((EngineDaspParamHelper) aLambdaS871S0100000_40.l0).LJFF(new DaspSignal("video_gear_name", "empty"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PlaySessionV3 playSessionV3 = ((PlaySessionManagerV3) aLambdaS871S0100000_40.l0).LIZLLL;
        if (playSessionV3 != null) {
            playSessionV3.LJIILIIL();
        }
        ((PlaySessionManagerV3) aLambdaS871S0100000_40.l0).LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtain : ");
        sb.append(C20108013fH.LIZLLL((InterfaceC20110413ff) aLambdaS871S0100000_40.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C539701wm) CommonUtilsKt.LJJIJIIJI(C539701wm.class, ((CardClickInterceptor) aLambdaS871S0100000_40.l0).LIZ.getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtain | thread: ");
        sb.append(C20108013fH.LIZLLL((InterfaceC20110413ff) aLambdaS871S0100000_40.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postPreRender | ");
        sb.append(C20108013fH.LJ((PrepareData) aLambdaS871S0100000_40.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play return : state illegal: ");
        sb.append(((AccelerateControl) aLambdaS871S0100000_40.l0).LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postPreRender | ");
        sb.append(C20108013fH.LJ((PrepareData) aLambdaS871S0100000_40.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainFromPool after | ");
        sb.append(((MultipleSessionRecycler) aLambdaS871S0100000_40.l0).LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((CardClickInterceptor) aLambdaS871S0100000_40.l0).LIZ.y31().LJIIIZ(new ALambdaS924S0100000_40((CardClickInterceptor) aLambdaS871S0100000_40.l0, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save after | ");
        sb.append(((MultipleSessionRecycler) aLambdaS871S0100000_40.l0).LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        boolean zBooleanValue;
        Keva keva = C20033313Jw.LJ;
        Boolean needPreload = ((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getNeedPreload();
        if (needPreload != null) {
            zBooleanValue = needPreload.booleanValue();
        } else {
            zBooleanValue = false;
        }
        keva.storeBoolean("life_poi_pitaya_result_key_for_smart", zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        boolean zBooleanValue;
        Keva keva = C20033313Jw.LJ;
        Boolean needPreload = ((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getNeedPreload();
        if (needPreload != null) {
            zBooleanValue = needPreload.booleanValue();
        } else {
            zBooleanValue = false;
        }
        keva.storeBoolean("life_poi_local_life_pitaya_result_key_for_smart", zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, ((CardClickInterceptor) aLambdaS871S0100000_40.l0).LIZ.getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws JSONException {
        JSONObject jSONObjectLJJJZ = AwemeActionDataRecorder.LIZ().LJJJZ(((RankSimpleModel) aLambdaS871S0100000_40.l0).LIZ);
        jSONObjectLJJJZ.put("show_time", -1);
        return jSONObjectLJJJZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        JsonObject jsonObjectLJJIII = ((C13FI) aLambdaS871S0100000_40.l0).LJIIIZ().LJJIII();
        if (jsonObjectLJJIII == null) {
            jsonObjectLJJIII = new JsonObject();
        }
        String string = jsonObjectLJJIII.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return String.valueOf(((RFRScene) aLambdaS871S0100000_40.l0).LJI().LJJIII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C13GX[]{new SimilarStrategyHandler(), new AsyncStrategyHandler((RFRScene) aLambdaS871S0100000_40.l0)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Fragment fragment = ((ECSearchAlienCardComponent) aLambdaS871S0100000_40.l0).getFragment();
        if (fragment != null) {
            return (C14BI) ViewModelProviders.of(fragment).get(C14BI.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (StaggeredFeedRequestVM) CommonUtilsKt.LJJIJIIJI(StaggeredFeedRequestVM.class, ((CardClickInterceptor) aLambdaS871S0100000_40.l0).LIZ.getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((MAShareComponent) aLambdaS871S0100000_40.l0).getClass();
        Task.delay(PageSessionHandleDelay.DEFAULT).continueWithTask((Continuation<Void, Task<TContinuationResult>>) C19920312q6.a, Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        if (PlayerSettingCenter.isSimplayerSrOriginSelectOpt()) {
            return (C13O1) ((Ref.ObjectRef) aLambdaS871S0100000_40.l0).element;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().attachXbizFragment(((MAXBizComponent) aLambdaS871S0100000_40.l0).getActivity());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LJII().LIZ().pause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LJII().LIZ().stop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS871S0100000_40.l0;
        if (dVideoPreloadManager.LJ) {
            return Integer.valueOf(dVideoPreloadManager.LIZLLL.LJJIII());
        }
        return -2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws InterruptedException {
        CountDownLatch countDownLatch = ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LJI;
        Long preloaderProxyWaitTime = PlayerSettingCenter.getPreloaderProxyWaitTime();
        Intrinsics.checkNotNullExpressionValue(preloaderProxyWaitTime, "<get-preloaderProxyWaitTime>(...)");
        countDownLatch.await(preloaderProxyWaitTime.longValue(), TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws InterruptedException {
        ((DVideoPreloadManager) aLambdaS871S0100000_40.l0).LJI.await(PlayerSettingCenter.getPreloaderProxyWaitTime().longValue() * 10, TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        if (PlayerSettingCenter.isPreloaderStartCompleteByCallback().booleanValue()) {
            DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS871S0100000_40.l0;
            dVideoPreloadManager.LJ = true;
            dVideoPreloadManager.LJI.countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        JsonArray jsonArray = (JsonArray) aLambdaS871S0100000_40.l0;
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp.LIZ;
        jsonArray.addAll((JsonArray) DimensionBitrateFilterAdditionalConfigExp.LIZ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        JsonArray jsonArray = (JsonArray) aLambdaS871S0100000_40.l0;
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp2.LIZ;
        jsonArray.addAll((JsonArray) DimensionBitrateFilterAdditionalConfigExp2.LIZ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        JsonArray jsonArray = (JsonArray) aLambdaS871S0100000_40.l0;
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp3.LIZ;
        jsonArray.addAll((JsonArray) DimensionBitrateFilterAdditionalConfigExp3.LIZ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        JsonArray jsonArray = (JsonArray) aLambdaS871S0100000_40.l0;
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp4.LIZ;
        jsonArray.addAll((JsonArray) DimensionBitrateFilterAdditionalConfigExp4.LIZ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ISimplifyPlayer iSimplifyPlayer = ((TTAsyncSimPlayer) aLambdaS871S0100000_40.l0).mPlayer;
        Intrinsics.checkNotNullExpressionValue(iSimplifyPlayer, "access$getMPlayer$p$s-706697700(...)");
        C20112813g3 c20112813g3 = ((TTAsyncSimPlayer) aLambdaS871S0100000_40.l0).LJIILLIIL;
        Intrinsics.checkNotNullExpressionValue(c20112813g3, "access$getMConfigSetter$p$s-706697700(...)");
        return new C20113213g7(iSimplifyPlayer, c20112813g3, C0IT4.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ISimplifyPlayer iSimplifyPlayer = ((TTAsyncSimPlayer) aLambdaS871S0100000_40.l0).mPlayer;
        Intrinsics.checkNotNullExpressionValue(iSimplifyPlayer, "access$getMPlayer$p$s-706697700(...)");
        TTAsyncSimPlayer tTAsyncSimPlayer = (TTAsyncSimPlayer) aLambdaS871S0100000_40.l0;
        KeepState keepState = tTAsyncSimPlayer.mKeepState;
        Intrinsics.checkNotNullExpressionValue(keepState, "access$getMKeepState$p$s-706697700(...)");
        return new C20101913eI(iSimplifyPlayer, tTAsyncSimPlayer, keepState, C0IT4.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(final ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AITrain", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13AC
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                final AITrainManager aITrainManager = (AITrainManager) this.r.l0;
                if (!aITrainManager.LIZIZ.isEmpty()) {
                    final TrainTaskInfo task = aITrainManager.LIZIZ.poll();
                    Intrinsics.checkNotNullExpressionValue(task, "task");
                    C200070139t c200070139t = aITrainManager.LIZ;
                    if (c200070139t == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                    }
                    ByteNNAITrainer byteNNAITrainerLIZ = c200070139t.LIZIZ.LIZ(task.getModel().getType());
                    if (byteNNAITrainerLIZ == null) {
                        final TrainResult trainResult = new TrainResult(TrainStatus.UnsupportModel, null, null, null);
                        ((Handler) aITrainManager.LJII.getValue()).post(new Runnable() { // from class: X.13A9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C13A8 c13a8Remove = aITrainManager.LIZJ.remove(task);
                                if (c13a8Remove != null) {
                                    c13a8Remove.LIZ(trainResult);
                                }
                            }
                        });
                    } else {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        final TrainResult trainResultLIZ = byteNNAITrainerLIZ.LIZ(task);
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Task finished: model=");
                        sb.append(task.getModel().getName());
                        sb.append(", duration=");
                        sb.append(jUptimeMillis2);
                        C20011013Bh.LIZ("AITrainManger", StringBuilderCache.release(sb));
                        ((Handler) aITrainManager.LJII.getValue()).post(new Runnable() { // from class: X.13A9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C13A8 c13a8Remove = aITrainManager.LIZJ.remove(task);
                                if (c13a8Remove != null) {
                                    c13a8Remove.LIZ(trainResultLIZ);
                                }
                            }
                        });
                    }
                    Handler handler = (Handler) aITrainManager.LJI.getValue();
                    C200070139t c200070139t2 = aITrainManager.LIZ;
                    if (c200070139t2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                    }
                    handler.sendEmptyMessageDelayed(0, c200070139t2.LIZ);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AITrainManager$backHandler$2_invoke");
        return (C13AC) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((ByteLangDeviceExecution) aLambdaS871S0100000_40.l0).LIZIZ.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return ((ByteLangDeviceExecution) aLambdaS871S0100000_40.l0).LIZIZ().loadModel(((ByteLangDeviceExecution) aLambdaS871S0100000_40.l0).LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ((C20295714Mu) ((PageReportPresenter) aLambdaS871S0100000_40.l0).j.getValue()).f = System.currentTimeMillis();
        C1BTA.LIZIZ.LJFF("homepage_hangout", true, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20293114Lu) ViewModelProviders.of(((RouteGroupPresenter) aLambdaS871S0100000_40.l0).c).get(C20293114Lu.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (StaggeredFeedRequestVM) ViewModelProviders.of(((RouteGroupPresenter) aLambdaS871S0100000_40.l0).c).get(StaggeredFeedRequestVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), (C20184613rd) aLambdaS871S0100000_40.l0);
        QmiHandler.setName2(weakHandler, "MediaPlayHelper$mHandler$2_invoke");
        return weakHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C20114413gJ c20114413gJ = new C20114413gJ();
        String value = ((C20182413rH) aLambdaS871S0100000_40.l0).c.LIZIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        c20114413gJ.LIZ = value;
        return new VideoPlayPerfMonitor(c20114413gJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        FragmentActivity activity;
        Fragment fragment = ((C146D) aLambdaS871S0100000_40.l0).getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        C14BN c14bnLIZ = C14BM.LIZ(activity);
        if (c14bnLIZ == null) {
            return null;
        }
        return c14bnLIZ.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C146D) aLambdaS871S0100000_40.l0).getRootView(), R.id._2h_res_0x7f0a04c8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C146D) aLambdaS871S0100000_40.l0).getRootView(), R.id.ryh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C08NI) ((C145N) aLambdaS871S0100000_40.l0).getQContext().vmOfManager(C08NI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C08NI) ((AdVideoBrandUIPresenter) aLambdaS871S0100000_40.l0).getQContext().vmOfManager(C08NI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC20207113vG interfaceC20207113vG = ((KeepBgPlayService) aLambdaS871S0100000_40.l0).f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.tryPause();
        }
        CrashlyticsWrapper.log(6, "KeepBgPlayService", "playerProxy onPause()");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        InterfaceC20207113vG interfaceC20207113vG = ((KeepBgPlayService) aLambdaS871S0100000_40.l0).f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.LIZ();
        }
        CrashlyticsWrapper.log(6, "KeepBgPlayService", "playerProxy tryPlay()");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        FragmentActivity activity = ((AbsHotStartRefreshComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment().getActivity();
        if (activity != null) {
            return C383850Eua.LIZ(activity);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C20183113rO c20183113rO = ((VideoPlayView) aLambdaS871S0100000_40.l0).a;
        if (c20183113rO != null && c20183113rO.LJIIIIZZ != null) {
            if (c20183113rO == null) {
                return null;
            }
            return c20183113rO.LJIIIIZZ;
        }
        int i = C0YVD.LIZJ;
        return C0LOC.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ViewModelProvider viewModelProviderLIZ;
        Fragment fragment = ((C146D) aLambdaS871S0100000_40.l0).getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null) {
            return null;
        }
        return (C20210513vo) viewModelProviderLIZ.get(C20210513vo.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        return (C20295714Mu) CommonUtilsKt.LJJIJIIJI(C20295714Mu.class, ((CoverLoadComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment());
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = (FeedBottomBtnTemplatePresenter) aLambdaS871S0100000_40.l0;
        if (feedBottomBtnTemplatePresenter.s) {
            if (feedBottomBtnTemplatePresenter.u == 1) {
                View view = feedBottomBtnTemplatePresenter.getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView");
                ((FeedBottomBtnTemplateView) view).LJ(1);
            }
            FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter2 = (FeedBottomBtnTemplatePresenter) aLambdaS871S0100000_40.l0;
            if (feedBottomBtnTemplatePresenter2.v == 1) {
                View view2 = feedBottomBtnTemplatePresenter2.getView();
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView");
                ((FeedBottomBtnTemplateView) view2).LJ(2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        VideoItemParams videoItemParams = ((FeedAcceptCocreatePresenter) aLambdaS871S0100000_40.l0).videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-2047619238(...)");
        return new CoCreateActionPresenter(videoItemParams, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "click_label")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        DuxPopupNotice duxPopupNotice = ((FeedManualResolutionComponent) aLambdaS871S0100000_40.l0).j;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ManualResolution manualResolutionLJL = ((FeedManualResolutionComponent) aLambdaS871S0100000_40.l0).LJL();
        FeedManualResolutionComponent feedManualResolutionComponent = (FeedManualResolutionComponent) aLambdaS871S0100000_40.l0;
        ManualResolution manualResolution = ManualResolution.Manual_Auto;
        feedManualResolutionComponent.LJJZ(manualResolutionLJL, manualResolution);
        C20118413gx.LIZLLL((FeedManualResolutionComponent) aLambdaS871S0100000_40.l0, manualResolutionLJL, manualResolution);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C14C4 c14c4Remove;
        Observer<C10JK> observer;
        WeakHashMap<InterfaceC1067880dmp, C14C4> weakHashMap = GlobalDiggStateManager.LIZIZ;
        if (weakHashMap.containsKey((InterfaceC1067880dmp) aLambdaS871S0100000_40.l0) && (c14c4Remove = weakHashMap.remove((InterfaceC1067880dmp) aLambdaS871S0100000_40.l0)) != null && (observer = c14c4Remove.LIZIZ) != null) {
            GlobalDiggStateManager.LIZJ.removeObserver(observer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SmartService service;
        com.ss.android.ugc.aweme.groot.questionnaire.interact.QuestionCacheComponent questionCacheComponent = (com.ss.android.ugc.aweme.groot.questionnaire.interact.QuestionCacheComponent) aLambdaS871S0100000_40.l0;
        if (!questionCacheComponent.k && !questionCacheComponent.l && (service = SmartServiceManager.Companion.instance().getService("smart_feed_questionnaire")) != null && service.enable()) {
            service.LIZIZ(questionCacheComponent);
            questionCacheComponent.k = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        MutableLiveData<Boolean> mutableLiveData = ((MANightClearViewCachesComponent) aLambdaS871S0100000_40.l0).getViewModel().a;
        FragmentActivity activity = ((MANightClearViewCachesComponent) aLambdaS871S0100000_40.l0).getActivity();
        final MANightClearViewCachesComponent mANightClearViewCachesComponent = (MANightClearViewCachesComponent) aLambdaS871S0100000_40.l0;
        mutableLiveData.observe(activity, new Observer() { // from class: X.14L3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                if (((Boolean) obj).booleanValue()) {
                    mANightClearViewCachesComponent.LLFZ();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        ListenAwemeNewPlayer listenAwemeNewPlayer = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
        if (listenAwemeNewPlayer != null) {
            listenAwemeNewPlayer.LJIIIZ("MediaSessionController");
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer2 = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
        if (listenAwemeNewPlayer2 != null && (listenAwemeFragmentVM = listenAwemeNewPlayer2.LJII) != null) {
            C20139813kP.LJFF(listenAwemeFragmentVM);
        }
        ALog.d("MediaSessionController", "onPause");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        ListenAwemeNewPlayer listenAwemeNewPlayer = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
        if (listenAwemeNewPlayer != null) {
            listenAwemeNewPlayer.LJIIJJI();
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer2 = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
        if (listenAwemeNewPlayer2 != null && (listenAwemeFragmentVM = listenAwemeNewPlayer2.LJII) != null) {
            C20139813kP.LJI(listenAwemeFragmentVM);
        }
        ALog.d("MediaSessionController", "onPlay");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        MediaSessionCompat mediaSessionCompat = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZJ;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        if (mediaSessionCompat.isActive()) {
            ListenAwemeNewPlayer listenAwemeNewPlayer = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
            if (listenAwemeNewPlayer != null) {
                listenAwemeNewPlayer.LJIJJLI(PlayMethod.DEVICE_NEXT);
            }
            ALog.d("MediaSessionController", "onSkipToNext");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        MediaSessionCompat mediaSessionCompat = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZJ;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        if (mediaSessionCompat.isActive() && (listenAwemeNewPlayer = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ) != null && listenAwemeNewPlayer.LJ()) {
            ListenAwemeNewPlayer listenAwemeNewPlayer2 = ((MediaSessionController) aLambdaS871S0100000_40.l0).LIZIZ;
            if (listenAwemeNewPlayer2 != null) {
                listenAwemeNewPlayer2.LJJ(PlayMethod.DEVICE_PREVIOUS);
            }
            ALog.d("MediaSessionController", "onSkipToPrevious");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SmartService service;
        LongVideoQuestionCacheComponent longVideoQuestionCacheComponent = (LongVideoQuestionCacheComponent) aLambdaS871S0100000_40.l0;
        if (!longVideoQuestionCacheComponent.b && !longVideoQuestionCacheComponent.c && (service = SmartServiceManager.Companion.instance().getService("smart_long_video_feed_questionnaire")) != null && service.enable()) {
            service.LIZIZ(longVideoQuestionCacheComponent);
            longVideoQuestionCacheComponent.b = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        AuthJumpThirdActivity authJumpThirdActivity = (AuthJumpThirdActivity) aLambdaS871S0100000_40.l0;
        authJumpThirdActivity.getScopeList(authJumpThirdActivity.getClientKey(), ((AuthJumpThirdActivity) aLambdaS871S0100000_40.l0).getAppIdentity(), new ALambdaS871S0100000_40((AuthJumpThirdActivity) aLambdaS871S0100000_40.l0, 205));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        try {
            return (C2334661GKf) GsonUtil.fromJson(String.valueOf(((AuthInfoV4Response) aLambdaS871S0100000_40.l0).LJJLIIIJLLLLLLLZ()), C2334661GKf.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ent1.aut.AuthInfoV4Response$openData$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload start [");
        sb.append(((C13SN) aLambdaS871S0100000_40.l0).LIZ);
        sb.append("]-[");
        sb.append(((C13SN) aLambdaS871S0100000_40.l0).LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload success [");
        sb.append(((C13SN) aLambdaS871S0100000_40.l0).LIZ);
        sb.append("]-[");
        sb.append(((C13SN) aLambdaS871S0100000_40.l0).LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next [");
        sb.append(((Aweme) aLambdaS871S0100000_40.l0).getAid());
        sb.append("]-[");
        sb.append(C20132713jG.LIZ((Aweme) aLambdaS871S0100000_40.l0));
        sb.append("], preload done");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next [");
        sb.append(((Aweme) aLambdaS871S0100000_40.l0).getAid());
        sb.append("]-[");
        sb.append(C20132713jG.LIZ((Aweme) aLambdaS871S0100000_40.l0));
        sb.append("], preload not start");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next [");
        sb.append(((Aweme) aLambdaS871S0100000_40.l0).getAid());
        sb.append("]-[");
        sb.append(C20132713jG.LIZ((Aweme) aLambdaS871S0100000_40.l0));
        sb.append("], preloading");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        AccelerateControl.AcceleratePlayHandler acceleratePlayHandler = new AccelerateControl.AcceleratePlayHandler((C20109213fT) ((ColdBootAsyncSessionProvider) ((AccelerateControl) aLambdaS871S0100000_40.l0).LJI.getValue()).LIZIZ(null), ((AccelerateControl) aLambdaS871S0100000_40.l0).LJFF);
        QmiHandler.setName2(acceleratePlayHandler, "AccelerateControl$asyncHandler$2_invoke");
        return acceleratePlayHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PlayerConfig.Type playerType = ((AccelerateControl) aLambdaS871S0100000_40.l0).LIZ;
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        if (PlayerSettingCenter.INSTANCE.getEnablePlayerConfigOpt()) {
            playerType = PlayerConfig.Type.TT_CONFIG_OPT;
        }
        return new ColdBootAsyncSessionProvider(playerType, ((AccelerateControl) aLambdaS871S0100000_40.l0).LJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ColdBootAsyncControl.AcceleratePlayHandler acceleratePlayHandler = new ColdBootAsyncControl.AcceleratePlayHandler((C20109213fT) ((ColdBootAsyncSessionProvider) ((ColdBootAsyncControl) aLambdaS871S0100000_40.l0).LJI.getValue()).LIZIZ(null), ((ColdBootAsyncControl) aLambdaS871S0100000_40.l0).LJFF);
        QmiHandler.setName2(acceleratePlayHandler, "ColdBootAsyncControl$asyncHandler$2_invoke");
        return acceleratePlayHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PlayerConfig.Type playerType = ((ColdBootAsyncControl) aLambdaS871S0100000_40.l0).LIZ;
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        if (PlayerSettingCenter.INSTANCE.getEnablePlayerConfigOpt()) {
            playerType = PlayerConfig.Type.TT_CONFIG_OPT;
        }
        return new ColdBootAsyncSessionProvider(playerType, ((ColdBootAsyncControl) aLambdaS871S0100000_40.l0).LJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        int i = C1903680zWt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitaya预测结果 ");
        sb.append(((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getNeedPreload());
        sb.append(" 延迟");
        sb.append(((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getDelayTime() / 1000);
        sb.append("s后执行");
        C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        int i = C1903680zWt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local life pitaya预测结果 ");
        sb.append(((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getNeedPreload());
        sb.append(" 延迟");
        sb.append(((LiveLifePitayaPreloadInfo) aLambdaS871S0100000_40.l0).getDelayTime() / 1000);
        sb.append("s后执行");
        C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C13FI c13fi = (C13FI) aLambdaS871S0100000_40.l0;
        final RFRScene rFRScene = new RFRScene(c13fi.LIZ, c13fi.LJIIJ());
        final C13FI c13fi2 = (C13FI) aLambdaS871S0100000_40.l0;
        rFRScene.LIZIZ().LIZ = new C13FQ(true);
        rFRScene.LIZIZ().LIZ.LIZ = new C13EK() { // from class: X.13FL
            @Override // X.C13EK
            public final void onResult(boolean z, JSONObject jSONObject) throws JSONException {
                if (z && jSONObject != null && jSONObject.has("message_trigger")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("message_trigger");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("message_trigger", jSONObjectOptJSONObject);
                    jSONObject2.put("client_side_params", jSONObject3);
                    rFRScene.LIZLLL(c13fi2.LJIIIIZZ(6, jSONObject2));
                }
            }
        };
        return rFRScene;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        RankSimpleModel rankSimpleModel;
        Aweme aweme;
        String aid;
        BaseRankModel baseRankModelLJIILIIL = ((RFRScene) aLambdaS871S0100000_40.l0).LIZ.LJIILIIL();
        if (baseRankModelLJIILIIL == null || (rankSimpleModel = (RankSimpleModel) baseRankModelLJIILIIL.getOriginItem()) == null || (aweme = (Aweme) rankSimpleModel.LIZIZ) == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ViewExtensionsKt.makeGone(((EyeProtectionSettingActivity) aLambdaS871S0100000_40.l0).h4());
        EyeProtectionSettingActivity eyeProtectionSettingActivity = (EyeProtectionSettingActivity) aLambdaS871S0100000_40.l0;
        eyeProtectionSettingActivity.getClass();
        AhaUtil.Companion.getClass();
        DmtToast.makeNeutralToast(eyeProtectionSettingActivity, C817760Vvn.LJFF(R.string.__res_0x7f117bda)).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        ViewExtensionsKt.makeGone(((EyeProtectionSettingActivity) aLambdaS871S0100000_40.l0).h4());
        EyeProtectionSettingActivity eyeProtectionSettingActivity = (EyeProtectionSettingActivity) aLambdaS871S0100000_40.l0;
        eyeProtectionSettingActivity.getClass();
        AhaUtil.Companion.getClass();
        DmtToast.makeNeutralToast(eyeProtectionSettingActivity, C817760Vvn.LJFF(R.string.__res_0x7f117bda)).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        TTVideoEngine tTVideoEngine = new TTVideoEngine(((C20285714Iy) aLambdaS871S0100000_40.l0).LIZ.getContext(), 0);
        C20285714Iy c20285714Iy = (C20285714Iy) aLambdaS871S0100000_40.l0;
        tTVideoEngine.setTag("[Tools-TTVideoEngineWrapper]");
        tTVideoEngine.setCacheControlEnabled(true);
        tTVideoEngine.setVideoEngineCallback(c20285714Iy.LJIIIIZZ);
        c20285714Iy.LJFF.setValue(true);
        return tTVideoEngine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C20285714Iy c20285714IyLJII = ((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LJII();
        c20285714IyLJII.getClass();
        C20285214It.LIZJ("play");
        if (c20285714IyLJII.LIZ().getPlaybackState() == 1) {
            C20285214It.LIZJ("current state is playing, do nothing.");
        } else if (c20285714IyLJII.LJI.getValue()) {
            C20285214It.LIZJ("player has been released, do nothing.");
        } else {
            c20285714IyLJII.LIZ().play();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        try {
            ((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LJII().LIZIZ();
            CoroutineScopeKt.cancel$default(((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LIZLLL, null, 1, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CoroutineScopeKt.cancel$default(((UniMusicPlaySession) aLambdaS871S0100000_40.l0).LIZLLL, null, 1, null);
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        HideCoverTimeoutAnalyzer hideCoverTimeoutAnalyzer = (HideCoverTimeoutAnalyzer) aLambdaS871S0100000_40.l0;
        if (hideCoverTimeoutAnalyzer.LJ && !hideCoverTimeoutAnalyzer.LJI && !hideCoverTimeoutAnalyzer.LJII) {
            HideCoverTimeoutAnalyzer hideCoverTimeoutAnalyzer2 = (HideCoverTimeoutAnalyzer) aLambdaS871S0100000_40.l0;
            hideCoverTimeoutAnalyzer2.LJIIJJI(hideCoverTimeoutAnalyzer2.LIZJ, "IE-HideCoverTimeout");
            HideCoverTimeoutAnalyzer hideCoverTimeoutAnalyzer3 = (HideCoverTimeoutAnalyzer) aLambdaS871S0100000_40.l0;
            ImageError imageError = new ImageError("IE-HideCoverTimeout");
            Object[] objArr = {((HideCoverTimeoutAnalyzer) aLambdaS871S0100000_40.l0).LIZJ};
            hideCoverTimeoutAnalyzer3.getClass();
            C13Y4.LJIIJ("HideCoverTimeoutAnalyzer", imageError, objArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final Set<String> set = ((RevenueImageUrlService) aLambdaS871S0100000_40.l0).a;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1646010spI[]{new InterfaceC1646010spI() { // from class: X.13L0
            @Override // X.InterfaceC1646010spI
            public final List<String> LIZ(List<String> urls) {
                Intrinsics.checkNotNullParameter(urls, "urls");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
                Iterator<T> it = urls.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1650240sw7.LIZ((String) it.next(), "~tplv-obj.image"));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1646010spI
            public final boolean canHandle(String uri) {
                int iIndexOf$default;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!((C13L2) RevenueImageUrlServiceKt.LIZJ.getValue()).LIZLLL()) {
                    return false;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(uri, "webcast/new_user_grade_level_v1_", false, 2, null) && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) uri, ".png", 0, false, 6, (Object) null)) > 32) {
                    String strSubstring = uri.substring(32, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
                    IntRange intRange = new IntRange(1, 75);
                    if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                        return true;
                    }
                }
                return Intrinsics.areEqual(uri, "webcast/hide_paygrade_badge_v2.png");
            }
        }, new InterfaceC1646010spI() { // from class: X.13Ky
            public final List<Triple<String, String, IntRange>> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{new Triple("webcast/fansclub_new_advanced_badge_", "_xmp.png", new IntRange(1, 20)), new Triple("webcast/ranklist_fansclub_pop_advanced_badge_", "_xmp.png", new IntRange(1, 20)), new Triple("webcast/ranklist_fansclub_pop_super_badge_", "_xmp.png", new IntRange(1, 20)), new Triple("webcast/fansclub_effect_badge_", ".png", new IntRange(10, 20))});

            @Override // X.InterfaceC1646010spI
            public final List<String> LIZ(List<String> urls) {
                Intrinsics.checkNotNullParameter(urls, "urls");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
                Iterator<T> it = urls.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1650240sw7.LIZ((String) it.next(), "~tplv-obj.image"));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1646010spI
            public final boolean canHandle(String uri) {
                Object obj;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!((C13L2) RevenueImageUrlServiceKt.LIZJ.getValue()).LIZ()) {
                    return false;
                }
                Iterator<T> it = this.LIZ.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.startsWith$default(uri, (String) ((Triple) next).getFirst(), false, 2, null)) {
                        obj = next;
                        break;
                    }
                }
                Triple triple = (Triple) obj;
                if (triple != null) {
                    String str = (String) triple.getFirst();
                    String str2 = (String) triple.getSecond();
                    IntRange intRange = (IntRange) triple.getThird();
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) uri, str2, 0, false, 6, (Object) null);
                    if (iIndexOf$default > str.length()) {
                        String strSubstring = uri.substring(str.length(), iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
                        if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }, new InterfaceC1646010spI() { // from class: X.13L1
            @Override // X.InterfaceC1646010spI
            public final List<String> LIZ(List<String> urls) {
                Intrinsics.checkNotNullParameter(urls, "urls");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
                Iterator<T> it = urls.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1650240sw7.LIZ((String) it.next(), "~tplv-obj.image"));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1646010spI
            public final boolean canHandle(String uri) {
                char cCharAt;
                char cCharAt2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!((C13L2) RevenueImageUrlServiceKt.LIZJ.getValue()).LIZJ() || !StringsKt__StringsJVMKt.startsWith$default(uri, "webcast/paygrade_badge_level_", false, 2, null) || StringsKt__StringsKt.indexOf$default((CharSequence) uri, ".png", 0, false, 6, (Object) null) != 33 || '4' > (cCharAt = uri.charAt(29)) || cCharAt >= '8' || !Character.isDigit(uri.charAt(30)) || uri.charAt(31) != '_' || '1' > (cCharAt2 = uri.charAt(32)) || cCharAt2 >= '4') {
                    return false;
                }
                return true;
            }
        }, new InterfaceC1646010spI(set) { // from class: X.13Kz
            public final Set<String> LIZ;
            public final Set<String> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(set, "giftImageUriSet");
                this.LIZ = set;
                this.LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast/7ef47758a435313180e6b78b056dda4e.png", "webcast/722e56b42551d6490e5ebd9521287c67", "webcast/e9b7db267d0501b8963d8000c091e123.png", "webcast/5ddfcd51beaa7cad1294a4e517bc80fb.png", "webcast/4960c39f645d524beda5d50dc372510e.png", "webcast/11bcb8bdc16b66fb330346cb478c1c98", "webcast/d4006cb190c47aed60be5381e59a3696.png", "webcast/71801c53df3977b1470ac2afb8250ac1.png", "webcast/96e9bc9717d926732e37351fae827813.png", "webcast/2756f07818a73a8c79f024e959665110.png", "webcast/53f9109a6b72c2fa36392a8bfb57e0ea.png", "webcast/webcast_admin_badge.png", "webcast/subscribe_new_v3.png", "webcast/subscribe_new_yearly_v3.png"});
            }

            @Override // X.InterfaceC1646010spI
            public final List<String> LIZ(List<String> urls) {
                Intrinsics.checkNotNullParameter(urls, "urls");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
                Iterator<T> it = urls.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1650240sw7.LIZ((String) it.next(), "~tplv-obj.image"));
                }
                return arrayList;
            }

            @Override // X.InterfaceC1646010spI
            public final boolean canHandle(String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (!((C13L2) RevenueImageUrlServiceKt.LIZJ.getValue()).LIZIZ()) {
                    return false;
                }
                if (this.LIZIZ.contains(uri)) {
                    return true;
                }
                return this.LIZ.contains(uri);
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Integer numValueOf;
        HangoutCard card;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppear: awemeType=");
        sb.append(((Aweme) aLambdaS871S0100000_40.l0).getAwemeType());
        sb.append(", cardType=");
        HangoutCardStruct hangoutCardStruct = ((Aweme) aLambdaS871S0100000_40.l0).hangoutCardStruct;
        if (hangoutCardStruct != null && (card = hangoutCardStruct.getCard()) != null) {
            numValueOf = Integer.valueOf(card.getCardType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Integer numValueOf;
        HangoutCard card;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisAppear: awemeType=");
        sb.append(((Aweme) aLambdaS871S0100000_40.l0).getAwemeType());
        sb.append(", cardType=");
        HangoutCardStruct hangoutCardStruct = ((Aweme) aLambdaS871S0100000_40.l0).hangoutCardStruct;
        if (hangoutCardStruct != null && (card = hangoutCardStruct.getCard()) != null) {
            numValueOf = Integer.valueOf(card.getCardType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        TopViewStyleHelperRegistry[] topViewStyleHelperRegistryArrValues = TopViewStyleHelperRegistry.values();
        TopViewMaskManager topViewMaskManager = (TopViewMaskManager) aLambdaS871S0100000_40.l0;
        for (TopViewStyleHelperRegistry topViewStyleHelperRegistry : topViewStyleHelperRegistryArrValues) {
            if (topViewStyleHelperRegistry.isAvailable(topViewMaskManager.LIZIZ)) {
                TopViewMaskManager topViewMaskManager2 = (TopViewMaskManager) aLambdaS871S0100000_40.l0;
                return topViewStyleHelperRegistry.createStyleHelper(topViewMaskManager2.LIZ, topViewMaskManager2.LIZIZ);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws JSONException {
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        JSONObject jSONObject = new JSONObject();
        C13GW c13gw = (C13GW) aLambdaS871S0100000_40.l0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("async_get_ad_info", FastJSONObject.LIZIZ(((C13FV) c13gw.LIZ).LJFF));
        jSONObject.put("client_side_params", jSONObject2);
        awemeAdRankPitayaService.LJIJJ(8, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws JSONException {
        int i;
        if (((C20021813Fl) ((C13GW) aLambdaS871S0100000_40.l0).LIZ).LJIILIIL) {
            i = 8;
        } else {
            i = 7;
        }
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        JSONObject jSONObject = new JSONObject();
        C13GW c13gw = (C13GW) aLambdaS871S0100000_40.l0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("async_get_ad_info", FastJSONObject.LIZIZ(((C20021813Fl) c13gw.LIZ).LJIILL));
        jSONObject.put("client_side_params", jSONObject2);
        awemeAdRankPitayaService.LJIJJ(i, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS871S0100000_40 aLambdaS871S0100000_40) throws JSONException {
        int i;
        if (((C20021813Fl) ((C13GW) aLambdaS871S0100000_40.l0).LIZ).LJIILIIL) {
            i = 8;
        } else {
            i = 7;
        }
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        JSONObject jSONObject = new JSONObject();
        C13GW c13gw = (C13GW) aLambdaS871S0100000_40.l0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("async_get_ad_info", FastJSONObject.LIZIZ(((C20021813Fl) c13gw.LIZ).LJIILL));
        jSONObject.put("client_side_params", jSONObject2);
        awemeAdRankPitayaService.LJIJJ(i, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C20210413vn c20210413vn;
        C1673830tYA<C20027413Hp> c1673830tYA;
        ((SimilarAdFeedComponent) aLambdaS871S0100000_40.l0).LJJLIIIJLLLLLLLZ();
        if (ABManager.getInstance().getBooleanValue(true, "similar_ad_enable_fps_tracer", 31744, false) && (c20210413vn = ((SimilarAdFeedComponent) aLambdaS871S0100000_40.l0).f9196J) != null && (c1673830tYA = c20210413vn.a) != null) {
            c1673830tYA.postValue(new C20027413Hp("similar_ad", 2000L, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        QArchLiveData<Integer> qArchLiveData;
        Integer value;
        C13HO c13ho = ((SimilarAdFeedComponent) aLambdaS871S0100000_40.l0).I;
        if (c13ho == null || (qArchLiveData = c13ho.a) == null || (value = qArchLiveData.getValue()) == null || value.intValue() != 2) {
            ((SimilarAdFeedComponent) aLambdaS871S0100000_40.l0).LJJLIIJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$122(kotlin.jvm.internal.ALambdaS871S0100000_40 r4) {
        /*
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure r0 = (com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
            X.12n5 r0 = X.C14BT.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.antiAddictionService()
            kotlin.ranges.LongRange r0 = r0.LJFF()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            X.12n5 r0 = X.C14BT.LIZ
            java.lang.Object r2 = r0.get(r1)
            java.util.HashSet r2 = (java.util.HashSet) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = java.lang.System.identityHashCode(r3)
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            java.lang.String r0 = r3.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L67
            X.14PX r1 = X.C14PX.LIZ
            java.lang.String r0 = r3.getAid()
            if (r0 != 0) goto L53
            java.lang.String r0 = ""
        L53:
            r1.getClass()
            int r0 = X.C14PX.LIZIZ(r0)
            long r3 = (long) r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L67
            r0 = 1
        L62:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L67:
            r0 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS871S0100000_40.invoke$122(kotlin.jvm.internal.ALambdaS871S0100000_40):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        int alpha;
        Integer numValueOf;
        Drawable background;
        MultiSegmentMaskView multiSegmentMaskViewLJJL = ((FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0).LJJL();
        if (multiSegmentMaskViewLJJL != null && (background = multiSegmentMaskViewLJJL.getBackground()) != null) {
            alpha = background.getAlpha();
        } else {
            alpha = -1;
        }
        MultiSegmentMaskView multiSegmentMaskViewLJJL2 = ((FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0).LJJL();
        Integer numValueOf2 = null;
        if (multiSegmentMaskViewLJJL2 != null) {
            numValueOf = Integer.valueOf(multiSegmentMaskViewLJJL2.getVisibility());
        } else {
            numValueOf = null;
        }
        String strLJJLIIIIJ = FeedBottomMaskPresenter.LJJLIIIIJ(numValueOf);
        MultiSegmentMaskView multiSegmentMaskViewLJJL3 = ((FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0).LJJL();
        if (multiSegmentMaskViewLJJL3 != null) {
            numValueOf2 = Integer.valueOf(multiSegmentMaskViewLJJL3.getHeight());
        }
        Task.callInBackground(new ACallableS3S1201000_40(alpha, (FeedBottomMaskPresenter) aLambdaS871S0100000_40.l0, numValueOf2, strLJJLIIIIJ, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        MutableLiveData<Unit> mutableLiveData;
        AnonymousClass1417 anonymousClass1417 = (AnonymousClass1417) aLambdaS871S0100000_40.l0;
        ViewGroup viewGroup = anonymousClass1417.LJFF;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            viewGroup = null;
        }
        if (viewGroup.getVisibility() != 0) {
            ViewGroup viewGroup3 = anonymousClass1417.LJFF;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            } else {
                viewGroup2 = viewGroup3;
            }
            viewGroup2.setVisibility(0);
        }
        anonymousClass1417.LJIJ(false, true);
        anonymousClass1417.LJIJI(true, true, true, true, false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("enter_method", "manual_click");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightBtnClick", "()V", "0");
        C202386140v c202386140v = anonymousClass1417.LIZ;
        if (c202386140v != null && (mutableLiveData = c202386140v.h) != null) {
            mutableLiveData.postValue(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SmartService service;
        IGrootFeedService.LIZ.getClass();
        QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(14, null);
        Intrinsics.checkNotNullParameter(questionCacheLJFF, "<this>");
        Integer numLJJLJLI = questionCacheLJFF.LJJLJLI();
        if (numLJJLJLI != null && numLJJLJLI.intValue() == 170010) {
            C13I1.LIZ(((HangoutQuestionCacheComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment()).a.postValue(questionCacheLJFF);
        } else {
            HangoutQuestionCacheComponent hangoutQuestionCacheComponent = (HangoutQuestionCacheComponent) aLambdaS871S0100000_40.l0;
            if (!hangoutQuestionCacheComponent.b && !hangoutQuestionCacheComponent.c && (service = SmartServiceManager.Companion.instance().getService("smart_general_questionnaire")) != null && service.enable()) {
                service.LIZIZ(hangoutQuestionCacheComponent);
                hangoutQuestionCacheComponent.b = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        boolean zBooleanValue;
        C20231013z7 c20231013z7 = C20231113z8.LIZ;
        FragmentActivity activity = ((MAPlayerComponent) aLambdaS871S0100000_40.l0).getActivity();
        if (C20231013z7.LIZIZ == null) {
            Boolean cache = SharePrefCache.inst().getShowVideoBitrateInfo().getCache();
            if (cache == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = cache.booleanValue();
            }
            C20231013z7.LIZIZ = Boolean.valueOf(zBooleanValue);
        }
        if (C20231013z7.LIZIZ.booleanValue()) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
            TextView textView = new TextView(activity);
            c20231013z7.LIZ = textView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, -1));
            c20231013z7.LIZ.setPadding(10, (int) UIUtils.dip2Px(activity, 30.0f), 0, 0);
            c20231013z7.LIZ.setTextColor(-65536);
            viewGroup.addView(c20231013z7.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C21331418Td.LIZIZ("RefreshMobComponent observeInitSucceeded");
        for (Aweme aweme : ((RefreshMobComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getDataContext()) {
            Intrinsics.checkNotNullParameter(aweme, "<this>");
            aweme.putOtherParams("IS_CHANNEL_FIRST_REFRESH", Boolean.TRUE);
        }
        if (C14IL.LIZ) {
            for (Aweme aweme2 : ((RefreshMobComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getDataContext()) {
                Intrinsics.checkNotNullParameter(aweme2, "<this>");
                aweme2.putOtherParams("IS_LAUNCH_FIRST_REFRESH", Boolean.TRUE);
            }
            C14IL.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        final String appId = ECAppInfoService.INSTANCE.getAppId();
        if (appId != null) {
            final ClientAIServiceImpl clientAIServiceImpl = (ClientAIServiceImpl) aLambdaS871S0100000_40.l0;
            try {
                PitayaCoreFactory.getCore(appId).queryPackage("ecom_feature_infra", new PTYPackageCallback() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$initFeature$1$1$1
                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                    public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                        String str;
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initFeature queryPackage success = ");
                        sb.append(z);
                        sb.append(", error = ");
                        sb.append(pTYError);
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fail_msg", String.valueOf(pTYError));
                        int i = ClientAIServiceImpl.LJFF;
                        C337680D5n c337680D5n = ClientAIServiceImpl.LIZIZ;
                        ClientAIServiceImpl.LJFF = i + 1;
                        jSONObject.put("retry_times", i);
                        if (z) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        jSONObject.put("is_success", str);
                        eCEventService.logV3("ecom_feature_center_init_status", jSONObject);
                        if (z) {
                            IPitayaCore core = PitayaCoreFactory.getCore(appId);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("purpose", "init_feature");
                            core.runTask("ecom_feature_infra", new PTYTaskData(jSONObject2), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$initFeature$1$1$1$onResult$3
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z2, PTYError pTYError2, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo2) {
                                    Object objOpt;
                                    JSONObject params;
                                    C337680D5n c337680D5n2 = ClientAIServiceImpl.LIZIZ;
                                    ClientAIServiceImpl.LJ = Long.valueOf(SystemClock.uptimeMillis() - ClientAIServiceImpl.LIZLLL);
                                    if (!z2) {
                                        ClientAIServiceImpl.LIZJ = 3;
                                        Iterator<Function1<Boolean, Unit>> it = ClientAIServiceImpl.LJI.iterator();
                                        while (it.hasNext()) {
                                            it.next().invoke(Boolean.FALSE);
                                        }
                                        ClientAIServiceImpl.LJI.clear();
                                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ecom_feature_infra");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("initFeature failed, error = ");
                                        sb2.append(pTYError2);
                                        sb2.append(", outputDataPTY = ");
                                        sb2.append(pTYTaskData);
                                        eCLoggerTag2.i(StringBuilderCache.release(sb2));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("initFeature find error: ");
                                        sb3.append(pTYError2);
                                        ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb3));
                                        return;
                                    }
                                    ClientAIServiceImpl.LIZJ = 2;
                                    Iterator<Function1<Boolean, Unit>> it2 = ClientAIServiceImpl.LJI.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().invoke(Boolean.TRUE);
                                    }
                                    ClientAIServiceImpl.LJI.clear();
                                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                                        objOpt = params.opt("error");
                                        if (objOpt != null) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("initFeature find error: ");
                                            sb4.append(objOpt);
                                            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb4));
                                        }
                                    } else {
                                        objOpt = null;
                                    }
                                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("ecom_feature_infra");
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("initFeature success, error = ");
                                    sb5.append(objOpt);
                                    eCLoggerTag3.i(StringBuilderCache.release(sb5));
                                }
                            });
                            return;
                        }
                        if (ClientAIServiceImpl.LJFF > 20) {
                            ClientAIServiceImpl.LIZJ = 3;
                            Iterator<Function1<Boolean, Unit>> it = ClientAIServiceImpl.LJI.iterator();
                            while (it.hasNext()) {
                                it.next().invoke(Boolean.FALSE);
                            }
                            ClientAIServiceImpl.LJI.clear();
                            return;
                        }
                        ClientAIServiceImpl clientAIServiceImpl2 = clientAIServiceImpl;
                        ((Handler) clientAIServiceImpl2.LIZ.getValue()).postDelayed(new RunnableC20014913Cu(new ALambdaS871S0100000_40(clientAIServiceImpl2, 1)), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    }
                });
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.cli2.ClientAIServiceImpl$initFeature$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                C337680D5n c337680D5n = ClientAIServiceImpl.LIZIZ;
                ClientAIServiceImpl.LJ = Long.valueOf(SystemClock.uptimeMillis() - ClientAIServiceImpl.LIZLLL);
                ClientAIServiceImpl.LIZJ = 3;
                Iterator<Function1<Boolean, Unit>> it = ClientAIServiceImpl.LJI.iterator();
                while (it.hasNext()) {
                    it.next().invoke(Boolean.FALSE);
                }
                ClientAIServiceImpl.LJI.clear();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initFeature error = ");
                sb.append(e.getMessage());
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Context context = ((C14BO) aLambdaS871S0100000_40.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C14BO c14bo = (C14BO) aLambdaS871S0100000_40.l0;
        ECVideoPlayerView eCVideoPlayerView = new ECVideoPlayerView(context, null, 0, new SimPlayerStrategyConfig(c14bo.c, c14bo.d.isSharePlayer(), false, 0, false, null, false, false, 236, null));
        C14BO c14bo2 = (C14BO) aLambdaS871S0100000_40.l0;
        if (!c14bo2.d.isSharePlayer() && C14BO.LIZLLL(eCVideoPlayerView, c14bo2.b, c14bo2.d)) {
            IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView, ScaleType.FIT_CENTER, null, 2, null);
            eCVideoPlayerView.registerPlayerListener(c14bo2.f);
        }
        return eCVideoPlayerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        List<InterfaceC20268814Cl> listLIZLLL = ((ECVideoPlayer) aLambdaS871S0100000_40.l0).LIZLLL();
        ECVideoPlayer eCVideoPlayer = (ECVideoPlayer) aLambdaS871S0100000_40.l0;
        for (InterfaceC20268814Cl interfaceC20268814Cl : listLIZLLL) {
            eCVideoPlayer.getClass();
            ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(eCVideoPlayer, interfaceC20268814Cl, 0);
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                aLambdaS565S0200000_40.invoke();
            } else {
                eCVideoPlayer.n.post(new RunnableC1353450lDQ(aLambdaS565S0200000_40));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(((ECVideoPlayer) aLambdaS871S0100000_40.l0).c.hashCode());
        sb.append(" DispatchVideoStatus ");
        sb.append(C14D6.LIZ(((ECVideoPlayer) aLambdaS871S0100000_40.l0).h.LIZLLL));
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = ((SQLiteDatabase) aLambdaS871S0100000_40.l0).rawQuery("select * from DynamicResource", new String[0]);
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        SQLiteDatabase sQLiteDatabase = IMCResourceDataBaseHelper.LIZ;
                        DynamicUtils.LIZLLL(IMCResourceDataBaseHelper.LIZIZ(cursorRawQuery), false);
                    } while (cursorRawQuery.moveToNext());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.imc.res2.db.IMCResourceDataBaseHelper$getDBDynamicResource$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                C19920112q4.LIZ(O.C("初始化拉取资源位元信息异常: ", e.getMessage()));
                if (cursorRawQuery != null) {
                }
            }
            cursorRawQuery.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        SmartService service;
        IGrootFeedService.LIZ.getClass();
        QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(12, null);
        Intrinsics.checkNotNullParameter(questionCacheLJFF, "<this>");
        Integer numLJJLJLI = questionCacheLJFF.LJJLJLI();
        if (numLJJLJLI != null && numLJJLJLI.intValue() == 170010) {
            C13I1.LIZ(((QuestionCacheComponent) aLambdaS871S0100000_40.l0).LJIILIIL().getFragment()).a.postValue(questionCacheLJFF);
        } else {
            QuestionCacheComponent questionCacheComponent = (QuestionCacheComponent) aLambdaS871S0100000_40.l0;
            if (!questionCacheComponent.b && !questionCacheComponent.c && (service = SmartServiceManager.Companion.instance().getService("smart_square_feed_questionnaire")) != null && service.enable()) {
                service.LIZIZ(questionCacheComponent);
                questionCacheComponent.b = true;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_double_line_animation", 31744, 1) == 1) {
            InterfaceC21562519Ka interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ((C1025120cfr) aLambdaS871S0100000_40.l0).getAbility(InterfaceC21562519Ka.class);
            if (interfaceC21562519Ka != null) {
                AnchorAnimation anchorAnimationE = interfaceC21562519Ka.E();
                if (anchorAnimationE != null) {
                    anchorAnimationE.type = AnchorAnimationType.ManualControl.getValue();
                    interfaceC21562519Ka.k(anchorAnimationE);
                }
                interfaceC21562519Ka.L(AnchorAnimationType.Double);
            }
        } else {
            InterfaceC21562519Ka interfaceC21562519Ka2 = (InterfaceC21562519Ka) C1328480kZ9.LIZ((C1025120cfr) aLambdaS871S0100000_40.l0).getAbility(InterfaceC21562519Ka.class);
            if (interfaceC21562519Ka2 != null) {
                interfaceC21562519Ka2.L(AnchorAnimationType.Double);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        IPlayerManager iPlayerManager;
        ViewGroup.LayoutParams layoutParams;
        C20183213rP c20183213rP;
        IPlayerManager iPlayerManager2;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        IPlayerManager iPlayerManager3;
        VideoPlayView videoPlayView = (VideoPlayView) aLambdaS871S0100000_40.l0;
        C20183113rO c20183113rO = videoPlayView.a;
        if (c20183113rO != null && c20183113rO.LIZIZ) {
            C20183213rP c20183213rP2 = videoPlayView.c;
            if (c20183213rP2 != null && (iPlayerManager3 = c20183213rP2.LIZLLL) != null) {
                iPlayerManager3.LJFF();
            }
        } else {
            C20183213rP c20183213rP3 = videoPlayView.c;
            if (c20183213rP3 != null && (iPlayerManager = c20183213rP3.LIZLLL) != null) {
                iPlayerManager.LJLJLJ();
            }
        }
        ((VideoPlayView) aLambdaS871S0100000_40.l0).LIZ();
        final VideoPlayView videoPlayView2 = (VideoPlayView) aLambdaS871S0100000_40.l0;
        KeepSurfaceTextureView keepSurfaceTextureView = videoPlayView2.d;
        String str = null;
        if (keepSurfaceTextureView != null) {
            layoutParams = keepSurfaceTextureView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C20183113rO c20183113rO2 = videoPlayView2.a;
            if (c20183113rO2 != null) {
                str = c20183113rO2.LJII;
            }
            if (Intrinsics.areEqual(str, "reuse")) {
                TimonTransmit.android_view_View_post(videoPlayView2, new Runnable() { // from class: X.13rR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                        VideoPlayView videoPlayView3 = videoPlayView2;
                        if (videoPlayView3.j == 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        videoPlayView3.j = i;
                        marginLayoutParams2.bottomMargin = i;
                        videoPlayView3.requestLayout();
                    }
                });
            }
        }
        VideoPlayView videoPlayView3 = (VideoPlayView) aLambdaS871S0100000_40.l0;
        C20183113rO c20183113rO3 = videoPlayView3.a;
        if (c20183113rO3 != null && !c20183113rO3.LIZLLL && (c20183213rP = videoPlayView3.c) != null && (iPlayerManager2 = c20183213rP.LIZLLL) != null) {
            iPlayerManager2.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        for (Aweme aweme : (List) aLambdaS871S0100000_40.l0) {
            String aid = aweme.getAid();
            if (aid != null) {
                RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                if (!RecentFeedRecorderService.LJIILJJIL().containsKey((Object) aid)) {
                    RecentFeedRecorderService.LJIILJJIL().put(aid, RecentFeedRecorderService.LJIIJ(new RecentFeedRecorderService.AwemeAdReorderUploadModel(aweme)));
                }
            }
            if (!PreloadParseAdapterAB.LIZIZ(32) || PreloadParseAdapterAB.LIZIZ) {
                RecentFeedRecorderService.LIZ.LJIIIIZZ(aweme);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        C13QJ c13qjLIZIZ;
        String urlKey;
        VideoUrlModel playAddr;
        List<BitRate> bitRate;
        Video video;
        List<BitRate> bitRate2;
        VideoUrlModel playAddr2;
        int iLIZ = RestoreChooseFirstFeedVideoBitrateConfig.LIZ();
        Object obj = null;
        if (iLIZ == 1) {
            Video video2 = ((Aweme) aLambdaS871S0100000_40.l0).getVideo();
            if (video2 != null) {
                playAddr2 = video2.getPlayAddr();
            } else {
                playAddr2 = null;
            }
            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr2);
            ICacheManager.LIZ.getClass();
            c13qjLIZIZ = C13QU.LIZ().LIZLLL(simVideoUrlModelLJIIJJI, ICacheManager.CacheMode.FromMemory);
        } else if (iLIZ == 2) {
            ICacheManager.LIZ.getClass();
            ICacheManager iCacheManagerLIZ = C13QU.LIZ();
            Video video3 = ((Aweme) aLambdaS871S0100000_40.l0).getVideo();
            if (video3 != null && (playAddr = video3.getPlayAddr()) != null) {
                urlKey = playAddr.getUrlKey();
            } else {
                urlKey = null;
            }
            c13qjLIZIZ = iCacheManagerLIZ.LIZIZ(urlKey);
        } else {
            c13qjLIZIZ = C13QS.LIZ;
        }
        if (c13qjLIZIZ.isCached() && (c13qjLIZIZ instanceof C13QO)) {
            Aweme aweme = (Aweme) aLambdaS871S0100000_40.l0;
            try {
                Video video4 = aweme.getVideo();
                if (video4 != null && (bitRate = video4.getBitRate()) != null) {
                    Iterator<T> it = bitRate.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((BitRate) next).getUrlKey(), ((C13QO) c13qjLIZIZ).LIZIZ)) {
                            obj = next;
                            break;
                        }
                    }
                    BitRate bitRate3 = (BitRate) obj;
                    if (bitRate3 != null && (video = aweme.getVideo()) != null && (bitRate2 = video.getBitRate()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) bitRate2, (Function1) new ALambdaS924S0100000_40(bitRate3, 71));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.ServerUnconsumedFeedCacheHelper$chooseAndSaveUnreadCacheSerial$result$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return (Aweme) aLambdaS871S0100000_40.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        HangoutMainComponent hangoutMainComponent = (HangoutMainComponent) aLambdaS871S0100000_40.l0;
        qGroupPresenter.add(new MobFlushPresenter(hangoutMainComponent.LJIILIIL().getFragment()));
        qGroupPresenter.add((QFragmentPresenter) hangoutMainComponent.g.getValue());
        qGroupPresenter.add(new RouteGroupPresenter(hangoutMainComponent.LJJIIJZLJL(), hangoutMainComponent.LJIILIIL()));
        qGroupPresenter.add(new InnerCachePresenter(hangoutMainComponent.LJIILIIL()));
        if (HangoutNotesLandingStyleAB.INSTANCE.getEnable()) {
            qGroupPresenter.add(new C2PublishPresenter(hangoutMainComponent.LJJIIJZLJL(), hangoutMainComponent.LJIILIIL()));
        }
        qGroupPresenter.add(new TopDividerPresenter(hangoutMainComponent.LJJIIJZLJL(), hangoutMainComponent.LJIILIIL()));
        qGroupPresenter.add(new CardExposePresenter(hangoutMainComponent.LJJIIJZLJL(), hangoutMainComponent.LJIILIIL()));
        qGroupPresenter.add(new FeedPreloadPresenter(hangoutMainComponent.LJJIIJZLJL(), hangoutMainComponent.LJIILIIL()));
        qGroupPresenter.add(new WidgetOuterGuidePresenter(hangoutMainComponent.LJJIIJZLJL()));
        return qGroupPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        PlayModeActionGuide playModeActionGuide = PlayModeActionGuide.b;
        playModeActionGuide.getClass();
        if (!C20193213t1.LIZ(playModeActionGuide)) {
            Lazy lazy = ListenAwemeKVUtils.LIZ;
            if (System.currentTimeMillis() - ((Number) ListenAwemeKVUtils.LIZIZ("play_mode_guide_show_frequency_start_time", 0L)).longValue() > C20203513ug.LIZ().LJIIIZ() * 3600 * 1000) {
                ListenAwemeKVUtils.LIZJ(0, "play_mode_guide_show_frequency_count_limit");
            }
            if (((Number) ListenAwemeKVUtils.LIZIZ("play_mode_guide_show_frequency_count_limit_app_lifecycle", 0)).intValue() < C20203513ug.LIZ().LJIIIIZZ()) {
                if (((Number) ListenAwemeKVUtils.LIZIZ("play_mode_guide_show_frequency_count_limit", 0)).intValue() < C20203513ug.LIZ().LJII()) {
                    DuxPopover duxPopoverLIZ = C1231210i2G.LIZ(((C1351190l9m) aLambdaS871S0100000_40.l0).LIZ, ExtKt.LIZIZ(R.string.__res_0x7f115106), false);
                    if (duxPopoverLIZ != null) {
                        duxPopoverLIZ.show(((C1351190l9m) aLambdaS871S0100000_40.l0).LIZIZ, 48, false, 0.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                        C20193213t1.LIZIZ(playModeActionGuide);
                        ListenAwemeKVUtils.LIZJ(Integer.valueOf(((Number) ListenAwemeKVUtils.LIZIZ("play_mode_guide_show_frequency_count_limit_app_lifecycle", 0)).intValue() + 1), "play_mode_guide_show_frequency_count_limit_app_lifecycle");
                        int iIntValue = ((Number) ListenAwemeKVUtils.LIZIZ("play_mode_guide_show_frequency_count_limit", 0)).intValue();
                        if (iIntValue == 0) {
                            ListenAwemeKVUtils.LIZJ(Long.valueOf(System.currentTimeMillis()), "play_mode_guide_show_frequency_start_time");
                        }
                        ListenAwemeKVUtils.LIZJ(Integer.valueOf(iIntValue + 1), "play_mode_guide_show_frequency_count_limit");
                    }
                } else {
                    PlayModeActionGuide.LIZIZ("frequency");
                }
            } else {
                PlayModeActionGuide.LIZIZ("app_lifecycle");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        String uri;
        int width;
        List<String> urlList;
        ProductVideoVO productVideoVO = (ProductVideoVO) aLambdaS871S0100000_40.l0;
        ECUrlModel eCUrlModel = productVideoVO.a;
        if (eCUrlModel == null || (uri = eCUrlModel.getUri()) == null) {
            uri = "";
        }
        ECUrlModel eCUrlModel2 = productVideoVO.a;
        int height = 0;
        if (eCUrlModel2 != null) {
            width = eCUrlModel2.getWidth();
        } else {
            width = 0;
        }
        ECUrlModel eCUrlModel3 = productVideoVO.a;
        if (eCUrlModel3 != null) {
            height = eCUrlModel3.getHeight();
        }
        PlayItemBuilder playItemBuilder = new PlayItemBuilder();
        playItemBuilder.setVideoKey(uri);
        playItemBuilder.setKey(uri);
        ECUrlModel eCUrlModel4 = productVideoVO.a;
        if (eCUrlModel4 != null && (urlList = eCUrlModel4.getUrlList()) != null) {
            Iterator<T> it = urlList.iterator();
            while (it.hasNext()) {
                playItemBuilder.addUrl((String) it.next());
            }
        }
        playItemBuilder.setSize(width * height);
        playItemBuilder.setCodecType(CodecType.CODEC_TYPE_265);
        playItemBuilder.setDuration(productVideoVO.c);
        ECPlayItem eCPlayItemBuild = playItemBuilder.build();
        if (eCPlayItemBuild == null) {
            return null;
        }
        ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
        eCVideoModelBuilder.setVid(uri);
        eCVideoModelBuilder.setPlayerOptions(new ECPlayerOptions(true, true, 0, 0, 0, false, false, true, null, 380, null));
        eCVideoModelBuilder.setVideoSize(height, width);
        eCVideoModelBuilder.setDuration(Long.valueOf(productVideoVO.c));
        eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
        return eCVideoModelBuilder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$132(kotlin.jvm.internal.ALambdaS871S0100000_40 r10) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS871S0100000_40.invoke$132(kotlin.jvm.internal.ALambdaS871S0100000_40):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS871S0100000_40 aLambdaS871S0100000_40) {
        int iIntValue;
        Integer num;
        FavouriteGuide favouriteGuide = FavouriteGuide.b;
        favouriteGuide.getClass();
        if (!C20193213t1.LIZ(favouriteGuide) && ((C1348600l5b) aLambdaS871S0100000_40.l0).LIZIZ != null) {
            Lazy lazy = ListenAwemeKVUtils.LIZ;
            long jLongValue = ((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_start_time", 0L)).longValue();
            if (((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_count_limit_app_lifecycle", 0)).intValue() <= C20203513ug.LIZ().LIZIZ()) {
                if (System.currentTimeMillis() - jLongValue > C20203513ug.LIZ().LIZJ() * 3600 * 1000) {
                    ListenAwemeKVUtils.LIZJ(0, "favourite_guide_show_frequency_count_limit");
                }
            } else if (System.currentTimeMillis() - jLongValue > C20203513ug.LIZ().LJFF() * 3600 * 1000) {
                ListenAwemeKVUtils.LIZJ(0, "favourite_guide_show_frequency_count_limit");
            }
            Aweme aweme = ((C1348600l5b) aLambdaS871S0100000_40.l0).LIZJ;
            if (aweme != null && (num = aweme.duration) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int iIntValue2 = ((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_count_limit_app_lifecycle", 0)).intValue();
            int iIntValue3 = ((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_count_limit", 0)).intValue();
            if (iIntValue2 > C20203513ug.LIZ().LIZIZ() ? iIntValue < C20203513ug.LIZ().LIZLLL() * 60 * 1000 || iIntValue3 < C20203513ug.LIZ().LJ() : iIntValue3 < C20203513ug.LIZ().LIZ()) {
                DuxPopover duxPopoverLIZ = C1231210i2G.LIZ(((C1348600l5b) aLambdaS871S0100000_40.l0).LIZ, C20203513ug.LIZ().LJI(), false);
                if (duxPopoverLIZ != null) {
                    duxPopoverLIZ.show(((C1348600l5b) aLambdaS871S0100000_40.l0).LIZIZ, 48, true, 0.0f, 0, 0);
                    C20193213t1.LIZIZ(favouriteGuide);
                    ListenAwemeKVUtils.LIZJ(Integer.valueOf(((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_count_limit_app_lifecycle", 0)).intValue() + 1), "favourite_guide_show_frequency_count_limit_app_lifecycle");
                    int iIntValue4 = ((Number) ListenAwemeKVUtils.LIZIZ("favourite_guide_show_frequency_count_limit", 0)).intValue();
                    if (iIntValue4 == 0) {
                        ListenAwemeKVUtils.LIZJ(Long.valueOf(System.currentTimeMillis()), "favourite_guide_show_frequency_start_time");
                    }
                    ListenAwemeKVUtils.LIZJ(Integer.valueOf(iIntValue4 + 1), "favourite_guide_show_frequency_count_limit");
                }
            } else {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("type", "frequency");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_aweme_favourite_guide_frequency", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.guide.action.FavouriteGuide", "com.ss.android.ugc.aweme.listen.guide.action.FavouriteGuide", "logFavouriteGuideFrequencyHit", "(Ljava/lang/String;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(C20184613rd c20184613rd, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20184613rd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(VideoPlayView videoPlayView, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoPlayView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(InterfaceC19929012rV interfaceC19929012rV, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC19929012rV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ListenAwemePageFragment listenAwemePageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = listenAwemePageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(GrayConfigManager grayConfigManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = grayConfigManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(ECVideoPlayer eCVideoPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCVideoPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(FeedManualResolutionComponent feedManualResolutionComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedManualResolutionComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS871S0100000_40(AnonymousClass1431 anonymousClass1431, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1431;
    }
}
