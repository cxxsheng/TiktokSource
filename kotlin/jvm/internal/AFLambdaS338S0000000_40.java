package kotlin.jvm.internal;

import X.AnonymousClass1424;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1483;
import X.AnonymousClass1496;
import X.C01A9;
import X.C01QE;
import X.C01VX;
import X.C030G;
import X.C09GF;
import X.C0UY4;
import X.C1226810hvA;
import X.C1259640im7;
import X.C1271920j5v;
import X.C1281970jM8;
import X.C1282060jMH;
import X.C1292890jdk;
import X.C1349660l7J;
import X.C135E;
import X.C1383480lzr;
import X.C13DS;
import X.C13DT;
import X.C13DW;
import X.C13EB;
import X.C13EJ;
import X.C13FC;
import X.C13FE;
import X.C13FP;
import X.C13G7;
import X.C13HH;
import X.C13J7;
import X.C13K9;
import X.C13L2;
import X.C13NO;
import X.C13PZ;
import X.C13U1;
import X.C142P;
import X.C143Y;
import X.C14AN;
import X.C14CX;
import X.C14EB;
import X.C14FY;
import X.C14G2;
import X.C14GA;
import X.C14GW;
import X.C14H3;
import X.C14HG;
import X.C14HP;
import X.C14HV;
import X.C14M9;
import X.C157500cE;
import X.C1740710vI2;
import X.C1758320vkR;
import X.C1760160vnP;
import X.C1920320zxj;
import X.C19891512lS;
import X.C19897212mN;
import X.C19898612mb;
import X.C19903312nM;
import X.C19903512nO;
import X.C19903712nQ;
import X.C19904112nU;
import X.C19905212nf;
import X.C19906612nt;
import X.C19908112o8;
import X.C19909212oJ;
import X.C19919412px;
import X.C19920112q4;
import X.C19929112rW;
import X.C19929212rX;
import X.C19940212tJ;
import X.C1CIH;
import X.C20013413Cf;
import X.C20013513Cg;
import X.C20022013Fn;
import X.C20024013Gh;
import X.C20024213Gj;
import X.C20027913Hu;
import X.C20028813Id;
import X.C20035713Ku;
import X.C20035813Kv;
import X.C20041013Mv;
import X.C20046713Pa;
import X.C20050313Qk;
import X.C20050713Qo;
import X.C20051113Qs;
import X.C20059413Tx;
import X.C20101313eC;
import X.C20123013hh;
import X.C20123313hk;
import X.C20133813jR;
import X.C20154013mh;
import X.C20154113mi;
import X.C20158513nQ;
import X.C20158713nS;
import X.C20162113o0;
import X.C20166613oj;
import X.C20168813p5;
import X.C20169113p8;
import X.C20187613s7;
import X.C20201013uH;
import X.C20220813xT;
import X.C20222713xm;
import X.C20233913za;
import X.C20234813zj;
import X.C202393141c;
import X.C202397141g;
import X.C202398141h;
import X.C202405141o;
import X.C202407141q;
import X.C20264814Ax;
import X.C20272014Dr;
import X.C20277814Fx;
import X.C20279914Gs;
import X.C20291714Lg;
import X.C20292614Lp;
import X.C20292914Ls;
import X.C2124408Dv;
import X.C21544219Cz;
import X.C2199921Awd;
import X.C2218261Bl7;
import X.C281270AtW;
import X.C319840CYx;
import X.C382450EsK;
import X.C385001Uv;
import X.C468450IIm;
import X.C671280QEp;
import X.C793202wZ;
import X.C818850VxY;
import X.C840650Wrc;
import X.C887703Se;
import X.C959270axe;
import X.InterfaceC1232480i4J;
import X.InterfaceC19892912lg;
import X.InterfaceC19893012lh;
import X.InterfaceC19936012sd;
import X.InterfaceC20162813o7;
import X.InterfaceC20170413pL;
import X.InterfaceC20172013pb;
import X.InterfaceC20292814Lr;
import X.InterfaceC2314331Fbg;
import X.InterfaceC470030IOo;
import X.InterpolatorC699100RNp;
import Y.AComparatorS818S0100000_40;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ec.core.clientai.feature.FeatureCollectFunctions;
import com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterManager;
import com.bytedance.android.ec.core.clientai.feature.producer.BTMInfoFeaturePTYProducer;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlServiceKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.app.miniapp.anniex.control.BdpAnnieArgusControlUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.im.core.exp.ImSdkSendMsgZTAuthCacheExperiment;
import com.bytedance.ies.im.core.opt.SdkOptionsNewConversationCheck;
import com.bytedance.ies.safemode.SafeModeOptConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutRealtimeSearchSequenceKey;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.FeedDislikeParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter.CoverRequestPresenter;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ThreadConfigSetApi;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.business.ClassroomHostAccount;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostPlayer;
import com.bytedance.ies.ugc.nunki.impl.feature.NunkiFeatureCenter;
import com.bytedance.ies.ugc.nunki.impl.feature.NunkiFeaturePool;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.ugc.nunki.impl.repo.NunkiStrategyFiller;
import com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleEngine;
import com.bytedance.im.core.abtest.IMSdkOptions;
import com.bytedance.im.core.abtest.SendMsgZTAuthCacheConfig;
import com.bytedance.imc.resource.db.IMCResourceDataBaseHelper;
import com.bytedance.imc.resource.utils.DynamicUtils;
import com.bytedance.imc.resource.utils.UpdateCacheUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IFeatureSchema;
import com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.utils.RomUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.ThreadPoolConfig;
import com.ss.android.ugc.aweme.ab.ThreadPoolDetailConfig;
import com.ss.android.ugc.aweme.ab.ToolRecordPreLoadConfig;
import com.ss.android.ugc.aweme.abtest.RelatedEnterTwoColumnExperiment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.qrcode.submit.LoginQrCodeSubmitSettings;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.feed.IVideoLuminanceService;
import com.ss.android.ugc.aweme.ad.feed.detail.PlayletAdPitayaClientExp;
import com.ss.android.ugc.aweme.ad.service.VideoLuminanceService;
import com.ss.android.ugc.aweme.ad.video.utils.AdVideBrandApi;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.adaptation.AdaptationTopThroughOptimizeExperiment;
import com.ss.android.ugc.aweme.adaptation.exp.BottomSpaceHeightSeparateExp;
import com.ss.android.ugc.aweme.aggregation.story.util.ShowToastWhenDiggInteractionStorySetting;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueCountConfig;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueCountMax;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper;
import com.ss.android.ugc.aweme.audio_metrics_impl.FeedAudioMetricsDouyinHelper;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpThreadOpt;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponAtomicTaskDialogExperiment;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntryMoveGuideExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.cathy.CathyOptV1;
import com.ss.android.ugc.aweme.commercialize.ISearchRankService;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.CommerceClientCtrModelAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.FeedDolphinIntervalAvoidAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.FeedFetchBlockBenchmarkAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mAwemeMap$2$1;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mCacheAwemeJsonMap$2$1;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mFeedBaseRankModelMap$2$1;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mRecordJsonMap$2$1;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaRerankAbLite;
import com.ss.android.ugc.aweme.commercialize.rank.FeedAdVideoStrategyConfig;
import com.ss.android.ugc.aweme.commercialize.rank.FeedPitayaReRankRunPeriodSettings;
import com.ss.android.ugc.aweme.commercialize.rank.SimilarAdQueryInfoSetting;
import com.ss.android.ugc.aweme.commercialize.service.CommerceFeedRankDelegateWrapper;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.preload.clientmodel.FeedAdCTRModelApplyRerankAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.clientmodel.FeedAdCTRModelPreloadStrategy;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTextureAvailableSourceIdFix;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreRenderOpt;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdUnionExp;
import com.ss.android.ugc.aweme.exp.RevenueVipVideoWeakenTagExp;
import com.ss.android.ugc.aweme.experiment.DoubleColorDrawDelayOpt;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.experiment.FeedSmartVolumeV2Exp;
import com.ss.android.ugc.aweme.experiment.FeedTryPlayTimingOpt;
import com.ss.android.ugc.aweme.experiment.FixDifTabsLeftSlidingAreaAllExpr;
import com.ss.android.ugc.aweme.experiment.GcTypeBoostOpenAb;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LegoTaskAddOptExperiment;
import com.ss.android.ugc.aweme.experiment.LiveDecouplingRoomBlackList;
import com.ss.android.ugc.aweme.experiment.ManualSelectedResolutionAwemeWhiteListSettings;
import com.ss.android.ugc.aweme.experiment.ManualSelectedResolutionLandscapePageSettings;
import com.ss.android.ugc.aweme.experiment.ManualSelectedResolutionVerticalPageSettings;
import com.ss.android.ugc.aweme.experiment.OfflineReverseExp;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.experiment.SimReporterOldReporterOpt;
import com.ss.android.ugc.aweme.experiment.XiaoyiRecommendDonationConfig;
import com.ss.android.ugc.aweme.expr.FeedTabGuideExperImpl;
import com.ss.android.ugc.aweme.face2face.shake.ShakeNoGuardBlacklistSettings;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartByteBenchService;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorDetailHunterPreloadEnable;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor.OfflineModeBlockMonitor;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor.OfflineModeLoadMoreMonitor;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedUserInfoAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedFlowCancelExp;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnStyleExperiment;
import com.ss.android.ugc.aweme.feed.experiment.AdFeedGaussianBlurExperiment;
import com.ss.android.ugc.aweme.feed.experiment.CheckExitAppFeedReplaceConfig;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptConfig;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.experiment.DolphinFeatureSetting;
import com.ss.android.ugc.aweme.feed.experiment.FeedOnBackPressedContentOpt;
import com.ss.android.ugc.aweme.feed.experiment.FeedRefreshNoRequestExp;
import com.ss.android.ugc.aweme.feed.experiment.FollowLiveBubbleInsertUnbindExp;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeParamsExp;
import com.ss.android.ugc.aweme.feed.experiment.RecommendFeedTimeoutExpConfig;
import com.ss.android.ugc.aweme.feed.experiment.SkipFeedCacheDowngradeConfig;
import com.ss.android.ugc.aweme.feed.experiment.VideoPlaySafeCheckCache;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment;
import com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeGeneralSearchExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.preload.LyricPreloadManager;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedLiveReserveNoTimePresenter;
import com.ss.android.ugc.aweme.feed.recall.FeedRecallControl;
import com.ss.android.ugc.aweme.feed.settings.FollowSkylightAvatarSizeOptExp;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideBackHotSettings;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.feed.settings.TabLandItemConfig;
import com.ss.android.ugc.aweme.feed.settings.TabLandSettingConfig;
import com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.SkyLightLiveAnimHelper;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.setting.EduAwemeSetting;
import com.ss.android.ugc.aweme.feedliveshare.setting.FsFloatWindowExp;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedRefreshByCacheSetting;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedRefreshByCacheV3Setting;
import com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.experiment.C2RecommendEntryAnimationExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeDataVerifyRecommendSortListExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabBarConfigSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabNetOptAB;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabOptAB;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.pizza.HomeBubbleStrategyEnable;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightEnterShow;
import com.ss.android.ugc.aweme.im.abtest.ABIMByteAudioDurationOpt;
import com.ss.android.ugc.aweme.im.abtest.IMNetworkDowngradeSetting;
import com.ss.android.ugc.aweme.im.abtest.IMPicUploadPreHeatExp;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlSetting;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanExp;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMLynxParamsOpt;
import com.ss.android.ugc.aweme.im.bullet.abmock.ParamItem;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.CellMsgTypeBlackeListNormal;
import com.ss.android.ugc.aweme.im.sdk.abtest.CellMsgTypeBlackeListPrecise;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatTextColorSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommentShareSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoCycleCleanSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitRebuildSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.streak.settings.StreakIconSetting;
import com.ss.android.ugc.aweme.im.streak.settings.StreakTextColorSetting;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ktv.KtvEffectDownloadConfig;
import com.ss.android.ugc.aweme.ktv.KtvEffectDownloadSettings;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.watcher.CpuWatcherAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.GcWatcherTaskAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.MemoryWatcherAB;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ShowProfileGuideAb;
import com.ss.android.ugc.aweme.listen.v2.api.ListenAwemePlayRecordApi;
import com.ss.android.ugc.aweme.listen.v2.api.ListenAwemeSkylightApi;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreloadNextVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenStrategyPreloadVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenUseDPlayerExperiments;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.permission.guide.BlackListSetting;
import com.ss.android.ugc.aweme.miniapp_api.experiment.MiniAppFeedAnchorOptimizeABOnlyDoubleLine;
import com.ss.android.ugc.aweme.ml.ab.AITrainExperiment;
import com.ss.android.ugc.aweme.ml.ab.OHROptimizationConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartOHROptExperiment;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService;
import com.ss.android.ugc.aweme.ml.api.SmartTrainService;
import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService;
import com.ss.android.ugc.aweme.ml.bytebench.SmartByteBenchServiceImpl;
import com.ss.android.ugc.aweme.ml.impl.feature_report.SmartFeatureReportExperiment;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.HonorRiskDetectServiceImpl;
import com.ss.android.ugc.aweme.ml.train.SmartCommentPreloadTrainServiceImpl;
import com.ss.android.ugc.aweme.ml.train.SmartProfilePreloadTrainServiceImpl;
import com.ss.android.ugc.aweme.ml.train.SmartTrainServiceImpl;
import com.ss.android.ugc.aweme.ml.train.SmartVirtualPreloadTrainServiceImpl;
import com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.JXBrandExposeFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardClickGuideEnable;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertSourceConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoBannerMultiEnable;
import com.ss.android.ugc.aweme.music.core.download.MusicPreloaderService;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.music.core.player.MusicPlayerManager;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.network.GetResponseHeaderInterceptor;
import com.ss.android.ugc.aweme.network.RelatedApi;
import com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiUseCache;
import com.ss.android.ugc.aweme.o.experiment.C2FeedPhotosPreloadOpt;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerResumeCheckExp;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentPreviewAutoOpenPageOptAB;
import com.ss.android.ugc.aweme.pile.clientcount.ClientOcrPileAB;
import com.ss.android.ugc.aweme.player.TFEDelayCalculator;
import com.ss.android.ugc.aweme.player.ab.PlayerDelaySettingResponse;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.aweme.player.ab.PlayerLibLoadOpt;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.ab.abs.SuperResolutionStrategyExperimentV2;
import com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent;
import com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesPaymentLogoStyleExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingGlobalExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabRevisitInsertExperiment;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushApi;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginSolariaManager;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.power.ab.BlockReliefAiAB;
import com.ss.android.ugc.aweme.power.ab.BlockReliefShakeAB;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.performance.BrightnessEnhanceAB;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoInnerFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.feed.AsyncRequestSimilarAdParams;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchSynthesisBlockOpenAppSettings;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.GroupBuySearchBoxWordRenderPriorityExp;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagAnimMemoryLeakExp;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.ServerPortraitCollections;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ab.LabelConfig;
import com.ss.android.ugc.aweme.setting.ab.SearchSuggestWordsSwitchSetting;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterSynchronousExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModel;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceConfiguration;
import com.ss.android.ugc.aweme.smartslice.SmartSliceModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeCacheRefreshController;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.EditPageBackBubbleLogicUnified;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp;
import com.ss.android.ugc.aweme.video.experiment.PlayerExtAppLogExp;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import com.ss.android.ugc.aweme.video.simcommon.SimRadarTransmitter;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp2;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp3;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExp4;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.filter.DimensionBitrateFilterAdditionalConfigExpKt;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService;
import com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.TCSimPlayerHelper;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderConfig;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderConfigV2;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderExperiment;
import com.ss.android.ugc.aweme.video.simplayer.legacy.SmartPredictPrerenderExperimentV2;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInChannel;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInRelatedVideo;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService;
import com.ss.bytenn.API;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AFLambdaS338S0000000_40 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(931);
    public final int $t;

    public static AFLambdaS338S0000000_40 get$arr$(int i) {
        AFLambdaS338S0000000_40 aFLambdaS338S0000000_40 = (AFLambdaS338S0000000_40) arr$.get(i);
        if (aFLambdaS338S0000000_40 != null) {
            return aFLambdaS338S0000000_40;
        }
        arr$.compareAndSet(i, null, new AFLambdaS338S0000000_40(i));
        return (AFLambdaS338S0000000_40) arr$.get(i);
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
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this);
            case 512:
                return invoke$512(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this);
            case 515:
                return invoke$515(this);
            case 516:
                return invoke$516(this);
            case 517:
                return invoke$517(this);
            case 518:
                return invoke$518(this);
            case 519:
                return invoke$519(this);
            case 520:
                return invoke$520(this);
            case 521:
                return invoke$521(this);
            case 522:
                return invoke$522(this);
            case 523:
                return invoke$523(this);
            case 524:
                return invoke$524(this);
            case 525:
                return invoke$525(this);
            case 526:
                return invoke$526(this);
            case 527:
                return invoke$527(this);
            case 528:
                return invoke$528(this);
            case 529:
                return invoke$529(this);
            case 530:
                return invoke$530(this);
            case 531:
                return invoke$531(this);
            case 532:
                return invoke$532(this);
            case 533:
                return invoke$533(this);
            case 534:
                return invoke$534(this);
            case 535:
                return invoke$535(this);
            case 536:
                return invoke$536(this);
            case 537:
                return invoke$537(this);
            case 538:
                return invoke$538(this);
            case 539:
                return invoke$539(this);
            case 540:
                return invoke$540(this);
            case 541:
                return invoke$541(this);
            case 542:
                return invoke$542(this);
            case 543:
                return invoke$543(this);
            case 544:
                return invoke$544(this);
            case 545:
                return invoke$545(this);
            case 546:
                return invoke$546(this);
            case 547:
                return invoke$547(this);
            case 548:
                return invoke$548(this);
            case 549:
                return invoke$549(this);
            case 550:
                return invoke$550(this);
            case 551:
                return invoke$551(this);
            case 552:
                return invoke$552(this);
            case 553:
                return invoke$553(this);
            case 554:
                return invoke$554(this);
            case 555:
                return invoke$555(this);
            case 556:
                return invoke$556(this);
            case 557:
                return invoke$557(this);
            case 558:
                return invoke$558(this);
            case 559:
                return invoke$559(this);
            case 560:
                return invoke$560(this);
            case 561:
                return invoke$561(this);
            case 562:
                return invoke$562(this);
            case 563:
                return invoke$563(this);
            case 564:
                return invoke$564(this);
            case 565:
                return invoke$565(this);
            case 566:
                return invoke$566(this);
            case 567:
                return invoke$567(this);
            case 568:
                return invoke$568(this);
            case 569:
                return invoke$569(this);
            case 570:
                return invoke$570(this);
            case 571:
                return invoke$571(this);
            case 572:
                return invoke$572(this);
            case 573:
                return invoke$573(this);
            case 574:
                return invoke$574(this);
            case 575:
                return invoke$575(this);
            case 576:
                return invoke$576(this);
            case 577:
                return invoke$577(this);
            case 578:
                return invoke$578(this);
            case 579:
                return invoke$579(this);
            case 580:
                return invoke$580(this);
            case 581:
                return invoke$581(this);
            case 582:
                return invoke$582(this);
            case 583:
                return invoke$583(this);
            case 584:
                return invoke$584(this);
            case 585:
                return invoke$585(this);
            case 586:
                return invoke$586(this);
            case 587:
                return invoke$587(this);
            case 588:
                return invoke$588(this);
            case 589:
                return invoke$589(this);
            case 590:
                return invoke$590(this);
            case 591:
                return invoke$591(this);
            case 592:
                return invoke$592(this);
            case 593:
                return invoke$593(this);
            case 594:
                return invoke$594(this);
            case 595:
                return invoke$595(this);
            case 596:
                return invoke$596(this);
            case 597:
                return invoke$597(this);
            case 598:
                return invoke$598(this);
            case 599:
                return invoke$599(this);
            case 600:
                return invoke$600(this);
            case 601:
                return invoke$601(this);
            case 602:
                return invoke$602(this);
            case 603:
                return invoke$603(this);
            case 604:
                return invoke$604(this);
            case 605:
                return invoke$605(this);
            case 606:
                return invoke$606(this);
            case 607:
                return invoke$607(this);
            case 608:
                return invoke$608(this);
            case 609:
                return invoke$609(this);
            case 610:
                return invoke$610(this);
            case 611:
                return invoke$611(this);
            case 612:
                return invoke$612(this);
            case 613:
                return invoke$613(this);
            case 614:
                return invoke$614(this);
            case 615:
                return invoke$615(this);
            case 616:
                return invoke$616(this);
            case 617:
                return invoke$617(this);
            case 618:
                return invoke$618(this);
            case 619:
                return invoke$619(this);
            case 620:
                return invoke$620(this);
            case 621:
                return invoke$621(this);
            case 622:
                return invoke$622(this);
            case 623:
                return invoke$623(this);
            case 624:
                return invoke$624(this);
            case 625:
                return invoke$625(this);
            case 626:
                return invoke$626(this);
            case 627:
                return invoke$627(this);
            case 628:
                return invoke$628(this);
            case 629:
                return invoke$629(this);
            case 630:
                return invoke$630(this);
            case 631:
                return invoke$631(this);
            case 632:
                return invoke$632(this);
            case 633:
                return invoke$633(this);
            case 634:
                return invoke$634(this);
            case 635:
                return invoke$635(this);
            case 636:
                return invoke$636(this);
            case 637:
                return invoke$637(this);
            case 638:
                return invoke$638(this);
            case 639:
                return invoke$639(this);
            case 640:
                return invoke$640(this);
            case 641:
                return invoke$641(this);
            case 642:
                return invoke$642(this);
            case 643:
                return invoke$643(this);
            case 644:
                return invoke$644(this);
            case 645:
                return invoke$645(this);
            case 646:
                return invoke$646(this);
            case 647:
                return invoke$647(this);
            case 648:
                return invoke$648(this);
            case 649:
                return invoke$649(this);
            case 650:
                return invoke$650(this);
            case 651:
                return invoke$651(this);
            case 652:
                return invoke$652(this);
            case 653:
                return invoke$653(this);
            case 654:
                return invoke$654(this);
            case 655:
                return invoke$655(this);
            case 656:
                return invoke$656(this);
            case 657:
                return invoke$657(this);
            case 658:
                return invoke$658(this);
            case 659:
                return invoke$659(this);
            case 660:
                return invoke$660(this);
            case 661:
                return invoke$661(this);
            case 662:
                return invoke$662(this);
            case 663:
                return invoke$663(this);
            case 664:
                return invoke$664(this);
            case 665:
                return invoke$665(this);
            case 666:
                return invoke$666(this);
            case 667:
                return invoke$667(this);
            case 668:
                return invoke$668(this);
            case 669:
                return invoke$669(this);
            case 670:
                return invoke$670(this);
            case 671:
                return invoke$671(this);
            case 672:
                return invoke$672(this);
            case 673:
                return invoke$673(this);
            case 674:
                return invoke$674(this);
            case 675:
                return invoke$675(this);
            case 676:
                return invoke$676(this);
            case 677:
                return invoke$677(this);
            case 678:
                return invoke$678(this);
            case 679:
                return invoke$679(this);
            case 680:
                return invoke$680(this);
            case 681:
                return invoke$681(this);
            case 682:
                return invoke$682(this);
            case 683:
                return invoke$683(this);
            case 684:
                return invoke$684(this);
            case 685:
                return invoke$685(this);
            case 686:
                return invoke$686(this);
            case 687:
                return invoke$687(this);
            case 688:
                return invoke$688(this);
            case 689:
                return invoke$689(this);
            case 690:
                return invoke$690(this);
            case 691:
                return invoke$691(this);
            case 692:
                return invoke$692(this);
            case 693:
                return invoke$693(this);
            case 694:
                return invoke$694(this);
            case 695:
                return invoke$695(this);
            case 696:
                return invoke$696(this);
            case 697:
                return invoke$697(this);
            case 698:
                return invoke$698(this);
            case 699:
                return invoke$699(this);
            case 700:
                return invoke$700(this);
            case 701:
                return invoke$701(this);
            case 702:
                return invoke$702(this);
            case 703:
                return invoke$703(this);
            case 704:
                return invoke$704(this);
            case 705:
                return invoke$705(this);
            case 706:
                return invoke$706(this);
            case 707:
                return invoke$707(this);
            case 708:
                return invoke$708(this);
            case 709:
                return invoke$709(this);
            case 710:
                return invoke$710(this);
            case 711:
                return invoke$711(this);
            case 712:
                return invoke$712(this);
            case 713:
                return invoke$713(this);
            case 714:
                return invoke$714(this);
            case 715:
                return invoke$715(this);
            case 716:
                return invoke$716(this);
            case 717:
                return invoke$717(this);
            case 718:
                return invoke$718(this);
            case 719:
                return invoke$719(this);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this);
            case 721:
                return invoke$721(this);
            case 722:
                return invoke$722(this);
            case 723:
                return invoke$723(this);
            case 724:
                return invoke$724(this);
            case 725:
                return invoke$725(this);
            case 726:
                return invoke$726(this);
            case 727:
                return invoke$727(this);
            case 728:
                return invoke$728(this);
            case 729:
                return invoke$729(this);
            case 730:
                return invoke$730(this);
            case 731:
                return invoke$731(this);
            case 732:
                return invoke$732(this);
            case 733:
                return invoke$733(this);
            case 734:
                return invoke$734(this);
            case 735:
                return invoke$735(this);
            case 736:
                return invoke$736(this);
            case 737:
                return invoke$737(this);
            case 738:
                return invoke$738(this);
            case 739:
                return invoke$739(this);
            case 740:
                return invoke$740(this);
            case 741:
                return invoke$741(this);
            case 742:
                return invoke$742(this);
            case 743:
                return invoke$743(this);
            case 744:
                return invoke$744(this);
            case 745:
                return invoke$745(this);
            case 746:
                return invoke$746(this);
            case 747:
                return invoke$747(this);
            case 748:
                return invoke$748(this);
            case 749:
                return invoke$749(this);
            case 750:
                return invoke$750(this);
            case 751:
                return invoke$751(this);
            case 752:
                return invoke$752(this);
            case 753:
                return invoke$753(this);
            case 754:
                return invoke$754(this);
            case 755:
                return invoke$755(this);
            case 756:
                return invoke$756(this);
            case 757:
                return invoke$757(this);
            case 758:
                return invoke$758(this);
            case 759:
                return invoke$759(this);
            case 760:
                return invoke$760(this);
            case 761:
                return invoke$761(this);
            case 762:
                return invoke$762(this);
            case 763:
                return invoke$763(this);
            case 764:
                return invoke$764(this);
            case 765:
                return invoke$765(this);
            case 766:
                return invoke$766(this);
            case 767:
                return invoke$767(this);
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                return invoke$768(this);
            case 769:
                return invoke$769(this);
            case 770:
                return invoke$770(this);
            case 771:
                return invoke$771(this);
            case 772:
                return invoke$772(this);
            case 773:
                return invoke$773(this);
            case 774:
                return invoke$774(this);
            case 775:
                return invoke$775(this);
            case 776:
                return invoke$776(this);
            case 777:
                return invoke$777(this);
            case 778:
                return invoke$778(this);
            case 779:
                return invoke$779(this);
            case 780:
                return invoke$780(this);
            case 781:
                return invoke$781(this);
            case 782:
                return invoke$782(this);
            case 783:
                return invoke$783(this);
            case 784:
                return invoke$784(this);
            case 785:
                return invoke$785(this);
            case 786:
                return invoke$786(this);
            case 787:
                return invoke$787(this);
            case 788:
                return invoke$788(this);
            case 789:
                return invoke$789(this);
            case 790:
                return invoke$790(this);
            case 791:
                return invoke$791(this);
            case 792:
                return invoke$792(this);
            case 793:
                return invoke$793(this);
            case 794:
                return invoke$794(this);
            case 795:
                return invoke$795(this);
            case 796:
                return invoke$796(this);
            case 797:
                return invoke$797(this);
            case 798:
                return invoke$798(this);
            case 799:
                return invoke$799(this);
            case 800:
                return invoke$800(this);
            case 801:
                return invoke$801(this);
            case 802:
                return invoke$802(this);
            case 803:
                return invoke$803(this);
            case 804:
                return invoke$804(this);
            case 805:
                return invoke$805(this);
            case 806:
                return invoke$806(this);
            case 807:
                return invoke$807(this);
            case 808:
                return invoke$808(this);
            case 809:
                return invoke$809(this);
            case 810:
                return invoke$810(this);
            case 811:
                return invoke$811(this);
            case 812:
                return invoke$812(this);
            case 813:
                return invoke$813(this);
            case 814:
                return invoke$814(this);
            case 815:
                return invoke$815(this);
            case 816:
                return invoke$816(this);
            case 817:
                return invoke$817(this);
            case 818:
                return invoke$818(this);
            case 819:
                return invoke$819(this);
            case 820:
                return invoke$820(this);
            case 821:
                return invoke$821(this);
            case 822:
                return invoke$822(this);
            case 823:
                return invoke$823(this);
            case 824:
                return invoke$824(this);
            case 825:
                return invoke$825(this);
            case 826:
                return invoke$826(this);
            case 827:
                return invoke$827(this);
            case 828:
                return invoke$828(this);
            case 829:
                return invoke$829(this);
            case 830:
                return invoke$830(this);
            case 831:
                return invoke$831(this);
            case 832:
                return invoke$832(this);
            case 833:
                return invoke$833(this);
            case 834:
                return invoke$834(this);
            case 835:
                return invoke$835(this);
            case 836:
                return invoke$836(this);
            case 837:
                return invoke$837(this);
            case 838:
                return invoke$838(this);
            case 839:
                return invoke$839(this);
            case 840:
                return invoke$840(this);
            case 841:
                return invoke$841(this);
            case 842:
                return invoke$842(this);
            case 843:
                return invoke$843(this);
            case 844:
                return invoke$844(this);
            case 845:
                return invoke$845(this);
            case 846:
                return invoke$846(this);
            case 847:
                return invoke$847(this);
            case 848:
                return invoke$848(this);
            case 849:
                return invoke$849(this);
            case 850:
                return invoke$850(this);
            case 851:
                return invoke$851(this);
            case 852:
                return invoke$852(this);
            case 853:
                return invoke$853(this);
            case 854:
                return invoke$854(this);
            case 855:
                return invoke$855(this);
            case 856:
                return invoke$856(this);
            case 857:
                return invoke$857(this);
            case 858:
                return invoke$858(this);
            case 859:
                return invoke$859(this);
            case 860:
                return invoke$860(this);
            case 861:
                return invoke$861(this);
            case 862:
                return invoke$862(this);
            case 863:
                return invoke$863(this);
            case 864:
                return invoke$864(this);
            case 865:
                return invoke$865(this);
            case 866:
                return invoke$866(this);
            case 867:
                return invoke$867(this);
            case 868:
                return invoke$868(this);
            case 869:
                return invoke$869(this);
            case 870:
                return invoke$870(this);
            case 871:
                return invoke$871(this);
            case 872:
                return invoke$872(this);
            case 873:
                return invoke$873(this);
            case 874:
                return invoke$874(this);
            case 875:
                return invoke$875(this);
            case 876:
                return invoke$876(this);
            case 877:
                return invoke$877(this);
            case 878:
                return invoke$878(this);
            case 879:
                return invoke$879(this);
            case 880:
                return invoke$880(this);
            case 881:
                return invoke$881(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE /* 882 */:
                return invoke$882(this);
            case 883:
                return invoke$883(this);
            case 884:
                return invoke$884(this);
            case 885:
                return invoke$885(this);
            case 886:
                return invoke$886(this);
            case 887:
                return invoke$887(this);
            case 888:
                return invoke$888(this);
            case 889:
                return invoke$889(this);
            case 890:
                return invoke$890(this);
            case 891:
                return invoke$891(this);
            case 892:
                return invoke$892(this);
            case 893:
                return invoke$893(this);
            case 894:
                return invoke$894(this);
            case 895:
                return invoke$895(this);
            case 896:
                return invoke$896(this);
            case 897:
                return invoke$897(this);
            case 898:
                return invoke$898(this);
            case 899:
                return invoke$899(this);
            case 900:
                return invoke$900(this);
            case 901:
                return invoke$901(this);
            case 902:
                return invoke$902(this);
            case 903:
                return invoke$903(this);
            case 904:
                return invoke$904(this);
            case 905:
                return invoke$905(this);
            case 906:
                return invoke$906(this);
            case 907:
                return invoke$907(this);
            case 908:
                return invoke$908(this);
            case 909:
                return invoke$909(this);
            case 910:
                return invoke$910(this);
            case 911:
                return invoke$911(this);
            case 912:
                return invoke$912(this);
            case 913:
                return invoke$913(this);
            case 914:
                return invoke$914(this);
            case 915:
                return invoke$915(this);
            case 916:
                return invoke$916(this);
            case 917:
                return invoke$917(this);
            case 918:
                return invoke$918(this);
            case 919:
                return invoke$919(this);
            case 920:
                return invoke$920(this);
            case 921:
                return invoke$921(this);
            case 922:
                return invoke$922(this);
            case 923:
                return invoke$923(this);
            case 924:
                return invoke$924(this);
            case 925:
                return invoke$925(this);
            case 926:
                return invoke$926(this);
            case 927:
                return invoke$927(this);
            case 928:
                return invoke$928(this);
            case 929:
                return invoke$929(this);
            case 930:
                return invoke$930(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "hide guide";
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "new day, reset show times";
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "landing success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "not user scroll";
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "stop scroll check";
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "stop timer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new Runnable() { // from class: X.13uN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ListenAwemeAlarm.LJIIIIZZ.postValue(Boolean.FALSE);
                ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
                ListenAwemeAlarm.LJIIIZ(true);
                Iterator<InterfaceC20201713uO> it = ListenAwemeAlarm.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(ListenAwemeAlarm.LJII);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "network condition interrupt, return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "ability invoke";
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "list refreshed, reset flags";
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "history position, skip";
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "next illegal, skip";
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "!!! onSessionRelease main looper thread";
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "createSession from (working pool)";
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "createSession from (extend thread)";
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "PRE_CREATE handleMessage return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "PRE_RENDER handleMessage return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "postPreCreate";
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "play return : surface == null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "preCreate try execute";
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "preRender try execute";
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "PRE_CREATE handleMessage return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "PRE_RENDER handleMessage return";
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "postPreCreate";
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "preCreate try execute";
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "preRender try execute";
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "same reuse";
    }

    public static /* bridge */ /* synthetic */ Object invoke$907(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver, return due to update frequency control";
    }

    public static /* bridge */ /* synthetic */ Object invoke$908(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver, return due to show frequency control";
    }

    public static /* bridge */ /* synthetic */ Object invoke$909(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver, return due to load frequency control";
    }

    public static /* bridge */ /* synthetic */ Object invoke$910(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver receive";
    }

    public static /* bridge */ /* synthetic */ Object invoke$911(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver start bind";
    }

    public static /* bridge */ /* synthetic */ Object invoke$912(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver onBindingDied";
    }

    public static /* bridge */ /* synthetic */ Object invoke$913(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver onNullBinding";
    }

    public static /* bridge */ /* synthetic */ Object invoke$914(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver onServiceConnected";
    }

    public static /* bridge */ /* synthetic */ Object invoke$915(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "CardLifecycleReceiver onServiceDisconnected";
    }

    public static /* bridge */ /* synthetic */ Object invoke$917(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return "onTriggerDonation has update";
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS338S0000000_40(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new LruCache(50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("ad_detail_feed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("status_bar_height_abnormal", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("FEED_LIVE_RESERVE_BOTTOM_MODULE_KEVAKEY");
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("FEED_LIVE_RESERVE_BOTTOM_MODULE_KEVAKEY");
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C13DW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String str = AwemeAdPitayaRefactorService.LJIIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new RecentFeedRecorderService$mFeedBaseRankModelMap$2$1(RecentFeedRecorderService.LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        RecentFeedRecorderService.LJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AwemeActionDataRecorder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new Object() { // from class: X.143w
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C13J7.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C21544219Cz(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20264814Ax();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C21544219Cz(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C1CIH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("offline_mode_exp");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("xiaoyi_familiar_donation");
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gold_house_v2_keva", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new OfflineModeCacheVideoManager.CacheLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("xiaoyi_recommend_donation");
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("chapter_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicBoolean(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicBoolean(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicBoolean(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C840650Wrc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C840650Wrc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("tab_land_guide_bubble");
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("tab_land_guide_bubble");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicReference();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new LyricPreloadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("chapter_repo", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new FeedLiveReserveNoTimePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C14H3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicReference();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AnonymousClass1424() { // from class: X.141x
            @Override // X.AnonymousClass1424
            public final void LIZ(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                CrashlyticsWrapper.log(6, "FollowSkyLightLiveBiz", t2.getMessage());
            }

            @Override // X.AnonymousClass1424
            public final C202413141w onSuccess(List data) {
                long id;
                C141Y c141y;
                C939740aS9 c939740aS9;
                Room roomLIZJ;
                Intrinsics.checkNotNullParameter(data, "data");
                C202413141w c202413141w = new C202413141w();
                if (Boolean.valueOf(!data.isEmpty()).booleanValue() && (c141y = (C141Y) CollectionsKt___CollectionsKt.first(data)) != null && (c939740aS9 = c141y.LIZIZ) != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                    id = roomLIZJ.getId();
                } else {
                    id = 0;
                }
                c202413141w.LIZIZ = id;
                return c202413141w;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new SnapShotGestureController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("visual_speech");
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C1758320vkR(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AnonymousClass1496() { // from class: X.147V
            @Override // X.AnonymousClass1496
            public final void LJ() {
            }

            @Override // X.AnonymousClass1496
            public final boolean LIZIZ() {
                if (FeedVoipShareServiceImpl.LIZIZ != null) {
                    return true;
                }
                return false;
            }

            @Override // X.AnonymousClass1496
            public final boolean LIZJ() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                return AnonymousClass1477.A;
            }

            @Override // X.AnonymousClass1496
            public final List<Aweme> LIZ() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
                if (interfaceC202542146v != null) {
                    return interfaceC202542146v.getItems();
                }
                return null;
            }

            @Override // X.AnonymousClass1496
            public final boolean LJI() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                if (bizMsgSynchronizer == null || !(bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                    return false;
                }
                return true;
            }

            @Override // X.AnonymousClass1496
            public final String getRoomId() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    return anonymousClass1478.getRoomId();
                }
                return null;
            }

            @Override // X.AnonymousClass1496
            public final Bundle LJFF() {
                Bundle bundle = new Bundle();
                bundle.putBoolean("support_float_window", FsFloatWindowExp.LIZIZ());
                bundle.putBoolean("play_control_enable", FsFloatWindowExp.LIZ());
                return bundle;
            }

            @Override // X.AnonymousClass1496
            public final Integer getFunctionType() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    return Integer.valueOf(anonymousClass1478.LJII());
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C1226810hvA.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("feed_share_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("follow_feed_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("follow_feed_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C14CX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new LruCache(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new LruCache(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new CoverRequestPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.14Hm
            public long a = -1;

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                if (this.a > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    HomepageBottomSkinManager.LIZ.getClass();
                    if (jCurrentTimeMillis > ((Number) HomepageBottomSkinManager.LIZIZ.getValue()).intValue()) {
                        HomepageBottomSkinManager.LJIIL(true);
                    }
                }
                this.a = -1L;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("last_browse_time_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterfaceC20292814Lr() { // from class: X.14Lq
            @Override // X.InterfaceC20292814Lr
            public final Observable<BaseResponse> LIZ(FeedDislikeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                HangoutFeedApi.RealApi realApi = HangoutFeedApi.LIZ;
                return RxExtKt.LIZ(HangoutFeedApi.LIZ.dislikeItem(param.LIZLLL));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("profile_listen_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new AtomicReference();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new SpringInterpolator(15.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("live_recommend_donation");
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return HomePageRouteServiceImpl.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return String.valueOf(C1271920j5v.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("hangout_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return String.valueOf(C1271920j5v.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new HonorRiskDetectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterfaceC19936012sd() { // from class: X.12vS
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(event, "prf_power_session_report") && c19948512ue != null) {
                    C19948512ue c19948512ue2 = new C19948512ue();
                    Iterator it = ((HashSet) c19948512ue.LIZ()).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (MLPowerSessionInfoUtils.LIZIZ.contains(str)) {
                            float fLJ = c19948512ue.LJ(str);
                            if (fLJ > 0.0f) {
                                C199926134f.LJIIJ(str, fLJ);
                                c19948512ue2.LJIIJJI(Float.valueOf(fLJ), str);
                            } else {
                                float fLIZ = C199926134f.LIZ(str, -2.0f);
                                if (fLIZ > 0.0f) {
                                    C199926134f.LJIIJ(str, -2.0f);
                                    c19948512ue2.LJIIJJI(Float.valueOf(fLIZ), str);
                                }
                            }
                        } else if (MLPowerSessionInfoUtils.LIZ.contains(str)) {
                            c19948512ue2.LJIIJJI(Float.valueOf(c19948512ue.LJ(str)), str);
                        }
                    }
                    MLPowerSessionInfoUtils.LIZLLL = c19948512ue2;
                    MLCommonService.Companion.getClass();
                    C03W1.LIZ.onNotifyCommonEvent("store_power_session_info_down", c19948512ue2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new TTMusicFileLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return RegionHelper.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C13U1.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("repo_for_network");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ClassroomHostAccount();
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ClassroomHostPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.13jE
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "AuthInfoRequester";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C535900KtF.LJ("AuthInfoManager", "onUserLogin clearAuthInfo");
                Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
                C19926712r8.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C535900KtF.LJ("AuthInfoManager", "onUserLogout clearAuthInfo");
                Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
                C19926712r8.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C535900KtF.LJ("AuthInfoManager", "onUserSwitched clearAuthInfo");
                Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
                C19926712r8.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("openplatform_action_manager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterfaceC20170413pL() { // from class: X.13pG
            @Override // X.InterfaceC20170413pL
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC20170413pL
            public final void debug() {
            }

            @Override // X.InterfaceC20170413pL
            public final InterfaceC2371191HlC LIZ() {
                return new InterfaceC2371191HlC() { // from class: X.13pJ
                    @Override // X.InterfaceC2371191HlC
                    public final long LIZ() {
                        return 30L;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final int LIZJ() {
                        return 1;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final long LIZLLL() {
                        return 30L;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final long LJ() {
                        return 50L;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final long LJFF() {
                        return 50L;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final long LJI() {
                        return 100L;
                    }

                    @Override // X.InterfaceC2371191HlC
                    public final long LJII() {
                        return 1000L;
                    }
                };
            }

            @Override // X.InterfaceC20170413pL
            public final InterfaceC20169513pC LIZJ() {
                return new InterfaceC20169513pC() { // from class: X.13pB
                    @Override // X.InterfaceC20169513pC
                    public final C969470bE6 getFeature(String featureKey) {
                        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
                        return new C969470bE6(featureKey, "", false);
                    }
                };
            }

            @Override // X.InterfaceC20170413pL
            public final InterfaceC20170313pK LIZLLL() {
                return new InterfaceC20170313pK() { // from class: X.13pH
                    @Override // X.InterfaceC20170313pK
                    public final C969560bEF LIZ(String key, String infoKey) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(infoKey, "infoKey");
                        return new C969560bEF(key, null, "0");
                    }
                };
            }

            @Override // X.InterfaceC20170413pL
            public final InterfaceC20170513pM getLogger() {
                return new InterfaceC20170513pM() { // from class: X.13pI
                    @Override // X.InterfaceC20170513pM
                    public final void d(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC20170513pM
                    public final void e(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterfaceC20172013pb() { // from class: X.13pO
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0149 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0145 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x014c  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0163  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0191  */
            @Override // X.InterfaceC20172013pb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C20170913pQ LIZ(java.lang.String r16) {
                /*
                    Method dump skipped, instructions count: 624
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20170713pO.LIZ(java.lang.String):X.13pQ");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NunkiFeatureCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new JsonObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NunkiScheduleEngine();
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new IStrategyCenterEvent() { // from class: com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEventKt$empty$2$1
            @Override // com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent
            public final void onDaspStrategy(int i, Object obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent
            public void onEvent(String str, int i, int i2, String str2) {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new SimAudioFocusManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterfaceC20162813o7() { // from class: X.19Ye
            @Override // X.InterfaceC20162813o7
            public final void init() {
                Map<String, String> map = C2033307r6.LIZ;
                map.put("CategoryFeedAnchorN", "CategoryFeedAnchorN");
                map.put("GoodsFeedsAnchorN", "GoodsFeedsAnchorN");
                map.put("MediumFeedsAnchorInfoN", "MediumFeedsAnchorInfoN");
                map.put("MiniappFeedsAnchorInfoN", "MiniappFeedsAnchorInfoN");
                map.put("MinigameFeedsAnchorInfoN", "MinigameFeedsAnchorInfoN");
                map.put("MovieTagFeedsAnchorN", "MovieTagFeedsAnchorN");
                map.put("MusicPlaylistFeedsAnchorInfoN", "MusicPlaylistFeedsAnchorInfoN");
                map.put("setting_response_delay", "setting_response_delay");
                map.put("OpenPlatformFeedsAnchorN", "OpenPlatformFeedsAnchorN");
                map.put("PoiFeedAnchorN", "PoiFeedAnchorN");
                map.put("nunki_push_guide_show", "nunki_push_guide_show");
                map.put("SchoolDailyFeedsAnchorN", "SchoolDailyFeedsAnchorN");
                map.put("ShopFeedsAnchorN", "ShopFeedsAnchorN");
                map.put("StickerFeedsAnchorN", "StickerFeedsAnchorN");
                map.put("UGFeedsAnchorInfoN", "UGFeedsAnchorInfoN");
                map.put("XiguaFeedAnchorN", "XiguaFeedAnchorN");
                map.put("mira_plugin_service_init", "nunki_group_async_v7");
                map.put("close_friends_component", "nunki_delay_component_group");
                map.put("broadcast_component", "nunki_delay_component_group");
                map.put("push_component", "nunki_delay_component_group");
                map.put("publish_component", "nunki_delay_component_group");
                map.put("follow_relation_component", "nunki_delay_component_group");
                map.put("profile_component", "nunki_delay_component_group");
                map.put("upload_contact_component", "nunki_delay_component_group");
                map.put("familiar_component", "nunki_delay_component_group");
                map.put("relation_component", "nunki_delay_component_group");
                map.put("share_component", "nunki_delay_component_group");
                map.put("MixedVideoFeedsAnchorInfo", "nunki_group_anchor");
                map.put("StickerFeedsAnchor", "nunki_group_anchor");
                map.put("ImageTemplateFeedAnchor", "nunki_group_anchor");
                map.put("UGFeedsAnchorInfo", "nunki_group_anchor");
                map.put("GameFeedsAnchorInfo", "nunki_group_anchor");
                map.put("MediumFeedsAnchorInfo", "nunki_group_anchor");
                map.put("MiniappFeedsAnchorInfo", "nunki_group_anchor");
                map.put("ArticleFeedsAnchorInfo", "nunki_group_anchor");
                map.put("PoiFeedsNewAnchor", "nunki_group_anchor");
                map.put("OpenPlatformFeedsAnchor", "nunki_group_anchor");
                map.put("MovieTagFeedsAnchor", "nunki_group_anchor");
                map.put("ARFeedsAnchor", "nunki_group_anchor");
                map.put("BrandWikiAnchorInfo", "nunki_group_anchor");
                map.put("OtherAnchor", "nunki_group_anchor");
                map.put("PoiAwemeAddPoiTipAnchor", "nunki_group_anchor");
                map.put("MeteorModeAnchor", "nunki_group_anchor");
                map.put("VenusFeedsAnchorInfo", "nunki_group_anchor");
                map.put("FeedPaidLiveAnchor", "nunki_group_anchor");
                map.put("SchoolDailyFeedsAnchor", "nunki_group_anchor");
                map.put("XiguaFeedAnchor", "nunki_group_anchor");
                map.put("MusicPlaylistFeedsAnchorInfo", "nunki_group_anchor");
                map.put("FilmFeedAnchor", "nunki_group_anchor");
                map.put("switch_city", "nunki_group_biz_delay_v8");
                map.put("MixedVideoFeedsAnchorInfoN", "nunki_group_anchorN");
                map.put("ImageTemplateFeedAnchorN", "nunki_group_anchorN");
                map.put("GameFeedsAnchorInfoN", "nunki_group_anchorN");
                map.put("ArticleFeedsAnchorInfoN", "nunki_group_anchorN");
                map.put("ARFeedsAnchorN", "nunki_group_anchorN");
                map.put("BrandWikiAnchorInfoN", "nunki_group_anchorN");
                map.put("OtherAnchorN", "nunki_group_anchorN");
                map.put("PoiAwemeAddPoiTipAnchorN", "nunki_group_anchorN");
                map.put("MeteorModeAnchorN", "nunki_group_anchorN");
                map.put("VenusFeedsAnchorInfoN", "nunki_group_anchorN");
                map.put("FeedPaidLiveAnchorN", "nunki_group_anchorN");
                map.put("FilmFeedAnchorN", "nunki_group_anchorN");
                map.put("godzilla_init", "nunki_group_biz_async_v5");
                map.put("tt_webview_init", "nunki_group_biz_async_v5");
                map.put("lynx_init", "nunki_group_biz_async_v5");
                map.put("main_toptab_mode_set", "nunki_group_biz_delay_v5");
                map.put("adapt_main_bottomtab", "nunki_group_biz_delay_v5");
                map.put("change_tabcolor_mode", "nunki_group_biz_delay_v5");
                map.put("userinfo_update", "nunki_group_biz_delay_v5");
                map.put("follow_guide_init", "nunki_group_biz_delay_v7");
                map.put("FeedPoiDouTagRootModule", "nunki_group_quick");
                map.put("FeedPoiCardGroupModule", "nunki_group_quick");
                map.put("FeedPoiDouTagRootModule", "nunki_group_quick");
                map.put("FeedAnchorRootModule", "nunki_group_quick");
                map.put("FeedPoiInfoRootModule", "nunki_group_quick");
                map.put("CommentBottomAnimationModule", "nunki_group_quick");
                map.put("FeedBottomShareCompleteModule", "nunki_group_quick");
                map.put("FeedBottomCollectCompleteModule", "nunki_group_quick");
                map.put("FeedBottomProgressModule", "nunki_group_quick");
                map.put("FeedBottomAntiAddictionModule", "nunki_group_quick");
                map.put("FeedBottomPoiTradeFoodsRecommendModule", "nunki_group_quick");
                map.put("FeedBottomChangBanMusicModule", "nunki_group_quick");
                map.put("FeedBottomPoiTradeGoodsAnchorReviewModule", "nunki_group_quick");
                map.put("FeedBottomNearbyCircleMessageModule", "nunki_group_quick");
                map.put("FeedTeensGuardianModule", "nunki_group_quick");
                map.put("FeedBottomStarAtlasModule", "nunki_group_quick");
                map.put("FeedBottomPoiAddModule", "nunki_group_quick");
                map.put("FeedBottomPoiCommentModule", "nunki_group_quick");
                map.put("FeedBottomEnterpriseRecommendModule", "nunki_group_quick");
                map.put("FeedBottomEnterpriseRecommendOnceModule", "nunki_group_quick");
                map.put("FeedBottomNearbyCommonModule", "nunki_group_quick");
                map.put("FeedBottomNearbySubpageModule", "nunki_group_quick");
                map.put("FeedBottomTaskMotivationModule", "nunki_group_quick");
                map.put("FeedBottomPoiSeedingFeedbackModule", "nunki_group_quick");
                map.put("FeedBottomXiguaIncomeModule", "nunki_group_quick");
                map.put("FeedBottomBoostModule", "nunki_group_quick");
                map.put("FeedBottomFollowAdSuccessModule", "nunki_group_quick");
                map.put("FeedBottomPoiFootprintModule", "nunki_group_quick");
                map.put("FeedBottomEcoEntranceModule", "nunki_group_quick");
                map.put("FeedBottomCreatorAcademyModule", "nunki_group_quick");
                map.put("FeedBottomVerticalContentCarModule", "nunki_group_quick");
                map.put("FeedBottomVerticalContentRoomModule", "nunki_group_quick");
                map.put("FeedBottomVerticalContentReadingModule", "nunki_group_quick");
                map.put("FeedBottomKnowledgeMessageModule", "nunki_group_quick");
                map.put("FeedBottomEditAwemeModule", "nunki_group_quick");
                map.put("FeedBottomVideoRecommendModule", "nunki_group_quick");
                map.put("FeedBottomVSBarModule", "nunki_group_quick");
                map.put("FeedBottomSearchBarModule", "nunki_group_quick");
                map.put("FeedBottomVisionSearchModule", "nunki_group_quick");
                map.put("FeedBottomRelevantLiveModule", "nunki_group_quick");
                map.put("VideoPlayletBottomModule", "nunki_group_quick");
                map.put("FeedBottomGrootModule", "nunki_group_quick");
                map.put("FeedBottomBusinessAreaModule", "nunki_group_quick");
                map.put("FeedBottomDouDiscountModule", "nunki_group_quick");
                map.put("FeedBottomArticleAnchorHighModule", "nunki_group_quick");
                map.put("FeedBottomXiGuaRelativeVideoModule", "nunki_group_quick");
                map.put("FeedBottomArticleAnchorModule", "nunki_group_quick");
                map.put("FeedNormalSearchBarModule", "nunki_group_quick");
                map.put("CommentBottomAnimationRootModule", "nunki_group_quick");
                map.put("FeedLeftBottomMixModule", "nunki_group_quick");
                map.put("FeedLeftBottomHotListV2Module", "nunki_group_quick");
                map.put("FeedLeftBottomArticleAnchorModule", "nunki_group_quick");
                map.put("FeedLeftBottomXiGuaRelativeVideoModule", "nunki_group_quick");
                map.put("FeedLeftNormalSearchBarModule", "nunki_group_quick");
                map.put("FeedLeftBottomArticleAnchorHighModule", "nunki_group_quick");
                map.put("FeedLeftBottomDislikeModule", "nunki_group_quick");
                map.put("FeedLeftBottomDislikeModuleOld", "nunki_group_quick");
                map.put("NearbyFollowGuideActionModule", "nunki_group_quick");
                map.put("NearbyDislikeAndFollowModule", "nunki_group_quick");
                map.put("FeedShareToDailyActionModule", "nunki_group_quick");
                map.put("FamiliarSwapUnFollowActionModule", "nunki_group_quick");
                map.put("FamiliarFollowGetRewardActionModule", "nunki_group_quick");
                map.put("MeteorBottomCommentInputActionModule", "nunki_group_quick");
                map.put("FollowFeedBottomCommentInputActionModule", "nunki_group_quick");
                map.put("FollowFeedFastCommentInputActionModule", "nunki_group_quick");
                map.put("RecommendFollowActionModule", "nunki_group_quick");
                map.put("FeedBottomGenericButtonActionModule", "nunki_group_quick");
                map.put("DuetShootGuideActionModule", "nunki_group_quick");
                map.put("SlidesFeedBottomActionModule", "nunki_group_quick");
                map.put("LightningBottomRecordGuideActionModule", "nunki_group_quick");
                map.put("FeedQuickRecordGuideModule", "nunki_group_quick");
                map.put("FeedVideoReplyQuickRecordGuideModule", "nunki_group_quick");
                map.put("FeedMusicCollectModule", "nunki_group_quick");
                map.put("landing_recomend_degrade", "nunki_group_async");
                map.put("common_ability_component_degrade", "nunki_group_async");
                map.put("profile_moment", "nunki_group_biz_delay_v6");
                map.put("feed_module_bind", "nunki_group_biz_delay_v6");
                map.put("seekbar_delegate_init", "nunki_group_biz_delay_v6");
                map.put("enable_adcoin_degrade", "nunki_group_delay_5000");
                map.put("enable_ug_festival", "nunki_group_delay_5000");
                map.put("enable_yellowpoint_mob_degrade", "nunki_group_delay_5000");
                map.put("enable_teen_dialog_degrade", "nunki_group_delay_5000");
                map.put("enable_tab_redpoint_degrade", "nunki_group_delay_5000");
                map.put("enable_push_params_manager_degrade", "nunki_group_delay_5000");
                map.put("enable_title_shadow_degrade", "nunki_group_delay_5000");
                map.put("enable_status_bar_transparent_delay_set", "nunki_group_delay_5000");
                map.put("enable_plugin_fetch_degrade", "nunki_group_delay_5000");
                map.put("nunki_abevent_delay", "nunki_group_delay_5000");
                map.put("feed_module_bind_new", "nunki_group_feed_bind_delay");
                map.put("", "nunki_component_logic_group");
                map.put("enable_clean_mode_degrade", "nunki_group_degrade");
                map.put("enable_bottom_action_degrade", "nunki_group_degrade");
                map.put("enable_feed_anchor_degrade", "nunki_group_degrade");
                map.put("enable_bootfinish_opt_low_device_degrade", "nunki_group_degrade");
                map.put("enable_bootfinish_opt_remove_degrade", "nunki_group_degrade");
                map.put("enable_bootfinish_opt_replace_degrade", "nunki_group_degrade");
                map.put("enable_music_widget_anim_degrade", "nunki_group_degrade");
                map.put("enable_live_widget_anim_degrade", "nunki_group_degrade");
                map.put("enable_share_widget_anim_degrade", "nunki_group_degrade");
                map.put("enable_feed_stickers_degrade", "nunki_group_degrade");
                map.put("enable_publish_icon_degrade", "nunki_group_degrade");
                map.put("enable_close_live_status_degrade", "nunki_group_degrade");
                map.put("enable_poi_card_degrade", "nunki_group_degrade");
                map.put("enable_spot_mask_degrade", "nunki_group_degrade");
                map.put("enable_vision_search_degrade", "nunki_group_degrade");
                map.put("enable_music_creation_guide_degrade", "nunki_group_degrade");
                map.put("enable_xground_degrade", "nunki_group_degrade");
                map.put("enable_post_time_degrade", "nunki_group_degrade");
                map.put("enable_ug_launcher_toast_degrade", "nunki_group_degrade");
                map.put("enable_push_params_manager_degrade", "nunki_group_degrade");
                map.put("enable_report_exam_pass_degrade", "nunki_group_degrade");
                map.put("enable_mainpage_corner_view_degrade", "nunki_group_degrade");
                map.put("enable_nita_preload_degrade", "nunki_group_degrade");
                map.put("aweme_feed_recuser_degrade", "nunki_group_degrade");
                map.put("aweme_im_init_delay", "nunki_group_degrade");
                map.put("tab_foreground_anim_degrade", "nunki_group_degrade");
                map.put("tool_preload", "nunki_group_degrade");
                map.put("hot_spot_use_lynx_bar", "nunki_group_degrade");
                map.put("meteor_familiar_bottom_comment_degrade", "nunki_group_degrade");
                map.put("familiar_unfollow_actionbtn_anim", "nunki_group_degrade");
                map.put("lancet_ab_degrade", "nunki_group_biz_degrade_v7");
                map.put("im_preload_degrade", "nunki_group_biz_degrade_v5");
                map.put("feed_fragment_preload", "nunki_group_biz_degrade_v5");
                map.put("CombinedUnifiedSettingRequest", "nunki_group_setting_response");
                map.put("CombinedSocialSettingCenterRequest", "nunki_group_setting_response");
                map.put("CombinedNoticeCountRequest", "nunki_group_setting_response");
                map.put("CombinedSocialCountRequest", "nunki_group_setting_response");
                map.put("CombinedRateSettingsRequest", "nunki_group_setting_response");
                map.put("CombinedSameCityRequest", "nunki_group_setting_response");
                map.put("CombinedShareSettingsRequest", "nunki_group_setting_response");
                map.put("CombinedUserSettingsRequest", "nunki_group_setting_response");
                map.put("CombineComplianceRequest", "nunki_group_setting_response");
                map.put("CombineYellowPointRequest", "nunki_group_setting_response");
                map.put("CombinedSocialSettingRequest", "nunki_group_setting_response");
                map.put("CombinedPortraitRequest", "nunki_group_setting_response");
                map.put("camera_component", "nunki_group_biz_degrade_v6");
                map.put("familiar_fragment_preload", "nunki_group_biz_degrade_v6");
                map.put("familiar_feed_preload", "nunki_group_biz_degrade_v6");
            }

            @Override // X.InterfaceC20162813o7
            public final C969560bEF LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!C818850VxY.LIZ.LJII) {
                    return new C969560bEF(key, null, "0");
                }
                Map<String, String> map = C2033307r6.LIZ;
                if (((LinkedHashMap) map).get(key) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("strategyKey:");
                    sb.append(key);
                    sb.append(" has not registered!");
                    NunkiLog.LIZ(StringBuilderCache.release(sb));
                } else {
                    ConcurrentHashMap<String, C969560bEF> concurrentHashMap = C0UXI.LIZ;
                    C969560bEF c969560bEF = concurrentHashMap.get(key);
                    if (c969560bEF != null) {
                        return c969560bEF;
                    }
                    String str = (String) ((LinkedHashMap) map).get(key);
                    if (str != null) {
                        Lazy lazy = NunkiStrategyFiller.LIZ;
                        C969560bEF c969560bEFLIZ = ((InterfaceC20170313pK) NunkiStrategyFiller.LIZ.getValue()).LIZ(key, str);
                        if (c969560bEFLIZ != null) {
                            concurrentHashMap.put(key, c969560bEFLIZ);
                            return c969560bEFLIZ;
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has not find strategyKey:");
                sb2.append(key);
                sb2.append('!');
                NunkiLog.LIZ(StringBuilderCache.release(sb2));
                return new C969560bEF(key, null, "0");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new IProfileSignal() { // from class: com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignalKt$empty$2$1
            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getComputeProfile(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return 0.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getCpuScore() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getDeviceScore() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getGpuScore() {
                return -1.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getMainProfile(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return 0.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getMemoryProfile(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return 0.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getNetworkProfile(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return 0.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getPowerProfile(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return 0.0f;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
            public final float getCpuUsage(PerfLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return -1.0f;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ISmartFeature() { // from class: com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeatureKt$emptyFeature$2$1
            @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature
            public final String getFeature(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature
            public final boolean getIsBackground() {
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NunkiFeaturePool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new API();
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        PortraitCenterService.LJIIJ.getClass();
        return C19929212rX.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaReRankClientAb.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdPitayaRerankAbLite.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return AdSearchPitayaReRankClientAB.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new MediaMetadataCompat.Builder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new NoticeCacheRefreshController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C14G2() { // from class: X.14G3
            @Override // X.C14G2
            public final void LIZ(int i) {
                C434801fr.LIZ("notice_list_cache", true).erase(C2132708Ha.LIZ(i));
            }

            @Override // X.C14G2
            public final NoticeResponse LIZIZ(int i) {
                Object objFromJson;
                String stringJustDisk = C434801fr.LIZ("notice_list_cache", true).getStringJustDisk(C2132708Ha.LIZ(i), "");
                Intrinsics.checkNotNullExpressionValue(stringJustDisk, "getStringJustDisk(...)");
                try {
                    objFromJson = GsonUtil.fromJson(stringJustDisk, (Class<Object>) NoticeResponse.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ca.not61", "gnotli", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    objFromJson = null;
                }
                return (NoticeResponse) objFromJson;
            }

            @Override // X.C14G2
            public final void LIZJ(int i, NoticeResponse data) {
                String json;
                Intrinsics.checkNotNullParameter(data, "data");
                Keva kevaLIZ = C434801fr.LIZ("notice_list_cache", true);
                String strLIZ = C2132708Ha.LIZ(i);
                try {
                    json = GsonUtil.toJson(data);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.not14", "ser6", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    json = null;
                }
                kevaLIZ.storeStringJustDisk(strLIZ, json);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20277814Fx();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C13PZ() { // from class: X.13PP
            public C20046313Ow LIZ;
            public final IServerPortraitService LIZIZ = ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false);

            @Override // X.C13PZ, com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig
            public final boolean enable() {
                return AnonymousClass0133.LIZ.booleanValue();
            }

            @Override // X.C13PZ, com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig
            public final C20046313Ow config() {
                JsonArray jsonArray;
                Collection collectionLIZ;
                Collection collectionLIZ2;
                C20046313Ow c20046313Ow = this.LIZ;
                if (c20046313Ow == null) {
                    int i = 0;
                    if (AnonymousClass0132.LIZ.booleanValue()) {
                        C13PU c13pu = C13PY.LIZ;
                        C13PU c13pu2 = C13PX.LIZ;
                        C13PO c13po = new C13PO();
                        c13po.LIZ = this.LIZIZ.getPortraitMap();
                        C13OU[] c13ouArr = C13NE.LIZ;
                        int length = c13ouArr.length;
                        while (i < length) {
                            c13po.LIZ(c13ouArr[i]);
                            i++;
                        }
                        if (c13pu != null && (collectionLIZ2 = LIZ(c13pu.LIZ())) != null) {
                            Iterator it = collectionLIZ2.iterator();
                            while (it.hasNext()) {
                                c13po.LIZ((C13OU) it.next());
                            }
                        }
                        if (c13pu2 != null && (collectionLIZ = LIZ(c13pu2.LIZ())) != null) {
                            Iterator it2 = collectionLIZ.iterator();
                            while (it2.hasNext()) {
                                c13po.LIZ((C13OU) it2.next());
                            }
                        }
                        c20046313Ow = new C20046313Ow(c13po.LIZ, c13po.LIZIZ);
                        c20046313Ow.LIZLLL = null;
                    } else {
                        JsonArray jsonArray2 = C01SH.LIZ;
                        JsonArray jsonArray3 = C017O.LIZ;
                        C13PR c13pr = new C13PR();
                        c13pr.LIZ = jsonArray2;
                        c13pr.LIZIZ = jsonArray3;
                        c13pr.LIZJ = this.LIZIZ.getPortraitMap();
                        c13pr.LIZLLL = C017P.LIZ;
                        C13OU[] c13ouArr2 = C13NE.LIZ;
                        int length2 = c13ouArr2.length;
                        while (i < length2) {
                            c13pr.LIZ(c13ouArr2[i]);
                            i++;
                        }
                        Type type = new TypeToken<List<C13PT>>() { // from class: X.101b
                        }.getType();
                        Collection collectionLIZ3 = LIZ((List) C423301e0.LIZ(jsonArray2, type));
                        if (collectionLIZ3 != null) {
                            Iterator it3 = collectionLIZ3.iterator();
                            while (it3.hasNext()) {
                                c13pr.LIZ((C13OU) it3.next());
                            }
                        }
                        Collection collectionLIZ4 = LIZ((List) C423301e0.LIZ(jsonArray3, type));
                        if (collectionLIZ4 != null) {
                            Iterator it4 = collectionLIZ4.iterator();
                            while (it4.hasNext()) {
                                c13pr.LIZ((C13OU) it4.next());
                            }
                        }
                        JsonArray jsonArray4 = c13pr.LIZ;
                        if ((jsonArray4 == null || jsonArray4.size() == 0) && (jsonArray = c13pr.LIZIZ) != null) {
                            jsonArray.size();
                        }
                        JsonArray jsonArray5 = c13pr.LIZLLL;
                        if (jsonArray5 != null) {
                            jsonArray5.size();
                        }
                        c20046313Ow = new C20046313Ow(c13pr.LIZ, c13pr.LIZIZ, c13pr.LIZJ, c13pr.LIZLLL, c13pr.LJ);
                        c20046313Ow.LIZLLL = null;
                    }
                    this.LIZ = c20046313Ow;
                }
                c20046313Ow.LIZJ = this.LIZIZ.getPortraitMap();
                return c20046313Ow;
            }

            public static Collection LIZ(List list) {
                HashMap map = new HashMap();
                if (!C13QW.LIZ(list)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Map<String, List<String>> mapLIZ = ((C13PT) it.next()).LIZ();
                        if (mapLIZ != null) {
                            for (String str : mapLIZ.keySet()) {
                                if (!TextUtils.isEmpty(str) && str.startsWith("video_meta#") && !map.containsKey(str)) {
                                    map.put(str, new C13LC(str));
                                }
                            }
                        }
                    }
                }
                return map.values();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20046713Pa() { // from class: X.13PQ
            public C20046313Ow LIZ;
            public final IServerPortraitService LIZIZ = ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false);

            @Override // X.C20046713Pa, com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig
            public final boolean enable() {
                return C205200jv.LIZ.booleanValue();
            }

            @Override // X.C20046713Pa, com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig
            public final C20046313Ow config() {
                JsonArray jsonArray;
                Collection collectionLIZ;
                Collection collectionLIZ2;
                C20046313Ow c20046313Ow = this.LIZ;
                if (c20046313Ow == null) {
                    int i = 0;
                    if (AnonymousClass0132.LIZ.booleanValue()) {
                        C13PU c13pu = C13PW.LIZ;
                        C13PU c13pu2 = C13PV.LIZ;
                        C13PN c13pn = new C13PN();
                        c13pn.LIZ = this.LIZIZ.getPortraitMap();
                        C13OU[] c13ouArr = C13NE.LIZ;
                        int length = c13ouArr.length;
                        while (i < length) {
                            c13pn.LIZ(c13ouArr[i]);
                            i++;
                        }
                        if (c13pu != null && (collectionLIZ2 = LIZ(c13pu.LIZ())) != null) {
                            Iterator it = collectionLIZ2.iterator();
                            while (it.hasNext()) {
                                c13pn.LIZ((C13OU) it.next());
                            }
                        }
                        if (c13pu2 != null && (collectionLIZ = LIZ(c13pu2.LIZ())) != null) {
                            Iterator it2 = collectionLIZ.iterator();
                            while (it2.hasNext()) {
                                c13pn.LIZ((C13OU) it2.next());
                            }
                        }
                        c20046313Ow = new C20046313Ow(c13pn.LIZ, c13pn.LIZIZ);
                        c20046313Ow.LIZLLL = null;
                    } else {
                        JsonArray jsonArray2 = C017N.LIZ;
                        JsonArray jsonArray3 = (JsonArray) DimensionBitrateFilterAdditionalConfigExpKt.LIZ.getValue();
                        C13PS c13ps = new C13PS();
                        c13ps.LIZ = jsonArray2;
                        c13ps.LIZIZ = jsonArray3;
                        c13ps.LIZJ = this.LIZIZ.getPortraitMap();
                        C13OU[] c13ouArr2 = C13NE.LIZ;
                        int length2 = c13ouArr2.length;
                        while (i < length2) {
                            c13ps.LIZ(c13ouArr2[i]);
                            i++;
                        }
                        Type type = new TypeToken<List<C13PT>>() { // from class: X.101c
                        }.getType();
                        Collection collectionLIZ3 = LIZ((List) C423301e0.LIZ(jsonArray2, type));
                        if (collectionLIZ3 != null) {
                            Iterator it3 = collectionLIZ3.iterator();
                            while (it3.hasNext()) {
                                c13ps.LIZ((C13OU) it3.next());
                            }
                        }
                        Collection collectionLIZ4 = LIZ((List) C423301e0.LIZ(jsonArray3, type));
                        if (collectionLIZ4 != null) {
                            Iterator it4 = collectionLIZ4.iterator();
                            while (it4.hasNext()) {
                                c13ps.LIZ((C13OU) it4.next());
                            }
                        }
                        JsonArray jsonArray4 = c13ps.LIZ;
                        if ((jsonArray4 == null || jsonArray4.size() == 0) && (jsonArray = c13ps.LIZIZ) != null) {
                            jsonArray.size();
                        }
                        c20046313Ow = new C20046313Ow(c13ps.LIZ, c13ps.LIZIZ, c13ps.LIZJ, null, c13ps.LIZLLL);
                        c20046313Ow.LIZLLL = null;
                    }
                    this.LIZ = c20046313Ow;
                }
                c20046313Ow.LIZJ = this.LIZIZ.getPortraitMap();
                return c20046313Ow;
            }

            public static Collection LIZ(List list) {
                HashMap map = new HashMap();
                if (!C13QW.LIZ(list)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Map<String, List<String>> mapLIZ = ((C13PT) it.next()).LIZ();
                        if (mapLIZ != null) {
                            for (String str : mapLIZ.keySet()) {
                                if (!TextUtils.isEmpty(str) && str.startsWith("video_meta#") && !map.containsKey(str)) {
                                    map.put(str, new C13LC(str));
                                }
                            }
                        }
                    }
                }
                return map.values();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20050313Qk() { // from class: X.13Qj
            @Override // X.C20050313Qk, X.C13N6
            public final int getVersion() {
                if (AnonymousClass0132.LIZ.booleanValue()) {
                    return 2;
                }
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new SimRadarTransmitter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$881(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new IBitrateFilter() { // from class: com.ss.android.ugc.aweme.video.simplayer.IBitrateFilterKt$empty$2$1
            @Override // com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter
            public final <T extends C13NO> List<T> filter(List<? extends T> list, String str) {
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new SpringInterpolator(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$916(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo(DonationCenterForServer.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$918(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("xiaoyi_donation_frequency");
    }

    public static /* bridge */ /* synthetic */ Object invoke$919(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("donation_count_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("com.bytedance.pythia");
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("com.bytedance.pythia");
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_ad_diff_insert", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_video_transcoding_maximum_time", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(MuteModeService.LIZIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "fe-storage", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AdFeatureServiceImpl.LJ().LIZLLL();
        return C20013513Cg.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(AdPitayaReRankClientAb.LIZ().LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new RecentFeedRecorderService$mAwemeMap$2$1(RecentFeedRecorderService.LIZ.LJIIJJI().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new RecentFeedRecorderService$mCacheAwemeJsonMap$2$1(RecentFeedRecorderService.LIZ.LJIIJJI().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        final int iLIZIZ = RecentFeedRecorderService.LIZ.LJIIJJI().LIZIZ();
        return new ThreadSafeLinkedHashMap<String, Integer>(iLIZIZ) { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService$mInteractiveMaskDetailMap$2$1
            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Integer num) {
                return super.containsValue((Object) num);
            }

            public /* bridge */ Integer get(String str) {
                return (Integer) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Integer)) {
                    return false;
                }
                return containsValue((Integer) obj);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Integer get(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Integer remove(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                if (size() > RecentFeedRecorderService.LIZ.LJIIJJI().LIZIZ()) {
                    return true;
                }
                return false;
            }

            public /* bridge */ Integer remove(String str) {
                return (Integer) super.remove((Object) str);
            }

            public /* bridge */ Integer getOrDefault(String str, Integer num) {
                return (Integer) super.getOrDefault((Object) str, (String) num);
            }

            public /* bridge */ boolean remove(String str, Integer num) {
                return super.remove((Object) str, (Object) num);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (obj != null && !(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Integer) obj2);
            }

            public final /* bridge */ Integer getOrDefault(Object obj, Integer num) {
                if (obj != null && !(obj instanceof String)) {
                    return num;
                }
                return getOrDefault((String) obj, num);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                boolean z;
                if (obj == null) {
                    z = true;
                } else {
                    z = obj instanceof String;
                }
                if (!z || !(obj2 instanceof Integer)) {
                    return false;
                }
                return remove((String) obj, (Integer) obj2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new RecentFeedRecorderService$mRecordJsonMap$2$1(RecentFeedRecorderService.LIZ.LJIIJJI().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("cancel_invalid_click_prerender", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_custom_header_add_ipstr", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("invalid_notice_fix_2", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(AccountProxyService.userService().isLogin());
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_unlogin_guide_switch", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_player_custom_str_report", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Observable.interval(3L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(C135E.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(C135E.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SmartPredictPrerenderExperiment.LIZ.getClass();
        return (SmartPredictPrerenderConfig) SmartPredictPrerenderExperiment.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = C20291714Lg.LIZ;
        if (C20291714Lg.LIZJ) {
            return new C14M9();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SmartPredictPrerenderExperimentV2.LIZ.getClass();
        return (SmartPredictPrerenderConfigV2) SmartPredictPrerenderExperimentV2.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(TiktokSkinHelper.isNightMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        HangoutPageBridge hangoutPageBridgeLIZ = C1226810hvA.LIZ();
        if (hangoutPageBridgeLIZ != null) {
            return hangoutPageBridgeLIZ.Zk1();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ClickVideoPreOptExperiment.LIZ().getEnableContinueTime());
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ClickVideoPreOptExperiment.LIZ().getOptType();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ClickVideoPreOptExperiment.LIZ().getPreloadConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ClickVideoPreOptExperiment.LIZ().getPrerenderConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (C13L2) RevenueImageUrlServiceKt.LIZIZ.getValue(null, RevenueImageUrlServiceKt.LIZ[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("follow_page_report_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("VideoMaskCheckerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Observable.interval(2L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("billboard_popup_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ALog.i("TabLandGuideBackHotSettings", "get tabland back hot setting config from local because no setting config fetch from server");
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ALog.i("TabLandGuideSettings", "get tabland setting config from local because no setting config fetch from server");
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf(FeedSmartVolumeManagerV2.LJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(FeedSmartVolumeV2Exp.LIZ().LJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            return anonymousClass1478.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            return anonymousClass1478.LIZJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FollowNoticeApiManager");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C20292614Lp c20292614Lp = HangoutFeedRequestParam.Companion;
        RequestType requestType = RequestType.REFRESH;
        int i = C1920320zxj.LIZ;
        return c20292614Lp.LIZ(requestType, true, C1920320zxj.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String[] strArr = HangoutRealtimeSearchSequenceKey.LIZ;
        return (String[]) HangoutRealtimeSearchSequenceKey.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (C14EB) FeedTabGuideExperImpl.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C1281970jM8 c1281970jM8 = new C1281970jM8() { // from class: X.13M1
        };
        c1281970jM8.LIZJ = true;
        c1281970jM8.LIZIZ = true;
        return c1281970jM8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("friend_launch_mob_setting", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_comment_share_show_setting", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(C135E.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_audio_kit_rebuild_opt", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterpolatorC699100RNp(0.65f, 0.0f, 0.35f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterpolatorC699100RNp(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (MiniAppFeedAnchorOptimizeABOnlyDoubleLine.INSTANCE.getOptType() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("homepage_mediumvideo_card_ui_opt", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (MusicPreloaderService) ServiceManagerExt.getOrNull(MusicPreloaderService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(CronetDepeendAdapter.LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(CronetDepeendAdapter.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ECAppInfoService.INSTANCE.isLocalTest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(PlayletInsertAdUnionExp.LIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(PlayletInsertAdUnionExp.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(PlayletInsertAdUnionExp.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(PlayletInsertAdUnionExp.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C818850VxY.LIZ.LIZ().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C818850VxY.LIZ.LIZ().debug();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_statis_switch", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C818850VxY.LIZ.LIZ().getLogger();
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CommercializeFeedServiceImpl.LJJJJZI().LJJIJIIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C818850VxY.LIZ.LIZ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CommercializeFeedServiceImpl.LJJJJZI().LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(AdSearchPitayaReRankClientAB.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (InterfaceC20172013pb) C818850VxY.LIZ.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("replace_texture_check_user_visible_hint_with_resume", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C19897212mN(C20059413Tx.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C19897212mN(C20059413Tx.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return SmartServiceManager.Companion.instance().getService("smart_interactive_notice_preload");
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("interactive_notice_cache_expired_time", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return TCSimPlayerHelper.get().build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        IMCResourceDataBaseHelper.LIZLLL();
        DynamicUtils.LIZ.set(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$896(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(PlayerSettingCenter.INSTANCE.getSIM_PLAYER_ASYNC_MODE_ONLY_FOR_COLD_BOOT());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ABManager.getInstance().getStringValue(true, "ug_tile_guide_exp_vid", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$928(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        final int maxPosOffsetSaveCount = PlayerSettingCenter.getMaxPosOffsetSaveCount();
        return Collections.synchronizedMap(new LimitSizeLinkedHashMap<String, List<? extends C20050713Qo>>(maxPosOffsetSaveCount) { // from class: com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache$memoryCache$2$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, List<C20050713Qo>>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, List<C20050713Qo>>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<List<C20050713Qo>> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<List<C20050713Qo>> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(List<C20050713Qo> list) {
                return super.containsValue((Object) list);
            }

            public /* bridge */ List<C20050713Qo> get(String str) {
                return (List) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj != null && !(obj instanceof List)) {
                    return false;
                }
                return containsValue((List<C20050713Qo>) obj);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<C20050713Qo> get(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ List<C20050713Qo> remove(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ List<C20050713Qo> remove(String str) {
                return (List) super.remove((Object) str);
            }

            {
                List<String> listSplit$default;
                InterfaceC470030IOo interfaceC470030IOo = PosOffsetInfoCache.LIZ;
                String string = PosOffsetInfoCache.LIZ.getString("media_list_for_offset");
                if (string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    for (String str : listSplit$default) {
                        if (str.length() > 0) {
                            put(str, (List<C20050713Qo>) null);
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init get sourceId keys = ");
                sb.append(string);
                sb.append(",map size = ");
                sb.append(keySet().size());
                C20101313eC.LIZ("PosOffsetInfoCache", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap, java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, List<C20050713Qo>> entry) {
                String key;
                boolean zRemoveEldestEntry = super.removeEldestEntry(entry);
                if (zRemoveEldestEntry) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("size over limit, remove key = ");
                    String key2 = null;
                    if (entry != null) {
                        key = entry.getKey();
                    } else {
                        key = null;
                    }
                    sb.append(key);
                    sb.append(",map size = ");
                    sb.append(keySet().size());
                    C20101313eC.LIZ("PosOffsetInfoCache", StringBuilderCache.release(sb));
                    InterfaceC470030IOo interfaceC470030IOo = PosOffsetInfoCache.LIZ;
                    if (entry != null) {
                        key2 = entry.getKey();
                    }
                    interfaceC470030IOo.removeString(key2);
                }
                return zRemoveEldestEntry;
            }

            public /* bridge */ List<C20050713Qo> getOrDefault(String str, List<C20050713Qo> list) {
                return (List) super.getOrDefault((Object) str, (String) list);
            }

            public /* bridge */ boolean remove(String str, List<C20050713Qo> list) {
                return super.remove((Object) str, (Object) list);
            }

            public final /* bridge */ List getOrDefault(Object obj, List list) {
                if (obj != null && !(obj instanceof String)) {
                    return list;
                }
                return getOrDefault((String) obj, (List<C20050713Qo>) list);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (obj != null && !(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (List<C20050713Qo>) obj2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public List<C20050713Qo> put(String str, List<C20050713Qo> list) {
                List<C20050713Qo> list2 = (List) super.put((PosOffsetInfoCache$memoryCache$2$1) str, (String) list);
                if (!keySet().contains(str)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Set<String> setKeySet = keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Iterator<T> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append((String) it.next());
                        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("put  sourceId keys = ");
                    sb.append((Object) stringBuffer);
                    sb.append(",map size = ");
                    sb.append(keySet().size());
                    C20101313eC.LIZ("PosOffsetInfoCache", StringBuilderCache.release(sb));
                    InterfaceC470030IOo interfaceC470030IOo = PosOffsetInfoCache.LIZ;
                    PosOffsetInfoCache.LIZ.putString("media_list_for_offset", stringBuffer.toString());
                }
                return list2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                boolean z;
                if (obj == null) {
                    z = true;
                } else {
                    z = obj instanceof String;
                }
                if (!z) {
                    return false;
                }
                if (obj2 != null && !(obj2 instanceof List)) {
                    return false;
                }
                return remove((String) obj, (List<C20050713Qo>) obj2);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$929(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new C20051113Qs(PlayerSettingCenter.INSTANCE.getCallbackOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "storage_clean_interval", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = (JSONObject) BdpAnnieArgusControlUtil.LIZ.getValue();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("lynx_base_shadow_nodes")) != null) {
            return BdpAnnieArgusControlUtil.LIZIZ(jSONArrayOptJSONArray);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf((((Number) ThreadPoolDetailConfig.LIZ.getValue()).intValue() % 1000000) / 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf((((Number) ThreadPoolDetailConfig.LIZ.getValue()).intValue() % 1000000000) / 1000000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf((((Number) ThreadPoolDetailConfig.LIZ.getValue()).intValue() % 1000) / 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if ((((Number) ToolRecordPreLoadConfig.LIZ.getValue()).intValue() & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_pre_load_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "long_video_store_resolution", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "music_panel_recommend_tab_page_size", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_enter_two_column_related_list", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = RelatedEnterTwoColumnExperiment.LIZ;
        boolean z = true;
        if (((Number) RelatedEnterTwoColumnExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "medium_related_feed_timeout", 31744, 15000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = (JSONObject) BdpAnnieArgusControlUtil.LIZ.getValue();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("lynx_base_ui_components")) != null) {
            return BdpAnnieArgusControlUtil.LIZIZ(jSONArrayOptJSONArray);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19906612nt c19906612nt = LoginQrCodeSubmitSettings.LIZ;
        C19906612nt c19906612nt2 = (C19906612nt) settingsManager.getValueSafely("submit_login_qr_code_settings", C19906612nt.class, c19906612nt);
        if (c19906612nt2 == null) {
            C19906612nt c19906612nt3 = LoginQrCodeSubmitSettings.LIZ;
            return c19906612nt;
        }
        return c19906612nt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "async_ad_comp_timeout", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "ad_comment_bottom_show_exp", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_ad_update_slot_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_ad_insert_offset", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13HH c13hh = PlayletAdPitayaClientExp.LIZ;
        C13HH c13hh2 = (C13HH) aBManager.getValueSafely(true, "feed_ad_pitaya_playlet_insert_client", 31744, C13HH.class, c13hh);
        if (c13hh2 != null) {
            return c13hh2;
        }
        return c13hh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_ad_rank_progress", 31744, 101));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        JSONObject jSONObject = (JSONObject) BdpAnnieArgusControlUtil.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("disable_lynx_control", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (AdVideBrandApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ad.zijieapi.com").build().create(AdVideBrandApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_adaptation_optimize_vn_ad_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_adaptation_vn_fake_horizontal", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (AdaptationOptimizeVnExperiment.LIZ() && ((Boolean) AdaptationTopThroughOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_adaptation_top_through_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ocr_pile_static_obscure_ad", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_client_ocr_pile_static_obscure", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_adapt_info_report", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pile_obscure_protect_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ocr_pile_optimize_vn_ad_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ocr_pile_adaptation_vn_fake_horizontal", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ocr_pile_static_obscure_ad", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ocr_pile_static_obscure", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (C14HG) ABManager.getInstance().getValueSafely(true, "bottom_space_height_separate", 31744, C14HG.class, BottomSpaceHeightSeparateExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_tab_height", 31744, 58));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C319840CYx c319840CYx = ShowToastWhenDiggInteractionStorySetting.LIZ;
        C319840CYx c319840CYx2 = (C319840CYx) settingsManager.getValueSafely("show_toast_when_digg_interaction_story", C319840CYx.class, c319840CYx);
        if (c319840CYx2 != null) {
            return c319840CYx2;
        }
        return c319840CYx;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        AICreationQueueCountConfig aICreationQueueCountConfig = AICreationQueueCountMax.LIZIZ;
        AICreationQueueCountConfig aICreationQueueCountConfig2 = (AICreationQueueCountConfig) aBManager.getValueSafely(true, "tools_ai_creation_asyncqueue_max_count", 31744, AICreationQueueCountConfig.class, aICreationQueueCountConfig);
        if (aICreationQueueCountConfig2 == null) {
            AICreationQueueCountMax aICreationQueueCountMax = AICreationQueueCountMax.LIZ;
            return aICreationQueueCountConfig;
        }
        return aICreationQueueCountConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AICreationQueueCountMax aICreationQueueCountMax = AICreationQueueCountMax.LIZ;
        return Boolean.valueOf(((AICreationQueueCountConfig) AICreationQueueCountMax.LIZJ.getValue()).getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AICreationQueueCountMax aICreationQueueCountMax = AICreationQueueCountMax.LIZ;
        return Integer.valueOf(((AICreationQueueCountConfig) AICreationQueueCountMax.LIZJ.getValue()).getExpireTime());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "pull_user_msg_max_time", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AICreationQueueCountMax aICreationQueueCountMax = AICreationQueueCountMax.LIZ;
        return Integer.valueOf(((AICreationQueueCountConfig) AICreationQueueCountMax.LIZJ.getValue()).getMax());
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FeedAudioMetricsHelper.class, false);
        if (serviceFromMap != null) {
            return (FeedAudioMetricsHelper) serviceFromMap;
        }
        return FeedAudioMetricsDouyinHelper.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "luckydog_dialog_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_bg_play_entrance_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_bg_play_entrance_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_headset_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        SendMsgZTAuthCacheConfig sendMsgZTAuthCacheConfig = ImSdkSendMsgZTAuthCacheExperiment.DEFAULT;
        SendMsgZTAuthCacheConfig sendMsgZTAuthCacheConfig2 = (SendMsgZTAuthCacheConfig) aBManager.getValueSafely(true, "im_sdk_send_msg_zt_auth_cache", 31744, SendMsgZTAuthCacheConfig.class, sendMsgZTAuthCacheConfig);
        if (sendMsgZTAuthCacheConfig2 != null) {
            return sendMsgZTAuthCacheConfig2;
        }
        return sendMsgZTAuthCacheConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_headset_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bug_fix_config", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bug_fix_config", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) NearbyHalfFmpThreadOpt.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) NearbyHalfFmpThreadOpt.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "nearby_half_screen_fmp_opt_thread", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) GrouponAtomicTaskDialogExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) GrouponAtomicTaskDialogExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "groupbuy_popup_show_after_location_dialog", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            return (IMSdkOptions) ABManager.getInstance().getValue(true, "im_options_config", 31744, IMSdkOptions.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.i.co.op.SDKOptionsExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2rec_first_cache_replace_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_cover_base_color_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_inner_anim_pixel_copy_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_resize_", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_sdk_enable_new_conversation_check", 31744, 1) == SdkOptionsNewConversationCheck.INSTANCE.getDEFAULT()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_pendant_crash_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C2RecommendPreRenderAb c2RecommendPreRenderAb = C2RecommendPreRenderAb.LIZ;
        return Integer.valueOf(c385001UvLJ.LIZJ(1, "double_column_recommend_simple", "com/ss/android/ugc/aweme/c2recommend/experiment/C2RecommendPreRenderAb", "default"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_refresh_add_mob", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cathy_opt_v1", 31744, 0);
        Lazy lazy = CathyOptV1.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_audio_volume_balance", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_sim_video_explain_switch_surface_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_sim_video_mall_guess_like_switch_surface_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ad_gap_info_ad_mob", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "release_similar_ad_component_setting", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_aweme_shrink_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(((Keva) SafeModeOptConfig.LIZ.getValue()).getBoolean("key_opt_safe_mode_memory", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_ad_layout_hide_none_ad", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_dolphin_async_ad_config_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_dolphin_interval_avoid_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        JsonObject jsonObject = FeedFetchBlockBenchmarkAB.LIZ;
        JsonObject jsonObject2 = (JsonObject) aBManager.getValueSafely(true, "feed_fetch_block_benchmark_V2", 31744, JsonObject.class, jsonObject);
        if (jsonObject2 == null) {
            JsonObject jsonObject3 = FeedFetchBlockBenchmarkAB.LIZ;
            return jsonObject;
        }
        return jsonObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        return Boolean.valueOf(((AdPitayaReRankClientAbModel) CandidateAwemeManagerV2.LIZJ.getValue()).LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        return Integer.valueOf(((AdPitayaReRankClientAbModel) CandidateAwemeManagerV2.LIZJ.getValue()).LJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        return Boolean.valueOf(((AdPitayaReRankClientAbModel) CandidateAwemeManagerV2.LIZJ.getValue()).LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(((Keva) SafeModeOptConfig.LIZ.getValue()).getLong("key_safe_mode_check_state_delay", 1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(((Boolean) FeedDolphinIntervalAvoidAB.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
        if (awemeAdPitayaRefactorService.LJIIIIZZ().LJFF()) {
            awemeAdPitayaRefactorService.LJIIZILJ(1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
        if (awemeAdPitayaRefactorService.LJIIIIZZ().LJIIIZ()) {
            awemeAdPitayaRefactorService.LJIIZILJ(3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        if (awemeAdRankPitayaService.LJIIIIZZ().LJFF()) {
            awemeAdRankPitayaService.LJIJJ(1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
        if (awemeAdRankPitayaService.LJIIIIZZ().LJIIIZ()) {
            awemeAdRankPitayaService.LJIJJ(3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(((Boolean) FeedAdCTRModelApplyRerankAB.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "ad_slides_progress_anime_interval", 31744, 300L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        JsonObject jsonObjectLJJIII = ((AdPitayaReRankClientAbModel) RecentFeedRecorderService.LJII.getValue()).LJJIII();
        if (jsonObjectLJJIII == null) {
            return new JsonObject();
        }
        return jsonObjectLJJIII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int lynxFailSeconds;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
        if (asyncRequestSimilarAdParamsLIZLLL != null) {
            lynxFailSeconds = asyncRequestSimilarAdParamsLIZLLL.getLynxFailSeconds();
        } else {
            lynxFailSeconds = 2;
        }
        return Long.valueOf(lynxFailSeconds * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int lynxVideoPreloadSize;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
        if (asyncRequestSimilarAdParamsLIZLLL != null) {
            lynxVideoPreloadSize = asyncRequestSimilarAdParamsLIZLLL.getLynxVideoPreloadSize();
        } else {
            lynxVideoPreloadSize = 512000;
        }
        return Long.valueOf(lynxVideoPreloadSize);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int lynxVideoPreloadCount;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
        if (asyncRequestSimilarAdParamsLIZLLL != null) {
            lynxVideoPreloadCount = asyncRequestSimilarAdParamsLIZLLL.getLynxVideoPreloadCount();
        } else {
            lynxVideoPreloadCount = 1;
        }
        return Integer.valueOf(lynxVideoPreloadCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean lynxVideoPreloadEnable;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
        if (asyncRequestSimilarAdParamsLIZLLL != null) {
            lynxVideoPreloadEnable = asyncRequestSimilarAdParamsLIZLLL.getLynxVideoPreloadEnable();
        } else {
            lynxVideoPreloadEnable = false;
        }
        return Boolean.valueOf(lynxVideoPreloadEnable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "key_video_remove_audio_logic", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int landingPageStayDuration;
        AsyncRequestSimilarAdParams asyncRequestSimilarAdParamsLIZLLL = AdPitayaReRankClientAb.LIZ().LIZ().LIZLLL();
        if (asyncRequestSimilarAdParamsLIZLLL != null) {
            landingPageStayDuration = asyncRequestSimilarAdParamsLIZLLL.getLandingPageStayDuration();
        } else {
            landingPageStayDuration = 3;
        }
        return Long.valueOf(landingPageStayDuration * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13FP c13fp = AdPitayaRerankAbLite.LIZ;
        C13FP c13fp2 = (C13FP) aBManager.getValueSafely(true, "feed_ad_pitaya_re_rank_client_lite", 31744, C13FP.class, c13fp);
        if (c13fp2 == null) {
            C13FP c13fp3 = AdPitayaRerankAbLite.LIZ;
            return c13fp;
        }
        return c13fp2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20013413Cf c20013413Cf = FeedAdVideoStrategyConfig.LIZ;
        C20013413Cf c20013413Cf2 = (C20013413Cf) aBManager.getValueSafely(true, "feed_ad_video_strategy_config", 31744, C20013413Cf.class, c20013413Cf);
        if (c20013413Cf2 != null) {
            return c20013413Cf2;
        }
        return c20013413Cf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13FE c13fe = FeedPitayaReRankRunPeriodSettings.LIZ;
        C13FE c13fe2 = (C13FE) aBManager.getValueSafely(true, "feed_pitaya_rerank_device_run_period_opt", 31744, C13FE.class, c13fe);
        if (c13fe2 == null) {
            C13FE c13fe3 = FeedPitayaReRankRunPeriodSettings.LIZ;
            return c13fe;
        }
        return c13fe2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20022013Fn c20022013Fn = SimilarAdQueryInfoSetting.LIZ;
        C20022013Fn c20022013Fn2 = (C20022013Fn) settingsManager.getValueSafely("similar_ad_query_info", C20022013Fn.class, c20022013Fn);
        if (c20022013Fn2 == null) {
            C20022013Fn c20022013Fn3 = SimilarAdQueryInfoSetting.LIZ;
            return c20022013Fn;
        }
        return c20022013Fn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1232480i4J[]{RecentFeedRecorderService.LIZ, CommerceFeedRankDelegateWrapper.LIZJ, UnShowAdMobHelper.LIZ, C1259640im7.LIZ});
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_volume_model_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_volume_model_pty_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "topview_double_video_use_tt_extra_view", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_volume_model_random_input_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_ad_ctr_model_apply_rerank", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13DS c13ds = FeedAdCTRModelPreloadStrategy.LIZ;
        C13DS c13ds2 = (C13DS) aBManager.getValueSafely(true, "feed_ad_ctr_model_preload_strategy", 31744, C13DS.class, c13ds);
        if (c13ds2 != null) {
            return c13ds2;
        }
        return c13ds;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_use_texture_render", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "continue_play_on_background_state_changed", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "continue_play_condition_opt", 31744, 0);
        Lazy lazy = ContinuePlayConditionOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "continue_play_source_id_fix", 31744, 0);
        Lazy lazy = ContinuePlayTextureAvailableSourceIdFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "continue_play_all_scene", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (GeneralSearchVideoPreRenderOpt.LIZ() != 1 && GeneralSearchVideoPreRenderOpt.LIZ() != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (GeneralSearchVideoPreRenderOpt.LIZ() != 2 && GeneralSearchVideoPreRenderOpt.LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_video_pre_render", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "preload_key_adaption", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "simplayer_aweme_leak_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dash_bitrate_result_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dash_bitrate_format", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dash_new_str_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_dash_no_encrypt_play_check", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "payment_mp4_no_encrypt_play_check", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20028813Id c20028813Id = PlayletInsertAdUnionExp.LIZ;
        C20028813Id c20028813Id2 = (C20028813Id) aBManager.getValueSafely(true, "playlet_insert_ad_union_exp", 31744, C20028813Id.class, c20028813Id);
        if (c20028813Id2 == null) {
            C20028813Id c20028813Id3 = PlayletInsertAdUnionExp.LIZ;
            return c20028813Id;
        }
        return c20028813Id2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) RevenueVipVideoWeakenTagExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "revenue_vip_video_tag", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) RevenueVipVideoWeakenTagExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ANRFrescoDelayWriteDiskAB", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ANRTimonOptAB", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "hp_activity_tab_bubble_interval", 31744, 30L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ad_splash_skip_stop_cal_play_time_by_feed", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AnrRestoreOpt", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AnrSoftOptAB", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "clip_local_video_key_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "cold_boot_feed_view_gc_block_ab", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) DoubleColorDrawDelayOpt.LIZ.getValue()).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "double_color_draw_delay_opt", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
        C20027913Hu c20027913Hu2 = (C20027913Hu) aBManager.getValueSafely(true, "douyin_select_anchor_and_label_frequency_control_exp", 31744, C20027913Hu.class, c20027913Hu);
        if (c20027913Hu2 != null) {
            return c20027913Hu2;
        }
        return c20027913Hu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ad_views_preload", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ad_views_preload_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_ad_bottom_search_bar_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_ad_component_data_preload_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "feed_cache_mdl_download_size", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_performance_report", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13K9 c13k9 = FeedSmartVolumeV2Exp.LIZ;
        C13K9 c13k92 = (C13K9) aBManager.getValueSafely(true, "feed_smart_volume_v2_exp", 31744, C13K9.class, c13k9);
        if (c13k92 == null) {
            C13K9 c13k93 = FeedSmartVolumeV2Exp.LIZ;
            return c13k9;
        }
        return c13k92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) FeedTryPlayTimingOpt.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_try_play_timing_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_video_loop_play_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        Lazy lazy = FixDifTabsLeftSlidingAreaAllExpr.LIZ;
        if (((Number) FixDifTabsLeftSlidingAreaAllExpr.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_left_sliding_area_widths_of_different_tabs_all", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "skylight_unread_dot_undertake_style", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "skylight_unread_dot_undertake_style", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_tab_red_point_persistence", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "red_point_stable_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Lazy lazy = GcTypeBoostOpenAb.LIZ;
        return Integer.valueOf(repo.getInt("key_gc_type_boost_open_ab", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_hangout_button_on_detail_destory", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_follow_feed_not_use_cache_panel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_fragment_delay_follow_crash_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if ((((Number) LegoTaskAddOptExperiment.LIZ.getValue()).intValue() & 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if ((((Number) LegoTaskAddOptExperiment.LIZ.getValue()).intValue() & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lego_task_add_opt_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20220813xT c20220813xT = LiveDecouplingRoomBlackList.LIZ;
        C20220813xT c20220813xT2 = (C20220813xT) aBManager.getValueSafely(true, "live_business_sdk_optimize_room_black_list", 31744, C20220813xT.class, c20220813xT);
        if (c20220813xT2 == null) {
            C20220813xT c20220813xT3 = LiveDecouplingRoomBlackList.LIZ;
            return c20220813xT;
        }
        return c20220813xT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "lottie_info_report_switch", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        int[] iArr = ManualSelectedResolutionAwemeWhiteListSettings.LIZ;
        int[] iArr2 = (int[]) settingsManager.getValueSafely("resolution_support_aweme_type", int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = ManualSelectedResolutionAwemeWhiteListSettings.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = ManualSelectedResolutionLandscapePageSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("resolution_support_page_landscape", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ManualSelectedResolutionLandscapePageSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = ManualSelectedResolutionVerticalPageSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("resolution_support_page_vertical", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ManualSelectedResolutionVerticalPageSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mini_app_preload_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "music_card_gecko_pre_active", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "network_recover_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "network_request_gecko_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "network_request_gecko_opt_dl", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(((Boolean) OfflineReverseExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(((Boolean) OfflineReverseExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "offline_mode_reverse", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "play_flow_exp_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_post_holder_pre_create", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "real_time_activity_init_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
        C20123013hh c20123013hh2 = (C20123013hh) aBManager.getValueSafely(true, "manual_select_resolution_experiment", 31744, C20123013hh.class, c20123013hh);
        if (c20123013hh2 != null) {
            return c20123013hh2;
        }
        return c20123013hh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_live_mem_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ttnet_log_report_to_security", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_sim_reporter_old_reporter_opt", 31744, 0);
        Lazy lazy = SimReporterOldReporterOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("social_count_request_time_limit", 300) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_skylight_by_redpoint_insert", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_praise_new_style_dialog", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "video_detail_lazy_delay_ab", 31744, 350L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_im", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_live_appointment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C14EB c14eb = FeedTabGuideExperImpl.LIZ;
        C14EB c14eb2 = (C14EB) aBManager.getValueSafely(true, "hp_feed_tab_guide_config", 31744, C14EB.class, c14eb);
        if (c14eb2 != null) {
            return c14eb2;
        }
        return c14eb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity", "com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity", "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity", "com.ss.android.ugc.aweme.face2face.group.F2fGroupCreateActivity", "com.bytedance.android.live.liveinteract.voicechat.match.CityMatchActivity", "com.ss.android.excitingvideo.ExcitingVideoActivity", "com.ss.android.ugc.aweme.face2face.game.Face2FaceEffectGameActivity"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (Set) SettingsManager.getInstance().getValueSafely("familiar_shake_no_guard_black_list", Set.class, ShakeNoGuardBlacklistSettings.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartByteBenchService.class, false);
        if (serviceFromMap != null) {
            return (SmartByteBenchService) serviceFromMap;
        }
        return SmartByteBenchServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "FastRefreshWannaCardFixAB", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "recommend_feed_support_effect_params", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "recommend_feed_support_feature_bits", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "share_panel_can_share_opt_enable", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABConfig.LIZ.getClass();
        if (ABConfig.LIZLLL()) {
            return C20133813jR.LIZ;
        }
        return new InterfaceC19892912lg() { // from class: X.12iY
            @Override // X.InterfaceC19892912lg
            public final void LIZ() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZJ(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC19892912lg
            public final QArchLiveData<Boolean> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC19892912lg
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC19892912lg
            public final void LJI() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJII(String str, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onPlayPrepare(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onRenderFirstFrame(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void reset(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJIIIIZZ(InterfaceC20134313jW listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABConfig.LIZ.getClass();
        return Observable.timer(((Number) ABConfig.LJIIIIZZ.getValue()).longValue(), TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = OfflineKevaUtils.LIZ;
        Set<String> stringSet = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getStringSet("played_aids", new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        return stringSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ConcurrentHashSet concurrentHashSet;
        Set<String> stringSet = Keva.getRepo("OFFLINE_ACTIVE_DOWNLOAD").getStringSet("recall_aid", SetsKt__SetsKt.emptySet());
        if (!(stringSet instanceof ConcurrentHashSet) || (concurrentHashSet = (ConcurrentHashSet) stringSet) == null) {
            return new ConcurrentHashSet();
        }
        return concurrentHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = HangoutRealtimeSearchSequenceKey.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "HangoutRealtimeSearchSequenceKey", 31744, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = C793202wZ.LIZ;
        if (!C793202wZ.LIZ) {
            return new InterfaceC19893012lh() { // from class: X.13jB
                @Override // X.InterfaceC19892912lg
                public final void LIZ() {
                }

                @Override // X.InterfaceC19892912lg
                public final void LIZJ(long j, String str, boolean z2) {
                }

                @Override // X.InterfaceC19892912lg
                public final QArchLiveData<Boolean> LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC19892912lg
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC20134313jW
                public final void LJFF(BlockType blockType, boolean z2) {
                    Intrinsics.checkNotNullParameter(blockType, "blockType");
                }

                @Override // X.InterfaceC19892912lg
                public final void LJI() {
                }

                @Override // X.InterfaceC19892912lg
                public final void LJII(String str, boolean z2, boolean z3) {
                }

                @Override // X.InterfaceC19892912lg
                public final void onPlayPrepare(String str) {
                }

                @Override // X.InterfaceC19892912lg
                public final void onRenderFirstFrame(String str) {
                }

                @Override // X.InterfaceC19892912lg
                public final void reset(String str) {
                }

                @Override // X.InterfaceC19892912lg
                public final void LJIIIIZZ(InterfaceC20134313jW listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC19892912lg
                public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                }
            };
        }
        return new InterfaceC19893012lh() { // from class: X.13jX
            public InterfaceC20134313jW LIZ;

            @Override // X.InterfaceC19892912lg
            public final QArchLiveData<Boolean> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC19892912lg
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC19892912lg
            public final void LJI() {
                OfflineModeLoadMoreMonitor.LIZ(this);
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZ() {
                int i = OfflineModeBlockMonitor.LIZIZ;
                Disposable disposable = OfflineModeBlockMonitor.LIZLLL;
                if (disposable != null) {
                    disposable.dispose();
                }
            }

            @Override // X.InterfaceC19892912lg
            public final void LJIIIIZZ(InterfaceC20134313jW listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ = listener;
            }

            @Override // X.InterfaceC19892912lg
            public final void onRenderFirstFrame(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                reset(str);
            }

            @Override // X.InterfaceC19892912lg
            public final void reset(String str) {
                if (str != null) {
                    int i = OfflineModeBlockMonitor.LIZIZ;
                    OfflineModeBlockMonitor.LJ = str;
                    OfflineModeBlockMonitor.LIZ = 0L;
                    OfflineModeBlockMonitor.LIZIZ = 0;
                    Disposable disposable = OfflineModeBlockMonitor.LIZLLL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C20134613jZ.LIZ = 0;
                }
            }

            @Override // X.InterfaceC19892912lg
            public final void onPlayPrepare(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Intrinsics.checkNotNullParameter(this, "longBlockListener");
                C13WO.LIZ("PrepareMonitor onPlayPrepare");
                int i = C20134613jZ.LIZ;
                if (i == 0) {
                    C20134613jZ.LIZIZ = System.currentTimeMillis();
                } else if (i >= 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PrepareMonitor onPlayPrepare:prepare_count not render:");
                    sb.append(C20134613jZ.LIZ);
                    C13WO.LIZ(StringBuilderCache.release(sb));
                    if (System.currentTimeMillis() - C20134613jZ.LIZIZ >= PageSessionHandleDelay.DEFAULT) {
                        LJFF(BlockType.PrepareButNotRendered, true);
                    }
                }
                C20134613jZ.LIZ++;
                C13WO.LIZ("LoadMoreMonitor onPlayPrepare stop monitor");
                Disposable disposable = OfflineModeLoadMoreMonitor.LIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                int i2 = OfflineModeBlockMonitor.LIZIZ;
                OfflineModeBlockMonitor.LIZ = 0L;
                OfflineModeBlockMonitor.LIZIZ = 0;
                OfflineModeBlockMonitor.LIZ(str, this);
            }

            @Override // X.InterfaceC20134313jW
            public final void LJFF(BlockType blockType, boolean z2) {
                InterfaceC20134313jW interfaceC20134313jW;
                Intrinsics.checkNotNullParameter(blockType, "blockType");
                if ((C20133913jS.LIZ() || !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) && (interfaceC20134313jW = this.LIZ) != null) {
                    interfaceC20134313jW.LJFF(blockType, z2);
                }
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZJ(long j, String str, boolean z2) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                OfflineModeBlockMonitor.LIZIZ(str, j, this);
            }

            @Override // X.InterfaceC19892912lg
            public final void LJII(String str, boolean z2, boolean z3) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                int i = OfflineModeBlockMonitor.LIZIZ;
                Intrinsics.checkNotNullParameter(this, "longBlockListener");
                if (z2) {
                    System.currentTimeMillis();
                    OfflineModeBlockMonitor.LIZ(str, this);
                } else {
                    Disposable disposable = OfflineModeBlockMonitor.LIZLLL;
                    if (disposable == null) {
                        return;
                    }
                    disposable.dispose();
                }
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                aweme.getAid();
                Intrinsics.checkNotNullParameter(this, "longBlockListener");
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && (i2 - i) - 1 <= 0) {
                    LJFF(BlockType.AwemeFew, true);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_mode_feed_cache_insert_weak_net_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_mode_feed_cache_insert_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "each_chapter_share_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_prerender_preload_done_check", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_prerender_surface_valid_check", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pre_prepare_component_leak", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_data_context_handle_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_data_handle_dup_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_data_upload_positive", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_open_ip_detail_page_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_c2feed_interact_position", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) DetailPagePanelC2FeedUserInfoAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) DetailPagePanelC2FeedUserInfoAB.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_c2feed_user_info_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) DPPC2FeedFlowCancelExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) DPPC2FeedFlowCancelExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_flow_cancel_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        Lazy lazy = DoubleColumnStyleExperiment.LIZ;
        if (((Number) DoubleColumnStyleExperiment.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "global_vision_ui_style", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_fragment_pre_create", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("enable_action_mask_record_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C14GW c14gw = AdFeedGaussianBlurExperiment.LIZ;
        C14GW c14gw2 = (C14GW) aBManager.getValueSafely(true, "ad_feed_gaussian_blur_config", 31744, C14GW.class, c14gw);
        if (c14gw2 == null) {
            C14GW c14gw3 = AdFeedGaussianBlurExperiment.LIZ;
            return c14gw;
        }
        return c14gw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20169113p8 c20169113p8 = CheckExitAppFeedReplaceConfig.LIZ;
        C20169113p8 c20169113p82 = (C20169113p8) aBManager.getValueSafely(true, "check_exit_app_feed_replace_config", 31744, C20169113p8.class, c20169113p8);
        if (c20169113p82 == null) {
            C20169113p8 c20169113p83 = CheckExitAppFeedReplaceConfig.LIZ;
            return c20169113p8;
        }
        return c20169113p82;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (ClickVideoPreOptExperiment.LIZ().getEnable() && ClickVideoPreOptExperiment.LIZ().getCallCancelPreload()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        ClickVideoPreOptConfig clickVideoPreOptConfig = ClickVideoPreOptExperiment.LIZ;
        ClickVideoPreOptConfig clickVideoPreOptConfig2 = (ClickVideoPreOptConfig) aBManager.getValueSafely(true, "click_video_pre_render_opt", 31744, ClickVideoPreOptConfig.class, clickVideoPreOptConfig);
        if (clickVideoPreOptConfig2 != null) {
            return clickVideoPreOptConfig2;
        }
        return clickVideoPreOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (ClickVideoPreOptExperiment.LIZ().getEnable() && ClickVideoPreOptExperiment.LIZ().getJustForAwemeType0()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C0UY4 c0uy4 = DailyWeeklyAndRecommendGuideTagShowConfig.LIZ;
        C0UY4 c0uy42 = (C0UY4) aBManager.getValueSafely(true, "daily_weekly_and_recommend_guide_tag_show_config", 31744, C0UY4.class, c0uy4);
        if (c0uy42 == null) {
            C0UY4 c0uy43 = DailyWeeklyAndRecommendGuideTagShowConfig.LIZ;
            return c0uy4;
        }
        return c0uy42;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13EB c13eb = DolphinFeatureSetting.LIZ;
        C13EB c13eb2 = (C13EB) aBManager.getValueSafely(true, "dolphin_feature_setting", 31744, C13EB.class, c13eb);
        if (c13eb2 == null) {
            C13EB c13eb3 = DolphinFeatureSetting.LIZ;
            return c13eb;
        }
        return c13eb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_revert_anchor", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_revert_anchor", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_revert_bottom_bar", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_revert_bottom_bar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_dolphin_rerank_refactor_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20233913za c20233913za = FeedOnBackPressedContentOpt.LIZ;
        C20233913za c20233913za2 = (C20233913za) settingsManager.getValueSafely("feed_on_back_pressed_content_opt", C20233913za.class, c20233913za);
        if (c20233913za2 == null) {
            C20233913za c20233913za3 = FeedOnBackPressedContentOpt.LIZ;
            return c20233913za;
        }
        return c20233913za2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_refresh_no_request_return_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_refresh_toast_config", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_sky_light_fix_clean_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follow_page_skylight_live_preload_settings", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20187613s7 c20187613s7 = OfflineModeParamsExp.LIZ;
        C20187613s7 c20187613s72 = (C20187613s7) aBManager.getValueSafely(true, "offline_mode_params_change", 31744, C20187613s7.class, c20187613s7);
        if (c20187613s72 == null) {
            C20187613s7 c20187613s73 = OfflineModeParamsExp.LIZ;
            return c20187613s7;
        }
        return c20187613s72;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_controller_prerender_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20168813p5 c20168813p5 = RecommendFeedTimeoutExpConfig.LIZ;
        C20168813p5 c20168813p52 = (C20168813p5) aBManager.getValueSafely(true, "recommend_feed_time_out_exp_config", 31744, C20168813p5.class, c20168813p5);
        if (c20168813p52 == null) {
            C20168813p5 c20168813p53 = RecommendFeedTimeoutExpConfig.LIZ;
            return c20168813p5;
        }
        return c20168813p52;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = SkipFeedCacheDowngradeConfig.LIZ;
        return (C671280QEp[]) settingsManager.getValueSafely("skip_feed_cache_downgrade_config", C671280QEp[].class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        VideoPlaySafeCheckCache.VideoPlySafeCheckConfig videoPlySafeCheckConfig = VideoPlaySafeCheckCache.LIZ;
        VideoPlaySafeCheckCache.VideoPlySafeCheckConfig videoPlySafeCheckConfig2 = (VideoPlaySafeCheckCache.VideoPlySafeCheckConfig) aBManager.getValueSafely(true, "video_play_safe_check_cache", 31744, VideoPlaySafeCheckCache.VideoPlySafeCheckConfig.class, videoPlySafeCheckConfig);
        if (videoPlySafeCheckConfig2 == null) {
            VideoPlaySafeCheckCache.VideoPlySafeCheckConfig videoPlySafeCheckConfig3 = VideoPlaySafeCheckCache.LIZ;
            return videoPlySafeCheckConfig;
        }
        return videoPlySafeCheckConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (!((Boolean) XiGuaRelatedVideoBarDiversionExperiment.LIZJ.getValue()).booleanValue() && !XiGuaRelatedVideoBarDiversionExperiment.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_share_stoppreview_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "adapter_horizontal_black_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vertical_exceed_avoid_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = DynamicLightCheck.LIZ;
        final Looper looper = ((HandlerThread) DynamicLightCheck.LIZ.getValue()).getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.14AN
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message msg) {
                String aid;
                String desc;
                IVideoLuminanceService iVideoLuminanceServiceLIZLLL;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    Function1<? super C14AO, Unit> function1 = DynamicLightCheck.LIZJ;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dynamicLightCheck=====================,sourceId = ");
                    Aweme aweme = DynamicLightCheck.LJ;
                    View view = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(" , desc = ");
                    Aweme aweme2 = DynamicLightCheck.LJ;
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    log.d("DynamicLightCheck", StringBuilderCache.release(sb));
                    WeakReference<View> weakReference = DynamicLightCheck.LJFF;
                    if (weakReference != null) {
                        view = weakReference.get();
                    }
                    if (DynamicLightCheck.LJII == null) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoLuminanceService.class, false);
                        if (serviceFromMap != null) {
                            iVideoLuminanceServiceLIZLLL = (IVideoLuminanceService) serviceFromMap;
                        } else {
                            iVideoLuminanceServiceLIZLLL = VideoLuminanceService.LIZLLL();
                        }
                        DynamicLightCheck.LJII = iVideoLuminanceServiceLIZLLL;
                    }
                    IVideoLuminanceService iVideoLuminanceService = DynamicLightCheck.LJII;
                    if (iVideoLuminanceService != null) {
                        iVideoLuminanceService.LIZIZ(view, DynamicLightCheck.LJI, DynamicLightCheck.LIZ(), new ALambdaS924S0100000_40(function1, (Function1<? super C14AO, Unit>) 78));
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DynamicLightCheck$handler$2_invoke");
        return (C14AN) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) LandscapeGeneralSearchExperiment.LIZJ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_landscape", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "change_video_adapt_in_ai_video", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "restore_choose_first_feed_video_bitrate_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "play_buffer_time_report", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        JsonObject jsonObject = MusicCardConfig.LIZ;
        JsonObject jsonObject2 = (JsonObject) settingsManager.getValueSafely("music_card_config", JsonObject.class, jsonObject);
        if (jsonObject2 == null) {
            JsonObject jsonObject3 = MusicCardConfig.LIZ;
            return jsonObject;
        }
        return jsonObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20201013uH c20201013uH = FeedRecallControl.LIZ;
        C20201013uH c20201013uH2 = (C20201013uH) settingsManager.getValueSafely("feed_recall_config", C20201013uH.class, c20201013uH);
        if (c20201013uH2 == null) {
            C20201013uH c20201013uH3 = FeedRecallControl.LIZ;
            return c20201013uH;
        }
        return c20201013uH2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "familiar_recommend_show_entrance_score_threshold_digg", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "familiar_recommend_show_entrance_score_threshold_play_progress", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "familiar_recommend_show_entrance_score_threshold_share", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "daily_recommend_tag", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C143Y c143y = FollowSkylightAvatarSizeOptExp.LIZ;
        C143Y c143y2 = (C143Y) aBManager.getValueSafely(true, "follow_skylight_avatar", 31744, C143Y.class, c143y);
        if (c143y2 != null) {
            return c143y2;
        }
        return c143y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20035713Ku c20035713Ku = TabLandGuideBackHotSettings.LIZ;
        C20035713Ku c20035713Ku2 = (C20035713Ku) settingsManager.getValueSafely("tabland_guide_backhot_setting_config", C20035713Ku.class, c20035713Ku);
        if (c20035713Ku2 != null) {
            return c20035713Ku2;
        }
        return c20035713Ku;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C14FY c14fy = WeeklyRecommendPopupConfigSettings.LIZ;
        C14FY c14fy2 = (C14FY) settingsManager.getValueSafely("yumme_billborad_popup_schema_screen_data", C14FY.class, c14fy);
        if (c14fy2 != null) {
            return c14fy2;
        }
        return c14fy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follow_feed_skylight_manual_refresh_guide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "load_more_report_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fLIZJ = FeedSmartVolumeV2Exp.LIZ().LIZJ();
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf((int) (fLIZJ * FeedSmartVolumeManagerV2.LJIIIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fLIZ = FeedSmartVolumeV2Exp.LIZ().LIZ();
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf((int) (fLIZ * FeedSmartVolumeManagerV2.LJIIIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fLIZLLL = FeedSmartVolumeV2Exp.LIZ().LIZLLL();
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf((int) (fLIZLLL * FeedSmartVolumeManagerV2.LJIIIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fLIZIZ = FeedSmartVolumeV2Exp.LIZ().LIZIZ();
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf((int) (fLIZIZ * FeedSmartVolumeManagerV2.LJIIIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(FeedSmartVolumeManagerV2.LJIIIZ() * PlayerSettingCenter.getFeedSmartVolumeLowPower().LIZLLL()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(FeedSmartVolumeManagerV2.LJIIIZ() * PlayerSettingCenter.getFeedSmartVolumeLowPower().LJFF()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_home_back_need_filter_ad_type", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_home_back_need_filter_anti", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_home_back_need_has_consume_aweme", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "switch_to_next_in_sleep_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_co_play_watch_event_enter_from", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (AnonymousClass1483) SettingsManager.getInstance().getValueSafely("co_play_insert_aweme", AnonymousClass1483.class, EduAwemeSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xr_feed_share_log_open", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheSetting.LIZ.getClass();
        return Integer.valueOf(FollowFeedRefreshByCacheSetting.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (FollowFeedFakeRefresh.LIZJ() && C157500cE.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheSetting.LIZ.getClass();
        return Double.valueOf(FollowFeedRefreshByCacheSetting.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheSetting.LIZ.getClass();
        return Integer.valueOf(FollowFeedRefreshByCacheSetting.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheSetting.LIZ.getClass();
        return Integer.valueOf(FollowFeedRefreshByCacheSetting.LIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheSetting.LIZ.getClass();
        return Long.valueOf(FollowFeedRefreshByCacheSetting.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        FollowFeedRefreshByCacheV3Setting.LIZ.getClass();
        return Double.valueOf(((C202397141g) FollowFeedRefreshByCacheV3Setting.LIZJ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = FollowFeedFakeRefresh.LIZ;
        FollowFeedRefreshByCacheV3Setting.LIZ.getClass();
        return Boolean.valueOf(((C202397141g) FollowFeedRefreshByCacheV3Setting.LIZJ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (FollowFeedFakeRefresh.LIZIZ() && C01A9.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (FollowFeedFakeRefresh.LIZJ() && C01A9.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C202398141h c202398141h = FollowFeedRefreshByCacheSetting.LIZIZ;
        C202398141h c202398141h2 = (C202398141h) settingsManager.getValueSafely("follow_feed_manual_refresh_by_cache_setting", C202398141h.class, c202398141h);
        if (c202398141h2 == null) {
            FollowFeedRefreshByCacheSetting.LIZ.getClass();
            return c202398141h;
        }
        return c202398141h2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C202397141g c202397141g = FollowFeedRefreshByCacheV3Setting.LIZIZ;
        C202397141g c202397141g2 = (C202397141g) settingsManager.getValueSafely("follow_feed_manual_refresh_by_cache_v3_setting", C202397141g.class, c202397141g);
        if (c202397141g2 == null) {
            FollowFeedRefreshByCacheV3Setting.LIZ.getClass();
            return c202397141g;
        }
        return c202397141g2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "activity_finish_monitor_duration", 31744, 5000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_accessibility_adapt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = C2RecommendEntryAnimationExp.LIZ;
        boolean z = true;
        if (((Number) C2RecommendEntryAnimationExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_recommend_entry_animation", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = HomeDataVerifyRecommendSortListExp.LIZ;
        boolean z = true;
        if (((Number) HomeDataVerifyRecommendSortListExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_data_verify_recommend_sort_list", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "home_scroll_monitor_global_switch", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hp_tab_bar_skin_move_to_hamb", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C14HP c14hp = HomepageTabBarConfigSettings.LIZ;
        C14HP c14hp2 = (C14HP) settingsManager.getValueSafely("tabbar_config", C14HP.class, c14hp);
        if (c14hp2 == null) {
            C14HP c14hp3 = HomepageTabBarConfigSettings.LIZ;
            return c14hp;
        }
        return c14hp2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = HomepageTabNetOptAB.LIZ;
        boolean z = true;
        if ((((Number) HomepageTabNetOptAB.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_tab_net_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = HomepageTabOptAB.LIZ;
        boolean z = true;
        if ((((Number) HomepageTabOptAB.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_tab_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_relaunch_scene_adapt_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "hp_render_req_wait_timeout", 31744, 300L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_support_top_tab_select_indicator_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "home_bottom_skin_mem_leak_fix", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_bubble_strategy_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_dot_strategy_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_sidebar_entrance_badge_access_pz", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_tab_nita_view_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_hot_switch_edit_cache_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_tab_fragment_destroy_tab_callback", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tabland_back_component", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_right_tab_over_click", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "horizon_release_surface_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "horizon_wait_surface_to_play", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "horizon_video_super_resolution", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slides_use_surfaceview", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hot_spot_channel_player_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_push_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_skylight_first_show", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        Lazy lazy = HotSpotSkyLightEnterShow.LIZ;
        if (((Number) HotSpotSkyLightEnterShow.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_capsule_in_hotspot_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_sky_light_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_skylight_cache_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_byte_audio_duration_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_long_article_support", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_alpha_video_vibrate", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19909212oJ c19909212oJ = IMNetworkDowngradeSetting.LIZ;
        C19909212oJ c19909212oJ2 = (C19909212oJ) settingsManager.getValueSafely("im_network_downgrade_config", C19909212oJ.class, c19909212oJ);
        if (c19909212oJ2 != null) {
            return c19909212oJ2;
        }
        return c19909212oJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C19905212nf c19905212nf = IMPicUploadPreHeatExp.LIZ;
        C19905212nf c19905212nf2 = (C19905212nf) aBManager.getValueSafely(true, "im_pic_upload_pre_heat", 31744, C19905212nf.class, c19905212nf);
        if (c19905212nf2 != null) {
            return c19905212nf2;
        }
        return c19905212nf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) ImChatStorageCleanExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_chat_disk_manage", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_bullet_hunter_refactor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) ABIMByteAudioDurationOpt.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return C1282060jMH.LIZIZ(C1740710vI2.LIZJ(), (C1281970jM8) ImExceptionMonitor.LJIJI.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = CellMsgTypeBlackeListNormal.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "use_cell_black_msg_type_list_normal", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = CellMsgTypeBlackeListNormal.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = CellMsgTypeBlackeListPrecise.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "use_cell_black_msg_type_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = CellMsgTypeBlackeListPrecise.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (Map) SettingsManager.getInstance().getValueSafely("im_consecutive_chat_days_color_config_android", Map.class, ContinueChatTextColorSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C19903512nO c19903512nO = ImAbChatRoomScrollOptimizeV1.LIZ;
        C19903512nO c19903512nO2 = (C19903512nO) aBManager.getValueSafely(true, "im_ab_chat_room_scroll_fps_opt_v1", 31744, C19903512nO.class, c19903512nO);
        if (c19903512nO2 == null) {
            C19903512nO c19903512nO3 = ImAbChatRoomScrollOptimizeV1.LIZ;
            return c19903512nO;
        }
        return c19903512nO2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if ((((Number) ImCommentShareSetting.LIZ.getValue()).intValue() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if ((((Number) ImCommentShareSetting.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) ImEnterChatRipsOptExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_rips_start_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_open_push_guide_opt", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_social_effect_record_type", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (!ImVideoCycleCleanSettings.LIZIZ().LJ() && !ImVideoCycleCleanSettings.LIZIZ().LIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19903712nQ c19903712nQ = ImVideoCycleCleanSettings.LIZ;
        C19903712nQ c19903712nQ2 = (C19903712nQ) settingsManager.getValueSafely("im_video_upload_cycle_clean", C19903712nQ.class, c19903712nQ);
        if (c19903712nQ2 == null) {
            C19903712nQ c19903712nQ3 = ImVideoCycleCleanSettings.LIZ;
            return c19903712nQ;
        }
        return c19903712nQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) ABAudioKitRebuildSetting.LIZIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = StreakIconSetting.LIZIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_streak_icon_config", Map.class, map);
        if (map2 == null) {
            Map<String, Integer> map3 = StreakIconSetting.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = StreakTextColorSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_streak_text_color_config", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "juggle_cloud_pile_avoid_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String soundEffectId = ((KtvEffectDownloadConfig) KtvEffectDownloadSettings.LIZIZ.getValue()).getSoundEffectId();
        if (soundEffectId == null) {
            return "1093186";
        }
        return soundEffectId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20162113o0 c20162113o0 = CpuWatcherAB.LIZ;
        C20162113o0 c20162113o02 = (C20162113o0) aBManager.getValueSafely(true, "cpu_watcher_ab", 31744, C20162113o0.class, c20162113o0);
        if (c20162113o02 == null) {
            C20162113o0 c20162113o03 = CpuWatcherAB.LIZ;
            return c20162113o0;
        }
        return c20162113o02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (C20272014Dr) ABManager.getInstance().getValueSafely(true, "gc_watcher_task_ab", 31744, C20272014Dr.class, GcWatcherTaskAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20166613oj c20166613oj = MemoryWatcherAB.LIZ;
        C20166613oj c20166613oj2 = (C20166613oj) aBManager.getValueSafely(true, "memory_watcher_ab", 31744, C20166613oj.class, c20166613oj);
        if (c20166613oj2 == null) {
            C20166613oj c20166613oj3 = MemoryWatcherAB.LIZ;
            return c20166613oj;
        }
        return c20166613oj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "listen_feed_timing_new", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "listen_feed_experience_fix", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_feed_optimize_audio", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_feed_optimize_search", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "listen_aweme_large_font_adapt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_aweme_large_font_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_mid_listen_aweme_entry", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_mid_recommend", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_feed_shoot_style", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_feed_shoot_style", 31744, 0) != 4) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_feed_shoot_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_extend_scenes", 31744, 0) != 1 || !ListenAwemeABKt.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_title_change", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "listen_feed_use_disk_cache_unfinish_item", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "backgroud_play_support_collect_guide", 31744, 0) == 0 || !ListenAwemeABKt.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ShowProfileGuideAb.LIZ;
        ((Number) ShowProfileGuideAb.LIZIZ.getValue()).intValue();
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "backgroud_play_support_collect_guide", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (ListenAwemePlayRecordApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ListenAwemePlayRecordApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (ListenAwemeSkylightApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ListenAwemeSkylightApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterpolatorC699100RNp(0.39f, 0.575f, 0.565f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return new InterpolatorC699100RNp(0.215f, 0.61f, 0.355f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ListenAwemeSkylightApi.LIZ.getClass();
        ListenAwemeSkylightApi value = ListenAwemeSkylightApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_aweme_keep_speed", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_background_play_time", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ListenPreRenderVideoExperiments.LIZ;
        boolean z = true;
        if (((Number) ListenPreRenderVideoExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_pre_render_video", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ListenPreloadNextVideoExperiments.LIZ;
        boolean z = true;
        if (((Number) ListenPreloadNextVideoExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_preload_next_video", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ListenStrategyPreloadVideoExperiments.LIZ;
        boolean z = true;
        if (((Number) ListenStrategyPreloadVideoExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_strategy_preload_video", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ListenUseDPlayerExperiments.LIZ;
        boolean z = true;
        if (((Number) ListenUseDPlayerExperiments.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_use_dplayer", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_frame_layout_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "live_303_qcpx_show_delay_ab", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "live_304_qcpx_show_delay_ab", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BlackListSetting.BlackList blackList = BlackListSetting.LIZ;
        BlackListSetting.BlackList blackList2 = (BlackListSetting.BlackList) settingsManager.getValueSafely("location_system_float_guide_black_list_setting", BlackListSetting.BlackList.class, blackList);
        if (blackList2 != null) {
            return blackList2;
        }
        return blackList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_feed_auto_rotate_guide", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_fold_rotate_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "smart_exit_back_time_threshold_ms", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mp_feed_anchor_double_line", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = AITrainExperiment.LIZ;
        return (AITrainExperiment.AITrainModel) aBManager.getValueSafely(true, "client_ai_train", 31744, AITrainExperiment.AITrainModel.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_load_more_check_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SmartOHROptExperiment.LIZ;
        return (OHROptimizationConfig) aBManager.getValueSafely(false, "ohr_optimization", 31744, OHROptimizationConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartCommentPreloadTrainService.class, false);
        if (serviceFromMap != null) {
            return (SmartCommentPreloadTrainService) serviceFromMap;
        }
        return SmartCommentPreloadTrainServiceImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartProfilePreloadTrainService.class, false);
        if (serviceFromMap != null) {
            return (SmartProfilePreloadTrainService) serviceFromMap;
        }
        return SmartProfilePreloadTrainServiceImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartTrainService.class, false);
        if (serviceFromMap != null) {
            return (SmartTrainService) serviceFromMap;
        }
        return SmartTrainServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartVirtualPreloadTrainService.class, false);
        if (serviceFromMap != null) {
            return (SmartVirtualPreloadTrainService) serviceFromMap;
        }
        return SmartVirtualPreloadTrainServiceImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C030G[] c030gArr = SmartFeatureReportExperiment.LIZ;
        C030G[] c030gArr2 = (C030G[]) settingsManager.getValueSafely("awareness_feature_report_config", C030G[].class, c030gArr);
        if (c030gArr2 == null) {
            C030G[] c030gArr3 = SmartFeatureReportExperiment.LIZ;
            return c030gArr;
        }
        return c030gArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "learning_new_feed_chunk", 31744, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$650(kotlin.jvm.internal.AFLambdaS338S0000000_40 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.ab.AITrainExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.ml.ab.AITrainExperiment$AITrainModel r0 = (com.ss.android.ugc.aweme.ml.ab.AITrainExperiment.AITrainModel) r0
            if (r0 == 0) goto L16
            boolean r1 = r0.getEnabled()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS338S0000000_40.invoke$650(kotlin.jvm.internal.AFLambdaS338S0000000_40):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = JXBrandExposeFeatureExp.LIZ;
        boolean z = true;
        if (((Number) JXBrandExposeFeatureExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_brand_expose_mob", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = MLChannelCardClickGuideEnable.LIZ;
        boolean z = true;
        if (((Number) MLChannelCardClickGuideEnable.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_card_click_guide_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C959270axe c959270axe = MLLocalForceInsertExp.LIZIZ;
        C959270axe c959270axe2 = (C959270axe) aBManager.getValueSafely(true, "ml_channel_jx_ug_force_insert", 31744, C959270axe.class, c959270axe);
        if (c959270axe2 != null) {
            return c959270axe2;
        }
        return c959270axe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "learning_feed_video_volume_set", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_first_banner_show_cnt_max", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = MLVideoBannerMultiEnable.LIZ;
        boolean z = true;
        if (((Number) MLVideoBannerMultiEnable.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_banner_multi_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "select_contract_tag_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_music_player_async", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "mute_hot_launch_time_interval", 31744, 3600L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cold_start_applog_delay_opt_switch", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 1, 1, null, 8));
        return c1292890jdk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("no_network_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "carrier_speed_limit_report", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (ThreadConfigSetApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("http://set-thread-config/").create(ThreadConfigSetApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C14GA c14ga = NoticeApiUseCache.LIZ;
        C14GA c14ga2 = (C14GA) settingsManager.getValueSafely("awemenotice_api_cache", C14GA.class, c14ga);
        if (c14ga2 == null) {
            C14GA c14ga3 = NoticeApiUseCache.LIZ;
            return c14ga;
        }
        return c14ga2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "nunki_config_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_feed_photos_preload_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) C2FeedPhotosPreloadOpt.LIZ.getValue()).intValue() < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = DPlayerResumeCheckExp.LIZ;
        boolean z = true;
        if (((Number) DPlayerResumeCheckExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dplayer_resume_check_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_window_call_back_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_tools_dynamic_payload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_edit_refresh_payload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) FeedPaymentPreviewAutoOpenPageOptAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) FeedPaymentPreviewAutoOpenPageOptAB.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preview_charge_auto_open_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "meta_data_store_plan_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "meta_data_store_plan_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ocr_info_check_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "client_ocr_pile_avoid_no_video_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (PlayerDelaySettingResponse.LIZ.getValue().intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Keva kevaLIZJ = PlayerLaunchOpt.LIZJ();
        PlayerDelaySettingResponse.LIZ.getClass();
        return Boolean.valueOf(kevaLIZJ.getBoolean("key_player_delay_setting_response_result", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int iIntValue = PlayerLibLoadOpt.LIZ.getValue().intValue();
        int i = PlayerLibLoadOpt.LIZJ;
        if ((iIntValue & i) == i) {
            ISimPlayerService.Companion.get().preloadPlayerLib();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        PlayerJatoExpKt.LIZIZ(get$arr$(741));
        PlayerJatoExpKt.LIZIZ(AFLambdaS325S0000000_27.get$arr$(1329));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (C01QE) ABManager.getInstance().getValueSafely(true, "player_page_enable_surface_view", 31744, C01QE.class, EnableSurfaceViewExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_prerender_scroll_unlimit_range", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) SeriesPaymentLogoStyleExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_payment_logo_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) SeriesTabAutoLandingExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_tab_auto_landing", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) SeriesTabAutoLandingGlobalExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_tab_auto_landing_global", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        Lazy lazy = SeriesTabRevisitInsertExperiment.LIZ;
        if (((Number) SeriesTabRevisitInsertExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "series_tab_revist_insert", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return (PlayletCustomPushApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletCustomPushApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) PlayletBottomBarEnterOptExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_bottom_bar_enter_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String strLJI = ((PortraitCenterService) PluginSolariaManager.LIZIZ.getValue()).LJI("live.plugin_performance_opt", "recharge_consume_amt_d30_avg_layer_byda_v1");
        if (strLJI == null) {
            strLJI = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return Integer.valueOf(Integer.parseInt(strLJI));
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String strLJI = ((PortraitCenterService) PluginSolariaManager.LIZIZ.getValue()).LJI("live.plugin_performance_opt", "watch_activeness_l1");
        if (strLJI == null) {
            strLJI = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return Integer.valueOf(Integer.parseInt(strLJI));
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(Keva.getRepo("anchor_data_keva").getBoolean("poi_entry_hide", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20154013mh c20154013mh = BlockReliefAiAB.LIZ;
        C20154013mh c20154013mh2 = (C20154013mh) aBManager.getValueSafely(true, "block_relief_strategy_ai", 31744, C20154013mh.class, c20154013mh);
        if (c20154013mh2 == null) {
            C20154013mh c20154013mh3 = BlockReliefAiAB.LIZ;
            return c20154013mh;
        }
        return c20154013mh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20154113mi c20154113mi = BlockReliefShakeAB.LIZ;
        C20154113mi c20154113mi2 = (C20154113mi) aBManager.getValueSafely(true, "block_relief_strategy_shake", 31744, C20154113mi.class, c20154113mi);
        if (c20154113mi2 == null) {
            C20154113mi c20154113mi3 = BlockReliefShakeAB.LIZ;
            return c20154113mi;
        }
        return c20154113mi2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_more_entrance_listen_feed", 31744, 1) != 1 || !ListenAwemeABKt.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "show_more_entrance_listen_feed", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "timing_manager_config_delay", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "perf_fix_multi_pack_switch_switch", 31744, -1.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20024013Gh c20024013Gh = HotsoonVideoInnerFeedReRankAb.LIZ;
        C20024013Gh c20024013Gh2 = (C20024013Gh) aBManager.getValueSafely(true, "hts_inner_feed_ad_pitaya_re_rank_client", 31744, C20024013Gh.class, c20024013Gh);
        if (c20024013Gh2 == null) {
            C20024013Gh c20024013Gh3 = HotsoonVideoInnerFeedReRankAb.LIZ;
            return c20024013Gh;
        }
        return c20024013Gh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20024013Gh c20024013Gh = HotsoonVideoOutFeedReRankAb.LIZ;
        C20024013Gh c20024013Gh2 = (C20024013Gh) aBManager.getValueSafely(true, "hts_feed_ad_pitaya_re_rank_client", 31744, C20024013Gh.class, c20024013Gh);
        if (c20024013Gh2 == null) {
            C20024013Gh c20024013Gh3 = HotsoonVideoOutFeedReRankAb.LIZ;
            return c20024013Gh;
        }
        return c20024013Gh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C20024213Gj c20024213Gj = LiveWebcastFeedReRankAb.LIZ;
        C20024213Gj c20024213Gj2 = (C20024213Gj) aBManager.getValueSafely(true, "webcast_feed_ad_pitaya_re_rank_client", 31744, C20024213Gj.class, c20024213Gj);
        if (c20024213Gj2 == null) {
            C20024213Gj c20024213Gj3 = LiveWebcastFeedReRankAb.LIZ;
            return c20024213Gj;
        }
        return c20024213Gj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C13FC c13fc = AdSearchPitayaReRankClientAB.LIZ;
        C13FC c13fc2 = (C13FC) aBManager.getValueSafely(true, "search_feed_ad_pitaya_re_rank_client", 31744, C13FC.class, c13fc);
        if (c13fc2 == null) {
            C13FC c13fc3 = AdSearchPitayaReRankClientAB.LIZ;
            return c13fc;
        }
        return c13fc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixInFeedRankDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixOutFeedRankDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixInFeedRankDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixOutFeedRankDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "replay_screen_record_max_time_exp", 31744, 30000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Gson gson = GsonUtil.getGson();
        Lazy lazy = SearchSynthesisBlockOpenAppSettings.LIZ;
        return (C2218261Bl7) GsonProtectorUtils.fromJson(gson, "{\n    \"enable\": true,\n    \"white_scheme\": [\n        \"awemeobserver://\",\"aweme://\",\"sslocal://\",\"localsdk://\",\"bytedance://\",\"jsbridge://\"\n    ],\n    \"alert\": {\n        \"title\": \"温馨提示\",\n        \"msg\": \"因为页面中部分功能目前会引导您跳出抖音app进入下载或其他页面，请确认是否继续跳出\",\n        \"cancel_text\": \"不跳出\",\n        \"ok_text\": \"继续跳出\"\n    }\n}", C2218261Bl7.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) GroupBuySearchBoxWordRenderPriorityExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) GroupBuySearchBoxWordRenderPriorityExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "group_buy_search_box_word_render_priority", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (SearchVisionTagAnimMemoryLeakExp.LIZ() != 1 && SearchVisionTagAnimMemoryLeakExp.LIZ() != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (SearchVisionTagAnimMemoryLeakExp.LIZ() != 2 && SearchVisionTagAnimMemoryLeakExp.LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_vision_tag_anim_memory_leak", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_push_setting_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C19898612mb c19898612mb = (C19898612mb) ChapterSynchronousExperiment.LIZIZ.getValue();
        if (c19898612mb != null) {
            return Integer.valueOf(c19898612mb.LIZ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C19898612mb c19898612mb = (C19898612mb) ChapterSynchronousExperiment.LIZIZ.getValue();
        if (c19898612mb != null) {
            return Integer.valueOf(c19898612mb.LIZIZ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "anchors_permission_check_timeout_experiment", 31744, 10L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "replay_cache_entrance_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(C01VX.LIZ().getConfig().getSimPlayerConfig().perfEventEnabledInPlayRequest());
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(SimKitService.INSTANCE().getConfig().getSimPlayerConfig().perfEventEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ICommonConfig commonConfig;
        ISimKitConfig config = SimKitService.INSTANCE().getConfig();
        if (config != null && (commonConfig = config.getCommonConfig()) != null) {
            return commonConfig.getSuperResolutionStrategyConfigV2();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_cache_mem_size_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_list_cache_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_preload_keva_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_smart_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_smart_preload_result_useful", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_vh_deserialize_mob_params_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "global_popup_page_ready_timer", 31744, 10L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_page_back_intercept_unified", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "edit_page_back_intercept_min_stand_time_sec", 31744, 5L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "shoot_edit_page_back_intercept_enhance", 31744, false) || !EditPageBackBubbleLogicUnified.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "detail_launch_delay_report_time", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ak_check_for_resume", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_smart_audio_volume_adjuster", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_smart_volume_balance_loudness", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_url_add_params_use_cache", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        C19891512lS c19891512lS = PlayerExtAppLogExp.LIZ;
        C19891512lS c19891512lS2 = (C19891512lS) aBManager.getValueSafely(true, "player_ext_app_log", 31744, C19891512lS.class, c19891512lS);
        if (c19891512lS2 == null) {
            C19891512lS c19891512lS3 = PlayerExtAppLogExp.LIZ;
            return c19891512lS;
        }
        return c19891512lS2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prerender_without_surface_opt_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_view_width_nearest_parser", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_view_width_nearest_parser", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_cover_preload_after_cold_first", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp.LIZ;
        return (JsonArray) aBManager.getValueSafely(true, "multidimensional_bitrate_filter_config_additional", 31744, JsonArray.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp2.LIZ;
        return (JsonArray) aBManager.getValueSafely(true, "multidimensional_bitrate_filter_config_additional2", 31744, JsonArray.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp3.LIZ;
        return (JsonArray) aBManager.getValueSafely(true, "multidimensional_bitrate_filter_config_additional3", 31744, JsonArray.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = DimensionBitrateFilterAdditionalConfigExp4.LIZ;
        return (JsonArray) aBManager.getValueSafely(true, "multidimensional_bitrate_filter_config_additional4", 31744, JsonArray.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$882(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_audio_forward_fix_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$883(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_audio_forward_fix_v2_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$884(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_disable_player_recreate_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$885(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_disable_player_recreate_experiment_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$886(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_play_resume_never_prepare_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$887(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_player_callback_prior_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$888(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_player_config_force_hw_decode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$889(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_player_config_shrink", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$890(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_precreate_decoder_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$891(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_boot_pre_create_forbid_listener", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$892(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_prerender_by_surface_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$893(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_cookie_lazy_get_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$894(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        SmartPredictPrerenderConfig smartPredictPrerenderConfig = SmartPredictPrerenderExperiment.LIZIZ;
        SmartPredictPrerenderConfig smartPredictPrerenderConfig2 = (SmartPredictPrerenderConfig) aBManager.getValueSafely(true, "smart_predict_prerender_experiment", 31744, SmartPredictPrerenderConfig.class, smartPredictPrerenderConfig);
        if (smartPredictPrerenderConfig2 == null) {
            SmartPredictPrerenderExperiment.LIZ.getClass();
            return smartPredictPrerenderConfig;
        }
        return smartPredictPrerenderConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$895(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ABManager aBManager = ABManager.getInstance();
        SmartPredictPrerenderConfigV2 smartPredictPrerenderConfigV2 = SmartPredictPrerenderExperimentV2.LIZIZ;
        SmartPredictPrerenderConfigV2 smartPredictPrerenderConfigV22 = (SmartPredictPrerenderConfigV2) aBManager.getValueSafely(true, "smart_predict_prerender_experiment_v2", 31744, SmartPredictPrerenderConfigV2.class, smartPredictPrerenderConfigV2);
        if (smartPredictPrerenderConfigV22 == null) {
            SmartPredictPrerenderExperimentV2.LIZ.getClass();
            return smartPredictPrerenderConfigV2;
        }
        return smartPredictPrerenderConfigV22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$898(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (((Number) WatchLaterEntranceInChannel.LJFF.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$899(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Boolean) WatchLaterEntranceInChannel.LIZ.getValue()).booleanValue() && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$900(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Number) WatchLaterEntranceInChannel.LJFF.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$901(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Boolean) WatchLaterEntranceInChannel.LIZIZ.getValue()).booleanValue() && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$903(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "watch_later_enable_in_related_video_page", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$904(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Boolean) WatchLaterEntranceInRelatedVideo.LIZ.getValue()).booleanValue() && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$905(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "watch_later_enable_in_related_video_page", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$906(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (((Boolean) WatchLaterEntranceInRelatedVideo.LIZIZ.getValue()).booleanValue() && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$920(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_opt_count_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$921(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_opt_recommend_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$922(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_opt_register_time_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$923(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "flow_pre_silent_auth_expire_threshold", 31744, 3600000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$924(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_page_generic_effect_slide_effect_hots_count", 31744, 120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$925(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_slide_slip_apply_animal_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$926(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_slide_slip_pre_download_count_left", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$927(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_slide_slip_pre_download_count_right", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return Integer.valueOf(((Keva) ThreadPoolConfig.LIZIZ.getValue()).getInt("thread_pool_group_config", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ThreadPoolDetailConfig.LIZ;
        return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(1, ((Number) ThreadPoolDetailConfig.LIZIZ.getValue()).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int i = 30050100;
        int i2 = ((Keva) ThreadPoolConfig.LIZIZ.getValue()).getInt("thread_pool_detail_config", 30050100);
        if (i2 != 0) {
            i = i2;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.add(AFLambdaS398S0000000_40.get$arr$(18));
        concurrentHashSet.add(AFLambdaS398S0000000_40.get$arr$(19));
        concurrentHashSet.add(AFLambdaS398S0000000_40.get$arr$(20));
        return concurrentHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C13G7[]{new C13G7<ORIGIN_MODEL>() { // from class: X.13G2
            @Override // X.C13G7
            public final void LIZIZ(C13GA<ORIGIN_MODEL> chain, C13GI<ORIGIN_MODEL> c13gi) {
                List<BaseRankModel<?>> listTakeLast;
                Intrinsics.checkNotNullParameter(chain, "chain");
                List listLIZ = C13GS.LIZ(chain.LJ.LIZ);
                if (!listLIZ.isEmpty()) {
                    C13G5<ORIGIN_MODEL> c13g5 = chain.LJ;
                    List<BaseRankModel<?>> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
                    c13g5.getClass();
                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                    c13g5.LIZ = mutableList;
                    C13G5<ORIGIN_MODEL> c13g52 = chain.LJ;
                    if (c13g52.LIZJ.LJFF <= 0) {
                        listTakeLast = c13g52.LIZ;
                    } else {
                        Iterator<BaseRankModel<?>> it = c13g52.LIZ.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().getFeedActionData().optLong("show_time", -1L) <= 0) {
                                    if (i >= 0) {
                                        C13G5<ORIGIN_MODEL> c13g53 = chain.LJ;
                                        if (i <= c13g53.LIZJ.LJFF) {
                                            listTakeLast = c13g53.LIZ;
                                        }
                                    }
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        List<BaseRankModel<?>> list = chain.LJ.LIZ;
                        listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, (list.size() - i) + chain.LJ.LIZJ.LJFF);
                    }
                    Intrinsics.checkNotNullParameter(listTakeLast, "<set-?>");
                    c13g52.LIZIZ = listTakeLast;
                    chain.LIZ(c13gi);
                    return;
                }
                if (c13gi == null) {
                    return;
                }
                Exception exc = new Exception("prepareData Failed");
                C13GU c13gu = this.LIZ;
                c13gu.LIZJ = "prepareData Failed";
                c13gi.LIZIZ(exc, chain, c13gu);
            }
        }, new C13G7<ORIGIN_MODEL>() { // from class: X.13Fz
            public long LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0254  */
            @Override // X.C13G7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C13GA<ORIGIN_MODEL> r24, X.C13GI<ORIGIN_MODEL> r25) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 962
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20023213Fz.LIZIZ(X.13GA, X.13GI):void");
            }
        }, new C13G7<ORIGIN_MODEL>() { // from class: X.13G3
            public final boolean LIZIZ = false;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [X.13GF] */
            /* JADX WARN: Type inference failed for: r0v8, types: [X.13G8] */
            @Override // X.C13G7
            public final void LIZIZ(final C13GA<ORIGIN_MODEL> chain, final C13GI<ORIGIN_MODEL> c13gi) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13EO c13eo = chain.LJFF.LJ;
                chain.LJ.LJII = System.currentTimeMillis();
                if (c13eo != 0) {
                    boolean z = this.LIZIZ;
                    if (z) {
                        c13eo.LIZJ(chain.LJ, new InterfaceC938120aPX() { // from class: X.13G8
                            @Override // X.InterfaceC938120aPX
                            public final void LIZ(JsonObject result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                C13G5<ORIGIN_MODEL> c13g5 = chain.LJ;
                                c13g5.getClass();
                                c13g5.LIZLLL = result;
                                chain.LIZ(c13gi);
                            }

                            @Override // X.InterfaceC938120aPX
                            public final void onFailed(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                C13GI c13gi2 = c13gi;
                                if (c13gi2 != null) {
                                    C13GA c13ga = chain;
                                    C13GU c13gu = this.LIZ.LIZ;
                                    c13gu.LIZJ = e.getMessage();
                                    c13gi2.LIZIZ(e, c13ga, c13gu);
                                }
                            }
                        });
                        return;
                    }
                    if (z) {
                        return;
                    }
                    C13G5<ORIGIN_MODEL> c13g5 = chain.LJ;
                    String str = c13g5.LJIIL.LJIIIIZZ;
                    C13EQ c13eq = new C13EQ();
                    c13eq.LIZ = str;
                    JSONObject jSONObject = c13g5.LJIIIZ;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    c13eo.LIZIZ(c13eq, jSONObject, new InterfaceC938120aPX() { // from class: X.13GF
                        @Override // X.InterfaceC938120aPX
                        public final void LIZ(JsonObject result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            C13G5<ORIGIN_MODEL> c13g52 = chain.LJ;
                            c13g52.getClass();
                            c13g52.LIZLLL = result;
                            chain.LIZ(c13gi);
                        }

                        @Override // X.InterfaceC938120aPX
                        public final void onFailed(Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C13GI c13gi2 = c13gi;
                            if (c13gi2 != null) {
                                C13GA c13ga = chain;
                                C13GU c13gu = this.LIZ.LIZ;
                                c13gu.LIZJ = e.getMessage();
                                c13gi2.LIZIZ(e, c13ga, c13gu);
                            }
                        }
                    });
                    return;
                }
                if (c13gi == null) {
                    return;
                }
                Exception exc = new Exception("taskDepend is null");
                C13GU c13gu = this.LIZ;
                c13gu.LIZ = "start_request_failed";
                c13gu.LIZJ = "taskDepend is null";
                c13gi.LIZIZ(exc, chain, c13gu);
            }
        }, new C13G7<ORIGIN_MODEL>() { // from class: X.13G0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:210:0x04dd  */
            /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v4, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r9v7 */
            /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v9, types: [java.util.ArrayList] */
            @Override // X.C13G7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C13GA<ORIGIN_MODEL> r37, X.C13GI<ORIGIN_MODEL> r38) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1427
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13G0.LIZIZ(X.13GA, X.13GI):void");
            }
        }, new C13G7<ORIGIN_MODEL>() { // from class: X.13G4
            @Override // X.C13G7
            public final void LIZIZ(C13GA<ORIGIN_MODEL> chain, C13GI<ORIGIN_MODEL> c13gi) throws JSONException {
                Intrinsics.checkNotNullParameter(chain, "chain");
                if ((!chain.LJ.LJ.isEmpty()) || chain.LJ.LJIIJ != null) {
                    chain.LJ.LJI = true;
                }
                JSONObject jSONObject = new JSONObject();
                Map<String, String> map = chain.LJ.LJIIJJI;
                if (map != null) {
                    ExtensionsKt.putAll(jSONObject, map);
                }
                jSONObject.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                jSONObject.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                jSONObject.put(Constants.APP_ID, chain.LJFF.LJII);
                C13G5<ORIGIN_MODEL> c13g5 = chain.LJ;
                if (c13g5.LJFF) {
                    if (c13gi != null) {
                        Exception exc = new Exception("Task is cancel.");
                        C13GU c13gu = this.LIZ;
                        c13gu.LIZIZ = "Task is cancel.";
                        c13gi.LIZIZ(exc, chain, c13gu);
                        return;
                    }
                    return;
                }
                if (c13g5.LJI) {
                    if (c13gi != null) {
                        c13gi.LIZ(chain);
                    }
                    if (chain.LJ.LJ.isEmpty()) {
                        jSONObject.put("cur_index", chain.LJ.LJIIIIZZ);
                    }
                    C13GK<ORIGIN_MODEL> c13gk = chain.LJFF.LIZLLL;
                    if (c13gk == null) {
                        return;
                    }
                    String str = chain.LJ.LJIIL.LJIILJJIL;
                    jSONObject.put("status", "start_replace_item");
                    jSONObject.put("message", "请求结果重排");
                    c13gk.onEventV3(str, jSONObject);
                    return;
                }
                if (c13gi == null) {
                    return;
                }
                Exception exc2 = new Exception("Unknown Exception.");
                C13GU c13gu2 = this.LIZ;
                c13gu2.LIZJ = "Unknown Exception.";
                c13gi.LIZIZ(exc2, chain, c13gu2);
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = C2PreviewEntryMoveGuideExp.LIZ;
            return (C14HV) aBManager.getValueSafely(true, "c2_feed_bottom_move_guide_config", 31744, C14HV.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.ex.C2PreviewEntryMoveGuideExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = C2PreviewEntryMoveGuideExp.LIZ;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!((Boolean) C2RecommendPreRenderAb.LIZLLL.getValue()).booleanValue()) {
            return Boolean.FALSE;
        }
        if (C2RecommendPreRenderAb.LIZJ() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C13DT c13dt = CommerceClientCtrModelAB.LIZ;
            C13DT c13dt2 = (C13DT) aBManager.getValueSafely(true, "commerce_client_ctr_model", 31744, C13DT.class, c13dt);
            if (c13dt2 == null) {
                C13DT c13dt3 = CommerceClientCtrModelAB.LIZ;
                return c13dt;
            }
            return c13dt2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.ab.CommerceClientCtrModelAB$configData$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C13DT c13dt4 = CommerceClientCtrModelAB.LIZ;
            return CommerceClientCtrModelAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_play", "video_play_finish", "like", "post_comment", "share_video", "follow", "enter_personal_detail", "enter_music_detail", "click_comment_button", "click_more_button", "enter_tag_detail", "real_time_play", "realtime_click", "livesdk_live_play", "anchor_entrance_click", "favourite_video", "bottom_bar_click", "product_entrance_click", "follow_cancel", "live_end"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        AdPitayaReRankClientAb.LIZ.getClass();
        AdPitayaReRankClientAbModel adPitayaReRankClientAbModel = AdPitayaReRankClientAb.LIZIZ;
        AdPitayaReRankClientAbModel adPitayaReRankClientAbModel2 = (AdPitayaReRankClientAbModel) iABParcelWrapperServiceLIZ.LIZIZ(false, AdPitayaReRankClientAb.class, AdPitayaReRankClientAbModel.class, adPitayaReRankClientAbModel);
        if (adPitayaReRankClientAbModel2 == null && (adPitayaReRankClientAbModel2 = (AdPitayaReRankClientAbModel) ABManager.getInstance().getValueSafely(true, "feed_ad_pitaya_re_rank_client", 31744, AdPitayaReRankClientAbModel.class, adPitayaReRankClientAbModel)) == null) {
            return adPitayaReRankClientAbModel;
        }
        return adPitayaReRankClientAbModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        XiaoyiRecommendDonationConfig.RecommendConfig recommendConfig = (XiaoyiRecommendDonationConfig.RecommendConfig) ABManager.getInstance().getValueSafely(true, "xiaoyi_donation_recommend_config", 31744, XiaoyiRecommendDonationConfig.RecommendConfig.class, XiaoyiRecommendDonationConfig.LIZ);
        if (recommendConfig == null) {
            return new XiaoyiRecommendDonationConfig.RecommendConfig(21600000L, 1, 8);
        }
        return recommendConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig feedAnchorDetailHunterPreloadConfig = (FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig) ABManager.getInstance().getValueSafely(true, "feed_anchor_detail_hunter_preload_enable", 31744, FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig.class, FeedAnchorDetailHunterPreloadEnable.LIZIZ);
            if (feedAnchorDetailHunterPreloadConfig == null) {
                FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig feedAnchorDetailHunterPreloadConfig2 = FeedAnchorDetailHunterPreloadEnable.LIZ;
                return FeedAnchorDetailHunterPreloadEnable.LIZ;
            }
            return feedAnchorDetailHunterPreloadConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.exp1.FeedAnchorDetailHunterPreloadEnable$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig feedAnchorDetailHunterPreloadConfig3 = FeedAnchorDetailHunterPreloadEnable.LIZ;
            return FeedAnchorDetailHunterPreloadEnable.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if (FeedOnBackPressedContentOpt.LIZ().LIZLLL() > 0 && FeedOnBackPressedContentOpt.LIZ().LIZIZ() >= 0 && FeedOnBackPressedContentOpt.LIZ().LIZ() >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C20234813zj c20234813zj = (C20234813zj) ABManager.getInstance().getValueSafely(true, "feed_refresh_no_request", 31744, C20234813zj.class, FeedRefreshNoRequestExp.LIZ);
        if (c20234813zj == null) {
            return new C20234813zj(0, new Integer[]{0}, new Integer[]{2400}, 300, 0, 2400);
        }
        return c20234813zj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            return (C20222713xm) ABManager.getInstance().getValueSafely(true, "follow_live_bubble_insert_unbind_config", 31744, C20222713xm.class, FollowLiveBubbleInsertUnbindExp.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.FollowLiveBubbleInsertUnbindExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return FollowLiveBubbleInsertUnbindExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = LandscapeGeneralSearchExperiment.LIZJ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        TabLandGuideSettings.LIZ.getClass();
        TabLandSettingConfig tabLandSettingConfig = TabLandGuideSettings.LIZIZ;
        TabLandSettingConfig tabLandSettingConfig2 = (TabLandSettingConfig) iABParcelWrapperServiceLIZ.LIZIZ(true, TabLandGuideSettings.class, TabLandSettingConfig.class, tabLandSettingConfig);
        if (tabLandSettingConfig2 == null && (tabLandSettingConfig2 = (TabLandSettingConfig) SettingsManager.getInstance().getValueSafely("tabland_guide_setting_config", TabLandSettingConfig.class, tabLandSettingConfig)) == null) {
            return tabLandSettingConfig;
        }
        return tabLandSettingConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setDuration(1300L);
        valueAnimatorOfFloat.setInterpolator(new C1383480lzr());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.143O
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Iterator<C143N> it2 = SkyLightLiveAnimHelper.LIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LJJIJLIJ(it.getAnimatedFraction());
                }
            }
        });
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.mutableListOf(C202405141o.LJFF, C202393141c.LJFF, C202407141q.LJFF), new AComparatorS818S0100000_40(AFLambdaS454S0000000_40.get$arr$(4), 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fFloatValue;
        Float floatOrNull;
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        String strLJJIFFI = FeedSmartVolumeV2Exp.LIZ().LJJIFFI();
        if (strLJJIFFI == null) {
            strLJJIFFI = "client.boot_volume_strategy";
        }
        String strLJIILLIIL = FeedSmartVolumeV2Exp.LIZ().LJIILLIIL();
        if (strLJIILLIIL == null) {
            strLJIILLIIL = "adjust_volume_avg_7_days";
        }
        String strLJI = portraitCenterServiceLIZ.LJI(strLJJIFFI, strLJIILLIIL);
        if (strLJI != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strLJI)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        return Float.valueOf(fFloatValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float fFloatValue;
        Float floatOrNull;
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        String strLJJIFFI = FeedSmartVolumeV2Exp.LIZ().LJJIFFI();
        if (strLJJIFFI == null) {
            strLJJIFFI = "client.boot_volume_strategy";
        }
        String strLJJI = FeedSmartVolumeV2Exp.LIZ().LJJI();
        if (strLJJI == null) {
            strLJJI = "adjust_volume_stddev_7_days";
        }
        String strLJI = portraitCenterServiceLIZ.LJI(strLJJIFFI, strLJJI);
        if (strLJI != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strLJI)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        return Float.valueOf(fFloatValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C382450EsK[] c382450EsKArrLIZ;
        AnonymousClass1483 anonymousClass1483 = (AnonymousClass1483) EduAwemeSetting.LIZIZ.getValue();
        if (anonymousClass1483 != null) {
            c382450EsKArrLIZ = anonymousClass1483.LIZ();
        } else {
            c382450EsKArrLIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        if (c382450EsKArrLIZ != null) {
            for (C382450EsK c382450EsK : c382450EsKArrLIZ) {
                arrayList.add(c382450EsK);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int iLIZIZ;
        if (FollowFeedFakeRefresh.LIZIZ()) {
            FollowFeedRefreshByCacheV3Setting.LIZ.getClass();
            iLIZIZ = ((C202397141g) FollowFeedRefreshByCacheV3Setting.LIZJ.getValue()).LIZ();
        } else {
            FollowFeedRefreshByCacheSetting.LIZ.getClass();
            iLIZIZ = FollowFeedRefreshByCacheSetting.LIZ().LIZIZ();
        }
        return Integer.valueOf(iLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        FastLoaderManager fastLoaderManager = FastLoaderManager.INSTANCE;
        C20292914Ls c20292914Ls = HangoutFeedApi.LIZIZ;
        fastLoaderManager.getClass();
        return (HangoutFeedApi.RealApi) iBuilderCreateBuilder.addInterceptor(FastLoaderManager.LIZ(c20292914Ls)).build().create(HangoutFeedApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        if (RedPointOptExperiment.LIZ()) {
            FollowNoticeApiManager.a.getClass();
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = ((HandlerThread) FollowNoticeApiManager.c.getValue()).getLooper();
        } else {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        WeakHandler weakHandler = new WeakHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, FollowNoticeApiManager.a);
        QmiHandler.setName2(weakHandler, "FollowNoticeApiManager$mHandler$2_invoke");
        return weakHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C142P c142p = C142P.LIZ;
        boolean z = true;
        if (!HomeBubbleStrategyEnable.LIZ() && System.currentTimeMillis() - C142P.LJ.getLong(C2124408Dv.LIZ("key_follow_bubble_last_show_time"), 0L) <= 86400000) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19904112nU c19904112nU = IMSendMsgWithNlSetting.LIZ;
            C19904112nU c19904112nU2 = (C19904112nU) settingsManager.getValueSafely("im_keyboard_switch_send_return_config", C19904112nU.class, c19904112nU);
            if (c19904112nU2 != null) {
                return c19904112nU2;
            }
            return c19904112nU;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMSendMsgWithNlSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return IMSendMsgWithNlSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ImChatStorageCleanExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            return (ParamItem[]) ABManager.getInstance().getValueSafely(true, "im_bullet_card_schema_append", 31744, ParamItem[].class, IMLynxParamsOpt.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.abm.IMLynxParamsOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ParamItem[] paramItemArr = IMLynxParamsOpt.LIZ;
            return IMLynxParamsOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = ImEnterChatRipsOptExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19908112o8 c19908112o8 = ImPushGuideBannerSettings.LIZJ;
            C19908112o8 c19908112o82 = (C19908112o8) settingsManager.getValueSafely("im_push_guide_banner_default_config", C19908112o8.class, c19908112o8);
            if (c19908112o82 != null) {
                return c19908112o82;
            }
            return c19908112o8;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImPushGuideBannerSettings$BANNER_SETTING$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return ImPushGuideBannerSettings.LIZJ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        OcrPileAvoidAB.Config config = (OcrPileAvoidAB.Config) ABManager.getInstance().getValueSafely(true, "ocr_pile_avoid_ab", 31744, OcrPileAvoidAB.Config.class, OcrPileAvoidAB.LIZ);
        if (config == null) {
            return new OcrPileAvoidAB.Config(false, 2, CollectionsKt__CollectionsKt.emptyList(), false);
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            KtvEffectDownloadConfig ktvEffectDownloadConfig = KtvEffectDownloadSettings.LIZ;
            KtvEffectDownloadConfig ktvEffectDownloadConfig2 = (KtvEffectDownloadConfig) settingsManager.getValueSafely("karaoke_basic_configs", KtvEffectDownloadConfig.class, ktvEffectDownloadConfig);
            if (ktvEffectDownloadConfig2 == null) {
                KtvEffectDownloadConfig ktvEffectDownloadConfig3 = KtvEffectDownloadSettings.LIZ;
                return ktvEffectDownloadConfig;
            }
            return ktvEffectDownloadConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kt.KtvEffectDownloadSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            KtvEffectDownloadConfig ktvEffectDownloadConfig4 = KtvEffectDownloadSettings.LIZ;
            return KtvEffectDownloadSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C281270AtW c281270AtW = MLLocalForceInsertSourceConfig.LIZ;
            C281270AtW c281270AtW2 = (C281270AtW) aBManager.getValueSafely(true, "ml_local_force_insert_source_white_list", 31744, C281270AtW.class, c281270AtW);
            if (c281270AtW2 == null) {
                C281270AtW c281270AtW3 = MLLocalForceInsertSourceConfig.LIZ;
                return c281270AtW;
            }
            return c281270AtW2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLLocalForceInsertSourceConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C281270AtW c281270AtW4 = MLLocalForceInsertSourceConfig.LIZ;
            return MLLocalForceInsertSourceConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            MusicPlayerManager.LJ.set(0);
            TTVideoEngine tTVideoEngine = MusicPlayerManager.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
            TTVideoEngine tTVideoEngine2 = MusicPlayerManager.LIZIZ;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.stop();
            }
            TTVideoEngine tTVideoEngine3 = MusicPlayerManager.LIZIZ;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.setListener(null);
            }
            TTVideoEngine tTVideoEngine4 = MusicPlayerManager.LIZIZ;
            if (tTVideoEngine4 != null) {
                tTVideoEngine4.release();
            }
            MusicPlayerManager.LIZIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.co.pl.MusicPlayerManager$releaseGlobalPlayer$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        RelatedApi.Companion companion = RelatedApi.Companion.LIZ;
        iBuilderCreateBuilder.setCommonExtraInfo(RelatedApi.Companion.LIZ());
        C1349660l7J.LIZ(iBuilderCreateBuilder, C09GF.LIZ);
        return (RelatedApi) iBuilderCreateBuilder.addInterceptor(new GetResponseHeaderInterceptor()).build().create(RelatedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "all_net_predict_ab", 31744, 0);
        DebugLog.LIZLLL("NetworkDancer", "------------------------------------------------AB-AllWeakNetExperiment:" + intValue + ", RomType:" + RomUtils.getRomType());
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue;
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZIZ() == 1) {
            booleanValue = true;
        } else {
            booleanValue = false;
        }
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZIZ() == 2) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "hn_weak_net_opt_client", ClientExpManager.hn_weak_net_opt_client());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("------------------------------------------------AB-HNWeakNetClientExp:");
            sb.append(booleanValue);
            C20123313hk.LIZ(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "hw_switch_notify_client", ClientExpManager.hw_switch_notify_client());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-HwSwitchNetClientExp:");
        sb.append(booleanValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue;
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZJ() == 1) {
            booleanValue = true;
        } else {
            booleanValue = false;
        }
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZJ() == 2) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "weak_net_opt_client_v1", ClientExpManager.weak_net_opt_client_v1());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("------------------------------------------------AB-WeakNetClientExp:");
            sb.append(booleanValue);
            C20123313hk.LIZ(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "hw_switch_net_predict", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-HwSwitchNetExperiment:");
        sb.append(booleanValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue;
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZLLL() == 1) {
            booleanValue = true;
        } else {
            booleanValue = false;
        }
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LIZLLL() == 2) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "oppo_weak_net_opt_client", ClientExpManager.oppo_weak_net_opt_client());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("------------------------------------------------AB-OppoWeakNetClientExp:");
            sb.append(booleanValue);
            C20123313hk.LIZ(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "op_net_predict_ab", 31744, 0);
        if (intValue == 0 && com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ() > 0 && RomUtils.LIZIZ()) {
            intValue = com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-OpWeakNetExperiment:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "play_block_duration", 31744, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-PlayBlockDurationExperiment:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "vivo_net_signal_ab", 31744, 0);
        if (intValue == 0 && com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ() > 0 && RomUtils.LIZJ()) {
            intValue = com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-VivoWeakNetExperiment:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "vivo_net_signal_use_vtrubo", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-VivoWeakNetUseSDkExperiment:");
        sb.append(booleanValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "vv_boost_net_opt_client_v2", ClientExpManager.vv_boost_net_opt_client_v2());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-VivoNetBoosterClientExp:");
        sb.append(booleanValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "vv_switch_net_predict", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-VVSwitchNetExperiment:");
        sb.append(booleanValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "weak_net_predict_debug_ab", 31744, false);
        DebugLog.LIZLLL("NetworkDancer", "------------------------------------------------AB-WeakNetDebugExperiment:" + booleanValue + ", RomType:" + RomUtils.getRomType());
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue;
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LJFF() == 1) {
            booleanValue = true;
        } else {
            booleanValue = false;
        }
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LJFF() == 2) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "xm_weak_net_opt_client", ClientExpManager.xm_weak_net_opt_client());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("------------------------------------------------AB-XMWeakNetClientExp:");
            sb.append(booleanValue);
            C20123313hk.LIZ(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "xm_net_predict_ab", 31744, 0);
        if (intValue == 0 && com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ() > 0 && (!TextUtils.isEmpty(C468450IIm.LIZ("ro.miui.ui.version.name")))) {
            intValue = com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-XMWeakNetExperiment:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "vivo_weak_net_adaptive_register", 31744, false);
        DebugLog.LIZLLL("NetworkDancer", "------------------------------------------------AB-VivoWeakNetAdaptiveRegisterExperiment:" + booleanValue + ", RomType:" + RomUtils.getRomType());
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "weak_net_predict_delay_init", 31744, false);
        DebugLog.LIZLLL("NetworkDancer", "------------------------------------------------AB-WeakNetPredictDelayInitExperiment:" + booleanValue + ", RomType:" + RomUtils.getRomType());
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ClientOcrPileAB.Config config = (ClientOcrPileAB.Config) ABManager.getInstance().getValueSafely(true, "client_ocr_pile_avoid_ab", 31744, ClientOcrPileAB.Config.class, ClientOcrPileAB.LIZ);
        if (config == null) {
            return new ClientOcrPileAB.Config(false, 2, CollectionsKt__CollectionsKt.emptyList(), false, false, 0.2d, 0.65d);
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int iLIZ = (int) TFEDelayCalculator.LIZ(TFEDelayCalculator.LIZIZ);
        if (iLIZ > 0) {
            TFEDelayCalculator.LIZ.storeInt("keva_key_default_max_delay_time_by_calculator", iLIZ);
        } else {
            TFEDelayCalculator.LIZ.erase("keva_key_default_max_delay_time_by_calculator");
        }
        int iLIZ2 = (int) TFEDelayCalculator.LIZ(TFEDelayCalculator.LIZJ);
        if (iLIZ2 > 0) {
            TFEDelayCalculator.LIZ.storeInt("keva_key_failed_max_delay_time_by_calculator", iLIZ2);
        } else {
            TFEDelayCalculator.LIZ.erase("keva_key_failed_max_delay_time_by_calculator");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = SeriesPaymentLogoStyleExperiment.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = SeriesTabAutoLandingExperiment.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = SeriesTabAutoLandingGlobalExperiment.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = PlayletBottomBarEnterOptExperiment.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C19903312nM c19903312nM = BrightnessEnhanceAB.LIZ;
            C19903312nM c19903312nM2 = (C19903312nM) aBManager.getValueSafely(true, "creative_tools_brightness_enhance_config", 31744, C19903312nM.class, c19903312nM);
            if (c19903312nM2 != null) {
                return c19903312nM2;
            }
            return c19903312nM;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.pe.BrightnessEnhanceAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return BrightnessEnhanceAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        float integer;
        boolean z;
        Lazy lazy = BrightnessKt.LIZ;
        float f = -1.0f;
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                integer = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            } else {
                integer = 255.0f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.pe.bri8", "gmaxbri", "java/lang/Exception", ProfileManager.VERSION);
            integer = -1.0f;
        }
        if (integer == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            f = integer;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = DolphinFeatureSetting.LIZIZ;
        return new C13EJ(((C13EB) lazy.getValue()).LIZJ(), ((C13EB) lazy.getValue()).LIZLLL(), ((C13EB) lazy.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        LabelConfig labelConfig;
        try {
            labelConfig = (LabelConfig) SettingsManager.getInstance().getValueSafely("search_app_home_rec_switch", LabelConfig.class, SearchSuggestWordsSwitchSetting.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ab.SearchSuggestWordsSwitchSetting$VALUE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (labelConfig == null) {
            LabelConfig labelConfig2 = SearchSuggestWordsSwitchSetting.LIZ;
            return SearchSuggestWordsSwitchSetting.LIZ;
        }
        return labelConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        try {
            return (C19898612mb) ABManager.getInstance().getValueSafely(true, "ai_chapter_syn_video_time", 31744, C19898612mb.class, ChapterSynchronousExperiment.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.sma.ChapterSynchronousExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C19898612mb c19898612mb = ChapterSynchronousExperiment.LIZ;
            return ChapterSynchronousExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        C19898612mb c19898612mb;
        Lazy lazy = ChapterSynchronousExperiment.LIZIZ;
        C19898612mb c19898612mb2 = (C19898612mb) lazy.getValue();
        boolean z = true;
        if (c19898612mb2 == null || c19898612mb2.LIZIZ() != 60 || (c19898612mb = (C19898612mb) lazy.getValue()) == null || c19898612mb.LIZ() != 300) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$880(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        JsonArray jsonArray = new JsonArray();
        PlayerJatoExpKt.LIZIZ(new ALambdaS871S0100000_40(jsonArray, 271));
        PlayerJatoExpKt.LIZIZ(new ALambdaS871S0100000_40(jsonArray, 272));
        PlayerJatoExpKt.LIZIZ(new ALambdaS871S0100000_40(jsonArray, 273));
        PlayerJatoExpKt.LIZIZ(new ALambdaS871S0100000_40(jsonArray, 274));
        return jsonArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$897(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if ((((Boolean) WatchLaterEntranceInChannel.LIZ.getValue()).booleanValue() || ((Boolean) WatchLaterEntranceInChannel.LIZIZ.getValue()).booleanValue()) && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$902(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        if ((((Boolean) WatchLaterEntranceInRelatedVideo.LIZ.getValue()).booleanValue() || ((Boolean) WatchLaterEntranceInRelatedVideo.LIZIZ.getValue()).booleanValue()) && C2199921Awd.LIZIZ.enable()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$930(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        InterfaceC2314331Fbg interfaceC2314331Fbg = new InterfaceC2314331Fbg() { // from class: X.12p6
            @Override // X.InterfaceC2314331Fbg
            public final long LIZ() {
                return 0L;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final int LJFF() {
                return -1;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJII() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final int LJIIIIZZ() {
                return 0;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final InterfaceC700270RSc LJ() {
                return new C19914212p7();
            }
        };
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibRuntimeInitConfigService iCreativexLibRuntimeInitConfigService = (ICreativexLibRuntimeInitConfigService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibRuntimeInitConfigService.class));
        if (iCreativexLibRuntimeInitConfigService != null) {
            return iCreativexLibRuntimeInitConfigService.getIPerformanceExperimentDepend();
        }
        return interfaceC2314331Fbg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z;
        C2RecommendPreRenderAb.LIZ.getClass();
        if (((Boolean) C2RecommendPreRenderAb.LJ.getValue()).booleanValue() && ((Boolean) C2RecommendPreRenderAb.LJFF.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_tab_exist", ((Boolean) C2RecommendPreRenderAb.LJFF.getValue()).booleanValue() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("ab_value", C2RecommendPreRenderAb.LIZJ());
            eventMapBuilderNewBuilder.appendParam("is_large_font_mode", LargeFontModeService.LIZ().isLargeFontMode() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_personal_recommend_on", Boolean.valueOf(((Boolean) C2RecommendPreRenderAb.LIZLLL.getValue()).booleanValue()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_not_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb", "com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb$enable$2", "invoke", "()Ljava/lang/Boolean;", "0");
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ALog.i("TabLandGuideBackHotSettings", "get tabland back hot setting config from server");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20035813Kv[] c20035813KvArrLIZ = ((C20035713Ku) TabLandGuideBackHotSettings.LIZIZ.getValue()).LIZ();
        if (c20035813KvArrLIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (C20035813Kv c20035813Kv : c20035813KvArrLIZ) {
                String strLJFF = c20035813Kv.LJFF();
                if (strLJFF != null && strLJFF.length() != 0) {
                    arrayList.add(c20035813Kv);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C20035813Kv c20035813Kv2 = (C20035813Kv) it.next();
                String strLJFF2 = c20035813Kv2.LJFF();
                Intrinsics.checkNotNull(strLJFF2);
                linkedHashMap.put(strLJFF2, c20035813Kv2);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        ALog.i("TabLandGuideSettings", "get tabland setting config from server");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TabLandGuideSettings.LIZ.getClass();
        TabLandItemConfig[] tabLandItemConfigArrLIZLLL = TabLandGuideSettings.LIZIZ().LIZLLL();
        if (tabLandItemConfigArrLIZLLL != null) {
            ArrayList arrayList = new ArrayList();
            for (TabLandItemConfig tabLandItemConfig : tabLandItemConfigArrLIZLLL) {
                String strLJII = tabLandItemConfig.LJII();
                if (strLJII != null && strLJII.length() != 0) {
                    arrayList.add(tabLandItemConfig);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TabLandItemConfig tabLandItemConfig2 = (TabLandItemConfig) it.next();
                String strLJII2 = tabLandItemConfig2.LJII();
                Intrinsics.checkNotNull(strLJII2);
                linkedHashMap.put(strLJII2, tabLandItemConfig2);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean z = false;
        if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            C142P c142p = C142P.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = C142P.LJ;
            long j = keva.getLong(C2124408Dv.LIZ("key_follow_live_bubble_last_show_time"), 0L);
            long j2 = keva.getLong(C2124408Dv.LIZ("key_follow_bubble_last_show_time"), 0L);
            long j3 = keva.getLong(C2124408Dv.LIZ("key_last_follow_inner_push_time"), 0L);
            if (jCurrentTimeMillis - j > 3600000 && jCurrentTimeMillis - j2 > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL && jCurrentTimeMillis - j3 > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "hn_net_predict_ab", 31744, 0);
        if (intValue == 0 && com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ() > 0) {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && str.contains("HONOR")) {
                intValue = com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-HNWeakNetExp:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        int intValue = ABManager.getInstance().getIntValue(true, "hw_weak_net_predict_v2", 31744, 0);
        if (intValue == 0 && com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ() > 0) {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
                intValue = com.ss.android.ugc.aweme.networkopt.ABConfig.LIZ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------------------------------------------------AB-HwWeakNetExperiment:");
        sb.append(intValue);
        C20123313hk.LIZ(StringBuilderCache.release(sb));
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        boolean booleanValue;
        int i;
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LJ() == 1) {
            booleanValue = true;
        } else {
            booleanValue = false;
        }
        if (com.ss.android.ugc.aweme.networkopt.ABConfig.LJ() == 2) {
            if (((Boolean) com.ss.android.ugc.aweme.networkopt.ABConfig.LJII.getValue()).booleanValue()) {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "vv_weak_net_opt_client_v4", ClientExpManager.vv_weak_net_opt_client_v4());
            } else {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "vv_weak_net_opt_client_v3", ClientExpManager.vv_weak_net_opt_client_v3());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("------------------------------------------------AB-VivoWeakNetClientExp:");
            sb.append(booleanValue);
            C20123313hk.LIZ(StringBuilderCache.release(sb));
            if (booleanValue) {
                i = 8;
            } else {
                i = 7;
            }
            VvRadioNetKit.LJIILLIIL(i, GeckoXAdapter.INVALID_BUCKET_ID);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ManualResolution.Manual_Extremely_High, "超清 4K"), TuplesKt.to(ManualResolution.Manual_Super_High, "超清 2K"), TuplesKt.to(ManualResolution.Manual_High, "高清 1080P"), TuplesKt.to(ManualResolution.Manual_Sub_High, "高清 720P"), TuplesKt.to(ManualResolution.Manual_Standard, "标清 540P"), TuplesKt.to(ManualResolution.Manual_SubStand, "标清 480P"), TuplesKt.to(ManualResolution.Manual_Low, "标清 360P"), TuplesKt.to(ManualResolution.Manual_Auto, "智能"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ManualResolution.Manual_Extremely_High, 6), TuplesKt.to(ManualResolution.Manual_Super_High, 5), TuplesKt.to(ManualResolution.Manual_High, 4), TuplesKt.to(ManualResolution.Manual_Sub_High, 3), TuplesKt.to(ManualResolution.Manual_Standard, 2), TuplesKt.to(ManualResolution.Manual_SubStand, 2), TuplesKt.to(ManualResolution.Manual_Low, 2), TuplesKt.to(ManualResolution.Manual_Auto, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ManualResolution.Manual_Extremely_High, "超高清"), TuplesKt.to(ManualResolution.Manual_Super_High, "超清"), TuplesKt.to(ManualResolution.Manual_High, "高清"), TuplesKt.to(ManualResolution.Manual_Sub_High, "准高清"), TuplesKt.to(ManualResolution.Manual_Standard, "标清"), TuplesKt.to(ManualResolution.Manual_SubStand, "标清"), TuplesKt.to(ManualResolution.Manual_Low, "标清"), TuplesKt.to(ManualResolution.Manual_Auto, "智能"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Lazy lazy = SuperResolutionStrategyExperimentV2.LIZ;
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        String str = SuperResolutionStrategyExperimentV2.LIZIZ;
        int i = repo.getInt(str, SuperResolutionStrategyExperimentV2.LIZJ);
        if (i == -1) {
            int i2 = SuperResolutionStrategyExperimentV2.LIZLLL;
            SuperResolutionStrategyExperimentV2.LJ = i2;
            Keva.getRepo("ab_repo_cold_boot").storeInt(str, i2);
        } else if (i == SuperResolutionStrategyExperimentV2.LIZLLL) {
            SuperResolutionStrategyExperimentV2.LJ = 0;
            Keva.getRepo("ab_repo_cold_boot").storeInt(str, 0);
        } else {
            SuperResolutionStrategyExperimentV2.LJ = 0;
        }
        C20041013Mv c20041013Mv = (C20041013Mv) ABManager.getInstance().getValueSafely(false, "super_resolution_strategy_v2", 31744, C20041013Mv.class, null);
        int intValue = ABManager.getInstance().getIntValue(true, "player_super_resolution_algorithm_type", 31744, 1);
        Lazy lazy2 = PlayerBmfSrExp.LIZ;
        if (!PlayerBmfSrExp.LJ() && intValue != 0 && intValue != 4) {
            return null;
        }
        return c20041013Mv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String str;
        int i;
        MLDataCenterService.Companion.getClass();
        ConcurrentHashMap<String, String> concurrentHashMapFetchStrategyPortraitsForColdBoot = C19940212tJ.LIZ.fetchStrategyPortraitsForColdBoot("client.urg_plugin_scheduling");
        List<String> list = PluginSolariaManager.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            if (concurrentHashMapFetchStrategyPortraitsForColdBoot != null) {
                str = concurrentHashMapFetchStrategyPortraitsForColdBoot.get(obj);
            } else {
                str = null;
            }
            if (str != null && C1760160vnP.LIZ(str)) {
                try {
                    i = (int) Double.parseDouble(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.por.api.ParseUtils", "parse2Int", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                i = -1;
            }
            linkedHashMap.put(obj, Integer.valueOf(i));
        }
        PluginLogger.LIZJ("PluginMonitor", linkedHashMap.toString());
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SmartCompileModel smartCompileModelLIZ = SmartCompileModelSetting.LIZ();
        if (smartCompileModelLIZ != null) {
            if (TextUtils.isEmpty(smartCompileModelLIZ.getScene())) {
                smartCompileModelLIZ.setScene("ml_smart_compile");
            }
            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(smartCompileModelLIZ.getScene());
            if (smartServiceLIZIZ != null) {
                SmartServiceConfig smartServiceConfig = new SmartServiceConfig(smartCompileModelLIZ.getScene());
                Map<String, Object> mapLIZ = smartServiceConfig.LIZ();
                JsonObject smartConfig = smartCompileModelLIZ.getSmartConfig();
                if (smartConfig != null && !smartConfig.has("out_type")) {
                    smartConfig.addProperty("out_type", "regression");
                }
                mapLIZ.put("smart_config", smartCompileModelLIZ.getSmartConfig());
                mapLIZ.put("engineType", "mlsdk");
                mapLIZ.put("outputType", "classify");
                mapLIZ.put("packageUrl", smartCompileModelLIZ.getPackageUrl());
                smartServiceLIZIZ.LJFF(smartServiceConfig);
                return smartServiceLIZIZ;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        SmartSliceModel smartSliceModelLIZIZ = NetworkSmartSliceConfiguration.LIZIZ();
        if (smartSliceModelLIZIZ != null) {
            if (TextUtils.isEmpty(smartSliceModelLIZIZ.getScene())) {
                smartSliceModelLIZIZ.setScene("ml_smart_slice");
            }
            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(smartSliceModelLIZIZ.getScene());
            if (smartServiceLIZIZ != null) {
                SmartServiceConfig smartServiceConfig = new SmartServiceConfig(smartSliceModelLIZIZ.getScene());
                Map<String, Object> mapLIZ = smartServiceConfig.LIZ();
                JsonObject smartConfig = smartSliceModelLIZIZ.getSmartConfig();
                if (smartConfig != null && !smartConfig.has("out_type")) {
                    smartConfig.addProperty("out_type", "regression");
                }
                mapLIZ.put("smart_config", smartSliceModelLIZIZ.getSmartConfig());
                mapLIZ.put("engineType", "mlsdk");
                mapLIZ.put("outputType", "regression");
                mapLIZ.put("packageUrl", smartSliceModelLIZIZ.getPackageUrl());
                smartServiceLIZIZ.LJFF(smartServiceConfig);
                return smartServiceLIZIZ;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) throws InterruptedException {
        int size = 0;
        while (size != UpdateCacheUtils.LIZ().size()) {
            size = UpdateCacheUtils.LIZ().size();
            Thread.sleep(300L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveActionTime: ");
        sb.append(UpdateCacheUtils.LIZ());
        C19920112q4.LIZ(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.putAll(UpdateCacheUtils.LIZ());
        UpdateCacheUtils.LIZ().clear();
        SharedPreferences sharedPreferences = C19919412px.LIZ;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                Intrinsics.checkNotNull(obj);
                editorEdit.putInt(str, ((Number) obj).intValue());
            }
            editorEdit.apply();
        }
        UpdateCacheUtils.LIZIZ.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) throws InterruptedException {
        int size = 0;
        while (size != UpdateCacheUtils.LIZIZ().size()) {
            size = UpdateCacheUtils.LIZIZ().size();
            Thread.sleep(500L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveDynamicResource: ");
        sb.append(UpdateCacheUtils.LIZIZ());
        C19920112q4.LIZ(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.putAll(UpdateCacheUtils.LIZIZ());
        UpdateCacheUtils.LIZIZ().clear();
        SQLiteDatabase sQLiteDatabase = IMCResourceDataBaseHelper.LIZ;
        Collection collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "map.values");
        IMCResourceDataBaseHelper.LJ(collectionValues);
        UpdateCacheUtils.LIZ.set(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        String appId;
        IFeatureCore featureCore;
        IFeatureSchema iFeatureSchemaSharedFeatureSchema;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        String appId2 = eCAppInfoService.getAppId();
        if (appId2 != null) {
            PitayaCoreFactory.getCore(appId2).registerMessageHandler("ecom_feature_infra", new PTYMessageHandler() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$initInternal$1$1$1
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) throws JSONException {
                    Iterator<String> itKeys;
                    CopyOnWriteArrayList<Function1<Object, Unit>> copyOnWriteArrayList;
                    Intrinsics.checkNotNullParameter(message, "message");
                    try {
                        JSONObject jSONObjectOptJSONObject = message.optJSONObject("updated_features");
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive updated features ");
                        sb.append(jSONObjectOptJSONObject);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object obj = jSONObjectOptJSONObject.get(next);
                                ConcurrentHashMap<String, CopyOnWriteArrayList<Function1<Object, Unit>>> concurrentHashMap = ClientAIServiceImpl.LJII.get("ecom_feature_infra");
                                if (concurrentHashMap != null && (copyOnWriteArrayList = concurrentHashMap.get(next)) != null) {
                                    Iterator<Function1<Object, Unit>> it = copyOnWriteArrayList.iterator();
                                    while (it.hasNext()) {
                                        it.next().invoke(obj);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.cli2.ClientAIServiceImpl$initInternal$1$1$1", "ome", "org/json/JSONException", ProfileManager.VERSION);
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ecom_feature_infra");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parse updated features failed, error = ");
                        sb2.append(e.getMessage());
                        ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                    return null;
                }
            });
        }
        String appId3 = eCAppInfoService.getAppId();
        if (appId3 != null) {
            PitayaCoreFactory.getCore(appId3).registerMessageHandler("ecom_cloud_feature_infra", new PTYMessageHandler() { // from class: com.bytedance.android.ec.core.clientai.ClientAIServiceImpl$initInternal$1$2$1
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    try {
                        JSONArray jSONArrayOptJSONArray = message.optJSONArray("upload_features");
                        String strOptString = message.optString("upload_method");
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive upload features = ");
                        sb.append(jSONArrayOptJSONArray);
                        sb.append(", method = ");
                        sb.append(strOptString);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        if (jSONArrayOptJSONArray != null) {
                            if (Intrinsics.areEqual(strOptString, "applog")) {
                                Lazy lazy = CloudFeatureCenterManager.LIZ;
                                String string = jSONArrayOptJSONArray.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                CloudFeatureCenterManager.LIZ(string);
                                return null;
                            }
                            if (Intrinsics.areEqual(strOptString, "server")) {
                                Lazy lazy2 = CloudFeatureCenterManager.LIZ;
                                String string2 = jSONArrayOptJSONArray.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                CloudFeatureCenterManager.LIZIZ(string2);
                                return null;
                            }
                            Lazy lazy3 = CloudFeatureCenterManager.LIZ;
                            String string3 = jSONArrayOptJSONArray.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            CloudFeatureCenterManager.LIZ(string3);
                            return null;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.cli2.ClientAIServiceImpl$initInternal$1$2$1", "ome", "org/json/JSONException", ProfileManager.VERSION);
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ecom_feature_infra");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parse upload features failed, error = ");
                        sb2.append(e.getMessage());
                        ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                    return null;
                }
            });
        }
        FeatureCollectFunctions.LIZ.getClass();
        if (FeatureCollectFunctions.LIZIZ == null && (appId = eCAppInfoService.getAppId()) != null && (featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(appId)) != null && (iFeatureSchemaSharedFeatureSchema = featureCore.sharedFeatureSchema()) != null) {
            Iterator it = ((ArrayList) FeatureCollectFunctions.LIZJ).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (iFeatureSchemaSharedFeatureSchema.registerCustomFuncv2((String) pair.getFirst(), (PTYCustomSchemaFunction) pair.getSecond())) {
                    FeatureCollectFunctions.LIZLLL.add(pair.getFirst());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feature schema 2.0 register native op failed, function key = ");
                    sb.append((String) pair.getFirst());
                    ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                }
            }
            FeatureCollectFunctions.LIZIZ = iFeatureSchemaSharedFeatureSchema;
            ECLogService.INSTANCE.tag("ecom_feature_infra_FeatureCollectFunctions").i("init feature schema 2.0 success");
        }
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureProducer(BTMInfoFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.bytedance.android.ec.core.clientai.feature.FeatureProducers$initProducers$1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                List<String> stacks;
                if (z) {
                    ECLogService.INSTANCE.tag("ec_pty_producers").i("pty btm producer inited");
                    return;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ec_pty_producers");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("btm producer init failed: error:");
                sb2.append(pTYError);
                sb2.append(" code-");
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                } else {
                    stacks = null;
                }
                sb2.append(stacks);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb2), null, 2, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Integer numValueOf;
        if (FeedRefreshNoRequestExp.LIZ().LJ() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (FeedRefreshNoRequestExp.LIZ().LJFF().length != 0 && FeedRefreshNoRequestExp.LIZ().LIZIZ().length != 0 && FeedRefreshNoRequestExp.LIZ().LJFF().length == FeedRefreshNoRequestExp.LIZ().LIZIZ().length) {
            ArrayList arrayList = new ArrayList();
            Integer[] numArrLJFF = FeedRefreshNoRequestExp.LIZ().LJFF();
            int length = numArrLJFF.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                Integer numValueOf2 = Integer.valueOf(numArrLJFF[i].intValue());
                Integer[] numArrLIZIZ = FeedRefreshNoRequestExp.LIZ().LIZIZ();
                if (i2 >= 0 && i2 < numArrLIZIZ.length) {
                    numValueOf = numArrLIZIZ[i2];
                } else {
                    numValueOf = Integer.valueOf(FeedRefreshNoRequestExp.LIZ().LIZ());
                }
                arrayList.add(new Pair(numValueOf2, numValueOf));
                i++;
                i2 = i3;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS338S0000000_40 aFLambdaS338S0000000_40) {
        Iterator<String> itKeys;
        JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "power_monitor_config", 31744, JsonElement.class, null);
        C20158513nQ c20158513nQ = new C20158513nQ(Utils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext()));
        if (!c20158513nQ.LIZ) {
            boolean z = true;
            c20158513nQ.LIZ = true;
            if (jsonElement != null) {
                try {
                    JSONObject jSONObject = new JSONObject(jsonElement.toString());
                    if (c20158513nQ.LIZJ.length() != 0) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(c20158513nQ.LIZJ);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("default");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init power monitor,not find match process config, processName:");
                            sb.append(c20158513nQ.LIZJ);
                            sb.append(", use default:");
                            sb.append(jSONObjectOptJSONObject);
                            StringBuilderCache.release(sb);
                            if (jSONObjectOptJSONObject == null) {
                                return c20158513nQ;
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("init power monitor,find match process config:");
                            sb2.append(jSONObjectOptJSONObject);
                            StringBuilderCache.release(sb2);
                        }
                        c20158513nQ.LIZLLL = jSONObjectOptJSONObject.optBoolean("collect", false);
                        c20158513nQ.LJ = jSONObjectOptJSONObject.optBoolean("collect_scene", false);
                        c20158513nQ.LJFF = jSONObjectOptJSONObject.optBoolean("alog", false);
                        c20158513nQ.LJI = jSONObjectOptJSONObject.optBoolean("applog", false);
                        c20158513nQ.LJII = jSONObjectOptJSONObject.optBoolean("abnormal_cpu", false);
                        c20158513nQ.LJIIIIZZ = jSONObjectOptJSONObject.optBoolean("abnormal_thermal", false);
                        c20158513nQ.LJIIIZ = jSONObjectOptJSONObject.optBoolean("abnormal_current", false);
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("scene_config");
                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                                if (next != null && jSONObjectOptJSONObject3 != null) {
                                    C20158713nS c20158713nS = new C20158713nS();
                                    c20158713nS.LIZIZ = jSONObjectOptJSONObject3.optInt("collect_period", -1);
                                    c20158713nS.LIZJ = jSONObjectOptJSONObject3.optInt("upload_applog_period", -1);
                                    c20158713nS.LIZLLL = jSONObjectOptJSONObject3.optBoolean("collect_current", false);
                                    c20158713nS.LJ = jSONObjectOptJSONObject3.optBoolean("collect_proc_cpu", false);
                                    c20158713nS.LJFF = jSONObjectOptJSONObject3.optBoolean("collect_thread_cpu", false);
                                    c20158713nS.LJI = jSONObjectOptJSONObject3.optInt("collect_thread_cpu_topN", 0);
                                    c20158713nS.LJII = (float) jSONObjectOptJSONObject3.optDouble("cpu_abnormal_threshold", -1.0d);
                                    c20158713nS.LJIIIIZZ = (float) jSONObjectOptJSONObject3.optDouble("thermal_abnormal_threshold", -1.0d);
                                    c20158713nS.LJIIIZ = (float) jSONObjectOptJSONObject3.optDouble("current_abnormal_threshold", -1.0d);
                                    c20158713nS.LJIIJ = jSONObjectOptJSONObject3.optBoolean("cpu_abnormal_attribution", false);
                                    c20158713nS.LJIIJJI = jSONObjectOptJSONObject3.optBoolean("thermal_abnormal_threshold", false);
                                    c20158713nS.LJIIL = jSONObjectOptJSONObject3.optBoolean("current_abnormal_attribution", false);
                                    c20158713nS.LJIILIIL = jSONObjectOptJSONObject3.optInt("thread_attribution_topN", -1);
                                    c20158713nS.LJIILJJIL = jSONObjectOptJSONObject3.optBoolean("thread_get_trace", false);
                                    c20158713nS.LIZ = next;
                                    c20158513nQ.LJIIJ.put(next, c20158713nS);
                                }
                            }
                        }
                        if (!c20158513nQ.LIZLLL && !c20158513nQ.LJFF) {
                            z = false;
                        }
                        c20158513nQ.LIZIZ = z;
                        return c20158513nQ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.mon.pow9", "in", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return c20158513nQ;
    }
}
