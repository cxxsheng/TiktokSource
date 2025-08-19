package kotlin.jvm.internal;

import O.O;
import X.AbstractC372720Ecd;
import X.C01AD;
import X.C01EV;
import X.C05C4;
import X.C05K0;
import X.C05K5;
import X.C0H2U;
import X.C0LS6;
import X.C0NAA;
import X.C0WE2;
import X.C0WNU;
import X.C0WT1;
import X.C0WXV;
import X.C0WY4;
import X.C0WY6;
import X.C0X0O;
import X.C0X8Q;
import X.C0X8R;
import X.C0X8S;
import X.C0XCO;
import X.C0XDA;
import X.C0XEY;
import X.C0XGO;
import X.C0XGS;
import X.C0XHV;
import X.C0XJA;
import X.C0XN5;
import X.C0XON;
import X.C0XX1;
import X.C1133650fUu;
import X.C1243460iM1;
import X.C1243490iM4;
import X.C1243720iMR;
import X.C1245604nL;
import X.C1849500y7V;
import X.C1989007jx;
import X.C1BO1;
import X.C1BQX;
import X.C1FCZ;
import X.C2232161CHz;
import X.C2397761Imx;
import X.C444301hO;
import X.C564070Lxa;
import X.C662820PsT;
import X.C823930WDs;
import X.C826900WPd;
import X.C827740WSj;
import X.C829100WXp;
import X.C830350Wb0;
import X.C830460WbB;
import X.C830830Wbm;
import X.C831060Wc9;
import X.C831100WcD;
import X.C833570WgC;
import X.C834890WiK;
import X.C835700Wjd;
import X.C835880Wjv;
import X.C837750Wmw;
import X.C840670Wre;
import X.C841570Wt6;
import X.C841930Wtg;
import X.C842500Wub;
import X.C844940WyX;
import X.C846530X2q;
import X.C848010X8i;
import X.C848480XAd;
import X.C848910XBu;
import X.C849830XFi;
import X.C852220XOn;
import X.C852290XOu;
import X.C852320XOx;
import X.C852470XPm;
import X.C853250XSm;
import X.C854040XVn;
import X.C854360XWt;
import X.C854480XXf;
import X.C854500XXh;
import X.C854830XYo;
import X.C854980XZd;
import X.C855000XZf;
import X.C855060XZl;
import X.C855540XaX;
import X.C855570Xaa;
import X.C855720Xap;
import X.C855830Xb0;
import X.C856320Xbn;
import X.C857000Xct;
import X.C857360XdT;
import X.C857570Xdo;
import X.C857600Xdr;
import X.C857630Xdu;
import X.C857660Xdx;
import X.C859010Xg8;
import X.C891703Ts;
import X.CallableC857580Xdp;
import X.CallableC857590Xdq;
import X.InterfaceC21561519Jq;
import X.InterfaceC564100Lxd;
import X.InterfaceC824000WDz;
import X.InterfaceC829820Wa9;
import X.InterfaceC830320Wax;
import X.InterfaceC833580WgD;
import X.InterfaceC833600WgF;
import X.InterfaceC835740Wjh;
import X.InterfaceC844280WxT;
import X.InterfaceC848920XBv;
import X.InterfaceC856970Xcq;
import X.InterfaceC857810XeC;
import X.InterfaceC859530Xgy;
import X.InterfaceC992670bpW;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import Y.AObserverS250S0100000_20;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.livesdk.chatroom.brightness.LiveBrightnessService;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.ReplayIO;
import com.bytedance.bdauditsdkbase.core.problemscan.ServiceReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.BdpLargeScreenConfigBase;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.dux.push.PushQueue;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.argus.base.ArgusMonitor;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi;
import com.bytedance.ies.ugc.aweme.classroom.outline.LogRecommendCardsShowEvent;
import com.bytedance.ies.ugc.aweme.classroom.outline.OutlineOperationState;
import com.bytedance.ies.ugc.aweme.classroom.outline.RefreshServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.uploader.auth.AuthRepository;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.common.constant.NetStatusType;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.net.NetMgr;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.common.view.FWindow;
import com.bytedance.oscar.common.view.panel.CaseInfoPanelDialog;
import com.bytedance.oscar.common.view.panel.FloatPanel;
import com.bytedance.oscar.common.view.panel.PanelView;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.filecache.strategy.CleanStrategies;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.skity.Settings;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Style;
import com.bytedance.timon.network.api.ITimonWebViewHookService;
import com.bytedance.timon.network.hook.webview.TimonWebViewHookServiceImpl;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.PageDataManager;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.WindowManagerGlobalUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.extplugin.image.ICustomImgLoader;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.api.extplugin.image.ICustomImgWidget;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.exp.C2BottomTabEntranceExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchDirectlySnackBarBubbleExp;
import com.ss.android.ugc.aweme.comment.settings.CommentKeyboardFragmentShowInDialogFixSettings;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commercialize.service.CommerceAlertInterceptStrategy;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogManageUtil;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HomeBottomTabLongPressExp;
import com.ss.android.ugc.aweme.experiment.HomeSideBarEntranceBadgeBlackListExp;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.experiment.SettingRedDotFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.FetchDanmakuConfigRunnable;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuEventDelegate;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleDiggGuideCountAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPriority;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPriorityConf;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuRemoteGuideAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSkityEnlargeAtlasCache;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchIntroductionAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceSkityOrNoAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewEventTypes;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPriorityType;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfEndType;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuOptionItemSettings;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuMonitor;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render.debug.DebugInfoRenderItem;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.AuthorTagCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.BackgroundCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.ContentTextCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggCountTextCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.OfficialIconCell;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.StickerIconCell;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanGlobalPlayerListener;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseModeConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseEnablePageAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.settings.TestFeedBackSettings;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnRemoveManufacturerExp;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogMonitorFakeMobList;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewUsePizzaExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorContentIdConfig;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorDataExpirationTimeConfig;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.keva.DialogMobKevaHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.homepage.experiment.BottomTabHomeTabRefreshOptExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp;
import com.ss.android.ugc.aweme.homepage.tab.settings.LimitVisibleTabShowBadgeSetting;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentListAPI;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleSidebarService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionAb;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.configservice.ThemeSwitchShowInitConfigService;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.mate.apply.MateApplicationSeparateDaysTitleSetting;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.RecentlyUseGamesPreloadExp;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.SidebarMiniAppPreloadAB;
import com.ss.android.ugc.aweme.ml.video.annie.AnnieBottomSheetDialog;
import com.ss.android.ugc.aweme.ml.video.annie.RoundedFrameLayout;
import com.ss.android.ugc.aweme.ml.video.annie.queryresolver.NavBarColorQueryResolver;
import com.ss.android.ugc.aweme.ml.video.panel.LongVideoPlusApi;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;
import com.ss.android.ugc.aweme.playable.interactive.utils.InteractivePlayableApi;
import com.ss.android.ugc.aweme.playable.interactive.utils.PlayableOpenTestApi;
import com.ss.android.ugc.aweme.plugin.utils.PluginTriggerMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.replay.setting.ReplayVideoPlayNumExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAIVoiceHotZoneIncreaseExperiment;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiSideBarConfig;
import com.ss.android.ugc.aweme.search.visualsearch.ui.roundcorner.RoundCornerHelper;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.services.NitaMemoryOptAB;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.IThemeSwitchShowInitConfigService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.ThemeSwitchShow;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryCardDataType;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryNewStyleUtils;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.liveanim.LiveAnimatorManager;
import com.ss.android.ugc.aweme.sidebar.component.wallet.api.SideBarWalletApi;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLynxDelayV1AB;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarRectangleAnimSizeExp;
import com.ss.android.ugc.aweme.slide.api.WalletSubApi;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService;
import com.ss.android.ugc.aweme.vibrator.TaskPageVibratorServiceDowngradeImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.lang.reflect.Field;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class AFLambdaS318S0000000_20 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(682);
    public final int $t;

    /* renamed from: com_bytedance_bpea_entry_api_camera_Camera1Entry$Companion$open$1_-1495674918_android_hardware_Camera_open$0, reason: not valid java name */
    public static Camera m3083xcb1a6c26() {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(-1495674918);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open();
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    public static AFLambdaS318S0000000_20 get$arr$(int i) {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = (AFLambdaS318S0000000_20) arr$.get(i);
        if (aFLambdaS318S0000000_20 != null) {
            return aFLambdaS318S0000000_20;
        }
        arr$.compareAndSet(i, null, new AFLambdaS318S0000000_20(i));
        return (AFLambdaS318S0000000_20) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C444301hO.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C444301hO.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "1 2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "3";
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "landscape";
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "landscape";
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "{\n  \"common\": {\n    \"period\": 300000,\n    \"retry_count\": 3,\n    \"retry_interval\": 2000,\n    \"alpha\": \"0.5\",\n    \"rgb\": \"000000\",\n    \"skip_launch\": 0,\n    \"use_jsb_request\": 1,\n    \"use_native_report\": 1,\n    \"use_dialog_size_v2\": 1,\n    \"pre_create\": 0,\n    \"request_encrypt\": 0,\n    \"verify_use_dialog_v2\": 1,\n    \"identity_use_dialog_v2\": 1,\n    \"h5_load_retry_enable\": 1,\n    \"h5_load_timeout\": 8000,\n    \"verify_cancellable\": 1,\n    \"use_cache\": 0,\n    \"h5_verify_acc_switch\": 1,\n    \"h5_verify_gyro_switch\": 1,\n    \"sensor_update_interval\": 0.05,\n    \"sensor_max_num\": 1200,\n    \"host\": {\n      \"cn\": \"https://vcs.zijieapi.com/\",\n      \"boe\": \"https://vcs-boe.bytedance.net/\"\n    },\n    \"back_up_host\": {\n      \"cn\": \"https://vcs.zijieapi.com/\",\n      \"boe\": \"https://vcs-boe.bytedance.net/\"\n    },\n    \"popup_url\": {\n      \"cn\": \"https://rmc.bytedance.com/verifycenter/normal-popup\"\n    }\n  },\n  \"self_unpunish\": {\n    \"url\": {\n      \"cn\": \"https://unpkg.byted-static.com/byted/secsdk-unpunish/1.7.3/output/index.html\",\n      \"boe\": \"https://unblock.web.bytedance.net/\"\n    },\n    \"host\": {\n      \"cn\": \"https://rc.snssdk.com\",\n      \"boe\": \"https://rc-boe.snssdk.com/\"\n    },\n    \"height\": 0,\n    \"width\": 0\n  },\n  \"qa\": {\n    \"host\": {\n      \"cn\": \"https://rc.snssdk.com\",\n      \"boe\": \"https://rc-boe.snssdk.com/\"\n    },\n    \"url\": {\n      \"cn\": \"https://unpkg.byted-static.com/byted/secsdk-qa/1.2.6/build/index.html\",\n      \"boe\": \"https://qa.web.bytedance.net\"\n    },\n    \"height\": 318,\n    \"width\": 300\n  },\n  \"sms\": {\n    \"host\": {\n      \"cn\": \"https://rc.snssdk.com\",\n      \"boe\": \"https://rc-boe.snssdk.com/\"\n    },\n    \"url\": {\n      \"cn\": \"https://unpkg.byted-static.com/byted/secsdk-mobile-original/1.9.9/build/index.html\",\n      \"boe\": \"https://mobile.web.bytedance.net/\"\n    },\n    \"height\": 0,\n    \"width\": 0\n  },\n  \"twice_verify\": {\n    \"host\": {\n      \"cn\": \"\"\n    },\n    \"url\": {\n      \"cn\": \"/verifycenter/authentication\"\n    },\n    \"height\": 0,\n    \"width\": 0\n  },\n  \"verify\": {\n    \"host\": {\n      \"cn\": \"https://verify.zijieapi.com/\",\n      \"boe\": \"https://boe-verify.bytedance.net/\"\n    },\n    \"back_up_host\": {\n      \"cn\": \"https://verify.zijieapi.com/\",\n      \"boe\": \"https://boe-verify.bytedance.net/\"\n    },\n    \"url\": {\n      \"cn\": \"https://rmc.bytedance.com/verifycenter/captcha\",\n      \"boe\": \"https://captcha.web.bytedance.net/\"\n    },\n    \"height\": 303,\n    \"width\": 300\n  },\n  \"smarter_verify\": {\n    \"url\": {\n      \"cn\": \"https://unpkg.byted-static.com/byted/secsdk-smart-captcha/0.0.8/output/app/smarter/index.html\"\n    },\n    \"host\": {\n      \"cn\": \"https://verify.snssdk.com/\"\n    },\n    \"back_up_host\": {\n      \"cn\": \"https://verify.snssdk.com/\"\n    },\n    \"width\": 0,\n    \"height\": 0\n  },\n  \"smartest_verify\": {\n    \"url\": {\n      \"cn\": \"https://unpkg.byted-static.com/byted/secsdk-smart-captcha/0.0.8/output/app/smartest/index.html\"\n    },\n    \"host\": {\n      \"cn\": \"https://verify.snssdk.com/\"\n    },\n    \"back_up_host\": {\n      \"cn\": \"https://verify.snssdk.com/\"\n    },\n    \"width\": 0,\n    \"height\": 0\n  },\n  \"verify_identity\": {\n    \"report_url\": {\n      \"cn\": \"https://verify.zijieapi.com/captcha/reportIdentity\",\n      \"boe\": \"https://boe-verify.bytedance.net/captcha/reportIdentity\"\n    }\n  },\n  \"auth\": {\n    \"host\": {\n      \"cn\": \"https://verify.zijieapi.com/\",\n      \"boe\": \"https://boe-verify.bytedance.net/\"\n    },\n    \"agreement_version\": \"1.0.0\",\n    \"agreement_url\": \"https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/9cbe3f57-32d8-487d-bb13-aa4691be1909.html\",\n    \"agreement_title\": \"《人脸信息处理人机识别规则》\",\n    \"help_url\": \"https://rmc.bytedance.com/verifycenter/huoti/help\",\n    \"cancellable\": 1,\n    \"timeout\": 10000\n  },\n  \"nocaptcha\": {\n    \"trigger_sec_sdk\": true,\n    \"collect_touch_event\": true,\n    \"collect_touch_event_pre\":true,\n    \"collect_page_history_pre\":true,\n    \"collect_page_history\": true,\n    \"report_time_out\": 2000,\n    \"async_collect_time_out\": 10000\n  }\n}";
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "landscape";
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "portrait";
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad";
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "0,0.54,0.9,1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "#99000000,#cc000000,#000000,#000000";
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "#00000000,#8A000000,#000000,#000000";
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "#4D000000";
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "#66000000";
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS318S0000000_20(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint.FontMetrics();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Application.ActivityLifecycleCallbacks() { // from class: X.03jz
            public final ArrayList<Activity> a = new ArrayList<>();

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                this.a.remove(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                this.a.add(activity);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ReentrantLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint.FontMetrics();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PageDataManager.LJ.getClass();
        return PageDataManager.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PageDataManager.LJ.getClass();
        return PageDataManager.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PermissionVerifySystem.LIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LiveBrightnessService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return HomepageCommonService.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("guidance_repository_enter_key");
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("guidance_repository_times_key");
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new InterfaceC992670bpW() { // from class: X.0bpP
            @Override // X.InterfaceC992670bpW
            public final void LIZIZ(AbsElement<?> card, C992650bpU c992650bpU) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            @Override // X.InterfaceC992670bpW
            public final void LIZ(AbsElement<?> card, C992570bpM loadData, C992650bpU c992650bpU) throws JSONException {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(loadData, "loadData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loading finish ");
                sb.append(loadData);
                sb.append(' ');
                sb.append(c992650bpU);
                StringBuilderCache.release(sb);
                if (loadData.LIZ == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("card_id", loadData.LJ);
                    jSONObject.put("error_code", loadData.LJFF);
                    jSONObject.put("error_msg", loadData.LJI);
                    SharkMobHelper.LJFF("ls_shark_container_load_error", jSONObject);
                }
                JSONObject jSONObjectLIZ = C992580bpN.LIZ(loadData);
                ExtKt.merge(jSONObjectLIZ, C992580bpN.LIZIZ(c992650bpU), false);
                jSONObjectLIZ.put("schema", card.LJ("schema"));
                SharkMobHelper.LJFF("ls_shark_container_load_result", jSONObjectLIZ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C835700Wjd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ThreadPoolHelper.getIOExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C835880Wjv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C846530X2q();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("REPO_OPTIONS_DIALOG_AD_COMMENT_TIPS");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new CommentImgUploadCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        PrivacyDialogManager.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        PrivacyDialogManager.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("privacy_dialog_new_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C0XHV() { // from class: X.0XHX
            @Override // X.C0XHV
            public final boolean LIZ(Collection<C2077207yB> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                C561410LtI c561410LtILIZJ = DateUtils.LIZJ();
                C561410LtI c561410LtILIZ = DateUtils.LIZ(6);
                for (C2077207yB c2077207yB : items) {
                    long j = c561410LtILIZ.LIZ;
                    long j2 = c561410LtILIZJ.LIZIZ;
                    long j3 = c2077207yB.LIZ;
                    if (j <= j3 && j3 <= j2) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Typeface.create("sans-serif-medium", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Typeface.create("sans-serif-medium", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C2232161CHz.LIZLLL("M8.10133 1.6217C7.15986 0.746824 6.04385 0.278076 4.82203 0.278076C2.31851 0.278076 0.25 2.40536 0.25 4.93108C0.25 5.00346 0.251491 5.05984 0.252517 5.09865C0.2527 5.10558 0.252868 5.11194 0.253011 5.11774L0.253346 5.13492C0.250833 5.15012 0.249714 5.16563 0.250062 5.18126C0.256836 5.48503 0.331472 5.89277 0.427603 6.26941C0.523122 6.64364 0.647096 7.01538 0.765137 7.24869C1.50318 8.81632 3.02154 10.4086 4.35852 11.6222C5.03121 12.2327 5.66503 12.7536 6.14341 13.1346C6.37158 13.3163 6.56462 13.4663 6.70917 13.5786L6.7298 13.5947C6.80342 13.6519 6.86246 13.6979 6.90637 13.7327C6.92833 13.7501 6.94549 13.764 6.95825 13.7746C6.97256 13.7865 6.97644 13.7902 6.97504 13.7889L6.98209 13.7958C7.19675 14.0068 7.47271 14.2781 8 14.2781C8.52729 14.2781 8.80325 14.0068 9.0179 13.7958L9.02495 13.7889C9.02445 13.7894 9.02554 13.7883 9.02907 13.7851L9.04284 13.7731C9.05475 13.7629 9.07051 13.7498 9.09042 13.7335C9.13026 13.7008 9.1834 13.658 9.24939 13.6051C9.26442 13.593 9.28008 13.5804 9.29635 13.5674C9.42228 13.4663 9.58465 13.336 9.77461 13.1809C10.2037 12.8305 10.7747 12.3525 11.3937 11.7912C12.6272 10.6725 14.0684 9.20765 14.9511 7.75139C14.9587 7.73876 14.9653 7.72548 14.9706 7.71171C15.0387 7.53496 15.0795 7.4545 15.2006 7.26958C15.2097 7.25579 15.2173 7.24115 15.2235 7.22586C15.2641 7.12491 15.3023 7.03483 15.3398 6.95977C15.3787 6.88196 15.4096 6.83493 15.4313 6.81093C15.4569 6.78259 15.4756 6.74877 15.4861 6.71206C15.6458 6.15359 15.7405 5.71427 15.75 5.18013C15.7502 5.16576 15.7492 5.15143 15.747 5.13732C15.7471 5.13207 15.7472 5.12462 15.7474 5.11405C15.7476 5.10823 15.7477 5.10186 15.7479 5.09494C15.7487 5.05695 15.75 5.00236 15.75 4.93108C15.75 2.40646 13.6804 0.278076 11.178 0.278076C9.97115 0.278076 8.84871 0.735619 8.10133 1.6217Z");
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("blocking_words_tips");
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("repo_danmaku_config_v2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return m3083xcb1a6c26();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("video_quality_set_feed_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return SetsKt__SetsJVMKt.setOf("inner_push_high");
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentLinkedDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new InterfaceC564100Lxd() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK$appWindowEventListener$2$1
            @Override // X.InterfaceC564100Lxd
            public final void LIZIZ(Window window, View view, String str) {
                C564070Lxa.LIZ(window, view, str);
            }

            @Override // X.InterfaceC564100Lxd
            public final void LIZ(Window window, View rootView, String pageName) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                DialogMonitorSDK.INSTANCE.getClass();
                if (DialogMonitorSDK.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDK.LIZLLL, null, null, new DialogMonitorSDK$appWindowEventListener$2$1$onPageOut$1(window, rootView, pageName, null), 3, null);
            }

            @Override // X.InterfaceC564100Lxd
            public void onKeyEvent(Window window, View rootView, KeyEvent event) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(event, "event");
                DialogMonitorSDK.INSTANCE.getClass();
                if (DialogMonitorSDK.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDK.LIZLLL, null, null, new DialogMonitorSDK$appWindowEventListener$2$1$onKeyEvent$1(window, rootView, event, null), 3, null);
            }

            @Override // X.InterfaceC564100Lxd
            public void onTouchEvent(Window window, View rootView, MotionEvent event) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(event, "event");
                DialogMonitorSDK.INSTANCE.getClass();
                if (DialogMonitorSDK.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDK.LIZLLL, null, null, new DialogMonitorSDK$appWindowEventListener$2$1$onTouchEvent$1(event.getX(), event.getY(), window, rootView, event.getAction(), event.getRawX(), event.getRawY(), null), 3, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new InterfaceC564100Lxd() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2$appWindowEventListener$2$1
            @Override // X.InterfaceC564100Lxd
            public final void LIZIZ(Window window, View view, String str) {
                C564070Lxa.LIZ(window, view, str);
            }

            @Override // X.InterfaceC564100Lxd
            public final void LIZ(Window window, View rootView, String pageName) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                if (DialogMonitorSDKV2.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDKV2.LJ, null, null, new DialogMonitorSDKV2$appWindowEventListener$2$1$onPageOut$1(window, rootView, pageName, null), 3, null);
            }

            @Override // X.InterfaceC564100Lxd
            public void onKeyEvent(Window window, View rootView, KeyEvent event) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(event, "event");
                if (DialogMonitorSDKV2.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDKV2.LJ, null, null, new DialogMonitorSDKV2$appWindowEventListener$2$1$onKeyEvent$1(window, rootView, event, null), 3, null);
            }

            @Override // X.InterfaceC564100Lxd
            public void onTouchEvent(Window window, View rootView, MotionEvent event) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(event, "event");
                if (DialogMonitorSDKV2.LIZ(rootView) || !DialogMonitorDataManager.LJI(rootView)) {
                    return;
                }
                BuildersKt__Builders_commonKt.async$default(DialogMonitorSDKV2.LJ, null, null, new DialogMonitorSDKV2$appWindowEventListener$2$1$onTouchEvent$1(event.getX(), event.getY(), window, rootView, event.getAction(), event.getRawX(), event.getRawY(), null), 3, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("tc_dialog_mob_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Runnable() { // from class: X.0Wfz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = DialogMonitorDataManager.LJ().entrySet().iterator();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (it.hasNext()) {
                    if (jElapsedRealtime - ((C855930XbA) ((Map.Entry) it.next()).getValue()).LJII > DialogMonitorDataManager.LIZIZ()) {
                        it.remove();
                    }
                }
                ((Handler) DialogMonitorDataManager.LIZLLL.getValue()).postDelayed(this, DialogMonitorDataManager.LIZIZ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(R.id.f3f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return DuxComponentServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new PushQueue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("visitor_entrance_user_display");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C0XGS>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent$diffCallback$2$a
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C0XGS c0xgs, C0XGS c0xgs2) {
                C0XGS oldItem = c0xgs;
                C0XGS newItem = c0xgs2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.LIZ(), newItem.LIZ());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C0XGS c0xgs, C0XGS c0xgs2) {
                C0XGS oldItem = c0xgs;
                C0XGS newItem = c0xgs2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (Intrinsics.areEqual(oldItem.LIZIZ(), newItem.LIZIZ()) && Intrinsics.areEqual(oldItem.LIZLLL(), newItem.LIZLLL()) && Intrinsics.areEqual(oldItem.LJI(), newItem.LJI()) && Intrinsics.areEqual(oldItem.LJIIIIZZ(), newItem.LJIIIIZZ()) && Intrinsics.areEqual(oldItem.LIZJ(), newItem.LIZJ())) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C0XGO>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent$mHighValueDiffCallback$2$a
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C0XGO c0xgo, C0XGO c0xgo2) {
                C0XGO oldItem = c0xgo;
                C0XGO newItem = c0xgo2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.LIZ(), newItem.LIZ());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C0XGO c0xgo, C0XGO c0xgo2) {
                C0XGO oldItem = c0xgo;
                C0XGO newItem = c0xgo2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (Intrinsics.areEqual(oldItem.LIZIZ(), newItem.LIZIZ()) && Intrinsics.areEqual(oldItem.LJI(), newItem.LJI()) && Intrinsics.areEqual(oldItem.LJ(), newItem.LJ()) && Intrinsics.areEqual(oldItem.LIZLLL(), newItem.LIZLLL()) && Intrinsics.areEqual(oldItem.LIZJ(), newItem.LIZJ()) && oldItem.LJII() == newItem.LJII() && Intrinsics.areEqual(oldItem.LJFF(), newItem.LJFF())) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("pad_game_sl_banner");
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new InterfaceC21561519Jq() { // from class: X.0WQD
            @Override // X.InterfaceC21561519Jq
            public final void LIZ(Activity activity, int i, int i2) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                PadBusinessLegacyServiceImpl.LJIIJ().LJFF(activity, i, i2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("repo_keva_pad_red_dot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return HomepageCommonService.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ICustomImgHandler() { // from class: X.0XIV
            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgHandler
            public final ICustomImgLoader getCustomImgLoader() {
                return null;
            }

            @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgHandler
            public final ICustomImgWidget getWidget(FrameLayout container, TextView textView, Spanned text, ICustomImgSpan span) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(span, "span");
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C0XIU(context);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new TextPaint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_ai_side_bar", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Region();
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new RoundCornerHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C841930Wtg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("setting");
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewOutlineProvider() { // from class: X.0Ws9
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Region();
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.RoundCornerHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("repo_home_sidebar");
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_home_sidebar", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.getMPFHomeTabBubbleAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C842500Wub(null, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_home_sidebar", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return IMsgReachSideBarEntranceService.LIZ.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C0WY6>() { // from class: X.0X7x
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C0WY6 oldItem, C0WY6 newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C0WY6 c0wy6, C0WY6 c0wy62) {
                C0WY6 oldItem = c0wy6;
                C0WY6 newItem = c0wy62;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.LJ(), newItem.LJ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C2397761Imx.LIZIZ.getDouLabService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C831060Wc9>() { // from class: X.0X7s
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C831060Wc9 c831060Wc9, C831060Wc9 c831060Wc92) {
                C831060Wc9 oldItem = c831060Wc9;
                C831060Wc9 newItem = c831060Wc92;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.LIZIZ() == newItem.LIZIZ()) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(C831060Wc9 c831060Wc9, C831060Wc9 c831060Wc92) {
                String aid;
                String aid2;
                C831060Wc9 oldItem = c831060Wc9;
                C831060Wc9 newItem = c831060Wc92;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                Aweme awemeLIZ = oldItem.LIZ();
                if (awemeLIZ != null) {
                    aid = awemeLIZ.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLIZ2 = newItem.LIZ();
                if (awemeLIZ2 != null) {
                    aid2 = awemeLIZ2.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid, aid2)) {
                    return null;
                }
                return Boolean.TRUE;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C831060Wc9 c831060Wc9, C831060Wc9 c831060Wc92) {
                String aid;
                String aid2;
                Long lValueOf;
                AwemeStatistics statistics;
                AwemeStatistics statistics2;
                C831060Wc9 oldItem = c831060Wc9;
                C831060Wc9 newItem = c831060Wc92;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                Aweme awemeLIZ = oldItem.LIZ();
                Long lValueOf2 = null;
                if (awemeLIZ != null) {
                    aid = awemeLIZ.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLIZ2 = newItem.LIZ();
                if (awemeLIZ2 != null) {
                    aid2 = awemeLIZ2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    Aweme awemeLIZ3 = oldItem.LIZ();
                    if (awemeLIZ3 != null && (statistics2 = awemeLIZ3.getStatistics()) != null) {
                        lValueOf = Long.valueOf(statistics2.getDiggCount());
                    } else {
                        lValueOf = null;
                    }
                    Aweme awemeLIZ4 = newItem.LIZ();
                    if (awemeLIZ4 != null && (statistics = awemeLIZ4.getStatistics()) != null) {
                        lValueOf2 = Long.valueOf(statistics.getDiggCount());
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("sidebar_video_series");
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C0WY4>() { // from class: X.0X7y
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C0WY4 oldItem, C0WY4 newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C0WY4 c0wy4, C0WY4 c0wy42) {
                C0WY4 oldItem = c0wy4;
                C0WY4 newItem = c0wy42;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.LIZJ(), newItem.LIZJ());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C0XEY>() { // from class: X.0XEA
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C0XEY c0xey, C0XEY c0xey2) {
                C0XEY oldItem = c0xey;
                C0XEY newItem = c0xey2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.LIZ(), newItem.LIZ());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C0XEY c0xey, C0XEY c0xey2) {
                C0XEY oldItem = c0xey;
                C0XEY newItem = c0xey2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (Intrinsics.areEqual(oldItem.LIZIZ(), newItem.LIZIZ()) && Intrinsics.areEqual(oldItem.LIZJ(), newItem.LIZJ())) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_home_sidebar", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C831100WcD>() { // from class: X.0X8K
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C831100WcD c831100WcD, C831100WcD c831100WcD2) {
                C831100WcD oldItem = c831100WcD;
                C831100WcD newItem = c831100WcD2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.LIZIZ() == newItem.LIZIZ()) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(C831100WcD c831100WcD, C831100WcD c831100WcD2) {
                C831100WcD oldItem = c831100WcD;
                C831100WcD newItem = c831100WcD2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (((oldItem.LIZ() instanceof Aweme) && (newItem.LIZ() instanceof Aweme) && Intrinsics.areEqual(((Aweme) oldItem.LIZ()).getAid(), ((Aweme) newItem.LIZ()).getAid())) || ((oldItem.LIZ() instanceof C831110WcE) && (newItem.LIZ() instanceof C831110WcE) && Intrinsics.areEqual(((C831110WcE) oldItem.LIZ()).LIZIZ(), ((C831110WcE) newItem.LIZ()).LIZIZ()))) {
                    return Boolean.TRUE;
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C831100WcD c831100WcD, C831100WcD c831100WcD2) {
                Long lValueOf;
                C831100WcD oldItem = c831100WcD;
                C831100WcD newItem = c831100WcD2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                int iLIZIZ = newItem.LIZIZ();
                if (iLIZIZ == HistoryCardDataType.AWEME.getValue()) {
                    if ((oldItem.LIZ() instanceof Aweme) && (newItem.LIZ() instanceof Aweme) && Intrinsics.areEqual(((Aweme) oldItem.LIZ()).getAid(), ((Aweme) newItem.LIZ()).getAid())) {
                        AwemeStatistics statistics = ((Aweme) oldItem.LIZ()).getStatistics();
                        Long lValueOf2 = null;
                        if (statistics != null) {
                            lValueOf = Long.valueOf(statistics.getDiggCount());
                        } else {
                            lValueOf = null;
                        }
                        AwemeStatistics statistics2 = ((Aweme) newItem.LIZ()).getStatistics();
                        if (statistics2 != null) {
                            lValueOf2 = Long.valueOf(statistics2.getDiggCount());
                        }
                        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (iLIZIZ == HistoryCardDataType.LONG_VIDEO.getValue() && (oldItem.LIZ() instanceof C831110WcE) && (newItem.LIZ() instanceof C831110WcE) && Intrinsics.areEqual(((C831110WcE) oldItem.LIZ()).LIZIZ(), ((C831110WcE) newItem.LIZ()).LIZIZ()) && Intrinsics.areEqual(((C831110WcE) oldItem.LIZ()).LIZJ(), ((C831110WcE) newItem.LIZ()).LIZJ())) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new LiveAnimatorManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<RecentlyUser>() { // from class: X.0XG5
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(RecentlyUser recentlyUser, RecentlyUser recentlyUser2) {
                RecentlyUser oldItem = recentlyUser;
                RecentlyUser newItem = recentlyUser2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getUid(), newItem.getUid());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(RecentlyUser recentlyUser, RecentlyUser recentlyUser2) {
                String uri;
                RecentlyUser oldItem = recentlyUser;
                RecentlyUser newItem = recentlyUser2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.getFromSideBarCache() == newItem.getFromSideBarCache() && Intrinsics.areEqual(oldItem.getNickname(), newItem.getNickname()) && oldItem.getHasRedDot() == newItem.getHasRedDot() && oldItem.roomId == newItem.roomId && oldItem.getAvatarThumb() != null) {
                    UrlModel avatarThumb = oldItem.getAvatarThumb();
                    String uri2 = null;
                    if (avatarThumb != null) {
                        uri = avatarThumb.getUri();
                    } else {
                        uri = null;
                    }
                    UrlModel avatarThumb2 = newItem.getAvatarThumb();
                    if (avatarThumb2 != null) {
                        uri2 = avatarThumb2.getUri();
                    }
                    if (Intrinsics.areEqual(uri, uri2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<C830830Wbm>() { // from class: X.0X7t
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C830830Wbm c830830Wbm, C830830Wbm c830830Wbm2) {
                C830830Wbm oldItem = c830830Wbm;
                C830830Wbm newItem = c830830Wbm2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.LIZIZ() == newItem.LIZIZ()) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(C830830Wbm c830830Wbm, C830830Wbm c830830Wbm2) {
                String aid;
                String aid2;
                C830830Wbm oldItem = c830830Wbm;
                C830830Wbm newItem = c830830Wbm2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                Aweme awemeLIZ = oldItem.LIZ();
                if (awemeLIZ != null) {
                    aid = awemeLIZ.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLIZ2 = newItem.LIZ();
                if (awemeLIZ2 != null) {
                    aid2 = awemeLIZ2.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid, aid2)) {
                    return null;
                }
                return Boolean.TRUE;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C830830Wbm c830830Wbm, C830830Wbm c830830Wbm2) {
                String aid;
                String aid2;
                Long lValueOf;
                PlayProgressStruct playProgressStruct;
                PlayProgressStruct playProgressStruct2;
                C830830Wbm oldItem = c830830Wbm;
                C830830Wbm newItem = c830830Wbm2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                Aweme awemeLIZ = oldItem.LIZ();
                Long lValueOf2 = null;
                if (awemeLIZ != null) {
                    aid = awemeLIZ.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLIZ2 = newItem.LIZ();
                if (awemeLIZ2 != null) {
                    aid2 = awemeLIZ2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    Aweme awemeLIZ3 = oldItem.LIZ();
                    if (awemeLIZ3 != null && (playProgressStruct2 = awemeLIZ3.playProgress) != null) {
                        lValueOf = Long.valueOf(playProgressStruct2.playProgress);
                    } else {
                        lValueOf = null;
                    }
                    Aweme awemeLIZ4 = newItem.LIZ();
                    if (awemeLIZ4 != null && (playProgressStruct = awemeLIZ4.playProgress) != null) {
                        lValueOf2 = Long.valueOf(playProgressStruct.playProgress);
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("repo_dynamic_data");
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("sidebar_entry_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DiffUtil.ItemCallback<InterfaceC844280WxT>() { // from class: X.0X7u
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(InterfaceC844280WxT oldItem, InterfaceC844280WxT newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Objects.equals(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(InterfaceC844280WxT oldItem, InterfaceC844280WxT newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem == newItem) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return EzHomePage.INSTANCE.getHomeSideBarAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("repo_profile_sidebar");
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("time_manager_bubble_show_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("visitor_entrance_user_display");
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new EyeProtectionManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("EyeProtectionRepo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new Region();
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        TiktokSkinHelper.goToDayMode();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        TiktokSkinHelper.goToNightMode();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new SpannableStringBuilder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("gold_like_guid_popover");
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Keva.getRepo("gold_like_send_bottom_dialog");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new SpringInterpolator(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0WzE
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new ClassroomHostAppLog();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xcp] */
    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C857000Xct(new InterfaceC856970Xcq() { // from class: X.0Xcp
            @Override // X.InterfaceC856970Xcq
            public final void LIZ(boolean z, NetStatusType netStatusType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("network connectivity changed, networkState is ");
                sb.append(netStatusType);
                LLog.LIZIZ("NetUtils", StringBuilderCache.release(sb), new Object[0]);
                synchronized (NetMgr.LIZLLL) {
                    Lazy lazy = NetMgr.LIZIZ;
                    KProperty[] kPropertyArr = NetMgr.LIZ;
                    Iterator it = ((Set) lazy.getValue()).iterator();
                    while (it.hasNext()) {
                        try {
                            ((InterfaceC856970Xcq) it.next()).LIZ(z, netStatusType);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.os.com.ne.NetMgr", "dis2", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                KProperty[] kPropertyArr2 = NetMgr.LIZ;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Uri uri = Uri.parse("");
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(this)");
        return uri;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "scene_preference_name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Intent intent = new Intent("android.settings.APPLICATION_SETTINGS");
        intent.addFlags(268435456);
        return intent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = ScenesDetector.LIZ;
        return Long.valueOf(ScenesDetector.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_monitor_image_by_scene_tag", false);
        } catch (Exception unused) {
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) ScreenUtils.LIZ, (CharSequence) "google", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) ScreenUtils.LIZ, (CharSequence) "oneplus", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) ScreenUtils.LIZ, (CharSequence) "samsung", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) ScreenUtils.LIZ, (CharSequence) "vivo", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) ScreenUtils.LIZ, (CharSequence) "xiaomi", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ViewConfiguration.getLongPressTimeout() + 50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_decode_live_async_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_challenge_input_bar_flip_exit_threshold", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_keyboard_show_in_dialog", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ComplianceBusinessServiceImpl.LIZ().openGuestMode("enter_from_privacy_dialog_refuse");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "timon_process_killer_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = OfflineKevaUtils.LIZ;
        return Keva.getRepo("offline_fist_use");
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = OfflineKevaUtils.LIZ;
        return Keva.getRepo("offline_mode_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, ServiceReason.a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Float.valueOf(C834890WiK.LIZJ(3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ABManager.getInstance().getStringValue(true, "danmaku_input_content_update", 31744, "发一条友好的弹幕吧");
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("danmaku_texture_view_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        return Integer.valueOf(DownloadInfoFactory.LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IDanmakuEventDelegate.LIZ.getClass();
        return ServiceManager.get().getServices(IDanmakuEventDelegate.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        DanmakuMonitor.LIZ.getClass();
        DanmakuMonitor.LIZLLL.getValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IDanmakuEventDelegate.LIZ.getClass();
        return ServiceManager.get().getServices(IDanmakuEventDelegate.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return ConfEndType.PAD;
        }
        return ConfEndType.Portrait;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = 80.0f;
            i++;
        } while (i < 8);
        return fArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C826900WPd.LIZIZ(12.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Collections.synchronizedMap(new WeakHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return DuxComponentServiceImpl.LIZ().getHostGeckoAccessKey();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new DialogMonitorOccasionManager.DialogMonitorOccasion(DialogMonitorOccasionManager.DialogMonitorOccasion.Type.OTHER, null, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(HomeSideBarServiceProxy.INSTANCE.pageWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHubbleSidebarService) ServiceManager.get().getService(IHubbleSidebarService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(SettingServiceImpl.LIZ().getThemeSwitchShowValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ScenePageContainerNew.LIZ.getClass();
        return ScenePageContainerNew.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ScenePageContainerNew.LIZ.getClass();
        return ScenePageContainerNew.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDD99"));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setColor(-1);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setColor(-1);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mate_application_separate_days", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("sidebar_notice_customer_entrance_setting", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = 80.0f;
            i++;
        } while (i < 8);
        return fArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C826900WPd.LIZIZ(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ABManager.getInstance().getStringValue(true, "pad_landing_tab_black_list", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Collections.synchronizedMap(new WeakHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161616"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("permission_dialog_open_load_cf_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_dot_memory_leak_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHtsAccountSwitchService) ServiceManager.get().getService(IHtsAccountSwitchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_asr_visualizer_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new float[]{0.0f, 1.0f};
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(NitaMemoryOptAB.INSTANCE.getForceAutoClear());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C844940WyX.LIZ(new C0LS6(null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("setting_search_cancel_opt_upgrade", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C844940WyX.LIZ(new C0LS6(null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(HomeSideBarServiceProxy.INSTANCE.pageWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C852290XOu.LIZIZ.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return C844940WyX.LIZ(new C0LS6(null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C826900WPd.LIZIZ(1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(HomeSideBarServiceProxy.INSTANCE.pageWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ABManager.getInstance().getStringValue(true, "hp_side_bar_help_desk_url", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(HomeSideBarServiceProxy.INSTANCE.pageWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iLIZJ = C852220XOn.LIZIZ.LIZJ();
        if (iLIZJ <= 0) {
            iLIZJ = 320;
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new OutlineOperationState(new LogRecommendCardsShowEvent(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return RandomKt.Random(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new OutlineOperationState(null, new RefreshServiceEntrance());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C826900WPd.LIZIZ(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHostAccount) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostAccount.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(C826900WPd.LIZIZ(20.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (IHostApp) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(IHostApp.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return NativeProviderFactory.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = FixSpecialEffectControllerSetting.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("fix_special_effect_controller_setting", String[].class, strArr);
        if (r0 == 0) {
            FixSpecialEffectControllerSetting.INSTANCE.getClass();
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
        QmiHandler.setName2(c0wnu, "CmdManager$uiHandler$2_invoke");
        return c0wnu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
        QmiHandler.setName2(c0wnu, "CmdManagerHelper$uiHandler$2_invoke");
        return c0wnu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float refreshRate;
        WindowManager windowManagerLIZ;
        Display defaultDisplay;
        Context context = C0WE2.LIZIZ;
        if (context != null && (windowManagerLIZ = C827740WSj.LIZ(context)) != null && (defaultDisplay = windowManagerLIZ.getDefaultDisplay()) != null) {
            refreshRate = defaultDisplay.getRefreshRate();
        } else {
            refreshRate = 60.0f;
        }
        return Float.valueOf(refreshRate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, false);
        QmiHandler.setName2(c0wnu, "ScreenUtils$Companion$uiHandler$2_invoke");
        return c0wnu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        FWindow.LJI.getClass();
        Class clsLIZJ = FWindow.LIZJ();
        if (clsLIZJ != null) {
            Field declaredField = clsLIZJ.getDeclaredField("mParams");
            declaredField.setAccessible(true);
            return declaredField;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        FWindow.LJI.getClass();
        Class clsLIZJ = FWindow.LIZJ();
        if (clsLIZJ != null) {
            Field declaredField = clsLIZJ.getDeclaredField("mRoots");
            declaredField.setAccessible(true);
            return declaredField;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        FWindow.LJI.getClass();
        Class clsLIZJ = FWindow.LIZJ();
        if (clsLIZJ != null) {
            Field declaredField = clsLIZJ.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            return declaredField;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.v.FWindow$windowManagerClass$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$118(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        FWindow.LJI.getClass();
        Class clsLIZJ = FWindow.LIZJ();
        if (clsLIZJ == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZJ.getMethod("getInstance", new Class[0]), null, new Object[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "app_window_hook_sync_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        FileCacheService fileCacheService = FileCacheService.LJI;
        Lazy lazy = CleanStrategies.LIZIZ;
        KProperty[] kPropertyArr = CleanStrategies.LIZ;
        InterfaceC857810XeC interfaceC857810XeCLIZ = FileCacheService.LIZ(fileCacheService, "director", (AbstractC372720Ecd) lazy.getValue());
        FileExtensionKt.LIZ(interfaceC857810XeCLIZ.toFile());
        return interfaceC857810XeCLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = ThreadUtil.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) ThreadUtil.LIZIZ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtil$piaBackHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = ThreadUtil.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) ThreadUtil.LIZ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtil$piaHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        TokenCert tokenCert = LikeEggHelper.LIZ;
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(LikeEggHelper.LJ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        Field filed = URLConnection.class.getDeclaredField("url");
        Intrinsics.checkExpressionValueIsNotNull(filed, "filed");
        filed.setAccessible(true);
        return filed;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITimonWebViewHookService.class, false);
        if (serviceFromMap != null) {
            return (ITimonWebViewHookService) serviceFromMap;
        }
        return TimonWebViewHookServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITimonWebViewHookService.class, false);
        if (serviceFromMap != null) {
            return (ITimonWebViewHookService) serviceFromMap;
        }
        return TimonWebViewHookServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITimonWebViewHookService.class, false);
        if (serviceFromMap != null) {
            return (ITimonWebViewHookService) serviceFromMap;
        }
        return TimonWebViewHookServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        TokenCert tokenCert = LikeEggHelper.LIZ;
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(LikeEggHelper.LIZIZ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = ScenesDetector.LIZ;
        InterfaceC833580WgD interfaceC833580WgD = ScenesDetector.LJI;
        if (interfaceC833580WgD != null) {
            interfaceC833580WgD.LIZ(AFLambdaS378S0000000_20.get$arr$(62));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = ScenesDetector.LIZ;
        long jElapsedRealtime = 0;
        if (!ScenesDetector.LJII() && C833570WgC.LIZIZ >= 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - C833570WgC.LIZIZ;
        }
        return Long.valueOf(jElapsedRealtime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str = ScreenUtils.LIZ;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "huawei", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "honor", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str = ScreenUtils.LIZ;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "oppo", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "realme", false, 2, (Object) null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "inflate_leak_revert", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "Common_LiveThreadPool";
        builderNewBuilder.nThread(5);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AdaptationScreenUtils_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"oppo", "oneplus", "realme", "xiaomi", "vivo", "honor"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lazy_adapter_visible_hint_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_half_screen_err_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C855570Xaa c855570Xaa = C2BottomTabEntranceExp.LIZ;
        C855570Xaa c855570Xaa2 = (C855570Xaa) aBManager.getValueSafely(false, "c2_homepage_button_config", 31744, C855570Xaa.class, c855570Xaa);
        if (c855570Xaa2 != null) {
            return c855570Xaa2;
        }
        return c855570Xaa;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float fLIZ;
        IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
        if (iHomepageServiceLJII != null && iHomepageServiceLJII.LJJIJIIJI()) {
            fLIZ = 1.0f;
        } else {
            fLIZ = C855540XaX.LIZIZ.LIZ();
        }
        return Float.valueOf(fLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_hide_button_and_change_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C855830Xb0 c855830Xb0 = C2HomePageLongPressExp.LIZIZ;
        C855830Xb0 c855830Xb02 = (C855830Xb0) aBManager.getValueSafely(true, "homepage_long_press_setting", 31744, C855830Xb0.class, c855830Xb0);
        if (c855830Xb02 != null) {
            return c855830Xb02;
        }
        return c855830Xb0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_setting_default_off", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C2RecBackBtnExp c2RecBackBtnExp = C2RecBackBtnAnimExp.LIZ;
        C2RecBackBtnExp c2RecBackBtnExp2 = (C2RecBackBtnExp) aBManager.getValueSafely(true, "c2_rec_back_btn_opt", 31744, C2RecBackBtnExp.class, c2RecBackBtnExp);
        if (c2RecBackBtnExp2 != null) {
            return c2RecBackBtnExp2;
        }
        return c2RecBackBtnExp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C855720Xap c855720Xap = C2SwitchDirectlySnackBarBubbleExp.LIZ;
        C855720Xap c855720Xap2 = (C855720Xap) aBManager.getValueSafely(true, "snackbar_setting_success_bubble_config", 31744, C855720Xap.class, c855720Xap);
        if (c855720Xap2 != null) {
            return c855720Xap2;
        }
        return c855720Xap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "comment_check_emoji_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(((Boolean) CommentKeyboardFragmentShowInDialogFixSettings.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "new_longpress_ad_experience", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        List list = (List) ABManager.getInstance().getValueSafely(true, "commerce_alert_intercept_strategy", 31744, List.class, CommerceAlertInterceptStrategy.LIZ);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ad_rank_panel_de_duplication", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SharedPreferences sharedPreferences = PrivacyDialogManageUtil.LIZ;
        synchronized (PrivacyDialogManageUtil.class) {
            PrivacyDialogManageUtil.LIZ.edit().putBoolean("shouldShowPrivacyPolicyDialog", false).commit();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SharedPreferences sharedPreferences = PrivacyDialogManageUtil.LIZ;
        synchronized (PrivacyDialogManageUtil.class) {
            PrivacyDialogManageUtil.LIZ.edit().putBoolean("shouldShowPrivacyPolicyDialog", false).commit();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sicily_download_go_market_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        TransmitHandler transmitHandler = new TransmitHandler(ReplayIO.f.getLooper());
        QmiHandler.setName2(transmitHandler, "ReplayIO$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bottom_tab_color_change_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_notice_card_module_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C854360XWt c854360XWt = HomeBottomTabLongPressExp.LIZ;
        C854360XWt c854360XWt2 = (C854360XWt) aBManager.getValueSafely(true, "bottom_tab_long_press_config", 31744, C854360XWt.class, c854360XWt);
        if (c854360XWt2 == null) {
            C854360XWt c854360XWt3 = HomeBottomTabLongPressExp.LIZ;
            return c854360XWt;
        }
        return c854360XWt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HomeSideBarEntranceBadgeBlackListExp.LIZ;
        return (List) aBManager.getValueSafely(true, "home_sidebar_entrance_badge_black_list", 31744, List.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_side_bar_ui_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_sidebar_dispatch_lifecycle_limit_show_page", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        long jLIZJ = MarqueeDrawWasteOptV1.LIZJ();
        Lazy lazy = MarqueeDrawWasteOptV1.LIZ;
        if (jLIZJ <= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        long jLIZJ = MarqueeDrawWasteOptV1.LIZJ();
        Lazy lazy = MarqueeDrawWasteOptV1.LIZ;
        if (jLIZJ > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "draw_waste_opt_v1", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_animation_resume_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        if ((((Number) ObjMemoryOptAB.LIZ.getValue()).intValue() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        if ((((Number) ObjMemoryOptAB.LIZ.getValue()).intValue() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if ((((Number) ObjMemoryOptAB.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_dark_bg_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_general_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_music_tab_large_font_mode_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_tab_space_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (C0XJA) ABManager.getInstance().getValueSafely(true, "setting_page_badge_frequency_config", 31744, C0XJA.class, SettingRedDotFrequencyControlExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_show_search_entrance_v3", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_privacy_transfer_to_setting_page_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_sidebar_component_state_error_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_sidebar_data_pre_fetch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vp_in_layout_measure", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = ReplayVideoPlayNumExp.LIZ;
        return new C662820PsT(((Number) ReplayVideoPlayNumExp.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(241), get$arr$(242));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DanGlobalPlayerListener.class.getName());
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DanmakuMonitor.class.getName());
        return new FetchDanmakuConfigRunnable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C3B7A9"));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(248), get$arr$(249));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_alog_level", 31744, UserPublishActiveness.INVALID_VALUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Keva keva = C829100WXp.LIZ;
        Keva keva2 = C829100WXp.LIZ;
        Intrinsics.checkNotNullExpressionValue(keva2, "<get-commonKeva>(...)");
        Lazy lazy = DanmakuActionBubbleDiggGuideCountAB.LIZ;
        return new C830460WbB(((Number) DanmakuActionBubbleDiggGuideCountAB.LIZ.getValue()).longValue(), keva2, "danmaku_bubble_digg_guide_count");
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_popover_digg_guide_times", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_popover_auto_dismiss_duration", 31744, 2500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_light_style_popover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_multi_line_popover", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_bubble_support_panel", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig == null || (jSONArrayOptJSONArray = largeScreenConfig.optJSONArray("isResizableTureWhiteMpIds")) == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_layout_margin_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_conf_max_buffer_size", 31744, 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_conf_max_buffer_time", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_driver_thread_priority_ab", 31744, -4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_empty_scene_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_hot_spot_adjust", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_error_monitor_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_font_adjust", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_frame_data_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ((BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class)).getBdpPadConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_line_count_research", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_mask_v2_async_compute", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_mask_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_new_structure_seamless_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = DanmakuRemoteGuideAB.LIZ;
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "aweme_danmaku_guide", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_search", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "close_single_video_danmaku", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_surface_view_skip_first_n_video", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_surface_skity_enlarge_atlas_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = true;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("listenerConfigChange", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_surface_skity_text_line_raster_cache", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        DanmakuSmartSwitchIntroductionAB.Config config = DanmakuSmartSwitchIntroductionAB.LIZ;
        DanmakuSmartSwitchIntroductionAB.Config config2 = (DanmakuSmartSwitchIntroductionAB.Config) aBManager.getValueSafely(true, "danmaku_smart_switch_introduction", 31744, DanmakuSmartSwitchIntroductionAB.Config.class, config);
        if (config2 == null) {
            DanmakuSmartSwitchIntroductionAB.Config config3 = DanmakuSmartSwitchIntroductionAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_smart_interact", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_surface_skity", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_surface_view_android11_anr_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = DanmakuSurfaceViewEventTypes.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "danmaku_surface_view_enter_from_set", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = DanmakuSurfaceViewEventTypes.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_surface_view_fix_crash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "danmaku_surface_view_fix_transparent_line", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_surface_view_overlap", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "android_danmaku_text_stroke_width", 31744, 0.8d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig == null || (jSONArrayOptJSONArray = largeScreenConfig.optJSONArray("pad_opti_block_devices")) == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_timer_manager_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_timer_use_new_object", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_typeset_type_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_ultra_surface_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_ultra_typeset_batch_interval", 31744, 16L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_ultra_upper_interval", 31744, 32L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_ultra_visibility_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_show_feed_toggle_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig == null || (jSONArrayOptJSONArray = largeScreenConfig.optJSONArray("pad_opti_block_mpids")) == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = DanmakuOptionItemSettings.LIZ;
        C848480XAd c848480XAd = (C848480XAd) settingsManager.getValueSafely("long_press_panel_index", C848480XAd.class, null);
        if (c848480XAd == null) {
            return new C848480XAd();
        }
        return c848480XAd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(305), get$arr$(306));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        boolean zOptBoolean = true;
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("pad_opti_block_mpids_default", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(311), get$arr$(312));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean zOptBoolean;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("pad_opti_fold_enable");
        } else {
            zOptBoolean = true;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint(DebugInfoRenderItem.LIZJ.getValue());
        paint.setColor(-16776961);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint(DebugInfoRenderItem.LJI.getValue());
        paint.setColor(-16711936);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint(DebugInfoRenderItem.LIZJ.getValue());
        paint.setColor(-256);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        double dOptDouble = 0.6d;
        if (largeScreenConfig != null) {
            dOptDouble = largeScreenConfig.optDouble("pad_opti_largescreen_width_height_rate", 0.6d);
        }
        return Double.valueOf(dOptDouble);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iOptInt;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig != null) {
            iOptInt = largeScreenConfig.optInt("pad_opti_largescreen_width_min");
        } else {
            iOptInt = 0;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean zOptBoolean;
        JSONObject largeScreenConfig = BdpLargeScreenConfigBase.INSTANCE.getLargeScreenConfig();
        if (largeScreenConfig != null) {
            zOptBoolean = largeScreenConfig.optBoolean("pad_opti_orientaion_enable");
        } else {
            zOptBoolean = true;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        DppPauseModeConfig dppPauseModeConfig = DppPauseBottomWordExp.LIZ;
        DppPauseModeConfig dppPauseModeConfig2 = (DppPauseModeConfig) aBManager.getValueSafely(true, "dpp_pause_mode_config", 31744, DppPauseModeConfig.class, dppPauseModeConfig);
        if (dppPauseModeConfig2 != null) {
            return dppPauseModeConfig2;
        }
        return dppPauseModeConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$371(kotlin.jvm.internal.AFLambdaS318S0000000_20 r1) {
        /*
            X.0XdT r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig.LIZJ()
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L1c
            boolean r0 = com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAB.LIZ()
            if (r0 != 0) goto L1c
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1c:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS318S0000000_20.invoke$371(kotlin.jvm.internal.AFLambdaS318S0000000_20):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$372(kotlin.jvm.internal.AFLambdaS318S0000000_20 r1) {
        /*
            X.0XdT r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig.LIZJ()
            java.lang.Integer r0 = r0.LJI()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS318S0000000_20.invoke$372(kotlin.jvm.internal.AFLambdaS318S0000000_20):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pause_recommend_setting_entry_default_value", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = DetailPagePauseEnablePageAB.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "dpp_pause_enable_pages", 31744, strArr);
        if (strArr2 != null && strArr2.length != 0) {
            return strArr2;
        }
        String[] strArr3 = DetailPagePauseEnablePageAB.LIZ;
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "feed_music_anchor_marquee", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_long_press_video_quality_low_sort", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.argb(87, 255, 255, 255));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "desc_double_click_interval", 31744, 300L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pause_modal_show_tips_count", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "click_desc_2_mask_entire_display", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "click_desc_2_mask_words_threshold", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "record_feed_doctor_layout", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C854040XVn c854040XVn = TestFeedBackSettings.LIZ;
        C854040XVn c854040XVn2 = (C854040XVn) settingsManager.getValueSafely("homepage_test_feedback_setting_url", C854040XVn.class, c854040XVn);
        if (c854040XVn2 != null) {
            return c854040XVn2;
        }
        return c854040XVn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (((C841570Wt6) SubtitleAndTranslationExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C841570Wt6 c841570Wt6 = SubtitleAndTranslationExp.LIZ;
        C841570Wt6 c841570Wt62 = (C841570Wt6) aBManager.getValueSafely(true, "subtitle_and_translation_exp", 31744, C841570Wt6.class, c841570Wt6);
        if (c841570Wt62 == null) {
            C841570Wt6 c841570Wt63 = SubtitleAndTranslationExp.LIZ;
            return c841570Wt6;
        }
        return c841570Wt62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Gson gson;
        IBaseHostNetwork iBaseHostNetwork = (IBaseHostNetwork) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostNetwork.class));
        if (iBaseHostNetwork == null || (gson = iBaseHostNetwork.gson()) == null) {
            return new Gson();
        }
        return gson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        try {
            FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(FeedSmartVolumeManagerV2.LJFF(), 3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.FeedSmartVolumeManagerV2$maxVolume$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = -1;
        }
        return Integer.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "chapter_marquee_view_mem_leak_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Boolean boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follow_list_category_layout_opt", 31744, false));
        boolValueOf.booleanValue();
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follow_list_multi_unfollow_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follow_list_enable_scroll_bar_and_red_dot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPageVibratorService.class, false);
        if (serviceFromMap != null) {
            return (ITaskPageVibratorService) serviceFromMap;
        }
        return TaskPageVibratorServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPageVibratorService.class, false);
        if (serviceFromMap != null) {
            return (ITaskPageVibratorService) serviceFromMap;
        }
        return TaskPageVibratorServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "anti_burn_optimize_device_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (C837750Wmw) ABManager.getInstance().getValueSafely(true, "anti_burn_remove_manufacturer_strategy", 31744, C837750Wmw.class, AntiBurnRemoveManufacturerExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0XX1 c0xx1 = HomePageControllerSetting.LIZIZ;
        C0XX1 c0xx12 = (C0XX1) settingsManager.getValueSafely("homepage_remote_config", C0XX1.class, c0xx1);
        if (c0xx12 == null) {
            HomePageControllerSetting.LIZ.getClass();
            return c0xx1;
        }
        return c0xx12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "global_alert_trace_tracker_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "global_alert_trace_mob_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        Set<String> set = PopViewDialogMonitorFakeMobList.LIZ;
        Set set2 = (Set) aBManager.getValueSafely(true, "popview_dialog_monitor_opt_fake_mob_list", 31744, Set.class, set);
        if (set2 != null) {
            return set2;
        }
        return set;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_dialog_monitor_opt_fake_mob", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_dialog_monitor_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_use_pizza_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        ArrayList<String> arrayList = DialogMonitorContentIdConfig.LIZ;
        List list = (List) aBManager.getValueSafely(true, "dialog_monitor_content_id_config", 31744, ArrayList.class, arrayList);
        if (list != null) {
            return list;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "dialog_monitor_data_expiration_time_config", 31744, 600L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "global_alert_tracker_last_action_duration", 31744, 60L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "dialog_monitor_show_delay_config", 31744, 50L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_error_monitor_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "popview_error_monitor_gap_time_exp", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            return DialogMobKevaHelper.LIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        DialogMonitorHelper.INSTANCE.getClass();
        return Long.valueOf(((Number) DialogMonitorDataExpirationTimeConfig.LIZ.getValue()).longValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledWindowTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C854480XXf c854480XXf = BottomTabHomeTabRefreshOptExp.LIZ;
        C854480XXf c854480XXf2 = (C854480XXf) aBManager.getValueSafely(true, "tab_bar_refresh_gesture_control", 31744, C854480XXf.class, c854480XXf);
        if (c854480XXf2 == null) {
            C854480XXf c854480XXf3 = BottomTabHomeTabRefreshOptExp.LIZ;
            return c854480XXf;
        }
        return c854480XXf2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C854500XXh c854500XXh = HomePageControllerExpr.LIZ;
        C854500XXh c854500XXh2 = (C854500XXh) aBManager.getValueSafely(true, "homepage_remote_ab_config", 31744, C854500XXh.class, c854500XXh);
        if (c854500XXh2 == null) {
            C854500XXh c854500XXh3 = HomePageControllerExpr.LIZ;
            return c854500XXh;
        }
        return c854500XXh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_sidebar_combine_request_retry_times", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dialog_enable_pizza_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notify_show_bubble_on_tab_uncover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tab_show_percent_disable_cache_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C891703Ts c891703Ts = LimitVisibleTabShowBadgeSetting.LIZ;
        C891703Ts c891703Ts2 = (C891703Ts) settingsManager.getValueSafely("limit_visible_tab_show_badge_config", C891703Ts.class, c891703Ts);
        if (c891703Ts2 == null) {
            C891703Ts c891703Ts3 = LimitVisibleTabShowBadgeSetting.LIZ;
            return c891703Ts;
        }
        return c891703Ts2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iLIZJ = C852220XOn.LIZIZ.LIZJ();
        if (iLIZJ <= 0) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarAbilityComponent", "get PadSideBar width error");
            iLIZJ = 320;
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (HotSearchCommentListAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(HotSearchCommentListAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (HotSearchViewPointAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(HotSearchViewPointAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        C0XN5 c0xn5 = (C0XN5) ABManager.getInstance().getValueSafely(true, "im_message_tab_dotview_opt", 31744, C0XN5.class, ImRedPointSizeOpt.LIZ);
        if (c0xn5 == null) {
            return new C0XN5();
        }
        return c0xn5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_bitmap_get_pixel_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "jx_watch_later_icon_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            Field declaredField = PopupWindow.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.v.PopupWindowLeakHelper$popupWindowContext$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_web_user_agent_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
        return (ScheduledExecutorService) executorServiceCreateExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "LegoExecutor_executorWork";
        builderNewBuilder.nThread(LegoExecutor.INSTANCE.getCpuThreadCount$lego_release());
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = ViewPager2.class.getDeclaredField("mPagerSnapHelper");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.uti.ListenAwemeViewPagerSnapHelper$Companion$mPagerSnapHelperField$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bdp_recently_use_miniapp_change_animation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        RecentlyUseGamesPreloadExp.a aVar = RecentlyUseGamesPreloadExp.LIZ;
        RecentlyUseGamesPreloadExp.a aVar2 = (RecentlyUseGamesPreloadExp.a) aBManager.getValueSafely(true, "recently_use_apps_preload_minigame", 31744, RecentlyUseGamesPreloadExp.a.class, aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        return aVar;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_mix_segment", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "long_video_episode_panel_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return CollectionsKt__CollectionsKt.mutableListOf(new C0WXV() { // from class: X.0WXX
            @Override // X.C0WXV
            public final void LIZ(AnnieBottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.C0WXV
            public final boolean LIZJ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("radius"));
            }

            @Override // X.C0WXV
            public final void LIZIZ(Uri uri, AnnieBottomSheetDialog dialog) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                String queryParameter = uri.getQueryParameter("radius");
                if (queryParameter != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("radius_use_dp"), ProfileManager.VERSION);
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) dialog.findViewById(R.id.iur);
                if (fFloatValue > 0.0f) {
                    if (zAreEqual) {
                        if (roundedFrameLayout != null) {
                            roundedFrameLayout.setTopCornerRadiusDp(fFloatValue);
                        }
                    } else {
                        if (roundedFrameLayout == null) {
                            return;
                        }
                        roundedFrameLayout.setTopCornerRadius(fFloatValue);
                    }
                }
            }
        }, new C0WXV() { // from class: X.0WXW
            @Override // X.C0WXV
            public final boolean LIZJ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return true;
            }

            @Override // X.C0WXV
            public final void LIZ(AnnieBottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.C0WXV
            public final void LIZIZ(Uri uri, AnnieBottomSheetDialog dialog) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                String queryParameter = uri.getQueryParameter("container_bg_color");
                if (queryParameter == null) {
                    queryParameter = "#00000000";
                }
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(queryParameter);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ann.queryresolver.BackgroundColorQueryResolver", "res5", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
                }
                View viewFindViewById = dialog.findViewById(R.id.ehu);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            }
        }, new NavBarColorQueryResolver());
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "ml_banner_scroll_fix", 31744, 45.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (LongVideoPlusApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LongVideoPlusApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
        return (ScheduledExecutorService) executorServiceCreateExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
        QmiHandler.setName2(c0wnu, "OscarInitLauncher$uiHandler$2_invoke");
        return c0wnu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_slide_bar_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        TriggerIdentifyValue[] triggerIdentifyValueArrValues = TriggerIdentifyValue.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TriggerIdentifyValue triggerIdentifyValue : triggerIdentifyValueArrValues) {
            linkedHashSet.add(triggerIdentifyValue.getValue());
        }
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (InteractivePlayableApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ad.zijieapi.com").build().create(InteractivePlayableApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (PlayableOpenTestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://rubeex.oceanengine.com").build().create(PlayableOpenTestApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("slide_setting_more_func", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slide_setting_more_func_cinema", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("multi_account", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("addFriend", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("slideSetting", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slide_setting_more_func", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slide_setting_more_func_outer_test", null)))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "easy_switch_account", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disable_profile_shake_button", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_edit_gold_adapter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_video_play_num", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_aigc_voice_input_modify_enabled", 31744, false);
        Lazy lazy = SearchAIVoiceHotZoneIncreaseExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C853250XSm c853250XSm = SearchAiSideBarConfig.LIZ;
        C853250XSm c853250XSm2 = (C853250XSm) aBManager.getValueSafely(true, "search_ai_side_bar_config", 31744, C853250XSm.class, c853250XSm);
        if (c853250XSm2 != null) {
            return c853250XSm2;
        }
        return c853250XSm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return (ClassroomApi.RealApi) ((InterfaceC859530Xgy) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC859530Xgy.class))).create(ClassroomApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823")};
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        if (((Boolean) PopViewUsePizzaExp.LIZ.getValue()).booleanValue()) {
            return C856320Xbn.LIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(NitaMemoryOptAB.INSTANCE.getKeva().getLong(NitaMemoryOptAB.KEY_DELAY_TIME, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(NitaMemoryOptAB.INSTANCE.getKeva().getBoolean(NitaMemoryOptAB.KEY_FORCE_AUTO_CLEAR, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(NitaMemoryOptAB.INSTANCE.getKeva().getBoolean(NitaMemoryOptAB.KEY_FORCE_DISABLE_CACHE, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "theme_dialog_under_dark_mode_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IThemeSwitchShowInitConfigService iThemeSwitchShowInitConfigServiceLIZ;
        Integer experimentValue;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IThemeSwitchShowInitConfigService.class, false);
        if (serviceFromMap != null) {
            iThemeSwitchShowInitConfigServiceLIZ = (IThemeSwitchShowInitConfigService) serviceFromMap;
        } else {
            iThemeSwitchShowInitConfigServiceLIZ = ThemeSwitchShowInitConfigService.LIZ();
        }
        if (iThemeSwitchShowInitConfigServiceLIZ != null) {
            experimentValue = iThemeSwitchShowInitConfigServiceLIZ.getExperimentValue();
        } else {
            experimentValue = null;
        }
        ThemeSwitchShow.experimentValue = experimentValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IThemeSwitchShowInitConfigService iThemeSwitchShowInitConfigServiceLIZ;
        Function0<Integer> experimentValueFunc;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IThemeSwitchShowInitConfigService.class, false);
        if (serviceFromMap != null) {
            iThemeSwitchShowInitConfigServiceLIZ = (IThemeSwitchShowInitConfigService) serviceFromMap;
        } else {
            iThemeSwitchShowInitConfigServiceLIZ = ThemeSwitchShowInitConfigService.LIZ();
        }
        if (iThemeSwitchShowInitConfigServiceLIZ != null) {
            experimentValueFunc = iThemeSwitchShowInitConfigServiceLIZ.getExperimentValueFunc();
        } else {
            experimentValueFunc = null;
        }
        ThemeSwitchShow.getExperimentValueFunc = experimentValueFunc;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("custom_ellipsis_text_view_settings", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "publish_cover_tools_text_change", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_fix_cover_2_column_preview", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creation_publish_support_preview_v2_opt_cover_size", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iLIZJ = C852220XOn.LIZIZ.LIZJ();
        if (iLIZJ <= 0) {
            ALog.d("AbsHomeSideBarFragment", "get PadSideBar width error");
            iLIZJ = 320;
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(2);
        builderNewBuilder.LIZIZ = "sidebar_executor";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "homepage_leftsidebar_caption_bubble_stay_time", 31744, 5L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iLIZJ = C852220XOn.LIZIZ.LIZJ();
        if (iLIZJ <= 0) {
            ALog.d("HomeSideBarLogicManager", "get PadSideBar width error");
            iLIZJ = 320;
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
        if (barResponse != null) {
            return barResponse.LJIILL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_notice_onside_count_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf((int) (((Number) HistoryNewStyleUtils.LIZ.getValue()).intValue() * 1.25d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SideBarWalletApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(SideBarWalletApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SideBarWalletApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        SideBarWalletApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://webcast.amemv.com").create(SideBarWalletApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SideBarWalletApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weather_sidebar_cached", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weather_sidebar_prefetch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weather_sidebar_hotspot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_sidebar_help_desk_support_dynamic_schema", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int i = 30;
        int intValue = ABManager.getInstance().getIntValue(true, "home_sidebar_caption_consume_time", 31744, 30);
        if (intValue > 0) {
            i = intValue;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int i = 0;
        int intValue = ABManager.getInstance().getIntValue(true, "home_sidebar_caption_consume_exit_type", 31744, 0);
        if (intValue <= 2 && intValue >= 0) {
            i = intValue;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_sidebar_sync_frame_state_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_sidebar_not_check_version_from_render", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "homepage_notification_sidebar_slide_area_android", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_side_bar_after_anim_bubble", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "side_bar_after_anim_bubble_time_interval", 31744, 180));
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "side_bar_banner_lynx_container_auto_play_internal", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "side_bar_banner_lynx_container_restart_auto_play_internal", 31744, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "homepage_sidebar_bubble_duration", 31744, 5) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("sidebar_combine_request_interval", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sidebar_component_registry_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        if (((Number) SideBarLynxDelayV1AB.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sidebar_lynx_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sidebar_preload_threshold", 31744, 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        ABManager aBManager = ABManager.getInstance();
        C0XON c0xon = SideBarRectangleAnimSizeExp.LIZ;
        C0XON c0xon2 = (C0XON) aBManager.getValueSafely(true, "side_bar_entry_anim_image_size", 31744, C0XON.class, c0xon);
        if (c0xon2 != null) {
            return c0xon2;
        }
        return c0xon;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "side_bar_entry_square_anim_size", 31744, 54));
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        WalletSubApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(WalletSubApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (WalletSubApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        WalletSubApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://webcast26-normal-c.amemv.com").create(WalletSubApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (WalletSubApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        HandlerThread handlerThread = new HandlerThread("CommonDredgeHandler");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        HandlerThread handlerThread = new HandlerThread("InstrumentationLogger");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPageVibratorService.class, false);
        if (serviceFromMap != null) {
            return (ITaskPageVibratorService) serviceFromMap;
        }
        return TaskPageVibratorServiceDowngradeImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        StyleCentre styleCentre = StyleCentre.LIZ;
        styleCentre.getClass();
        C1FCZ c1fcz = (C1FCZ) StyleCentre.LJ.getValue(styleCentre, StyleCentre.LIZIZ[2]);
        if (c1fcz != null) {
            return c1fcz.LIZLLL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        StyleCentre styleCentre = StyleCentre.LIZ;
        styleCentre.getClass();
        C1FCZ c1fcz = (C1FCZ) StyleCentre.LJ.getValue(styleCentre, StyleCentre.LIZIZ[2]);
        if (c1fcz != null) {
            return c1fcz.LJ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Boolean.valueOf(((BdpWindowAdapterABService) BdpManager.getInst().getService(BdpWindowAdapterABService.class)).enableToolbarTopLevelAB());
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
        if (iBaseHostStorage != null) {
            Lazy lazy = AuthRepository.LIZ;
            return iBaseHostStorage.getString("classroom_upload_auth", "auth_data_video", "");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return C0XDA.LIZ((Application) applicationContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginTriggerMonitor.class, false);
        if (serviceFromMap != null) {
            return (IPluginTriggerMonitor) serviceFromMap;
        }
        return PluginTriggerMonitor.LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean zLJIIZILJ;
        InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
        if (interfaceC835740WjhLJJJJIZL != null) {
            zLJIIZILJ = interfaceC835740WjhLJJJJIZL.LJIIZILJ();
        } else {
            zLJIIZILJ = false;
        }
        return Boolean.valueOf(zLJIIZILJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        FloatPanel.LIZLLL.getClass();
        View view = LayoutInflater.from(C0WE2.LIZIZ).inflate(R.layout.__res_0x7f0d2779, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        PanelView panelView = new PanelView(context);
        panelView.setTag("ignore_window");
        panelView.addView(view, -2, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0WDv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC823960WDv.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC823960WDv viewOnClickListenerC823960WDv, View view2) {
                String simpleName;
                C823970WDw c823970WDw;
                viewOnClickListenerC823960WDv.getClass();
                AppWindows.LJI.getClass();
                AppLifeCircleMgr.g.getClass();
                Activity topActivity = AppLifeCircleMgr.getTopActivity();
                if (topActivity != null && (c823970WDw = (C823970WDw) ((LinkedHashMap) AppLifeCircleMgr.e).get(topActivity)) != null && c823970WDw.LIZIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CaseInfoPanelDialog(topActivity));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC823960WDv.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.os.com.v.pa.FloatPanel$createView$1", "com_bytedance_oscar_common_view_panel_FloatPanel$createView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        FloatPanel.LIZJ.observeForever(new AObserverS250S0100000_20(view, 5));
        return panelView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float refreshRate;
        WindowManager windowManager;
        Context context = C0WT1.LIZIZ;
        Display defaultDisplay = null;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("window");
                if (!(systemService instanceof WindowManager)) {
                    systemService = null;
                }
                windowManager = (WindowManager) systemService;
            } catch (RuntimeException unused) {
                windowManager = null;
            }
            if (windowManager != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            }
        }
        if (defaultDisplay != null) {
            refreshRate = defaultDisplay.getRefreshRate();
        } else {
            refreshRate = 60.0f;
        }
        return Float.valueOf(refreshRate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objCreateFailure;
        try {
            objCreateFailure = (BridgeService) com.bytedance.news.common.service.manager.ServiceManager.getService(BridgeService.class);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.br.Logger$bridgeService$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (BridgeService) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JsonElement jsonElement;
        Gson gsonLIZ = TMInjection.LIZ();
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("data_collect_config");
        if (jsonObjectLIZ != null) {
            jsonElement = jsonObjectLIZ.get("mark");
        } else {
            jsonElement = null;
        }
        List list = (List) GsonProtectorUtils.fromJson(gsonLIZ, jsonElement, List.class);
        if (list != null) {
            boolean z = TMEnv.LIZ;
            TMEnv.LJJI = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
            TMDataCollector.INSTANCE.reportAppLog("timon_dye_mark", new JSONObject(), false, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iRoundToInt;
        Float foldDistance = ((C2RecBackBtnExp) C2RecBackBtnAnimExp.LIZIZ.getValue()).getFoldDistance();
        if (foldDistance == null || (iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, foldDistance.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) <= 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        MixedMallPreloadUtil.LIZ.getClass();
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        Lazy lazy = MixedMallPreloadUtil.LIZJ;
        builderNewBuilder.nThread(((C0NAA) lazy.getValue()).LJ());
        builderNewBuilder.LJII = ((C0NAA) lazy.getValue()).LJFF();
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        return executorServiceCreateExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Iterator<Map.Entry<InterfaceC833600WgF, String>> it = PrivacyDialogManager.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().LJII();
        }
        ALog.i("PrivacyDialogNewManager", "doOpenGuestMode");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        PrivacyDialogManager.LIZIZ();
        Object systemService = ApplicationHolder.getApplication().getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.AppTask> it = ((ActivityManager) systemService).getAppTasks().iterator();
        while (it.hasNext()) {
            it.next().finishAndRemoveTask();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) appContextManager.getChannel(), (CharSequence) "gray_", false, 2, (Object) null) || StringsKt__StringsJVMKt.endsWith$default(appContextManager.getChannel(), "_outer_test", false, 2, null)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ServiceManager.get();
        Set<IDanmakuQModelCovert> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert, "getServices(...)");
        for (IDanmakuQModelCovert iDanmakuQModelCovert : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert) {
            Class clsH5 = iDanmakuQModelCovert.h5();
            Intrinsics.checkNotNull(iDanmakuQModelCovert, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert<in com.ss.android.ugc.aweme.kiwi.model.QModel>");
            linkedHashMap.put(clsH5, iDanmakuQModelCovert);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ServiceManager.get();
        Set<IDanmakuQModelCovert> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert, "getServices(...)");
        for (IDanmakuQModelCovert iDanmakuQModelCovert : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuQModelCovert) {
            Class clsH5 = iDanmakuQModelCovert.h5();
            Intrinsics.checkNotNull(iDanmakuQModelCovert, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert<in com.ss.android.ugc.aweme.kiwi.model.QModel>");
            linkedHashMap.put(clsH5, iDanmakuQModelCovert);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new SimpleListAdapter(MapsKt__MapsKt.mapOf(new Pair(C0X8S.class, new C854980XZd(true)), new Pair(C0X8Q.class, new C855000XZf(true)), new Pair(C05C4.class, new C05K5(true))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setStyle(Style.Stroke);
        paint.setTextSize(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setColor(-16776961);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setTextSize(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setStyle(Style.StrokeAndFill);
        paint.setColor(-16711936);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setStyle(Style.Stroke);
        paint.setColor(-65536);
        paint.setTextSize(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        com.bytedance.skity.graphics.Paint paint = new com.bytedance.skity.graphics.Paint();
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setTextSize(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setColor(-256);
        paint.setStyle(Style.StrokeAndFill);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Integer numLJI;
        boolean z;
        Integer numLJI2 = DetailPagePauseConfig.LIZJ().LJI();
        if ((numLJI2 != null && numLJI2.intValue() == 2) || ((numLJI = DetailPagePauseConfig.LIZJ().LJI()) != null && numLJI.intValue() == 3)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objCreateFailure;
        C857360XdT c857360XdT = DetailPagePauseConfig.LIZ;
        try {
            objCreateFailure = (C857360XdT) ABManager.getInstance().getValueSafely(true, "feed_pause_show_relate_config", 31744, C857360XdT.class, DetailPagePauseConfig.LIZ);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.pau1.ab.DetailPagePauseConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C857360XdT c857360XdT2 = (C857360XdT) objCreateFailure;
        if (c857360XdT2 == null) {
            return DetailPagePauseConfig.LIZ;
        }
        return c857360XdT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float[] fArr = new float[8];
        int i = 0;
        do {
            float f = 80.0f;
            if (i != 0 && i != 1 && (i == 2 || i == 3 || i == 4 || i == 5)) {
                f = 0.0f;
            }
            fArr[i] = f;
            i++;
        } while (i < 8);
        return fArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vol.FeedSmartVolumeManagerV2$minVolume$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume(FeedSmartVolumeManagerV2.LJFF(), 3) + 1;
        } else {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume = -1;
        }
        return Integer.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMinVolume);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            return Boolean.valueOf(DuxComponentServiceImpl.LIZ().isDebugMode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com.DuxConfig$sDebugModePrivate$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            return Boolean.valueOf(DuxComponentServiceImpl.LIZ().LIZJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com.DuxConfig$sIsCloseDoubleColorBallStartAfterOnAttachFlag$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            return Boolean.valueOf(DuxComponentServiceImpl.LIZ().LJFF());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com.DuxConfig$sPrivateLTR$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = HpBottomBarRefreshGestureExp.LIZ;
            return (C1BO1) aBManager.getValueSafely(true, "hp_bottom_bar_refresh_gesture_exp", 31744, C1BO1.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ab.HpBottomBarRefreshGestureExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = HpBottomBarRefreshGestureExp.LIZ;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(((Number) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(get$arr$(455), get$arr$(456))).intValue() - (C849830XFi.LJI() * 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        JuggleInterruptionConfig juggleInterruptionConfig = (JuggleInterruptionConfig) ABManager.getInstance().getValueSafely(true, "juggle_interruption_monitor_ab", 31744, JuggleInterruptionConfig.class, JuggleInterruptionAb.LIZ);
        if (juggleInterruptionConfig == null) {
            return new JuggleInterruptionConfig(Long.MAX_VALUE, false, Long.MAX_VALUE, 0L);
        }
        return juggleInterruptionConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            ABManager aBManager = ABManager.getInstance();
            SidebarMiniAppPreloadAB.a aVar = SidebarMiniAppPreloadAB.LIZ;
            SidebarMiniAppPreloadAB.a aVar2 = (SidebarMiniAppPreloadAB.a) aBManager.getValueSafely(true, "sidebar_miniapp_preload_config", 31744, SidebarMiniAppPreloadAB.a.class, aVar);
            if (aVar2 != null) {
                return aVar2;
            }
            return aVar;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.ab.ex.SidebarMiniAppPreloadAB$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return SidebarMiniAppPreloadAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Lazy lazy = ArgusMonitor.LIZ;
        return new ALambdaS957S0100000_20(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        float[] fArr = new float[8];
        int i = 0;
        do {
            float f = 80.0f;
            if (i != 0 && i != 1 && (i == 2 || i == 3 || i == 4 || i == 5)) {
                f = 0.0f;
            }
            fArr[i] = f;
            i++;
        } while (i < 8);
        return fArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1989007jx c1989007jx = MultiPlatformSafeSettings.LIZ;
            C1989007jx c1989007jx2 = (C1989007jx) settingsManager.getValueSafely("multi_platform_safe_settings_v3", C1989007jx.class, c1989007jx);
            if (c1989007jx2 == null) {
                MultiPlatformSafeSettings.INSTANCE.getClass();
                return c1989007jx;
            }
            return c1989007jx2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.MultiPlatformSafeSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            MultiPlatformSafeSettings.INSTANCE.getClass();
            return MultiPlatformSafeSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_classification_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_compilation", null)))))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slideSetting", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slide_setting_more_func", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("slide_setting_more_func_dou_lab", null)))))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_classification_tab_node", CollectionsKt__CollectionsKt.listOf((Object[]) new C854830XYo[]{new C854830XYo("collect_follow_folder", null), new C854830XYo("collect_compilation", null)}))))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_classification_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_groupon_node", null)))))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new C854830XYo("my_tab", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_tab_classification_tab_node", CollectionsKt__CollectionsJVMKt.listOf(new C854830XYo("collect_poi_node", null)))))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = RecyclerView.ViewHolder.class.getDeclaredField("itemView");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.ada.RecUserAdapter$Companion$itemViewField$2", "inv1", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EnsureManager.ensureNotReachHere(e, "rec_user");
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(UIUtils.sp2px(8.0f));
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(UIUtils.sp2px(8.0f));
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(((Number) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(get$arr$(584), get$arr$(585))).intValue() - (C849830XFi.LJI() * 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return Integer.valueOf(((Number) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(get$arr$(600), get$arr$(601))).intValue() - (C849830XFi.LJI() * 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int i;
        Lazy lazy = HistoryNewStyleUtils.LIZ;
        Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (UnitUtils.px2dp(com.bytedance.common.utility.UIUtils.getScreenWidth(mainActivity)) > 360) {
            i = 12;
        } else {
            i = 8;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iDp2px;
        Integer numValueOf;
        Lazy lazy = HistoryNewStyleUtils.LIZ;
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null && (numValueOf = Integer.valueOf(homeSideBarAbility.LIZ())) != null && numValueOf.intValue() > 0) {
            iDp2px = (int) (DuxUnitExtensionKt.dp2px((numValueOf.intValue() - 24) - (HistoryNewStyleUtils.LIZ() * 2)) / 3.0f);
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(76);
        }
        return Integer.valueOf(iDp2px);
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.LIZIZ = "DavinciDownload";
        builderNewBuilder.nThread(RangesKt___RangesKt.coerceAtMost(iAvailableProcessors - 1, 6));
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
        return (ScheduledExecutorService) executorServiceCreateExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.LIZIZ = "DavinciDownload_edit";
        builderNewBuilder.nThread(iAvailableProcessors);
        builderNewBuilder.LJII = 16;
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
        return (ScheduledExecutorService) executorServiceCreateExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
        if (iBaseHostStorage != null) {
            Lazy lazy = AuthRepository.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auth_data_");
            sb.append("rn64tuskym");
            return iBaseHostStorage.getString("classroom_upload_auth", StringBuilderCache.release(sb), "");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
        long j = 0;
        if (iBaseHostStorage != null) {
            Lazy lazy = AuthRepository.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expire_time_");
            sb.append("rn64tuskym");
            j = iBaseHostStorage.getLong("classroom_upload_auth", StringBuilderCache.release(sb), 0L);
        }
        return Long.valueOf(j * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
        long j = 0;
        if (iBaseHostStorage != null) {
            Lazy lazy = AuthRepository.LIZ;
            j = iBaseHostStorage.getLong("classroom_upload_auth", "expire_time_video", 0L);
        }
        return Long.valueOf(j * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object obj;
        Object obj2;
        Object obj3 = null;
        try {
            Field declaredField = RecyclerView.Recycler.class.getDeclaredField("mCachedViews");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                obj2 = declaredField;
            } else {
                obj2 = null;
            }
            kotlin.Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt$cachedViewsField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!kotlin.Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (Field) obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object obj;
        Object obj2;
        Object obj3 = null;
        try {
            Field declaredField = RecyclerView.Recycler.class.getDeclaredField("mRequestedCacheMax");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                obj2 = declaredField;
            } else {
                obj2 = null;
            }
            kotlin.Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt$mRequestedCacheMaxField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!kotlin.Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (Field) obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object obj;
        Object obj2;
        Object obj3 = null;
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mRecycler");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                obj2 = declaredField;
            } else {
                obj2 = null;
            }
            kotlin.Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt$recyclerField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!kotlin.Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (Field) obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object obj;
        Object obj2;
        Object obj3 = null;
        try {
            Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                obj2 = declaredField;
            } else {
                obj2 = null;
            }
            kotlin.Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.UtilsKt$viewHolderField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!kotlin.Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (Field) obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        String strReplace = new Regex(" ").replace(str, "_");
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (strReplace != null) {
            String lowerCase = strReplace.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String str2 = Build.MODEL;
            Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
            String strReplace2 = new Regex(" ").replace(str2, "_");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
            if (strReplace2 != null) {
                String lowerCase2 = strReplace2.toLowerCase(locale2);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                return O.C("Brand/", lowerCase, " Model/", lowerCase2, " OSVer/", Integer.valueOf(Build.VERSION.SDK_INT), " Manufacturer/", Build.MANUFACTURER);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objInvoke;
        Object objInvoke2;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof InterfaceC824000WDz) {
                obj = objInvoke2;
            }
            obj = (InterfaceC824000WDz) obj;
            if (obj == null) {
                throw new RuntimeException(O.C("get ", InterfaceC824000WDz.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof InterfaceC824000WDz)) {
                    objInvoke = null;
                }
                return (InterfaceC824000WDz) objInvoke;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.v.AppWindows$actorApi$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objInvoke;
        Object objInvoke2;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof InterfaceC824000WDz) {
                obj = objInvoke2;
            }
            obj = (InterfaceC824000WDz) obj;
            if (obj == null) {
                throw new RuntimeException(O.C("get ", InterfaceC824000WDz.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof InterfaceC824000WDz)) {
                    objInvoke = null;
                }
                return (InterfaceC824000WDz) objInvoke;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.co.SpearCollector$actor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objLIZJ;
        CallableC857580Xdp callableC857580Xdp = new Callable<C857570Xdo>() { // from class: X.0Xdp
            @Override // java.util.concurrent.Callable
            public final C857570Xdo call() {
                return new C857570Xdo();
            }
        };
        try {
            objLIZJ = C857660Xdx.LIZJ(DirectorModuleApi.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.co.SpearCollector$addSpearApi$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("SpearHelper", "[fetchSpear] No com.bytedance.oscar.module.director.business.DirectorModule registered", new Object[0]);
        }
        if (objLIZJ == null) {
            C857630Xdu.LIZ(DirectorModuleApi.class, "com.bytedance.oscar.module.director.business.DirectorModule", callableC857580Xdp);
            objLIZJ = C857660Xdx.LIZJ(DirectorModuleApi.class);
            if (objLIZJ != null) {
                LLog.LJIIIZ.getClass();
                if (LLog.LIZ) {
                    LLog.LIZIZ("SpearHelper", "[fetchSpear] register com.bytedance.oscar.module.director.business.DirectorModule", new Object[0]);
                }
            } else {
                LLog.LJIIIZ.getClass();
                LLog.LJIIIIZZ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C857570Xdo();
            }
        }
        return (DirectorModuleApi) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objLIZJ;
        CallableC857590Xdq callableC857590Xdq = new Callable<C857600Xdr>() { // from class: X.0Xdq
            @Override // java.util.concurrent.Callable
            public final C857600Xdr call() {
                return new C857600Xdr();
            }
        };
        try {
            objLIZJ = C857660Xdx.LIZJ(InterfaceC824000WDz.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.co.SpearCollector$addSpearApi$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("SpearHelper", "[fetchSpear] No com.bytedance.oscar.module.actor.business.ActorModule registered", new Object[0]);
        }
        if (objLIZJ == null) {
            C857630Xdu.LIZ(InterfaceC824000WDz.class, "com.bytedance.oscar.module.actor.business.ActorModule", callableC857590Xdq);
            objLIZJ = C857660Xdx.LIZJ(InterfaceC824000WDz.class);
            if (objLIZJ != null) {
                LLog.LJIIIZ.getClass();
                if (LLog.LIZ) {
                    LLog.LIZIZ("SpearHelper", "[fetchSpear] register com.bytedance.oscar.module.actor.business.ActorModule", new Object[0]);
                }
            } else {
                LLog.LJIIIZ.getClass();
                LLog.LJIIIIZZ("SpearHelper", "[fetchSpear] empty after register, return noop", new Object[0]);
                objLIZJ = new C857600Xdr();
            }
        }
        return (InterfaceC824000WDz) objLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objInvoke;
        Object objInvoke2;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof DirectorModuleApi) {
                obj = objInvoke2;
            }
            obj = (DirectorModuleApi) obj;
            if (obj == null) {
                throw new RuntimeException(O.C("get ", DirectorModuleApi.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof DirectorModuleApi)) {
                    objInvoke = null;
                }
                return (DirectorModuleApi) objInvoke;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.co.SpearCollector$director$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        Object objInvoke;
        Object objInvoke2;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof DirectorModuleApi) {
                obj = objInvoke2;
            }
            obj = (DirectorModuleApi) obj;
            if (obj == null) {
                throw new RuntimeException(O.C("get ", DirectorModuleApi.class.getName(), " before init, please check your init logic, and ensure deploy by reflect in SpearCollector"));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof DirectorModuleApi)) {
                    objInvoke = null;
                }
                return (DirectorModuleApi) objInvoke;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.mod.director.bu.DirectorTask$mDirectorApi$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        String strReplace = new Regex(" ").replace(str, "_");
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (strReplace != null) {
            String lowerCase = strReplace.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String str2 = Build.MODEL;
            Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
            String strReplace2 = new Regex(" ").replace(str2, "_");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
            if (strReplace2 != null) {
                String lowerCase2 = strReplace2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                return O.C("Brand/", lowerCase, " Model/", lowerCase2, " OSVer/", Integer.valueOf(Build.VERSION.SDK_INT), " Manufacturer/", Build.MANUFACTURER);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        int i = 0;
        if (C01EV.LIZ()) {
            if (RangesKt___RangesKt.random(new IntRange(0, 1000), Random.Default) != 1) {
                i = 4;
            }
            return Integer.valueOf(2 + i);
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("opt_apm_traffic_opt_ab", 1).getInt("opt_key", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) throws JSONException {
        String strLJI = C1849500y7V.LJ().LJI();
        String strLIZ = C0H2U.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (strLJI != null) {
            try {
                jSONObject.put("popup_window_click_link_uid", strLJI);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.xrt.bu.xrs3", "lpopwicllin", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("popup_window_link_type", "qunliaoye");
        if (strLIZ != null) {
            jSONObject.put("popup_window_click_link_time", strLIZ);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("popup_window_click_link", jSONObject, "com.bytedance.android.xrtc.business.XrSecurityToastMonitor", "com.bytedance.android.xrtc.business.XrSecurityToastMonitor", "logPopupWindowClickLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        return new SimpleListAdapter(MapsKt__MapsKt.mapOf(new Pair(C0X8S.class, new C854980XZd(false)), new Pair(C1245604nL.class, new SimpleItemViewBinder<C1245604nL, C05K0>() { // from class: X.05Jz
            public static final /* synthetic */ int LIZIZ = 0;

            @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
            public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1150, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C05K0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object p0, Object p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object p0, Object p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return true;
            }

            @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
            public final void bindViewHolder(C1245604nL c1245604nL, RecyclerView.ViewHolder viewHolder) {
                C1245604nL model = c1245604nL;
                C05K0 viewHolder2 = (C05K0) viewHolder;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(viewHolder2, 257);
                if (!(!model.LIZ)) {
                    aLambdaS833S0100000_2 = null;
                }
                Query query = viewHolder2.b;
                Query queryFind = query.find(R.id.fmu);
                queryFind.text(C1245604nL.LIZLLL);
                final TextView textView = (TextView) queryFind.view();
                EmojiViewHelper.checkEmoji(textView);
                final View view = query.find(R.id.fmt).view();
                View viewViewNullable = query.find(R.id.fms).viewNullable();
                if (viewViewNullable != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS4S0300000_2(viewViewNullable, aLambdaS833S0100000_2, model, 82));
                }
                View viewViewNullable2 = query.find(R.id.fm4).viewNullable();
                if (viewViewNullable2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable2, new ACListenerS4S0300000_2(viewViewNullable2, aLambdaS833S0100000_2, model, 83));
                }
                View viewViewNullable3 = query.viewNullable();
                if (viewViewNullable3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable3, new ACListenerS16S0200000_2(viewViewNullable3, aLambdaS833S0100000_2, 507));
                }
                TimonTransmit.android_view_View_post(viewHolder2.a, new Runnable() { // from class: X.03db
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout.LayoutParams layoutParams = null;
                        if (textView.getX() + textView.getMeasuredWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) > view.getX()) {
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.gravity = 8388661;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams.gravity = 8388629;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                });
                if (model.LIZ) {
                    viewHolder2.a.setAlpha(1.0f);
                } else {
                    viewHolder2.a.setAlpha(0.34f);
                }
            }
        }), new Pair(C0X8Q.class, new C855000XZf(false)), new Pair(C05C4.class, new C05K5(false)), new Pair(C0X8R.class, new SimpleItemViewBinder<C0X8R, C855060XZl>() { // from class: X.0XZg
            public static final /* synthetic */ int LIZIZ = 0;

            @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
            public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1157, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C855060XZl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return true;
            }

            @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
            public final void bindViewHolder(C0X8R model, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        })));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        boolean z;
        if (((Boolean) DanmakuSurfaceSkityOrNoAB.LIZ.getValue()).booleanValue() || C01AD.LIZIZ) {
            Settings settings = Settings.LIZ;
            AhaUtil.Companion.getClass();
            if (!RomUtils.isHuaweiRom() && !RomUtils.isMiuiRom() && !RomUtils.isHonorRom()) {
                z = false;
            } else {
                z = true;
            }
            settings.LIZIZ(z);
            settings.LIZ(((Boolean) DanmakuSkityEnlargeAtlasCache.LIZ.getValue()).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        C848910XBu c848910XBu = new C848910XBu();
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XCI
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                C0XC2 c0xc2 = new C0XC2() { // from class: X.0XCD
                    @Override // X.C0XC3
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = (this.LIZJ - LIZLLL().LJII) - LIZLLL().LJIIIZ;
                        int i4 = 0;
                        for (C0XC3 c0xc3 : this.LJII) {
                            int i5 = c0xc3.LIZLLL().LIZJ;
                            int i6 = c0xc3.LIZLLL().LJ;
                            int i7 = i4 + i5;
                            c0xc3.LJ(i7, LIZLLL().LJII + (RangesKt___RangesKt.coerceAtLeast(i3 - ((c0xc3.LIZJ + c0xc3.LIZLLL().LIZLLL) + c0xc3.LIZLLL().LJFF), 0) / 2) + c0xc3.LIZLLL().LIZLLL);
                            i4 = i7 + c0xc3.LIZIZ + i6;
                        }
                    }

                    @Override // X.C0XC2, X.C0XC3
                    public final void LJFF(int i, int i2) {
                        int iCoerceAtMost;
                        int iCoerceAtLeast;
                        int i3 = i2;
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((i - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((i3 - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        int i5 = 0;
                        int iMax = 0;
                        for (C0XC3 c0xc3 : this.LJII) {
                            if (c0xc3.LIZLLL().LIZ == -1) {
                                arrayList.add(c0xc3);
                            } else {
                                int i6 = c0xc3.LIZLLL().LIZJ;
                                int i7 = c0xc3.LIZLLL().LJ;
                                int i8 = i4 + i5 + i6;
                                int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i8) - i7, 0);
                                if (c0xc3.LIZLLL().LIZ != -2) {
                                    iCoerceAtLeast4 = Math.min(c0xc3.LIZLLL().LIZ, iCoerceAtLeast4);
                                }
                                if (c0xc3.LIZLLL().LIZIZ == -1) {
                                    iCoerceAtLeast = iCoerceAtLeast3;
                                } else {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c0xc3.LIZLLL().LIZLLL) - c0xc3.LIZLLL().LJFF, 0);
                                }
                                c0xc3.LJFF(iCoerceAtLeast4, iCoerceAtLeast);
                                i4 = i8 + c0xc3.LIZIZ;
                                int i9 = c0xc3.LIZJ + c0xc3.LIZLLL().LIZLLL + c0xc3.LIZLLL().LJFF;
                                if (c0xc3.LIZLLL().LIZIZ != -1) {
                                    iMax = Math.max(iMax, i9);
                                }
                                i5 = i7;
                            }
                        }
                        int i10 = i4 + i5;
                        int i11 = LIZLLL().LIZ;
                        if (i11 != -2) {
                            if (i11 != -1) {
                                iCoerceAtMost = LIZLLL().LIZ;
                            } else {
                                iCoerceAtMost = i;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i10, i) + LIZLLL().LJI + LIZLLL().LJIIIIZZ;
                        }
                        this.LIZIZ = iCoerceAtMost;
                        int iCoerceAtLeast5 = RangesKt___RangesKt.coerceAtLeast(this.LIZIZ - i10, 0);
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                C0XC3 c0xc32 = (C0XC3) it.next();
                                i12 += c0xc32.LIZLLL().LIZJ + c0xc32.LIZLLL().LJ;
                            }
                            int iCoerceAtLeast6 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast5 - i12, 0) / arrayList.size();
                            Iterator it2 = arrayList.iterator();
                            int i13 = 0;
                            while (it2.hasNext()) {
                                C0XC3 c0xc33 = (C0XC3) it2.next();
                                int i14 = c0xc33.LIZLLL().LIZJ;
                                int i15 = c0xc33.LIZLLL().LJ;
                                c0xc33.LJFF(iCoerceAtLeast6, iCoerceAtLeast3);
                                i10 = i10 + i13 + i14 + c0xc33.LIZIZ;
                                int i16 = c0xc33.LIZJ + c0xc33.LIZLLL().LIZLLL + c0xc33.LIZLLL().LJFF;
                                if (c0xc33.LIZLLL().LIZIZ != -1) {
                                    iMax = Math.max(iMax, i16);
                                }
                                i13 = i15;
                            }
                            i10 += i13;
                        }
                        if (LIZLLL().LIZ == -2) {
                            this.LIZIZ = RangesKt___RangesKt.coerceAtMost(i10, i);
                        }
                        int i17 = LIZLLL().LIZIZ;
                        if (i17 != -2) {
                            if (i17 != -1) {
                                i3 = LIZLLL().LIZIZ;
                            }
                        } else {
                            i3 = LIZLLL().LJIIIZ + LIZLLL().LJII + iMax;
                        }
                        this.LIZJ = i3;
                        for (C0XC3 c0xc34 : this.LJII) {
                            if (c0xc34.LIZLLL().LIZIZ == -1) {
                                c0xc34.LJFF(c0xc34.LIZIZ, RangesKt___RangesKt.coerceAtLeast((this.LIZJ - c0xc34.LIZLLL().LIZLLL) - c0xc34.LIZLLL().LJFF, 0));
                                iMax = Math.max(iMax, c0xc34.LIZJ + c0xc34.LIZLLL().LIZLLL + c0xc34.LIZLLL().LJFF);
                            }
                        }
                        if (LIZLLL().LIZIZ == -2) {
                            this.LIZJ = iMax + LIZLLL().LJII + LIZLLL().LJIIIZ;
                        }
                    }
                };
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                c0xc2.LIZ = c0xcj;
                return c0xc2;
            }
        }, "row");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XCH
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                C0XC2 c0xc2 = new C0XC2() { // from class: X.0XCC
                    @Override // X.C0XC3
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = (this.LIZIZ - LIZLLL().LJI) - LIZLLL().LJIIIIZZ;
                        int i4 = LIZLLL().LJI;
                        int i5 = LIZLLL().LJII;
                        for (C0XC3 c0xc3 : this.LJII) {
                            int i6 = c0xc3.LIZLLL().LIZLLL;
                            int i7 = c0xc3.LIZLLL().LJFF;
                            int i8 = c0xc3.LIZLLL().LIZJ;
                            int i9 = i5 + i6;
                            c0xc3.LJ((RangesKt___RangesKt.coerceAtLeast(i3 - ((c0xc3.LIZIZ + i8) + c0xc3.LIZLLL().LJ), 0) / 2) + i4 + i8, i9);
                            i5 = i9 + c0xc3.LIZJ + i7;
                        }
                    }

                    @Override // X.C0XC2, X.C0XC3
                    public final void LJFF(int i, int i2) {
                        int iCoerceAtLeast;
                        int iCoerceAtLeast2;
                        int i3 = i;
                        int iCoerceAtMost = i2;
                        int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((i3 - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        int i5 = 0;
                        int iMax = 0;
                        for (C0XC3 c0xc3 : this.LJII) {
                            if (c0xc3.LIZLLL().LIZIZ == -1) {
                                arrayList.add(c0xc3);
                            } else {
                                int i6 = c0xc3.LIZLLL().LIZLLL;
                                int i7 = c0xc3.LIZLLL().LJFF;
                                int i8 = i4 + i5 + i6;
                                int iCoerceAtLeast5 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast4 - i8) - i7, 0);
                                if (c0xc3.LIZLLL().LIZIZ != -2) {
                                    iCoerceAtLeast5 = Math.min(c0xc3.LIZLLL().LIZIZ, iCoerceAtLeast5);
                                }
                                if (c0xc3.LIZLLL().LIZ == -1) {
                                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c0xc3.LIZLLL().LIZJ) - c0xc3.LIZLLL().LJ, 0);
                                } else {
                                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c0xc3.LIZLLL().LIZJ) - c0xc3.LIZLLL().LJ, 0);
                                }
                                c0xc3.LJFF(iCoerceAtLeast2, iCoerceAtLeast5);
                                i4 = i8 + c0xc3.LIZJ;
                                int i9 = c0xc3.LIZIZ + c0xc3.LIZLLL().LIZJ + c0xc3.LIZLLL().LJ;
                                if (c0xc3.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i9);
                                }
                                i5 = i7;
                            }
                        }
                        int i10 = i4 + i5;
                        int i11 = LIZLLL().LIZIZ;
                        if (i11 != -2) {
                            if (i11 != -1) {
                                iCoerceAtMost = LIZLLL().LIZIZ;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(LIZLLL().LJII + i10 + LIZLLL().LJIIIZ, iCoerceAtMost);
                        }
                        this.LIZJ = iCoerceAtMost;
                        int iCoerceAtLeast6 = RangesKt___RangesKt.coerceAtLeast(this.LIZJ - i10, 0);
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                C0XC3 c0xc32 = (C0XC3) it.next();
                                i12 += c0xc32.LIZLLL().LIZLLL + c0xc32.LIZLLL().LJFF;
                            }
                            int iCoerceAtLeast7 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast6 - i12, 0) / arrayList.size();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                C0XC3 c0xc33 = (C0XC3) it2.next();
                                c0xc33.LIZLLL();
                                c0xc33.LIZLLL();
                                if (c0xc33.LIZLLL().LIZ == -1) {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c0xc33.LIZLLL().LIZJ) - c0xc33.LIZLLL().LJ, 0);
                                } else {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c0xc33.LIZLLL().LIZJ) - c0xc33.LIZLLL().LJ, 0);
                                }
                                c0xc33.LJFF(iCoerceAtLeast, iCoerceAtLeast7);
                                int i13 = c0xc33.LIZIZ + c0xc33.LIZLLL().LIZJ + c0xc33.LIZLLL().LJ;
                                if (c0xc33.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i13);
                                }
                            }
                        }
                        int i14 = LIZLLL().LIZ;
                        if (i14 != -2) {
                            if (i14 != -1) {
                                i3 = LIZLLL().LIZ;
                            }
                        } else {
                            i3 = LIZLLL().LJI + iMax + LIZLLL().LJIIIIZZ;
                        }
                        this.LIZIZ = i3;
                        for (C0XC3 c0xc34 : this.LJII) {
                            if (c0xc34.LIZLLL().LIZ == -1) {
                                c0xc34.LJFF(RangesKt___RangesKt.coerceAtLeast((this.LIZIZ - c0xc34.LIZLLL().LIZJ) - c0xc34.LIZLLL().LJ, 0), c0xc34.LIZJ);
                                iMax = Math.max(iMax, c0xc34.LIZIZ + c0xc34.LIZLLL().LIZJ + c0xc34.LIZLLL().LJ);
                            }
                        }
                        if (LIZLLL().LIZ == -2) {
                            this.LIZIZ = iMax + LIZLLL().LJI + LIZLLL().LJIIIIZZ;
                        }
                    }
                };
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                c0xc2.LIZ = c0xcj;
                return c0xc2;
            }
        }, "column");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XCF
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                C0XC2 c0xc2 = new C0XC2() { // from class: X.0XCB
                    @Override // X.C0XC3
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = LIZLLL().LJI;
                        int i4 = LIZLLL().LJII;
                        for (C0XC3 c0xc3 : this.LJII) {
                            c0xc3.LJ(c0xc3.LIZLLL().LIZJ + i3, c0xc3.LIZLLL().LIZLLL + i4);
                        }
                    }

                    @Override // X.C0XC2, X.C0XC3
                    public final void LJFF(int i, int i2) {
                        Pair pair;
                        int iCoerceAtMost = i;
                        int iCoerceAtMost2 = i2;
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost2 - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        int iMax = 0;
                        int iMax2 = 0;
                        for (C0XC3 c0xc3 : this.LJII) {
                            if (c0xc3.LIZLLL().LIZ != -1 || c0xc3.LIZLLL().LIZIZ != -1) {
                                int i3 = c0xc3.LIZLLL().LIZJ;
                                int i4 = c0xc3.LIZLLL().LJ;
                                int i5 = c0xc3.LIZLLL().LIZLLL;
                                int i6 = c0xc3.LIZLLL().LJFF;
                                c0xc3.LJFF(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast - i3) - i4, 0), RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i5) - i6, 0));
                                int i7 = c0xc3.LIZIZ + i3 + i4;
                                int i8 = c0xc3.LIZJ + i5 + i6;
                                if (c0xc3.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i7);
                                }
                                if (c0xc3.LIZLLL().LIZIZ != -1) {
                                    iMax2 = Math.max(iMax2, i8);
                                }
                            }
                        }
                        for (C0XC3 c0xc32 : this.LJII) {
                            int i9 = c0xc32.LIZLLL().LIZJ;
                            int i10 = c0xc32.LIZLLL().LJ;
                            int i11 = c0xc32.LIZLLL().LIZLLL;
                            int i12 = c0xc32.LIZLLL().LJFF;
                            if (c0xc32.LIZLLL().LIZ == -1 || c0xc32.LIZLLL().LIZIZ == -1) {
                                if (c0xc32.LIZLLL().LIZ == -1 && c0xc32.LIZLLL().LIZIZ == -1) {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax2 - i11) - i12, 0)));
                                } else if (c0xc32.LIZLLL().LIZ == -1) {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i11) - i12, 0)));
                                } else {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax2 - i11) - i12, 0)));
                                }
                                c0xc32.LJFF(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                                iMax = Math.max(iMax, c0xc32.LIZIZ + i9 + i10);
                                iMax2 = Math.max(iMax2, c0xc32.LIZJ + i11 + i12);
                            }
                        }
                        int i13 = LIZLLL().LIZ;
                        if (i13 != -2) {
                            if (i13 != -1) {
                                iCoerceAtMost = LIZLLL().LIZ;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iMax + LIZLLL().LJI + LIZLLL().LJIIIIZZ, iCoerceAtMost);
                        }
                        this.LIZIZ = iCoerceAtMost;
                        int i14 = LIZLLL().LIZIZ;
                        if (i14 != -2) {
                            if (i14 != -1) {
                                iCoerceAtMost2 = LIZLLL().LIZIZ;
                            }
                        } else {
                            iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(iMax2 + LIZLLL().LJII + LIZLLL().LJIIIZ, iCoerceAtMost2);
                        }
                        this.LIZJ = iCoerceAtMost2;
                    }
                };
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                c0xc2.LIZ = c0xcj;
                return c0xc2;
            }
        }, "box");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XC8
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                OfficialIconCell officialIconCell = new OfficialIconCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                officialIconCell.LIZ = c0xcj;
                return officialIconCell;
            }
        }, "official_icon");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XC9
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                StickerIconCell stickerIconCell = new StickerIconCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                stickerIconCell.LIZ = c0xcj;
                return stickerIconCell;
            }
        }, "sticker_icon");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XC5
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                ContentTextCell contentTextCell = new ContentTextCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                contentTextCell.LIZ = c0xcj;
                contentTextCell.LJIILL = params.getBoolean("contains_emoji", true);
                return contentTextCell;
            }
        }, "content_text");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XC6
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                BackgroundCell backgroundCell = new BackgroundCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                backgroundCell.LIZ = c0xcj;
                return backgroundCell;
            }
        }, "bg");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XCA
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                DiggCell diggCell = new DiggCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                diggCell.LIZ = c0xcj;
                return diggCell;
            }
        }, "digg");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XC7
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                DiggCountTextCell diggCountTextCell = new DiggCountTextCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                diggCountTextCell.LIZ = c0xcj;
                return diggCountTextCell;
            }
        }, "digg_text");
        c848910XBu.LIZ(new C0XCO() { // from class: X.0XCG
            @Override // X.C0XCO
            public final C0XC3 LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                AuthorTagCell authorTagCell = new AuthorTagCell();
                C0XCJ c0xcj = new C0XCJ();
                C0XCE.LIZ(c0xcj, params);
                authorTagCell.LIZ = c0xcj;
                return authorTagCell;
            }
        }, "author_tag");
        return c848910XBu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        C848910XBu c848910XBu = new C848910XBu();
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBs
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC848710XBa abstractC848710XBa = new AbstractC848710XBa() { // from class: X.0XBe
                    @Override // X.AbstractC848710XBa, X.C848720XBb
                    public final void LJIIIIZZ(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        int i = (this.LIZJ - LIZLLL().LJII) - LIZLLL().LJIIIZ;
                        for (C848720XBb c848720XBb : this.LJII) {
                            int i2 = c848720XBb.LIZLLL().LIZJ;
                            int i3 = c848720XBb.LIZLLL().LJ;
                            int iCoerceAtLeast = LIZLLL().LJII + (RangesKt___RangesKt.coerceAtLeast(i - ((c848720XBb.LIZJ + c848720XBb.LIZLLL().LIZLLL) + c848720XBb.LIZLLL().LJFF), 0) / 2) + c848720XBb.LIZLLL().LIZLLL;
                            canvas.translate(i2, 0.0f);
                            int iSave = canvas.save();
                            canvas.translate(0.0f, iCoerceAtLeast);
                            c848720XBb.LJIIIIZZ(canvas);
                            canvas.restoreToCount(iSave);
                            canvas.translate(c848720XBb.LIZIZ + i3, 0.0f);
                        }
                    }

                    @Override // X.C848720XBb
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = (this.LIZJ - LIZLLL().LJII) - LIZLLL().LJIIIZ;
                        int i4 = 0;
                        for (C848720XBb c848720XBb : this.LJII) {
                            int i5 = c848720XBb.LIZLLL().LIZJ;
                            int i6 = c848720XBb.LIZLLL().LJ;
                            int i7 = i4 + i5;
                            c848720XBb.LJ(i7, LIZLLL().LJII + (RangesKt___RangesKt.coerceAtLeast(i3 - ((c848720XBb.LIZJ + c848720XBb.LIZLLL().LIZLLL) + c848720XBb.LIZLLL().LJFF), 0) / 2) + c848720XBb.LIZLLL().LIZLLL);
                            i4 = i7 + c848720XBb.LIZIZ + i6;
                        }
                    }

                    @Override // X.AbstractC848710XBa, X.C848720XBb
                    public final void LJFF(int i, int i2) {
                        int iCoerceAtMost;
                        int iCoerceAtLeast;
                        int i3 = i2;
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((i - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((i3 - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        int i5 = 0;
                        int iMax = 0;
                        for (C848720XBb c848720XBb : this.LJII) {
                            if (c848720XBb.LIZLLL().LIZ == -1) {
                                arrayList.add(c848720XBb);
                            } else {
                                int i6 = c848720XBb.LIZLLL().LIZJ;
                                int i7 = c848720XBb.LIZLLL().LJ;
                                int i8 = i4 + i5 + i6;
                                int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i8) - i7, 0);
                                if (c848720XBb.LIZLLL().LIZ != -2) {
                                    iCoerceAtLeast4 = Math.min(c848720XBb.LIZLLL().LIZ, iCoerceAtLeast4);
                                }
                                if (c848720XBb.LIZLLL().LIZIZ == -1) {
                                    iCoerceAtLeast = iCoerceAtLeast3;
                                } else {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c848720XBb.LIZLLL().LIZLLL) - c848720XBb.LIZLLL().LJFF, 0);
                                }
                                c848720XBb.LJFF(iCoerceAtLeast4, iCoerceAtLeast);
                                i4 = i8 + c848720XBb.LIZIZ;
                                int i9 = c848720XBb.LIZJ + c848720XBb.LIZLLL().LIZLLL + c848720XBb.LIZLLL().LJFF;
                                if (c848720XBb.LIZLLL().LIZIZ != -1) {
                                    iMax = Math.max(iMax, i9);
                                }
                                i5 = i7;
                            }
                        }
                        int i10 = i4 + i5;
                        int i11 = LIZLLL().LIZ;
                        if (i11 != -2) {
                            if (i11 != -1) {
                                iCoerceAtMost = LIZLLL().LIZ;
                            } else {
                                iCoerceAtMost = i;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i10, i) + LIZLLL().LJI + LIZLLL().LJIIIIZZ;
                        }
                        this.LIZIZ = iCoerceAtMost;
                        int iCoerceAtLeast5 = RangesKt___RangesKt.coerceAtLeast(this.LIZIZ - i10, 0);
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                C848720XBb c848720XBb2 = (C848720XBb) it.next();
                                i12 += c848720XBb2.LIZLLL().LIZJ + c848720XBb2.LIZLLL().LJ;
                            }
                            int iCoerceAtLeast6 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast5 - i12, 0) / arrayList.size();
                            Iterator it2 = arrayList.iterator();
                            int i13 = 0;
                            while (it2.hasNext()) {
                                C848720XBb c848720XBb3 = (C848720XBb) it2.next();
                                int i14 = c848720XBb3.LIZLLL().LIZJ;
                                int i15 = c848720XBb3.LIZLLL().LJ;
                                c848720XBb3.LJFF(iCoerceAtLeast6, iCoerceAtLeast3);
                                i10 = i10 + i13 + i14 + c848720XBb3.LIZIZ;
                                int i16 = c848720XBb3.LIZJ + c848720XBb3.LIZLLL().LIZLLL + c848720XBb3.LIZLLL().LJFF;
                                if (c848720XBb3.LIZLLL().LIZIZ != -1) {
                                    iMax = Math.max(iMax, i16);
                                }
                                i13 = i15;
                            }
                            i10 += i13;
                        }
                        if (LIZLLL().LIZ == -2) {
                            this.LIZIZ = RangesKt___RangesKt.coerceAtMost(i10, i);
                        }
                        int i17 = LIZLLL().LIZIZ;
                        if (i17 != -2) {
                            if (i17 != -1) {
                                i3 = LIZLLL().LIZIZ;
                            }
                        } else {
                            i3 = LIZLLL().LJIIIZ + LIZLLL().LJII + iMax;
                        }
                        this.LIZJ = i3;
                        for (C848720XBb c848720XBb4 : this.LJII) {
                            if (c848720XBb4.LIZLLL().LIZIZ == -1) {
                                c848720XBb4.LJFF(c848720XBb4.LIZIZ, RangesKt___RangesKt.coerceAtLeast((this.LIZJ - c848720XBb4.LIZLLL().LIZLLL) - c848720XBb4.LIZLLL().LJFF, 0));
                                iMax = Math.max(iMax, c848720XBb4.LIZJ + c848720XBb4.LIZLLL().LIZLLL + c848720XBb4.LIZLLL().LJFF);
                            }
                        }
                        if (LIZLLL().LIZIZ == -2) {
                            this.LIZJ = iMax + LIZLLL().LJII + LIZLLL().LJIIIZ;
                        }
                    }
                };
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                abstractC848710XBa.LIZ = c848900XBt;
                return abstractC848710XBa;
            }
        }, "row");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBr
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC848710XBa abstractC848710XBa = new AbstractC848710XBa() { // from class: X.0XBg
                    @Override // X.C848720XBb
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = (this.LIZIZ - LIZLLL().LJI) - LIZLLL().LJIIIIZZ;
                        int i4 = LIZLLL().LJI;
                        int i5 = LIZLLL().LJII;
                        for (C848720XBb c848720XBb : this.LJII) {
                            int i6 = c848720XBb.LIZLLL().LIZLLL;
                            int i7 = c848720XBb.LIZLLL().LJFF;
                            int i8 = c848720XBb.LIZLLL().LIZJ;
                            int i9 = i5 + i6;
                            c848720XBb.LJ((RangesKt___RangesKt.coerceAtLeast(i3 - ((c848720XBb.LIZIZ + i8) + c848720XBb.LIZLLL().LJ), 0) / 2) + i4 + i8, i9);
                            i5 = i9 + c848720XBb.LIZJ + i7;
                        }
                    }

                    @Override // X.AbstractC848710XBa, X.C848720XBb
                    public final void LJFF(int i, int i2) {
                        int iCoerceAtLeast;
                        int iCoerceAtLeast2;
                        int i3 = i;
                        int iCoerceAtMost = i2;
                        int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((i3 - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        int i5 = 0;
                        int iMax = 0;
                        for (C848720XBb c848720XBb : this.LJII) {
                            if (c848720XBb.LIZLLL().LIZIZ == -1) {
                                arrayList.add(c848720XBb);
                            } else {
                                int i6 = c848720XBb.LIZLLL().LIZLLL;
                                int i7 = c848720XBb.LIZLLL().LJFF;
                                int i8 = i4 + i5 + i6;
                                int iCoerceAtLeast5 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast4 - i8) - i7, 0);
                                if (c848720XBb.LIZLLL().LIZIZ != -2) {
                                    iCoerceAtLeast5 = Math.min(c848720XBb.LIZLLL().LIZIZ, iCoerceAtLeast5);
                                }
                                if (c848720XBb.LIZLLL().LIZ == -1) {
                                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c848720XBb.LIZLLL().LIZJ) - c848720XBb.LIZLLL().LJ, 0);
                                } else {
                                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c848720XBb.LIZLLL().LIZJ) - c848720XBb.LIZLLL().LJ, 0);
                                }
                                c848720XBb.LJFF(iCoerceAtLeast2, iCoerceAtLeast5);
                                i4 = i8 + c848720XBb.LIZJ;
                                int i9 = c848720XBb.LIZIZ + c848720XBb.LIZLLL().LIZJ + c848720XBb.LIZLLL().LJ;
                                if (c848720XBb.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i9);
                                }
                                i5 = i7;
                            }
                        }
                        int i10 = i4 + i5;
                        int i11 = LIZLLL().LIZIZ;
                        if (i11 != -2) {
                            if (i11 != -1) {
                                iCoerceAtMost = LIZLLL().LIZIZ;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(LIZLLL().LJII + i10 + LIZLLL().LJIIIZ, iCoerceAtMost);
                        }
                        this.LIZJ = iCoerceAtMost;
                        int iCoerceAtLeast6 = RangesKt___RangesKt.coerceAtLeast(this.LIZJ - i10, 0);
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                C848720XBb c848720XBb2 = (C848720XBb) it.next();
                                i12 += c848720XBb2.LIZLLL().LIZLLL + c848720XBb2.LIZLLL().LJFF;
                            }
                            int iCoerceAtLeast7 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast6 - i12, 0) / arrayList.size();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                C848720XBb c848720XBb3 = (C848720XBb) it2.next();
                                c848720XBb3.LIZLLL();
                                c848720XBb3.LIZLLL();
                                if (c848720XBb3.LIZLLL().LIZ == -1) {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c848720XBb3.LIZLLL().LIZJ) - c848720XBb3.LIZLLL().LJ, 0);
                                } else {
                                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast3 - c848720XBb3.LIZLLL().LIZJ) - c848720XBb3.LIZLLL().LJ, 0);
                                }
                                c848720XBb3.LJFF(iCoerceAtLeast, iCoerceAtLeast7);
                                int i13 = c848720XBb3.LIZIZ + c848720XBb3.LIZLLL().LIZJ + c848720XBb3.LIZLLL().LJ;
                                if (c848720XBb3.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i13);
                                }
                            }
                        }
                        int i14 = LIZLLL().LIZ;
                        if (i14 != -2) {
                            if (i14 != -1) {
                                i3 = LIZLLL().LIZ;
                            }
                        } else {
                            i3 = LIZLLL().LJI + iMax + LIZLLL().LJIIIIZZ;
                        }
                        this.LIZIZ = i3;
                        for (C848720XBb c848720XBb4 : this.LJII) {
                            if (c848720XBb4.LIZLLL().LIZ == -1) {
                                c848720XBb4.LJFF(RangesKt___RangesKt.coerceAtLeast((this.LIZIZ - c848720XBb4.LIZLLL().LIZJ) - c848720XBb4.LIZLLL().LJ, 0), c848720XBb4.LIZJ);
                                iMax = Math.max(iMax, c848720XBb4.LIZIZ + c848720XBb4.LIZLLL().LIZJ + c848720XBb4.LIZLLL().LJ);
                            }
                        }
                        if (LIZLLL().LIZ == -2) {
                            this.LIZIZ = iMax + LIZLLL().LJI + LIZLLL().LJIIIIZZ;
                        }
                    }
                };
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                abstractC848710XBa.LIZ = c848900XBt;
                return abstractC848710XBa;
            }
        }, "column");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBk
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                AbstractC848710XBa abstractC848710XBa = new AbstractC848710XBa() { // from class: X.0XBf
                    @Override // X.C848720XBb
                    public final void LJ(int i, int i2) {
                        this.LJFF = i;
                        this.LJI = i2;
                        int i3 = LIZLLL().LJI;
                        int i4 = LIZLLL().LJII;
                        for (C848720XBb c848720XBb : this.LJII) {
                            c848720XBb.LJ(c848720XBb.LIZLLL().LIZJ + i3, c848720XBb.LIZLLL().LIZLLL + i4);
                        }
                    }

                    @Override // X.AbstractC848710XBa, X.C848720XBb
                    public final void LJFF(int i, int i2) {
                        Pair pair;
                        int iCoerceAtMost = i;
                        int iCoerceAtMost2 = i2;
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost - LIZLLL().LJI) - LIZLLL().LJIIIIZZ, 0);
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((iCoerceAtMost2 - LIZLLL().LJII) - LIZLLL().LJIIIZ, 0);
                        int iMax = 0;
                        int iMax2 = 0;
                        for (C848720XBb c848720XBb : this.LJII) {
                            if (c848720XBb.LIZLLL().LIZ != -1 || c848720XBb.LIZLLL().LIZIZ != -1) {
                                int i3 = c848720XBb.LIZLLL().LIZJ;
                                int i4 = c848720XBb.LIZLLL().LJ;
                                int i5 = c848720XBb.LIZLLL().LIZLLL;
                                int i6 = c848720XBb.LIZLLL().LJFF;
                                c848720XBb.LJFF(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast - i3) - i4, 0), RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i5) - i6, 0));
                                int i7 = c848720XBb.LIZIZ + i3 + i4;
                                int i8 = c848720XBb.LIZJ + i5 + i6;
                                if (c848720XBb.LIZLLL().LIZ != -1) {
                                    iMax = Math.max(iMax, i7);
                                }
                                if (c848720XBb.LIZLLL().LIZIZ != -1) {
                                    iMax2 = Math.max(iMax2, i8);
                                }
                            }
                        }
                        for (C848720XBb c848720XBb2 : this.LJII) {
                            int i9 = c848720XBb2.LIZLLL().LIZJ;
                            int i10 = c848720XBb2.LIZLLL().LJ;
                            int i11 = c848720XBb2.LIZLLL().LIZLLL;
                            int i12 = c848720XBb2.LIZLLL().LJFF;
                            if (c848720XBb2.LIZLLL().LIZ == -1 || c848720XBb2.LIZLLL().LIZIZ == -1) {
                                if (c848720XBb2.LIZLLL().LIZ == -1 && c848720XBb2.LIZLLL().LIZIZ == -1) {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax2 - i11) - i12, 0)));
                                } else if (c848720XBb2.LIZLLL().LIZ == -1) {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast2 - i11) - i12, 0)));
                                } else {
                                    pair = TuplesKt.to(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iCoerceAtLeast - i9) - i10, 0)), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iMax2 - i11) - i12, 0)));
                                }
                                c848720XBb2.LJFF(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                                iMax = Math.max(iMax, c848720XBb2.LIZIZ + i9 + i10);
                                iMax2 = Math.max(iMax2, c848720XBb2.LIZJ + i11 + i12);
                            }
                        }
                        int i13 = LIZLLL().LIZ;
                        if (i13 != -2) {
                            if (i13 != -1) {
                                iCoerceAtMost = LIZLLL().LIZ;
                            }
                        } else {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iMax + LIZLLL().LJI + LIZLLL().LJIIIIZZ, iCoerceAtMost);
                        }
                        this.LIZIZ = iCoerceAtMost;
                        int i14 = LIZLLL().LIZIZ;
                        if (i14 != -2) {
                            if (i14 != -1) {
                                iCoerceAtMost2 = LIZLLL().LIZIZ;
                            }
                        } else {
                            iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(iMax2 + LIZLLL().LJII + LIZLLL().LJIIIZ, iCoerceAtMost2);
                        }
                        this.LIZJ = iCoerceAtMost2;
                    }
                };
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                abstractC848710XBa.LIZ = c848900XBt;
                return abstractC848710XBa;
            }
        }, "box");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBp
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell officialIconCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                officialIconCell.LIZ = c848900XBt;
                return officialIconCell;
            }
        }, "official_icon");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBq
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.StickerIconCell stickerIconCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.StickerIconCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                stickerIconCell.LIZ = c848900XBt;
                return stickerIconCell;
            }
        }, "sticker_icon");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBj
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.ContentTextCell contentTextCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.ContentTextCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                contentTextCell.LIZ = c848900XBt;
                contentTextCell.LJIIJ = params.getBoolean("contains_emoji", true);
                return contentTextCell;
            }
        }, "content_text");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBm
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.BackgroundCell backgroundCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.BackgroundCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                backgroundCell.LIZ = c848900XBt;
                return backgroundCell;
            }
        }, "bg");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBn
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggCell diggCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                diggCell.LIZ = c848900XBt;
                return diggCell;
            }
        }, "digg");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBo
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggCountTextCell diggCountTextCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggCountTextCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                diggCountTextCell.LIZ = c848900XBt;
                return diggCountTextCell;
            }
        }, "digg_text");
        c848910XBu.LIZ(new InterfaceC848920XBv() { // from class: X.0XBl
            @Override // X.InterfaceC848920XBv
            public final C848720XBb LIZ(DanmakuContext context, Bundle params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.AuthorTagCell authorTagCell = new com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.AuthorTagCell();
                C848900XBt c848900XBt = new C848900XBt();
                C848780XBh.LIZ(c848900XBt, params);
                authorTagCell.LIZ = c848900XBt;
                return authorTagCell;
            }
        }, "author_tag");
        return c848910XBu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str;
        String str2;
        String str3;
        RelationLog.i("Social_Friends_MateApplyViewModel", "decorationList lazy init");
        List list = (List) MateApplicationSeparateDaysTitleSetting.LIZ.getValue();
        Pair[] pairArr = new Pair[3];
        if (list == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            str = "近七天";
        }
        pairArr[0] = TuplesKt.to("nearly_three_days", new C859010Xg8("nearly_three_days", str));
        if (list == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1)) == null) {
            str2 = "七天前";
        }
        pairArr[1] = TuplesKt.to("three_days_ago", new C859010Xg8("three_days_ago", str2));
        if (list == null || (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 2)) == null) {
            str3 = "半年前";
        }
        pairArr[2] = TuplesKt.to("half_year_ago", new C859010Xg8("half_year_ago", str3));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        if (!HomeSideBarServiceProxy.INSTANCE.enable()) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1bqx.getClass();
                PLog.LJFF("HomeProfileSideBarCombineExp", "env = false");
            }
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(C852470XPm.LIZIZ.LIZ(), "homepage_profile")) {
            return Boolean.TRUE;
        }
        boolean zLJIIIZ = C852320XOx.LJIIIZ();
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res = ");
        sb.append(zLJIIIZ);
        c1bqx2.LIZLLL("HomeProfileSideBarCombineExp", StringBuilderCache.release(sb));
        return Boolean.valueOf(zLJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        new WindowManagerGlobalUtil.ViewList(CollectionsKt__CollectionsKt.emptyList());
        boolean z = false;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]);
            Field mViewsField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mViews");
            Intrinsics.checkExpressionValueIsNotNull(mViewsField, "mViewsField");
            mViewsField.setAccessible(true);
            Field mLockField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mLock");
            Intrinsics.checkExpressionValueIsNotNull(mLockField, "mLockField");
            mLockField.setAccessible(true);
            Object lock = mLockField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Intrinsics.checkExpressionValueIsNotNull(lock, "lock");
            synchronized (lock) {
                Object obj = mViewsField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                if (obj != null) {
                    mViewsField.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new WindowManagerGlobalUtil.ViewList((ArrayList) obj));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<android.view.View> /* = java.util.ArrayList<android.view.View> */");
                }
            }
            C1243720iMR.LJ("WindowManagerGlobalUtil", "WindowManagerGlobalHookSuccess");
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.timonbase.ut.WindowManagerGlobalUtil$isHookSuccess$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("WindowManagerGlobalUtil", th, "WindowManagerGlobalHookFailed", MapsKt__MapsKt.emptyMap(), false);
        }
        Lazy lazy = WindowManagerGlobalUtil.LIZ;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        HashMap map = new HashMap();
        map.put(Integer.valueOf(DanmakuPriorityType.Bottom.getValue()), -100);
        map.put(Integer.valueOf(DanmakuPriorityType.Normal.getValue()), 0);
        map.put(Integer.valueOf(DanmakuPriorityType.Self.getValue()), Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        map.put(Integer.valueOf(DanmakuPriorityType.Official.getValue()), 100);
        map.put(Integer.valueOf(DanmakuPriorityType.Comment.getValue()), 0);
        map.put(Integer.valueOf(DanmakuPriorityType.Commercial.getValue()), 120);
        map.put(Integer.valueOf(DanmakuPriorityType.Ad.getValue()), 120);
        map.put(Integer.valueOf(DanmakuPriorityType.Author.getValue()), 90);
        DanmakuPriority[] danmakuPriorityArr = (DanmakuPriority[]) SettingsManager.getInstance().getValueSafely("danmaku_priority_configs", DanmakuPriority[].class, DanmakuPriorityConf.LIZ);
        if (danmakuPriorityArr != null) {
            for (DanmakuPriority danmakuPriority : danmakuPriorityArr) {
                map.put(Integer.valueOf(danmakuPriority.getType()), Integer.valueOf(danmakuPriority.getPriority()));
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String str;
        ConfigContentBean configContentBean = DanmakuConfigSaveUtil.LIZLLL;
        if (configContentBean != null) {
            String str2 = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(get$arr$(366), get$arr$(367));
            Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
            DanmakuConfig danmakuConfigLIZJ = C848010X8i.LIZJ(str2);
            if (danmakuConfigLIZJ != null) {
                InterfaceC830320Wax.LIZ.getClass();
                InterfaceC830320Wax interfaceC830320WaxLIZ = C830350Wb0.LIZ(danmakuConfigLIZJ);
                double dLJIIL = danmakuConfigLIZJ.LJII.LJ / interfaceC830320WaxLIZ.LJIIL();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str3 = "on";
                if (configContentBean.getSwitch()) {
                    str = "on";
                } else {
                    str = "off";
                }
                eventMapBuilderNewBuilder.appendParam("danmaku_switch_status", str);
                eventMapBuilderNewBuilder.appendParam("danmaku_switch_source", configContentBean.getSwitchFrom());
                eventMapBuilderNewBuilder.appendParam("speed_value", Double.valueOf(dLJIIL));
                eventMapBuilderNewBuilder.appendParam("area_value", configContentBean.getRegion());
                String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(danmakuConfigLIZJ.LJIIJ.LIZ / interfaceC830320WaxLIZ.LJJ())}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                eventMapBuilderNewBuilder.appendParam("size_value", str4);
                eventMapBuilderNewBuilder.appendParam("opacity_value", configContentBean.getOpacity());
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", 0);
                if (!configContentBean.getSmartModeSwitch()) {
                    str3 = "off";
                }
                eventMapBuilderNewBuilder.appendParam("danmaku_aiblock_switch_status", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_setting_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuPortraitConfig", "(Lcom/ss/android/ugc/aweme/feed/danmaku/model/bean/ConfigContentBean;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        int i;
        String str;
        Resources resources;
        Configuration configuration;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int i2 = -1;
        if (applicationContext != null && (resources = applicationContext.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            i = configuration.orientation;
        } else {
            i = -1;
        }
        if (i != TrackUtils.LIZIZ) {
            TrackUtils.LIZIZ = i;
            Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
            DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ("pad");
            InterfaceC830320Wax.LIZ.getClass();
            ConfigContentBean configContentBeanLJIIZILJ = C830350Wb0.LIZ(danmakuConfigLIZIZ).LJIIZILJ();
            InterfaceC830320Wax interfaceC830320WaxLIZ = C830350Wb0.LIZ(danmakuConfigLIZIZ);
            double dLJIIL = danmakuConfigLIZIZ.LJII.LJ / interfaceC830320WaxLIZ.LJIIL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = "on";
            if (configContentBeanLJIIZILJ.getSwitch()) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("danmaku_switch_status", str);
            eventMapBuilderNewBuilder.appendParam("danmaku_switch_source", configContentBeanLJIIZILJ.getSwitchFrom());
            eventMapBuilderNewBuilder.appendParam("speed_value", Double.valueOf(dLJIIL));
            eventMapBuilderNewBuilder.appendParam("area_value", configContentBeanLJIIZILJ.getRegion());
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(danmakuConfigLIZIZ.LJIIJ.LIZ / interfaceC830320WaxLIZ.LJJ())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            eventMapBuilderNewBuilder.appendParam("size_value", str3);
            eventMapBuilderNewBuilder.appendParam("opacity_value", configContentBeanLJIIZILJ.getOpacity());
            if (i != 1) {
                if (i == 2) {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", i2);
            if (!configContentBeanLJIIZILJ.getSmartModeSwitch()) {
                str2 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("danmaku_aiblock_switch_status", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_setting_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuSettingStatusForPad", "(I)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS318S0000000_20 aFLambdaS318S0000000_20) {
        String strLIZ;
        List<C840670Wre> listLIZIZ = ((C841570Wt6) SubtitleAndTranslationExp.LIZIZ.getValue()).LIZIZ();
        if (listLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10)), 16));
            for (C840670Wre c840670Wre : listLIZIZ) {
                if (c840670Wre.LIZIZ() == -1) {
                    if (!TextUtils.isEmpty(c840670Wre.LIZ())) {
                        strLIZ = c840670Wre.LIZ();
                    } else {
                        strLIZ = "视频原声语言";
                    }
                    c840670Wre.LIZLLL = strLIZ;
                } else {
                    C841570Wt6 c841570Wt6 = SubtitleAndTranslationExp.LIZ;
                    if (c840670Wre.LIZ() != null) {
                        Locale localeForLanguageTag = Locale.forLanguageTag(c840670Wre.LIZ());
                        Intrinsics.checkNotNull(localeForLanguageTag);
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String displayScript = localeForLanguageTag.getDisplayScript(locale);
                        if (!TextUtils.isEmpty(displayScript)) {
                            Intrinsics.checkNotNull(displayScript);
                        } else {
                            displayScript = localeForLanguageTag.getDisplayLanguage(locale);
                            Intrinsics.checkNotNullExpressionValue(displayScript, "getDisplayLanguage(...)");
                        }
                        c840670Wre.LIZJ = displayScript;
                        String displayScript2 = localeForLanguageTag.getDisplayScript(localeForLanguageTag);
                        if (!TextUtils.isEmpty(displayScript2)) {
                            Intrinsics.checkNotNull(displayScript2);
                        } else {
                            displayScript2 = localeForLanguageTag.getDisplayLanguage(localeForLanguageTag);
                            Intrinsics.checkNotNullExpressionValue(displayScript2, "getDisplayLanguage(...)");
                        }
                        c840670Wre.LIZLLL = displayScript2;
                    }
                }
                Pair pair = TuplesKt.to(Integer.valueOf(c840670Wre.LIZIZ()), c840670Wre);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$472(kotlin.jvm.internal.AFLambdaS318S0000000_20 r9) {
        /*
            com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew r0 = com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            java.lang.String r5 = r0.getCurrentJsbUrl()
            r8 = 0
            r7 = 1
            if (r5 == 0) goto L91
            int r0 = r5.length()
            if (r0 == 0) goto L91
            r0 = 0
        L18:
            java.lang.String r4 = "Timon_scenePageContainerNN"
            r3 = 0
            if (r0 != 0) goto L93
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LJIILL
            if (r0 == 0) goto L4e
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L4e
            java.util.Iterator r9 = r0.iterator()
        L2b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r6 = r9.next()
            r0 = r6
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L50
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L50
            goto L2b
        L4c:
            r6 = r3
            goto L69
        L4e:
            r2 = r3
            goto L73
        L50:
            java.util.Iterator r2 = r1.iterator()
        L54:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r5 == 0) goto L54
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r1, r8, r0, r3)
            if (r0 != r7) goto L54
        L69:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            if (r6 == 0) goto L4e
            java.lang.Object r2 = r6.getKey()
            java.lang.String r2 = (java.lang.String) r2
        L73:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "jsb scene: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", schema: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.d(r4, r0)
            if (r2 == 0) goto L93
            return r2
        L91:
            r0 = 1
            goto L18
        L93:
            java.lang.String r5 = com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "current page: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.d(r4, r0)
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LJIILJJIL
            if (r0 == 0) goto Ldb
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto Ldb
            java.util.Iterator r2 = r0.iterator()
        Lb8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf3
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto Lb8
        Ld1:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 == 0) goto Ldb
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
        Ldb:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "current scene: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.d(r4, r0)
            if (r3 != 0) goto Lf5
            java.lang.String r2 = "scene_main"
            return r2
        Lf3:
            r1 = r3
            goto Ld1
        Lf5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS318S0000000_20.invoke$472(kotlin.jvm.internal.AFLambdaS318S0000000_20):java.lang.Object");
    }
}
