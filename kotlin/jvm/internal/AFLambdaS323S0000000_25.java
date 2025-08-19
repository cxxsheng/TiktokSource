package kotlin.jvm.internal;

import X.AbstractC1100390edG;
import X.AbstractC1110330etI;
import X.C0KO8;
import X.C0KOB;
import X.C0WJ2;
import X.C1096700eXJ;
import X.C1098030eZS;
import X.C1098950eaw;
import X.C1101490ef2;
import X.C1102470egc;
import X.C1103230ehq;
import X.C1103270ehu;
import X.C1103850eiq;
import X.C1105590ele;
import X.C1106510en8;
import X.C1109640esB;
import X.C1110210et6;
import X.C1110630etm;
import X.C1110760etz;
import X.C1110830eu6;
import X.C1111150euc;
import X.C1111700evV;
import X.C1111850evk;
import X.C1112200ewJ;
import X.C1113730eym;
import X.C1114060ezJ;
import X.C1114370ezo;
import X.C1116810f3k;
import X.C1117620f53;
import X.C1117650f56;
import X.C1117710f5C;
import X.C1117880f5T;
import X.C1120040f8x;
import X.C1120260f9J;
import X.C1121490fBI;
import X.C1121860fBt;
import X.C1121890fBw;
import X.C1125560fHr;
import X.C1125700fI5;
import X.C1126860fJx;
import X.C1127440fKt;
import X.C1128380fMP;
import X.C1131470fRO;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133100fU1;
import X.C1133150fU6;
import X.C1133630fUs;
import X.C1133650fUu;
import X.C1133690fUy;
import X.C1133780fV7;
import X.C1133810fVA;
import X.C1134270fVu;
import X.C1134280fVv;
import X.C1134320fVz;
import X.C1134350fW2;
import X.C1134370fW4;
import X.C1134380fW5;
import X.C1134720fWd;
import X.C1136160fYx;
import X.C1137100faT;
import X.C1137170faa;
import X.C1137860fbh;
import X.C1138290fcO;
import X.C1140120ffL;
import X.C1140390ffm;
import X.C1144030fle;
import X.C1145270fne;
import X.C1147100fqb;
import X.C1148440fsl;
import X.C1150120fvT;
import X.C1154210g24;
import X.C1155770g4a;
import X.C1160410gC4;
import X.C1212510hY6;
import X.C1290210jZQ;
import X.C1532150pre;
import X.C1740710vI2;
import X.C19343610fH;
import X.C1BTA;
import X.C20548015Lv;
import X.C3307019y;
import X.C403480Fl9;
import X.C407900FsH;
import X.C534160KqR;
import X.C537801wT;
import X.C775840UOt;
import X.C818870Vxa;
import X.C8284035j;
import X.C8389039k;
import X.C976580bPZ;
import X.InterfaceC1095010eUa;
import X.InterfaceC1095630eVa;
import X.InterfaceC1128410fMS;
import X.InterfaceC1128960fNL;
import X.InterfaceC1138280fcN;
import X.InterfaceC1146050fou;
import X.InterfaceC21655219iF;
import X.InterfaceC705590RfG;
import X.RunnableC1125630fHy;
import Y.ACallableS412S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.expore.lowmau.ab.LowActiveWidgetAutoInstallConfig;
import com.bytedance.android.ug.expore.lowmau.ab.LowMauWidgetAutoInstallExp;
import com.bytedance.android.ug.expore.lowmau.ab.MobAlbumAuthorizeExperiment;
import com.bytedance.android.ug.expore.lowmau.api.LowDauUserApi;
import com.bytedance.android.ug.expore.widget.experiment.CJCcmWidgetExperiment;
import com.bytedance.android.ug.expore.widget.experiment.HotspotWidgetExperiment;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettingsModel;
import com.bytedance.android.ug.expore.widget.experiment.WidgetEnableSettingConfig;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetCarouselExp;
import com.bytedance.android.ug.legacy.api.ISceneStrategyConfigProviderService;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.android.ug.legacy.pitaya.SceneStrategyConfigProviderServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.cutsame.effectfetcher.DavNetWorker;
import com.bytedance.ies.cutsame.prepare.ReverseVideoHelper;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.ies.im.core.opt.SdkOptionsMarkConvDeleteFallback;
import com.bytedance.ies.im.core.opt.SdkOptionsWsPerformanceMonitorWhiteListExperiment;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopConfig;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopDefault;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckydog.api.eventsample.LuckyEventSampleManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ecom.pigeon.base.monitor.PigeonChainMonitor;
import com.ss.android.ecom.pigeon.forc.conversation.PigeonConversation;
import com.ss.android.ecom.pigeon.forc.message.PigeonMessage;
import com.ss.android.ecom.pigeon.net.DefaultFrontierImpl;
import com.ss.android.ecom.pigeon.net.DefaultHttpImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.experiments.CommonPageBackEventOptExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfig;
import com.ss.android.ugc.aweme.closefriends.experiment.CFWidgetGuideTextSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettingsModel;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseWidgetOptimizeGuideConfigSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentBtmPageMapSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.contact.experiment.ContactsDialogUIConfigs;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePendantGrayServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl;
import com.ss.android.ugc.aweme.dylite_assistant.DyliteAssistantServiceDowngradeImpl;
import com.ss.android.ugc.aweme.dylite_assistant.ability.DyliteAssistantAbility;
import com.ss.android.ugc.aweme.dylite_assistant.anchor.DyliteAssistantAnchorImpl;
import com.ss.android.ugc.aweme.dylite_assistant.exp.DyliteAssistantPitayaExpV2;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger;
import com.ss.android.ugc.aweme.dylite_assistant.view.popover.AssistantPopover;
import com.ss.android.ugc.aweme.dylite_homepage_setting.DyliteHomePageSettingServiceDowngradeImpl;
import com.ss.android.ugc.aweme.emoji.experiment.AbEmojiFlashingBlackListSettings;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiteTaskExperiment;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupApi;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.IShortVideoTaskApi;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MFTaskPageComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFGoldBoosterGroup;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFPendantGroup;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageBackEventOpt;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.HomeEntranceMobServiceDummy;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ShortVideoTaskDummyServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotPushGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetChannelGuideFrequencyConfigExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImChatTogetherStatusSettings;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMInlineSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImTestReduceRecommendSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupSettingsShowQRGroupListSettings;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.streak.settings.StreakLabelTextSettings;
import com.ss.android.ugc.aweme.im.streak.settings.StreakUseLabelTextSceneSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushLegacyWidgetSettings;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyInterceptor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.InitObeyTask;
import com.ss.android.ugc.aweme.legoImp.task.InitSplashAdTask;
import com.ss.android.ugc.aweme.legoImp.task.InitWidgetTask;
import com.ss.android.ugc.aweme.legoImp.task.MaterialSchemaLauncherTask;
import com.ss.android.ugc.aweme.legoImp.task.UGDesktopAppLauncherOptTask;
import com.ss.android.ugc.aweme.legoImp.task.splash.SendUdpAddressRequestTask;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.services.IEcomWidgetService;
import com.ss.android.ugc.aweme.local_test.services.ad.info.ISplashAdDebugService;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskActivitiesSetting;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.aweme.marketing.impl.preload.icon.IconPreloadService;
import com.ss.android.ugc.aweme.marketing.impl.service.icon.ShoppingIconManager;
import com.ss.android.ugc.aweme.marketing.impl.service.widget.ShoppingWidgetWithUGManager;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.pineapple.RPNormalConfig;
import com.ss.android.ugc.aweme.pineapple.RPNormalSettings;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletAppWidgetGuideV2Setting;
import com.ss.android.ugc.aweme.playlet.setting.Playlet42WidgetGdlabelGuideExp;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletInnerMethodExceptionScopeSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo;
import com.ss.android.ugc.aweme.promotion.campaign.api.PineappleF2fFollowCallbackApi;
import com.ss.android.ugc.aweme.promotion.campaign.api.SocialCampaignApi;
import com.ss.android.ugc.aweme.promotion.campaign.settings.RelationCampaignSettings;
import com.ss.android.ugc.aweme.promotion.campaign.task.SwitchOnOuterPushTask;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UgProductDiversionConfig;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UgProductDiversionConfigSetting;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMiuiWidgetUpdateExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultCheckInactiveFlagExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInactiveFlagExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInstallStyleExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiShouldShowWidgetHintSettings;
import com.ss.android.ugc.aweme.search.api.network.SearchRetrofitHelper;
import com.ss.android.ugc.aweme.search.widget.network.SearchWidgetToastApi;
import com.ss.android.ugc.aweme.search.widget.network.SuggestWordsApi;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeUnreadTypeBlackList;
import com.ss.android.ugc.aweme.specact.activitycard.ActivityCardResourceStore;
import com.ss.android.ugc.aweme.specact.pendant.manager.FeedPendantSettingsHolder;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskLifecycleHelper;
import com.ss.android.ugc.aweme.task.core.impl.TaskParser;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameServerProcessHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.welfare.WelfareSunlightTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.coin.awardpendant.timer.BigAwardTimerSecondTick;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantClientAiHelper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.PendantLayerFactoryImpl;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class AFLambdaS323S0000000_25 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(629);
    public final int $t;

    public static AFLambdaS323S0000000_25 get$arr$(int i) {
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = (AFLambdaS323S0000000_25) arr$.get(i);
        if (aFLambdaS323S0000000_25 != null) {
            return aFLambdaS323S0000000_25;
        }
        arr$.compareAndSet(i, null, new AFLambdaS323S0000000_25(i));
        return (AFLambdaS323S0000000_25) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Runnable() { // from class: X.0frW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C779860Ubl.LIZJ("EntranceTaskManager", "callBackNextRequest");
                C1147680frX.LIZ.LIZ("taskNextRequest");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "执行更新自身  adjust merge 失败，整条adjust返回失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return C1111150euc.h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return C1111700evV.h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "执行更新自身  adjust merge 失败，整条adjust返回失败";
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "Slice updateYaTaViewHolder, fields is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return VideoTaskCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return VideoTaskLifecycleHelper.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "Slice updateYaTaViewHolder ignore since createResult is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "Slice updateYaTaViewHolder, fields is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return "Slice updateYaTaViewHolder ignore since createResult is null";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS323S0000000_25(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1140390ffm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new RenamedArrayMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new RenamedArrayMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1096700eXJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DefaultNLEIdVEIndexMapper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String str = Build.BRAND;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DesktopAppServiceImpl.LJIIZILJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(BalanceExecutionNormalLow.ID);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.id.szd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.id.szd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Object() { // from class: X.0fbH
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LuckyEventSampleManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 50;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("desktop_app_icon_config_for_imc", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1116810f3k.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new PigeonChainMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new AbstractC1100390edG<PigeonConversation, PigeonMessage>() { // from class: X.0edH
            @Override // X.AbstractC1100390edG
            public final PigeonMessage LIZIZ(AbstractC1100140ecr absBCMessage, C1100420edJ context) {
                Intrinsics.checkNotNullParameter(absBCMessage, "absBCMessage");
                Intrinsics.checkNotNullParameter(context, "context");
                return new PigeonMessage(absBCMessage);
            }

            @Override // X.AbstractC1100390edG
            public final PigeonConversation LIZ(AbstractC1100190ecw absConversation, C1100420edJ context) {
                Intrinsics.checkNotNullParameter(absConversation, "absConversation");
                Intrinsics.checkNotNullParameter(context, "context");
                return new PigeonConversation(absConversation, context.LIZIZ.LIZIZ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DefaultFrontierImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 87;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DefaultHttpImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new SendUdpAddressRequestTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InitSplashAdTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new UGDesktopAppLauncherOptTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new MaterialSchemaLauncherTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InitObeyTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InitWidgetTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new IAccountService.ILoginOrLogoutListener() { // from class: X.0jYA
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LoginOrLogoutListenerImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "Account_Failed");
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder, "newBuilder(...)");
                    TerminalMonitor.monitorStatusRate("flower_integration_login_rate", -1, eventJsonBuilderNewBuilder.build());
                    return;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder2, "newBuilder(...)");
                            TerminalMonitor.monitorStatusRate("flower_integration_login_rate", 3, eventJsonBuilderNewBuilder2.build());
                            C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "ACCOUNT_LOGOUT");
                            C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "onAccountRefresh() 调用dog的onAccountRefresh");
                            C1157360g79.LIZ().onAccountRefresh(false);
                            return;
                        }
                        return;
                    }
                    EventJsonBuilder eventJsonBuilderNewBuilder3 = EventJsonBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder3, "newBuilder(...)");
                    TerminalMonitor.monitorStatusRate("flower_integration_login_rate", 2, eventJsonBuilderNewBuilder3.build());
                    C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "ACCOUNT_SWITCH");
                    C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "onAccountRefresh() 调用dog的onAccountRefresh");
                    C1157360g79.LIZ().onAccountRefresh(true);
                    return;
                }
                EventJsonBuilder eventJsonBuilderNewBuilder4 = EventJsonBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder4, "newBuilder(...)");
                TerminalMonitor.monitorStatusRate("flower_integration_login_rate", 1, eventJsonBuilderNewBuilder4.build());
                C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "ACCOUNT_LOGIN");
                C1147990fs2.LIZ("LoginOrLogoutListenerImpl", "onAccountRefresh() 调用dog的onAccountRefresh");
                C1157360g79.LIZ().onAccountRefresh(true);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 28;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Object() { // from class: X.0f8f
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Object() { // from class: X.0f8g
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("close_friends_widget_manager_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return C1532150pre.LJ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DyliteAssistantAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DyliteAssistantAnchorImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new AssistantPopover();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new OnInnerPushStateChangeListener() { // from class: X.0fbf
            @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
            public final void onInnerPushDismiss() {
            }

            @Override // com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener
            public final void onInnerPushShow() {
                PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InterfaceC1138280fcN() { // from class: X.0fcM
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InterfaceC1128960fNL() { // from class: X.0fbc
            @Override // X.InterfaceC1128960fNL
            public final void LIZ(Boolean bool) {
                if (bool != null && bool.booleanValue()) {
                    PopViewManager.LIZ(DyliteAssistantPopViewTrigger.LIZ);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return PendantTypeService.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantPitayaExpV2.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteHomePageSettingServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("tool_service");
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static final Object invoke$252(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.id.emf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.id.emc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return EzHomePage.getMPFHomeTabBubbleAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_low_mau_data_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return EzHomePage.getMPFHomeTabBubbleAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new MFTaskPageComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new MPFGoldBoosterGroup();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new MPFPendantGroup();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("repo_pendant_gray_service");
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_low_back_task_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InterfaceC1146050fou() { // from class: X.18Ay
            @Override // X.InterfaceC1146050fou
            public final boolean LIZIZ(Context context, String str) {
                if (context == null || str == null || str.length() == 0) {
                    return false;
                }
                TimonCalendarManager.INSTANCE.getClass();
                return C1748690vUu.LIZIZ(TimonCalendarManager.LIZIZ(str));
            }

            @Override // X.InterfaceC1146050fou
            public final void LIZLLL(Context context, String str, final C1146100foz callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (context != null && str != null && str.length() != 0) {
                    TimonCalendarManager.INSTANCE.getClass();
                    final List<EventRecord> listLIZIZ = TimonCalendarManager.LIZIZ(str);
                    if (listLIZIZ.isEmpty()) {
                        callback.onResult(true, ResultCode.Success, "event not found");
                        return;
                    }
                    for (final EventRecord eventRecord : listLIZIZ) {
                        TimonCalendarManager.INSTANCE.deleteEvent(context, eventRecord.getEventId(), new ICalendarEventCallback() { // from class: X.18Az
                            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                if (!z) {
                                    callback.onResult(z, errorCode, msg);
                                } else if (listLIZIZ.indexOf(eventRecord) == listLIZIZ.size() - 1) {
                                    callback.onResult(z, errorCode, msg);
                                }
                            }
                        });
                    }
                    return;
                }
                callback.onResult(false, ResultCode.ArgumentError, "invalid event params");
            }

            @Override // X.InterfaceC1146050fou
            public final void LIZ(Context context, String str, String str2, long j, int i, int i2, int i3, C1146090foy callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (context != null && str2 != null && str2.length() != 0 && i > 0) {
                    TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                    timonCalendarManager.getClass();
                    if (C1748690vUu.LIZIZ(TimonCalendarManager.LIZIZ(str2))) {
                        callback.onResult(true, ResultCode.Success, "insert success");
                        return;
                    }
                    EventRecord eventRecord = new EventRecord();
                    eventRecord.setTitle(str2);
                    eventRecord.setStartTime(j);
                    eventRecord.setEndTime((i * 60 * 1000) + j);
                    eventRecord.setRepeat(true);
                    if (str == null) {
                        str = "";
                    }
                    eventRecord.setEventId(str);
                    eventRecord.setRepeatFrequency("DAILY");
                    eventRecord.setRepeatCount(Integer.valueOf(i2));
                    eventRecord.setAlarmMinutes(Integer.valueOf(i3));
                    eventRecord.LJIIIZ(1);
                    timonCalendarManager.insertOrUpdate(context, eventRecord, callback);
                    return;
                }
                callback.onResult(false, ResultCode.ArgumentError, "invalid event params");
            }

            @Override // X.InterfaceC1146050fou
            public final void LIZJ(Context context, String str, int i, int i2, int i3, int i4, int i5, C1146080fox callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (context != null && str != null && str.length() != 0 && i2 > 0) {
                    TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                    timonCalendarManager.getClass();
                    if (C1748690vUu.LIZIZ(TimonCalendarManager.LIZIZ(str))) {
                        callback.onResult(true, ResultCode.Success, "insert success");
                        return;
                    }
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5) + i4, i, 0);
                    long time = calendar2.getTime().getTime();
                    EventRecord eventRecord = new EventRecord();
                    eventRecord.setTitle(str);
                    eventRecord.setStartTime(time);
                    eventRecord.setEndTime((i2 * 60 * 1000) + time);
                    eventRecord.setRepeat(true);
                    eventRecord.setRepeatFrequency("DAILY");
                    eventRecord.setRepeatCount(Integer.valueOf(i3));
                    eventRecord.setAlarmMinutes(Integer.valueOf(i5));
                    eventRecord.LJIIIZ(1);
                    timonCalendarManager.insertOrUpdate(context, eventRecord, callback);
                    return;
                }
                callback.onResult(false, ResultCode.ArgumentError, "invalid event params");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("DylitePendantOhrComponent");
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SmartOHRService smartOHRService = C1212510hY6.LIZ;
        return C1212510hY6.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("repo_coin_award_exit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return EzHomePage.getMPFHomeTabBubbleAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new FeedTaskCardModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("feed_task_guide_card_repo_name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Object() { // from class: X.0flY
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        BigRedPacketDialogTask.Companion.LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDialogDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDialogDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return EzHomePage.getMPFHomeTabBubbleAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("feed_task_guide_card_repo_name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("tab_bubble_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DylitePendantOhrComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return HomeEntranceMobServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1138290fcO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("task_page_optimize");
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DowngradeServerTimeServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return HomeEntranceMobServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Task.callInBackground(new Callable() { // from class: X.0fB4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                try {
                    AccountProxyService.userService().addUserChangeListener(ProfileCollectWidgetManager.LJII);
                    ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), ProfileCollectWidgetManager.LJIIIIZZ, false, 2, null);
                    IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
                    if (imMainProxy != null) {
                        imMainProxy.registerAppStateCallback(ProfileCollectWidgetManager.LJI);
                    }
                    IAwemeCollectEventDispatcher iAwemeCollectEventDispatcherLIZJ = AwemeCollectEventDispatcherServiceImp.LIZJ();
                    C1121370fB6 c1121370fB6 = ProfileCollectWidgetManager.LJFF;
                    ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    iAwemeCollectEventDispatcherLIZJ.LIZ(c1121370fB6, (LifecycleOwner) topActivity);
                    EventBus.getDefault().register(profileCollectWidgetManager);
                    ProfileCollectWidgetManager.LIZJ = ProfileCollectWidgetRepo.LIZ.getInt("current_mode", 4);
                    ALog.e("ProfileCollectWidgetManager", "initObservers().");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.w.pro74", "inobs2", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("ProfileCollectWidgetManager", "initObservers() failed.");
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("MONEY_LITE_TAB_SWIPE_GUIDE");
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C20548015Lv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 259200;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new EaseCubicInterpolator();
    }

    public static final Object invoke$34(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InterfaceC21655219iF() { // from class: X.0ewN
            @Override // X.InterfaceC21655219iF
            public final void LIZ(long j, String str, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC21655219iF
            public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC21655219iF
            public final void LIZIZ(long j) {
                C1112250ewO.LIZ = System.currentTimeMillis();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shopping_app_widget_sp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shopping_app_widget_sp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new PthreadTimer("UGPopupListener$timer$2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ThreadPoolHelper.getDefaultExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new IconPreloadService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1111850evk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ShoppingIconManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ShoppingWidgetWithUGManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DesktopAppServiceImpl.LJIIZILJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DesktopAppServiceImpl.LJIIZILJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 31457279;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 20;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_degrade", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("pendant_bubble_tips_manager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new InterfaceC705590RfG() { // from class: X.0fnw
            @Override // X.InterfaceC705590RfG
            public final long getALogSimpleWriteFuncAddr() {
                return ALog.getALogSimpleWriteFuncAddr();
            }

            @Override // X.InterfaceC705590RfG
            public final void LIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1145350fnm.LIZJ(C1145460fnx.LIZIZ, message);
            }

            @Override // X.InterfaceC705590RfG
            public final void LIZIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1145350fnm.LJ(C1145460fnx.LIZIZ, message);
            }

            @Override // X.InterfaceC705590RfG
            public final void logD(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1145350fnm.LIZ(C1145460fnx.LIZIZ, message);
            }

            @Override // X.InterfaceC705590RfG
            public final void logE(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1145350fnm.LIZIZ(C1145460fnx.LIZIZ, message);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("ug_boot_prefetch");
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 233;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 31;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 34;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 42;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_widget_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return SearchRetrofitHelper.LIZ("https://i.snssdk.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1121890fBw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c09);
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c0e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c07);
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e6b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d4490);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e77);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c0d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e6a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e7c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e7a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e75);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c0a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e79);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.layout.__res_0x7f0d2c06);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CountDownTimerComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new TaskSubmitter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new TaskParser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(R.id.z7f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("TemplateInfoTestActivity");
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DAVLoggerListener() { // from class: X.0eZP
            @Override // com.ss.ugc.android.davinciresource.jni.DAVLoggerListener
            public final void onLog(DAVLogLevel dAVLogLevel, String str) {
                int i;
                if (dAVLogLevel == null) {
                    i = -1;
                } else {
                    i = C1097960eZL.LIZ[dAVLogLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    C20845416av c20845416av = C20845416av.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("DAVResource:");
                                    sb.append(str);
                                    C1G59.LIZLLL(c20845416av, "DavinciAPI", StringBuilderCache.release(sb));
                                    return;
                                }
                                C20845416av c20845416av2 = C20845416av.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DAVResource:");
                                sb2.append(str);
                                C1G59.LJII(c20845416av2, "DavinciAPI", StringBuilderCache.release(sb2));
                                return;
                            }
                            C20845416av c20845416av3 = C20845416av.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DAVResource:");
                            sb3.append(str);
                            C1G59.LJIJI(c20845416av3, "DavinciAPI", StringBuilderCache.release(sb3));
                            return;
                        }
                        C20845416av c20845416av4 = C20845416av.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DAVResource:");
                        sb4.append(str);
                        C1G59.LJIILJJIL(c20845416av4, "DavinciAPI", StringBuilderCache.release(sb4));
                        return;
                    }
                    C20845416av c20845416av5 = C20845416av.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("DAVResource:");
                    sb5.append(str);
                    C1G59.LIZLLL(c20845416av5, "DavinciAPI", StringBuilderCache.release(sb5));
                    return;
                }
                C20845416av c20845416av6 = C20845416av.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("DAVResource:");
                sb6.append(str);
                C1G59.LJIIZILJ(c20845416av6, "DavinciAPI", StringBuilderCache.release(sb6));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new NLELoggerListener() { // from class: X.0f23
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                int i;
                if (logLevel == null) {
                    i = -1;
                } else {
                    i = C1097850eZA.LIZ[logLevel.ordinal()];
                    if (i == 1) {
                        return;
                    }
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                C0SR4 c0sr4 = C0SR4.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLE ");
                                sb.append(str);
                                C1145350fnm.LIZIZ(c0sr4, StringBuilderCache.release(sb));
                                return;
                            }
                            return;
                        }
                        C0SR4 c0sr42 = C0SR4.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NLE ");
                        sb2.append(str);
                        C1145350fnm.LJ(c0sr42, StringBuilderCache.release(sb2));
                        return;
                    }
                    C0SR4 c0sr43 = C0SR4.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("NLE ");
                    sb3.append(str);
                    C1145350fnm.LIZJ(c0sr43, StringBuilderCache.release(sb3));
                    return;
                }
                C0SR4 c0sr44 = C0SR4.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("NLE ");
                sb4.append(str);
                C1145350fnm.LIZ(c0sr44, StringBuilderCache.release(sb4));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 20;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CutSameGamePlayEffectHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CutSameServerProcessHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return HomeEntranceMobServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1145270fne();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("polaris_config_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("watch_video_manager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AdsUriJumperServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AdsUriJumperServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new BigAwardTimerSecondTick();
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1125700fI5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1125560fHr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CoinPendantClientAiHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("CoinManager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1103270ehu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("PendantClientAiHelper", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SmartOHRService smartOHRService = C1212510hY6.LIZ;
        return C1212510hY6.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("pendant_default_position_exp");
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C976580bPZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("SmartVideoTestActivity");
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DAVLoggerListener() { // from class: X.0eZO
            @Override // com.ss.ugc.android.davinciresource.jni.DAVLoggerListener
            public final void onLog(DAVLogLevel dAVLogLevel, String str) {
                int i;
                if (dAVLogLevel == null) {
                    i = -1;
                } else {
                    i = C1097950eZK.LIZ[dAVLogLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    C20845416av c20845416av = C20845416av.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("DAVResource:");
                                    sb.append(str);
                                    C1G59.LIZLLL(c20845416av, "DavinciAPI", StringBuilderCache.release(sb));
                                    return;
                                }
                                C20845416av c20845416av2 = C20845416av.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DAVResource:");
                                sb2.append(str);
                                C1G59.LJII(c20845416av2, "DavinciAPI", StringBuilderCache.release(sb2));
                                return;
                            }
                            C20845416av c20845416av3 = C20845416av.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DAVResource:");
                            sb3.append(str);
                            C1G59.LJIJI(c20845416av3, "DavinciAPI", StringBuilderCache.release(sb3));
                            return;
                        }
                        C20845416av c20845416av4 = C20845416av.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DAVResource:");
                        sb4.append(str);
                        C1G59.LJIILJJIL(c20845416av4, "DavinciAPI", StringBuilderCache.release(sb4));
                        return;
                    }
                    C20845416av c20845416av5 = C20845416av.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("DAVResource:");
                    sb5.append(str);
                    C1G59.LIZLLL(c20845416av5, "DavinciAPI", StringBuilderCache.release(sb5));
                    return;
                }
                C20845416av c20845416av6 = C20845416av.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("DAVResource:");
                sb6.append(str);
                C1G59.LJIIZILJ(c20845416av6, "DavinciAPI", StringBuilderCache.release(sb6));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("tool_service");
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AdsUriJumperServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ShortVideoTaskDummyServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AdsUriJumperServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("flame_sub_pendant");
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("dylite_task_page_widget_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static final Object invoke$583(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return C1532150pre.LJ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_enhance_award_num", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("repo_pendant_type_service");
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("gift_status");
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("allowance_video_time_limit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DecimalFormat("0.00");
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("playlet_video_CountDownCacheHelper");
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("camera_app_widget_sp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("pendant_photo_time_limit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GoldBoosterDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_unlogin_task", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_desktop_app_data_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_desktop_app_data_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new BargainStartupDialogTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Keva.getRepo("DiversionKeyStoreManager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_desktop_app_data_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new BulletSettings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1098030eZS(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1113730eym();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new DavNetWorker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1098950eaw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new ReverseVideoHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (ISplashAdDebugService) ServiceManager.get().getService(ISplashAdDebugService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(DeviceUtils.isMiui());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(DeviceUtils.isOppo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return C1121490fBI.LIZLLL.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(DeviceUtils.isVivo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return GsonHolder.LIZIZ().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("hunter_init_ug_ak", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "NovelSdkAwpModel", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ISimPlayerService.Companion.get().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("ug_widget_guide_device_settings", true);
        } catch (Throwable unused) {
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("ug_widget_mob_refactor_settings", true);
        } catch (Throwable unused) {
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1140120ffL.LIZ.getClass();
        return Boolean.valueOf(C1150120fvT.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(DeviceUtils.isVivo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        if (C8389039k.LIZ()) {
            return "familiar_close_friends_float_guide_video_v2";
        }
        return "familiar_close_friends_float_guide_video";
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        InitAllServiceDefaultImpl.LJJI().LJIIJJI(ApplicationHolder.getApplication());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ISimPlayerService.Companion.get().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1148440fsl c1148440fsl = (C1148440fsl) ContactsDialogUIConfigs.LIZIZ.getValue();
        if (c1148440fsl == null) {
            return ContactsDialogUIConfigs.LIZ;
        }
        return c1148440fsl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ec_search_cancel_repeat_chunk", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ().assistantAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return DyliteAssistantServiceDowngradeImpl.LIZ().assistantAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1101490ef2 c1101490ef2 = C1102470egc.LIZ;
        return String.valueOf(C1102470egc.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1101490ef2 c1101490ef2 = C1102470egc.LIZ;
        return String.valueOf(C1102470egc.LIZ.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Float.valueOf(ScreenUtils.getScreenHeight() * 0.9f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new IconData(AFLambdaS383S0000000_25.get$arr$(361));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new LottieData(AFLambdaS383S0000000_25.get$arr$(362));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new TipsData(AFLambdaS383S0000000_25.get$arr$(363));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new IconData(AFLambdaS383S0000000_25.get$arr$(364));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C0WJ2(PopType.POP_TYPE_DYNAMIC, PopKey.CREATION_PUBLISH_REWARD_POPUP.getValue(), -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(C1144030fle.LIZ.isLuckyBagBottomEntrance());
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(C1144030fle.LIZ.isLuckyBagRightFirstEntrance());
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(LowMauWidgetAutoInstallExp.LIZ().getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (ITimerTaskService) ServiceManager.get().getService(ITimerTaskService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("dylite_home_tab_center_on_configuration_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().abTestService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        PlatformAbility.LIZIZ.getUg().LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_reduce_recommend_setting", 0));
    }

    public static final Object invoke$340(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_compensate", true);
        return bundle;
    }

    public static final Object invoke$341(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_compensate", true);
        return bundle;
    }

    public static final Object invoke$342(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_compensate", true);
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String bigBubbleUrl = TaskPageWidgetSettings.LIZ().getBigBubbleUrl();
        if (bigBubbleUrl == null) {
            return "snssdk2329://feed";
        }
        return bigBubbleUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZZIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (IEcomWidgetService) ServiceManager.get().getService(IEcomWidgetService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String blankAreaUrl = TaskPageWidgetSettings.LIZ().getBlankAreaUrl();
        if (blankAreaUrl == null) {
            return "snssdk2329://feed";
        }
        return blankAreaUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (IEcomWidgetService) ServiceManager.get().getService(IEcomWidgetService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (IEcomWidgetService) ServiceManager.get().getService(IEcomWidgetService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String smallBubbleUrl = TaskPageWidgetSettings.LIZ().getSmallBubbleUrl();
        if (smallBubbleUrl == null) {
            return "sslocal://router/proxy?_proxy_id_=luckycat_withdraw_page&_schema_params_=enter_from%3Dtask_page_widget%26bdx_monitor_append_params%3D%7B%22page_enter_from%22%3A%22task_page_widget%22%7D";
        }
        return smallBubbleUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().settingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return ISimPlayerService.Companion.get().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String bigBubbleUrl = TaskPageWidgetSettings.LIZ().getBigBubbleUrl();
        if (bigBubbleUrl == null) {
            return "snssdk2329://feed";
        }
        return bigBubbleUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String blankAreaUrl = TaskPageWidgetSettings.LIZ().getBlankAreaUrl();
        if (blankAreaUrl == null) {
            return "snssdk2329://feed";
        }
        return blankAreaUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SwitchOnOuterPushTask.LIZIZ().clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String smallBubbleUrl = TaskPageWidgetSettings.LIZ().getSmallBubbleUrl();
        if (smallBubbleUrl == null) {
            return "sslocal://router/proxy?_proxy_id_=luckycat_withdraw_page&_schema_params_=enter_from%3Dtask_page_widget%26bdx_monitor_append_params%3D%7B%22page_enter_from%22%3A%22task_page_widget%22%7D";
        }
        return smallBubbleUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(TeenModeServiceImpl.LIZ().isTeenModeON());
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String str = SearchRetrofitHelper.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-SEARCH_HOST>(...)");
        return SearchRetrofitHelper.LIZ(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_teen_mode_refresh_fix", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z;
        if (CJCcmWidgetExperiment.LIZ != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return SettingsManager.getInstance().getStringValue("search_widget_authority_settings", "search_widget");
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C19343610fH.LIZIZ.LIZ().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_share_fission_decouple_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("clear_pendant_reporting_flag", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("pendant_report_interval", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("task_token_separate_by_account", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_pendant_update_progress_0", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://activity.awemeughun.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().abTestService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().settingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().abTestService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().settingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z;
        if (HotspotWidgetExperiment.LIZ != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        CampaignLogger.INSTANCE.i("WelfareTaskManager", "task failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        BigAwardRuleManager.LIZ.getClass();
        BigAwardRuleManager.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        BigAwardRuleManager.LIZ.getClass();
        BigAwardRuleManager.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        BigAwardRuleManager.LIZ.getClass();
        BigAwardRuleManager.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new int[]{1, 2};
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().abTestService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().settingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1137170faa.LIZ(5, "RedCollectAnimationLayer", "Failed to playTopAnim. cause animView not found!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
        if (interfaceC1128410fMS != null) {
            interfaceC1128410fMS.LLLIIII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Map<String, String> taskPageWidgetGuideVideoResMap = TaskPageWidgetSettings.LIZ().getTaskPageWidgetGuideVideoResMap();
        if (taskPageWidgetGuideVideoResMap == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return taskPageWidgetGuideVideoResMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return AvOutsideServiceImpl.LIZ().settingsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(C1109640esB.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return VEUtils.createRTAudioWaveformMgr(2, 1, 44100, 33.0f, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: no loop, only play once, but not stop.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        NLE nle = NLE.LIZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: no loop, only play once, but not stop.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
        MomentDownloadPicConfig momentDownloadPicConfig = (MomentDownloadPicConfig) CloseSaveLocalUtils.LIZJ.getValue();
        if (momentDownloadPicConfig != null) {
            return momentDownloadPicConfig.getFallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEHangoutDesktopChannelGuideEnable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEHangoutDesktopChannelGuideType", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, Object> map = SearchLFeedInnerTopConfig.LIZLLL;
        Map map2 = (Map) settingsManager.getValueSafely("AWELFeedInnerSearchConfig", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchLFeedInnerTopConfig.Config config = SearchLFeedInnerTopDefault.LIZ;
        SearchLFeedInnerTopConfig.Config config2 = (SearchLFeedInnerTopConfig.Config) settingsManager.getValueSafely("AWELFeedInnerSearchDefault", SearchLFeedInnerTopConfig.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()), "zstd").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "open_shortcut_optimize_exp", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "widget_float_video_allow_focus_change", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "luckydog_init_optimizer", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "assistant_layout_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        C407900FsH c407900FsH = CommonPageBackEventOptExp.LIZ;
        C407900FsH c407900FsH2 = (C407900FsH) aBManager.getValueSafely(false, "common_page_back_event_opt", 31744, C407900FsH.class, c407900FsH);
        if (c407900FsH2 == null) {
            C407900FsH c407900FsH3 = CommonPageBackEventOptExp.LIZ;
            return c407900FsH;
        }
        return c407900FsH2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C2RecommendPreRenderAb.LIZ.getClass();
        return Boolean.valueOf(C1BTA.LIZIZ.LJIIJ("homepage_square", "homepage_hot_container"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_gold_widget_link_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_gold_widget_link_opt_with_feed_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cross_diversion_buoy_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        if (C8284035j.LIZ()) {
            return CFWidgetGuideTextSettings.LIZ;
        }
        return (C1120260f9J[]) SettingsManager.getInstance().getValueSafely("cf_widget_guide_config_text", C1120260f9J[].class, CFWidgetGuideTextSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (JsonObject) SettingsManager.getInstance().getValueSafely("close_friends_moment_configs", JsonObject.class, CloseFriendsSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (C1120040f8x[]) SettingsManager.getInstance().getValueSafely("close_widget_optimize_guide_config", C1120040f8x[].class, CloseWidgetOptimizeGuideConfigSettings.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = CommentBtmPageMapSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("comment_btm_pagemap", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (C1148440fsl) ABManager.getInstance().getValueSafely(true, "contact_authorization_ui_config", 31744, C1148440fsl.class, ContactsDialogUIConfigs.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_comment_dialog_conflict_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_comment_dialog_conflict_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantGrayService.class, false);
        if (serviceFromMap != null) {
            return (IPendantGrayService) serviceFromMap;
        }
        return DowngradePendantGrayServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        C1137860fbh c1137860fbh = DyliteAssistantPitayaExpV2.LIZ;
        C1137860fbh c1137860fbh2 = (C1137860fbh) aBManager.getValueSafely(true, "dylite_assistant_pitaya_exp_v2", 31744, C1137860fbh.class, c1137860fbh);
        if (c1137860fbh2 != null) {
            return c1137860fbh2;
        }
        return c1137860fbh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return new C1137860fbh(0, 120, 300, 300, 5, 0.0f, CollectionsKt__CollectionsKt.emptyList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AnrMonitorLuckyDogOpt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cold_start_gold_booster_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fps_version_opt_2600", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        JsonObject jsonObject = LiteTaskExperiment.LIZ;
        JsonObject jsonObject2 = (JsonObject) aBManager.getValueSafely(true, "lite_task", 31744, JsonObject.class, jsonObject);
        if (jsonObject2 == null) {
            JsonObject jsonObject3 = LiteTaskExperiment.LIZ;
            return jsonObject;
        }
        return jsonObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lucky_bag_entrance_sync_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "offline_watch_time_task_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "others_support_task_page_widget_pin_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pendant_scene_init_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pendant_init_thread_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "retain_dialog_finish_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_reward_ad_preload_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "reward_plugin_preload_enable_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_oppo_oneplus_realme_widget_pin_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_honor_widget_pin_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_miui_widget_pin_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_pre_create_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_pre_load_enable_for_new", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_view_frame_link_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_view_frame_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_vivo_widget_pin_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "try_pin_widget_for_vivo_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        AwemeStatsGroupApi.Companion companion = AwemeStatsGroupApi.Companion.LIZ;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AwemeStatsGroupApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AwemeStatsGroupApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("follow_push_invoke_dismiss_switch", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dylite_pendant_ohr_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dylite_pendant_ohr_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (LowDauUserApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(LowDauUserApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_toast_monitor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        LowActiveWidgetAutoInstallConfig lowActiveWidgetAutoInstallConfig = LowMauWidgetAutoInstallExp.LIZ;
        LowActiveWidgetAutoInstallConfig lowActiveWidgetAutoInstallConfig2 = (LowActiveWidgetAutoInstallConfig) aBManager.getValueSafely(true, "low_active_widget_auto_install_exp", 31744, LowActiveWidgetAutoInstallConfig.class, lowActiveWidgetAutoInstallConfig);
        if (lowActiveWidgetAutoInstallConfig2 == null) {
            LowActiveWidgetAutoInstallConfig lowActiveWidgetAutoInstallConfig3 = LowMauWidgetAutoInstallExp.LIZ;
            return lowActiveWidgetAutoInstallConfig;
        }
        return lowActiveWidgetAutoInstallConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        C1154210g24 c1154210g24 = TaskPageBackEventOpt.LIZ;
        C1154210g24 c1154210g242 = (C1154210g24) aBManager.getValueSafely(false, "task_page_back_event_opt", 31744, C1154210g24.class, c1154210g24);
        if (c1154210g242 == null) {
            C1154210g24 c1154210g243 = TaskPageBackEventOpt.LIZ;
            return c1154210g24;
        }
        return c1154210g242;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "douyinlite_luckycat_enable_standard_popup", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_lottie_disable_access_pz", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "mob_album_authorize_open", 31744, 0);
        Lazy lazy = MobAlbumAuthorizeExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "hp_hamb_lottie_offline_optimize", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (C775840UOt) ABManager.getInstance().getValueSafely(true, "push_guide_with_hot_search_combine_config", 31744, C775840UOt.class, HotspotPushGuideExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (C1121860fBt) ABManager.getInstance().getValueSafely(true, "hottrend_widget_guide_channel_config", 31744, C1121860fBt.class, HotspotWidgetChannelGuideFrequencyConfigExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_hottrend_widget_guide_combine_snackbar", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ImChatTogetherStatusSettings.LIZ;
        return (Map) settingsManager.getValueSafely("im_chatting_status_content_settings", Map.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C1740710vI2.LIZJ(), null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append("/Download/im_dynamic_emoji");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        C1114370ezo c1114370ezo = IMInlineSetting.LIZ;
        C1114370ezo c1114370ezo2 = (C1114370ezo) aBManager.getValueSafely(true, "im_pic_inline_config_key", 31744, C1114370ezo.class, c1114370ezo);
        if (c1114370ezo2 != null) {
            return c1114370ezo2;
        }
        return c1114370ezo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        Lazy lazy = ABImTestReduceRecommendSetting.LIZ;
        return Integer.valueOf(((Number) ABImTestReduceRecommendSetting.LIZ.getValue()).intValue() * 60 * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = IMGroupSettingsShowQRGroupListSettings.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("im_group_settings_show_qr_group_type", ArrayList.class, arrayList);
        if (arrayList2 == null) {
            ArrayList<String> arrayList3 = IMGroupSettingsShowQRGroupListSettings.LIZ;
            return arrayList;
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, ArrayList<String>> map = StreakLabelTextSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_streak_use_simplify_text_scene_config", Map.class, map);
        if (map2 == null) {
            Map<String, ArrayList<String>> map3 = StreakLabelTextSettings.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, ArrayList<String>> map = StreakUseLabelTextSceneSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_streak_use_label_text_scene_config", Map.class, map);
        if (map2 == null) {
            Map<String, ArrayList<String>> map3 = StreakUseLabelTextSceneSettings.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        InnerPushLegacyWidgetSettings.Config[] configArr = (InnerPushLegacyWidgetSettings.Config[]) SettingsManager.getInstance().getValueSafely("and_legal_widget_inner_push", InnerPushLegacyWidgetSettings.Config[].class, InnerPushLegacyWidgetSettings.DEFAULT);
        if (configArr == null) {
            return InnerPushLegacyWidgetSettings.INSTANCE.getDEFAULT();
        }
        return configArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_follow_small_widget_guide_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_icon_small_widget_guide_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = VideoTaskActivitiesSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("lvideo_theater_video_task_activities", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VideoTaskActivitiesSetting.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "lvt_videotask_use_flower", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        TokenUnionSDK.LIZ();
        ArrayList arrayList = new ArrayList();
        IServerTimeService iServerTimeServiceLIZJ = DowngradeServerTimeServiceImpl.LIZJ();
        if (iServerTimeServiceLIZJ != null) {
            iServerTimeServiceLIZJ.LIZ();
        }
        arrayList.add(new VerifyInterceptor());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "guidance_button_cancel_times", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = RPNormalSettings.LIZ;
        return (RPNormalConfig) settingsManager.getValueSafely("sf_redpacket_down_config", RPNormalConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1114060ezJ c1114060ezJ = PlayletAppWidgetGuideV2Setting.LIZ;
        C1114060ezJ c1114060ezJ2 = (C1114060ezJ) settingsManager.getValueSafely("playlet_app_widget_guide_style_v2_setting", C1114060ezJ.class, c1114060ezJ);
        if (c1114060ezJ2 == null) {
            C1114060ezJ c1114060ezJ3 = PlayletAppWidgetGuideV2Setting.LIZ;
            return c1114060ezJ;
        }
        return c1114060ezJ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_app_widget_style_new", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_collect_jump_path_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_app_widget_gd_label_guide", 31744, 0);
        Lazy lazy = Playlet42WidgetGdlabelGuideExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = PlayletInnerMethodExceptionScopeSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("playlet_inner_method_exception_scope", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_new_ui_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (PineappleF2fFollowCallbackApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PineappleF2fFollowCallbackApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (SocialCampaignApi.ApiInterface) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SocialCampaignApi.ApiInterface.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1105590ele c1105590ele = RelationCampaignSettings.LIZ;
        return (C1105590ele) settingsManager.getValueSafely("relation_campaign_config", C1105590ele.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_ve_c3", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_vq_score_sample_rate", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        UgProductDiversionConfig ugProductDiversionConfig = UgProductDiversionConfigSetting.LIZ;
        UgProductDiversionConfig ugProductDiversionConfig2 = (UgProductDiversionConfig) settingsManager.getValueSafely("ug_customs_product_diversion", UgProductDiversionConfig.class, ugProductDiversionConfig);
        if (ugProductDiversionConfig2 == null) {
            UgProductDiversionConfig ugProductDiversionConfig3 = UgProductDiversionConfigSetting.LIZ;
        } else {
            ugProductDiversionConfig = ugProductDiversionConfig2;
        }
        return ugProductDiversionConfig.getPackageNameList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchMiuiWidgetUpdateExperiment.LIZ;
        return (SearchMiuiWidgetUpdateExperiment.Config) aBManager.getValueSafely(true, "search_miui_widget_update_config", 31744, SearchMiuiWidgetUpdateExperiment.Config.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_widget_default_install_style_check_inactive_flag", 31744, 0);
        Lazy lazy = SearchWidgetDefaultCheckInactiveFlagExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_widget_default_install_style_inactive_flag", 31744, 0);
        Lazy lazy = SearchWidgetDefaultInactiveFlagExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_widget_default_install_style", 31744, 0);
        Lazy lazy = SearchWidgetDefaultInstallStyleExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_widget_refactor_to_ug", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_widget_words_to_guess", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1112200ewJ c1112200ewJ = SearchAiShouldShowWidgetHintSettings.LIZIZ;
        C1112200ewJ c1112200ewJ2 = (C1112200ewJ) settingsManager.getValueSafely("search_ai_should_show_widget_hint_settings", C1112200ewJ.class, c1112200ewJ);
        if (c1112200ewJ2 == null) {
            SearchAiShouldShowWidgetHintSettings.LIZ.getClass();
            return c1112200ewJ;
        }
        return c1112200ewJ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_local_words", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_scan_authority_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_ug_refactor_mob_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_widget_update_interval", 31744, 2000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_widget_update_interval_time_v2", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SearchRetrofitHelper searchRetrofitHelper = SearchRetrofitHelper.LIZ;
        return (SearchWidgetToastApi) ((IRetrofit) SearchRetrofitHelper.LJ.getValue()).create(SearchWidgetToastApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        SearchRetrofitHelper searchRetrofitHelper = SearchRetrofitHelper.LIZ;
        return (SuggestWordsApi) ((IRetrofit) SearchRetrofitHelper.LJ.getValue()).create(SuggestWordsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "max_friend_dialog_show_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "friend_dialog_show_interval", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "friend_fake_icon_overall_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "init_widget_task_dynamic_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ALog.i("VideoTaskCacheImpl", "on app enter background");
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (TaskPageWidgetSettingsModel) SettingsManager.getInstance().getValueSafely("task_page_widget_configs", TaskPageWidgetSettingsModel.class, TaskPageWidgetSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerIDLMethod(C0KOB.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C0KO8.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C534160KqR.class, XBridgePlatformType.ALL, "DEFAULT");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "task_page_widget_ui_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ug_camera_icon_adapter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1106510en8 c1106510en8 = WelfareSunlightTaskManager.LIZIZ.get("WelfareSunlightBottomView");
        if (c1106510en8 != null) {
            c1106510en8.LJJIII(WelfareSunlightTaskManager.LJFF, "sunlight_value");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "fold_phone_optimize_switch", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weather_widget_bg_refresh_location_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        BigAwardRuleManager.LIZ.getClass();
        BigAwardRuleManager.LIZ();
        BigAwardTaskManger.LIZ.getClass();
        C537801wT.LIZIZ(RunnableC1125630fHy.a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pendant_update_period_opt_exp", 31744, 45));
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "douyin_pendant_default_position_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "coin_pendant_ohr_predict", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1134720fWd c1134720fWd = C1136160fYx.LIZJ;
        if (c1134720fWd != null) {
            C1137170faa.LIZ(4, "BoxVideoTaskManager", "resume pendant from box video task");
            LuckyBirdServiceImpl.LIZ().LJIJ("box_video_task", c1134720fWd, null);
            C1136160fYx.LIZJ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_incentive_roi_hot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ug_pendant_video_info_use_thread_pool", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "can_enhance_pendant", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_show_not_active_view_when_unlogin", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_show_pendant_when_login", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        String stringValue = SettingsManager.getInstance().getStringValue("get_ecom_shopping_scm_version", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        Object value = GiftPendantStatusManager.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Keva) value).getString("scm_version", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ABManager aBManager = ABManager.getInstance();
        C403480Fl9 c403480Fl9 = LiveSmallWidgetCarouselExp.LIZ;
        C403480Fl9 c403480Fl92 = (C403480Fl9) aBManager.getValueSafely(true, "live_small_widget_carousel_config", 31744, C403480Fl9.class, c403480Fl9);
        if (c403480Fl92 != null) {
            return c403480Fl92;
        }
        return c403480Fl9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pendant_layout_clip_children_opt_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lucky_cat_pendant_fake_progress_algorithm", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pendant_update_period_exp", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1110760etz c1110760etzLIZIZ;
        ISceneStrategyConfigProviderService iSceneStrategyConfigProviderServiceLJ = SceneStrategyConfigProviderServiceImpl.LJ();
        if (iSceneStrategyConfigProviderServiceLJ != null) {
            c1110760etzLIZIZ = iSceneStrategyConfigProviderServiceLJ.LIZIZ();
        } else {
            c1110760etzLIZIZ = null;
        }
        DesktopAppManager.LJFF = c1110760etzLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1110210et6 c1110210et6LIZJ;
        ISceneStrategyConfigProviderService iSceneStrategyConfigProviderServiceLJ = SceneStrategyConfigProviderServiceImpl.LJ();
        if (iSceneStrategyConfigProviderServiceLJ != null) {
            c1110210et6LIZJ = iSceneStrategyConfigProviderServiceLJ.LIZJ();
        } else {
            c1110210et6LIZJ = null;
        }
        DesktopAppManager.LIZLLL = c1110210et6LIZJ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1110630etm c1110630etmLIZLLL;
        ISceneStrategyConfigProviderService iSceneStrategyConfigProviderServiceLJ = SceneStrategyConfigProviderServiceImpl.LJ();
        if (iSceneStrategyConfigProviderServiceLJ != null) {
            c1110630etmLIZLLL = iSceneStrategyConfigProviderServiceLJ.LIZLLL();
        } else {
            c1110630etmLIZLLL = null;
        }
        DesktopAppManager.LJIIIIZZ = c1110630etmLIZLLL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dynamic_shortcut_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_desktop_icon_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_check_min_index", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("im_sdk_mark_conv_delete_fallback", 0);
        Lazy lazy = SdkOptionsMarkConvDeleteFallback.LIZ;
        if (intValue != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sdk_max_stranger_count_per_refresh", CameraPositionSearchWaitTime.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sdk_max_stranger_count", 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (int[]) SettingsManager.getInstance().getValueSafely("im_sdk_ws_performance_monitor_white_list", int[].class, SdkOptionsWsPerformanceMonitorWhiteListExperiment.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZJ("init taskExecutor", "hangout_widget");
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("hangout_widget");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "HangoutWidgetUtils$taskExecutor$2_invoke");
            final TransmitHandler transmitHandler2 = transmitHandler;
            return new Executor() { // from class: X.07lJ
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    transmitHandler2.post(runnable);
                }
            };
        }
        return new Executor() { // from class: X.01cj
            @Override // java.util.concurrent.Executor
            public final void execute(final Runnable runnable) {
                Task.callInBackground(new Callable() { // from class: X.01ci
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        runnable.run();
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$130(kotlin.jvm.internal.AFLambdaS323S0000000_25 r3) {
        /*
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r1 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            java.lang.String r0 = "LuckyCatConfigManager.getInstance()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            X.0g5q r3 = r1.getAppInfo()
            r2 = 0
            if (r3 == 0) goto L2e
            java.lang.String r1 = r3.LIZIZ
        L12:
            java.lang.String r0 = "local_test"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2c
            if (r3 == 0) goto L1e
            java.lang.String r2 = r3.LIZIZ
        L1e:
            java.lang.String r0 = "local_tiger"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L2c
            r0 = 0
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2c:
            r0 = 1
            goto L27
        L2e:
            r1 = r2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS323S0000000_25.invoke$130(kotlin.jvm.internal.AFLambdaS323S0000000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            return (CloseFriendsSettingsModel) GsonUtil.fromJson(String.valueOf((JsonObject) CloseFriendsSettings.LIZIZ.getValue()), CloseFriendsSettingsModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ex.CloseFriendsSettings$model$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new CloseFriendsSettingsModel();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        int size;
        List<String> widgetCloseGuideVideoResV2 = CloseFriendsSettings.LIZ().getWidgetCloseGuideVideoResV2();
        int i = 0;
        if (widgetCloseGuideVideoResV2 != null) {
            size = widgetCloseGuideVideoResV2.size();
        } else {
            size = 0;
        }
        SparseArray sparseArray = new SparseArray(size);
        if (widgetCloseGuideVideoResV2 != null) {
            for (Object obj : widgetCloseGuideVideoResV2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sparseArray.put(i, obj);
                i = i2;
            }
        }
        return sparseArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Room.class, new RoomTypeAdapter());
        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            int[] iArr = AbEmojiFlashingBlackListSettings.LIZ;
            int[] iArr2 = (int[]) settingsManager.getValueSafely("im_emoji_flashing_black_settings", int[].class, iArr);
            if (iArr2 != null) {
                return iArr2;
            }
            return iArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.ex.AbEmojiFlashingBlackListSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AbEmojiFlashingBlackListSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        return (IShortVideoTaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(GoldBoosterKtxKt.LIZ).addConverterFactory(new C1290210jZQ()).build().create(IShortVideoTaskApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1103230ehq c1103230ehq = IntelligentPopupExperiment.LIZ;
            C1103230ehq c1103230ehq2 = (C1103230ehq) aBManager.getValueSafely(true, "intelligent_popup_settings", 31744, C1103230ehq.class, c1103230ehq);
            if (c1103230ehq2 == null) {
                C1103230ehq c1103230ehq3 = IntelligentPopupExperiment.LIZ;
                return c1103230ehq;
            }
            return c1103230ehq2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int138.IntelligentPopupExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1103230ehq c1103230ehq4 = IntelligentPopupExperiment.LIZ;
            return IntelligentPopupExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1117650f56.LIZIZ();
        C1117710f5C.LJ(String.valueOf(TaskPageWidgetGuideManage.LIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAppWidgetShow is called, TaskPageWidgetGuideManage.mCurBubbleType = ");
        sb.append(TaskPageWidgetGuideManage.LIZ());
        ALog.i("TaskPageAppWidgetProvider", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1117650f56.LIZIZ();
        C1117710f5C.LJ(String.valueOf(TaskPageWidgetGuideManage.LIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAppWidgetShow is called, TaskPageWidgetGuideManage.mCurBubbleType = ");
        sb.append(TaskPageWidgetGuideManage.LIZ());
        ALog.i("TaskPageAppWidgetActionNew", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean booleanValue = false;
        if (AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathEnabled()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "camera_app_widget_effect_path_available_for_certain_users", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean booleanValue = false;
        if (AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathEnabled()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "camera_app_widget_open_slip_in_non_effect_path", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            Object valueSafely = SettingsManager.getInstance().getValueSafely("notice_unread_type_black_list", int[].class, NoticeUnreadTypeBlackList.LIZ);
            if (valueSafely instanceof int[]) {
                return (int[]) valueSafely;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.exp12.NoticeUnreadTypeBlackList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            int[] iArr = NoticeUnreadTypeBlackList.LIZ;
            return NoticeUnreadTypeBlackList.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = ActivityCardResourceStore.LIZ;
        Object objFromJson = null;
        try {
            objFromJson = ((Gson) ActivityCardResourceStore.LJ.getValue()).fromJson(ActivityCardResourceStore.LIZLLL.getString("activity_card_resource_setting", null), ActivityCardResource[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.act72.act73", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("throwable" + th + "  , key = activity_card_resource_setting");
        }
        return (ActivityCardResource[]) objFromJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean z = FeedPendantSettingsHolder.LIZ;
        Object objFromJson = null;
        try {
            objFromJson = ((Gson) FeedPendantSettingsHolder.LJ.getValue()).fromJson(FeedPendantSettingsHolder.LIZLLL.getString("aweme_activity_setting", null), UgAwemeActivitySetting.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.man.fee261", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("throwable" + th + "  , key = aweme_activity_setting");
        }
        return (UgAwemeActivitySetting) objFromJson;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0ei4] */
    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new InterfaceC1095010eUa() { // from class: X.0ei4
                public final List<String> LIZ;

                @Override // X.InterfaceC1095010eUa
                public final List<String> LIZIZ() {
                    return this.LIZ;
                }

                {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("multiImage");
                    arrayList.add("recommend_user");
                    arrayList.add("music_card");
                    arrayList.add("questionnaire");
                    arrayList.add("search_card");
                    arrayList.add("nearby_card");
                    this.LIZ = arrayList;
                }

                @Override // X.InterfaceC1095010eUa
                public final void LIZ(List<String> pageList) {
                    Intrinsics.checkNotNullParameter(pageList, "pageList");
                    ((ArrayList) this.LIZ).clear();
                    ((ArrayList) this.LIZ).addAll(pageList);
                }
            };
        }
        return (InterfaceC1095010eUa) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1117880f5T c1117880f5T = WidgetEnableSettingConfig.LIZ;
            C1117880f5T c1117880f5T2 = (C1117880f5T) settingsManager.getValueSafely("widget_enable_setting_config", C1117880f5T.class, c1117880f5T);
            if (c1117880f5T2 != null) {
                return c1117880f5T2;
            }
            return c1117880f5T;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.ex.WidgetEnableSettingConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return WidgetEnableSettingConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ALog.d("CapCutExcitationAfterPublish", "PopupV2Processor onShow");
        C1147100fqb.LIZIZ.mobShowSuccessEvent(C1147100fqb.LIZJ, 0, false);
        C1147100fqb.LIZ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_key", "jianying_excitation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("jianying_excitation_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.CapCutExcitationMobHelper", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.CapCutExcitationMobHelper", "mobPopupShow", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1147100fqb.LIZ = false;
        ALog.d("CapCutExcitationAfterPublish", "PopupV2Processor onDismiss");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_key", "jianying_excitation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("jianying_excitation_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.CapCutExcitationMobHelper", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.CapCutExcitationMobHelper", "mobPopupClick", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1133690fUy c1133690fUy;
        C1133690fUy[] c1133690fUyArr = C1136160fYx.LIZ;
        if (c1133690fUyArr != null && (c1133690fUy = c1133690fUyArr[2]) != null) {
            C1134720fWd c1134720fWdLIZ = C1134370fW4.LIZ(c1133690fUy);
            C1137170faa.LIZ(4, "BoxVideoTaskManager", "updatePendantList show pendant 2");
            LuckyBirdServiceImpl.LIZ().LJIJ("box_video_task", c1134720fWdLIZ, get$arr$(578));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1133690fUy c1133690fUy;
        C1133690fUy[] c1133690fUyArr = C1136160fYx.LIZ;
        if (c1133690fUyArr != null && (c1133690fUy = c1133690fUyArr[1]) != null) {
            C1134720fWd c1134720fWdLIZ = C1134370fW4.LIZ(c1133690fUy);
            C1137170faa.LIZ(4, "BoxVideoTaskManager", "updatePendantList show pendant 1");
            LuckyBirdServiceImpl.LIZ().LJIJ("box_video_task", c1134720fWdLIZ, get$arr$(579));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ALog.i("PendantTypeService", "preLoadAllowancePendantFinished");
        InterfaceC1128410fMS interfaceC1128410fMS = (InterfaceC1128410fMS) C1128380fMP.LIZ(InterfaceC1128410fMS.class);
        if (interfaceC1128410fMS != null) {
            interfaceC1128410fMS.LLLZZIL();
        }
        PendantLayerFactoryImpl.LJ().LIZ(get$arr$(599));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        if (C1110830eu6.LIZ == null) {
            try {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null && !currentActivity.isFinishing()) {
                    C1110830eu6.LIZIZ = new WeakReference<>(currentActivity);
                    C1110830eu6.LIZ = LoadingDialog.show(currentActivity, "");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.des.ut.des10", "showDoubleBallLoading$ug_legacy_api_release", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        List<AbstractC1110330etI> listLIZ;
        ISceneStrategyConfigProviderService iSceneStrategyConfigProviderServiceLJ = SceneStrategyConfigProviderServiceImpl.LJ();
        if (iSceneStrategyConfigProviderServiceLJ != null && (listLIZ = iSceneStrategyConfigProviderServiceLJ.LIZ()) != null) {
            for (AbstractC1110330etI abstractC1110330etI : listLIZ) {
                DesktopAppManager.LIZIZ.put(abstractC1110330etI.LIZ, abstractC1110330etI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        JSONObject jSONObject;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config");
        if (!(objLJIIJ instanceof JSONObject) || (jSONObject = (JSONObject) objLJIIJ) == null) {
            jSONObject = new JSONObject();
        }
        C1155770g4a c1155770g4a = new C1155770g4a();
        long jOptLong = jSONObject.optLong("settings_ready_pending_ms");
        if (jOptLong > 0) {
            c1155770g4a.LIZIZ = jOptLong;
        }
        long jOptLong2 = jSONObject.optLong("settings_not_ready_pending_ms");
        if (jOptLong2 > 0) {
            c1155770g4a.LIZJ = jOptLong2;
        }
        int iOptInt = jSONObject.optInt("proxy_trigger_update_settings_interval");
        if (iOptInt > 0) {
            c1155770g4a.LIZ = iOptInt * 1000;
        }
        c1155770g4a.LIZLLL = jSONObject.optInt("enable_pending_proxy", 1);
        C1160410gC4.LIZJ("SchemaProxyPendingSettingsConfig", c1155770g4a.toString());
        return c1155770g4a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0f53] */
    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = new C1117620f53(true, 600000, 10);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ABManager aBManager = ABManager.getInstance();
            C1117620f53 c1117620f53 = CoinWidgetRefreshOptExp.LIZ;
            Object valueSafely = aBManager.getValueSafely(true, "icon_widget_refresh_timing_opt", 31744, C1117620f53.class, c1117620f53);
            T t2 = c1117620f53;
            if (valueSafely != null) {
                t2 = valueSafely;
            }
            callResult.value = t2;
        }
        return (C1117620f53) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        ViewParent parent;
        Application application;
        ViewGroup viewGroup;
        BulletContainerView bulletContainerView = LynxViewContainerManager.LIZLLL;
        if (bulletContainerView == null || bulletContainerView.getVisibility() != 0) {
            ALog.i("LynxViewContainerManager", "releaseContainerView");
            LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_DESTROY);
            BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView2 != null) {
                bulletContainerView2.removeKitView();
            }
            BulletContainerView bulletContainerView3 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView3 != null) {
                bulletContainerView3.release();
            }
            BulletContainerView bulletContainerView4 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView4 != null) {
                parent = bulletContainerView4.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LynxViewContainerManager.LIZLLL);
            }
            if (LynxViewContainerManager.LJ != null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    application.unregisterActivityLifecycleCallbacks(LynxViewContainerManager.LJ);
                }
                LynxViewContainerManager.LJ = null;
            }
            LynxViewContainerManager.LIZLLL = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        try {
            Collection<PayTributeTask> collectionValues = PayTributeTaskManager.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (PayTributeTask payTributeTask : collectionValues) {
                payTributeTask.getClass();
                Task.callInBackground(new ACallableS412S0100000_25(payTributeTask, 18));
                ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(payTributeTask, 369));
            }
            PayTributeTaskManager.LIZIZ.clear();
            PayTributeTaskManager.LIZJ.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.tri.ta.PayTributeTaskManager$clearAllTask$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1127440fKt.LIZ.LIZ("PayTributeTaskManager", "clearAllTask e:" + th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        boolean asBoolean;
        try {
            JsonObject asJsonObject = C1137100faT.LIZ().LIZ().get("douyin_lite_coins_features").getAsJsonObject();
            asBoolean = asJsonObject.get("enable").getAsBoolean();
            ALog.i("CoinFeatureExperiment", "coinsFeature: " + asJsonObject + " enable:" + asBoolean);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.ex.CoinFeatureExperiment$settingsEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            asBoolean = false;
        }
        return Boolean.valueOf(asBoolean);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.AFLambdaS323S0000000_25 r4) {
        /*
            java.lang.ref.WeakReference<android.app.Activity> r0 = X.C1110830eu6.LIZIZ     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L25
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L14
            boolean r1 = r0.isFinishing()     // Catch: java.lang.Exception -> L25
            r0 = 1
            if (r1 != r0) goto L14
            goto L15
        L14:
            r0 = 0
        L15:
            r1 = 0
            if (r0 == 0) goto L1b
            X.C1110830eu6.LIZ = r1     // Catch: java.lang.Exception -> L25
            goto L40
        L1b:
            com.ss.android.ugc.aweme.qrcode.view.LoadingDialog r0 = X.C1110830eu6.LIZ     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L22
            r0.dismiss()     // Catch: java.lang.Exception -> L25
        L22:
            X.C1110830eu6.LIZ = r1     // Catch: java.lang.Exception -> L25
            goto L40
        L25:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.leg.api.des.ut.des10"
            java.lang.String r0 = "dismissDoubleBallLoading$ug_legacy_api_release"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "dismissDoubleBallLoading: e.message = "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "DesktopComponentGuideUt"
            com.ss.android.agilelogger.ALog.i(r0, r1)
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS323S0000000_25.invoke$67(kotlin.jvm.internal.AFLambdaS323S0000000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        if (((Boolean) SdkOptionsMarkConvDeleteFallback.LIZ.getValue()).booleanValue()) {
            C1103850eiq.LIZ().storeBoolean("mark_conv_delete_exp", false);
            return Boolean.FALSE;
        }
        boolean z = C1103850eiq.LIZ().getBoolean("mark_conv_delete_exp", false);
        if (ABManager.getInstance().getBooleanValue(true, "im_sdk_mark_conv_delete", 31744, true) && !z) {
            C1103850eiq.LIZ().storeBoolean("mark_conv_delete_exp", true);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        C1126860fJx c1126860fJx = new C1126860fJx(null, 0, 0, 0, null, Integer.valueOf(C3307019y.LIZ()), null);
        Float fValueOf = Float.valueOf(1.0f);
        C1134350fW2 c1134350fW2 = new C1134350fW2(new C1134270fVu("#80161823", null, fValueOf, new C1133780fV7("#00FFFFFF", fValueOf), c1126860fJx), null, null, null, null, null, null, null, null, null, null);
        C1133810fVA c1133810fVA = new C1133810fVA(false, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add("#FF7A54");
        arrayList.add("#D9255B");
        C1134320fVz c1134320fVz = new C1134320fVz(null, new C1134380fW5("点击赚钱", null, 9, null, arrayList, Boolean.TRUE, null, null, null, null, null, null, null, true, null), null, null, null, null, null);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("#FFF8F2");
        arrayList2.add("#FFD2A9");
        return new C1134720fWd(new C1133690fUy(c1134350fW2, null, new C1134280fVv(c1134320fVz, new C1134270fVu(null, arrayList2, null, null, null), null, null, null, null, null), null, c1133810fVA, null, null, 0, null), (List) null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_252 = get$arr$(454);
        linkedHashMap.put("setting_list_place_holder", new InterfaceC1095630eVa(aFLambdaS323S0000000_252) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_252, "layoutId");
                this.LIZ = aFLambdaS323S0000000_252;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_253 = get$arr$(455);
        linkedHashMap.put("publish_setting_video_sync_setting", new InterfaceC1095630eVa(aFLambdaS323S0000000_253) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_253, "layoutId");
                this.LIZ = aFLambdaS323S0000000_253;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_254 = get$arr$(456);
        linkedHashMap.put("scene_publish_action_bar", new InterfaceC1095630eVa(aFLambdaS323S0000000_254) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_254, "layoutId");
                this.LIZ = aFLambdaS323S0000000_254;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_255 = get$arr$(457);
        linkedHashMap.put("scene_publish_title_editor", new InterfaceC1095630eVa(aFLambdaS323S0000000_255) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_255, "layoutId");
                this.LIZ = aFLambdaS323S0000000_255;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_256 = get$arr$(458);
        linkedHashMap.put("scene_publish_title_bottom", new InterfaceC1095630eVa(aFLambdaS323S0000000_256) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_256, "layoutId");
                this.LIZ = aFLambdaS323S0000000_256;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_257 = get$arr$(459);
        linkedHashMap.put("scene_publish_recommend_hashtag", new InterfaceC1095630eVa(aFLambdaS323S0000000_257) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_257, "layoutId");
                this.LIZ = aFLambdaS323S0000000_257;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_258 = get$arr$(460);
        linkedHashMap.put("publish_setting_permission_setting", new InterfaceC1095630eVa(aFLambdaS323S0000000_258) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_258, "layoutId");
                this.LIZ = aFLambdaS323S0000000_258;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_259 = get$arr$(461);
        linkedHashMap.put("scene_publish_settings_list_v2", new InterfaceC1095630eVa(aFLambdaS323S0000000_259) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_259, "layoutId");
                this.LIZ = aFLambdaS323S0000000_259;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2510 = get$arr$(462);
        linkedHashMap.put("publish_setting_anchors_setting", new InterfaceC1095630eVa(aFLambdaS323S0000000_2510) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2510, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2510;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2511 = get$arr$(449);
        linkedHashMap.put("publish_setting_co_create_setting", new InterfaceC1095630eVa(aFLambdaS323S0000000_2511) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2511, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2511;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2512 = get$arr$(450);
        linkedHashMap.put("publish_setting_video_sync_setting_v2", new InterfaceC1095630eVa(aFLambdaS323S0000000_2512) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2512, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2512;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2513 = get$arr$(451);
        linkedHashMap.put("publish_setting_base_button_setting", new InterfaceC1095630eVa(aFLambdaS323S0000000_2513) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2513, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2513;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2514 = get$arr$(452);
        linkedHashMap.put("scene_publish_bottom_bar", new InterfaceC1095630eVa(aFLambdaS323S0000000_2514) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2514, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2514;
            }
        });
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_2515 = get$arr$(453);
        linkedHashMap.put("view_group_infini_hash_tag_list", new InterfaceC1095630eVa(aFLambdaS323S0000000_2515) { // from class: X.0eVZ
            public final Function0<Integer> LIZ;

            @Override // X.InterfaceC1095630eVa
            public final int getLayoutId() {
                return this.LIZ.invoke().intValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_2515, "layoutId");
                this.LIZ = aFLambdaS323S0000000_2515;
            }
        });
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS323S0000000_25 aFLambdaS323S0000000_25) {
        DylitePendantIcon dylitePendantIcon = new DylitePendantIcon(null, 0, 0, 0, null, Integer.valueOf(C3307019y.LIZ()), null);
        Float fValueOf = Float.valueOf(1.0f);
        C1132990fTq c1132990fTq = new C1132990fTq(new C1133000fTr(new C1133100fU1("#80161823", fValueOf, new C1133150fU6("#1AFFFFFF", fValueOf), dylitePendantIcon, null), null, null, null, null, null, null, null), null, null, null, null, null, null, null, "place_holder", null, null, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add("available_pos_list");
        arrayList.add("feed_recommend");
        arrayList.add("feed_follow");
        arrayList.add("feed_nearby");
        arrayList.add("familiar_tab");
        arrayList.add("video_detail");
        arrayList.add("search_general");
        arrayList.add("search_live");
        arrayList.add("im_half_screen_container");
        arrayList.add("im_half_screen_base");
        arrayList.add("share_more");
        arrayList.add("homepage_playlet_stream");
        arrayList.add("homepage_playlet_cinema");
        arrayList.add("playlet_center_page_cinema");
        arrayList.add("playlet_center_page_stream");
        arrayList.add("feed_ins_fullpage");
        arrayList.add("ecom_tab_shopping");
        arrayList.add("ecom_tab_follow");
        arrayList.add("feed_double_column");
        return new C1133650fUu(1, false, "", 20, null, 0, null, 2, true, null, -1, "", null, null, new C1133630fUs(null, null, arrayList, -1, null, null, null), null, null, null, null, Boolean.FALSE, c1132990fTq, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null);
    }
}
