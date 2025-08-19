package kotlin.jvm.internal;

import X.AbstractC2204171B8i;
import X.AnonymousClass0950;
import X.AnonymousClass0951;
import X.C01MI;
import X.C026S;
import X.C037Q;
import X.C083C;
import X.C084M;
import X.C087A;
import X.C087B;
import X.C087G;
import X.C087K;
import X.C087M;
import X.C087O;
import X.C08WX;
import X.C090D;
import X.C090F;
import X.C099B;
import X.C099M;
import X.C09GE;
import X.C09H3;
import X.C09KP;
import X.C0E5W;
import X.C0MZ4;
import X.C0SOF;
import X.C1039903vG;
import X.C1147020fqT;
import X.C1211300hW9;
import X.C1214130hai;
import X.C1311720k87;
import X.C1318960kJn;
import X.C1349660l7J;
import X.C1351905As;
import X.C15AS;
import X.C1621630sBy;
import X.C1676600tcd;
import X.C1690690tzM;
import X.C1740710vI2;
import X.C1831510xeU;
import X.C1965707gC;
import X.C1965807gD;
import X.C1970607gz;
import X.C1983007iz;
import X.C1986607jZ;
import X.C1989107jy;
import X.C1991707kO;
import X.C1991807kP;
import X.C1991907kQ;
import X.C1992007kR;
import X.C19929112rW;
import X.C1993007kb;
import X.C1994007kl;
import X.C1994407kp;
import X.C19BR;
import X.C1BW2;
import X.C1BW3;
import X.C2002407m7;
import X.C2003907mM;
import X.C2005207mZ;
import X.C20150213m5;
import X.C2016307oM;
import X.C2018107oe;
import X.C2018707ok;
import X.C2019007on;
import X.C2021507pC;
import X.C202516145v;
import X.C202517145w;
import X.C2025407pp;
import X.C20279914Gs;
import X.C2028607qL;
import X.C2032607qz;
import X.C2034007rD;
import X.C2036207rZ;
import X.C2041307sO;
import X.C2045907t8;
import X.C2047207tL;
import X.C2050507ts;
import X.C2050907tw;
import X.C2051007tx;
import X.C2051407u1;
import X.C2051507u2;
import X.C2051907u6;
import X.C2052907uG;
import X.C2054207uT;
import X.C2061807vh;
import X.C2061907vi;
import X.C2062207vl;
import X.C2062507vo;
import X.C2063007vt;
import X.C2063107vu;
import X.C2064007w3;
import X.C2064307w6;
import X.C2070207x3;
import X.C2075707xw;
import X.C2082107yy;
import X.C2082507z2;
import X.C2082607z3;
import X.C2083107z8;
import X.C21003084o;
import X.C21004084p;
import X.C21005084q;
import X.C21059086s;
import X.C2126208En;
import X.C21620319cc;
import X.C2165708Ts;
import X.C2258608mL;
import X.C2272408oZ;
import X.C2273208oh;
import X.C2294708sA;
import X.C2303108tW;
import X.C2304808tn;
import X.C2324208wv;
import X.C23466091h;
import X.C23560094x;
import X.C23561094y;
import X.C23562094z;
import X.C23569095g;
import X.C23592096d;
import X.C23618097d;
import X.C2371709Ay;
import X.C2375509Ck;
import X.C2377609Df;
import X.C2384909Ga;
import X.C2386909Gu;
import X.C2387909He;
import X.C603190NeU;
import X.C817760Vvn;
import X.C850710XIs;
import X.InterfaceC2386409Gp;
import Y.ACListenerS18S0200000_4;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.AnnieSchemaItem;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_ASYNC_LOG_SETTING;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_DETAIL_LOG_FILTER;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_FILTER_CONFIG;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_FILTER_CONFIG_V2;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING;
import com.bytedance.android.live.commonui.LIVE_STRATEGY_SDK_ENABLE;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_LIVE_PANEL_CONFIG;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_impl.paidlive.util.preload.PaidEntBillNetClient;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconExp;
import com.bytedance.android.xr.business.ab.XrDowngradeVideoStreamReceiverExp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.RebootMiscDowngradeSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopWidgetAdaptiveLayoutAB;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterBizFrameConfig;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.aweme.groupon.guesslike.router.ChannelConfig;
import com.bytedance.locallife.aweme.groupon.guesslike.router.GuessLikeJoinUpSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.scene.Scene;
import com.common.utils.UExKt;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.constants.CommonConstants;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.AdSlideDegreeOpt;
import com.ss.android.ugc.aweme.ab.PagerSlideSizeChangeExp;
import com.ss.android.ugc.aweme.ab.SifPageRemainedConfigAb;
import com.ss.android.ugc.aweme.ab.SlideDegreeOpt;
import com.ss.android.ugc.aweme.ab.SlideDegreePortraitOpt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlideBoostCpuExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyFeedDualVideoTypeIconSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.VideoTypeIconConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.refresh.experiment.NearbyByteSyncRefreshSettings;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeAPI;
import com.ss.android.ugc.aweme.challenge.model.SearchChallenge;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.FilterWidget;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.image.ECImageDynamicHostsOptConfigExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.hybrid.jsb.MallImagePrefetchMethod$prefetchImage$1;
import com.ss.android.ugc.aweme.commercialize.abtest.AdJumpIMTimeCostOptimizeAb;
import com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt;
import com.ss.android.ugc.aweme.commercialize.setting.SendTrackUnifyOptExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.utils.RelationCoroutineTools;
import com.ss.android.ugc.aweme.compliance.common.config.ComplianceSettingsApiMonitorSettings;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlConfig;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveActionsAB;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiLoadingSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiUpdateSetting;
import com.ss.android.ugc.aweme.enterprise.downloadlist.network.CertificateTaskService;
import com.ss.android.ugc.aweme.exp.CopyRightLVideoMidAdsExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LivePreviewAdScrollAngleOpt;
import com.ss.android.ugc.aweme.experiment.LivePreviewAdSearchAngleOpt;
import com.ss.android.ugc.aweme.experiment.LivePreviewAdSlideParamsOpt;
import com.ss.android.ugc.aweme.experiment.LivePreviewSlideParamsOpt;
import com.ss.android.ugc.aweme.experiment.LiveShareRedPacketTitleExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.experiment.ViewPagerSlideVelocityOpt;
import com.ss.android.ugc.aweme.face2face.v2.FavoriteListApi;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedPastMemoryExperiment;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.RealSplashListenerProxy;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoOptType;
import com.ss.android.ugc.aweme.feed.experiment.FixDeleteUnSelectedBug;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.experiment.MixSlideOptConfigSettings;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.network.FeedPaidLongVideoApi;
import com.ss.android.ugc.aweme.feed.llm.api.LLMRecommendWordApi;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedVideoTitleEventExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceNewEntranceExperiment;
import com.ss.android.ugc.aweme.feed.panel.TabChangeType;
import com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStopWhiteList;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentPerfOptBlackList;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentPerfOptPageAB;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.CastLongVideoPlusApi;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feelgood.client.IRecommendFeedbackSubmitApi;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeBottomTabNitaView;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeTopTabNitaView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeBgJumpExp;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelAddSearchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImActionBarMiniSchemaSetting;
import com.ss.android.ugc.aweme.im.abtest.ShareSingleNoSupportMsgConfigExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi;
import com.ss.android.ugc.aweme.im.group.impl.common.exp.AddGroupShieldToastSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ImIncentiveChatStatusConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishV2ConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImImageViewExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectAndroid15AdapterSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAICannotShowMsgSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRemindOpenPushTipHintSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMThreadSessionInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCheckPicSizeSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImImageViewOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRecGroupLeaveSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.NoticeReplaceIconSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareApi;
import com.ss.android.ugc.aweme.im.sdk.share.utils.IMSharePanelRemoveApi;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMSPetElfAdapterFoldPadDeviceSettings;
import com.ss.android.ugc.aweme.im.streak.pet.settings.PetElfAdapterFoldPadDeviceConfig;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.juggle.ab.FeedHorizontalColouringOptAB;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.experiments.LivePreviewScrollableAngleOpt;
import com.ss.android.ugc.aweme.location.permission.PermissionCheckConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.LongerVideoLandscapeServiceImpl;
import com.ss.android.ugc.aweme.longervideo.landscape.LongerVideoMobServiceImpl;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper;
import com.ss.android.ugc.aweme.longervideo.landscape.entrance.LandscapeEntranceModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAutoRotateOpenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeChapterPanelExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeExitPauseExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeMobService;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoRelateFixSetting;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterTabAutoPlayBugFixExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterSettingExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.LvTheaterSettingData;
import com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideApi;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import com.ss.android.ugc.aweme.lvideo.theater.newui.utils.TheaterRecommendFilterUtil;
import com.ss.android.ugc.aweme.lvideo.theater.preload.PreloadApi;
import com.ss.android.ugc.aweme.main.experiment.TopUnselectedTitleGrayConfig;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongEventLoggerHelper;
import com.ss.android.ugc.aweme.mute.api.AudioFocusManageBugfixSwitchSettings;
import com.ss.android.ugc.aweme.network.RVSearchOpenApi;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadPageLoadMobDelegateSamplingExperiment;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitSettings;
import com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockAPI;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadAPI;
import com.ss.android.ugc.aweme.payment.popup.PlayletPopupApi;
import com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseAPI;
import com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabOptimizeStrategySetting;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiViewServiceImpl;
import com.ss.android.ugc.aweme.poi.common.optimization.libra.EnableGeckoRequestVersionExperiment;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecorationLinear;
import com.ss.android.ugc.aweme.profile.experiment.OtherProfilePredictOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPadAutoColumnNumExp;
import com.ss.android.ugc.aweme.search.op.standard.SearchVideoListRequest;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchBorderAnimConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.LongVideoPlayerCoreFixConfig;
import com.ss.android.ugc.aweme.setting.LongVideoPlayerCoreFixSetting;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.settings.SearchABTabSwitchConfig;
import com.ss.android.ugc.aweme.settings.SearchABTabSwitchSettings;
import com.ss.android.ugc.aweme.settings.SweepCrashSettings;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.RecordTabDefaultConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsRecordTabConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenCleanModeControlPresenter;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenPinchCleanPresenter;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.back.TeenDetailFeedBackUIModule;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.left.TeenDetailFeedMineWorkLeftUIModule;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.right.TeenDetailFeedMineWorkRightUIModule;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthApi;
import com.ss.android.ugc.flow.impl.net.IAwemeHttpConnection;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.OneClickFilmSlidePreloadCount;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceMainSwitch;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharDirectionality;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class AFLambdaS300S0000000_4 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(1037);
    public final int $t;

    public static AFLambdaS300S0000000_4 get$arr$(int i) {
        AFLambdaS300S0000000_4 aFLambdaS300S0000000_4 = (AFLambdaS300S0000000_4) arr$.get(i);
        if (aFLambdaS300S0000000_4 != null) {
            return aFLambdaS300S0000000_4;
        }
        arr$.compareAndSet(i, null, new AFLambdaS300S0000000_4(i));
        return (AFLambdaS300S0000000_4) arr$.get(i);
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
            case 931:
                return invoke$931(this);
            case 932:
                return invoke$932(this);
            case 933:
                return invoke$933(this);
            case 934:
                return invoke$934(this);
            case 935:
                return invoke$935(this);
            case 936:
                return invoke$936(this);
            case 937:
                return invoke$937(this);
            case 938:
                return invoke$938(this);
            case 939:
                return invoke$939(this);
            case 940:
                return invoke$940(this);
            case 941:
                return invoke$941(this);
            case 942:
                return invoke$942(this);
            case 943:
                return invoke$943(this);
            case 944:
                return invoke$944(this);
            case 945:
                return invoke$945(this);
            case 946:
                return invoke$946(this);
            case 947:
                return invoke$947(this);
            case 948:
                return invoke$948(this);
            case 949:
                return invoke$949(this);
            case 950:
                return invoke$950(this);
            case 951:
                return invoke$951(this);
            case 952:
                return invoke$952(this);
            case 953:
                return invoke$953(this);
            case 954:
                return invoke$954(this);
            case 955:
                return invoke$955(this);
            case 956:
                return invoke$956(this);
            case 957:
                return invoke$957(this);
            case 958:
                return invoke$958(this);
            case 959:
                return invoke$959(this);
            case 960:
                return invoke$960(this);
            case 961:
                return invoke$961(this);
            case 962:
                return invoke$962(this);
            case 963:
                return invoke$963(this);
            case 964:
                return invoke$964(this);
            case 965:
                return invoke$965(this);
            case 966:
                return invoke$966(this);
            case 967:
                return invoke$967(this);
            case 968:
                return invoke$968(this);
            case 969:
                return invoke$969(this);
            case 970:
                return invoke$970(this);
            case 971:
                return invoke$971(this);
            case 972:
                return invoke$972(this);
            case 973:
                return invoke$973(this);
            case 974:
                return invoke$974(this);
            case 975:
                return invoke$975(this);
            case 976:
                return invoke$976(this);
            case 977:
                return invoke$977(this);
            case 978:
                return invoke$978(this);
            case 979:
                return invoke$979(this);
            case 980:
                return invoke$980(this);
            case 981:
                return invoke$981(this);
            case 982:
                return invoke$982(this);
            case 983:
                return invoke$983(this);
            case 984:
                return invoke$984(this);
            case 985:
                return invoke$985(this);
            case 986:
                return invoke$986(this);
            case 987:
                return invoke$987(this);
            case 988:
                return invoke$988(this);
            case 989:
                return invoke$989(this);
            case 990:
                return invoke$990(this);
            case 991:
                return invoke$991(this);
            case 992:
                return invoke$992(this);
            case 993:
                return invoke$993(this);
            case 994:
                return invoke$994(this);
            case 995:
                return invoke$995(this);
            case 996:
                return invoke$996(this);
            case 997:
                return invoke$997(this);
            case 998:
                return invoke$998(this);
            case 999:
                return invoke$999(this);
            case 1000:
                return invoke$1000(this);
            case 1001:
                return invoke$1001(this);
            case 1002:
                return invoke$1002(this);
            case 1003:
                return invoke$1003(this);
            case 1004:
                return invoke$1004(this);
            case 1005:
                return invoke$1005(this);
            case 1006:
                return invoke$1006(this);
            case 1007:
                return invoke$1007(this);
            case 1008:
                return invoke$1008(this);
            case 1009:
                return invoke$1009(this);
            case 1010:
                return invoke$1010(this);
            case 1011:
                return invoke$1011(this);
            case 1012:
                return invoke$1012(this);
            case 1013:
                return invoke$1013(this);
            case 1014:
                return invoke$1014(this);
            case 1015:
                return invoke$1015(this);
            case 1016:
                return invoke$1016(this);
            case 1017:
                return invoke$1017(this);
            case 1018:
                return invoke$1018(this);
            case 1019:
                return invoke$1019(this);
            case 1020:
                return invoke$1020(this);
            case 1021:
                return invoke$1021(this);
            case 1022:
                return invoke$1022(this);
            case 1023:
                return invoke$1023(this);
            case 1024:
                return invoke$1024(this);
            case 1025:
                return invoke$1025(this);
            case 1026:
                return invoke$1026(this);
            case 1027:
                return invoke$1027(this);
            case 1028:
                return invoke$1028(this);
            case 1029:
                return invoke$1029(this);
            case 1030:
                return invoke$1030(this);
            case 1031:
                return invoke$1031(this);
            case 1032:
                return invoke$1032(this);
            case 1033:
                return invoke$1033(this);
            case 1034:
                return invoke$1034(this);
            case 1035:
                return invoke$1035(this);
            case 1036:
                return invoke$1036(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1006(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return IAwemeHttpConnection.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C1986607jZ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Executor() { // from class: X.07ug
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable command) {
                TransmitHandler transmitHandler = HorizonExecutors.LIZ;
                Intrinsics.checkNotNullExpressionValue(command, "command");
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    command.run();
                } else {
                    HorizonExecutors.LIZ.post(command);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C09H3.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C19BR() { // from class: X.08le
            @Override // X.C19BR
            public final void onViewPagerTouchEvent(MotionEvent motionEvent) {
                Integer numValueOf;
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                    numValueOf.intValue();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS300S0000000_4(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1000(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1001(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1002(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1004(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C2041307sO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1005(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        FlowAwemeAuthApi.Companion companion = FlowAwemeAuthApi.Companion.LIZ;
        return FlowAwemeAuthApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1009(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1010(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1011(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1012(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1013(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1015(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1016(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1017(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1018(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1019(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1020(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1021(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1022(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1023(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1024(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1025(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1026(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1027(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1031(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1032(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("app_widget_keva_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C23561094y(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("bg_play_back_mode_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new BaseAdapter<SearchChallenge>() { // from class: X.08ke
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Context context;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                } else {
                    context = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d064d, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2248208kf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C2248208kf c2248208kf;
                String challengeProfileUrl;
                String challengeName;
                SearchChallenge searchChallenge = (SearchChallenge) this.mItems.get(i);
                Long lValueOf = null;
                if ((viewHolder instanceof C2248208kf) && (c2248208kf = (C2248208kf) viewHolder) != null) {
                    Intrinsics.checkNotNull(searchChallenge);
                    Intrinsics.checkNotNullParameter(searchChallenge, "searchChallenge");
                    Challenge challengeLIZ = searchChallenge.LIZ();
                    if (challengeLIZ == null || (challengeProfileUrl = challengeLIZ.getChallengeProfileUrl()) == null) {
                        challengeProfileUrl = "";
                    }
                    if (!TextUtils.isEmpty(challengeProfileUrl)) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(challengeProfileUrl);
                        lightenImageRequestBuilderLoad.into(c2248208kf.b);
                        lightenImageRequestBuilderLoad.display();
                    }
                    DmtTextView dmtTextView = c2248208kf.c;
                    if (dmtTextView != null) {
                        Context context = c2248208kf.a.getContext();
                        Object[] objArr = new Object[1];
                        if (challengeLIZ != null) {
                            challengeName = challengeLIZ.getChallengeName();
                        } else {
                            challengeName = null;
                        }
                        objArr[0] = challengeName;
                        dmtTextView.setText(context.getString(R.string.__res_0x7f111095, objArr));
                    }
                    DmtTextView dmtTextView2 = c2248208kf.d;
                    if (dmtTextView2 != null) {
                        Context context2 = c2248208kf.itemView.getContext();
                        Object[] objArr2 = new Object[1];
                        if (challengeLIZ != null) {
                            lValueOf = Long.valueOf(challengeLIZ.getDisplayCount());
                        }
                        objArr2[0] = C1HGI.LIZ(C0G0D.LJII(lValueOf));
                        dmtTextView2.setText(context2.getString(R.string.__res_0x7f111124, objArr2));
                    }
                    if (challengeLIZ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2248208kf.itemView, new ACListenerS18S0200000_4(c2248208kf, challengeLIZ, 95));
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new FilterWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C2258608mL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SearchAdPerfMeasureUtilsKt.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("undisplay_ad_keva_name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C23569095g(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C083C c083c = SmallEmojiLoadingSetting.LIZ;
        return SmallEmojiLoadingSetting.LJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C083C c083c = SmallEmojiLoadingSetting.LIZ;
        return SmallEmojiLoadingSetting.LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C083C c083c = SmallEmojiLoadingSetting.LIZ;
        return SmallEmojiLoadingSetting.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Scene() { // from class: X.090L
            @Override // com.bytedance.scene.Scene
            public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(container, "container");
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View view = new View(context) { // from class: X.090K
                    public final Paint a;
                    public final int b;
                    public final PorterDuffXfermode c;
                    public final int d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = new Paint(1);
                        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#660B0B0A");
                        this.c = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
                        this.d = (((int) C677640QbH.LIZIZ(49)) - StatusBarUtil.getStatusBarHeight()) / 2;
                        setLayerType(1, null);
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.express.AvatarPhotoShaderView", "com_ss_android_ugc_aweme_familiar_express_AvatarPhotoShaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.view.View
                    public final void onDraw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        float f = 2;
                        canvas.drawCircle(getWidth() / f, Math.max(0, getHeight() - this.d) / f, Math.min(getWidth(), getHeight()) / f, this.a);
                        this.a.setColor(this.b);
                        this.a.setXfermode(this.c);
                        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
                        this.a.setXfermode(null);
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                return view;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("danmaku_vertical_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new AbstractC2204171B8i() { // from class: X.098K
            /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[PHI: r2
              0x0022: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:13:0x0020, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC2204171B8i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "aweme"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    android.view.View r4 = r5.getRootView()
                    boolean r0 = r4 instanceof android.widget.TextView
                    if (r0 == 0) goto L63
                    android.widget.TextView r4 = (android.widget.TextView) r4
                    if (r4 == 0) goto L63
                    com.ss.ugc.aweme.LVideoBriefStruct r1 = r6.lvideoBrief
                    java.lang.String r3 = ""
                    if (r1 == 0) goto L1f
                    com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
                    if (r0 == 0) goto L1f
                    java.lang.String r2 = r0.title
                    if (r2 != 0) goto L22
                L1f:
                    r2 = r3
                    if (r1 == 0) goto L2b
                L22:
                    com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
                    if (r0 == 0) goto L2b
                    java.lang.String r0 = r0.languageInfo
                    if (r0 == 0) goto L2b
                    r3 = r0
                L2b:
                    boolean r0 = android.text.TextUtils.isEmpty(r3)
                    if (r0 != 0) goto L49
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r2)
                    r0 = 40
                    r1.append(r0)
                    r1.append(r3)
                    r0 = 41
                    r1.append(r0)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                L49:
                    r4.setText(r2)
                    r0 = 2
                    r4.setMaxLines(r0)
                    r0 = 1096810496(0x41600000, float:14.0)
                    r4.setTextSize(r0)
                    X.09Ah r0 = X.C2369521HiV.LIZJ
                    int r0 = r0.LIZJ()
                    r4.setTextColor(r0)
                    android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
                    r4.setEllipsize(r0)
                L63:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C098K.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new AbstractC2204171B8i() { // from class: X.09G3
            @Override // X.AbstractC2204171B8i
            public final void onCardDisplay(CardContextState contextState) {
                Intrinsics.checkNotNullParameter(contextState, "contextState");
                super.onCardDisplay(contextState);
                Aweme aweme = getAweme();
                if (aweme != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("series_id", aweme.getSeriesId());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("series_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.playlet.DPPPlayletTitlePresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.playlet.DPPPlayletTitlePresenter", "mobCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
            }

            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                TextView textView;
                String str;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                View rootView = getRootView();
                if ((rootView instanceof TextView) && (textView = (TextView) rootView) != null) {
                    SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                    if (seriesStructV2 == null || (str = seriesStructV2.seriesName) == null) {
                        str = "";
                    }
                    textView.setText(str);
                    textView.setMaxLines(1);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(C2369521HiV.LIZJ.LIZJ());
                    synchronized (C1692760u2h.LIZ()) {
                    }
                    textView.setTypeface(null);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("feed_player_ctrl_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CleanModeServiceImpl.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CleanModeServiceImpl.LJJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LoadPluginScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LoadPluginScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LoadPluginScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new RecyclerView.ItemDecoration() { // from class: X.08m6
            public final int a = UExKt.LIZIZ(6);
            public final int b = UExKt.LIZIZ(7);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                super.getItemOffsets(outRect, i, parent);
                int i2 = i % 3;
                if (i2 != 0) {
                    if (i2 != 2) {
                        int i3 = this.a;
                        outRect.left = i3;
                        outRect.right = i3;
                        return;
                    } else {
                        outRect.left = this.a;
                        outRect.right = this.b;
                        return;
                    }
                }
                outRect.left = this.b;
                outRect.right = this.a;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C20150213m5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("longer_video_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return ICastService.LIZ.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new RenamedLruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C1318960kJn() { // from class: X.0kJs
            @Override // X.C1318960kJn, X.InterfaceC1689720txn
            public final void LJJIJIIJI(String str, HashMap map, boolean z) {
                Intrinsics.checkNotNullParameter(map, "map");
                super.LJJIJIIJI(str, map, z);
                map.put("is_landscape_status_quality", 1);
            }

            @Override // X.C1318960kJn, X.InterfaceC1689720txn
            public final void LJJIJL(String str, HashMap map, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(map, "map");
                super.LJJIJL(str, map, jSONObject);
                map.put("is_landscape_status_end", 1);
                C1670630tT0.LIZ.getClass();
                if (C1670630tT0.LIZIZ > 0 || C1670630tT0.LIZJ > 0) {
                    map.put("fullscreen_enter_cnt", Integer.valueOf(C1670630tT0.LIZIZ));
                    map.put("fullscreen_exit_cnt", Integer.valueOf(C1670630tT0.LIZJ));
                    C1670630tT0.LIZIZ = 0;
                    C1670630tT0.LIZJ = 0;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new RenamedLruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LongerVideoLandscapeServiceImpl.LJIILL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("lvtheater_revisit_record");
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C202516145v(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C202517145w();
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new InterfaceC2386409Gp<C1214130hai, SearchAwemeFeedList>() { // from class: X.0hag
            public int LIZ;
            public String LIZIZ = "";
            public Integer LIZJ = 10;

            @Override // X.InterfaceC2386409Gp
            public final void LIZ() {
            }

            @Override // X.InterfaceC2386409Gp
            public final Object loadMore(Continuation<? super SearchAwemeFeedList> continuation) {
                int iIntValue;
                int iIntValue2;
                String string;
                List<Aweme> awemeList;
                C1214120hah c1214120hah = RVListPreloadManager.LIZJ;
                String key = this.LIZIZ;
                c1214120hah.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Integer num = c1214120hah.LIZIZ.get(key);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                SearchVideoListRequest searchVideoListRequest = new SearchVideoListRequest(this.LIZIZ);
                searchVideoListRequest.LJJIL(iIntValue);
                Integer num2 = this.LIZJ;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 10;
                }
                searchVideoListRequest.LJIILL(iIntValue2);
                RVSearchOpenApi.LIZ.getClass();
                SearchAwemeFeedList searchAwemeFeedListLIZIZ = RVSearchOpenApi.Companion.LIZIZ(searchVideoListRequest);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchVideoDataSource loadMore offset: ");
                sb.append(((Number) searchVideoListRequest.LIZLLL.getValue(searchVideoListRequest, SearchVideoListRequest.LJIJ[0])).intValue());
                sb.append(": search word: ");
                sb.append(this.LIZIZ);
                sb.append(", res: ");
                if (searchAwemeFeedListLIZIZ != null && (awemeList = searchAwemeFeedListLIZIZ.getAwemeList()) != null) {
                    string = awemeList.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                StringBuilderCache.release(sb);
                if (searchAwemeFeedListLIZIZ != null) {
                    c1214120hah.LIZ(this.LIZIZ, searchAwemeFeedListLIZIZ);
                    String key2 = this.LIZIZ;
                    int cursor = searchAwemeFeedListLIZIZ.getCursor();
                    Intrinsics.checkNotNullParameter(key2, "key");
                    c1214120hah.LIZIZ.put(key2, Integer.valueOf(cursor));
                }
                return searchAwemeFeedListLIZIZ;
            }

            @Override // X.InterfaceC2386409Gp
            public final Object LIZIZ(C1214130hai c1214130hai, Continuation<? super SearchAwemeFeedList> continuation) {
                int iIntValue;
                SearchAwemeFeedList searchAwemeFeedListLIZIZ;
                SearchAwemeFeedList searchAwemeFeedList;
                List<Aweme> awemeList;
                C1214130hai c1214130hai2 = c1214130hai;
                this.LIZIZ = c1214130hai2.LIZJ;
                this.LIZ = c1214130hai2.LIZ;
                this.LIZJ = Boxing.boxInt(c1214130hai2.LIZIZ);
                C1214120hah c1214120hah = RVListPreloadManager.LIZJ;
                String key = this.LIZIZ;
                c1214120hah.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                boolean z = false;
                if (c1214120hah.LIZ.containsKey(key) && (searchAwemeFeedList = c1214120hah.LIZ.get(key)) != null && (awemeList = searchAwemeFeedList.getAwemeList()) != null && !awemeList.isEmpty()) {
                    z = true;
                }
                List<Aweme> awemeList2 = null;
                if (z) {
                    String key2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    searchAwemeFeedListLIZIZ = c1214120hah.LIZ.get(key2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SearchVideoDataSource refresh cache: search word: ");
                    sb.append(this.LIZIZ);
                    sb.append(", res: ");
                    if (searchAwemeFeedListLIZIZ != null) {
                        awemeList2 = searchAwemeFeedListLIZIZ.getAwemeList();
                    }
                    sb.append(awemeList2);
                    StringBuilderCache.release(sb);
                } else {
                    SearchVideoListRequest searchVideoListRequest = new SearchVideoListRequest(c1214130hai2.LIZJ);
                    Integer num = this.LIZJ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 10;
                    }
                    searchVideoListRequest.LJIILL(iIntValue);
                    searchVideoListRequest.LJJIL(this.LIZ);
                    RVSearchOpenApi.LIZ.getClass();
                    searchAwemeFeedListLIZIZ = RVSearchOpenApi.Companion.LIZIZ(searchVideoListRequest);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchVideoDataSource refresh: search word: ");
                    sb2.append(this.LIZIZ);
                    sb2.append(", res: ");
                    if (searchAwemeFeedListLIZIZ != null) {
                        awemeList2 = searchAwemeFeedListLIZIZ.getAwemeList();
                    }
                    sb2.append(awemeList2);
                    StringBuilderCache.release(sb2);
                    if (searchAwemeFeedListLIZIZ != null) {
                        c1214120hah.LIZ(this.LIZIZ, searchAwemeFeedListLIZIZ);
                        String key3 = this.LIZIZ;
                        int cursor = searchAwemeFeedListLIZIZ.getCursor();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        c1214120hah.LIZIZ.put(key3, Integer.valueOf(cursor));
                        return searchAwemeFeedListLIZIZ;
                    }
                }
                return searchAwemeFeedListLIZIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new FullSongEventLoggerHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C20279914Gs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C2075707xw(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new AmeDecorationLinear();
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return PadPIPServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$880(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$881(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$882(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$883(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$884(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$885(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$898(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$900(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$901(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$902(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$903(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$904(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$905(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$906(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$907(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$908(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$909(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$912(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$913(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$914(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$916(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$917(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$918(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$919(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$920(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$922(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Object() { // from class: X.07wN
            public final String LIZ = "default";

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InfiniDefaultBottomBarStates:%s", this.LIZ);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2066007wN)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C2066007wN) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$929(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$930(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$934(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$940(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$942(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$943(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C2061907vi.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$948(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Keva.getRepo("effect_designer_rework");
    }

    public static /* bridge */ /* synthetic */ Object invoke$950(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new TeenCleanModeControlPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$951(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new C2272408oZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$952(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$953(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$954(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$955(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new TeenDetailFeedBackUIModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$956(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new TeenDetailFeedMineWorkLeftUIModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$957(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new TeenDetailFeedMineWorkRightUIModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$958(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$959(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$964(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new Object() { // from class: X.07wO
            public final String LIZ = "default";

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InfiniDefaultBottomBarStates:%s", this.LIZ);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2066107wO)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C2066107wO) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$965(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$966(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$967(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$972(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$973(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$976(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$977(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$978(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$983(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$987(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$988(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$989(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$990(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$991(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$992(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$993(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$994(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$995(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new MutableLiveData("related");
    }

    public static /* bridge */ /* synthetic */ Object invoke$996(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$997(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new QLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1034(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UtilsKt$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1035(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainTaskScheduler$sHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SDKConversationNotLoadBugFixer$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TempoScroll$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DrawablePainterKt$MAIN_HANDLER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadUtils$sHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultPreloadManagerProvider$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TempoScroll$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CastServiceHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SceneExtensionsKt$HANDLER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(MixSlideOptConfigSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(MixSlideOptConfigSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.0812
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(8.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(8.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(8.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return AccountProxyService.userService().getCurUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_SDK_ENABLE.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_ai_merge_avatar_jump", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_DETAIL_LOG_FILTER.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mallImagePrefetch", new BaseStatelessMethod<C01MI, Object>() { // from class: X.08wC
            static {
                new Object() { // from class: X.08wD
                };
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(C01MI c01mi, CallContext context) {
                C01MI params = c01mi;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MallImagePrefetchMethod$prefetchImage$1(params, null), 3, null);
                return null;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FastTimeManagerRemindHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_FILTER_CONFIG.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_FILTER_CONFIG_V2.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LIVE_STRATEGY_ASYNC_LOG_SETTING.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XEmojiGenerateHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (CertificateTaskService) C1039903vG.LIZ(CertificateTaskService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.080P
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return LiveConfigSettingKeysCollection$LIVE_GAME_LIVE_PANEL_CONFIG.INSTANCE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.07z6
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DLiteFeedCacheStateManager$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.07zx
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        return iDanmakuServiceLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.07zg
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("optimize_fakeloading_logic", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentPreloadHelper$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.080k
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(PoiServiceImpl.LLJJJJLIIL().LJIJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewScalingProxyPresenter$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.0822
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(12.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewScalingProxyPresenter$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082A
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.081y
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FollowThreadUtil$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082G
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082N
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PS_OPERATE_PANEL_ALL_TYPE
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082J
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082B
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QuestionHandler$uiHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.07zP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082E
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Float.valueOf(UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IMProxy.get().getExperimentService().LJJIJ();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IMProxy.get().getExperimentService().LJJIJIIJIL();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsJVMKt.listOf(51);
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return C2083107z8.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.07zG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 330.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new SettingKey<Boolean>() { // from class: X.082i
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (OutShareApi) C1831510xeU.LIZ(OutShareApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int i = JxVideoHolderDiffStructExp.LIZ;
        int i2 = JxVideoHolderDiffStructExp.LIZ;
        if (i2 == -1) {
            i2 = 1;
        }
        return Integer.valueOf(i2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oU9] */
    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return new PaidEntBillNetClient(new RetrofitProvider() { // from class: X.0oU9
            @Override // com.bytedance.android.live.network.impl.utils.RetrofitProvider, com.bytedance.android.live.IRetrofitProvider
            public final Retrofit getRetrofitInstance() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("aweme.snssdk.com");
                sb.append('/');
                Retrofit retrofitInstance = getRetrofitInstance(StringBuilderCache.release(sb), false);
                Intrinsics.checkNotNullExpressionValue(retrofitInstance, "getRetrofitInstance(...)");
                return retrofitInstance;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(LargeFontModeService.LIZ().isElderModeEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("landscape_collect_for_lv", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return ICastService.LIZ.getInstance().getViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ILAAlbumAggregateRepo.LIZ.getClass();
        return FlowKt.asSharedFlow(ILAAlbumAggregateRepo.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ILAAlbumAggregateRepo.LIZ.getClass();
        return FlowKt.asSharedFlow(ILAAlbumAggregateRepo.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DataChecker$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("verified_paid_video_duration_min", 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayablePreRenderManager$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(PandaViewUtils.LJIIL(10.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OrderUIDebugClientHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(-UnitUtils.dp2px(100.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("rec_user_impression_report_rate_interval", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SchoolMobCheckPointHelper$mCheckPointLogHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(C1211300hW9.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Float.valueOf(LargeFontModeService.LIZ().getCurrentFontScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$886(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(50.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$887(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(80.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$899(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$915(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return ToolsRecordTabConfig.LIZ().getTabDotShow();
    }

    public static /* bridge */ /* synthetic */ Object invoke$925(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3444444"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$926(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$938(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(new ArrayList());
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$939(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(new ArrayList());
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$944(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(15.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$945(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(38.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$946(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(UnitUtils.dp2px(56.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$974(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$975(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultPreloadManagerProvider$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$980(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"综合排序", "发布时间"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$982(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"综合排序", "最新发布", "最多点赞"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DebugToastUtils$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$999(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        long jLongValue;
        Long lLIZJ;
        C2082607z3 c2082607z3LIZ = C099B.LIZ();
        if (c2082607z3LIZ != null && (lLIZJ = c2082607z3LIZ.LIZJ()) != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 3600000;
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1003(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_tab_fold_top_scroll_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1008(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1014(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1028(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new AnonymousClass0951(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1029(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2025407pp c2025407pp = EnhanceMainSwitch.LIZ;
        C2025407pp c2025407pp2 = (C2025407pp) settingsManager.getValueSafely("lite_pendant_v2_off", C2025407pp.class, c2025407pp);
        if (c2025407pp2 == null) {
            C2025407pp c2025407pp3 = EnhanceMainSwitch.LIZ;
            return c2025407pp;
        }
        return c2025407pp2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1033(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStrokeWidth(C0SOF.LIZJ() * 2.0f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C21059086s c21059086s = RebootMiscDowngradeSettings.LIZ;
        C21059086s c21059086s2 = (C21059086s) settingsManager.getValueSafely("im_reboot_misc_downgrade_settings", C21059086s.class, c21059086s);
        if (c21059086s2 != null) {
            return c21059086s2;
        }
        return c21059086s;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2063007vt c2063007vt = C2063107vu.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2063007vt c2063007vt2 = C2063107vu.LIZ;
        C2063007vt c2063007vt3 = (C2063007vt) settingsManager.getValueSafely("file_provider_govern_config", C2063007vt.class, c2063007vt2);
        if (c2063007vt3 != null) {
            return c2063007vt3;
        }
        return c2063007vt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAlpha(89);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Float.valueOf(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRealSplashListener.class, false);
        if (serviceFromMap != null) {
            return (IRealSplashListener) serviceFromMap;
        }
        return RealSplashListenerProxy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2016307oM c2016307oM = HangoutDesktopWidgetAdaptiveLayoutAB.LIZ;
        C2016307oM c2016307oM2 = (C2016307oM) aBManager.getValueSafely(true, "AWEHangoutDesktopWidgetAdaptiveLayout", 31744, C2016307oM.class, c2016307oM);
        if (c2016307oM2 == null) {
            C2016307oM c2016307oM3 = HangoutDesktopWidgetAdaptiveLayoutAB.LIZ;
            return c2016307oM;
        }
        return c2016307oM2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2064007w3 c2064007w3 = HunterBizFrameConfig.LIZ;
        C2064007w3 c2064007w32 = (C2064007w3) aBManager.getValueSafely(true, "hunter_biz_frame_config", 31744, C2064007w3.class, c2064007w3);
        if (c2064007w32 != null) {
            return c2064007w32;
        }
        return c2064007w3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ChannelConfig channelConfig = GuessLikeJoinUpSetting.LIZ;
        ChannelConfig channelConfig2 = (ChannelConfig) settingsManager.getValueSafely("guess_like_saas_join_up_setting", ChannelConfig.class, channelConfig);
        if (channelConfig2 != null) {
            return channelConfig2;
        }
        return channelConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zAreEqual;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Boolean bool = Boolean.TRUE;
            zAreEqual = Intrinsics.areEqual(liveService.getLiveSettingValue("live_crad_fresh_enable_preview", bool), bool);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LIZIZ(4));
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1728053248);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C087A[] c087aArr = AdSlideDegreeOpt.LIZ;
        C087A[] c087aArr2 = (C087A[]) aBManager.getValueSafely(true, "ad_slide_degree_opt", 31744, C087A[].class, c087aArr);
        if (c087aArr2 != null) {
            return c087aArr2;
        }
        return c087aArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_ad_slide_exp_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C1965707gC c1965707gC = (C1965707gC) ABManager.getInstance().getValueSafely(true, "pager_slide_size_change", 31744, C1965707gC.class, PagerSlideSizeChangeExp.LIZ);
        if (c1965707gC == null) {
            return new C1965707gC();
        }
        return c1965707gC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = false;
        if ((Keva.getRepo("ab_repo_cold_boot").getInt("KEY_BG_TASK_OPT", 0) & 1) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2050507ts c2050507ts = SifPageRemainedConfigAb.LIZ;
        C2050507ts c2050507ts2 = (C2050507ts) aBManager.getValueSafely(true, "enable_sif_aweme_page_remained", 31744, C2050507ts.class, c2050507ts);
        if (c2050507ts2 == null) {
            C2050507ts c2050507ts3 = SifPageRemainedConfigAb.LIZ;
            return c2050507ts;
        }
        return c2050507ts2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C087B c087b = (C087B) ABManager.getInstance().getValueSafely(true, "slide_degree_portrait_opt", 31744, C087B.class, SlideDegreePortraitOpt.LIZ);
        if (c087b == null) {
            return new C087B();
        }
        return c087b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fresco_feed_attach_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_related_lottie_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (BusinessAccountApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(BusinessAccountApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.arrayListOf("SCHandleActivityMethods", "SCreationPreventionActivity", "Handler", "Looper", "ActivityThread", "ZygoteInit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint.setStrokeWidth(1.0f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        paint.setAlpha(NitaOptAB.OPEN_ALL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C099M(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C23560094x(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ILASDKInitializer.LIZ.getClass();
        return FlowKt.asSharedFlow((MutableSharedFlow) ILASDKInitializer.LJFF.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_optimize_album_scan", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_optimize_album_scan_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "native_anim_frequency_opt_type2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
        C2062207vl c2062207vl2 = (C2062207vl) aBManager.getValueSafely(true, "bg_play_auto_play_config", 31744, C2062207vl.class, c2062207vl);
        if (c2062207vl2 == null) {
            C2062207vl c2062207vl3 = BgAudioPlayAutoPlayConfig.LIZ;
            return c2062207vl;
        }
        return c2062207vl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2070207x3 c2070207x3 = NearbyC2FeedSlideBoostCpuExp.LIZ;
        C2070207x3 c2070207x32 = (C2070207x3) aBManager.getValueSafely(true, "nearby_c2_feed_slide_boost_cpu", 31744, C2070207x3.class, c2070207x3);
        if (c2070207x32 != null) {
            return c2070207x32;
        }
        return c2070207x3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        VideoTypeIconConfig videoTypeIconConfig = NearbyFeedDualVideoTypeIconSetting.LIZ;
        VideoTypeIconConfig videoTypeIconConfig2 = (VideoTypeIconConfig) settingsManager.getValueSafely("nearby_feed_dual_video_type_icon", VideoTypeIconConfig.class, videoTypeIconConfig);
        if (videoTypeIconConfig2 == null) {
            VideoTypeIconConfig videoTypeIconConfig3 = NearbyFeedDualVideoTypeIconSetting.LIZ;
            return videoTypeIconConfig;
        }
        return videoTypeIconConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zAreEqual;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Boolean bool = Boolean.TRUE;
            zAreEqual = Intrinsics.areEqual(liveService.getLiveSettingValue("live_crad_fresh_enable_preview", bool), bool);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2052907uG c2052907uG = NearbyByteSyncRefreshSettings.LIZIZ;
        C2052907uG c2052907uG2 = (C2052907uG) settingsManager.getValueSafely("nearby_diamond_auto_refresh_flag", C2052907uG.class, c2052907uG);
        if (c2052907uG2 != null) {
            return c2052907uG2;
        }
        return c2052907uG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        float fCoerceAtMost;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fontMode.getFontScale(), 1.3f);
        } else {
            fCoerceAtMost = 1.0f;
        }
        return Float.valueOf(fCoerceAtMost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (C2LandingOptimizeAPI.API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(C2LandingOptimizeAPI.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bravo_comment_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repo_gif_reply_comment");
        sb.append(AccountProxyService.userService().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2018107oe.LIZ.getClass();
        return Long.valueOf(C2018107oe.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2018107oe.LIZ.getClass();
        return Boolean.valueOf(C2018107oe.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C037Q c037q = ECImageDynamicHostsOptConfigExperiment.LIZ;
        C037Q c037q2 = (C037Q) aBManager.getValueSafely(true, "ec_image_multi_hosts_opt_config", 31744, C037Q.class, c037q);
        if (c037q2 == null) {
            C037Q c037q3 = ECImageDynamicHostsOptConfigExperiment.LIZ;
        } else {
            c037q = c037q2;
        }
        ECImageDynamicHostsOptConfigExperiment.LIZIZ = true;
        return c037q;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C087O c087o = SendTrackUnifyOptExp.LIZ;
        C087O c087o2 = (C087O) aBManager.getValueSafely(true, "send_track_unify_opt_ab", 31744, C087O.class, c087o);
        if (c087o2 == null) {
            C087O c087o3 = SendTrackUnifyOptExp.LIZ;
            return c087o;
        }
        return c087o2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2050907tw c2050907tw = ComplianceSettingsApiMonitorSettings.LIZ;
        C2050907tw c2050907tw2 = (C2050907tw) settingsManager.getValueSafely("compliance_settings_api_monitor", C2050907tw.class, c2050907tw);
        if (c2050907tw2 != null) {
            return c2050907tw2;
        }
        return c2050907tw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"21点", "21点30", "22点", "22点30", "23点", "23点30", "0点", "0点30", "1点"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchHintIconControlConfig searchHintIconControlConfig = SearchHintIconControlSettings.LIZ;
        SearchHintIconControlConfig searchHintIconControlConfig2 = (SearchHintIconControlConfig) settingsManager.getValueSafely("search_ecom_advantage_point", SearchHintIconControlConfig.class, searchHintIconControlConfig);
        if (searchHintIconControlConfig2 == null) {
            SearchHintIconControlConfig searchHintIconControlConfig3 = SearchHintIconControlSettings.LIZ;
        } else {
            searchHintIconControlConfig = searchHintIconControlConfig2;
        }
        return Boolean.valueOf(searchHintIconControlConfig.getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 2;
        return new int[]{screenWidth, (screenWidth * 4) / 3};
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iMin = Math.min(UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 2, 540);
        return new int[]{iMin, (iMin * 4) / 3};
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C1991707kO c1991707kO = LowInteractiveActionsAB.LIZ;
        C1991707kO c1991707kO2 = (C1991707kO) aBManager.getValueSafely(true, "low_interactive_actions_ab", 31744, C1991707kO.class, c1991707kO);
        if (c1991707kO2 == null) {
            C1991707kO c1991707kO3 = LowInteractiveActionsAB.LIZ;
            return c1991707kO;
        }
        return c1991707kO2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C083C c083c = SmallEmojiLoadingSetting.LIZ;
        C083C c083c2 = (C083C) settingsManager.getValueSafely("im_system_emoji_mob_settings", C083C.class, c083c);
        if (c083c2 == null) {
            C083C c083c3 = SmallEmojiLoadingSetting.LIZ;
            return c083c;
        }
        return c083c2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1994007kl c1994007kl = SmallEmojiUpdateSetting.LIZ;
        C1994007kl c1994007kl2 = (C1994007kl) settingsManager.getValueSafely("emoji_resource_config", C1994007kl.class, c1994007kl);
        if (c1994007kl2 == null) {
            C1994007kl c1994007kl3 = SmallEmojiUpdateSetting.LIZ;
            return c1994007kl;
        }
        return c1994007kl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C1989107jy c1989107jy = CopyRightLVideoMidAdsExperiment.LIZ;
        C1989107jy c1989107jy2 = (C1989107jy) aBManager.getValueSafely(true, "copy_right_lvideo_mid_ads_exp", 31744, C1989107jy.class, c1989107jy);
        if (c1989107jy2 != null) {
            return c1989107jy2;
        }
        return c1989107jy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "theater_large_font_adaptation_title", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("lvideo_pay_tip_show_time", 10) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "compilation_show_panel_outer", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_content_support_dislike", 31744, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "screenshot_panel", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2051007tx c2051007tx = LiveShareRedPacketTitleExperiment.LIZ;
        C2051007tx c2051007tx2 = (C2051007tx) aBManager.getValueSafely(true, "live_share_red_packet_label", 31744, C2051007tx.class, c2051007tx);
        if (c2051007tx2 == null) {
            C2051007tx c2051007tx3 = LiveShareRedPacketTitleExperiment.LIZ;
            return c2051007tx;
        }
        return c2051007tx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (((Number) OfflineModeLiteExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "offline_mode_name_lite_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "skip_inset_listener", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_video_snapshot_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("familiar_shake_guard_launch_duration", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (FavoriteListApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FavoriteListApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        FeedCacheLoader.LIZ.getClass();
        return Boolean.valueOf(((Boolean) FeedCacheLoader.LJI.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "danmaku_input_guide_times", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "danmaku_guide_animation_duration", 31744, PageSessionHandleDelay.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "danmaku_input_guide_style", 31744, 1) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_data_handle_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27.599998f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aggregated_player_refactor", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "aweme_duplicate_removal_switch", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_shrink_delete_num", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "aweme_shrink_switch", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_shrink_start_num", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "event_log_opt_v1", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_follow_module_large_font_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Lazy lazy = FixDeleteUnSelectedBug.LIZ;
        boolean z = true;
        if (((Number) FixDeleteUnSelectedBug.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_delete_unselected_bug", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_fix_detail_act_leak", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_fix_detail_act_leak", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C23592096d c23592096d = LPPEnableCleanModeAB.LIZ;
        C23592096d c23592096d2 = (C23592096d) aBManager.getValueSafely(true, "lpp_enable_clean_mode", 31744, C23592096d.class, c23592096d);
        if (c23592096d2 != null) {
            return c23592096d2;
        }
        return c23592096d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "load_more_ui_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "load_more_ui_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_safety_check_recall_crash_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_safety_check_recall_loading_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_safety_check_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (FeedPaidLongVideoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FeedPaidLongVideoApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStrokeWidth(1.0f);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C2324208wv(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 400, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = FeedVideoTitleEventExp.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "feed_video_title_event_page", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = FeedVideoTitleEventExp.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_fragment_leak_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_fragment_leak_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "panel_checkvalid_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2002407m7 c2002407m7 = StopPlayerWhenPageStopWhiteList.LIZ;
        C2002407m7 c2002407m72 = (C2002407m7) aBManager.getValueSafely(true, "stop_play_when_page_stop_white_list_new", 31744, C2002407m7.class, c2002407m7);
        if (c2002407m72 == null) {
            C2002407m7 c2002407m73 = StopPlayerWhenPageStopWhiteList.LIZ;
            return c2002407m7;
        }
        return c2002407m72;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "feed_component_bf_timeout_exp", 31744, 5000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAlpha(89);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "feed_component_cp_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_component_perf_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = FeedComponentPerfOptBlackList.LIZ;
        Set set = (Set) aBManager.getValueSafely(true, "feed_component_perf_opt_bl", 31744, Set.class, null);
        if (set == null) {
            return null;
        }
        return set;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = FeedComponentPerfOptPageAB.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "feed_component_perf_opt_page", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = FeedComponentPerfOptPageAB.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_component_queue_combine_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "feed_component_queue_duration", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (CastLongVideoPlusApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CastLongVideoPlusApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "product_photo_enable_support_scaling", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_content_video_large_font_adaptation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ArrayList arrayList = new ArrayList();
        LandscapeEntranceModule landscapeEntranceModuleLIZ = LongerVideoLandscapeServiceImpl.LJIILL().LIZ();
        if (landscapeEntranceModuleLIZ != null) {
            arrayList.add(landscapeEntranceModuleLIZ);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return textPaint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "adapt_when_configuration_change", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("feed_interaction_time_safety_pages", String[].class, UseDetailTimePagesSetting.LIZIZ);
        if (strArr == null) {
            return new String[]{"others_homepage"};
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seek_bar_clean_mode_state_reset", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "hp_harm_migrate_sidebar_offline", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (C2054207uT) ABManager.getInstance().getValueSafely(true, "homepage_badge_adapter_background", 31744, C2054207uT.class, HpBadgeAdapterBackgroundExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(LiveConfigSettingKeysCollection$LIVE_GAME_LIVE_PANEL_CONFIG.INSTANCE.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hot_spot_switcher_adapt_older", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C1993007kb c1993007kb = IMChatThemeBgJumpExp.LIZ;
        C1993007kb c1993007kb2 = (C1993007kb) aBManager.getValueSafely(true, "im_chat_theme_bg_jump_exp", 31744, C1993007kb.class, c1993007kb);
        if (c1993007kb2 != null) {
            return c1993007kb2;
        }
        return c1993007kb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C087M c087m = IMSharePanelAddSearchSetting.LIZ;
        C087M c087m2 = (C087M) settingsManager.getValueSafely("im_share_panel_nav_add_search_setting", C087M.class, c087m);
        if (c087m2 != null) {
            return c087m2;
        }
        return c087m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1992007kR c1992007kR = ImActionBarMiniSchemaSetting.LIZ;
        C1992007kR c1992007kR2 = (C1992007kR) settingsManager.getValueSafely("im_action_bar_miniapp_schema", C1992007kR.class, c1992007kR);
        if (c1992007kR2 == null) {
            C1992007kR c1992007kR3 = ImActionBarMiniSchemaSetting.LIZ;
            return c1992007kR;
        }
        return c1992007kR2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2032607qz c2032607qz = ShareSingleNoSupportMsgConfigExperiment.LIZ;
        C2032607qz c2032607qz2 = (C2032607qz) settingsManager.getValueSafely("share_single_no_support_msg_config", C2032607qz.class, c2032607qz);
        if (c2032607qz2 == null) {
            C2032607qz c2032607qz3 = ShareSingleNoSupportMsgConfigExperiment.LIZ;
            return c2032607qz;
        }
        return c2032607qz2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (WechatWorkApi) network.LJFF(WechatWorkApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint(1);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IExternalExperimentService experimentService;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (experimentService = iIMService.getExperimentService()) != null) {
            experimentService.LLIIJLIL();
            return Boolean.TRUE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, C2018707ok> map = AddGroupShieldToastSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_add_group_shield_toast_setting", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, C2064307w6> map = ImIncentiveChatStatusConfig.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_incentive_chat_status_config", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIIIJLJLI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2371709Ay c2371709Ay = ABFormatPublishV2ConfigSetting.LIZ;
        C2371709Ay c2371709Ay2 = (C2371709Ay) settingsManager.getValueSafely("im_format_post_v2_config", C2371709Ay.class, c2371709Ay);
        if (c2371709Ay2 != null) {
            return c2371709Ay2;
        }
        return c2371709Ay;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{31, 12});
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_lite_interaction_filter_negative_relation", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ImImageViewOpt imImageViewOpt = (ImImageViewOpt) ABManager.getInstance().getValueSafely(true, "im_imageview_opt", 31744, ImImageViewOpt.class, ABImImageViewExperiment.LIZIZ);
        if (imImageViewOpt == null) {
            return ABImImageViewExperiment.LIZ;
        }
        return imImageViewOpt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2034007rD c2034007rD = IMAICannotShowMsgSetting.LIZ;
        C2034007rD c2034007rD2 = (C2034007rD) settingsManager.getValueSafely("im_ai_cannot_show_msg_setting", C2034007rD.class, c2034007rD);
        if (c2034007rD2 == null) {
            C2034007rD c2034007rD3 = IMAICannotShowMsgSetting.LIZ;
            return c2034007rD;
        }
        return c2034007rD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_share_panel_list_refactor_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2005207mZ c2005207mZ = IMThreadSessionInfoSetting.LIZJ;
        C2005207mZ c2005207mZ2 = (C2005207mZ) settingsManager.getValueSafely("im_thread_session_info_config", C2005207mZ.class, c2005207mZ);
        if (c2005207mZ2 == null) {
            List<String> list = IMThreadSessionInfoSetting.LIZ;
            return c2005207mZ;
        }
        return c2005207mZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(((C21003084o) ImCheckPicSizeSettings.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(((C21003084o) ImCheckPicSizeSettings.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iIntValue;
        Integer numLIZ = ((C2036207rZ) ImRecGroupLeaveSettings.LIZIZ.getValue()).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 3;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iIntValue;
        Integer numLIZIZ = ((C2036207rZ) ImRecGroupLeaveSettings.LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 120;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = NoticeReplaceIconSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_notice_replace_icon_config", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C1992007kR c1992007kR = ImActionBarMiniSchemaSetting.LIZ;
        return Long.valueOf(((C1992007kR) ImActionBarMiniSchemaSetting.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2036207rZ c2036207rZ = ImRecGroupLeaveSettings.LIZ;
        return Integer.valueOf(((Number) ImRecGroupLeaveSettings.LIZLLL.getValue()).intValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NoticeInnerPushManager$checkAssembleNotification$1_invoke_handler");
        transmitHandler.post(new Runnable() { // from class: X.1Cof
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NoticeInnerPushManager noticeInnerPushManager = NoticeInnerPushManager.INSTANCE;
                noticeInnerPushManager.showAssembleNotification(noticeInnerPushManager);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IMSharePanelRemoveApi.RealApi) platformAbility.getNetwork().LIZ(IMSharePanelRemoveApi.RealApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStrokeWidth(1.0f);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf((ScreenUtils.getFullScreenHeight(C1740710vI2.LIZJ()) - DuxUnitExtensionKt.dp2px(88)) + ScreenUtils.getStatusBarHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        DuxToast.showText(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114b68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new C23562094z(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        FeedHorizontalColouringOptAB.Config config = (FeedHorizontalColouringOptAB.Config) ABManager.getInstance().getValueSafely(true, "feed_horizontal_colouring_opt_ab", 31744, FeedHorizontalColouringOptAB.Config.class, FeedHorizontalColouringOptAB.LIZ);
        if (config == null) {
            return new FeedHorizontalColouringOptAB.Config(false, false);
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_horizontal_colouring_scene_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "juggle_smart_color_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "qdatacenter_submit_list_experiment", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "selected_manager_on_select_experiment", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(2, RangesKt___RangesKt.coerceAtMost(LegoExecutor.INSTANCE.getCpuCount$lego_release() - 1, 4)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_feed_bg_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return PoiViewServiceImpl.LJFF().LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN, PoiSkinMode.FORCE_WHITE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return PoiViewServiceImpl.LJFF().LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN, PoiSkinMode.FORCE_WHITE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        PermissionCheckConfig permissionCheckConfig = C2082107yy.LIZ;
        PermissionCheckConfig permissionCheckConfig2 = (PermissionCheckConfig) aBManager.getValueSafely(true, "poi_location_check_permission_cache_ab", 31744, PermissionCheckConfig.class, permissionCheckConfig);
        if (permissionCheckConfig2 != null) {
            return permissionCheckConfig2;
        }
        return permissionCheckConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Lazy lazy = LandscapeCacheHelper.LIZ;
        return Boolean.valueOf(((Boolean) LandscapeCacheHelper.LJII.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("landscape_accessibility_settings", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (LandscapeAutoRotateOpenExperiment.LIZ() != 1 && LandscapeAutoRotateOpenExperiment.LIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_auto_rotate_switch_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "landscape_auto_open_time", 31744, 7) * 24 * 60 * 60 * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_bg_audio_fix", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (LandscapeChapterPanelExperiment.LIZ() != 1 && LandscapeChapterPanelExperiment.LIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_chapter_progress_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "landscape_continue_play_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_feed_rotate_degree", 31744, 261) >> 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_feed_rotate_degree", 31744, 261) & 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_enable_double_swipe", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_valid_enter_time", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = LandscapeExitPauseExp.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "landscape_exit_pause_pages", 31744, strArr);
        if (strArr2 != null && strArr2.length != 0) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_enable_full_screen", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2294708sA c2294708sA = (C2294708sA) ABManager.getInstance().getValueSafely(true, "landscape_layout_strategy_exp", 31744, C2294708sA.class, LandscapeLayoutStrategyExp.LIZ);
        if (c2294708sA == null) {
            return new C2294708sA(false, false, false, false, false);
        }
        return c2294708sA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2303108tW c2303108tW = LandscapeLayoutUIOpt.LIZ;
        C2303108tW c2303108tW2 = (C2303108tW) aBManager.getValueSafely(true, "landscape_layout_clear_and_touchable_exp", 31744, C2303108tW.class, c2303108tW);
        if (c2303108tW2 != null) {
            return c2303108tW2;
        }
        return c2303108tW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_long_video_title", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("landscape_multi_speed_new", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_oplayer_play_time", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_enable_pc_resume", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_physical_ui_exp", 31744, 0) == 0 || IPadCommonServiceDelegate.INSTANCE.isPad()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_preload_video", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_seek_opt_v2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("landscape_shot_transition", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zLIZ;
        boolean zLJIIJJI = PadPIPServiceImpl.LIZIZ().LJIIJJI();
        boolean zLJIJJ = PadPIPServiceImpl.LIZIZ().LJIJJ();
        if (zLJIIJJI && zLJIJJ) {
            zLIZ = BgPIPPlayOptConfig.LIZ();
        } else {
            zLIZ = false;
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_support_timing_close", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_unselect_stop", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "landscape_filter_vr_video", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAlpha(89);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c217284.d0", pageFinderVia);
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ISimPlayer iSimPlayer = LandscapeFeedActivity.f;
        LandscapeFeedActivity.f = null;
        if (iSimPlayer == null) {
            C1690690tzM.LIZJ().getClass();
            return DPlayerFeedUtilsKt.LJI();
        }
        return iSimPlayer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongerVideoLandscapeMobService.class, false);
        if (serviceFromMap != null) {
            return (ILongerVideoLandscapeMobService) serviceFromMap;
        }
        return LongerVideoMobServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "short_lvideo_container_aweme_control", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "long_video_highlight_text_time_range", 31744, 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_quality_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2051407u1 c2051407u1 = LongVideoRelateFixSetting.LIZ;
        C2051407u1 c2051407u12 = (C2051407u1) settingsManager.getValueSafely("long_video_relate_fix_config", C2051407u1.class, c2051407u1);
        if (c2051407u12 != null) {
            return c2051407u12;
        }
        return c2051407u1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2375509Ck c2375509Ck = MLVideoMidAdsSetting.LIZ;
        C2375509Ck c2375509Ck2 = (C2375509Ck) settingsManager.getValueSafely("mlvideo_mid_ads_config", C2375509Ck.class, c2375509Ck);
        if (c2375509Ck2 != null) {
            return c2375509Ck2;
        }
        return c2375509Ck;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "theater_jx_default_more_card_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (C2384909Ga) ABManager.getInstance().getValueSafely(true, "theater_tab_post_auto_play", 31744, C2384909Ga.class, TheaterTabAutoPlayBugFixExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iIntValue;
        Integer toggleFeedPreload = C09KP.LIZ().getToggleFeedPreload();
        if (toggleFeedPreload != null) {
            iIntValue = toggleFeedPreload.intValue();
        } else {
            iIntValue = 6;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "jx_theater_pull_refresh_drag_rate", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        LvTheaterSettingData lvTheaterSettingData = LvTheaterSettingExp.LIZ;
        LvTheaterSettingData lvTheaterSettingData2 = (LvTheaterSettingData) settingsManager.getValueSafely("lv_theater_dynamic_setting", LvTheaterSettingData.class, lvTheaterSettingData);
        if (lvTheaterSettingData2 != null) {
            return lvTheaterSettingData2;
        }
        return lvTheaterSettingData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iIntValue;
        Integer toggleFeedPreload = C09KP.LIZ().getToggleFeedPreload();
        if (toggleFeedPreload != null) {
            iIntValue = toggleFeedPreload.intValue();
        } else {
            iIntValue = 6;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        AhaUtil.Companion.getClass();
        return Integer.valueOf(C817760Vvn.LIZJ(R.dimen.__res_0x7f07073c));
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int iIntValue;
        Integer toggleFeedPreload = C09KP.LIZ().getToggleFeedPreload();
        if (toggleFeedPreload != null) {
            iIntValue = toggleFeedPreload.intValue();
        } else {
            iIntValue = 6;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        return new TheaterRecommendFilterUtil(TheaterRecommendLayoutStyleExperiment.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            return (C1983007iz) SettingsManager.getInstance().getValueSafely("screen_in_burn_v6_top_unselected_title_gray_config", C1983007iz.class, TopUnselectedTitleGrayConfig.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.ex.TopUnselectedTitleGrayConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return TopUnselectedTitleGrayConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new AnonymousClass0950(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ILAAlbumAggregateRepo.LIZ.getClass();
        return FlowKt.asSharedFlow((MutableSharedFlow) ILAAlbumAggregateRepo.LJ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lvideo_revisit_guide_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_video_skip_opening_ending", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_payment_ui_exp", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (LongVideoApi.Api) IRelatedVideoService.Companion.get().LJIIJ().create(LongVideoApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        float fCoerceAtMost;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fontMode.getFontScale(), 1.3f);
        } else {
            fCoerceAtMost = 1.0f;
        }
        return Float.valueOf(fCoerceAtMost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_video_card_duration_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2003907mM c2003907mM = AudioFocusManageBugfixSwitchSettings.LIZ;
        C2003907mM c2003907mM2 = (C2003907mM) settingsManager.getValueSafely("audio_focus_manage_bugfix_switch_settings", C2003907mM.class, c2003907mM);
        if (c2003907mM2 != null) {
            return c2003907mM2;
        }
        return c2003907mM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2126208En c2126208En = PadPageLoadMobDelegateSamplingExperiment.LIZ;
        C2126208En c2126208En2 = (C2126208En) aBManager.getValueSafely(true, "pad_page_load_mob_delegate_sampling", 31744, C2126208En.class, c2126208En);
        if (c2126208En2 == null) {
            C2126208En c2126208En3 = PadPageLoadMobDelegateSamplingExperiment.LIZ;
            return c2126208En;
        }
        return c2126208En2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2051507u2 c2051507u2 = ProfileSplitSettings.LIZ;
        C2051507u2 c2051507u22 = (C2051507u2) settingsManager.getValueSafely("pad_profile_split_settings", C2051507u2.class, c2051507u2);
        if (c2051507u22 == null) {
            C2051507u2 c2051507u23 = ProfileSplitSettings.LIZ;
            return c2051507u2;
        }
        return c2051507u22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (IAPAutoUnlockAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IAPAutoUnlockAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("verified_paid_video_pos_sec", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (EntBillPreloadAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EntBillPreloadAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (PlayletPopupApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PlayletPopupApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (RePurchaseAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RePurchaseAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (VerifyPaidVideoRequest.VerifyPaidVideoAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(VerifyPaidVideoRequest.VerifyPaidVideoAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_exit_to_pinchview", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_quit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.component.PinchControlComponent", "com.ss.android.ugc.aweme.pinch.component.PinchControlComponent$initObserver$3$onChanged$exitFunc$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C2028607qL c2028607qL = PinchVideoBottomBarSettings.LIZ;
        C2028607qL c2028607qL2 = (C2028607qL) aBManager.getValueSafely(true, "pinch_video_bottom_bar_opt", 31744, C2028607qL.class, c2028607qL);
        if (c2028607qL2 == null) {
            C2028607qL c2028607qL3 = PinchVideoBottomBarSettings.LIZ;
            return c2028607qL;
        }
        return c2028607qL2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(((C2028607qL) PinchVideoBottomBarSettings.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean z = true;
        if (((C2028607qL) PinchVideoBottomBarSettings.LIZIZ.getValue()).LIZIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("pinch_view_use_story_progress_duration", 0.0f) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1991807kP c1991807kP = PlayletTabOptimizeStrategySetting.LIZ;
        C1991807kP c1991807kP2 = (C1991807kP) settingsManager.getValueSafely("短剧tab优化相关配置", C1991807kP.class, c1991807kP);
        if (c1991807kP2 != null) {
            return c1991807kP2;
        }
        return c1991807kP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_anchor_change_tag_right_margin", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = OtherProfilePredictOpt.LIZ;
        return (C1676600tcd) aBManager.getValueSafely(true, "other_profile_predict_delay_config", 31744, C1676600tcd.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7fA8F8B5"));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F15A22"));
        paint.setStrokeWidth(8.0f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DA7777"));
        paint.setStrokeWidth(5.0f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        paint.setStrokeWidth(5.0f);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#097806"));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_lego_show_icon", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return ABManager.getInstance().getStringValue(true, "short_video_cast_config", 31744, "{\"support_landscape\": false,\"support_portrait\": false,\"support_enter_from\": [],\"ban_enter_from\": [], \"continue_play\": true}");
        }
        return "{\"support_landscape\": true,\"support_portrait\": true,\"support_enter_from\": [],\"ban_enter_from\": [\"related_video_page\"], \"continue_play\": true}";
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "未成年人模式开启状态下，无法扫一扫").show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1154a0).show();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return (Map) ABManager.getInstance().getValueSafely(true, "search_pad_column_num", 31744, Map.class, SearchPadAutoColumnNumExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$888(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_ui_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$889(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ABManager aBManager = ABManager.getInstance();
        C1991907kQ c1991907kQ = VSearchBorderAnimConfig.LIZ;
        C1991907kQ c1991907kQ2 = (C1991907kQ) aBManager.getValueSafely(true, "v_search_circle_search_border_anim", 31744, C1991907kQ.class, c1991907kQ);
        if (c1991907kQ2 == null) {
            C1991907kQ c1991907kQ3 = VSearchBorderAnimConfig.LIZ;
            return c1991907kQ;
        }
        return c1991907kQ2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.AFLambdaS300S0000000_4 r1) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.08Ts r0 = (X.C2165708Ts) r0
            if (r0 == 0) goto L16
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS300S0000000_4.invoke$89(kotlin.jvm.internal.AFLambdaS300S0000000_4):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$890(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        return Float.valueOf(Math.min(UIUtils.getScreenWidth(appContextManager.getApplicationContext()), UIUtils.getScreenHeight(appContextManager.getApplicationContext())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$891(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf((int) (ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - C850710XIs.LIZIZ(64)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$892(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$893(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$895(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        LongVideoPlayerCoreFixConfig longVideoPlayerCoreFixConfig = LongVideoPlayerCoreFixSetting.DEFAULT;
        LongVideoPlayerCoreFixConfig longVideoPlayerCoreFixConfig2 = (LongVideoPlayerCoreFixConfig) settingsManager.getValueSafely("long_video_player_core_fix_config", LongVideoPlayerCoreFixConfig.class, longVideoPlayerCoreFixConfig);
        if (longVideoPlayerCoreFixConfig2 != null) {
            return longVideoPlayerCoreFixConfig2;
        }
        return longVideoPlayerCoreFixConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$896(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchABTabSwitchConfig searchABTabSwitchConfig = SearchABTabSwitchSettings.LIZ;
        SearchABTabSwitchConfig searchABTabSwitchConfig2 = (SearchABTabSwitchConfig) settingsManager.getValueSafely("search_ab_tab_switch", SearchABTabSwitchConfig.class, searchABTabSwitchConfig);
        if (searchABTabSwitchConfig2 == null) {
            SearchABTabSwitchConfig searchABTabSwitchConfig3 = SearchABTabSwitchSettings.LIZ;
            return searchABTabSwitchConfig;
        }
        return searchABTabSwitchConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$897(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object value = SweepCrashSettings.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return Boolean.valueOf(((Keva) value).getBoolean("scs_enable_java_crash", false));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.AFLambdaS300S0000000_4 r1) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.08Ts r0 = (X.C2165708Ts) r0
            if (r0 == 0) goto L16
            int r1 = r0.LIZJ()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS300S0000000_4.invoke$90(kotlin.jvm.internal.AFLambdaS300S0000000_4):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$910(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int i;
        if (PreviewTimeConfigStyle.LIZ()) {
            i = R.drawable.__res_0x7f082de4;
        } else {
            i = R.drawable.__res_0x7f082de5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$911(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        int i;
        if (PreviewTimeConfigStyle.LIZ()) {
            i = R.drawable.__res_0x7f082e2b;
        } else {
            i = R.drawable.__res_0x7f082e2c;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_50294259a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$923(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$924(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$927(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_leftsidebar_caption_bubble_width", 31744, 77));
    }

    public static /* bridge */ /* synthetic */ Object invoke$928(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        FragmentActivity fragmentActivity;
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (!(mainActivityLifecycleOwner instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) == null) {
            return null;
        }
        return (C026S) ViewModelProviders.of(fragmentActivity).get(C026S.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$931(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Lazy lazy = NoticeConstantsHelper.LIZ;
        return SetsKt__SetsKt.mutableSetOf(-101, -102);
    }

    public static /* bridge */ /* synthetic */ Object invoke$935(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Event event = new Event("shakeEvent", System.currentTimeMillis(), null);
        event.setMapParams(Collections.emptyMap());
        EventCenter.enqueueEvent(event);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$936(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Event event = new Event("shakeEvent", System.currentTimeMillis(), null);
        event.setMapParams(Collections.emptyMap());
        EventCenter.enqueueEvent(event);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$937(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zAreEqual;
        C2061807vh c2061807vhLIZ = C2061907vi.LIZ();
        if (c2061807vhLIZ != null) {
            zAreEqual = Intrinsics.areEqual(c2061807vhLIZ.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$941(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$960(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$962(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$963(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$968(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$969(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        if (ActivityStack.getValidTopActivity() != null) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "快捷方式已经添加到桌面");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$970(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$971(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setColor(986895);
        paint.setAlpha(216);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$981(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"不限", "一天内", "一周内", "半年内"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$984(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_video_preload_concurrent_experiment_2103", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$985(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_video_preload_experiment_2103", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$986(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "profile_video_preload_size_experiment_2103", 31744, 409600L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$998(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "watch_later_page_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1007(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C2082507z2 c2082507z2 = OneClickFilmSlidePreloadCount.LIZ;
            C2082507z2 c2082507z22 = (C2082507z2) aBManager.getValueSafely(true, "one_click_film_slide_preload_count", 31744, C2082507z2.class, c2082507z2);
            if (c2082507z22 != null) {
                return c2082507z22;
            }
            return c2082507z2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ab.OneClickFilmSlidePreloadCount$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return OneClickFilmSlidePreloadCount.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1030(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1147020fqT) Nita.INSTANCE.getNitaView("dylite_video_count_pendant_nitaview");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.nit.VideoCountPendantNitaViewCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1147020fqT) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1036(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        EnumEntries<CharDirectionality> entries = CharDirectionality.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10)), 16));
        for (CharDirectionality charDirectionality : entries) {
            linkedHashMap.put(Integer.valueOf(charDirectionality.getValue()), charDirectionality);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628397a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{3, 6, 4, 2, 5});
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        PlaybackMode[] playbackModeArrValues = PlaybackMode.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(playbackModeArrValues.length), 16));
        for (PlaybackMode playbackMode : playbackModeArrValues) {
            linkedHashMap.put(Integer.valueOf(playbackMode.getId()), playbackMode);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        PlaybackMode[] playbackModeArrValues = PlaybackMode.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(playbackModeArrValues.length), 16));
        for (PlaybackMode playbackMode : playbackModeArrValues) {
            linkedHashMap.put(Integer.valueOf(playbackMode.getIndex()), playbackMode);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        List<User> list = FamiliarFeedMateCardProvider.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            String uid = it.next().getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        List<User> list = FamiliarFeedMateListProvider.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            String uid = it.next().getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C2062507vo c2062507vo = AdJumpIMTimeCostOptimizeAb.LIZ;
            C2062507vo c2062507vo2 = (C2062507vo) aBManager.getValueSafely(true, "ad_jump_im_time_cost_optimize_ab", 31744, C2062507vo.class, c2062507vo);
            if (c2062507vo2 != null) {
                return c2062507vo2;
            }
            return c2062507vo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdJumpIMTimeCostOptimizeAb$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AdJumpIMTimeCostOptimizeAb.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Lazy lazy = RelationCoroutineTools.LIZ;
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus((CoroutineContext) RelationCoroutineTools.LIZ.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C21004084p c21004084p = LivePreviewAdScrollAngleOpt.LIZ;
            C21004084p c21004084p2 = (C21004084p) aBManager.getValueSafely(true, "live_preview_ad_scroll_angle", 31744, C21004084p.class, c21004084p);
            if (c21004084p2 != null) {
                return c21004084p2;
            }
            return c21004084p;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.LivePreviewAdScrollAngleOpt$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return LivePreviewAdScrollAngleOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1970607gz c1970607gz = LivePreviewAdSearchAngleOpt.LIZ;
            C1970607gz c1970607gz2 = (C1970607gz) aBManager.getValueSafely(true, "live_preview_search_ad_angle_opt", 31744, C1970607gz.class, c1970607gz);
            if (c1970607gz2 != null) {
                return c1970607gz2;
            }
            return c1970607gz;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.LivePreviewAdSearchAngleOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return LivePreviewAdSearchAngleOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1965807gD) ABManager.getInstance().getValueSafely(true, "live_preview_ad_slide_params", 31744, C1965807gD.class, LivePreviewAdSlideParamsOpt.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LivePreviewAdSlideParamsOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1965807gD c1965807gD = (C1965807gD) objCreateFailure;
        if (c1965807gD == null) {
            return LivePreviewAdSlideParamsOpt.LIZIZ;
        }
        return c1965807gD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1965807gD) ABManager.getInstance().getValueSafely(true, "live_preview_slide_params", 31744, C1965807gD.class, LivePreviewSlideParamsOpt.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LivePreviewSlideParamsOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1965807gD c1965807gD = (C1965807gD) objCreateFailure;
        if (c1965807gD == null) {
            return LivePreviewSlideParamsOpt.LIZIZ;
        }
        return c1965807gD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Lazy lazy = OfflineModeLiteExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 2 && ((Number) lazy.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            ABManager aBManager = ABManager.getInstance();
            objCreateFailure = ViewPagerSlideVelocityOpt.LIZ;
            C2021507pC c2021507pC = (C2021507pC) aBManager.getValueSafely(true, "view_pager_slide_velocity_opt", 31744, C2021507pC.class, objCreateFailure);
            if (c2021507pC != null) {
                objCreateFailure = c2021507pC;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ViewPagerSlideVelocityOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C2021507pC c2021507pC2 = ViewPagerSlideVelocityOpt.LIZ;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = c2021507pC2;
        }
        return (C2021507pC) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C2019007on c2019007on = CreationFeedPastMemoryExperiment.LIZ;
            C2019007on c2019007on2 = (C2019007on) settingsManager.getValueSafely("awe_feed_creation_card_past_memory_config", C2019007on.class, c2019007on);
            if (c2019007on2 == null) {
                C2019007on c2019007on3 = CreationFeedPastMemoryExperiment.LIZ;
                return c2019007on;
            }
            return c2019007on2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.st.car.cre2.CreationFeedPastMemoryExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C2019007on c2019007on4 = CreationFeedPastMemoryExperiment.LIZ;
            return CreationFeedPastMemoryExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        float value;
        int i = C08WX.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            value = FeedFontMode.SCALE_115.getValue();
        } else {
            value = 1.0f;
        }
        return Float.valueOf(value);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(-65536);
        paint.setTextSize(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        EnumEntries<ClickVideoOptType> entries = ClickVideoOptType.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10)), 16));
        for (ClickVideoOptType clickVideoOptType : entries) {
            linkedHashMap.put(clickVideoOptType.getDesc(), clickVideoOptType);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint(1);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCffffff"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(C1621630sBy.LIZJ(3.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C2047207tL) ABManager.getInstance().getValueSafely(true, "topview_feed_module_delay_opt", 31744, C2047207tL.class, TopViewFeedModuleDelayOpt.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.TopViewFeedModuleDelayOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C2047207tL c2047207tL = TopViewFeedModuleDelayOpt.LIZ;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = c2047207tL;
        }
        C2047207tL c2047207tL2 = (C2047207tL) objCreateFailure;
        if (c2047207tL2 != null) {
            return c2047207tL2;
        }
        return c2047207tL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        LLMRecommendWordApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LLMRecommendWordApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LLMRecommendWordApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            Object value = ABManager.getInstance().getValue(true, "multi_device_new_entrance_setting", 31744, MultiDeviceNewEntranceExperiment.PlayableStuckCheckInfo.class);
            Intrinsics.checkNotNull(value);
            return (MultiDeviceNewEntranceExperiment.PlayableStuckCheckInfo) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceNewEntranceExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return MultiDeviceNewEntranceExperiment.f38default;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ArrayList<String> list;
        ArrayList<String> list2;
        ArrayList<String> list3 = null;
        try {
            MultiDeviceNewEntranceExperiment multiDeviceNewEntranceExperiment = MultiDeviceNewEntranceExperiment.INSTANCE;
            MultiDeviceNewEntranceExperiment.PlayableStuckCheckInfo config = multiDeviceNewEntranceExperiment.getConfig();
            if (config != null && (list2 = config.getList()) != null) {
                list2.add("douyinselect_homepage_my_tab");
            }
            MultiDeviceNewEntranceExperiment.PlayableStuckCheckInfo config2 = multiDeviceNewEntranceExperiment.getConfig();
            if (config2 != null && (list = config2.getList()) != null) {
                list.add("theater_detaillist");
            }
            MultiDeviceNewEntranceExperiment.PlayableStuckCheckInfo config3 = multiDeviceNewEntranceExperiment.getConfig();
            if (config3 != null) {
                list3 = config3.getList();
                return list3;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceNewEntranceExperiment$tabList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return list3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TabChangeType[] tabChangeTypeArrValues = TabChangeType.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(tabChangeTypeArrValues.length), 16));
        for (TabChangeType tabChangeType : tabChangeTypeArrValues) {
            linkedHashMap.put(tabChangeType.getValue(), tabChangeType);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IRecommendFeedbackSubmitApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://api.feelgood.cn").build().create(IRecommendFeedbackSubmitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (IRecommendFeedbackSubmitApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1BW2) Nita.INSTANCE.getNitaView("HomeBottomTabContainerNitaView");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.HomeBottomTabContainerCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1BW2) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (HomeBottomTabNitaView) Nita.INSTANCE.getNitaView("HomeBottomTabNitaView");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.HomeBottomTabViewCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (HomeBottomTabNitaView) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C1BW3) Nita.INSTANCE.getNitaView("HomeTopTabContainerNitaView");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.HomeTopTabContainerCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1BW3) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.HomeTopTabItemViewDelegate$Companion$legacy_26000000$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Integer) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (HomeTopTabNitaView) Nita.INSTANCE.getNitaView("HomeTopTabNitaView");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.HomeTopTabViewCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (HomeTopTabNitaView) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{43, 42, 41});
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        C2051907u6 c2051907u6 = ContactSelectAndroid15AdapterSettings.LIZ;
        try {
            objCreateFailure = (C2051907u6) SettingsManager.getInstance().getValueSafely("im_contact_select_panel_android_15_adapter", C2051907u6.class, ContactSelectAndroid15AdapterSettings.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ContactSelectAndroid15AdapterSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C2051907u6 c2051907u62 = (C2051907u6) objCreateFailure;
        if (c2051907u62 == null) {
            C2051907u6 c2051907u63 = ContactSelectAndroid15AdapterSettings.LIZ;
            return ContactSelectAndroid15AdapterSettings.LIZ;
        }
        return c2051907u62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1994407kp c1994407kp = IMContinuesChatPushGuideExp.LIZ;
            C1994407kp c1994407kp2 = (C1994407kp) settingsManager.getValueSafely("im_consecutive_chat_push_guide_exp", C1994407kp.class, c1994407kp);
            if (c1994407kp2 != null) {
                return c1994407kp2;
            }
            return c1994407kp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.IMContinuesChatPushGuideExp$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return IMContinuesChatPushGuideExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C2045907t8 c2045907t8 = IMRemindOpenPushTipHintSetting.LIZ;
            C2045907t8 c2045907t82 = (C2045907t8) settingsManager.getValueSafely("im_notice_no_hint_extra", C2045907t8.class, c2045907t8);
            if (c2045907t82 == null) {
                C2045907t8 c2045907t83 = IMRemindOpenPushTipHintSetting.LIZ;
                return c2045907t8;
            }
            return c2045907t82;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMRemindOpenPushTipHintSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C2045907t8 c2045907t84 = IMRemindOpenPushTipHintSetting.LIZ;
            return IMRemindOpenPushTipHintSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C21003084o c21003084o = ImCheckPicSizeSettings.LIZ;
            C21003084o c21003084o2 = (C21003084o) settingsManager.getValueSafely("im_check_picture_config", C21003084o.class, c21003084o);
            if (c21003084o2 == null) {
                C21003084o c21003084o3 = ImCheckPicSizeSettings.LIZ;
                return c21003084o;
            }
            return c21003084o2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImCheckPicSizeSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C21003084o c21003084o4 = ImCheckPicSizeSettings.LIZ;
            return ImCheckPicSizeSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C0MZ4[] c0mz4ArrLIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ImDoShineMsgSettings.LIZ;
        C087K c087k = (C087K) settingsManager.getValueSafely("im_message_duoshan_config", C087K.class, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c087k != null && (c0mz4ArrLIZ = c087k.LIZ()) != null) {
            for (C0MZ4 c0mz4 : c0mz4ArrLIZ) {
                linkedHashMap.put(Integer.valueOf(c0mz4.LIZIZ()), c0mz4);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        C2036207rZ c2036207rZ;
        try {
            c2036207rZ = (C2036207rZ) SettingsManager.getInstance().getValueSafely("im_recommend_group_exit_params", C2036207rZ.class, ImRecGroupLeaveSettings.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ImRecGroupLeaveSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C2036207rZ c2036207rZ2 = ImRecGroupLeaveSettings.LIZ;
            c2036207rZ = ImRecGroupLeaveSettings.LIZ;
        }
        if (c2036207rZ == null) {
            C2036207rZ c2036207rZ3 = ImRecGroupLeaveSettings.LIZ;
            return ImRecGroupLeaveSettings.LIZ;
        }
        return c2036207rZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (PetElfAdapterFoldPadDeviceConfig) SettingsManager.getInstance().getValueSafely("im_pet_elf_adapter_fold_pad_device_settings", PetElfAdapterFoldPadDeviceConfig.class, IMSPetElfAdapterFoldPadDeviceSettings.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.pet.set1.IMSPetElfAdapterFoldPadDeviceSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        PetElfAdapterFoldPadDeviceConfig petElfAdapterFoldPadDeviceConfig = (PetElfAdapterFoldPadDeviceConfig) objCreateFailure;
        if (petElfAdapterFoldPadDeviceConfig == null) {
            return IMSPetElfAdapterFoldPadDeviceSettings.LIZ;
        }
        return petElfAdapterFoldPadDeviceConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$638(kotlin.jvm.internal.AFLambdaS300S0000000_4 r2) {
        /*
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L16
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.value = r0
        L16:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            int r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L3a
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3a:
            r0 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS300S0000000_4.invoke$638(kotlin.jvm.internal.AFLambdaS300S0000000_4):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C21005084q c21005084q = LivePreviewScrollableAngleOpt.LIZ;
            C21005084q c21005084q2 = (C21005084q) aBManager.getValueSafely(true, "live_preview_scrollable_angle", 31744, C21005084q.class, c21005084q);
            if (c21005084q2 != null) {
                return c21005084q2;
            }
            return c21005084q;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.exp4.LivePreviewScrollableAngleOpt$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return LivePreviewScrollableAngleOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode[] playbackModeArrValues = com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(playbackModeArrValues.length), 16));
        for (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode : playbackModeArrValues) {
            linkedHashMap.put(Integer.valueOf(playbackMode.getId()), playbackMode);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode[] playbackModeArrValues = com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(playbackModeArrValues.length), 16));
        for (com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode playbackMode : playbackModeArrValues) {
            linkedHashMap.put(Integer.valueOf(playbackMode.getIndex()), playbackMode);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new CoroutineName("application_coroutine_scope")).plus(Dispatchers.getMain().getImmediate()).plus(new C090D(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        try {
            ABManager aBManager = ABManager.getInstance();
            C2387909He c2387909He = TheaterRecommendLayoutStyleExperiment.LIZIZ;
            C2387909He c2387909He2 = (C2387909He) aBManager.getValueSafely(true, "theater_more_card_config", 31744, C2387909He.class, c2387909He);
            if (c2387909He2 != null) {
                return c2387909He2;
            }
            return c2387909He;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.ab.the17", "reacon", "java/lang/Exception", ProfileManager.VERSION);
            return TheaterRecommendLayoutStyleExperiment.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        C1349660l7J.LIZ(iBuilderCreateBuilder, C09GE.LIZ);
        C1349660l7J.LIZIZ(iBuilderCreateBuilder, ReportExperiment.REPORT_RANDOM_MAX);
        return (LVTEntryGuideApi.Api) iBuilderCreateBuilder.build().create(LVTEntryGuideApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        C1349660l7J.LIZ(iBuilderCreateBuilder, C09GE.LIZ);
        C1349660l7J.LIZIZ(iBuilderCreateBuilder, ReportExperiment.REPORT_RANDOM_MAX);
        return (TheaterApiV3.Api) iBuilderCreateBuilder.build().create(TheaterApiV3.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        C1349660l7J.LIZ(iBuilderCreateBuilder, C09GE.LIZ);
        C1349660l7J.LIZIZ(iBuilderCreateBuilder, 3000);
        return (PreloadApi.Api) iBuilderCreateBuilder.build().create(PreloadApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ILAAlbumAggregateRepo.LIZ.getClass();
        return ((AbstractCoroutineContextElement) ILAAlbumAggregateRepo.LJIIIZ.getValue()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C2386909Gu(CoroutineExceptionHandler.Key));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628405a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        try {
            objCreateFailure = (Map) new Gson().fromJson(ECSettingKeys.getEC_TABKIT_API_CACHE_CONFIG(), new TypeToken<Map<String, ? extends C603190NeU>>() { // from class: X.08Br
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.bra.TabkitPrefetch$tabCacheConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Map) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<AnnieSchemaItem> hookSchemaSetting = ECSettingKeys.getEC_ANNNIE_SCHEME_APPEND_CONFIG().getHookSchemaSetting();
        if (hookSchemaSetting != null) {
            for (AnnieSchemaItem annieSchemaItem : hookSchemaSetting) {
                String path = annieSchemaItem.getPath();
                if (path == null) {
                    path = "";
                }
                linkedHashMap.put(path, annieSchemaItem);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject((String) SVCastIconShowExperiment.LIZ.getValue()).optJSONArray("ban_enter_from");
            if (jSONArrayOptJSONArray != null) {
                return CastExtensionKt.LIZIZ(jSONArrayOptJSONArray);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.SVCastIconShowExperiment$banSceneArray$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zOptBoolean = true;
        try {
            zOptBoolean = new JSONObject((String) SVCastIconShowExperiment.LIZ.getValue()).optBoolean("continue_play", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.SVCastIconShowExperiment$isContinuePlay$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zOptBoolean = false;
        try {
            zOptBoolean = new JSONObject((String) SVCastIconShowExperiment.LIZ.getValue()).optBoolean("support_landscape", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.SVCastIconShowExperiment$supportLandscape$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        boolean zOptBoolean = false;
        try {
            zOptBoolean = new JSONObject((String) SVCastIconShowExperiment.LIZ.getValue()).optBoolean("support_portrait", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.SVCastIconShowExperiment$supportPortrait$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject((String) SVCastIconShowExperiment.LIZ.getValue()).optJSONArray("support_enter_from");
            if (jSONArrayOptJSONArray != null) {
                return CastExtensionKt.LIZIZ(jSONArrayOptJSONArray);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.SVCastIconShowExperiment$supportSceneArray$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            return (C2165708Ts) ABManager.getInstance().getValueSafely(true, "desktop_float_icon_exp", 31744, C2165708Ts.class, DesktopFloatIconExp.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.low3.ic.DesktopFloatIconExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C2165708Ts c2165708Ts = DesktopFloatIconExp.LIZ;
            return DesktopFloatIconExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$894(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        try {
            Map map = (Map) new Gson().fromJson(AppWidgetKevaHelper.LIZ().getString("search_widegt_update_time_map", "{}"), new TypeToken<Map<String, Long>>() { // from class: X.087t
            }.getType());
            if (map == null) {
                return new LinkedHashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.AbsSearchWidgetHelper$widgetIdMap$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628391a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$921(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        RecordTabDefaultConfig recordTabDefaultConfig;
        try {
            ABManager aBManager = ABManager.getInstance();
            recordTabDefaultConfig = ToolsRecordTabConfig.LIZ;
            RecordTabDefaultConfig recordTabDefaultConfig2 = (RecordTabDefaultConfig) aBManager.getValueSafely(true, "tools_record_tab_config", 31744, RecordTabDefaultConfig.class, recordTabDefaultConfig);
            if (recordTabDefaultConfig2 != null) {
                recordTabDefaultConfig = recordTabDefaultConfig2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.cam1.lan2.ToolsRecordTabConfig$settings$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            recordTabDefaultConfig = ToolsRecordTabConfig.LIZ;
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS847S0100000_16(recordTabDefaultConfig, 724));
        return recordTabDefaultConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628417a";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$932(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = -1;
        }
        return (Integer) callScope.getCallResult().value;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$933(kotlin.jvm.internal.AFLambdaS300S0000000_4 r3) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L34
            boolean r0 = r0.isCanShowRewardTab()
            r3 = 1
            if (r0 != r3) goto L34
        L13:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " isCanReward res is "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "NoticeConstantsHelper"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            if (r3 == 0) goto L32
            r0 = 485(0x1e5, float:6.8E-43)
        L2d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L32:
            r0 = -1
            goto L2d
        L34:
            r3 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS300S0000000_4.invoke$933(kotlin.jvm.internal.AFLambdaS300S0000000_4):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47653704a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$947(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.__res_0x7f112dc1), Integer.valueOf(R.string.__res_0x7f112dc2), Integer.valueOf(R.string.__res_0x7f112dc3)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$949(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C2304808tn());
        qGroupPresenter2.add(new C1311720k87());
        qGroupPresenter2.add(new C2377609Df() { // from class: X.08oc
            public final Lazy a = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
            public final void onCreate(LifecycleOwner lifecycleOwner) {
                TeenFeedActionVM teenFeedActionVM;
                LifecycleOwner lifecycleOwnerLIZLLL;
                AbstractC1306010jyu abstractC1306010jyu;
                TeenBaseFeedPanel teenBaseFeedPanelHV;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 2});
                Fragment fragment = QPresenterKt.getFragment(this);
                Integer numValueOf = null;
                if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null) {
                    numValueOf = Integer.valueOf(teenBaseFeedPanelHV.b);
                }
                if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf) && (teenFeedActionVM = (TeenFeedActionVM) this.a.getValue()) != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
                    teenFeedActionVM.getAction().observe(lifecycleOwnerLIZLLL, new C865503Jq(new ALambdaS888S0100000_4(this, 727)));
                }
            }
        });
        qGroupPresenter2.add(new C2273208oh());
        qGroupPresenter2.add(new TeenPinchCleanPresenter());
        return qGroupPresenter2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628402a";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628394a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$961(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        paint.setAntiAlias(true);
        paint.setMaskFilter(new BlurMaskFilter(DuxUnitExtensionKt.LJ(2), BlurMaskFilter.Blur.OUTER));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$979(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new CoroutineName("application_coroutine_scope")).plus(Dispatchers.getMain().getImmediate()).plus(new C090F(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        C084M c084m = XrDowngradeVideoStreamReceiverExp.LIZ;
        try {
            objCreateFailure = (C084M) ABManager.getInstance().getValueSafely(true, "xr_downgrade_video_stream_for_per_exp_receiver", 31744, C084M.class, XrDowngradeVideoStreamReceiverExp.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.bu.ab.XrDowngradeVideoStreamReceiverExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C084M c084m2 = (C084M) objCreateFailure;
        if (c084m2 == null) {
            return XrDowngradeVideoStreamReceiverExp.LIZ;
        }
        return c084m2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 120, 180, Integer.valueOf(ReportExperiment.MASK_REPORT), 300, 360, 420, 480});
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2100, 2130, 2200, 2230, 2300, 2330, 0, 30, 100});
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 120, 180, Integer.valueOf(ReportExperiment.MASK_REPORT), 300, 360, 420, 480});
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2100, 2130, 2200, 2230, 2300, 2330, 0, 30, 100});
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        ArrayList arrayList;
        String strLIZ = C1351905As.LIZ();
        try {
            Object objFromJson = C0E5W.LIZJ.fromJson(C1351905As.LIZ.LJII(C1351905As.LIZ(), ""), new TypeToken<ArrayList<String>>() { // from class: X.089C
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            arrayList = (ArrayList) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.uti.sha132", "gktrohis2fpre38", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            arrayList = new ArrayList();
        }
        return new PluginProperty(strLIZ, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object value;
        Object value2;
        Object c23466091h = new C23466091h(null, null, null, null, null, null);
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_net_perf_conf", c23466091h, true)) == null) {
                value2 = c23466091h;
            }
            c23466091h = OptSettingManager.getHostSettings("ec_net_perf_conf", value2, c23466091h);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_net_perf_conf", c23466091h, true)) != null) {
                c23466091h = value;
            }
        }
        return (C23466091h) c23466091h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        LivePreviewAdSlideParamsOpt.LIZ.getClass();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("next_slide_distance", Float.valueOf(LivePreviewAdSlideParamsOpt.LIZJ().LIZJ())), TuplesKt.to("previous_slide_distance", Float.valueOf(LivePreviewAdSlideParamsOpt.LIZJ().LIZLLL())), TuplesKt.to("min_velocity", Integer.valueOf(LivePreviewAdSlideParamsOpt.LIZJ().LIZIZ())), TuplesKt.to("touch_slop", Integer.valueOf(LivePreviewAdSlideParamsOpt.LIZJ().LJI())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        LivePreviewSlideParamsOpt.LIZ.getClass();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("next_slide_distance", Float.valueOf(LivePreviewSlideParamsOpt.LIZ().LIZJ())), TuplesKt.to("previous_slide_distance", Float.valueOf(LivePreviewSlideParamsOpt.LIZ().LIZLLL())), TuplesKt.to("min_velocity", Integer.valueOf(LivePreviewSlideParamsOpt.LIZ().LIZIZ())), TuplesKt.to("touch_slop", Integer.valueOf(LivePreviewSlideParamsOpt.LIZ().LJI())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object value;
        Object value2;
        boolean z = false;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_enable_net_perf", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_enable_net_perf", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_enable_net_perf", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        C21004084p c21004084p = LivePreviewAdScrollAngleOpt.LIZ;
        try {
            PortraitCenterService.LJIIJ.getClass();
            String strLJI = C19929112rW.LIZ().LJI(LivePreviewAdScrollAngleOpt.LIZ().LJFF(), LivePreviewAdScrollAngleOpt.LIZ().LJ());
            if (strLJI != null) {
                objCreateFailure = (C087A) new Gson().fromJson(strLJI, C087A.class);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.liv613", "gsldeg1fpor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C087A c087a = (C087A) objCreateFailure;
        if (c087a == null) {
            return null;
        }
        return c087a.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        C21005084q c21005084q = LivePreviewScrollableAngleOpt.LIZ;
        try {
            PortraitCenterService.LJIIJ.getClass();
            String strLJI = C19929112rW.LIZ().LJI(LivePreviewScrollableAngleOpt.LIZ().LJFF(), LivePreviewScrollableAngleOpt.LIZ().LJ());
            if (strLJI != null) {
                objCreateFailure = (C087A) new Gson().fromJson(strLJI, C087A.class);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.exp4.liv371", "gsldeg1fpor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C087A c087a = (C087A) objCreateFailure;
        if (c087a == null) {
            return null;
        }
        return c087a.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        Object obj = null;
        try {
            JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "local_service_enable_request_version", 31744, JsonObject.class, EnableGeckoRequestVersionExperiment.LIZ);
            if (jsonObject != null) {
                objCreateFailure = (C087G) new Gson().fromJson(jsonObject, new TypeToken<C087G>() { // from class: X.087c
                }.getType());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.com.opt3.libra.EnableGeckoRequestVersionExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C087G) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        Object objCreateFailure;
        C087B c087b = SlideDegreePortraitOpt.LIZ;
        try {
            PortraitCenterService.LJIIJ.getClass();
            PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
            Lazy lazy = SlideDegreePortraitOpt.LIZIZ;
            String strLJI = portraitCenterServiceLIZ.LJI(((C087B) lazy.getValue()).LIZIZ(), ((C087B) lazy.getValue()).LIZ());
            if (strLJI != null) {
                objCreateFailure = (C087A) new Gson().fromJson(strLJI, C087A.class);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.sli31", "gsldeg1fpor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C087A c087a = (C087A) objCreateFailure;
        if (c087a != null) {
            c087a.LIZLLL("all");
            C087A c087a2 = new C087A();
            c087a2.LIZLLL("all");
            return new C087A[]{c087a, c087a2};
        }
        ABManager aBManager = ABManager.getInstance();
        C087A[] c087aArr = SlideDegreeOpt.LIZIZ;
        C087A[] c087aArr2 = (C087A[]) aBManager.getValueSafely(true, "slide_degree_opt", 31744, C087A[].class, c087aArr);
        if (c087aArr2 == null) {
            return c087aArr;
        }
        return c087aArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS300S0000000_4 aFLambdaS300S0000000_4) {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 4, 100, 107, 51, 52, 53, 55, 61, 66, 67, 119, 117, 109, 110, 63, 128});
    }
}
