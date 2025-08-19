package kotlin.jvm.internal;

import X.AbstractC2255141D8j;
import X.AbstractC2255311D9a;
import X.AnonymousClass0332;
import X.C0BI5;
import X.C0E5G;
import X.C0IIG;
import X.C0LQG;
import X.C10W6;
import X.C1218760hiB;
import X.C1234190i74;
import X.C1259300ilZ;
import X.C1389560m9f;
import X.C1490620omf;
import X.C14PS;
import X.C1700210uEi;
import X.C1727590uws;
import X.C1745550vPq;
import X.C1754050vdY;
import X.C1919570zwW;
import X.C19448610wD;
import X.C19903412nN;
import X.C1990707kE;
import X.C1BSH;
import X.C1CY6;
import X.C1CY8;
import X.C1CY9;
import X.C1CYA;
import X.C1CYE;
import X.C1CYH;
import X.C1CYJ;
import X.C1CYL;
import X.C1D02;
import X.C1D21;
import X.C1D53;
import X.C1D54;
import X.C1D55;
import X.C1D56;
import X.C1D57;
import X.C1D59;
import X.C1D5F;
import X.C1D96;
import X.C1D97;
import X.C1D9Y;
import X.C1DEG;
import X.C1DEJ;
import X.C1DNW;
import X.C1DOE;
import X.C1DQO;
import X.C1DR6;
import X.C1DRW;
import X.C1DRX;
import X.C1DZL;
import X.C2006507mm;
import X.C20464214vd;
import X.C2231991CHi;
import X.C2236201CXn;
import X.C2237451Cay;
import X.C2237461Caz;
import X.C2237881Cbf;
import X.C2237941Cbl;
import X.C2239041CdX;
import X.C2240371Cfg;
import X.C2242081CiR;
import X.C2243911ClO;
import X.C2244811Cmq;
import X.C2245571Co4;
import X.C2245621Co9;
import X.C2245671CoE;
import X.C2245861CoX;
import X.C2246251CpA;
import X.C2246271CpC;
import X.C2246911CqE;
import X.C2248281CsR;
import X.C2249841Cux;
import X.C2249891Cv2;
import X.C2249941Cv7;
import X.C2249951Cv8;
import X.C2250271Cve;
import X.C2251121Cx1;
import X.C2252141Cyf;
import X.C2253551D2g;
import X.C2255131D8i;
import X.C2255341D9d;
import X.C2255851DBc;
import X.C2256461DDl;
import X.C2260171DRs;
import X.C2260941DUr;
import X.C2260971DUu;
import X.C2262051DYy;
import X.C2262431DaA;
import X.C2264011Dci;
import X.C2264441DdP;
import X.C2265101DeT;
import X.C2266421Dgb;
import X.C2319031FjG;
import X.C2319721FkN;
import X.C319650CYe;
import X.C319730CYm;
import X.C387201Vr;
import X.C412070Fz0;
import X.C564690Lya;
import X.C580190MiU;
import X.C676260QXt;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C684930Qn2;
import X.C709802j7;
import X.InterfaceC1024860cfR;
import X.InterfaceC1234520i7b;
import X.InterfaceC2209471BSs;
import X.InterfaceC2232001CHj;
import X.InterfaceC2236361CYd;
import X.InterfaceC2236371CYe;
import X.InterfaceC2247911Crq;
import X.InterfaceC2254291D5c;
import X.InterfaceC2259521DPf;
import X.InterfaceC2260231DRy;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.yata.store.frontier.YataFrontierMessageDispatcher;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayConfig;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.shopping.ligo.strategy.LigoStrategyService;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySettingsForCompliance;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.classroom.service_api.api.IClassroomOuterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.expressecom.ExprRunner;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfAllTabPriorityStrategy;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfGuessLikeTabPriorityStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ott.cast.entity.play.CoverInfo;
import com.bytedance.ott.cast.entity.play.PlayConfig;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.cast.entity.play.live.LiveInfo;
import com.bytedance.ott.cast.entity.serivce.ICastNotificationService;
import com.bytedance.ott.cast.entity.spi.CastServiceManager;
import com.bytedance.ott.cast.entity.trace.TraceService;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.CastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.service.CastServiceHelper;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2PlayerEventConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.activitytab.experiment.ActivityTabUpdateExp;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeConfig;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeSettings;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallOpenService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.creation.SchemaValidCheck;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.detail.presenter.IMBatchDetailModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchGuideSearchBindSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchRVOptimize;
import com.ss.android.ugc.aweme.discover.absettings.StaggeredLayoutFixAB;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLiveLynxAsyncRender;
import com.ss.android.ugc.aweme.env.ToolsDebugExperiment;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityAB;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityABConfig;
import com.ss.android.ugc.aweme.experiment.AppLogInterceptorV1AB;
import com.ss.android.ugc.aweme.experiment.AppLogInterceptorV1Config;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.experiment.BootHomeStyleExperiment;
import com.ss.android.ugc.aweme.experiment.BusinessStyleConfig;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayOnSplashOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.HomeStyleConfig;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleLogSwitch;
import com.ss.android.ugc.aweme.experiment.MultiPoolRecycleReportTag;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.PluginDexImageOptAB;
import com.ss.android.ugc.aweme.experiment.PostTabWeakRefreshExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.experiment.ToastOptConfigAb;
import com.ss.android.ugc.aweme.experiment.ViewPagerDataSetChangeOpt;
import com.ss.android.ugc.aweme.experiment.ViewPagerWorkFlowOpt;
import com.ss.android.ugc.aweme.experiment.WeakRefreshConfig;
import com.ss.android.ugc.aweme.external.ui.RedPacketVideoServiceImpl;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeManager;
import com.ss.android.ugc.aweme.face2face.shake.ShakePushBlacklistSettings;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.beat.SlideEnterFamiliarRequestDotBeat;
import com.ss.android.ugc.aweme.familiar.notice.exp.FamiliarNoticeNewStoryConfigSettings;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper$requestSocialCount$1;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTAvatarDesensitizationConfigSetting;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTDotDesensitizationConfigSetting;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTHideDotEnterWithoutConsumeConfigSetting;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTLowConsumptionDepthConfigSetting;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTLowFrequencyConfigSetting;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPublishLandingWithoutConsumeConfigSetting;
import com.ss.android.ugc.aweme.familiar.tab.storytab.IProfileStoryTabHolderCreator;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.familiar.utils.FamiliarDelayTask;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.SingleColumnFeedPreloadOptAB;
import com.ss.android.ugc.aweme.feed.experiment.EnableXiGuaNative;
import com.ss.android.ugc.aweme.feed.experiment.MicroAppNoDiversionRV;
import com.ss.android.ugc.aweme.feed.experiment.ShowXiGuaRelatedBarOnly;
import com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveOptSetting;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeRelativePositionCalcExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.GeneralBootLandingExperiment;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendGuideUIExperiment;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendTagFromSelectAppExp;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.flower.packet.FlowerRedPacketButtonConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsPrivateProtocolConfig;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsPrivateProtocolExperiment;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.goldbooster.innerpush.StationLetterPushManager;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMContinuousRecordFixSetting;
import com.ss.android.ugc.aweme.im.abtest.IMPlatformInnerPushPromoteChatSetting;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheConfigExp;
import com.ss.android.ugc.aweme.im.abtest.IMWidgetGuideSetting;
import com.ss.android.ugc.aweme.im.audiorecord.AudioRecordDowngradeOpt;
import com.ss.android.ugc.aweme.im.audiorecord.AudioRecordMediaSessionOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBelongErrorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImColdStartFriendsOnlineNotifyExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFriendOnlinePushSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoDowngradeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.InnerPushManagerWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade.IMPushEvadeCheckCommonRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade.IMPushEvadeCheckMsgRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckCommonRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckConvRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckMsgRules;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMAudioKitSingleInstanceSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerBtnBgSettings;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialData;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.tickle.IMTickleSettingPageController;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushExitInfoSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.EmphasizedButtonGroup;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushAvoidAdWhiteListSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushBaseReverseExp;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushEmphasizedButtonGroupExp;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushMarketingThemeColorSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.ab.OptConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.banner.normativeness.AbsBaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.ProfileVisitorApi;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultComponentWhiteList;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.StickPointMusicAlg;
import com.ss.android.ugc.aweme.music.recent.RecentMusicManager;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.music.uipack.utils.RecentMusicHelper;
import com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteGuidePopViewManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteVolumeObserverManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.VoiceSceneServiceImpl;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinConfigsSettings;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.nunki.DelaySpreadExp;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.experiment.PadMoviePlayTogetherConfig;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.experiment.PadMoviePlayTogetherExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.experiment.PadBottomSheetDialogOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.business.feed.progress_bar.PadSeekBarHotZoneAB;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyExperiment;
import com.ss.android.ugc.aweme.payment.experiment.AdChargeShowOptExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletGrowthIAAPreloadExp;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextMutualFollowUpdate;
import com.ss.android.ugc.aweme.pineapple.RPBtnSettings;
import com.ss.android.ugc.aweme.playlet.experiment.ProfileMixTabNewMixSetting;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesDialogAutoCloseExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesEnterGuideExperiment;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabChangeCinemaBySkylightExp;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.setting.PluginPreDownloadBlacklist;
import com.ss.android.ugc.aweme.privacy.config.PrivacyVisibilityConfig;
import com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings;
import com.ss.android.ugc.aweme.privacy.experminent.XgPrivacyAwemeWhiteSettings;
import com.ss.android.ugc.aweme.privacy.publish.PublishPermissionTypeDowngrade;
import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.DeleteLocateLimit;
import com.ss.android.ugc.aweme.profile.experiment.PostLocateMagicNumberExp;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExpNotPrecise;
import com.ss.android.ugc.aweme.profile.experiment.ProfileItemShowOptSettings;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import com.ss.android.ugc.aweme.profile.panda.traceMonitor.ProfileTraceReportRate;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.HotsoonDraftEntranceManager;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt;
import com.ss.android.ugc.aweme.promotion.manager.SocialPromotionTaskManager;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import com.ss.android.ugc.aweme.property.CountdownOpt;
import com.ss.android.ugc.aweme.property.CountdownSupportMusicLoop;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDoubleColumnCardTagReverseExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchSettingsDisplayNameSettings;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTextMarkwonStructCacheExperiment;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.servicimpl.ABTestServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.EffectFetchServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.ab.IMSetReadState;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.ProfileTabAwemeHolderCreator;
import com.ss.android.ugc.aweme.social.camera.exp.SolidPathComponentDelayLoadExp;
import com.ss.android.ugc.aweme.social.schemacheck.SchemaCheckApi;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableMixBtnOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.PendantCloseSideBarCaptionAB;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabEmptyConfigSettings;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.PreviewAudioPlayState;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneApiRx;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceForLogService;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoBufferBarrierExp;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExp;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoQueueBufferExp;
import com.ss.android.ugc.aweme.xiaoyi.experiment.TimeRandom;
import com.ss.android.ugc.aweme.xrtc.XrtcMainProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditApplyEffectEnableVibrate;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipAutoUseLastScrollEffect;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.download.MusicBeatFileDownloadTask;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutClearSpanCacheExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutEnableStaggeredEndAlignOptExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutEnableStaggeredEndAlignOptExtExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerOffsetForCacheAdditionShiftOptimize;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class AFLambdaS346S0000000_48 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(738);
    public final int $t;

    public static AFLambdaS346S0000000_48 get$arr$(int i) {
        AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = (AFLambdaS346S0000000_48) arr$.get(i);
        if (aFLambdaS346S0000000_48 != null) {
            return aFLambdaS346S0000000_48;
        }
        arr$.compareAndSet(i, null, new AFLambdaS346S0000000_48(i));
        return (AFLambdaS346S0000000_48) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return YataFrontierMessageDispatcher.LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new WsDataReceiveListener() { // from class: X.1D5d
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SocialPromotionTaskManager.LIZ.getClass();
                SocialPromotionTaskManager.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return "longer_video/guide/cover_diagnose_guide.png";
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC2209471BSs() { // from class: X.1Cro
            public final void LIZ(String str, String str2, boolean z, boolean z2) {
                Function1<? super Aweme, Unit> function1;
                if (!Intrinsics.areEqual(str, "FAMILIAR") && (function1 = XrtcMainProxy.LIZIZ) != null) {
                    XrtcMainProxy xrtcMainProxy = XrtcMainProxy.LIZ;
                    function1.invoke(XrtcMainProxy.LIZ());
                }
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return "onReceiveConnectEvent  channel_id对不上，说明不是yata业务的长链消息，直接返回";
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return "onReceiveMsg 数据为null或者channelId不匹配 直接返回";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS346S0000000_48(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dialog_frequency_sp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("ToolsDownloadVideoInfoMapKeva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new RedPacketVideoServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int i = FamiliarShakeManager.LIZ;
        FamiliarShakeManager.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_local_life", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int i = FamiliarShakeManager.LIZ;
        FamiliarShakeManager.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new FTDHandlerManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("keva_familiar_dot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ShelfAllTabPriorityStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC2236371CYe() { // from class: X.1CYg
            @Override // X.InterfaceC2236371CYe
            public final int getTabId() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ShelfGuessLikeTabPriorityStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_local_life", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2243911ClO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return StationLetterPushManager.INSTANCE.isEnableToDisplayPush();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return StationLetterPushManager.INSTANCE.isEnableToDisplayPush();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC1234520i7b() { // from class: X.1Ct4
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FM5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<C1FME> list = C1FM2.LIZ;
                        C1FM2.LIZ(C1FM1.LIZ);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC1234520i7b() { // from class: X.1Ct5
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FM6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<C1FME> list = C1FM2.LIZ;
                        C1FM2.LIZ(C1FMB.LIZ);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return C2250271Cve.LIZIZ.LJIJJLI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C580190MiU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C580190MiU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMBatchDetailModel(7000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2264441DdP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2264441DdP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new Object() { // from class: X.1Caj
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2246271CpC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1745550vPq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new Object() { // from class: X.1CpQ
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2245861CoX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ImInnerPushManager.INSTANCE.isEnableToDisplayImAssemblePush();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return NoticeInnerPushManager.INSTANCE.isEnableToAssembleNoticePush();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMPushEvadeCheckCommonRules();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMPushEvadeCheckMsgRules();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMPushFilterCheckCommonRules();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMPushFilterCheckConvRules();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new IMPushFilterCheckMsgRules();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipManager$ptyHandler$2$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) throws JSONException {
                String string;
                IMModuleTag iMModuleTag;
                JSONObject jSONObject;
                JSONObject jSONObject2;
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    string = JSONObjectProtectorUtils.getString(message, "action_name");
                    iMModuleTag = IMModuleTag.SHARE_ICON_FLIP;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pitaya: ");
                    sb.append(message);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha159.IMShareIconFlipManager$ptyHandler$2$1", "ome", "org/json/JSONException", ProfileManager.VERSION);
                    IMLog2.LJFF(IMModuleTag.SHARE_ICON_FLIP, e);
                }
                if (string.equals("request")) {
                    String str = IMShareIconFlipManager.LIZ;
                    String string2 = JSONObjectProtectorUtils.getString(message, "group_id");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = JSONObjectProtectorUtils.getString(message, "enter_from");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    InterfaceC2247911Crq interfaceC2247911CrqLIZ = IMShareIconFlipManager.LIZ(string2, string3);
                    if (interfaceC2247911CrqLIZ == null || (jSONObject2 = interfaceC2247911CrqLIZ.LJIJ()) == null) {
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("enable", false);
                    }
                    IMLog2.LJIIJ(iMModuleTag, "1: " + jSONObject2 + ", " + ((ArrayList) IMShareIconFlipManager.LIZIZ).size(), null);
                    return jSONObject2;
                }
                if (string.equals("result")) {
                    String string4 = JSONObjectProtectorUtils.getString(message, "group_id");
                    String string5 = JSONObjectProtectorUtils.getString(message, "enter_from");
                    String string6 = JSONObjectProtectorUtils.getString(message, "trigger_source");
                    boolean z = JSONObjectProtectorUtils.getBoolean(message, "use_default_icon");
                    String str2 = IMShareIconFlipManager.LIZ;
                    String string7 = JSONObjectProtectorUtils.getString(message, "group_id");
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = JSONObjectProtectorUtils.getString(message, "enter_from");
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    InterfaceC2247911Crq interfaceC2247911CrqLIZ2 = IMShareIconFlipManager.LIZ(string7, string8);
                    if (interfaceC2247911CrqLIZ2 != null) {
                        Intrinsics.checkNotNull(string6);
                        interfaceC2247911CrqLIZ2.LIZLLL(string4, string5, string6, z, true);
                        jSONObject = new JSONObject();
                        jSONObject.put("ret", 1);
                    } else {
                        jSONObject = new JSONObject();
                        jSONObject.put("ret", 0);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("2: ");
                    sb2.append(jSONObject);
                    sb2.append(", ");
                    sb2.append(((ArrayList) IMShareIconFlipManager.LIZIZ).size());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    return jSONObject;
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new SimpleDateFormat("HH:mm:ss:SS");
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new OnLongPressInterceptListener() { // from class: X.1DfQ
            @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
            public final boolean onLongPressIntercept(float f, float f2) {
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2251121Cx1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2260171DRs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_local_life", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfAllTabPriorityStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC2236361CYd() { // from class: X.1CYf
            @Override // X.InterfaceC2236361CYd
            public final int getTabId() {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfGuessLikeTabPriorityStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_local_life", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("landing_frequency_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return System.getProperty("line.separator");
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DNW() { // from class: X.1DPh
            public final C1DQS LIZIZ = IMusicExternalServiceKt.LIZ().LJIIJ();

            @Override // X.C1DNW
            public final void LJFF() {
            }

            @Override // X.C1DNW
            public final void LJIILLIIL() {
            }

            @Override // X.C1DNW
            public final void LJIILJJIL(String str) {
                this.LIZIZ.ensureNotReachHere(str);
            }

            @Override // X.C1DNW
            public final void LJJII(JSONObject jSONObject) {
                try {
                    this.LIZIZ.monitorCommonLog("aweme_music_download_netdetect_log", "", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.mus23", "momunet1det1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.C1DNW
            public final void LJJIZ(String str) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", "change_music_page");
                c1ai2.LIZLLL("creation_id", str);
                this.LIZIZ.onEventV3("enter_search", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJLL(Function1 appendParams) {
                Intrinsics.checkNotNullParameter(appendParams, "appendParams");
                C1AI2 c1ai2 = new C1AI2();
                Intrinsics.checkNotNull(c1ai2);
                appendParams.invoke(c1ai2);
                this.LIZIZ.onEventV3("stickpoint_download_alg", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIILIIL(String str) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("url", str);
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                this.LIZIZ.onEventV3("ktv_audio_download_start", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIJI(String str) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_method", "click_more");
                c1ai2.LJ("enter_from", "change_music_page");
                c1ai2.LIZLLL("creation_id", str);
                this.LIZIZ.onEventV3("enter_song_category_list", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIIJZLJL(String str) {
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("errorDesc", "music id is null");
                c20306014Qt.LIZ.put("trace", str);
                this.LIZIZ.monitorStatusRate("aweme_music_download_error_rate", 4, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJIIL(String tabName, String str) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("tab_name", tabName);
                c1ai2.LIZLLL("previous_page", str);
                this.LIZIZ.onEventV3("enter_music_tab", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIFFI(String str, String str2) {
                C1AI2 c1ai2 = new C1AI2();
                if (str == null) {
                    str = "";
                }
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("click_type", str2);
                this.LIZIZ.onEventV3("music_search_banner_click", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJLIIL(Boolean bool, String str) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("url", str);
                c1ai2.LIZJ(bool, "isHitCache");
                this.LIZIZ.onEventV3("ktv_audio_download_cancel", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LIZLLL(int i, String str) {
                C1DQS c1dqs = this.LIZIZ;
                C1DNW.LIZ.getClass();
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("request_log", str);
                c20306014Qt.LIZ.put("action_type", Integer.valueOf(i));
                c1dqs.monitorStatusRate("video_cache_monitor", 0, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJJJJJL(String str, String str2) {
                C1AI2 c1ai2 = new C1AI2();
                if (str == null) {
                    str = "";
                }
                c1ai2.LJ("enter_from", str);
                if (str2 == null) {
                    str2 = "";
                }
                c1ai2.LJ("previous_page", str2);
                this.LIZIZ.onEventV3("music_search_page_show", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJI(String str, String str2, String str3) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("shoot_way", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("creation_id", str3);
                this.LIZIZ.onEventV3("click_local_music_manage", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIIIIZZ(String str, String str2, String str3) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("shoot_way", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("creation_id", str3);
                this.LIZIZ.onEventV3("local_music_authority_show", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJZI(String str, String str2, String str3) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("shoot_way", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("creation_id", str3);
                this.LIZIZ.onEventV3("click_extract_video_music_button", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LIZIZ(int i, String str, Exception exc) {
                C1DQS c1dqs = this.LIZIZ;
                C1DNW.LIZ.getClass();
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("request_log", str);
                c20306014Qt.LIZ.put("errorDesc", exc.getMessage());
                c20306014Qt.LIZ.put("action_type", Integer.valueOf(i));
                c1dqs.monitorStatusRate("video_cache_monitor", 1, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJIL(Integer num, String enterFrom, String str) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                C1AI2 c1ai2 = new C1AI2();
                String string = null;
                if (!Intrinsics.areEqual(enterFrom, "shoot_more_music_page")) {
                    enterFrom = "change_music_page";
                }
                c1ai2.LJ("enter_from", enterFrom);
                c1ai2.LJ("banner_id", str);
                if (num != null) {
                    string = num.toString();
                }
                c1ai2.LJ("client_order", string);
                this.LIZIZ.onEventV3("banner_click", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIII(long j, String str, String str2) {
                C1DQS c1dqs = this.LIZIZ;
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LIZ(0, "status");
                c1ai2.LJ("karaoke_id", str);
                c1ai2.LJ("music_id", str2);
                c1ai2.LIZIZ(j, "duration");
                c1dqs.onEventV3("karaoke_music_download_rate", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIJLIJ(Integer num, String str, String str2) {
                C1AI2 c1ai2 = new C1AI2();
                String string = null;
                if (!Intrinsics.areEqual(str, "shoot_more_music_page") || str == null) {
                    str = "change_music_page";
                }
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("banner_id", str2);
                if (num != null) {
                    string = num.toString();
                }
                c1ai2.LJ("client_order", string);
                this.LIZIZ.onEventV3("banner_show", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJLI(Long l, Long l2, String str) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("url", str);
                c1ai2.LIZJ(l, "time");
                c1ai2.LIZJ(l2, "size");
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                this.LIZIZ.onEventV3("ktv_audio_download_success", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIIZILJ(Context context, String str, String str2) {
                Intrinsics.checkNotNullParameter(context, "context");
                boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
                int iLIZJ = (int) C14CC.LIZ.LIZJ();
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("url", str);
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                c1ai2.LJ("fail_reason", str2);
                c1ai2.LIZ(iLIZJ, "net_speed");
                c1ai2.LJ("isNetworkAvailable", String.valueOf(zIsNetworkAvailable));
                this.LIZIZ.onEventV3("ktv_audio_download_failed", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIJIIJI(boolean z, C731250SfY c731250SfY, Integer num) {
                String str;
                String str2;
                C21074087h c21074087h = C21074087h.LIZ;
                String str3 = null;
                if (c731250SfY != null) {
                    str = c731250SfY.LIZJ;
                } else {
                    str = null;
                }
                c21074087h.getClass();
                C21077087k c21077087kLIZ = C21074087h.LIZ(str);
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("use_extract_frame", String.valueOf(z));
                if (c731250SfY != null) {
                    str2 = c731250SfY.LIZJ;
                } else {
                    str2 = null;
                }
                c1ai2.LIZ(!TextUtils.isEmpty(str2) ? 1 : 0, "is_by_bach_result");
                if (c731250SfY != null) {
                    str3 = c731250SfY.LJFF;
                }
                c1ai2.LIZ(!TextUtils.isEmpty(str3) ? 1 : 0, "is_by_content_understanding");
                c1ai2.LIZ(c21077087kLIZ.LIZ, "has_c300_feature");
                c1ai2.LIZ(c21077087kLIZ.LIZIZ, "has_clip_128_feature");
                c1ai2.LIZ(c21077087kLIZ.LIZJ, "has_clip_128_30m_feature");
                c1ai2.LIZJ(num, "frame_count");
                this.LIZIZ.onEventV3("recommend_music_use_extract_frame", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LIZ(long j, String str, String str2, String str3) {
                C1DQS c1dqs = this.LIZIZ;
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("duration", Long.valueOf(j));
                c20306014Qt.LIZ.put("fileUri", str2);
                c20306014Qt.LIZ.put("fileUrlList", str);
                c20306014Qt.LIZ.put("isUseTTPlayer", Boolean.TRUE);
                c20306014Qt.LIZ.put("trace", str3);
                c1dqs.monitorStatusRate("aweme_music_play_error_rate", 0, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJJIJIIJIL(String str, String str2, String str3, String str4) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("shoot_way", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("creation_id", str3);
                c1ai2.LJ("manage_type", str4);
                this.LIZIZ.onEventV3("click_music_manage", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJ(String str, String str2, String str3, String str4) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("music_id", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("url", str3);
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                c1ai2.LJ("musicEffectsUrl", str4);
                this.LIZIZ.onEventV3("download_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJI(Boolean bool, String str, String str2, String str3) {
                C1DQS c1dqs = this.LIZIZ;
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("music_id", str);
                c20306014Qt.LIZ.put("fileUrlList", str2);
                c20306014Qt.LIZ.put("trace", str3);
                c20306014Qt.LIZ.put("isHitCache", bool);
                c1dqs.monitorStatusRate("aweme_music_download_error_rate", -3, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJJIL(String str, String str2, String str3, boolean z) {
                if (z) {
                    C1DQS c1dqs = this.LIZIZ;
                    C20306014Qt c20306014Qt = new C20306014Qt();
                    c20306014Qt.LIZ.put("music_id", str);
                    c20306014Qt.LIZ.put("fileUrlList", str2);
                    C1DNW.LIZ.getClass();
                    c20306014Qt.LIZ.put("cache_type", str3);
                    c1dqs.monitorStatusRate("aweme_music_hit_cache_rate", 0, c20306014Qt.LIZ());
                    return;
                }
                C1DQS c1dqs2 = this.LIZIZ;
                C20306014Qt c20306014Qt2 = new C20306014Qt();
                c20306014Qt2.LIZ.put("music_id", str);
                c20306014Qt2.LIZ.put("fileUrlList", str2);
                C1DNW.LIZ.getClass();
                c20306014Qt2.LIZ.put("cache_type", str3);
                c1dqs2.monitorStatusRate("aweme_music_hit_cache_rate", 1, c20306014Qt2.LIZ());
            }

            @Override // X.C1DNW
            public final void LJIJ(String str, String str2, String str3, String str4, String str5) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("page", str);
                c1ai2.LJ("activity_type", str2);
                c1ai2.LJ("category_name", str3);
                c1ai2.LJ("music_id", str4);
                c1ai2.LJ("meta_song_id", str5);
                this.LIZIZ.onEventV3("music_event_tag_show", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIIZ(String str, String str2, String str3, String str4, String str5) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_method", "click_category_list");
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("creation_id", str2);
                c1ai2.LJ("category_id", str3);
                c1ai2.LJ("category_name", str4);
                if (str5 == null) {
                    str5 = "";
                }
                c1ai2.LIZLLL("previous_page", str5);
                this.LIZIZ.onEventV3("enter_song_category", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJI(String str, String str2, String str3, String str4, String str5) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("page", str);
                c1ai2.LJ("activity_type", str2);
                c1ai2.LJ("category_name", str3);
                c1ai2.LJ("music_id", str4);
                c1ai2.LJ("meta_song_id", str5);
                this.LIZIZ.onEventV3("music_event_tag_click", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJLL(Integer num, String str, String str2, String str3, String str4) {
                C1AI2 c1ai2 = new C1AI2();
                if (str == null) {
                    str = "";
                }
                c1ai2.LJ("enter_from_second", str);
                c1ai2.LJ("enter_from", "video_shoot_page");
                c1ai2.LJ("action_type", str2);
                if (str3 == null) {
                    str3 = "";
                }
                c1ai2.LJ("creation_id", str3);
                Object obj = num;
                if (num == null) {
                    obj = "";
                }
                c1ai2.LIZJ(obj, "order");
                if (str4 == null) {
                    str4 = "";
                }
                c1ai2.LJ("search_keyword", str4);
                this.LIZIZ.onEventV3("search_history", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJ(String str, String str2, boolean z, Boolean bool, String str3) {
                C1DQS c1dqs = this.LIZIZ;
                C1DNW.LIZ.getClass();
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("trace", str);
                c20306014Qt.LIZ.put("music_id", str2);
                c20306014Qt.LIZ.put("fileUrlList", str3);
                c20306014Qt.LIZ.put("downloadStrategy", Integer.valueOf(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII()));
                c20306014Qt.LIZ.put("is_private", Boolean.valueOf(z));
                c20306014Qt.LIZ.put("isUseTTPlayer", Boolean.TRUE);
                c20306014Qt.LIZ.put("isHitCache", bool);
                c1dqs.monitorStatusRate("aweme_music_download_error_rate", 1, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJIIJ(Long l, String str, Long l2, String str2, String str3) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("music_id", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("url", str3);
                c1ai2.LIZJ(l, "time");
                c1ai2.LIZJ(l2, "size");
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                c1ai2.LJ("is_use_tt_player", String.valueOf(true));
                this.LIZIZ.onEventV3("download_music_succeed", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJ(Context context, String str, String str2, String str3, String str4) {
                Intrinsics.checkNotNullParameter(context, "context");
                boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
                int iLIZJ = (int) C14CC.LIZ.LIZJ();
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("music_id", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("url", str3);
                c1ai2.LIZ(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII(), "download_strategy");
                c1ai2.LJ("fail_reason", str4);
                c1ai2.LIZ(iLIZJ, "net_speed");
                c1ai2.LJ("is_use_tt_player", String.valueOf(true));
                c1ai2.LJ("isNetworkAvailable", String.valueOf(zIsNetworkAvailable));
                this.LIZIZ.onEventV3("download_music_failed", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJII(String str, String str2, String str3, String str4, String str5, String exitMethod) {
                Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("creation_id", str);
                c1ai2.LJ("content_type", str2);
                c1ai2.LJ("content_source", str3);
                c1ai2.LJ("shoot_way", str4);
                c1ai2.LJ("enter_from", str5);
                c1ai2.LJ("enter_method", "change_music_page");
                c1ai2.LIZLLL("exit_method", exitMethod);
                this.LIZIZ.onEventV3("exit_music_panel", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIJJ(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("previous_page", str2);
                c1ai2.LJ("music_id", str3);
                c1ai2.LJ("creation_id", str4);
                c1ai2.LJ("category_id", str5);
                c1ai2.LJ("category_name", str6);
                this.LIZIZ.onEventV3("favourite_song", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJI(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("previous_page", str2);
                c1ai2.LJ("music_id", str3);
                c1ai2.LJ("creation_id", str4);
                c1ai2.LJ("category_id", str5);
                c1ai2.LJ("category_name", str6);
                this.LIZIZ.onEventV3("cancel_favourite_song", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIJL(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_method", str6);
                c1ai2.LJ("content_type", str5);
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("music_id", str2);
                c1ai2.LJ("shoot_way", str3);
                c1ai2.LJ("creation_id", str4);
                this.LIZIZ.onEventV3("unselect_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJIL(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("creation_id", str);
                c1ai2.LJ("content_type", str2);
                c1ai2.LJ("content_source", str3);
                c1ai2.LJ("shoot_way", str4);
                c1ai2.LJ("enter_from", str5);
                c1ai2.LIZLLL("enter_method", str6);
                this.LIZIZ.onEventV3("quit_search", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJIZL(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("previous_page", str2);
                c1ai2.LJ("music_id", str3);
                c1ai2.LJ("creation_id", str4);
                c1ai2.LJ("category_id", str5);
                c1ai2.LIZLLL("category_name", str6);
                this.LIZIZ.onEventV3("play_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJJ(String str, String str2, String str3, String str4, String str5, String str6) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("creation_id", str);
                c1ai2.LJ("content_type", str2);
                c1ai2.LJ("content_source", str3);
                c1ai2.LJ("shoot_way", str4);
                c1ai2.LJ("enter_from", str5);
                c1ai2.LIZLLL("enter_method", str6);
                this.LIZIZ.onEventV3("enter_search", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LIZJ(int i, String str, long j, String str2, String str3, String str4) {
                C1DQS c1dqs = this.LIZIZ;
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("duration", Long.valueOf(j));
                c20306014Qt.LIZ.put("fileUri", str2);
                c20306014Qt.LIZ.put("fileUrlList", str);
                c20306014Qt.LIZ.put("errorDesc", str3);
                c20306014Qt.LIZ.put("isUseTTPlayer", Boolean.TRUE);
                c20306014Qt.LIZ.put("trace", str4);
                c1dqs.monitorStatusRate("aweme_music_play_error_rate", i, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJJIJ(Integer num, String str, String str2, String str3, String str4, String str5) {
                Object objValueOf;
                C1AI2 c1ai2 = new C1AI2();
                if (str == null) {
                    str = "";
                }
                c1ai2.LJ("enter_from", str);
                if (str2 == null) {
                    str2 = "";
                }
                c1ai2.LJ("creation_id", str2);
                if (str3 == null) {
                    str3 = "";
                }
                c1ai2.LJ("query_content", str3);
                if (str4 == null) {
                    str4 = "";
                }
                c1ai2.LJ("query_id", str4);
                if (num == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Integer.valueOf(num.intValue() + 1);
                }
                c1ai2.LIZJ(objValueOf, "query_rank");
                if (str5 == null) {
                    str5 = "";
                }
                c1ai2.LJ("previous_page", str5);
                this.LIZIZ.onEventV3("music_search_discovery_query_click", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJZ(Integer num, String str, String str2, String str3, String str4, String str5) {
                Object objValueOf;
                C1AI2 c1ai2 = new C1AI2();
                if (str == null) {
                    str = "";
                }
                c1ai2.LJ("enter_from", str);
                if (str2 == null) {
                    str2 = "";
                }
                c1ai2.LJ("creation_id", str2);
                if (str3 == null) {
                    str3 = "";
                }
                c1ai2.LJ("query_content", str3);
                if (str4 == null) {
                    str4 = "";
                }
                c1ai2.LJ("query_id", str4);
                if (num == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Integer.valueOf(num.intValue() + 1);
                }
                c1ai2.LIZJ(objValueOf, "query_rank");
                if (str5 == null) {
                    str5 = "";
                }
                c1ai2.LJ("previous_page", str5);
                this.LIZIZ.onEventV3("music_search_discovery_query_show", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIIJ(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("previous_page", str2);
                c1ai2.LJ("music_id", str3);
                c1ai2.LJ("creation_id", str4);
                c1ai2.LJ("category_id", str5);
                c1ai2.LJ("category_name", str6);
                if (StringExtKt.isNotNullOrEmpty(str7)) {
                    c1ai2.LIZLLL("zip_uri", str7);
                }
                this.LIZIZ.onEventV3("show_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIIZI(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("stay_time", str);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("previous_page", str3);
                c1ai2.LJ("music_id", str4);
                c1ai2.LJ("creation_id", str5);
                c1ai2.LJ("category_id", str6);
                c1ai2.LJ("category_name", str7);
                this.LIZIZ.onEventV3("music_play_time", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJJJL(int i, int i2, String str, String str2, int i3, int i4, long j) {
                C1DQS c1dqs = this.LIZIZ;
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LIZ(1, "status");
                c1ai2.LIZ(i, "original_sound_state");
                c1ai2.LIZ(i2, "accompany_state");
                c1ai2.LIZ(i3, "lyrics_state");
                c1ai2.LIZ(i4, "midi_state");
                c1ai2.LJ("karaoke_id", str);
                c1ai2.LJ("music_id", str2);
                c1ai2.LIZIZ(j, "duration");
                c1dqs.onEventV3("karaoke_music_download_rate", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJ(long j, String str, int i, String str2, long j2, boolean z, String str3, Boolean bool) {
                double d;
                if (j == 0) {
                    d = 0.0d;
                } else {
                    d = j2 / j;
                }
                C1DQS c1dqs = this.LIZIZ;
                C20306014Qt c20306014Qt = new C20306014Qt();
                c20306014Qt.LIZ.put("duration", Long.valueOf(j));
                c20306014Qt.LIZ.put("downloadStrategy", Integer.valueOf(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII()));
                c20306014Qt.LIZ.put("speed", Double.valueOf(d));
                c20306014Qt.LIZ.put("size", Long.valueOf(j2));
                c20306014Qt.LIZ.put("fileUri", str2);
                c20306014Qt.LIZ.put("fileUrlList", str);
                c20306014Qt.LIZ.put("hostname", C1387350m66.LIZ(str2));
                c20306014Qt.LIZ.put("source_platform", Integer.valueOf(i));
                c20306014Qt.LIZ.put("is_private", Boolean.valueOf(z));
                c20306014Qt.LIZ.put("isUseTTPlayer", Boolean.TRUE);
                c20306014Qt.LIZ.put("trace", str3);
                c20306014Qt.LIZ.put("isHitCache", bool);
                c1dqs.monitorStatusRate("aweme_music_download_error_rate", 0, c20306014Qt.LIZ());
            }

            @Override // X.C1DNW
            public final void LJIIJJI(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, String str8, int i) {
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("shoot_way", str2);
                c1ai2.LJ("enter_from", str3);
                c1ai2.LJ("label", str6);
                String str9 = ProfileManager.VERSION;
                c1ai2.LJ("route", ProfileManager.VERSION);
                c1ai2.LJ("position", str4);
                c1ai2.LJ("draft_id", str5);
                if (bool == null) {
                    str9 = "unknown";
                } else if (!bool.booleanValue()) {
                    str9 = "0";
                }
                c1ai2.LJ("is_photo", str9);
                c1ai2.LJ("creation_id", str);
                c1ai2.LJ("content_source", str7);
                c1ai2.LJ("content_type", str8);
                c1ai2.LIZ(i, "is_multi_content");
                this.LIZIZ.onEventV3("change_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJJIJIL(String musicId, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
                String str9;
                String str10;
                Intrinsics.checkNotNullParameter(musicId, "musicId");
                C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                HashMap map = new HashMap();
                String str11 = "";
                if (str3 == null) {
                    str9 = "";
                } else {
                    str9 = str3;
                }
                map.put("content_type", str9);
                if (z) {
                    str10 = ProfileManager.VERSION;
                } else {
                    str10 = "0";
                }
                map.put("is_multi_content", str10);
                map.put("music_id", musicId);
                if (str == null) {
                    str = "";
                }
                map.put("creation_id", str);
                if (str2 == null) {
                    str2 = "";
                }
                map.put("shoot_way", str2);
                if (str3 == null) {
                    str3 = "";
                }
                map.put("content_type", str3);
                if (str4 == null) {
                    str4 = "";
                }
                map.put("content_source", str4);
                if (str5 == null) {
                    str5 = "";
                }
                map.put("enter_from", str5);
                map.put("click_method", "edit_page_banner");
                if (str6 == null) {
                    str6 = "";
                }
                map.put("previous_page", str6);
                if (str7 == null) {
                    str7 = "";
                }
                map.put("category_id", str7);
                if (str8 != null) {
                    str11 = str8;
                }
                map.put("category_name", str11);
                c1dqsLJIIJ.onEventV3("edit_music", map);
            }

            @Override // X.C1DNW
            public final void LJIJJLI(String str, String str2, String keyword, LogPbBean logPbBean, String str3, String shootType, int i, int i2, String snapShortType, int i3) {
                String imprId;
                Integer numValueOf;
                Integer numValueOf2;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(shootType, "shootType");
                Intrinsics.checkNotNullParameter(snapShortType, "snapShortType");
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("search_type", "music");
                c1ai2.LJ("enter_method", str3);
                c1ai2.LJ("search_keyword", keyword);
                c1ai2.LJ("enter_from", str2);
                c1ai2.LJ("trigger_reason", "cold_launch");
                c1ai2.LIZJ(logPbBean, "log_pb");
                Integer numValueOf3 = null;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                c1ai2.LJ("impr_id", imprId);
                c1ai2.LJ("creation_id", str);
                c1ai2.LJ("search_type", "music");
                c1ai2.LJ("shoot_type", shootType);
                if (i > 0) {
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                c1ai2.LIZJ(numValueOf, "shoot_duration");
                if (Intrinsics.areEqual(shootType, "section_photo")) {
                    numValueOf2 = Integer.valueOf(i2);
                } else {
                    numValueOf2 = null;
                }
                c1ai2.LIZJ(numValueOf2, "time_tab_type");
                if (!Intrinsics.areEqual(shootType, "snapshot")) {
                    snapShortType = null;
                }
                c1ai2.LJ("snapshot_type", snapShortType);
                if (Intrinsics.areEqual(shootType, "photograph_album")) {
                    numValueOf3 = Integer.valueOf(i3);
                }
                c1ai2.LIZJ(numValueOf3, "photograph_album_type");
                this.LIZIZ.onEventV3("search_music", c1ai2.LIZ);
            }

            @Override // X.C1DNW
            public final void LJIIIZ(Context context, int i, String str, String str2, String str3, int i2, String str4, String str5, long j, String str6, int i3, boolean z, Boolean bool) throws JSONException {
                boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
                if (zIsNetworkAvailable) {
                    C1DQS c1dqs = this.LIZIZ;
                    C20306014Qt c20306014Qt = new C20306014Qt();
                    c20306014Qt.LIZ.put("hostname", C1387350m66.LIZ(str5));
                    c20306014Qt.LIZ.put("trace", str4);
                    c20306014Qt.LIZ.put("source_platform", Integer.valueOf(i2));
                    c20306014Qt.LIZ.put("music_id", str2);
                    c20306014Qt.LIZ.put("fileUrlList", str3);
                    c20306014Qt.LIZ.put("downloadStrategy", Integer.valueOf(IMusicExternalServiceKt.LIZ().LJIIIZ().LJII()));
                    c20306014Qt.LIZ.put("fileMagic", str6);
                    c20306014Qt.LIZ.put("code", String.valueOf(i3));
                    c20306014Qt.LIZ.put("size", Long.valueOf(j));
                    c20306014Qt.LIZ.put("is_private", Boolean.valueOf(z));
                    c20306014Qt.LIZ.put("isUseTTPlayer", Boolean.TRUE);
                    c20306014Qt.LIZ.put("errorDesc", str);
                    c20306014Qt.LIZ.put("isHitCache", bool);
                    c1dqs.monitorStatusRate("aweme_music_download_error_rate", i, c20306014Qt.LIZ());
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    C2178221A6n c2178221A6n = C14CC.LIZ;
                    jSONObject.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
                    jSONObject.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
                    jSONObject.put("errorDesc", str);
                    jSONObject.put("errorUrl", str5);
                    jSONObject.put("is_network_available", zIsNetworkAvailable);
                    jSONObject.put("isUseTTPlayer", true);
                    jSONObject.put("isHitCache", bool);
                    this.LIZIZ.monitorCommonLog("aweme_music_download_log", "aweme_music", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.mus23", "momudowfai", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.C1DNW
            public final void LJIILL(String str, String str2, String str3, String str4, String str5, String str6, Integer num, LogPbBean logPbBean, String str7, String str8, String str9, String str10, String str11) throws JSONException {
                String imprId;
                C1AI2 c1ai2 = new C1AI2();
                c1ai2.LJ("enter_from", str);
                c1ai2.LJ("previous_page", str2);
                c1ai2.LJ("music_id", str3);
                c1ai2.LJ("creation_id", str4);
                c1ai2.LJ("category_id", str5);
                c1ai2.LJ("category_name", str6);
                c1ai2.LIZJ(num, "order");
                c1ai2.LIZJ(logPbBean, "log_pb");
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                c1ai2.LJ("impr_id", imprId);
                JSONObject jSONObject = new JSONObject();
                if (str7 != null) {
                    c1ai2.LIZLLL("search_id", str7);
                    jSONObject.put("search_id", str7);
                }
                if (str9 != null) {
                    c1ai2.LIZLLL("search_result_id", str9);
                    jSONObject.put("search_result_id", str9);
                }
                if (str10 != null) {
                    c1ai2.LIZLLL("list_item_id", str10);
                    jSONObject.put("list_item_id", str10);
                }
                if (str11 != null) {
                    c1ai2.LIZLLL("list_result_type", str11);
                }
                if (str8 != null) {
                    c1ai2.LIZLLL("add_type", str8);
                }
                c1ai2.LIZLLL("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                this.LIZIZ.onEventV3("add_music", c1ai2.LIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DR6();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new RecentMusicManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return C1234190i74.LIZ.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicPanelPopoverHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DOE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicPanelPopoverHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new RecentMusicHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicPanelPopoverHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2239041CdX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ComplianceServiceProvider.teenModeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return XrtcProxyServiceImpl.LJJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        MuteRemindManager.d = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return TeenModeServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ConcurrentLinkedDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ABTestServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new BarrageCleanModeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new BarrageCleanModeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new BarrageCleanModeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DEJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("pad_icon_modify_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1D9Y();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1D9Y() { // from class: X.1D9X
            @Override // X.C1D9Y, X.AbstractC2255311D9a
            public final String LJIIJJI(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.C1D9Y, X.InterfaceC2255321D9b
            public final PermissionUsageScene LIZ() {
                return PermissionUsageScene.BARRAGE;
            }

            @Override // X.C1D9Y, X.AbstractC2255311D9a
            public final String LJFF(AbstractC2255141D8j abstractC2255141D8j) {
                return LIZLLL(abstractC2255141D8j);
            }

            @Override // X.C1D9Y, X.AbstractC2255311D9a
            public final String LJIIIZ(AbstractC2255141D8j abstractC2255141D8j) {
                return LIZLLL(abstractC2255141D8j);
            }

            @Override // X.C1D9Y, X.AbstractC2255311D9a
            public final String LIZLLL(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11b744);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.C1D9Y, X.AbstractC2255311D9a
            public final String LJIIJ(AbstractC2255141D8j abstractC2255141D8j) {
                if (AccountProxyService.userService().getCurUser().isSecret()) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116beb);
                    Intrinsics.checkNotNull(strLJFF);
                    return strLJFF;
                }
                return "";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new AbstractC2255311D9a<C2255341D9d>() { // from class: X.1D9c
            @Override // X.InterfaceC2255321D9b
            public final PermissionUsageScene LIZ() {
                return PermissionUsageScene.SET_TOAST;
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJIIJJI(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final String LIZJ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112446);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LIZLLL(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d30);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJ(AbstractC2255141D8j abstractC2255141D8j) {
                Integer num;
                C2255341D9d c2255341D9d = (C2255341D9d) abstractC2255141D8j;
                if (c2255341D9d != null) {
                    num = c2255341D9d.LIZIZ;
                } else {
                    num = null;
                }
                return C01MV.LIZJ(num);
            }

            @Override // X.AbstractC2255311D9a
            public final String LJFF(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d30);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJII(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112447);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIIIZZ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d40);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIIZ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d30);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJI(AbstractC2255141D8j abstractC2255141D8j) {
                C1389520m9b c1389520m9b;
                C2255341D9d c2255341D9d = (C2255341D9d) abstractC2255141D8j;
                Map<String, C1389520m9b> mapLIZIZ = ((C1389560m9f) PrivacyVisibilityConfig.LIZJ.getValue()).LIZIZ();
                Aweme aweme = null;
                if (mapLIZIZ != null && (c1389520m9b = mapLIZIZ.get("163")) != null) {
                    if (c2255341D9d != null) {
                        aweme = c2255341D9d.LIZLLL;
                    }
                    String strLIZ = C1389510m9a.LIZ(c1389520m9b, aweme, false);
                    if (strLIZ != null) {
                        return strLIZ;
                    }
                }
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d3c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIJ(AbstractC2255141D8j abstractC2255141D8j) {
                C2255341D9d c2255341D9d = (C2255341D9d) abstractC2255141D8j;
                if (c2255341D9d != null && Intrinsics.areEqual(c2255341D9d.LIZJ, Boolean.TRUE)) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d3e);
                    Intrinsics.checkNotNull(strLJFF);
                    return strLJFF;
                }
                if (AccountProxyService.userService().getCurUser().isSecret()) {
                    String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f118d45);
                    Intrinsics.checkNotNull(strLJFF2);
                    return strLJFF2;
                }
                String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f118d46);
                Intrinsics.checkNotNull(strLJFF3);
                return strLJFF3;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new AbstractC2255311D9a<C2255131D8i>() { // from class: X.1D8k
            @Override // X.InterfaceC2255321D9b
            public final PermissionUsageScene LIZ() {
                return PermissionUsageScene.IM_FAIL_MSG;
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LIZJ(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LIZLLL(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJFF(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJII(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJIIIIZZ(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJIIIZ(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJIIJ(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final /* bridge */ /* synthetic */ String LJIIJJI(AbstractC2255141D8j abstractC2255141D8j) {
                return null;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJ(AbstractC2255141D8j abstractC2255141D8j) {
                int i;
                String str;
                C2255131D8i c2255131D8i = (C2255131D8i) abstractC2255141D8j;
                if (PermissionTextMutualFollowUpdate.LIZ()) {
                    i = R.string.__res_0x7f1184c5;
                } else {
                    i = R.string.__res_0x7f1184c3;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object[] objArr = new Object[1];
                if (c2255131D8i == null || (str = c2255131D8i.LIZIZ) == null) {
                    str = "";
                }
                objArr[0] = str;
                String string = applicationContext.getString(i, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJI(AbstractC2255141D8j abstractC2255141D8j) {
                String str;
                C2255131D8i c2255131D8i = (C2255131D8i) abstractC2255141D8j;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object[] objArr = new Object[1];
                if (c2255131D8i == null || (str = c2255131D8i.LIZIZ) == null) {
                    str = "";
                }
                objArr[0] = str;
                String string = applicationContext.getString(R.string.__res_0x7f1184c4, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new AbstractC2255311D9a<AbstractC2255141D8j>() { // from class: X.1D9Z
            @Override // X.AbstractC2255311D9a
            public final String LJIIJ(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIJJI(AbstractC2255141D8j abstractC2255141D8j) {
                return "";
            }

            @Override // X.InterfaceC2255321D9b
            public final PermissionUsageScene LIZ() {
                return PermissionUsageScene.STORY_FLOW;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJ(AbstractC2255141D8j abstractC2255141D8j) {
                return C01MV.LIZIZ();
            }

            @Override // X.AbstractC2255311D9a
            public final String LIZJ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116bdc);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LIZLLL(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c7c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJFF(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c7c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJI(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116bec);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJII(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c11);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIIIZZ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c1e);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.AbstractC2255311D9a
            public final String LJIIIZ(AbstractC2255141D8j abstractC2255141D8j) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c7c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C412070Fz0("familiar_packet_btn");
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C412070Fz0("familiar_packet_openable");
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C412070Fz0("familiar_packet_opened");
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C412070Fz0("familiar_packet_state");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new LigoStrategyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new HotsoonDraftEntranceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("post_locate_smart_preload", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2262051DYy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2262051DYy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1218760hiB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2262051DYy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C0LQG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1218760hiB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1218760hiB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2265101DeT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new LiveCastLiveInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new LiveCastPlayConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new LiveCastPlayInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new CoverInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new LiveInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new PlayConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new PlayInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ResolutionInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicTrimPanelView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DQO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return IExternalService.Companion.$$INSTANCE.getDEFAULT_IMPL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new EffectFetchServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("cover_diagnosis");
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicTrimPanelView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new SparseBooleanArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return C10W6.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2242081CiR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicTrimPanelView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new StickerIconOptiConfig(false, false, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new StickerIconOptiConfig(false, false, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C1DRW() { // from class: X.1DSP
            @Override // X.C1DRW
            public final boolean LIZIZ() {
                return EnableEditKitAudio.LIZ();
            }

            @Override // X.C1DRW
            public final boolean enableFontScaleModeInCamera() {
                return C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera();
            }

            @Override // X.C1DRW
            public final float fontScale() {
                return C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
            }

            @Override // X.C1DRW
            public final void LIZJ(MusicBuzModel musicBuzModel) {
                String path;
                List<String> urlList;
                String path2;
                String str = C1900810zSG.LIZ;
                StickPointMusicAlg stickPointMusicAlg = new StickPointMusicAlg();
                stickPointMusicAlg.setMusicId(musicBuzModel.getMusic().getMid());
                musicBuzModel.setStickPointMusicAlg(stickPointMusicAlg);
                Music music = musicBuzModel.getMusic();
                if (music != null && (path2 = music.getPath()) != null && path2.length() > 0) {
                    path = musicBuzModel.getMusic().getPath();
                } else {
                    UrlModel playUrl = musicBuzModel.getMusic().getPlayUrl();
                    if (playUrl == null || (urlList = playUrl.getUrlList()) == null || (path = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null) {
                        path = "";
                    }
                }
                stickPointMusicAlg.setDefaultLocalUrl(path);
                stickPointMusicAlg.setDefaultLocalPath(C1900810zSG.LIZLLL(stickPointMusicAlg.getDefaultLocalUrl()));
                String extra = musicBuzModel.getMusic().getExtra();
                if (!TextUtils.isEmpty(extra)) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(extra).optJSONObject("beats");
                        if (jSONObjectOptJSONObject != null) {
                            stickPointMusicAlg.setVeBeatsUrl(jSONObjectOptJSONObject.optString("audio_effect_onset"));
                            stickPointMusicAlg.setDownBeatsUrl(jSONObjectOptJSONObject.optString("merged_beats"));
                            stickPointMusicAlg.setNoStrengthBeatsUrl(jSONObjectOptJSONObject.optString("beats_tracker"));
                            stickPointMusicAlg.setDownBeatsPath(C1900810zSG.LIZLLL(stickPointMusicAlg.getDownBeatsUrl()));
                            stickPointMusicAlg.setVeBeatsPath(C1900810zSG.LIZLLL(stickPointMusicAlg.getVeBeatsUrl()));
                            stickPointMusicAlg.setNoStrengthBeatsPath(C1900810zSG.LIZLLL(stickPointMusicAlg.getNoStrengthBeatsUrl()));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(extra).optJSONObject("douyin_beats_info");
                        if (jSONObjectOptJSONObject2 != null) {
                            stickPointMusicAlg.setMinSeg(jSONObjectOptJSONObject2.optInt("min_video_num"));
                            stickPointMusicAlg.setMaxSeg(jSONObjectOptJSONObject2.optInt("max_video_num"));
                            stickPointMusicAlg.setAlgType(jSONObjectOptJSONObject2.optInt("type"));
                            stickPointMusicAlg.setManModeBeatsUrl(jSONObjectOptJSONObject2.optString("man_made_beats"));
                            stickPointMusicAlg.setManModeBeatsPath(C1900810zSG.LIZLLL(stickPointMusicAlg.getManModeBeatsUrl()));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.cut2.sti2.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }

            @Override // X.C1DRW
            public final void zoomView(View view, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(view, z);
            }

            @Override // X.C1DRW
            public final void LIZ(String audioFilePath, final Function1<? super Integer, Unit> function1) {
                Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
                IExternalService.Companion companion = IExternalService.Companion;
                if (companion.getOrNull() == null) {
                    function1.invoke(-1);
                    return;
                }
                IExternalService orNull = companion.getOrNull();
                Intrinsics.checkNotNull(orNull);
                orNull.abilityService().infoService().audioLegal(audioFilePath, new IAVInfoService.IGetInfoCallback<Integer>() { // from class: X.0JhF
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
                    public final void finish(Integer num) {
                        int iIntValue = num.intValue();
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Integer.valueOf(iIntValue));
                        }
                    }
                });
            }

            @Override // X.C1DRW
            public final void LIZLLL(String mp3FilePath, final C1DQE c1dqe) {
                Intrinsics.checkNotNullParameter(mp3FilePath, "mp3FilePath");
                IExternalService.Companion companion = IExternalService.Companion;
                if (companion.getOrNull() == null) {
                    c1dqe.invoke(-1);
                    return;
                }
                IExternalService orNull = companion.getOrNull();
                Intrinsics.checkNotNull(orNull);
                orNull.abilityService().infoService().mp3Legal(mp3FilePath, new IAVInfoService.IGetInfoCallback<Integer>() { // from class: X.0JhI
                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
                    public final void finish(Integer num) {
                        int iIntValue = num.intValue();
                        Function1<Integer, Unit> function1 = c1dqe;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(iIntValue));
                        }
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicExternalServiceForLogService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new Object() { // from class: X.1DQc
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new InterfaceC2259521DPf() { // from class: X.1DQd
            @Override // X.InterfaceC2259521DPf
            public final void LIZ(Context context, String string) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(string, "string");
                CreativeStyleToastFactory.LIZJ(context, string);
            }

            @Override // X.InterfaceC2259521DPf
            public final void LIZIZ(Context context, String string) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(string, "string");
                CreativeStyleToastFactory.LIZJ(context, string);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("record_page_setting_panel_option_state");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MusicTrimPanelView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_activity_theme", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return VoiceSceneServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Keva.getRepo("familiar_cf_moment_common");
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ECMallOpenService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ECMallOpenService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_staggered_grid_layout_manager_index_out_of_bounds_exception", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostAppInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("detail_chat_data_protect_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "friends_daily_after_publish_permission_dialog_close_friends_cell_content", 31744, "密友可见");
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "friends_daily_after_publish_permission_dialog_dont_share_cell_content", 31744, "不给谁看");
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_camera_audio_permission_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(NPreCreateV2AB.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(NPreCreateV2AB.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(NPreCreateV2AB.LIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(NPreCreateV2AB.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(NPreCreateV2AB.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(FlsExpServiceImpl.LJIIJ().canCreateFlsRoom());
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new PsmIdentifier(33554576, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("familiar_recommend_to_friends_tag_show_nick_name", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        WsPrivateProtocolConfig wsPrivateProtocolConfig = WsPrivateProtocolExperiment.getWsPrivateProtocolConfig();
        if (wsPrivateProtocolConfig == null) {
            return WsPrivateProtocolExperiment.INSTANCE.getDEFAULT();
        }
        return wsPrivateProtocolConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_asr_start_time_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_asr_thread_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_invalid_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audiokit_safe_release_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_opt_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_continuous_record_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_release_audio_record_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_upload_host_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_kit_more_info_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_kit_record_communication_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return PlatformAbility.LIZIZ.getPitaya().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_ai_remove_opt_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_chat_card_text_is_from_server", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_chat_card_text_first_use_content", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_act_time_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_act_time_imock_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_act_time_log_report_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        IMFeedShareGuideBarExperiment.LIZIZ().LJIIJ();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_group_setting_show_qr", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_inner_push_show_in_live_strategy", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_interactive_notice_page_stable_opt_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("user_active_follow_status_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(FlsExpServiceImpl.LJIIJ().canCreateFlsRoom());
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(FlsExpServiceImpl.LJIIJ().canCreateFlsRoom());
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        InnerPushManagerWrapper.LIZIZ();
        InnerPushOptExp.INSTANCE.optClassPreload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (ICastNotificationService) CastServiceManager.INSTANCE.getServiceOf(ICastNotificationService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA c2246251CpA = C2246251CpA.a;
        } else {
            ImInnerPushManager imInnerPushManager = ImInnerPushManager.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_kit_single_instance", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_feed_replace_aweme_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ReplaySdkExp.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ReplaySdkExp.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(MuteRemindManager.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(C2249941Cv7.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(MuteRemindManager.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(C2249891Cv2.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (IClassroomOuterService) ServiceManagerExt.getOrNull(IClassroomOuterService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        PadMoviePlayTogetherConfig padMoviePlayTogetherConfigLJIIL = LargeScreenCommonExperiment.LIZ().LJIIL();
        if (padMoviePlayTogetherConfigLJIIL == null) {
            return new PadMoviePlayTogetherConfig();
        }
        return padMoviePlayTogetherConfigLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(LargeScreenCommonExperiment.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return LargeScreenCommonExperiment.LIZ().LJIILIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1919570zwW c1919570zwWLJIILJJIL = LargeScreenCommonExperiment.LIZ().LJIILJJIL();
        if (c1919570zwWLJIILJJIL == null) {
            return PadSeekBarHotZoneAB.LIZ;
        }
        return c1919570zwWLJIILJJIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PadIconModifyExperiment.LIZLLL().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(LargeScreenCommonExperiment.LIZ().LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "charge_video_delete_dialog_text", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("dx_limit_public_product", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(PandaViewUtils.LJIIL(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_bug_monitor_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_gradient_translation_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C0E5G(PandaViewUtils.LJIIL(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C0E5G(PandaViewUtils.LJIIL(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C0E5G(PandaViewUtils.LJIIL(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        AwemeListApi.LIZ.getClass();
        return C2264011Dci.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "cast_bdle_fun", 31744, "{\"enable\": false,\"encrypt\": 0}");
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "cast_quick_config", 31744, "{\"enable\": false,\"default\": false}");
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "enable_show_notification_scene", 31744, "109");
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new PsmIdentifier(33554583, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ServiceManager.get().getServices(InterfaceC2254291D5c.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
        styleConfig.setHasCut(true);
        return styleConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "friends_daily_mate_permission_panel_dont_share_page_title", 31744, "设置谁不可见");
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(CountdownOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ExprRunner(0, null, 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_social_text_edit_input_optimization", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_only_one_text_sticker_for_social_text_camera", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_social_text_use_bitmap_for_first_frame", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_tab_fix_tab_refresh_not_resumed", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (SchemaCheckApi) CreativeNetworkFactory.LIZ("https://douyin-open.byted.org", SchemaCheckApi.class, 2002, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("notice_core_log_downgrade", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("watch_video_task_starting_check_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("watch_video_task_starting_check", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("clear_count_down_when_close", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("global_popup_avoid_all_block_pop", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("global_popup_show_in_debug_tools", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(MuteModeService.LIZIZ.LJIJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("multi_resource_stage_end_optimize", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("multi_resource_stage_start_optimize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("friend_tab_pull_drawer_optimize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("set_none_state_when_limited_activity_end", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("try_report_judge_should_timing", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "recommend_entrance_label_show_recommend_number_text", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "long_press_panel_recommend_to_friends_item_text", 31744, "推荐给朋友");
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return ABManager.getInstance().getStringValue(true, "share_panel_recommend_to_friends_item_text", 31744, "推荐给朋友");
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("story_tab_add_mate_logic_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("story24_private_demotion", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new ExprRunner(0, null, 3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("slides_local_video_cache_size_fix_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("tmp_silent_add_anchor_mob_fix_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return IFlowBizService.Companion.get().samplingReportEventConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(EditSlideSlipAutoUseLastScrollEffect.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(EditSlideSlipAutoUseLastScrollEffect.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ViewCompat.generateViewId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_guide_search_bind", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return MusicServiceV2Impl.LIZJ().LJIILL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (ToolsDebugExperiment) ServiceManagerExt.getOrNull(ToolsDebugExperiment.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(FeedCacheDelayOnSplashOpt.LIZ().getBoolean("key_feed_cache_delay_on_splash_block", FeedCacheDelayOnSplashOpt.LIZ.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Long.valueOf(FeedCacheDelayOnSplashOpt.LIZ().getLong("key_feed_cache_delay_on_splash_delay", FeedCacheDelayOnSplashOpt.LIZ.LIZIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Long.valueOf(FeedCacheDelayOnSplashOpt.LIZ().getLong("key_feed_cache_delay_on_splash_timeout", FeedCacheDelayOnSplashOpt.LIZ.LIZLLL()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(FeedCacheDelayOnSplashOpt.LIZ().getInt("key_feed_cache_delay_on_splash_type", FeedCacheDelayOnSplashOpt.LIZ.LJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_frag_delay_groupon_mob_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "multi_pool_recycle_log_switch", 31744, 0);
        Lazy lazy = MultiPoolRecycleLogSwitch.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "multi_pool_recycle_report_tag", 31744, 0);
        Lazy lazy = MultiPoolRecycleReportTag.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        WeakRefreshConfig weakRefreshConfig = PostTabWeakRefreshExperiment.LIZ;
        WeakRefreshConfig weakRefreshConfig2 = (WeakRefreshConfig) aBManager.getValueSafely(true, "post_tab_weak_refresh_experiment", 31744, WeakRefreshConfig.class, weakRefreshConfig);
        if (weakRefreshConfig2 != null) {
            return weakRefreshConfig2;
        }
        return weakRefreshConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "preset_storage_clean", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = DialogFrequencySettingsForCompliance.LIZ;
        JsonObject jsonObject = (JsonObject) settingsManager.getValueSafely("dialog_frequency_control_for_compliance", JsonObject.class, null);
        if (jsonObject == null) {
            Lazy lazy2 = DialogFrequencySettingsForCompliance.LIZ;
            return null;
        }
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        HolderCornerConfig holderCornerConfig = ProfileAwemeHolderCornerAbilityExperiment.LIZ;
        HolderCornerConfig holderCornerConfig2 = (HolderCornerConfig) aBManager.getValueSafely(true, "profile_aweme_holder_corner_experiment", 31744, HolderCornerConfig.class, holderCornerConfig);
        if (holderCornerConfig2 != null) {
            return holderCornerConfig2;
        }
        return holderCornerConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_aweme_holder_corner_visible", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        ToastOptConfigAb toastOptConfigAb = ToastOptConfigAb.LIZ;
        return (C319650CYe) aBManager.getValueSafely(true, "toast_position_optimize_config", 31744, C319650CYe.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean booleanValue = true;
        if (C2319031FjG.LJ()) {
            Lazy lazy = ViewPagerDataSetChangeOpt.LIZ;
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "view_pager_data_set_change_opt", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean booleanValue = true;
        if (C2319031FjG.LJ()) {
            Lazy lazy = ViewPagerWorkFlowOpt.LIZ;
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "view_pager_flow_opt", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int i = FamiliarShakeManager.LIZ;
        if (FamiliarShakeManager.LIZ()) {
            FamiliarShakeManager.LIZIZ();
        } else {
            FamiliarShakeManager.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int i = FamiliarShakeManager.LIZ;
        if (FamiliarShakeManager.LIZJ) {
            FamiliarShakeManager.LJ();
            FamiliarShakeManager.LJ = null;
            FamiliarShakeManager.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (C2246911CqE) SettingsManager.getInstance().getValueSafely("familiar_shake_black_list", C2246911CqE.class, ShakePushBlacklistSettings.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new FamiliarDelayTask(TimeUnit.SECONDS.toMillis(SettingsManager.getInstance().getLongValue("normal_exit_familiar_request_dot_config", 3600L)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new FamiliarDelayTask(TimeUnit.SECONDS.toMillis(SettingsManager.getInstance().getLongValue("publish_landing_enter_familiar_request_dot_exit_time", 300L)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new FamiliarDelayTask(TimeUnit.SECONDS.toMillis(SettingsManager.getInstance().getLongValue("push_enter_familiar_request_dot_exit_time", 300L)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D57 c1d57 = FTAvatarDesensitizationConfigSetting.LIZ;
        C1D57 c1d572 = (C1D57) settingsManager.getValueSafely("familiar_tab_unread_avatar_desensitization_config", C1D57.class, c1d57);
        if (c1d572 != null) {
            return c1d572;
        }
        return c1d57;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D53 c1d53 = FTDotDesensitizationConfigSetting.LIZ;
        C1D53 c1d532 = (C1D53) settingsManager.getValueSafely("familiar_tab_unread_dot_desensitization_config", C1D53.class, c1d53);
        if (c1d532 != null) {
            return c1d532;
        }
        return c1d53;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D54 c1d54 = FTHideDotEnterWithoutConsumeConfigSetting.LIZ;
        C1D54 c1d542 = (C1D54) settingsManager.getValueSafely("only_hide_dot_without_consume_config", C1D54.class, c1d54);
        if (c1d542 != null) {
            return c1d542;
        }
        return c1d54;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D55 c1d55 = FTLowConsumptionDepthConfigSetting.LIZ;
        C1D55 c1d552 = (C1D55) settingsManager.getValueSafely("familiar_tab_low_consumption_depth_config", C1D55.class, c1d55);
        if (c1d552 != null) {
            return c1d552;
        }
        return c1d55;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D59 c1d59 = FTLowFrequencyConfigSetting.LIZ;
        C1D59 c1d592 = (C1D59) settingsManager.getValueSafely("familiar_tab_low_frequency_config", C1D59.class, c1d59);
        if (c1d592 != null) {
            return c1d592;
        }
        return c1d59;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_tab_portrait_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D56 c1d56 = FTPublishLandingWithoutConsumeConfigSetting.LIZ;
        C1D56 c1d562 = (C1D56) settingsManager.getValueSafely("only_publish_landing_without_consume_config", C1D56.class, c1d56);
        if (c1d562 != null) {
            return c1d562;
        }
        return c1d56;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creation_card_preload_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1700210uEi c1700210uEi = SingleColumnFeedPreloadOptAB.LIZ;
        C1700210uEi c1700210uEi2 = (C1700210uEi) aBManager.getValueSafely(true, "single_column_related_preload_ab", 31744, C1700210uEi.class, c1700210uEi);
        if (c1700210uEi2 == null) {
            C1700210uEi c1700210uEi3 = SingleColumnFeedPreloadOptAB.LIZ;
            return c1700210uEi;
        }
        return c1700210uEi2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (((C1700210uEi) SingleColumnFeedPreloadOptAB.LIZIZ.getValue()).LIZIZ() && DetailPagePanelConfig.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_xigua_native_bar", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "microapp_no_diversion_native_mvideo", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_xigua_related_bar_only", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_plugin_install_suc_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_smart_router_down_plugin", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("llm_interactive_opt", true);
        Lazy lazy = LLMInteractiveOptSetting.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C2240371Cfg c2240371Cfg = LLMInteractiveRecommendSetting.LIZ;
        C2240371Cfg c2240371Cfg2 = (C2240371Cfg) aBManager.getValueSafely(true, "llm_interactive_recommend_setting", 31744, C2240371Cfg.class, c2240371Cfg);
        if (c2240371Cfg2 == null) {
            C2240371Cfg c2240371Cfg3 = LLMInteractiveRecommendSetting.LIZ;
            return c2240371Cfg;
        }
        return c2240371Cfg2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_scaling_scale_to_non_0", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_player_moveup_calc_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C2266421Dgb c2266421Dgb = LandscapeRelativePositionCalcExp.LIZ;
        C2266421Dgb c2266421Dgb2 = (C2266421Dgb) aBManager.getValueSafely(true, "jx_player_moveup_config", 31744, C2266421Dgb.class, c2266421Dgb);
        if (c2266421Dgb2 != null) {
            return c2266421Dgb2;
        }
        return c2266421Dgb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C2253551D2g c2253551D2g = FamiliarRecommendGuideUIExperiment.LIZ;
        C2253551D2g c2253551D2g2 = (C2253551D2g) aBManager.getValueSafely(true, "familiar_recommend_to_friends_entrance_label_config", 31744, C2253551D2g.class, c2253551D2g);
        if (c2253551D2g2 == null) {
            C2253551D2g c2253551D2g3 = FamiliarRecommendGuideUIExperiment.LIZ;
            return c2253551D2g;
        }
        return c2253551D2g2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_recommend_show_entrance_by_score_other_page_digg", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_recommend_show_entrance_by_score_other_page_share", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "recommend_friend_tag_from_selected_app", 31744, true);
        Lazy lazy = FamiliarRecommendTagFromSelectAppExp.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_video_scaling_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_video_scaling_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_video_scaling_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_video_scaling_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int i;
        if (StoryExpManager.LIZ()) {
            i = 10402;
        } else {
            i = 10401;
        }
        return new C1259300ilZ(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "FeedTagPresenterLeak", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_mobile_wifi_optimize", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_again_request_freemobile_service", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        WsChannelSdkManager.INSTANCE.realSetNoSelfConnectChannelIds(CollectionsKt__CollectionsKt.arrayListOf(1239108));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_optimize_bubble_badge_animation", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ICastSourceUIController controller = CastSourceUIManager.INSTANCE.getController();
        if (!(controller instanceof ICastPluginLoader)) {
            controller = null;
        }
        ICastPluginLoader iCastPluginLoader = (ICastPluginLoader) controller;
        if (iCastPluginLoader == null) {
            return CastPluginLoader.INSTANCE;
        }
        return iCastPluginLoader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bottom_tab_view_load_optimize_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_switch_avatar_get_bitmap_from_view", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_last_tab_stay_time_delay_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_launch_key_point_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_stay_time_add_cold_launch_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_homepage_fix_reach_mob_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_lottie_exit_duration", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) ActivityTabUpdateExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        TraceService traceService = (TraceService) CastServiceManager.INSTANCE.getServiceOf(TraceService.class);
        if (traceService != null) {
            traceService.updateTraceReporter(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_audio_upload_buffer_size_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_danmaku_pre_upload", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_danmaku_weak_dirty_check", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        TraceService traceService = (TraceService) CastServiceManager.INSTANCE.getServiceOf(TraceService.class);
        if (traceService != null) {
            traceService.updateTraceReporter(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_modify_birthday_push_text_color", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_calling_push_priority_increases_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("im_innerpush_migrate_promote_chat_block_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_video_play_cache_aweme_null_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C0BI5 c0bi5 = IMVideoPlayCacheConfigExp.LIZ;
        C0BI5 c0bi52 = (C0BI5) aBManager.getValueSafely(true, "im_video_play_preload_config", 31744, C0BI5.class, c0bi5);
        if (c0bi52 == null) {
            C0BI5 c0bi53 = IMVideoPlayCacheConfigExp.LIZ;
            return c0bi5;
        }
        return c0bi52;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1CYA c1cya = IMWidgetGuideSetting.LIZ;
        C1CYA c1cya2 = (C1CYA) settingsManager.getValueSafely("im_friend_widget_settings", C1CYA.class, c1cya);
        if (c1cya2 == null) {
            C1CYA c1cya3 = IMWidgetGuideSetting.LIZ;
            return c1cya;
        }
        return c1cya2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "im_use_unify_typer", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_use_unify_typer", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_audio_kit_record_downgrade_opt", 1);
        Lazy lazy = AudioRecordDowngradeOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_audio_kit_record_media_session_opt", 1);
        Lazy lazy = AudioRecordMediaSessionOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) ABIMAudioKitSingleInstanceSetting.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) ABIMContinuousRecordFixSetting.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) ABIMContinuousRecordFixSetting.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_lite_interaction_filter_biz_account", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_version_use_text_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1CYE c1cye = ImBelongErrorReportSettings.LIZ;
        C1CYE c1cye2 = (C1CYE) settingsManager.getValueSafely("im_belong_error_report", C1CYE.class, c1cye);
        if (c1cye2 == null) {
            C1CYE c1cye3 = ImBelongErrorReportSettings.LIZ;
            return c1cye;
        }
        return c1cye2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((C1CYE) ImBelongErrorReportSettings.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((C1CYE) ImBelongErrorReportSettings.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((C1CYE) ImBelongErrorReportSettings.LIZIZ.getValue()).LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_mob_repeat_report_detect_setting", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int iIntValue;
        Integer numLIZ;
        C2245671CoE c2245671CoE = (C2245671CoE) ImFriendOnlinePushSetting.LIZIZ.getValue();
        if (c2245671CoE != null && (numLIZ = c2245671CoE.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int iIntValue;
        Integer numLIZIZ;
        C2245671CoE c2245671CoE = (C2245671CoE) ImFriendOnlinePushSetting.LIZIZ.getValue();
        if (c2245671CoE != null && (numLIZIZ = c2245671CoE.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 180;
        }
        return Integer.valueOf(iIntValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AnonymousClass0332 anonymousClass0332 = ImGameInviteShareConfig.LIZ;
        AnonymousClass0332 anonymousClass03322 = (AnonymousClass0332) settingsManager.getValueSafely("im_game_invite_config", AnonymousClass0332.class, anonymousClass0332);
        if (anonymousClass03322 == null) {
            AnonymousClass0332 anonymousClass03323 = ImGameInviteShareConfig.LIZ;
            return anonymousClass0332;
        }
        return anonymousClass03322;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_light_friend_active_push_time_key", 800L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_media_video_opt_key", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_inner_push_show_time_optimize", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_social_group_voip_entry_setting", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_url_visual_get_add_conversation_id", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_video_player_support_hardware_key", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2256461DDl c2256461DDl = IMMangoDowngradeSettings.LIZ;
        C2256461DDl c2256461DDl2 = (C2256461DDl) settingsManager.getValueSafely("im_mango_play_sticker_downgrade_settings", C2256461DDl.class, c2256461DDl);
        if (c2256461DDl2 == null) {
            C2256461DDl c2256461DDl3 = IMMangoDowngradeSettings.LIZ;
            return c2256461DDl;
        }
        return c2256461DDl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(CastSourceUIApiAppLogEvent.INSTANCE.getCastFeatureSettings().optBoolean("cast_search_panel_opt_phase_2", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(CastSourceUIApiAppLogEvent.INSTANCE.getCastFeatureSettings().optBoolean("cast_search_panel_opt_phase_2", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        long jDelayStopFrontServiceTime;
        ICastNotificationService notificationService = CastServiceHelper.INSTANCE.getNotificationService();
        if (notificationService != null) {
            jDelayStopFrontServiceTime = notificationService.delayStopFrontServiceTime();
        } else {
            jDelayStopFrontServiceTime = 600;
        }
        return Long.valueOf(jDelayStopFrontServiceTime * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "anti_addiction_push_normative_enable", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_rips_calculate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String stringValue = SettingsManager.getInstance().getStringValue("im_inner_push_btn_bg_color_str", "#14FE2C55");
        if (stringValue == null) {
            Lazy lazy = ABImPushBannerBtnBgSettings.LIZ;
            return "#14FE2C55";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FacialData facialData = SpringFacialSettings.LIZ;
        FacialData facialData2 = (FacialData) settingsManager.getValueSafely("im_spring_facial_settings", FacialData.class, facialData);
        if (facialData2 != null) {
            return facialData2;
        }
        return facialData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("inner_push_avoid_ad_white_list", String[].class, InnerPushAvoidAdWhiteListSettings.DEFAULT);
        if (strArr == null) {
            return InnerPushAvoidAdWhiteListSettings.INSTANCE.getDEFAULT();
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        EmphasizedButtonGroup emphasizedButtonGroup = (EmphasizedButtonGroup) ABManager.getInstance().getValueSafely(true, "inner_push_emphasized_button_group_list", 31744, EmphasizedButtonGroup.class, InnerPushEmphasizedButtonGroupExp.DEFAULT);
        if (emphasizedButtonGroup == null) {
            return InnerPushEmphasizedButtonGroupExp.INSTANCE.getDEFAULT();
        }
        return emphasizedButtonGroup;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("inner_push_enable_handler_exempt", 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("inner_push_enable_widget_exempt", 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        InnerPushIntensifyActionAreaSettings.Config[] configArr = (InnerPushIntensifyActionAreaSettings.Config[]) SettingsManager.getInstance().getValueSafely("inner_push_emphasized_button_config", InnerPushIntensifyActionAreaSettings.Config[].class, InnerPushIntensifyActionAreaSettings.DEFAULT);
        if (configArr == null) {
            return InnerPushIntensifyActionAreaSettings.INSTANCE.getDEFAULT();
        }
        return configArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        InnerPushIssueFixSettings.Config config = (InnerPushIssueFixSettings.Config) SettingsManager.getInstance().getValueSafely("inner_push_issue_fix_setting", InnerPushIssueFixSettings.Config.class, InnerPushIssueFixSettings.DEFAULT);
        if (config == null) {
            return InnerPushIssueFixSettings.INSTANCE.getDEFAULT();
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("marketing_inner_push_theme_color", String[].class, InnerPushMarketingThemeColorSettings.DEFAULT);
        if (strArr == null) {
            return InnerPushMarketingThemeColorSettings.INSTANCE.getDEFAULT();
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        OptConfig optConfig = (OptConfig) ABManager.getInstance().getValueSafely(true, "inner_push_performance_opt", 31744, OptConfig.class, InnerPushOptExp.DEFAULT);
        if (optConfig == null) {
            return InnerPushOptExp.INSTANCE.getDEFAULT();
        }
        return optConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "activity_tab_update", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (ProfileVisitorApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ProfileVisitorApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_audio_opt_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_audio_opt_config", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_home_log_performance_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "lvideo_theater_lynx_card_sync_load", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = HomeRejectDefaultComponentWhiteList.LIZ;
        return (C387201Vr) settingsManager.getValueSafely("home_reject_default_component_white_list", C387201Vr.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_reject_default_dot_component_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_audio_opt_config", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_audio_opt_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mute_aweme_function_inner_push", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if (systemService instanceof AccessibilityManager) {
            return (AccessibilityManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(C2249891Cv2.a, MuteRemindManager.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1CY6 c1cy6 = BgAudioPlaybackModeConfig.LIZ;
        C1CY6 c1cy62 = (C1CY6) aBManager.getValueSafely(true, "bg_audio_playback_mode_config", 31744, C1CY6.class, c1cy6);
        if (c1cy62 == null) {
            C1CY6 c1cy63 = BgAudioPlaybackModeConfig.LIZ;
            return c1cy6;
        }
        return c1cy62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(MuteVolumeObserverManager.a, MuteGuidePopViewManager.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cancle_preempt_audio_focus_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = MuteOpenDouyinConfigsSettings.LIZ;
        return (C2006507mm) settingsManager.getValueSafely("mute_open_douyin_settings", C2006507mm.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (BgAudioPlaybackModeConfig.LIZ().LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_support_landscape_in_sticker_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_support_landscape_record_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (BgAudioPlaybackModeConfig.LIZ().LIZJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1CYH c1cyh = PadBottomSheetDialogOptExperiment.LIZ;
        C1CYH c1cyh2 = (C1CYH) aBManager.getValueSafely(true, "pad_bottom_sheet_dialog_opt", 31744, C1CYH.class, c1cyh);
        if (c1cyh2 == null) {
            C1CYH c1cyh3 = PadBottomSheetDialogOptExperiment.LIZ;
            return c1cyh;
        }
        return c1cyh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1CY9 c1cy9 = LargeScreenCommonExperiment.LIZ;
        C1CY9 c1cy92 = (C1CY9) aBManager.getValueSafely(true, "large_screen_common_exp_config", 31744, C1CY9.class, c1cy9);
        if (c1cy92 == null) {
            C1CY9 c1cy93 = LargeScreenCommonExperiment.LIZ;
            return c1cy9;
        }
        return c1cy92;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$437(kotlin.jvm.internal.AFLambdaS346S0000000_48 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            X.1CY8 r0 = (X.C1CY8) r0
            if (r0 == 0) goto L16
            int r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS346S0000000_48.invoke$437(kotlin.jvm.internal.AFLambdaS346S0000000_48):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$438(kotlin.jvm.internal.AFLambdaS346S0000000_48 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            X.1CY8 r0 = (X.C1CY8) r0
            if (r0 == 0) goto L16
            int r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS346S0000000_48.invoke$438(kotlin.jvm.internal.AFLambdaS346S0000000_48):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$440(kotlin.jvm.internal.AFLambdaS346S0000000_48 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            X.1CY8 r0 = (X.C1CY8) r0
            if (r0 == 0) goto L16
            int r1 = r0.LIZLLL()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS346S0000000_48.invoke$440(kotlin.jvm.internal.AFLambdaS346S0000000_48):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1DEG c1deg = PadIconModifyExperiment.LIZ;
        C1DEG c1deg2 = (C1DEG) aBManager.getValueSafely(true, "pad_icon_modify_experiment", 31744, C1DEG.class, c1deg);
        if (c1deg2 != null) {
            return c1deg2;
        }
        return c1deg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "get_split_width_by_parent", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "split_support_multi_apps", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean booleanValue = false;
        if (C0IIG.LIZ() || FoldUtils.LJI()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "multi_screen_container_preload_v2", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "drawerview_make_gone", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_split_fullscreen", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (C2237461Caz) ABManager.getInstance().getValueSafely(true, "ad_charge_show_opt", 31744, C2237461Caz.class, AdChargeShowOptExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C2237451Cay c2237451Cay = PlayletGrowthIAAPreloadExp.LIZ;
        C2237451Cay c2237451Cay2 = (C2237451Cay) aBManager.getValueSafely(true, "playlet_growth_iaa_preload_config", 31744, C2237451Cay.class, c2237451Cay);
        if (c2237451Cay2 != null) {
            return c2237451Cay2;
        }
        return c2237451Cay;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "background_play_small_window_config", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FlowerRedPacketButtonConfig flowerRedPacketButtonConfig = RPBtnSettings.LIZJ;
        FlowerRedPacketButtonConfig flowerRedPacketButtonConfig2 = (FlowerRedPacketButtonConfig) settingsManager.getValueSafely("pineapple_player_red_packet_config", FlowerRedPacketButtonConfig.class, flowerRedPacketButtonConfig);
        if (flowerRedPacketButtonConfig2 == null) {
            Lazy lazy = RPBtnSettings.LIZ;
            return flowerRedPacketButtonConfig;
        }
        return flowerRedPacketButtonConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_tab_switch_card_type", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "background_play_small_window_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_tab_switch_card_type", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1490620omf c1490620omf = ProfileMixTabNewMixSetting.LIZ;
        C1490620omf c1490620omf2 = (C1490620omf) settingsManager.getValueSafely("profile_mix_tab_series_sub_content_type_config", C1490620omf.class, c1490620omf);
        if (c1490620omf2 != null) {
            return c1490620omf2;
        }
        return c1490620omf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!((Boolean) SeriesDialogAutoCloseExperiment.LIZ.getValue()).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!((Boolean) SeriesDialogAutoCloseExperiment.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_video_dialog_auto_close", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!((Boolean) SeriesEnterGuideExperiment.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!((Boolean) SeriesEnterGuideExperiment.LIZ.getValue()).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_video_guide_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("enable_playlet_tab_control_by_server", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Lazy lazy = PlayletTabChangeCinemaBySkylightExp.LIZ;
        boolean z = true;
        if (!((Boolean) PlayletTabChangeCinemaBySkylightExp.LIZ.getValue()).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "background_play_uni_switch", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_tab_capsule_switch_card_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1389560m9f c1389560m9f = (C1389560m9f) SettingsManager.getInstance().getValueSafely("privacy_visibility_config", C1389560m9f.class, PrivacyVisibilityConfig.LIZIZ);
        if (c1389560m9f == null) {
            return PrivacyVisibilityConfig.LIZ;
        }
        return c1389560m9f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = MatePermissionPanelSettings.LIZ;
        return (C2255851DBc) settingsManager.getValueSafely("mate_permission_panel_config", C2255851DBc.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "remove_social_permission_for_normal_aweme", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "simple_social_permission_icon", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        int[] iArr = XgPrivacyAwemeWhiteSettings.LIZ;
        int[] iArr2 = (int[]) settingsManager.getValueSafely("dx_support_aweme_type", int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = XgPrivacyAwemeWhiteSettings.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19903412nN c19903412nN = PublishPermissionTypeDowngrade.LIZ;
        C19903412nN c19903412nN2 = (C19903412nN) settingsManager.getValueSafely("publish_permission_type_downgrade", C19903412nN.class, c19903412nN);
        if (c19903412nN2 != null) {
            return c19903412nN2;
        }
        return c19903412nN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "background_play_uni_switch", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "delete_smart_locate_limit", 31744, false);
        Lazy lazy = DeleteLocateLimit.LIZ;
        return Boolean.valueOf(!booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "post_locate_smart_magic_number_exp", 31744, false);
        Lazy lazy = PostLocateMagicNumberExp.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Lazy lazy = PreloadPostLocateExpNotPrecise.LIZ;
        return Boolean.valueOf(((Boolean) PreloadPostLocateExpNotPrecise.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "post_locate_preload_not_precise", 31744, false);
        Lazy lazy = PreloadPostLocateExpNotPrecise.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "background_play_uni_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_like_status_shown_on_cover", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1DZL c1dzl = (C1DZL) SettingsManager.getInstance().getValueSafely("profile_item_show_opt", C1DZL.class, ProfileItemShowOptSettings.LIZ);
        if (c1dzl == null) {
            return new C1DZL();
        }
        return c1dzl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1990707kE c1990707kE = (C1990707kE) SettingsManager.getInstance().getValueSafely("profile_trace_report_rate", C1990707kE.class, ProfileTraceReportRate.LIZ);
        if (c1990707kE == null) {
            return new C1990707kE(0.0d);
        }
        return c1990707kE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "nearby_c2_gecko_preload_opt", 31744, 0);
        if (intValue != 1 && intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_bdle_play_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_c2_gecko_preload_opt", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_bdle_resolution_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cache_resolution_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "screen_cast_enable_via_hotspot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_resolution_mix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_scene_id_track_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "send_try_cast_media_opt_2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_fall_param_isomorphism", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        JSONArray jSONArrayOptJSONArray = CastSettingsManager.LIZ().optJSONArray("ban_aweme_type");
        if (jSONArrayOptJSONArray != null) {
            return CastExtensionKt.LIZ(jSONArrayOptJSONArray);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        JSONArray jSONArrayOptJSONArray = CastSettingsManager.LIZ().optJSONArray("hide_flow_item_type");
        if (jSONArrayOptJSONArray != null) {
            return CastExtensionKt.LIZ(jSONArrayOptJSONArray);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_fall_param_isomorphism", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_compile_param_strategy_impr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_activity_theme_color_save_to_keva", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "countdown_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "countdown_support_music_loop", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_fix_camera_performance_statistic", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "fix_effect_level_discrepancy_bug", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_effect_level_discrepancy_bug", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "fix_new_segment_switch_effect_bug", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_new_segment_switch_effect_bug", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_record_tab_disappear", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "fix_template_fllow_point_end_time", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_template_fllow_point_end_time", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "fix_template_fllow_time_point", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_template_fllow_time_point", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "post_page_enable_title_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_livephoto_shoot_button_style_v0", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_livephoto_shoot_button_style_v1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(!ABManager.getInstance().getBooleanValue(true, "text_panel_and_advance_support_new_text_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_panel_and_advance_support_new_text_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_btm_register_thread", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_btmsdk_ab_revert", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "reverse_double_column_item_tag_icon", 31744, 1);
        Lazy lazy = SearchDoubleColumnCardTagReverseExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2252141Cyf c2252141Cyf = SearchSettingsDisplayNameSettings.LIZ;
        C2252141Cyf c2252141Cyf2 = (C2252141Cyf) settingsManager.getValueSafely("search_settings_display_name", C2252141Cyf.class, c2252141Cyf);
        if (c2252141Cyf2 == null) {
            C2252141Cyf c2252141Cyf3 = SearchSettingsDisplayNameSettings.LIZ;
            return c2252141Cyf;
        }
        return c2252141Cyf2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_sse_buffer_optimize", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_ai_markwon_cache_enable", 31744, false);
        Lazy lazy = AiTextMarkwonStructCacheExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("configuration_temporary_mcc", 305627596));
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_tag_optimize_client_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_tag_optimize_client_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean zLLII;
        IExternalExperimentService experimentService;
        IMSetReadState iMSetReadState = IMSetReadState.a;
        IIMService iIMService = (IIMService) IMSetReadState.b.getValue();
        if (iIMService != null && (experimentService = iIMService.getExperimentService()) != null) {
            zLLII = experimentService.LLII();
        } else {
            zLLII = false;
        }
        return Boolean.valueOf(zLLII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_settings_page_background_color_dark", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        IMProxy.get().getTickleService().getClass();
        if (C1727590uws.LIZ.LJFF()) {
            return new IMTickleSettingPageController();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gson_av_upload_misc_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opti_camera_facing", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) CountdownSupportMusicLoop.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) CountdownSupportMusicLoop.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anchors_standardization_ui_opt_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_piem_use_alog", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_opti_check_release", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_social_camera_into_main_shoot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_new_ui_for_story_publish_permission_panel", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pre_init_vesdk_for_social_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pre_register_config_for_social_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_social_camera_private_publish", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_social_text_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C684930Qn2 c684930Qn2 = SolidPathComponentDelayLoadExp.LIZ;
        C684930Qn2 c684930Qn22 = (C684930Qn2) aBManager.getValueSafely(true, "solid_path_component_delay_load", 31744, C684930Qn2.class, c684930Qn2);
        if (c684930Qn22 != null) {
            return c684930Qn22;
        }
        return c684930Qn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C564690Lya c564690Lya = new C564690Lya();
        C2262431DaA c2262431DaA = new C2262431DaA(AwemeListFragment.AwemeListCategory.PrivateAweme);
        c2262431DaA.k = true;
        c564690Lya.bindModel(c2262431DaA);
        return c564690Lya;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_count_consistency_check_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "interaction_notice_content_display_width_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_list_hide_online_status", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C20464214vd c20464214vd = NoticePageStableMixBtnOptExperiment.LIZ;
        C20464214vd c20464214vd2 = (C20464214vd) aBManager.getValueSafely(true, "im_interactive_notice_page_stable_opt_more", 31744, C20464214vd.class, c20464214vd);
        if (c20464214vd2 != null) {
            return c20464214vd2;
        }
        return c20464214vd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_request_timing_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_vh_deserialize_from_user_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "social_interaction_follow_push_btn_style_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "social_interaction_push_tag_color_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "afd_replace_notice_aweme_detail_request_path", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notification_detail_adapt_large_font_refine", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int iLJFF = 12;
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            iLJFF = C19448610wD.LJFF(12);
        }
        return Integer.valueOf(iLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Lazy lazy = PendantCloseSideBarCaptionAB.LIZ;
        boolean z = true;
        if (!((Boolean) PendantCloseSideBarCaptionAB.LIZIZ.getValue()).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pendant_side_bar_caption", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pendant_animation_fix", 31744, 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_pendant_avoid_video_button", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pendant_click_expand_optimize", 31744, 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_pendant_global_frequency", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_pendant_drag", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_pendant_drag", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_pendant_drag", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ieslive_disable_podcast_api", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "story_2.0_enable_story_tab_public_visibility", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1D21 c1d21 = StoryTabEmptyConfigSettings.LIZIZ;
        C1D21 c1d212 = (C1D21) settingsManager.getValueSafely("story_tab_sub_tab_empty_config", C1D21.class, c1d21);
        if (c1d212 != null) {
            return c1d212;
        }
        return c1d21;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1D02 c1d02 = (C1D02) SettingsManager.getInstance().getValueSafely("story24_tab_settings", C1D02.class, StoryTabSettings.LIZ);
        if (c1d02 == null) {
            return new C1D02();
        }
        return c1d02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileStoryTabHolderCreator.class, false);
        if (serviceFromMap != null) {
            return (IProfileStoryTabHolderCreator) serviceFromMap;
        }
        return ProfileTabAwemeHolderCreator.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_save_draft_enterance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_fix_tag_count", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return new C2237941Cbl(false, "", 0.0f, false, false, PreviewAudioPlayState.STOP.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        VoiceCloneApiRx.LIZ.getClass();
        return (VoiceCloneApiRx) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), VoiceCloneApiRx.class, 2001, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        final IAVPerformance iAVPerformanceProvideAVPerformance;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVMonitorServiceMonitorService = orNull.monitorService()) != null) {
            iAVPerformanceProvideAVPerformance = iAVMonitorServiceMonitorService.provideAVPerformance();
        } else {
            iAVPerformanceProvideAVPerformance = null;
        }
        return new C1DRX() { // from class: X.1DNw
            @Override // X.C1DRX
            public final void LIZ(String str) {
                IAVPerformance iAVPerformance = iAVPerformanceProvideAVPerformance;
                if (iAVPerformance != null) {
                    iAVPerformance.end(str, "fetch end");
                }
            }

            @Override // X.C1DRX
            public final void start(String str) {
                IAVPerformance iAVPerformance = iAVPerformanceProvideAVPerformance;
                if (iAVPerformance != null) {
                    iAVPerformance.start("av_music_download", str);
                }
            }

            @Override // X.C1DRX
            public final void step(String str, String str2) {
                IAVPerformance iAVPerformance = iAVPerformanceProvideAVPerformance;
                if (iAVPerformance != null) {
                    iAVPerformance.step(str, str2);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEDescHashTagSchemaMergeMaterial", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWESearchChallengeInnerShootTemplate", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ugc_better_header", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gecko_ignore_lock", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gecko_forbid_request", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gecko_register_by_spi", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_alog_write_func_addr_enabled_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_analyzer_enabled_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "player_jato_buffer_barrier", 31744, 0);
        Lazy lazy = PlayerJatoBufferBarrierExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PlayerJatoExp.LIZ;
        return (C14PS) aBManager.getValueSafely(true, "player_jato_play_config", 31744, C14PS.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!C2319031FjG.LJ()) {
            int intValue = ABManager.getInstance().getIntValue(true, "player_jato_queue_buffer", 31744, 0);
            Lazy lazy = PlayerJatoQueueBufferExp.LIZ;
            if (intValue != 1) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_image_cache_file_exists_check_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_images_cache_settings_opt_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_video_cache_expired_time_opt_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_video_cache_write_opt_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_transmitter_remote_transmit_enabled_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_transmitter_tt_sdk_alog_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_transmitter_sdk_transmit_enabled_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_scalpel_tag_enabled_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_transmitter_enabled_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        TimeRandom.Config config = (TimeRandom.Config) ABManager.getInstance().getValueSafely(true, "xiaoyi_donation_random_ab", 31744, TimeRandom.Config.class, TimeRandom.LIZ);
        if (config == null) {
            return new TimeRandom.Config(false, false, 0, false);
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((TimeRandom.Config) TimeRandom.LIZIZ.getValue()).getEnableRank());
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((TimeRandom.Config) TimeRandom.LIZIZ.getValue()).isRandom());
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((TimeRandom.Config) TimeRandom.LIZIZ.getValue()).getRepeatVideoCheck());
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Integer.valueOf(((TimeRandom.Config) TimeRandom.LIZIZ.getValue()).getTimeSortedMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_slide_slip_apply_effect_enable_vibrate", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_slide_slip_auto_use_last_effect_after_cancel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) EditApplyEffectEnableVibrate.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(((Boolean) EditApplyEffectEnableVibrate.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_profile_model_downgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_portrait_record_list_downgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_publish_preview_play_speed", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sticker_help_box_btn_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_async_render_opt_240229", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_async_render_view_type_check", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "stagger_layout_clear_span_cache_opt", 31744, 0);
        Lazy lazy = StaggerLayoutClearSpanCacheExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "stagger_layout_enable_staggered_end_align_opt", 31744, 0);
        Lazy lazy = StaggerLayoutEnableStaggeredEndAlignOptExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().end("tool_performance_open_choose_music_panel", "animation_finished");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "stagger_layout_enable_staggered_end_align_opt_ext", 31744, 0);
        Lazy lazy = StaggerLayoutEnableStaggeredEndAlignOptExtExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "stagger_offset_for_cache_addition_shift_optimize", 31744, 0);
        Lazy lazy = StaggerOffsetForCacheAdditionShiftOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "stagger_single_card_snap_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_adaptation", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_large_font_adaptation_small", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_adaptation_v2", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_large_font_adaptation_v3", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_music_info_large_font_adaptation", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return (CloseFriendsWidgetOptimizeConfig) SettingsManager.getInstance().getValueSafely("close_friends_widget_optimize_config", CloseFriendsWidgetOptimizeConfig.class, CloseFriendsWidgetOptimizeSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        C1CYJ c1cyj = DeeplinkHandlerActivityLaunchOptimizeExp.LIZ;
        C1CYJ c1cyj2 = (C1CYJ) aBManager.getValueSafely(true, "deeplinkhandleractivity_launch_opt_ab", 31744, C1CYJ.class, c1cyj);
        if (c1cyj2 != null) {
            return c1cyj2;
        }
        return c1cyj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("search_guide_search_bind", true);
        Lazy lazy = SearchGuideSearchBindSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_staggered_layout_fix", 31744, false);
        Lazy lazy = StaggeredLayoutFixAB.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        SearchLiveLynxAsyncRender.Config config = SearchLiveLynxAsyncRender.LIZ;
        SearchLiveLynxAsyncRender.Config config2 = (SearchLiveLynxAsyncRender.Config) aBManager.getValueSafely(true, "search_live_lynx_async_render", 31744, SearchLiveLynxAsyncRender.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ecg", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ABManager aBManager = ABManager.getInstance();
        AnrThreadPriorityABConfig anrThreadPriorityABConfig = AnrThreadPriorityAB.LIZ;
        AnrThreadPriorityABConfig anrThreadPriorityABConfig2 = (AnrThreadPriorityABConfig) aBManager.getValueSafely(true, "AnrThreadPriorityAB", 31744, AnrThreadPriorityABConfig.class, anrThreadPriorityABConfig);
        if (anrThreadPriorityABConfig2 != null) {
            return anrThreadPriorityABConfig2;
        }
        return anrThreadPriorityABConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2248281CsR c2248281CsR = AwemeNoticeIssueFixSetting.LIZ;
        C2248281CsR c2248281CsR2 = (C2248281CsR) settingsManager.getValueSafely("aweme_notice_issue_fix_setting", C2248281CsR.class, c2248281CsR);
        if (c2248281CsR2 == null) {
            C2248281CsR c2248281CsR3 = AwemeNoticeIssueFixSetting.LIZ;
            return c2248281CsR;
        }
        return c2248281CsR2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"campaign", "familiar_campaign", "live", "feed_live_share", "chat_calling", "message_shooting", "splash_show", "from_f2f", "creation_publish", "nearby_shake", "common", "luckydog"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1D5F c1d5f = FamiliarNoticeNewStoryConfigSettings.LIZ;
            C1D5F c1d5f2 = (C1D5F) settingsManager.getValueSafely("familiar_notice_new_story_config", C1D5F.class, c1d5f);
            if (c1d5f2 != null) {
                return c1d5f2;
            }
            return c1d5f;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.not.exp1.FamiliarNoticeNewStoryConfigSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return FamiliarNoticeNewStoryConfigSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FamiliarUnreadAvatarRequestHelper.LIZ.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF("publish 离开朋友页新增请求启动");
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            FamiliarUnreadAvatarRequestHelper.LJFF("teen mode on, publish 离开朋友页新增请求失败");
        } else {
            SlideEnterFamiliarRequestDotBeat.LJ.LJFF();
            NoticeManager.LJIIIZ(new FamiliarUnreadAvatarRequestHelper$requestSocialCount$1(), false, 20);
            FamiliarUnreadAvatarRequestHelper.LJFF("requestAfterExitFamiliar: request social count");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FamiliarUnreadAvatarRequestHelper.LIZ.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF("push 离开朋友页新增请求启动");
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            FamiliarUnreadAvatarRequestHelper.LJFF("teen mode on, push 离开朋友页新增请求失败");
        } else {
            SlideEnterFamiliarRequestDotBeat.LJ.LJFF();
            NoticeManager.LJIIIZ(new FamiliarUnreadAvatarRequestHelper$requestSocialCount$1(), false, 21);
            FamiliarUnreadAvatarRequestHelper.LJFF("requestAfterExitFamiliar: request social count");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FamiliarUnreadAvatarRequestHelper.LIZ.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF("离开朋友页新增请求启动");
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            FamiliarUnreadAvatarRequestHelper.LJFF("teen mode on, 离开朋友页新增请求失败");
        } else {
            SlideEnterFamiliarRequestDotBeat.LJ.LJFF();
            NoticeManager.LJIIIZ(new FamiliarUnreadAvatarRequestHelper$requestSocialCount$1(), false, 10);
            FamiliarUnreadAvatarRequestHelper.LJFF("requestAfterExitFamiliar: request social count");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1024860cfR[]{FTPortraitBuildManager.a, FTPortraitBuildManager.b, FTPortraitBuildManager.c, FTPortraitBuildManager.d, FTPortraitBuildManager.e, FTPortraitBuildManager.f, FTPortraitBuildManager.g});
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (((Boolean) ShowXiGuaRelatedBarOnly.LIZ.getValue()).booleanValue() && !((Boolean) EnableXiGuaNative.LIZ.getValue()).booleanValue() && ((Boolean) MicroAppNoDiversionRV.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (!((Boolean) ShowXiGuaRelatedBarOnly.LIZ.getValue()).booleanValue() && ((Boolean) EnableXiGuaNative.LIZ.getValue()).booleanValue() && ((Boolean) MicroAppNoDiversionRV.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (!((Boolean) ShowXiGuaRelatedBarOnly.LIZ.getValue()).booleanValue() && ((Boolean) EnableXiGuaNative.LIZ.getValue()).booleanValue() && !((Boolean) MicroAppNoDiversionRV.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1D97 c1d97;
        try {
            c1d97 = (C1D97) ABManager.getInstance().getValueSafely(true, "im_feed_share_guide_bar_exp", 31744, C1D97.class, IMFeedShareGuideBarExperiment.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.IMFeedShareGuideBarExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1D97 c1d972 = IMFeedShareGuideBarExperiment.LIZ;
            c1d97 = IMFeedShareGuideBarExperiment.LIZ;
        }
        if (c1d97 == null) {
            C1D97 c1d973 = IMFeedShareGuideBarExperiment.LIZ;
            return IMFeedShareGuideBarExperiment.LIZ;
        }
        return c1d97;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C2245621Co9 c2245621Co9 = ImColdStartFriendsOnlineNotifyExperiment.LIZIZ;
            C2245621Co9 c2245621Co92 = (C2245621Co9) settingsManager.getValueSafely("enable_notify_online_friends", C2245621Co9.class, c2245621Co9);
            if (c2245621Co92 != null) {
                c2245621Co92.LIZ = true;
                return c2245621Co92;
            }
            ImColdStartFriendsOnlineNotifyExperiment.LIZ.getClass();
            return c2245621Co9;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImColdStartFriendsOnlineNotifyExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ImColdStartFriendsOnlineNotifyExperiment.LIZ.getClass();
            return ImColdStartFriendsOnlineNotifyExperiment.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String strLIZJ;
        Lazy lazy = ImFriendOnlinePushSetting.LIZIZ;
        C2245671CoE c2245671CoE = (C2245671CoE) lazy.getValue();
        if (c2245671CoE != null) {
            strLIZJ = c2245671CoE.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            return "回复";
        }
        C2245671CoE c2245671CoE2 = (C2245671CoE) lazy.getValue();
        if (c2245671CoE2 == null) {
            return null;
        }
        return c2245671CoE2.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            return (C2245671CoE) SettingsManager.getInstance().getValueSafely("notify_friends_online_config", C2245671CoE.class, ImFriendOnlinePushSetting.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImFriendOnlinePushSetting$configInfo$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C2245671CoE c2245671CoE = ImFriendOnlinePushSetting.LIZ;
            return ImFriendOnlinePushSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        BirthDayWishPushHandler.Companion.getClass();
        CheckResult checkResultLIZ = C2245571Co4.LIZ();
        if (checkResultLIZ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZ.getReason());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ViewPagerOnPageSelectedOpt.LIZ.getClass();
        boolean z = false;
        if (ViewPagerOnPageSelectedOpt.LIZ()) {
            C2244811Cmq.LIZ.getClass();
            ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
            if (viewPagerOnPageChange2PlayerEventConfigLJ != null && viewPagerOnPageChange2PlayerEventConfigLJ.LJI() == 1) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            InnerPushExitInfoSettings.ExitConfig exitConfig = (InnerPushExitInfoSettings.ExitConfig) SettingsManager.getInstance().getValueSafely("inner_push_exit_upload", InnerPushExitInfoSettings.ExitConfig.class, InnerPushExitInfoSettings.DEFAULT);
            if (exitConfig == null) {
                return InnerPushExitInfoSettings.INSTANCE.getDEFAULT();
            }
            return exitConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ab.InnerPushExitInfoSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return InnerPushExitInfoSettings.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            InnerPushBaseReverseExp.BaseReverseConfig baseReverseConfig = (InnerPushBaseReverseExp.BaseReverseConfig) ABManager.getInstance().getValueSafely(true, "inner_push_base_reverse_exp", 31744, InnerPushBaseReverseExp.BaseReverseConfig.class, InnerPushBaseReverseExp.DEFAULT);
            if (baseReverseConfig == null) {
                return InnerPushBaseReverseExp.INSTANCE.getDEFAULT();
            }
            return baseReverseConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ab.InnerPushBaseReverseExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return InnerPushBaseReverseExp.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
        int i = 0;
        if (companion.getBigFontOptOpen()) {
            if (companion.getScaleRatio() == FontMode.LargeFont115.getFontScale()) {
                i = 1;
            } else if (companion.getScaleRatio() == FontMode.LargeFont130.getFontScale()) {
                i = 2;
            }
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$361(kotlin.jvm.internal.AFLambdaS346S0000000_48 r3) {
        /*
            com.ss.android.ugc.aweme.innerpush.banner.normativeness.AbsBaseNormativeBanner$Companion r3 = com.ss.android.ugc.aweme.innerpush.banner.normativeness.AbsBaseNormativeBanner.Companion
            boolean r0 = r3.getBigFontOptOpen()
            r2 = 0
            if (r0 == 0) goto L1e
            float r1 = r3.getScaleRatio()
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115
            float r0 = r0.getFontScale()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L23
            boolean r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushViewBigFontOpt.isExp1()
            if (r0 == 0) goto L39
            r2 = 1
        L1e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L23:
            float r1 = r3.getScaleRatio()
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            float r0 = r0.getFontScale()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L1e
            boolean r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushViewBigFontOpt.isExp1()
            if (r0 != 0) goto L39
            r2 = 4
            goto L1e
        L39:
            r2 = 2
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS346S0000000_48.invoke$361(kotlin.jvm.internal.AFLambdaS346S0000000_48):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
        int i = 0;
        if (companion.getBigFontOptOpen()) {
            if (companion.getScaleRatio() == FontMode.LargeFont115.getFontScale()) {
                i = 2;
            } else if (companion.getScaleRatio() == FontMode.LargeFont130.getFontScale()) {
                i = 4;
            }
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        int sceneId;
        ICastNotificationService iCastNotificationService = (ICastNotificationService) CastServiceManager.INSTANCE.getServiceOf(ICastNotificationService.class);
        boolean z = false;
        if (iCastNotificationService != null) {
            ICastSourceUIDepend castingDepend = CastSourceUIManager.INSTANCE.getCastingDepend();
            if (castingDepend != null) {
                sceneId = castingDepend.getSceneId();
            } else {
                sceneId = 0;
            }
            if (iCastNotificationService.enableShowNotificationScene(sceneId)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        return SetsKt__SetsKt.mutableSetOf(C2249841Cux.a, MuteGuidePopViewManager.a, C2249951Cv8.a, MuteInnerPushManager.INSTANCE, C2249941Cv7.a, MuteRemindManager.a, C2249891Cv2.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1CYL c1cyl = (C1CYL) ABManager.getInstance().getValueSafely(true, "delay_spread_exp", 31744, C1CYL.class, DelaySpreadExp.LIZ);
        if (c1cyl == null) {
            return new C1CYL(1000L, 30L, 50L, 100L, 30L, 1000L, 1, false);
        }
        return c1cyl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Integer supportFloatWindowEntrance;
        PadMoviePlayTogetherConfig padMoviePlayTogetherConfig = (PadMoviePlayTogetherConfig) PadMoviePlayTogetherExperiment.LIZ.getValue();
        boolean z = true;
        if (padMoviePlayTogetherConfig == null || (supportFloatWindowEntrance = padMoviePlayTogetherConfig.getSupportFloatWindowEntrance()) == null || supportFloatWindowEntrance.intValue() != 1 || !FlsExpServiceImpl.LJIIJ().LJIIL() || !IPadCommonServiceDelegate.INSTANCE.LJII()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        C1CY8 c1cy8LJI = LargeScreenCommonExperiment.LIZ().LJI();
        Lazy lazy = PadAutoplayOptExperiment.LIZ;
        if (Intrinsics.areEqual(c1cy8LJI, (Object) null)) {
            if (C0IIG.LIZ()) {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                return new C1CY8(1, 1, 1);
            }
            return new C1CY8(0, 0, 0);
        }
        return c1cy8LJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (BgAudioPlaybackModeConfig.LIZ().LIZIZ() > 0 && BgAudioPlaybackModeConfig.LIZ().LIZLLL() == 0 && BgAudioPlaybackModeConfig.LIZ().LIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        if (BgAudioPlaybackModeConfig.LIZ().LIZIZ() > 0 && BgAudioPlaybackModeConfig.LIZ().LIZLLL() > 0 && BgAudioPlaybackModeConfig.LIZ().LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        ArrayList arrayList = new ArrayList();
        if (PrivacyPermissionService.LIZIZ.LJJ()) {
            arrayList.add("friends");
        }
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mate", "closeFriends", "private", "matedontShare", "dontShare"}));
        return CollectionsKt__CollectionsJVMKt.listOf(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        JSONArray jSONArrayOptJSONArray = CastSettingsManager.LIZ().optJSONArray("support_aweme_type");
        if (jSONArrayOptJSONArray != null) {
            return CastExtensionKt.LIZ(jSONArrayOptJSONArray);
        }
        return CollectionsKt__CollectionsKt.mutableListOf(0, 4, 128);
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z;
        Lazy lazy = SearchDoubleColumnCardTagReverseExp.LIZ;
        if (((Boolean) SearchDoubleColumnCardTagReverseExp.LIZ.getValue()).booleanValue() && ((Boolean) SearchDoubleColumnCardTagReverseExp.LIZIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String successTitle;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            SchemaValidCheck schemaValidCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaValidCheck();
            if (schemaValidCheck == null || (successTitle = schemaValidCheck.getSuccessTitle()) == null) {
                successTitle = "";
            }
            c677850Qbc.LIZ.LIZ = successTitle;
            C676260QXt c676260QXt = new C676260QXt(48, 0.0d, 6);
            C677860Qbd c677860Qbd = c677850Qbc.LIZ;
            c677860Qbd.LIZJ = c676260QXt;
            c677860Qbd.LJFF = 1;
            CreativeStyleToastFactory.LIZ(validTopActivity, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            StickerIconOptiConfig stickerIconOptiConfig = StickerIconOptimizeConfig.LIZ;
            StickerIconOptiConfig stickerIconOptiConfig2 = (StickerIconOptiConfig) settingsManager.getValueSafely("tools_sticker_icon_opti_experiment", StickerIconOptiConfig.class, stickerIconOptiConfig);
            if (stickerIconOptiConfig2 == null) {
                StickerIconOptiConfig stickerIconOptiConfig3 = StickerIconOptimizeConfig.LIZ;
                return stickerIconOptiConfig;
            }
            return stickerIconOptiConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ex.StickerIconOptimizeConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StickerIconOptiConfig stickerIconOptiConfig4 = StickerIconOptimizeConfig.LIZ;
            return StickerIconOptimizeConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_rv_optimize_v1", 31744, 0);
        if (intValue == 999) {
            return Boolean.FALSE;
        }
        if (intValue != 2) {
            Lazy lazy = SearchRVOptimize.LIZ;
            if (intValue != 998) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_rv_optimize_v1", 31744, 0);
        if (intValue == 999) {
            return Boolean.FALSE;
        }
        if (intValue != 3) {
            Lazy lazy = SearchRVOptimize.LIZ;
            if (intValue != 998) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_rv_optimize_v1", 31744, 0);
        if (intValue == 999) {
            return Boolean.FALSE;
        }
        if (intValue != 1) {
            Lazy lazy = SearchRVOptimize.LIZ;
            if (intValue != 998) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        List<BusinessStyleConfig> styles = BootHomeStyleExperiment.LIZJ().getStyles();
        if (styles != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(styles, 10)), 16));
            for (Object obj : styles) {
                linkedHashMap.put(((BusinessStyleConfig) obj).getBusiness(), obj);
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        if (Build.VERSION.SDK_INT >= 31) {
            C2236201CXn c2236201CXn = PluginDexImageOptAB.LIZ;
            return PluginDexImageOptAB.LIZ;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("plugin_dex_image_config", 1);
        C2236201CXn c2236201CXn2 = new C2236201CXn();
        C2236201CXn c2236201CXn3 = PluginDexImageOptAB.LIZ;
        C2236201CXn c2236201CXn4 = PluginDexImageOptAB.LIZ;
        c2236201CXn2.LIZLLL(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("opt_config", c2236201CXn4.LIZ()));
        c2236201CXn2.LJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray("opt_plugin_array", c2236201CXn4.LIZIZ()));
        c2236201CXn2.LJFF(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray("skip_plugin_array", c2236201CXn4.LIZJ()));
        return c2236201CXn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        ABManager aBManager = ABManager.getInstance();
        C319730CYm c319730CYm = GeneralBootLandingExperiment.LIZ;
        C319730CYm c319730CYm2 = (C319730CYm) aBManager.getValueSafely(false, "hp_landing_config", 31744, C319730CYm.class, c319730CYm);
        C1BSH c1bsh = C1BSH.LIZIZ;
        String str = "exp init cost: " + (SystemClock.uptimeMillis() - jUptimeMillis) + ", value = " + c319730CYm2;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1bsh.getClass();
            PLog.LJFF("GeneralBootLandingExperiment", str);
        }
        if (c319730CYm2 != null) {
            return c319730CYm2;
        }
        return c319730CYm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) throws IOException {
        ABManager aBManager = ABManager.getInstance();
        C2237881Cbf[] c2237881CbfArr = PluginPreDownloadBlacklist.LIZ;
        C2237881Cbf[] c2237881CbfArr2 = (C2237881Cbf[]) aBManager.getValueSafely(true, "plugin_pre_download_blacklist_setting", 31744, C2237881Cbf[].class, c2237881CbfArr);
        if (c2237881CbfArr2 != null) {
            c2237881CbfArr = c2237881CbfArr2;
        }
        String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(c2237881CbfArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS407S0000000_48.get$arr$(120), 31, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugin_pre_download_blacklist_setting: ");
        sb.append(strJoinToString$default);
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(c2237881CbfArr.length), 16));
        for (C2237881Cbf c2237881Cbf : c2237881CbfArr) {
            Pair pair = TuplesKt.to(c2237881Cbf.LIZIZ(), ArraysKt___ArraysKt.toSet(c2237881Cbf.LIZ()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FacialGuessShootInfo facialGuessShootInfoLJJLIIIJLLLLLLLZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIIIJLLLLLLLZ();
        if (facialGuessShootInfoLJJLIIIJLLLLLLLZ == null) {
            return new FacialGuessShootInfo("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了");
        }
        return facialGuessShootInfoLJJLIIIJLLLLLLLZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FacialGuessShootInfo facialGuessShootInfoLJJLIIIJLLLLLLLZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIIIJLLLLLLLZ();
        if (facialGuessShootInfoLJJLIIIJLLLLLLLZ == null) {
            return new FacialGuessShootInfo("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了");
        }
        return facialGuessShootInfoLJJLIIIJLLLLLLLZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        FacialGuessShootInfo facialGuessShootInfoLJJLIIIJLLLLLLLZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIIIJLLLLLLLZ();
        if (facialGuessShootInfoLJJLIIIJLLLLLLLZ == null) {
            return new FacialGuessShootInfo("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了");
        }
        return facialGuessShootInfoLJJLIIIJLLLLLLLZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        String string;
        IConfigService iConfigServiceConfigService;
        ICacheService iCacheServiceCacheConfig;
        final C2260941DUr c2260941DUr = new C2260941DUr(AppContextManager.INSTANCE.getApplicationContext());
        c2260941DUr.LIZIZ = "94349537798";
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iConfigServiceConfigService = orNull.configService()) == null || (iCacheServiceCacheConfig = iConfigServiceConfigService.cacheConfig()) == null || (string = iCacheServiceCacheConfig.musicDir()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c2260941DUr.LIZ).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        c2260941DUr.LIZJ = string;
        return new InterfaceC2260231DRy() { // from class: X.1DUs
            @Override // X.InterfaceC2260231DRy
            public final String LIZ() {
                return c2260941DUr.LIZIZ;
            }

            @Override // X.InterfaceC2260231DRy
            public final String LIZIZ() {
                return c2260941DUr.LIZJ;
            }

            @Override // X.InterfaceC2260231DRy
            public final Context getApplication() {
                return c2260941DUr.LIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        final InterfaceC2232001CHj c2260971DUu;
        Context application;
        String path;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        try {
            Lazy<C2231991CHi> lazy = MusicBeatFileDownloadTask.LJIIIIZZ;
            application = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
            path = null;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.mus.do.MusicBeatFileDownloadTask$Companion$LRUCACHE$2", "inv1", "java/io/IOException", ProfileManager.VERSION);
            c2260971DUu = new InterfaceC2232001CHj() { // from class: X.1DS0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
        }
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(application, null)) != null) {
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
            }
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath();
            c2260971DUu = new C2260971DUu(new File(path, "music_effects"), ViewCompat.MEASURED_STATE_TOO_SMALL);
            return new InterfaceC2232001CHj(c2260971DUu) { // from class: X.1CHi
                public final RenamedArrayMap<String, androidx.core.util.Pair<Long, byte[]>> a = new RenamedArrayMap<>();
                public final InterfaceC2232001CHj b;

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    this.a.clear();
                    this.b.close();
                }

                {
                    this.b = c2260971DUu;
                }
            };
        }
        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath();
        }
        c2260971DUu = new C2260971DUu(new File(path, "music_effects"), ViewCompat.MEASURED_STATE_TOO_SMALL);
        return new InterfaceC2232001CHj(c2260971DUu) { // from class: X.1CHi
            public final RenamedArrayMap<String, androidx.core.util.Pair<Long, byte[]>> a = new RenamedArrayMap<>();
            public final InterfaceC2232001CHj b;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.a.clear();
                this.b.close();
            }

            {
                this.b = c2260971DUu;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf("slide_up", "impression", "slide_down", "enter_detail", "show", "music_play", "record", "record", "follow_card", "chat", "push", "prop", "enter_chat", "music_add", "remove_prop", "like_comment", "click_prop", "click_prop_tab", "click_like_count", "poi_click", "feed_enter", "collection_music", "click_share_button", "click", "enter_certification", "reply_comment", "dislike", "pre_install_check");
        Set<String> logWhiteSet = ((AppLogInterceptorV1Config) AppLogInterceptorV1AB.LIZJ.getValue()).getLogWhiteSet();
        if (logWhiteSet == null) {
            logWhiteSet = SetsKt__SetsKt.emptySet();
        }
        setMutableSetOf.addAll(logWhiteSet);
        return setMutableSetOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        Object obj;
        if (!C709802j7.LIZIZ()) {
            HomeStyleConfig homeStyleConfig = BootHomeStyleExperiment.LIZ;
            return BootHomeStyleExperiment.LIZ;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("boot_home_style_config", 0);
        Object obj2 = null;
        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getString("config", null);
        if (string != null && string.length() != 0) {
            HomeStyleConfig homeStyleConfig2 = BootHomeStyleExperiment.LIZ;
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    arrayList.add(new BusinessStyleConfig((String) listSplit$default2.get(0), Integer.parseInt((String) listSplit$default2.get(1)), Integer.parseInt((String) listSplit$default2.get(2)), Integer.parseInt((String) listSplit$default2.get(3)), Integer.parseInt((String) listSplit$default2.get(4)), Boolean.parseBoolean((String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, 5))));
                }
                Result.m1866constructorimpl(arrayList);
                obj = arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.BootHomeStyleExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            return new HomeStyleConfig((List) obj2, kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getLong("maxDelayTime", 2000L), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getInt("liveDataDelay", 0), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getInt("timeoutTrigger", 0), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getLong("resumeDelayTime", 1000L), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getBoolean("skipSplash", false), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getBoolean("fixSplashCleanMode", false), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getInt("noCacheVideoTrigger", 0));
        }
        HomeStyleConfig homeStyleConfig3 = BootHomeStyleExperiment.LIZ;
        return BootHomeStyleExperiment.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C1754050vdY.LJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_feed_share_guide_bar_last_show_time_scene_");
        sb.append("force");
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        Keva keva2 = C1754050vdY.LJ().LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_feed_share_guide_bar_show_scene_");
        sb2.append("force");
        int i = keva2.getInt(StringBuilderCache.release(sb2), 0);
        if (jCurrentTimeMillis - j >= 86400000 || C1D96.LIZ(jCurrentTimeMillis) != C1D96.LIZ(j)) {
            C1754050vdY.LJ().LJLI(1);
        } else {
            C1754050vdY.LJ().LJLI(i + 1);
        }
        Keva keva3 = C1754050vdY.LJ().LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_feed_share_guide_bar_last_show_time_scene_");
        sb3.append("force");
        keva3.storeLong(StringBuilderCache.release(sb3), jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS346S0000000_48 aFLambdaS346S0000000_48) {
        if (!C0IIG.LIZ()) {
            return Boolean.FALSE;
        }
        Iterator<T> it = PadIconModifyExperiment.LIZLLL().LIZIZ().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt__StringsJVMKt.equals(Build.BRAND, (String) next, true)) {
                if (next != null) {
                    if (!PadIconModifyExperiment.LIZLLL().LJI().isEmpty()) {
                        Iterator<T> it2 = PadIconModifyExperiment.LIZLLL().LJI().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (StringsKt__StringsJVMKt.equals(Build.MODEL, (String) next2, true)) {
                                if (next2 == null) {
                                    break;
                                }
                            }
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    Iterator<T> it3 = PadIconModifyExperiment.LIZLLL().LJFF().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (StringsKt__StringsJVMKt.equals(Build.MODEL, (String) next3, true)) {
                            if (next3 != null) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }
        }
        return Boolean.FALSE;
    }
}
